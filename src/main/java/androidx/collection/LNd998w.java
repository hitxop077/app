package androidx.collection;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final int aXYSYCVY(AAnYcst aAnYcst, int i10) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        try {
            return z4fg5.MY3jR.eszJ2B0a(aAnYcst.dUI84(), aAnYcst.q1ORKN(), i10);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int eLbhX59K(AAnYcst aAnYcst, Object obj, int i10) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        int iQ1ORKN = aAnYcst.q1ORKN();
        if (iQ1ORKN == 0) {
            return -1;
        }
        int iAXYSYCVY = aXYSYCVY(aAnYcst, i10);
        if (iAXYSYCVY < 0 || Intrinsics.areEqual(obj, aAnYcst.ivfTYNl()[iAXYSYCVY])) {
            return iAXYSYCVY;
        }
        int i11 = iAXYSYCVY + 1;
        while (i11 < iQ1ORKN && aAnYcst.dUI84()[i11] == i10) {
            if (Intrinsics.areEqual(obj, aAnYcst.ivfTYNl()[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iAXYSYCVY - 1; i12 >= 0 && aAnYcst.dUI84()[i12] == i10; i12--) {
            if (Intrinsics.areEqual(obj, aAnYcst.ivfTYNl()[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    public static final void eszJ2B0a(AAnYcst aAnYcst, int i10) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        aAnYcst.sMxPLer(new int[i10]);
        aAnYcst.mTWLV(new Object[i10]);
    }

    public static final int zDWsfFRp(AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        return eLbhX59K(aAnYcst, null, 0);
    }
}
