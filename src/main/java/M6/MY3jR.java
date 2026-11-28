package M6;

import android.util.Size;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {

        /* JADX INFO: renamed from: M6.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0118MY3jR implements AAnYcst {
            public final int eszJ2B0a;

            public C0118MY3jR(int i10) {
                this.eszJ2B0a = i10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0118MY3jR) && this.eszJ2B0a == ((C0118MY3jR) obj).eszJ2B0a;
            }

            public final int eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Integer.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "CompensationIndex(value=" + this.eszJ2B0a + ")";
            }
        }
    }

    /* JADX INFO: renamed from: M6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0119MY3jR {
        public static Size aXYSYCVY(MY3jR mY3jR) {
            return null;
        }

        public static AAnYcst eszJ2B0a(MY3jR mY3jR) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {

        /* JADX INFO: renamed from: M6.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static final class C0120MY3jR implements RFQ3AA8 {
            public final float eszJ2B0a;

            public C0120MY3jR(float f10) {
                this.eszJ2B0a = f10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0120MY3jR) && Float.compare(this.eszJ2B0a, ((C0120MY3jR) obj).eszJ2B0a) == 0;
            }

            @Override // M6.MY3jR.RFQ3AA8
            public float getValue() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return Float.hashCode(this.eszJ2B0a);
            }

            public String toString() {
                return "Ratio(value=" + this.eszJ2B0a + ")";
            }
        }

        float getValue();
    }

    Size aXYSYCVY();

    Size eLbhX59K();

    RFQ3AA8 eszJ2B0a();

    AAnYcst zDWsfFRp();
}
