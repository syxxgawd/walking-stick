package net.mexish.libs.command.exception;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import net.mexish.libs.commons.util.Strings;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Getter
public final class CommandArgumentParseException extends CommandArgumentException {
    int idx;
    String argumentName;
    Class<?> validType;
    String rawArg;

    public CommandArgumentParseException(final String commandName,
                                         final String message,
                                         final int idx,
                                         final String argumentName,
                                         final Class<?> validType,
                                         final String rawArg) {
        super(commandName, message);
        this.idx = idx;
        this.argumentName = argumentName;
        this.validType = validType;
        this.rawArg = rawArg;
    }

    @Contract("_, _, _, _, _, _ -> new")
    public static @NotNull CommandArgumentParseException of(final @NonNull String commandName,
                                                            final int idx,
                                                            final @NonNull String argumentName,
                                                            final @NonNull Class<?> validType,
                                                            final @NonNull String rawArg,
                                                            final @NonNull String message) {
        return new CommandArgumentParseException(commandName, message, idx, argumentName, validType, rawArg);
    }

    public static @NotNull CommandArgumentParseException of(final @NonNull String commandName,
                                                            final int idx,
                                                            final @NonNull String argumentName,
                                                            final @NonNull Class<?> validType,
                                                            final @NonNull String rawArg,
                                                            final @NonNull String message,
                                                            final Object... o) {
        return of(commandName, idx, argumentName, validType, rawArg, Strings.fastFormatText(message, o));
    }

}
