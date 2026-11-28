package bcbyb2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IeaDhWyT extends JyjRhy {
    public final DTIDQgE dUI84;
    public Handler eLbhX59K;
    public final Xug4N ivfTYNl;
    public final OCAzv osx7Pl0E;
    public boolean zDWsfFRp;

    public IeaDhWyT(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.zDWsfFRp = true;
        this.ivfTYNl = new Xug4N(this);
        this.osx7Pl0E = new OCAzv(this);
        this.dUI84 = new DTIDQgE(this);
    }

    public static /* synthetic */ void eTQUrp(IeaDhWyT ieaDhWyT, long j10) {
        ieaDhWyT.q1ORKN();
        ieaDhWyT.gA0EO();
        ieaDhWyT.dUI84().ceTXybVl().aXYSYCVY("Activity paused, time", Long.valueOf(j10));
        ieaDhWyT.dUI84.aXYSYCVY(j10);
        if (ieaDhWyT.eLbhX59K().jNLC3lHE()) {
            ieaDhWyT.osx7Pl0E.ivfTYNl(j10);
        }
    }

    public static /* synthetic */ void z3luKc(IeaDhWyT ieaDhWyT, long j10) {
        ieaDhWyT.q1ORKN();
        ieaDhWyT.gA0EO();
        ieaDhWyT.dUI84().ceTXybVl().aXYSYCVY("Activity resumed, time", Long.valueOf(j10));
        if (ieaDhWyT.eLbhX59K().jAM6dcNA(Qq2TyU2J.pwNLHN6)) {
            if (ieaDhWyT.eLbhX59K().jNLC3lHE() || ieaDhWyT.zDWsfFRp) {
                ieaDhWyT.osx7Pl0E.osx7Pl0E(j10);
            }
        } else if (ieaDhWyT.eLbhX59K().jNLC3lHE() || ieaDhWyT.osx7Pl0E().n84TFkA9.aXYSYCVY()) {
            ieaDhWyT.osx7Pl0E.osx7Pl0E(j10);
        }
        ieaDhWyT.dUI84.eszJ2B0a();
        Xug4N xug4N = ieaDhWyT.ivfTYNl;
        xug4N.eszJ2B0a.q1ORKN();
        if (xug4N.eszJ2B0a.eszJ2B0a.uYRSwDm()) {
            xug4N.aXYSYCVY(xug4N.eszJ2B0a.zzb().currentTimeMillis(), false);
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    @Override // bcbyb2.JyjRhy
    public final boolean eImdmIyv() {
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final void gA0EO() {
        q1ORKN();
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new com.google.android.gms.internal.measurement.MNBnd(Looper.getMainLooper());
        }
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Eu8HaRy jAM6dcNA() {
        return super.jAM6dcNA();
    }

    public final boolean jdF33N() {
        q1ORKN();
        return this.zDWsfFRp;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ QFe8e mTWLV() {
        return super.mTWLV();
    }

    public final void nyeBEo(boolean z10) {
        q1ORKN();
        this.zDWsfFRp = z10;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ LQxb1W8 rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ IeaDhWyT rtsRj() {
        return super.rtsRj();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ MY3jR uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ JYfojWs uYRSwDm() {
        return super.uYRSwDm();
    }

    public final boolean wtGiK9b(boolean z10, boolean z11, long j10) {
        return this.osx7Pl0E.zDWsfFRp(z10, z11, j10);
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Acgsei yxejkub() {
        return super.yxejkub();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
