package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LuF0Mbnr {
    public static boolean aXYSYCVY(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        com.google.common.base.O5Z56VT6.uYRSwDm(comparator);
        com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = eszJ2B0a((SortedSet) iterable);
        } else {
            if (!(iterable instanceof TeLT1)) {
                return false;
            }
            comparator2 = ((TeLT1) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }

    public static Comparator eszJ2B0a(SortedSet sortedSet) {
        Comparator comparator = sortedSet.comparator();
        return comparator == null ? TYys0Y.natural() : comparator;
    }
}
