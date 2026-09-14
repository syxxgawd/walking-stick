package net.mexish.libs.command.exception;

import lombok.*;
import lombok.experimental.FieldDefaults;

// fuck CommandArgumentException todo get rid of it split into different ones
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Data
public final class NotEnoughArgumentsException extends RuntimeException {
    int expected;
    int provided;
}
