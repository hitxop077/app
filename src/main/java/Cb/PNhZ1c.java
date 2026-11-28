package Cb;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PNhZ1c {
    public static final int aXYSYCVY(Ab.XbU7b xbU7b, Ab.XbU7b[] typeParams) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        int iHashCode = (xbU7b.oZ7qYn().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable iterableEszJ2B0a = Ab.HicDZW.eszJ2B0a(xbU7b);
        Iterator it2 = iterableEszJ2B0a.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it2.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String strOZ7qYn = ((Ab.XbU7b) it2.next()).oZ7qYn();
            if (strOZ7qYn != null) {
                iHashCode3 = strOZ7qYn.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator it3 = iterableEszJ2B0a.iterator();
        while (it3.hasNext()) {
            int i12 = iHashCode2 * 31;
            Ab.VVpVRy kind = ((Ab.XbU7b) it3.next()).getKind();
            iHashCode2 = i12 + (kind != null ? kind.hashCode() : 0);
        }
        return (((iHashCode * 31) + i10) * 31) + iHashCode2;
    }

    public static final String eLbhX59K(final Ab.XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        return CollectionsKt.joinToString$default(RangesKt.until(0, xbU7b.ivfTYNl()), ", ", xbU7b.oZ7qYn() + '(', ")", 0, null, new Function1() { // from class: Cb.FtRxP0tp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.zDWsfFRp(xbU7b, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    public static final CharSequence zDWsfFRp(Ab.XbU7b xbU7b, int i10) {
        return xbU7b.osx7Pl0E(i10) + ": " + xbU7b.zDWsfFRp(i10).oZ7qYn();
    }
}
