package p758z1;

import com.google.zxing.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends NUIvmoc {
    public final float eLbhX59K;

    public MY3jR(float f10, float f11, float f12) {
        super(f10, f11);
        this.eLbhX59K = f12;
    }

    public MY3jR dUI84(float f10, float f11, float f12) {
        return new MY3jR((eLbhX59K() + f11) / 2.0f, (zDWsfFRp() + f10) / 2.0f, (this.eLbhX59K + f12) / 2.0f);
    }

    public boolean osx7Pl0E(float f10, float f11, float f12) {
        if (Math.abs(f11 - zDWsfFRp()) > f10 || Math.abs(f12 - eLbhX59K()) > f10) {
            return false;
        }
        float fAbs = Math.abs(f10 - this.eLbhX59K);
        return fAbs <= 1.0f || fAbs <= this.eLbhX59K;
    }
}
