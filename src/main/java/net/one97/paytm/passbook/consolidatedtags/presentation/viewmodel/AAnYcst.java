package net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1743AAnYcst implements AAnYcst {
        public static final C1743AAnYcst eszJ2B0a = new C1743AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C1743AAnYcst);
        }

        public int hashCode() {
            return -176366267;
        }

        public String toString() {
            return "Empty";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements AAnYcst {
        public static final LNd998w eszJ2B0a = new LNd998w();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LNd998w);
        }

        public int hashCode() {
            return -23782604;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AAnYcst {
        public final boolean aXYSYCVY;
        public final Function0 eLbhX59K;
        public final String eszJ2B0a;
        public final Gh.MY3jR zDWsfFRp;

        public RFQ3AA8(String str, boolean z10, Function0 onRetry, Gh.MY3jR mY3jR) {
            Intrinsics.checkNotNullParameter(onRetry, "onRetry");
            this.eszJ2B0a = str;
            this.aXYSYCVY = z10;
            this.eLbhX59K = onRetry;
            this.zDWsfFRp = mY3jR;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final Function0 eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp);
        }

        public final Gh.MY3jR eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31;
            Gh.MY3jR mY3jR = this.zDWsfFRp;
            return iHashCode + (mY3jR != null ? mY3jR.hashCode() : 0);
        }

        public String toString() {
            return "Error(message=" + this.eszJ2B0a + ", isRetryable=" + this.aXYSYCVY + ", onRetry=" + this.eLbhX59K + ", errorType=" + this.zDWsfFRp + ")";
        }

        public final boolean zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b eszJ2B0a;
        public final int ivfTYNl;
        public final boolean osx7Pl0E;
        public final boolean zDWsfFRp;

        public MY3jR(net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b computed, boolean z10, boolean z11, boolean z12, int i10, boolean z13) {
            Intrinsics.checkNotNullParameter(computed, "computed");
            this.eszJ2B0a = computed;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
            this.zDWsfFRp = z12;
            this.ivfTYNl = i10;
            this.osx7Pl0E = z13;
        }

        public final net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final int eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl && this.osx7Pl0E == mY3jR.osx7Pl0E;
        }

        public final boolean eszJ2B0a() {
            return this.osx7Pl0E;
        }

        public int hashCode() {
            return (((((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Integer.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E);
        }

        public final boolean ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final boolean osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "Content(computed=" + this.eszJ2B0a + ", useOption2=" + this.aXYSYCVY + ", showExtraRows=" + this.eLbhX59K + ", showSetSpendLimitCta=" + this.zDWsfFRp + ", overallBudget=" + this.ivfTYNl + ", budgetEditable=" + this.osx7Pl0E + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eLbhX59K;
        }

        public /* synthetic */ MY3jR(net.one97.paytm.passbook.consolidatedtags.domain.usecase.XbU7b xbU7b, boolean z10, boolean z11, boolean z12, int i10, boolean z13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(xbU7b, z10, z11, z12, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? false : z13);
        }
    }
}
