package io.github.kiber2009.plugin.guide;

import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.Objects;

public class NamespacedKeyPersistentDataType implements PersistentDataType<String, NamespacedKey> {
    public static final NamespacedKeyPersistentDataType INSTANCE = new NamespacedKeyPersistentDataType();

    private NamespacedKeyPersistentDataType() {
    }

    @Override
    public @NotNull Class<String> getPrimitiveType() {
        return String.class;
    }

    @Override
    public @NotNull Class<NamespacedKey> getComplexType() {
        return NamespacedKey.class;
    }

    @Override
    public @NonNull String toPrimitive(final @NonNull NamespacedKey complex,
                                       final @NotNull PersistentDataAdapterContext context) {
        return complex.asString();
    }

    @Override
    public @NonNull NamespacedKey fromPrimitive(final @NonNull String primitive,
                                                final @NotNull PersistentDataAdapterContext context) {
        return Objects.requireNonNull(NamespacedKey.fromString(primitive));
    }
}
