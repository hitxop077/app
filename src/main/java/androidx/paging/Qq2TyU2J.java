package androidx.paging;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Qq2TyU2J {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.recyclerview.widget.JQAVH.AAnYcst {
        public final /* synthetic */ EY5bX aXYSYCVY;
        public final /* synthetic */ androidx.recyclerview.widget.JQAVH.XbU7b eLbhX59K;
        public final /* synthetic */ EY5bX eszJ2B0a;
        public final /* synthetic */ int ivfTYNl;
        public final /* synthetic */ int zDWsfFRp;

        public MY3jR(EY5bX eY5bX, EY5bX eY5bX2, androidx.recyclerview.widget.JQAVH.XbU7b xbU7b, int i10, int i11) {
            this.eszJ2B0a = eY5bX;
            this.aXYSYCVY = eY5bX2;
            this.eLbhX59K = xbU7b;
            this.zDWsfFRp = i10;
            this.ivfTYNl = i11;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areContentsTheSame(int i10, int i11) {
            Object objIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
            Object objIvfTYNl2 = this.aXYSYCVY.ivfTYNl(i11);
            if (objIvfTYNl == objIvfTYNl2) {
                return true;
            }
            return this.eLbhX59K.areContentsTheSame(objIvfTYNl, objIvfTYNl2);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areItemsTheSame(int i10, int i11) {
            Object objIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
            Object objIvfTYNl2 = this.aXYSYCVY.ivfTYNl(i11);
            if (objIvfTYNl == objIvfTYNl2) {
                return true;
            }
            return this.eLbhX59K.areItemsTheSame(objIvfTYNl, objIvfTYNl2);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public Object getChangePayload(int i10, int i11) {
            Object objIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
            Object objIvfTYNl2 = this.aXYSYCVY.ivfTYNl(i11);
            return objIvfTYNl == objIvfTYNl2 ? Boolean.TRUE : this.eLbhX59K.getChangePayload(objIvfTYNl, objIvfTYNl2);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getNewListSize() {
            return this.ivfTYNl;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getOldListSize() {
            return this.zDWsfFRp;
        }
    }

    public static final void aXYSYCVY(EY5bX eY5bX, androidx.recyclerview.widget.NUIvmoc callback, EY5bX newList, ZKBAd diffResult) {
        Intrinsics.checkNotNullParameter(eY5bX, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        if (diffResult.aXYSYCVY()) {
            AfGFIA.eszJ2B0a.eszJ2B0a(eY5bX, newList, callback, diffResult);
        } else {
            SFMiYa.eszJ2B0a.aXYSYCVY(callback, eY5bX, newList);
        }
    }

    public static final int eLbhX59K(EY5bX eY5bX, ZKBAd diffResult, EY5bX newList, int i10) {
        int iAXYSYCVY;
        Intrinsics.checkNotNullParameter(eY5bX, "<this>");
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        Intrinsics.checkNotNullParameter(newList, "newList");
        if (!diffResult.aXYSYCVY()) {
            return RangesKt.coerceIn(i10, (ClosedRange<Integer>) RangesKt.until(0, newList.aXYSYCVY()));
        }
        int iELbhX59K = i10 - eY5bX.eLbhX59K();
        int iEszJ2B0a = eY5bX.eszJ2B0a();
        if (iELbhX59K >= 0 && iELbhX59K < iEszJ2B0a) {
            for (int i11 = 0; i11 < 30; i11++) {
                int i12 = ((i11 / 2) * (i11 % 2 == 1 ? -1 : 1)) + iELbhX59K;
                if (i12 >= 0 && i12 < eY5bX.eszJ2B0a() && (iAXYSYCVY = diffResult.eszJ2B0a().aXYSYCVY(i12)) != -1) {
                    return iAXYSYCVY + newList.eLbhX59K();
                }
            }
        }
        return RangesKt.coerceIn(i10, (ClosedRange<Integer>) RangesKt.until(0, newList.aXYSYCVY()));
    }

    public static final ZKBAd eszJ2B0a(EY5bX eY5bX, EY5bX newList, androidx.recyclerview.widget.JQAVH.XbU7b diffCallback) {
        Intrinsics.checkNotNullParameter(eY5bX, "<this>");
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        MY3jR mY3jR = new MY3jR(eY5bX, newList, diffCallback, eY5bX.eszJ2B0a(), newList.eszJ2B0a());
        boolean z10 = true;
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdELbhX59K = androidx.recyclerview.widget.JQAVH.eLbhX59K(mY3jR, true);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdELbhX59K, "NullPaddedList<T>.comput…    },\n        true\n    )");
        Iterable iterableUntil = RangesKt.until(0, eY5bX.eszJ2B0a());
        if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
            z10 = false;
        } else {
            Iterator it2 = iterableUntil.iterator();
            while (it2.hasNext()) {
                if (n1vNRFSdELbhX59K.aXYSYCVY(((IntIterator) it2).nextInt()) != -1) {
                }
            }
            z10 = false;
        }
        return new ZKBAd(n1vNRFSdELbhX59K, z10);
    }
}
