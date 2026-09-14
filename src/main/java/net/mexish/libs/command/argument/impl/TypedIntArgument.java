package net.mexish.libs.command.argument.impl;

import lombok.*;
import lombok.experimental.FieldDefaults;
import net.mexish.libs.command.argument.TypedArgument;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE)
public final class TypedIntArgument extends TypedArgument<Integer> {
    int value;

    public TypedIntArgument() {
        super(int.class);
    }

    @Override
    public Integer get() {
        return value;
    }

    @Override
    public void set(final @NonNull Integer value) {
        this.value = value;
    }

    @Contract(pure = true)
    @SneakyThrows
    @Override
    public @NotNull Integer parse(final @NonNull String value) {
        val parsed = Integer.parseInt(value);
        set(parsed);
        return parsed;
    }

    @Contract(value = "_ -> new", pure = true)
    @Override
    public @NotNull @Unmodifiable Set<String> tabComplete(final @NonNull String input) {
        return Set.of("0");
    }
}
