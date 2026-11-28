package net.one97.paytm.passbook.tags.v3.domain;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface RkdvoZ {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RkdvoZ {
        public final p597th.AAnYcst eszJ2B0a;

        public AAnYcst(p597th.AAnYcst response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.eszJ2B0a = response;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final p597th.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "HandleSaveTagResponse(response=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RkdvoZ {
        public final Oh.RFQ3AA8 eszJ2B0a;

        public MY3jR(Oh.RFQ3AA8 viewState) {
            Intrinsics.checkNotNullParameter(viewState, "viewState");
            this.eszJ2B0a = viewState;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final Oh.RFQ3AA8 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "HandleFetchTagState(viewState=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RkdvoZ {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof N1vNRFSd);
        }

        public int hashCode() {
            return 1977059607;
        }

        public String toString() {
            return "ShowNetworkError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RkdvoZ {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return 924855709;
        }

        public String toString() {
            return "OnDismissClick";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RkdvoZ {
        public final net.one97.paytm.passbook.tags.v3.AAnYcst eszJ2B0a;

        public XbU7b(net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a);
        }

        public final net.one97.paytm.passbook.tags.v3.AAnYcst eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst = this.eszJ2B0a;
            if (aAnYcst == null) {
                return 0;
            }
            return aAnYcst.hashCode();
        }

        public String toString() {
            return "TagSavedSuccessfully(tag=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RkdvoZ {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final boolean zDWsfFRp;

        public LNd998w(String action, String str, String str2, boolean z10) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.eszJ2B0a = action;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = z10;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && this.zDWsfFRp == lNd998w.zDWsfFRp;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "SendPulseEvent(action=" + this.eszJ2B0a + ", label4=" + this.aXYSYCVY + ", label5=" + this.eLbhX59K + ", labelsNeeded=" + this.zDWsfFRp + ")";
        }

        public final boolean zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public /* synthetic */ LNd998w(String str, String str2, String str3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? true : z10);
        }
    }
}
