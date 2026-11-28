package net.one97.paytm.upi.onboarding.profile.adhaar.presentation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ROakya {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ROakya {
        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

        public AAnYcst(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            super(null);
            this.eszJ2B0a = n1vNRFSd;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            if (n1vNRFSd == null) {
                return 0;
            }
            return n1vNRFSd.hashCode();
        }

        public String toString() {
            return "PinSetMFailed(error=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ROakya {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ROakya {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }
    }

    public /* synthetic */ ROakya(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ROakya() {
    }
}
