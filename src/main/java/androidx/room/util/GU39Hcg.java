package androidx.room.util;

import androidx.room.Qq2TyU2J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static final List aXYSYCVY(Qq2TyU2J.N1vNRFSd n1vNRFSd, int i10, int i11) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        if (i10 == i11) {
            return CollectionsKt.emptyList();
        }
        return eLbhX59K(n1vNRFSd, new ArrayList(), i11 > i10, i10, i11);
    }

    public static final List eLbhX59K(Qq2TyU2J.N1vNRFSd n1vNRFSd, List list, boolean z10, int i10, int i11) {
        int iIntValue;
        boolean z11;
        while (true) {
            if (z10) {
                if (i10 >= i11) {
                    return list;
                }
            } else if (i10 <= i11) {
                return list;
            }
            Pair pairOsx7Pl0E = z10 ? n1vNRFSd.osx7Pl0E(i10) : n1vNRFSd.dUI84(i10);
            if (pairOsx7Pl0E == null) {
                return null;
            }
            Map map = (Map) pairOsx7Pl0E.component1();
            Iterator it2 = ((Iterable) pairOsx7Pl0E.component2()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    iIntValue = i10;
                    z11 = false;
                    break;
                }
                iIntValue = ((Number) it2.next()).intValue();
                if (!z10) {
                    if (i11 <= iIntValue && iIntValue < i10) {
                        Object obj = map.get(Integer.valueOf(iIntValue));
                        Intrinsics.checkNotNull(obj);
                        list.add(obj);
                        z11 = true;
                        break;
                    }
                } else if (i10 + 1 <= iIntValue && iIntValue <= i11) {
                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                    Intrinsics.checkNotNull(obj2);
                    list.add(obj2);
                    z11 = true;
                    break;
                }
            }
            if (!z11) {
                return null;
            }
            i10 = iIntValue;
        }
    }

    public static final boolean eszJ2B0a(Qq2TyU2J.N1vNRFSd n1vNRFSd, int i10, int i11) {
        Intrinsics.checkNotNullParameter(n1vNRFSd, "<this>");
        Map mapIvfTYNl = n1vNRFSd.ivfTYNl();
        if (!mapIvfTYNl.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        Map mapEmptyMap = (Map) mapIvfTYNl.get(Integer.valueOf(i10));
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return mapEmptyMap.containsKey(Integer.valueOf(i11));
    }

    public static final boolean zDWsfFRp(androidx.room.XbU7b xbU7b, int i10, int i11) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        if (i10 > i11 && xbU7b.q1ORKN) {
            return false;
        }
        Set setELbhX59K = xbU7b.eLbhX59K();
        return xbU7b.qLLw0g && (setELbhX59K == null || !setELbhX59K.contains(Integer.valueOf(i10)));
    }
}
