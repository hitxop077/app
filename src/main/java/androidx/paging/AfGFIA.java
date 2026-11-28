package androidx.paging;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AfGFIA {
    public static final AfGFIA eszJ2B0a = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.recyclerview.widget.NUIvmoc {
        public static final C0636MY3jR rjljd6i = new C0636MY3jR(null);
        public final EY5bX aXYSYCVY;
        public int dUI84;
        public final androidx.recyclerview.widget.NUIvmoc eLbhX59K;
        public final EY5bX eszJ2B0a;
        public int ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public int zDWsfFRp;

        /* JADX INFO: renamed from: androidx.paging.AfGFIA$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0636MY3jR {
            public /* synthetic */ C0636MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0636MY3jR() {
            }
        }

        public MY3jR(EY5bX oldList, EY5bX newList, androidx.recyclerview.widget.NUIvmoc callback) {
            Intrinsics.checkNotNullParameter(oldList, "oldList");
            Intrinsics.checkNotNullParameter(newList, "newList");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.eszJ2B0a = oldList;
            this.aXYSYCVY = newList;
            this.eLbhX59K = callback;
            this.zDWsfFRp = oldList.eLbhX59K();
            this.ivfTYNl = oldList.zDWsfFRp();
            this.osx7Pl0E = oldList.eszJ2B0a();
            this.dUI84 = 1;
            this.oZ7qYn = 1;
        }

        @Override // androidx.recyclerview.widget.NUIvmoc
        public void aXYSYCVY(int i10, int i11) {
            if (!dUI84(i10, i11) && !oZ7qYn(i10, i11)) {
                this.eLbhX59K.aXYSYCVY(i10 + this.zDWsfFRp, i11);
            }
            this.osx7Pl0E -= i11;
        }

        public final boolean dUI84(int i10, int i11) {
            if (i10 + i11 < this.osx7Pl0E || this.oZ7qYn == 3) {
                return false;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(this.aXYSYCVY.zDWsfFRp() - this.ivfTYNl, i11), 0);
            int i12 = i11 - iCoerceAtLeast;
            if (iCoerceAtLeast > 0) {
                this.oZ7qYn = 2;
                this.eLbhX59K.eLbhX59K(this.zDWsfFRp + i10, iCoerceAtLeast, VVpVRy.ITEM_TO_PLACEHOLDER);
                this.ivfTYNl += iCoerceAtLeast;
            }
            if (i12 <= 0) {
                return true;
            }
            this.eLbhX59K.aXYSYCVY(i10 + iCoerceAtLeast + this.zDWsfFRp, i12);
            return true;
        }

        @Override // androidx.recyclerview.widget.NUIvmoc
        public void eLbhX59K(int i10, int i11, Object obj) {
            this.eLbhX59K.eLbhX59K(i10 + this.zDWsfFRp, i11, obj);
        }

        @Override // androidx.recyclerview.widget.NUIvmoc
        public void eszJ2B0a(int i10, int i11) {
            if (!ivfTYNl(i10, i11) && !osx7Pl0E(i10, i11)) {
                this.eLbhX59K.eszJ2B0a(i10 + this.zDWsfFRp, i11);
            }
            this.osx7Pl0E += i11;
        }

        public final boolean ivfTYNl(int i10, int i11) {
            if (i10 < this.osx7Pl0E || this.oZ7qYn == 2) {
                return false;
            }
            int iMin = Math.min(i11, this.ivfTYNl);
            if (iMin > 0) {
                this.oZ7qYn = 3;
                this.eLbhX59K.eLbhX59K(this.zDWsfFRp + i10, iMin, VVpVRy.PLACEHOLDER_TO_ITEM);
                this.ivfTYNl -= iMin;
            }
            int i12 = i11 - iMin;
            if (i12 <= 0) {
                return true;
            }
            this.eLbhX59K.eszJ2B0a(i10 + iMin + this.zDWsfFRp, i12);
            return true;
        }

        public final boolean oZ7qYn(int i10, int i11) {
            if (i10 > 0 || this.dUI84 == 3) {
                return false;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(this.aXYSYCVY.eLbhX59K() - this.zDWsfFRp, i11), 0);
            int i12 = i11 - iCoerceAtLeast;
            if (i12 > 0) {
                this.eLbhX59K.aXYSYCVY(this.zDWsfFRp, i12);
            }
            if (iCoerceAtLeast <= 0) {
                return true;
            }
            this.dUI84 = 2;
            this.eLbhX59K.eLbhX59K(this.zDWsfFRp, iCoerceAtLeast, VVpVRy.ITEM_TO_PLACEHOLDER);
            this.zDWsfFRp += iCoerceAtLeast;
            return true;
        }

        public final boolean osx7Pl0E(int i10, int i11) {
            if (i10 > 0 || this.dUI84 == 2) {
                return false;
            }
            int iMin = Math.min(i11, this.zDWsfFRp);
            if (iMin > 0) {
                this.dUI84 = 3;
                this.eLbhX59K.eLbhX59K((0 - iMin) + this.zDWsfFRp, iMin, VVpVRy.PLACEHOLDER_TO_ITEM);
                this.zDWsfFRp -= iMin;
            }
            int i12 = i11 - iMin;
            if (i12 <= 0) {
                return true;
            }
            this.eLbhX59K.eszJ2B0a(this.zDWsfFRp, i12);
            return true;
        }

        public final void qLLw0g() {
            int iMin = Math.min(this.eszJ2B0a.zDWsfFRp(), this.ivfTYNl);
            int iZDWsfFRp = this.aXYSYCVY.zDWsfFRp();
            int i10 = this.ivfTYNl;
            int i11 = iZDWsfFRp - i10;
            int i12 = this.zDWsfFRp + this.osx7Pl0E + i10;
            int i13 = i12 - iMin;
            boolean z10 = i13 != this.eszJ2B0a.aXYSYCVY() - iMin;
            if (i11 > 0) {
                this.eLbhX59K.eszJ2B0a(i12, i11);
            } else if (i11 < 0) {
                this.eLbhX59K.aXYSYCVY(i12 + i11, -i11);
                iMin += i11;
            }
            if (iMin > 0 && z10) {
                this.eLbhX59K.eLbhX59K(i13, iMin, VVpVRy.PLACEHOLDER_POSITION_CHANGE);
            }
            this.ivfTYNl = this.aXYSYCVY.zDWsfFRp();
        }

        public final void rjljd6i() {
            int iMin = Math.min(this.eszJ2B0a.eLbhX59K(), this.zDWsfFRp);
            int iELbhX59K = this.aXYSYCVY.eLbhX59K() - this.zDWsfFRp;
            if (iELbhX59K > 0) {
                if (iMin > 0) {
                    this.eLbhX59K.eLbhX59K(0, iMin, VVpVRy.PLACEHOLDER_POSITION_CHANGE);
                }
                this.eLbhX59K.eszJ2B0a(0, iELbhX59K);
            } else if (iELbhX59K < 0) {
                this.eLbhX59K.aXYSYCVY(0, -iELbhX59K);
                int i10 = iMin + iELbhX59K;
                if (i10 > 0) {
                    this.eLbhX59K.eLbhX59K(0, i10, VVpVRy.PLACEHOLDER_POSITION_CHANGE);
                }
            }
            this.zDWsfFRp = this.aXYSYCVY.eLbhX59K();
        }

        @Override // androidx.recyclerview.widget.NUIvmoc
        public void zDWsfFRp(int i10, int i11) {
            androidx.recyclerview.widget.NUIvmoc nUIvmoc = this.eLbhX59K;
            int i12 = this.zDWsfFRp;
            nUIvmoc.zDWsfFRp(i10 + i12, i11 + i12);
        }

        public final void zPJpxWz() {
            rjljd6i();
            qLLw0g();
        }
    }

    public final void eszJ2B0a(EY5bX oldList, EY5bX newList, androidx.recyclerview.widget.NUIvmoc callback, ZKBAd diffResult) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        MY3jR mY3jR = new MY3jR(oldList, newList, callback);
        diffResult.eszJ2B0a().eLbhX59K(mY3jR);
        mY3jR.zPJpxWz();
    }
}
