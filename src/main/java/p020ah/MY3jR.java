package p020ah;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final ah.AAnYcst.MY3jR aXYSYCVY;
        public final Function1 eLbhX59K;
        public final net.one97.paytm.passbook.v2.util.AAnYcst eszJ2B0a;

        public AAnYcst(net.one97.paytm.passbook.v2.util.AAnYcst monthList, ah.AAnYcst.MY3jR mY3jR, Function1 onMonthSelected) {
            Intrinsics.checkNotNullParameter(monthList, "monthList");
            Intrinsics.checkNotNullParameter(onMonthSelected, "onMonthSelected");
            this.eszJ2B0a = monthList;
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = onMonthSelected;
        }

        public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst2, ah.AAnYcst.MY3jR mY3jR, Function1 function1, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aAnYcst2 = aAnYcst.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                mY3jR = aAnYcst.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                function1 = aAnYcst.eLbhX59K;
            }
            return aAnYcst.eszJ2B0a(aAnYcst2, mY3jR, function1);
        }

        public final net.one97.paytm.passbook.v2.util.AAnYcst eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final AAnYcst eszJ2B0a(net.one97.paytm.passbook.v2.util.AAnYcst monthList, ah.AAnYcst.MY3jR mY3jR, Function1 onMonthSelected) {
            Intrinsics.checkNotNullParameter(monthList, "monthList");
            Intrinsics.checkNotNullParameter(onMonthSelected, "onMonthSelected");
            return new AAnYcst(monthList, mY3jR, onMonthSelected);
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            ah.AAnYcst.MY3jR mY3jR = this.aXYSYCVY;
            return ((iHashCode + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31) + this.eLbhX59K.hashCode();
        }

        public final ah.AAnYcst.MY3jR ivfTYNl() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "MonthList(monthList=" + this.eszJ2B0a + ", selectedMonth=" + this.aXYSYCVY + ", onMonthSelected=" + this.eLbhX59K + ")";
        }

        public final Function1 zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: renamed from: ah.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0275MY3jR implements MY3jR {
        public static final C0275MY3jR eszJ2B0a = new C0275MY3jR();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C0275MY3jR);
        }

        public int hashCode() {
            return -580099235;
        }

        public String toString() {
            return "Loading";
        }
    }
}
