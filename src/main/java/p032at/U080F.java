package p032at;

import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class U080F {
    public final long aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    public static abstract class MY3jR {
        public final int eszJ2B0a;
        public int aXYSYCVY = 0;
        public long eLbhX59K = 0;
        public int zDWsfFRp = 0;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        public MY3jR dUI84(int i10) {
            this.aXYSYCVY = i10;
            return ivfTYNl();
        }

        public abstract MY3jR ivfTYNl();

        public MY3jR oZ7qYn(long j10) {
            this.eLbhX59K = j10;
            return ivfTYNl();
        }

        public MY3jR osx7Pl0E(int i10) {
            this.zDWsfFRp = i10;
            return ivfTYNl();
        }
    }

    public U080F(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR.aXYSYCVY;
        this.aXYSYCVY = mY3jR.eLbhX59K;
        this.eLbhX59K = mY3jR.eszJ2B0a;
        this.zDWsfFRp = mY3jR.zDWsfFRp;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final long eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public byte[] zDWsfFRp() {
        byte[] bArr = new byte[32];
        SFMiYa.dUI84(this.eszJ2B0a, bArr, 0);
        SFMiYa.oyaOvpOs(this.aXYSYCVY, bArr, 4);
        SFMiYa.dUI84(this.eLbhX59K, bArr, 12);
        SFMiYa.dUI84(this.zDWsfFRp, bArr, 28);
        return bArr;
    }
}
