package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ROakya {
    public static boolean aXYSYCVY(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof Q5YIo) {
            collection = ((Q5YIo) collection).zza();
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            return eLbhX59K(set, collection.iterator());
        }
        Iterator it2 = set.iterator();
        collection.getClass();
        boolean z10 = false;
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean eLbhX59K(Set set, Iterator it2) {
        boolean zRemove = false;
        while (it2.hasNext()) {
            zRemove |= set.remove(it2.next());
        }
        return zRemove;
    }

    public static int eszJ2B0a(Set set) {
        Iterator it2 = set.iterator();
        int iHashCode = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }
}
