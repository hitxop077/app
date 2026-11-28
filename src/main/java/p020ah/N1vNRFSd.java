package p020ah;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements N1vNRFSd {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return 1605754303;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd {
        public final String aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;
        public final Function0 ivfTYNl;
        public final Gh.MY3jR zDWsfFRp;

        public MY3jR(int i10, String str, boolean z10, Gh.MY3jR mY3jR, Function0 onRetryClick) {
            Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = z10;
            this.zDWsfFRp = mY3jR;
            this.ivfTYNl = onRetryClick;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final Function0 eLbhX59K() {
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
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl);
        }

        public final Gh.MY3jR eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
            Gh.MY3jR mY3jR = this.zDWsfFRp;
            return ((iHashCode2 + (mY3jR != null ? mY3jR.hashCode() : 0)) * 31) + this.ivfTYNl.hashCode();
        }

        public String toString() {
            return "Error(statusCode=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isRetryable=" + this.eLbhX59K + ", errorType=" + this.zDWsfFRp + ", onRetryClick=" + this.ivfTYNl + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements N1vNRFSd {
        public final boolean aXYSYCVY;
        public MY3jR eLbhX59K;
        public final net.one97.paytm.passbook.v2.util.AAnYcst eszJ2B0a;
        public final Function0 zDWsfFRp;

        public RFQ3AA8(net.one97.paytm.passbook.v2.util.AAnYcst transactionList, boolean z10, MY3jR mY3jR, Function0 onBottomReached) {
            Intrinsics.checkNotNullParameter(transactionList, "transactionList");
            Intrinsics.checkNotNullParameter(onBottomReached, "onBottomReached");
            this.eszJ2B0a = transactionList;
            this.aXYSYCVY = z10;
            this.eLbhX59K = mY3jR;
            this.zDWsfFRp = onBottomReached;
        }

        public static /* synthetic */ RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, boolean z10, MY3jR mY3jR, Function0 function0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aAnYcst = rfq3aa8.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                z10 = rfq3aa8.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                mY3jR = rfq3aa8.eLbhX59K;
            }
            if ((i10 & 8) != 0) {
                function0 = rfq3aa8.zDWsfFRp;
            }
            return rfq3aa8.eszJ2B0a(aAnYcst, z10, mY3jR, function0);
        }

        public final MY3jR eLbhX59K() {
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

        public final RFQ3AA8 eszJ2B0a(net.one97.paytm.passbook.v2.util.AAnYcst transactionList, boolean z10, MY3jR mY3jR, Function0 onBottomReached) {
            Intrinsics.checkNotNullParameter(transactionList, "transactionList");
            Intrinsics.checkNotNullParameter(onBottomReached, "onBottomReached");
            return new RFQ3AA8(transactionList, z10, mY3jR, onBottomReached);
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31;
            MY3jR mY3jR = this.eLbhX59K;
            return ((iHashCode + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31) + this.zDWsfFRp.hashCode();
        }

        public final net.one97.paytm.passbook.v2.util.AAnYcst ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final boolean osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "TransactionList(transactionList=" + this.eszJ2B0a + ", isPageLoading=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ", onBottomReached=" + this.zDWsfFRp + ")";
        }

        public final Function0 zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public /* synthetic */ RFQ3AA8(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, boolean z10, MY3jR mY3jR, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(aAnYcst, z10, (i10 & 4) != 0 ? null : mY3jR, function0);
        }
    }
}
