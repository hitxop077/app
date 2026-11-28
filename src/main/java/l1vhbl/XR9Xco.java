package l1vhbl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface XR9Xco {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements XR9Xco {
        public final MY3jR aXYSYCVY;
        public final long eszJ2B0a;

        public AAnYcst(long j10) {
            this(j10, 0L);
        }

        @Override // l1vhbl.XR9Xco
        public MY3jR eLbhX59K(long j10) {
            return this.aXYSYCVY;
        }

        @Override // l1vhbl.XR9Xco
        public long rjljd6i() {
            return this.eszJ2B0a;
        }

        @Override // l1vhbl.XR9Xco
        public boolean zDWsfFRp() {
            return false;
        }

        public AAnYcst(long j10, long j11) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = new MY3jR(j11 == 0 ? H8UuVVi.eLbhX59K : new H8UuVVi(0L, j11));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final H8UuVVi aXYSYCVY;
        public final H8UuVVi eszJ2B0a;

        public MY3jR(H8UuVVi h8UuVVi) {
            this(h8UuVVi, h8UuVVi);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && MY3jR.class == obj.getClass()) {
                MY3jR mY3jR = (MY3jR) obj;
                if (this.eszJ2B0a.equals(mY3jR.eszJ2B0a) && this.aXYSYCVY.equals(mY3jR.aXYSYCVY)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            String string;
            String strValueOf = String.valueOf(this.eszJ2B0a);
            if (this.eszJ2B0a.equals(this.aXYSYCVY)) {
                string = "";
            } else {
                String strValueOf2 = String.valueOf(this.aXYSYCVY);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 2);
                sb2.append(", ");
                sb2.append(strValueOf2);
                string = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 2 + String.valueOf(string).length());
            sb3.append("[");
            sb3.append(strValueOf);
            sb3.append(string);
            sb3.append("]");
            return sb3.toString();
        }

        public MY3jR(H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2) {
            this.eszJ2B0a = (H8UuVVi) t3jmd7k.MY3jR.ivfTYNl(h8UuVVi);
            this.aXYSYCVY = (H8UuVVi) t3jmd7k.MY3jR.ivfTYNl(h8UuVVi2);
        }
    }

    MY3jR eLbhX59K(long j10);

    long rjljd6i();

    boolean zDWsfFRp();
}
