package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FsJiNjAN {
    public long aXYSYCVY = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
    public final AliKj1I eszJ2B0a;

    public FsJiNjAN(AliKj1I aliKj1I) {
        this.eszJ2B0a = aliKj1I;
    }

    public final long aXYSYCVY(float f10) {
        if (this.eszJ2B0a == null) {
            long j10 = this.aXYSYCVY;
            return fu36n3.W7Cnq5.rJCQt16(this.aXYSYCVY, fu36n3.W7Cnq5.rtsRj(fu36n3.W7Cnq5.oZ7qYn(j10, fu36n3.W7Cnq5.qLLw0g(j10)), f10));
        }
        float fZDWsfFRp = zDWsfFRp(this.aXYSYCVY) - (Math.signum(zDWsfFRp(this.aXYSYCVY)) * f10);
        float fELbhX59K = eLbhX59K(this.aXYSYCVY);
        return this.eszJ2B0a == AliKj1I.Horizontal ? fu36n3.GU39Hcg.eszJ2B0a(fZDWsfFRp, fELbhX59K) : fu36n3.GU39Hcg.eszJ2B0a(fELbhX59K, fZDWsfFRp);
    }

    public final float eLbhX59K(long j10) {
        return this.eszJ2B0a == AliKj1I.Horizontal ? fu36n3.W7Cnq5.uYRSwDm(j10) : fu36n3.W7Cnq5.uTIfLNK0(j10);
    }

    public final fu36n3.W7Cnq5 eszJ2B0a(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, float f10) {
        long jJAM6dcNA = fu36n3.W7Cnq5.jAM6dcNA(this.aXYSYCVY, fu36n3.W7Cnq5.rJCQt16(iMpOqqn.oZ7qYn(), iMpOqqn.qLLw0g()));
        this.aXYSYCVY = jJAM6dcNA;
        if ((this.eszJ2B0a == null ? fu36n3.W7Cnq5.qLLw0g(jJAM6dcNA) : Math.abs(zDWsfFRp(jJAM6dcNA))) >= f10) {
            return fu36n3.W7Cnq5.zDWsfFRp(aXYSYCVY(f10));
        }
        return null;
    }

    public final void ivfTYNl() {
        this.aXYSYCVY = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
    }

    public final float zDWsfFRp(long j10) {
        return this.eszJ2B0a == AliKj1I.Horizontal ? fu36n3.W7Cnq5.uTIfLNK0(j10) : fu36n3.W7Cnq5.uYRSwDm(j10);
    }
}
