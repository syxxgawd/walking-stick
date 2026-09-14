package net.mexish.libs.command.argument;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import net.mexish.libs.command.exception.CommandArgumentParseException;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@SuppressWarnings("all")
@Getter
public abstract class TypedArgument<T> {
    Class<T> type;

    public abstract T get();

    public abstract void set(T value);

    public abstract T parse(String value) throws CommandArgumentParseException;

    /**
     * @param input The partial string typed so far
     * @return Set of suggestions
     */
    public Set<String> tabComplete(final @NotNull String input) {
        return Collections.emptySet();
    }

}
