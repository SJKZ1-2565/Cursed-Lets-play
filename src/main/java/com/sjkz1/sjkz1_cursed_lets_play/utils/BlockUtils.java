package com.sjkz1.sjkz1_cursed_lets_play.utils;

import net.minecraft.Util;
import org.jetbrains.annotations.Nullable;

public class BlockUtils {
    public static <T> T getRelative(Iterable<T> iterable, @Nullable T object, boolean bl) {
        return bl ? Util.findNextInIterable(iterable, object) : Util.findPreviousInIterable(iterable, object);
    }
}
