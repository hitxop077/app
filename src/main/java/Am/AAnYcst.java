package Am;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: Am.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0005AAnYcst implements AAnYcst {
        public static final C0005AAnYcst eszJ2B0a = new C0005AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C0005AAnYcst);
        }

        public int hashCode() {
            return 1988165994;
        }

        public String toString() {
            return "NoPermission";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final String eszJ2B0a;

        public MY3jR(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.eszJ2B0a = msg;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Error(msg=" + this.eszJ2B0a + ")";
        }
    }
}
