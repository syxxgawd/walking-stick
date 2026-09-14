package net.mexish.libs.command.argument;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import lombok.val;
import net.mexish.libs.command.annotation.ArgumentSignature;
import net.mexish.libs.command.argument.impl.TypedBooleanArgument;
import net.mexish.libs.command.argument.impl.TypedDoubleArgument;
import net.mexish.libs.command.argument.impl.TypedIntArgument;
import net.mexish.libs.command.argument.impl.TypedStringArgument;
import net.mexish.libs.command.context.CommandContext;
import net.mexish.libs.command.exception.CommandArgumentException;
import net.mexish.libs.command.exception.CommandArgumentParseException;
import net.mexish.libs.command.exception.NotEnoughArgumentsException;
import net.mexish.libs.commons.logging.Logging;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@SuppressWarnings("all")
public final class ArgumentManager {

    Map<String, Supplier<TypedArgument<?>>> argumentFactories = new ConcurrentHashMap<>();
    Map<String, Supplier<TypedArgument<?>>[]> bakedMethodSignatures = new ConcurrentHashMap<>();

    Map<Class<?>, String> typeNameMap = new ConcurrentHashMap<>();

    public ArgumentManager() {
        registerType("int", int.class, TypedIntArgument::new);
        registerType("string", String.class, TypedStringArgument::new);
        registerType("bool", boolean.class, TypedBooleanArgument::new);
        registerType("double", double.class, TypedDoubleArgument::new);
    }

    public void registerType(final @NonNull String typeName,
                             final @NonNull Class<?> type,
                             final @NonNull Supplier<TypedArgument<?>> supplier) {
        argumentFactories.put(typeName, supplier);
        typeNameMap.put(type, typeName);
    }

    public boolean bakeArgumentSignature(final @NonNull String name,
                                         final @NonNull Method method) {
        val signature = method.getDeclaredAnnotation(ArgumentSignature.class);

        // TODO move to an exception
        if (signature == null) {
            return false;
        }

        val split = signature.value().split(" ");
        var bakedSignature = new Supplier[0];

        for (val type : split) {
            val factory = argumentFactories.get(type);

            if (factory == null) {
                Logging.IMP.warn("[ArgumentManager] | Invalid argument signature on method: {} | Type `{}` isn't valid",
                        method.getName(),
                        type);
                //System.out.println("[Commands/ArgumentManager] | Invalid argument signature on method: " + method.getName() + " | Type `" + type + "` isn't registered");
                continue;
            }

            bakedSignature = ArrayUtils.add(bakedSignature, factory);
        }

        bakedMethodSignatures.put(name, bakedSignature);
        return true;
    }

    public void checkArguments(final @NonNull CommandContext ctx) throws CommandArgumentException, NotEnoughArgumentsException {
        val name = ctx.getWrapper().getFullName();
        val args = ctx.getArguments();
        val signature = bakedMethodSignatures.get(name);

        if (signature == null) {
            return;
        }

        if (args.length < signature.length) {
            throw new NotEnoughArgumentsException(signature.length, args.length);
        }

        val argumentInstances = new TypedArgument<?>[signature.length];

        for (var i = 0; i < signature.length; i++) {
            val typedArg = signature[i].get();
            val rawArg = args[i];
            val typeName = typeNameMap.get(typedArg.getType());

            if (typeName == null) {
                continue;
            }

            try {
                typedArg.parse(rawArg);
                argumentInstances[i] = typedArg;
            } catch (final Exception e) {
                throw CommandArgumentParseException.of(name, i, typeName, typedArg.getType(), rawArg, "invalid argument");
            }
        }

        ctx.setTypedArgumentCache(argumentInstances);
    }

    public @NotNull Set<String> tabComplete(final @NonNull String commandFullName,
                                            final @NonNull String @NotNull [] args) {
        if (args.length < 1) {
            return Collections.emptySet();
        }

        val signature = bakedMethodSignatures.get(commandFullName);

        if (signature == null) {
            return Collections.emptySet();
        }

        var currentIndex = args.length - 1;

        if (currentIndex >= signature.length) {
            return Collections.emptySet();
        }

        val typedArg = signature[currentIndex].get();

        return new LinkedHashSet<>(typedArg.tabComplete(args[currentIndex]));
    }

//    public void checkArguments(final @NonNull CommandContext ctx) throws CommandArgumentException {
//        val name = ctx.getWrapper().getFullName();
//        val args = ctx.getArguments();
//        val signature = bakedMethodSignatures.get(name);
//
//        if (signature == null) {
//            return;
//        }
//
//        if (args.length < signature.length) {
//            throw CommandArgumentException.of(name, "Argument length is shorter than the command's signature length! [{} < {}]", args.length, signature.length);
//        }
//
//        // sig length not args since we drop all the following args
//        for (var i = 0; i < signature.length; i++) {
//            val typedArg = signature[i];
//            val arg = args[i];
//
//            if (typedArg == null || arg == null) {
//                continue;
//            }
//
//            try {
//                typedArg.parse(arg);
//            } catch (final NumberFormatException e) {
//                throw CommandArgumentParseException.of(name, "Invalid argument type!", i, "", typedArg);
//            }
//        }
//    }

    // argument caching with execution id
//    private void cacheArgument(final String commandName, final TypedArgument<?> arg) {
//        val list = argumentCache.getOrDefault()
//    }

}
