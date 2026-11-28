package net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel;

import Nj.UpiRefreshAccountResponse;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends MY3jR {
        public final boolean eszJ2B0a;

        public LNd998w(boolean z10) {
            super(null);
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && this.eszJ2B0a == ((LNd998w) obj).eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "Progress(isLoading=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2055MY3jR extends MY3jR {
        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2055MY3jR(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.eszJ2B0a = error;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C2055MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C2055MY3jR) obj).eszJ2B0a);
        }

        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ChangePinError(error=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends MY3jR {
        public final String aXYSYCVY;
        public final List eLbhX59K;
        public final String eszJ2B0a;
        public final boolean ivfTYNl;
        public final p057bo.MY3jR zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String bankAcrName, String last4Digit, List options, p057bo.MY3jR mY3jR, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(bankAcrName, "bankAcrName");
            Intrinsics.checkNotNullParameter(last4Digit, "last4Digit");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(mY3jR, "default");
            this.eszJ2B0a = bankAcrName;
            this.aXYSYCVY = last4Digit;
            this.eLbhX59K = options;
            this.zDWsfFRp = mY3jR;
            this.ivfTYNl = z10;
        }

        public final p057bo.MY3jR aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && this.ivfTYNl == n1vNRFSd.ivfTYNl;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + Boolean.hashCode(this.ivfTYNl);
        }

        public final boolean ivfTYNl() {
            return this.ivfTYNl;
        }

        public String toString() {
            return "SetupPinOptionScreen(bankAcrName=" + this.eszJ2B0a + ", last4Digit=" + this.aXYSYCVY + ", options=" + this.eLbhX59K + ", default=" + this.zDWsfFRp + ", isChangePin=" + this.ivfTYNl + ")";
        }

        public final List zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public final UpiRefreshAccountResponse eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(UpiRefreshAccountResponse successModel) {
            super(null);
            Intrinsics.checkNotNullParameter(successModel, "successModel");
            this.eszJ2B0a = successModel;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final UpiRefreshAccountResponse eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ProceedSuccessEvent(successModel=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends MY3jR {
        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.eszJ2B0a = error;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a);
        }

        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowError(error=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
