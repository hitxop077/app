package p596tg;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements U080F {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return 1191581408;
        }

        public String toString() {
            return "Valid";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements U080F {
        public final String eszJ2B0a;

        public MY3jR(String messageResName) {
            Intrinsics.checkNotNullParameter(messageResName, "messageResName");
            this.eszJ2B0a = messageResName;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Invalid(messageResName=" + this.eszJ2B0a + ")";
        }
    }
}
