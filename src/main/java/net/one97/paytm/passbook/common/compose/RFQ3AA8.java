package net.one97.paytm.passbook.common.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public final String eszJ2B0a;

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "onCTAClicked(deeplink=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        public int hashCode() {
            return -827241382;
        }

        public String toString() {
            return "OnDismissClick";
        }
    }
}
