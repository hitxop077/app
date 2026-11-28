package p094d0;

import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static volatile MY3jR eLbhX59K;
    public boolean aXYSYCVY;
    public final RFQ3AA8 eszJ2B0a;

    public MY3jR(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY = false;
        this.eszJ2B0a = rfq3aa8 == null ? RFQ3AA8.eLbhX59K() : rfq3aa8;
    }

    public static MY3jR ivfTYNl() {
        if (eLbhX59K == null) {
            synchronized (MY3jR.class) {
                try {
                    if (eLbhX59K == null) {
                        eLbhX59K = new MY3jR();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eLbhX59K;
    }

    public void aXYSYCVY(String str, Object... objArr) {
        if (this.aXYSYCVY) {
            this.eszJ2B0a.eszJ2B0a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void dUI84(String str, Object... objArr) {
        if (this.aXYSYCVY) {
            this.eszJ2B0a.zDWsfFRp(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void eLbhX59K(String str) {
        if (this.aXYSYCVY) {
            this.eszJ2B0a.aXYSYCVY(str);
        }
    }

    public void eszJ2B0a(String str) {
        if (this.aXYSYCVY) {
            this.eszJ2B0a.eszJ2B0a(str);
        }
    }

    public boolean oZ7qYn() {
        return this.aXYSYCVY;
    }

    public void osx7Pl0E(String str) {
        if (this.aXYSYCVY) {
            this.eszJ2B0a.zDWsfFRp(str);
        }
    }

    public void qLLw0g(String str, Object... objArr) {
        if (this.aXYSYCVY) {
            this.eszJ2B0a.ivfTYNl(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void rjljd6i(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public void zDWsfFRp(String str, Object... objArr) {
        if (this.aXYSYCVY) {
            this.eszJ2B0a.aXYSYCVY(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void zPJpxWz(String str) {
        if (this.aXYSYCVY) {
            this.eszJ2B0a.ivfTYNl(str);
        }
    }

    public MY3jR() {
        this(null);
    }
}
