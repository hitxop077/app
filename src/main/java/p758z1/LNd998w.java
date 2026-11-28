package p758z1;

import com.google.zxing.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends NUIvmoc {
    public final float eLbhX59K;
    public final int zDWsfFRp;

    public LNd998w(float f10, float f11, float f12) {
        this(f10, f11, f12, 1);
    }

    public LNd998w dUI84(float f10, float f11, float f12) {
        int i10 = this.zDWsfFRp;
        int i11 = i10 + 1;
        float fELbhX59K = (i10 * eLbhX59K()) + f11;
        float f13 = i11;
        return new LNd998w(fELbhX59K / f13, ((this.zDWsfFRp * zDWsfFRp()) + f10) / f13, ((this.zDWsfFRp * this.eLbhX59K) + f12) / f13, i11);
    }

    public int oZ7qYn() {
        return this.zDWsfFRp;
    }

    public boolean osx7Pl0E(float f10, float f11, float f12) {
        if (Math.abs(f11 - zDWsfFRp()) > f10 || Math.abs(f12 - eLbhX59K()) > f10) {
            return false;
        }
        float fAbs = Math.abs(f10 - this.eLbhX59K);
        return fAbs <= 1.0f || fAbs <= this.eLbhX59K;
    }

    public float rjljd6i() {
        return this.eLbhX59K;
    }

    public LNd998w(float f10, float f11, float f12, int i10) {
        super(f10, f11);
        this.eLbhX59K = f12;
        this.zDWsfFRp = i10;
    }
}
