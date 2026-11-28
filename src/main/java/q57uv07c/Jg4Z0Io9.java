package q57uv07c;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 {
    public int aXYSYCVY;
    public long eLbhX59K;
    public final MY3jR eszJ2B0a;
    public long ivfTYNl;
    public long osx7Pl0E;
    public long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final AudioTimestamp aXYSYCVY = new AudioTimestamp();
        public long eLbhX59K;
        public final AudioTrack eszJ2B0a;
        public long ivfTYNl;
        public long zDWsfFRp;

        public MY3jR(AudioTrack audioTrack) {
            this.eszJ2B0a = audioTrack;
        }

        public long aXYSYCVY() {
            return this.aXYSYCVY.nanoTime / 1000;
        }

        public boolean eLbhX59K() {
            boolean timestamp = this.eszJ2B0a.getTimestamp(this.aXYSYCVY);
            if (timestamp) {
                long j10 = this.aXYSYCVY.framePosition;
                if (this.zDWsfFRp > j10) {
                    this.eLbhX59K++;
                }
                this.zDWsfFRp = j10;
                this.ivfTYNl = j10 + (this.eLbhX59K << 32);
            }
            return timestamp;
        }

        public long eszJ2B0a() {
            return this.ivfTYNl;
        }
    }

    public Jg4Z0Io9(AudioTrack audioTrack) {
        if (t3jmd7k.YcaGN.eszJ2B0a >= 19) {
            this.eszJ2B0a = new MY3jR(audioTrack);
            dUI84();
        } else {
            this.eszJ2B0a = null;
            oZ7qYn(3);
        }
    }

    public long aXYSYCVY() {
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            return mY3jR.eszJ2B0a();
        }
        return -1L;
    }

    public void dUI84() {
        if (this.eszJ2B0a != null) {
            oZ7qYn(0);
        }
    }

    public long eLbhX59K() {
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            return mY3jR.aXYSYCVY();
        }
        return -9223372036854775807L;
    }

    public void eszJ2B0a() {
        if (this.aXYSYCVY == 4) {
            dUI84();
        }
    }

    public boolean ivfTYNl(long j10) {
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR == null || j10 - this.ivfTYNl < this.zDWsfFRp) {
            return false;
        }
        this.ivfTYNl = j10;
        boolean zELbhX59K = mY3jR.eLbhX59K();
        int i10 = this.aXYSYCVY;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zELbhX59K) {
                        dUI84();
                        return zELbhX59K;
                    }
                } else if (!zELbhX59K) {
                    dUI84();
                    return zELbhX59K;
                }
            } else {
                if (!zELbhX59K) {
                    dUI84();
                    return zELbhX59K;
                }
                if (this.eszJ2B0a.eszJ2B0a() > this.osx7Pl0E) {
                    oZ7qYn(2);
                    return zELbhX59K;
                }
            }
        } else {
            if (zELbhX59K) {
                if (this.eszJ2B0a.aXYSYCVY() < this.eLbhX59K) {
                    return false;
                }
                this.osx7Pl0E = this.eszJ2B0a.eszJ2B0a();
                oZ7qYn(1);
                return zELbhX59K;
            }
            if (j10 - this.eLbhX59K > 500000) {
                oZ7qYn(3);
            }
        }
        return zELbhX59K;
    }

    public final void oZ7qYn(int i10) {
        this.aXYSYCVY = i10;
        if (i10 == 0) {
            this.ivfTYNl = 0L;
            this.osx7Pl0E = -1L;
            this.eLbhX59K = System.nanoTime() / 1000;
            this.zDWsfFRp = 10000L;
            return;
        }
        if (i10 == 1) {
            this.zDWsfFRp = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.zDWsfFRp = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.zDWsfFRp = 500000L;
        }
    }

    public void osx7Pl0E() {
        oZ7qYn(4);
    }

    public boolean zDWsfFRp() {
        return this.aXYSYCVY == 2;
    }
}
