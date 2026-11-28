package bcbyb2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class OCAzv {
    public long aXYSYCVY;
    public final XR9Xco eLbhX59K;
    public long eszJ2B0a;
    public final /* synthetic */ IeaDhWyT zDWsfFRp;

    public OCAzv(IeaDhWyT ieaDhWyT) {
        this.zDWsfFRp = ieaDhWyT;
        this.eLbhX59K = new SX9p2j7(this, ieaDhWyT.eszJ2B0a);
        long jEszJ2B0a = ieaDhWyT.zzb().eszJ2B0a();
        this.eszJ2B0a = jEszJ2B0a;
        this.aXYSYCVY = jEszJ2B0a;
    }

    public static /* synthetic */ void eLbhX59K(OCAzv oCAzv) {
        oCAzv.zDWsfFRp.q1ORKN();
        oCAzv.zDWsfFRp(false, false, oCAzv.zDWsfFRp.zzb().eszJ2B0a());
        oCAzv.zDWsfFRp.uTIfLNK0().oyaOvpOs(oCAzv.zDWsfFRp.zzb().eszJ2B0a());
    }

    public final void aXYSYCVY() {
        this.eLbhX59K.eszJ2B0a();
        if (this.zDWsfFRp.eLbhX59K().jAM6dcNA(Qq2TyU2J.e0iijGfH)) {
            this.eszJ2B0a = this.zDWsfFRp.zzb().eszJ2B0a();
        } else {
            this.eszJ2B0a = 0L;
        }
        this.aXYSYCVY = this.eszJ2B0a;
    }

    public final long eszJ2B0a(long j10) {
        long j11 = j10 - this.aXYSYCVY;
        this.aXYSYCVY = j10;
        return j11;
    }

    public final void ivfTYNl(long j10) {
        this.eLbhX59K.eszJ2B0a();
    }

    public final void osx7Pl0E(long j10) {
        this.zDWsfFRp.q1ORKN();
        this.eLbhX59K.eszJ2B0a();
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j10;
    }

    public final boolean zDWsfFRp(boolean z10, boolean z11, long j10) {
        this.zDWsfFRp.q1ORKN();
        this.zDWsfFRp.oyaOvpOs();
        if (this.zDWsfFRp.eszJ2B0a.uYRSwDm()) {
            this.zDWsfFRp.osx7Pl0E().jAM6dcNA.aXYSYCVY(this.zDWsfFRp.zzb().currentTimeMillis());
        }
        long jEszJ2B0a = j10 - this.eszJ2B0a;
        if (!z10 && jEszJ2B0a < 1000) {
            this.zDWsfFRp.dUI84().ceTXybVl().aXYSYCVY("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(jEszJ2B0a));
            return false;
        }
        if (!z11) {
            jEszJ2B0a = eszJ2B0a(j10);
        }
        this.zDWsfFRp.dUI84().ceTXybVl().aXYSYCVY("Recording user engagement, ms", Long.valueOf(jEszJ2B0a));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", jEszJ2B0a);
        UmEcNy.aNB31q(this.zDWsfFRp.rJCQt16().eTQUrp(!this.zDWsfFRp.eLbhX59K().jNLC3lHE()), bundle, true);
        if (!z11) {
            this.zDWsfFRp.mTWLV().ixFdeR("auto", "_e", bundle);
        }
        this.eszJ2B0a = j10;
        this.eLbhX59K.eszJ2B0a();
        this.eLbhX59K.aXYSYCVY(((Long) Qq2TyU2J.dhljW.eszJ2B0a(null)).longValue());
        return true;
    }
}
