package ay2txtgj;

import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 implements AAnYcst {
    public final int aXYSYCVY;
    public MY3jR[] dUI84;
    public final byte[] eLbhX59K;
    public final boolean eszJ2B0a;
    public int ivfTYNl;
    public int osx7Pl0E;
    public int zDWsfFRp;

    public O5Z56VT6(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // ay2txtgj.AAnYcst
    public synchronized void aXYSYCVY(AAnYcst.MY3jR mY3jR) {
        while (mY3jR != null) {
            try {
                MY3jR[] mY3jRArr = this.dUI84;
                int i10 = this.osx7Pl0E;
                this.osx7Pl0E = i10 + 1;
                mY3jRArr[i10] = mY3jR.eszJ2B0a();
                this.ivfTYNl--;
                mY3jR = mY3jR.next();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        notifyAll();
    }

    public synchronized void dUI84() {
        if (this.eszJ2B0a) {
            oZ7qYn(0);
        }
    }

    @Override // ay2txtgj.AAnYcst
    public synchronized MY3jR eLbhX59K() {
        MY3jR mY3jR;
        try {
            this.ivfTYNl++;
            int i10 = this.osx7Pl0E;
            if (i10 > 0) {
                MY3jR[] mY3jRArr = this.dUI84;
                int i11 = i10 - 1;
                this.osx7Pl0E = i11;
                mY3jR = (MY3jR) t3jmd7k.MY3jR.ivfTYNl(mY3jRArr[i11]);
                this.dUI84[this.osx7Pl0E] = null;
            } else {
                mY3jR = new MY3jR(new byte[this.aXYSYCVY], 0);
                int i12 = this.ivfTYNl;
                MY3jR[] mY3jRArr2 = this.dUI84;
                if (i12 > mY3jRArr2.length) {
                    this.dUI84 = (MY3jR[]) Arrays.copyOf(mY3jRArr2, mY3jRArr2.length * 2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mY3jR;
    }

    @Override // ay2txtgj.AAnYcst
    public synchronized void eszJ2B0a() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, YcaGN.q1ORKN(this.zDWsfFRp, this.aXYSYCVY) - this.ivfTYNl);
            int i11 = this.osx7Pl0E;
            if (iMax >= i11) {
                return;
            }
            if (this.eLbhX59K != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    MY3jR mY3jR = (MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.dUI84[i10]);
                    if (mY3jR.eszJ2B0a == this.eLbhX59K) {
                        i10++;
                    } else {
                        MY3jR mY3jR2 = (MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.dUI84[i12]);
                        if (mY3jR2.eszJ2B0a != this.eLbhX59K) {
                            i12--;
                        } else {
                            MY3jR[] mY3jRArr = this.dUI84;
                            mY3jRArr[i10] = mY3jR2;
                            mY3jRArr[i12] = mY3jR;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.osx7Pl0E) {
                    return;
                }
            }
            Arrays.fill(this.dUI84, iMax, this.osx7Pl0E, (Object) null);
            this.osx7Pl0E = iMax;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // ay2txtgj.AAnYcst
    public int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public synchronized void oZ7qYn(int i10) {
        boolean z10 = i10 < this.zDWsfFRp;
        this.zDWsfFRp = i10;
        if (z10) {
            eszJ2B0a();
        }
    }

    public synchronized int osx7Pl0E() {
        return this.ivfTYNl * this.aXYSYCVY;
    }

    @Override // ay2txtgj.AAnYcst
    public synchronized void zDWsfFRp(MY3jR mY3jR) {
        MY3jR[] mY3jRArr = this.dUI84;
        int i10 = this.osx7Pl0E;
        this.osx7Pl0E = i10 + 1;
        mY3jRArr[i10] = mY3jR;
        this.ivfTYNl--;
        notifyAll();
    }

    public O5Z56VT6(boolean z10, int i10, int i11) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 > 0);
        t3jmd7k.MY3jR.eszJ2B0a(i11 >= 0);
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.osx7Pl0E = i11;
        this.dUI84 = new MY3jR[i11 + 100];
        if (i11 <= 0) {
            this.eLbhX59K = null;
            return;
        }
        this.eLbhX59K = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.dUI84[i12] = new MY3jR(this.eLbhX59K, i12 * i10);
        }
    }
}
