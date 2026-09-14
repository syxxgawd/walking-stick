package net.mexish.libs.command.argument.impl;

import lombok.*;
import lombok.experimental.FieldDefaults;
import net.mexish.libs.command.argument.TypedArgument;
import org.jetbrains.annotations.NotNull;

@FieldDefaults(level = AccessLevel.PRIVATE)
public final class TypedStringArgument extends TypedArgument<String> {
    String value;

    public TypedStringArgument() {
        super(String.class);
    }

    @Override
    public String get() {
        return value;
    }

    @Override
    public void set(final @NonNull String value) {
        this.value = value;
    }

    @Override
    public String parse(final @NonNull String value) {
        set(value);
        return value;
    }
}
