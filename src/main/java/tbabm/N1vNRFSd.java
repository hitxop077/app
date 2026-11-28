package tbabm;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public boolean eLbhX59K;
    public int osx7Pl0E;
    public boolean zDWsfFRp;
    public MY3jR eszJ2B0a = new MY3jR();
    public MY3jR aXYSYCVY = new MY3jR();
    public long ivfTYNl = -9223372036854775807L;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long aXYSYCVY;
        public final boolean[] dUI84 = new boolean[15];
        public long eLbhX59K;
        public long eszJ2B0a;
        public long ivfTYNl;
        public int oZ7qYn;
        public long osx7Pl0E;
        public long zDWsfFRp;

        public static int eLbhX59K(long j10) {
            return (int) (j10 % 15);
        }

        public long aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public void dUI84() {
            this.zDWsfFRp = 0L;
            this.ivfTYNl = 0L;
            this.osx7Pl0E = 0L;
            this.oZ7qYn = 0;
            Arrays.fill(this.dUI84, false);
        }

        public long eszJ2B0a() {
            long j10 = this.ivfTYNl;
            if (j10 == 0) {
                return 0L;
            }
            return this.osx7Pl0E / j10;
        }

        public boolean ivfTYNl() {
            return this.zDWsfFRp > 15 && this.oZ7qYn == 0;
        }

        public void osx7Pl0E(long j10) {
            long j11 = this.zDWsfFRp;
            if (j11 == 0) {
                this.eszJ2B0a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.eszJ2B0a;
                this.aXYSYCVY = j12;
                this.osx7Pl0E = j12;
                this.ivfTYNl = 1L;
            } else {
                long j13 = j10 - this.eLbhX59K;
                int iELbhX59K = eLbhX59K(j11);
                if (Math.abs(j13 - this.aXYSYCVY) <= 1000000) {
                    this.ivfTYNl++;
                    this.osx7Pl0E += j13;
                    boolean[] zArr = this.dUI84;
                    if (zArr[iELbhX59K]) {
                        zArr[iELbhX59K] = false;
                        this.oZ7qYn--;
                    }
                } else {
                    boolean[] zArr2 = this.dUI84;
                    if (!zArr2[iELbhX59K]) {
                        zArr2[iELbhX59K] = true;
                        this.oZ7qYn++;
                    }
                }
            }
            this.zDWsfFRp++;
            this.eLbhX59K = j10;
        }

        public boolean zDWsfFRp() {
            long j10 = this.zDWsfFRp;
            if (j10 == 0) {
                return false;
            }
            return this.dUI84[eLbhX59K(j10 - 1)];
        }
    }

    public float aXYSYCVY() {
        if (ivfTYNl()) {
            return (float) (1.0E9d / this.eszJ2B0a.eszJ2B0a());
        }
        return -1.0f;
    }

    public void dUI84() {
        this.eszJ2B0a.dUI84();
        this.aXYSYCVY.dUI84();
        this.eLbhX59K = false;
        this.ivfTYNl = -9223372036854775807L;
        this.osx7Pl0E = 0;
    }

    public int eLbhX59K() {
        return this.osx7Pl0E;
    }

    public long eszJ2B0a() {
        if (ivfTYNl()) {
            return this.eszJ2B0a.eszJ2B0a();
        }
        return -9223372036854775807L;
    }

    public boolean ivfTYNl() {
        return this.eszJ2B0a.ivfTYNl();
    }

    public void osx7Pl0E(long j10) {
        this.eszJ2B0a.osx7Pl0E(j10);
        if (this.eszJ2B0a.ivfTYNl() && !this.zDWsfFRp) {
            this.eLbhX59K = false;
        } else if (this.ivfTYNl != -9223372036854775807L) {
            if (!this.eLbhX59K || this.aXYSYCVY.zDWsfFRp()) {
                this.aXYSYCVY.dUI84();
                this.aXYSYCVY.osx7Pl0E(this.ivfTYNl);
            }
            this.eLbhX59K = true;
            this.aXYSYCVY.osx7Pl0E(j10);
        }
        if (this.eLbhX59K && this.aXYSYCVY.ivfTYNl()) {
            MY3jR mY3jR = this.eszJ2B0a;
            this.eszJ2B0a = this.aXYSYCVY;
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = false;
            this.zDWsfFRp = false;
        }
        this.ivfTYNl = j10;
        this.osx7Pl0E = this.eszJ2B0a.ivfTYNl() ? 0 : this.osx7Pl0E + 1;
    }

    public long zDWsfFRp() {
        if (ivfTYNl()) {
            return this.eszJ2B0a.aXYSYCVY();
        }
        return -9223372036854775807L;
    }
}
