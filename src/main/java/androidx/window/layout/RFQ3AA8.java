package androidx.window.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface RFQ3AA8 extends androidx.window.layout.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final MY3jR aXYSYCVY = new MY3jR(null);
        public static final AAnYcst eLbhX59K = new AAnYcst("FLAT");
        public static final AAnYcst zDWsfFRp = new AAnYcst("HALF_OPENED");
        public final String eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public String toString() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final C0724MY3jR aXYSYCVY = new C0724MY3jR(null);
        public static final MY3jR eLbhX59K = new MY3jR("VERTICAL");
        public static final MY3jR zDWsfFRp = new MY3jR("HORIZONTAL");
        public final String eszJ2B0a;

        /* JADX INFO: renamed from: androidx.window.layout.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0724MY3jR {
            public /* synthetic */ C0724MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0724MY3jR() {
            }
        }

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        public String toString() {
            return this.eszJ2B0a;
        }
    }

    boolean aXYSYCVY();

    MY3jR eszJ2B0a();

    AAnYcst getState();
}
