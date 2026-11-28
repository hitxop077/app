package nuw20tz;

import android.util.Rational;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class OTtpwH {
    public Rational aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Rational aXYSYCVY;
        public final int eLbhX59K;
        public int eszJ2B0a = 1;
        public int zDWsfFRp = 0;

        public MY3jR(Rational rational, int i10) {
            this.aXYSYCVY = rational;
            this.eLbhX59K = i10;
        }

        public MY3jR aXYSYCVY(int i10) {
            this.zDWsfFRp = i10;
            return this;
        }

        public MY3jR eLbhX59K(int i10) {
            this.eszJ2B0a = i10;
            return this;
        }

        public OTtpwH eszJ2B0a() {
            wodoxfe.HicDZW.oZ7qYn(this.aXYSYCVY, "The crop aspect ratio must be set.");
            return new OTtpwH(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }
    }

    public OTtpwH(int i10, Rational rational, int i11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = rational;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
    }

    public int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public Rational eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
