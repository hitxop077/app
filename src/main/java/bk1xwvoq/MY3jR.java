package bk1xwvoq;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return -2093724603;
        }

        public String toString() {
            return "Undefined";
        }
    }

    /* JADX INFO: renamed from: bk1xwvoq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0767MY3jR implements MY3jR {
        public final int eszJ2B0a;

        public /* synthetic */ C0767MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        public static int aXYSYCVY(int i10) {
            if (i10 > 0) {
                return i10;
            }
            throw new IllegalArgumentException("px must be > 0.");
        }

        public static boolean eLbhX59K(int i10, Object obj) {
            return (obj instanceof C0767MY3jR) && i10 == ((C0767MY3jR) obj).osx7Pl0E();
        }

        public static final /* synthetic */ C0767MY3jR eszJ2B0a(int i10) {
            return new C0767MY3jR(i10);
        }

        public static String ivfTYNl(int i10) {
            return "Pixels(px=" + i10 + ')';
        }

        public static int zDWsfFRp(int i10) {
            return Integer.hashCode(i10);
        }

        public boolean equals(Object obj) {
            return eLbhX59K(this.eszJ2B0a, obj);
        }

        public int hashCode() {
            return zDWsfFRp(this.eszJ2B0a);
        }

        public final /* synthetic */ int osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return ivfTYNl(this.eszJ2B0a);
        }
    }
}
