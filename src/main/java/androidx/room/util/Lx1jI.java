package androidx.room.util;

import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class Lx1jI {
    public static final void aXYSYCVY(HashMap map, boolean z10, Function1 fetchBlock) {
        int i10;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(fetchBlock, "fetchBlock");
        HashMap map2 = new HashMap(999);
        Iterator it2 = map.keySet().iterator();
        loop0: while (true) {
            i10 = 0;
            do {
                if (!it2.hasNext()) {
                    break loop0;
                }
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (z10) {
                    map2.put(next, map.get(next));
                } else {
                    map2.put(next, null);
                }
                i10++;
            } while (i10 != 999);
            fetchBlock.invoke(map2);
            if (!z10) {
                map.putAll(map2);
            }
            map2.clear();
        }
        if (i10 > 0) {
            fetchBlock.invoke(map2);
            if (z10) {
                return;
            }
            map.putAll(map2);
        }
    }

    public static final void eszJ2B0a(androidx.collection.MY3jR map, boolean z10, Function1 fetchBlock) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(fetchBlock, "fetchBlock");
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR(999);
        int size = map.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (z10) {
                mY3jR.put(map.zPJpxWz(i10), map.uYRSwDm(i10));
            } else {
                mY3jR.put(map.zPJpxWz(i10), null);
            }
            i10++;
            i11++;
            if (i11 == 999) {
                fetchBlock.invoke(mY3jR);
                if (!z10) {
                    map.putAll(mY3jR);
                }
                mY3jR.clear();
                i11 = 0;
            }
        }
        if (i11 > 0) {
            fetchBlock.invoke(mY3jR);
            if (z10) {
                return;
            }
            map.putAll(mY3jR);
        }
    }
}
