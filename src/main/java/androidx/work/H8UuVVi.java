package androidx.work;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class H8UuVVi {
    public static volatile H8UuVVi aXYSYCVY = null;
    public static final int eLbhX59K = 20;
    public static final Object eszJ2B0a = new Object();

    public H8UuVVi(int i10) {
    }

    public static H8UuVVi ivfTYNl() {
        H8UuVVi h8UuVVi;
        synchronized (eszJ2B0a) {
            try {
                if (aXYSYCVY == null) {
                    aXYSYCVY = new MY3jR(3);
                }
                h8UuVVi = aXYSYCVY;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return h8UuVVi;
    }

    public static void oZ7qYn(H8UuVVi h8UuVVi) {
        synchronized (eszJ2B0a) {
            try {
                if (aXYSYCVY == null) {
                    aXYSYCVY = h8UuVVi;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String rjljd6i(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = eLbhX59K;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void aXYSYCVY(String str, String str2, Throwable th2);

    public abstract void dUI84(String str, String str2, Throwable th2);

    public abstract void eLbhX59K(String str, String str2);

    public abstract void eszJ2B0a(String str, String str2);

    public abstract void osx7Pl0E(String str, String str2);

    public abstract void q1ORKN(String str, String str2, Throwable th2);

    public abstract void qLLw0g(String str, String str2);

    public abstract void zDWsfFRp(String str, String str2, Throwable th2);

    public abstract void zPJpxWz(String str, String str2);

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends H8UuVVi {
        public final int zDWsfFRp;

        public MY3jR(int i10) {
            super(i10);
            this.zDWsfFRp = i10;
        }

        @Override // androidx.work.H8UuVVi
        public void eLbhX59K(String str, String str2) {
        }

        @Override // androidx.work.H8UuVVi
        public void eszJ2B0a(String str, String str2) {
        }

        @Override // androidx.work.H8UuVVi
        public void osx7Pl0E(String str, String str2) {
        }

        @Override // androidx.work.H8UuVVi
        public void qLLw0g(String str, String str2) {
        }

        @Override // androidx.work.H8UuVVi
        public void zPJpxWz(String str, String str2) {
        }

        @Override // androidx.work.H8UuVVi
        public void aXYSYCVY(String str, String str2, Throwable th2) {
        }

        @Override // androidx.work.H8UuVVi
        public void dUI84(String str, String str2, Throwable th2) {
        }

        @Override // androidx.work.H8UuVVi
        public void q1ORKN(String str, String str2, Throwable th2) {
        }

        @Override // androidx.work.H8UuVVi
        public void zDWsfFRp(String str, String str2, Throwable th2) {
        }
    }
}
