package net.mexish.libs.command.argument.impl;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import lombok.val;
import net.mexish.libs.command.argument.TypedArgument;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE)
public final class TypedDoubleArgument extends TypedArgument<Double> {
    double value;

    public TypedDoubleArgument() {
        super(double.class);
    }

    @Override
    public Double get() {
        return value;
    }

    @Override
    public void set(final @NonNull Double value) {
        this.value = value;
    }

    @Override
    public @NotNull Double parse(final @NonNull String value) {
        val d = Double.parseDouble(value);
        set(d);
        return d;
    }

    @Contract(value = "_ -> new", pure = true)
    @Override
    public @NotNull @Unmodifiable Set<String> tabComplete(final @NotNull String input) {
        return Set.of("0.0");
    }

}
