package androidx.compose.ui.text;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {
    public static final int aXYSYCVY(List list, int i10) {
        byte b10;
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            AXWzg4r aXWzg4r = (AXWzg4r) list.get(i12);
            if (aXWzg4r.dUI84() > i10) {
                b10 = 1;
            } else {
                b10 = aXWzg4r.eLbhX59K() <= i10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i11 = i12 + 1;
            } else {
                if (b10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final int eLbhX59K(List list, float f10) {
        byte b10;
        if (f10 <= 0.0f) {
            return 0;
        }
        if (f10 >= ((AXWzg4r) CollectionsKt.last(list)).eszJ2B0a()) {
            return CollectionsKt.getLastIndex(list);
        }
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            AXWzg4r aXWzg4r = (AXWzg4r) list.get(i11);
            if (aXWzg4r.oZ7qYn() > f10) {
                b10 = 1;
            } else {
                b10 = aXWzg4r.eszJ2B0a() <= f10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int eszJ2B0a(List list, int i10) {
        byte b10;
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            AXWzg4r aXWzg4r = (AXWzg4r) list.get(i12);
            if (aXWzg4r.osx7Pl0E() > i10) {
                b10 = 1;
            } else {
                b10 = aXWzg4r.aXYSYCVY() <= i10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i11 = i12 + 1;
            } else {
                if (b10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final void zDWsfFRp(List list, long j10, Function1 function1) {
        int size = list.size();
        for (int iEszJ2B0a = eszJ2B0a(list, Kuh1mAB7.q1ORKN(j10)); iEszJ2B0a < size; iEszJ2B0a++) {
            AXWzg4r aXWzg4r = (AXWzg4r) list.get(iEszJ2B0a);
            if (aXWzg4r.osx7Pl0E() >= Kuh1mAB7.qLLw0g(j10)) {
                return;
            }
            if (aXWzg4r.osx7Pl0E() != aXWzg4r.aXYSYCVY()) {
                function1.invoke(aXWzg4r);
            }
        }
    }
}
