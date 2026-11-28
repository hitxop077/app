package Fn;

import En.JmXmcSi;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements U080F {
        public final JmXmcSi eszJ2B0a;

        public AAnYcst(JmXmcSi view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.eszJ2B0a = view;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final JmXmcSi eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Emit(view=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements U080F {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        public int hashCode() {
            return 249412907;
        }

        public String toString() {
            return SDKConstants.GA_NATIVE_DROP;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements U080F {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return -825691611;
        }

        public String toString() {
            return "NotHandled";
        }
    }
}
