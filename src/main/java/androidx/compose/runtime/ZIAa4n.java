package androidx.compose.runtime;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZIAa4n {
    public final androidx.collection.I1KGSb0S eszJ2B0a;

    public /* synthetic */ ZIAa4n(androidx.collection.I1KGSb0S i1KGSb0S) {
        this.eszJ2B0a = i1KGSb0S;
    }

    public static String dUI84(androidx.collection.I1KGSb0S i1KGSb0S) {
        return "MutableScatterMultiMap(map=" + i1KGSb0S + ')';
    }

    public static boolean eLbhX59K(androidx.collection.I1KGSb0S i1KGSb0S, Object obj) {
        return (obj instanceof ZIAa4n) && Intrinsics.areEqual(i1KGSb0S, ((ZIAa4n) obj).oZ7qYn());
    }

    public static final /* synthetic */ ZIAa4n eszJ2B0a(androidx.collection.I1KGSb0S i1KGSb0S) {
        return new ZIAa4n(i1KGSb0S);
    }

    public static final Object ivfTYNl(androidx.collection.I1KGSb0S i1KGSb0S, Object obj) {
        Object objELbhX59K = i1KGSb0S.eLbhX59K(obj);
        if (objELbhX59K == null) {
            return null;
        }
        if (TypeIntrinsics.isMutableList(objELbhX59K)) {
            List listAsMutableList = TypeIntrinsics.asMutableList(objELbhX59K);
            Object objRemove = listAsMutableList.remove(0);
            if (listAsMutableList.isEmpty()) {
                i1KGSb0S.mTWLV(obj);
            }
            objELbhX59K = objRemove;
        } else {
            i1KGSb0S.mTWLV(obj);
        }
        Intrinsics.checkNotNull(objELbhX59K, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
        return objELbhX59K;
    }

    public static int zDWsfFRp(androidx.collection.I1KGSb0S i1KGSb0S) {
        return i1KGSb0S.hashCode();
    }

    public boolean equals(Object obj) {
        return eLbhX59K(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return zDWsfFRp(this.eszJ2B0a);
    }

    public final /* synthetic */ androidx.collection.I1KGSb0S oZ7qYn() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return dUI84(this.eszJ2B0a);
    }

    public static final void osx7Pl0E(androidx.collection.I1KGSb0S i1KGSb0S, Object obj, Object obj2) {
        boolean z10;
        Object obj3;
        int iQ1ORKN = i1KGSb0S.q1ORKN(obj);
        if (iQ1ORKN < 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            obj3 = null;
        } else {
            obj3 = i1KGSb0S.eLbhX59K[iQ1ORKN];
        }
        if (obj3 != null) {
            if (TypeIntrinsics.isMutableList(obj3)) {
                Intrinsics.checkNotNull(obj3, gVZkz.WxGFTTfuAdEA);
                List listAsMutableList = TypeIntrinsics.asMutableList(obj3);
                listAsMutableList.add(obj2);
                obj2 = listAsMutableList;
            } else {
                obj2 = CollectionsKt.mutableListOf(obj3, obj2);
            }
        }
        if (z10) {
            int i10 = ~iQ1ORKN;
            i1KGSb0S.aXYSYCVY[i10] = obj;
            i1KGSb0S.eLbhX59K[i10] = obj2;
            return;
        }
        i1KGSb0S.eLbhX59K[iQ1ORKN] = obj2;
    }

    public static androidx.collection.I1KGSb0S aXYSYCVY(androidx.collection.I1KGSb0S i1KGSb0S) {
        return i1KGSb0S;
    }
}
