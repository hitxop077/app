package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class YcaGN implements H8UuVVi {
    public final androidx.collection.UvR31Td aXYSYCVY;
    public final Object[] eLbhX59K;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $first;
        final /* synthetic */ int $last;
        final /* synthetic */ androidx.collection.Qq2TyU2J $map;
        final /* synthetic */ YcaGN this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, int i11, androidx.collection.Qq2TyU2J qq2TyU2J, YcaGN ycaGN) {
            super(1);
            this.$first = i10;
            this.$last = i11;
            this.$map = qq2TyU2J;
            this.this$0 = ycaGN;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LNd998w.MY3jR) obj);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0039  */
        public final void invoke(LNd998w.MY3jR mY3jR) {
            Object objEszJ2B0a;
            Function1 key = ((U080F.MY3jR) mY3jR.eLbhX59K()).getKey();
            int iMax = Math.max(this.$first, mY3jR.aXYSYCVY());
            int iMin = Math.min(this.$last, (mY3jR.aXYSYCVY() + mY3jR.eszJ2B0a()) - 1);
            if (iMax > iMin) {
                return;
            }
            while (true) {
                if (key == null) {
                    objEszJ2B0a = O0DWnU.eszJ2B0a(iMax);
                } else {
                    objEszJ2B0a = key.invoke(Integer.valueOf(iMax - mY3jR.aXYSYCVY()));
                    if (objEszJ2B0a == null) {
                        objEszJ2B0a = O0DWnU.eszJ2B0a(iMax);
                    }
                }
                this.$map.jAM6dcNA(objEszJ2B0a, iMax);
                this.this$0.eLbhX59K[iMax - this.this$0.zDWsfFRp] = objEszJ2B0a;
                if (iMax == iMin) {
                    return;
                } else {
                    iMax++;
                }
            }
        }
    }

    public YcaGN(IntRange intRange, U080F u080f) {
        LNd998w lNd998wQ1ORKN = u080f.q1ORKN();
        int first = intRange.getFirst();
        if (first < 0) {
            throw new IllegalStateException("negative nearestRange.first");
        }
        int iMin = Math.min(intRange.getLast(), lNd998wQ1ORKN.aXYSYCVY() - 1);
        if (iMin < first) {
            this.aXYSYCVY = androidx.collection.O0DWnU.eszJ2B0a();
            this.eLbhX59K = new Object[0];
            this.zDWsfFRp = 0;
        } else {
            int i10 = (iMin - first) + 1;
            this.eLbhX59K = new Object[i10];
            this.zDWsfFRp = first;
            androidx.collection.Qq2TyU2J qq2TyU2J = new androidx.collection.Qq2TyU2J(i10);
            lNd998wQ1ORKN.eszJ2B0a(first, iMin, new MY3jR(first, iMin, qq2TyU2J, this));
            this.aXYSYCVY = qq2TyU2J;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.H8UuVVi
    public int getIndex(Object obj) {
        androidx.collection.UvR31Td uvR31Td = this.aXYSYCVY;
        int iEszJ2B0a = uvR31Td.eszJ2B0a(obj);
        if (iEszJ2B0a >= 0) {
            return uvR31Td.eLbhX59K[iEszJ2B0a];
        }
        return -1;
    }

    @Override // androidx.compose.foundation.lazy.layout.H8UuVVi
    public Object getKey(int i10) {
        Object[] objArr = this.eLbhX59K;
        int i11 = i10 - this.zDWsfFRp;
        if (i11 < 0 || i11 > ArraysKt.getLastIndex(objArr)) {
            return null;
        }
        return objArr[i11];
    }
}
