package ukcyk;

import fu36n3.W7Cnq5;
import fxz8mb.LksRT6;
import fxz8mb.RkdvoZ;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public final RFQ3AA8 aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final RFQ3AA8.MY3jR eszJ2B0a;
    public long ivfTYNl;
    public long zDWsfFRp;

    public LNd998w() {
        RFQ3AA8.MY3jR mY3jR = N1vNRFSd.oZ7qYn() ? RFQ3AA8.MY3jR.Impulse : RFQ3AA8.MY3jR.Lsq2;
        this.eszJ2B0a = mY3jR;
        boolean z10 = false;
        int i10 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.aXYSYCVY = new RFQ3AA8(z10, mY3jR, i10, defaultConstructorMarker);
        this.eLbhX59K = new RFQ3AA8(z10, mY3jR, i10, defaultConstructorMarker);
        this.zDWsfFRp = W7Cnq5.aXYSYCVY.eLbhX59K();
    }

    public final long aXYSYCVY(long j10) {
        if (!(LksRT6.oZ7qYn(j10) > 0.0f && LksRT6.rjljd6i(j10) > 0.0f)) {
            hery3p.MY3jR.aXYSYCVY("maximumVelocity should be a positive value. You specified=" + ((Object) LksRT6.uYRSwDm(j10)));
        }
        return RkdvoZ.eszJ2B0a(this.aXYSYCVY.zDWsfFRp(LksRT6.oZ7qYn(j10)), this.eLbhX59K.zDWsfFRp(LksRT6.rjljd6i(j10)));
    }

    public final void dUI84(long j10) {
        this.ivfTYNl = j10;
    }

    public final long eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final void eszJ2B0a(long j10, long j11) {
        this.aXYSYCVY.eszJ2B0a(j10, W7Cnq5.uTIfLNK0(j11));
        this.eLbhX59K.eszJ2B0a(j10, W7Cnq5.uYRSwDm(j11));
    }

    public final void ivfTYNl() {
        this.aXYSYCVY.ivfTYNl();
        this.eLbhX59K.ivfTYNl();
        this.ivfTYNl = 0L;
    }

    public final void osx7Pl0E(long j10) {
        this.zDWsfFRp = j10;
    }

    public final long zDWsfFRp() {
        return this.ivfTYNl;
    }
}
