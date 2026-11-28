package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DTIDQgE {
    public final /* synthetic */ IeaDhWyT aXYSYCVY;
    public VGS72NY eszJ2B0a;

    public DTIDQgE(IeaDhWyT ieaDhWyT) {
        this.aXYSYCVY = ieaDhWyT;
    }

    public final void aXYSYCVY(long j10) {
        this.eszJ2B0a = new VGS72NY(this, this.aXYSYCVY.zzb().currentTimeMillis(), j10);
        this.aXYSYCVY.eLbhX59K.postDelayed(this.eszJ2B0a, 2000L);
    }

    public final void eszJ2B0a() {
        this.aXYSYCVY.q1ORKN();
        if (this.eszJ2B0a != null) {
            this.aXYSYCVY.eLbhX59K.removeCallbacks(this.eszJ2B0a);
        }
        this.aXYSYCVY.osx7Pl0E().n84TFkA9.eszJ2B0a(false);
        this.aXYSYCVY.nyeBEo(false);
        if (this.aXYSYCVY.eLbhX59K().jAM6dcNA(Qq2TyU2J.bJd1xA) && this.aXYSYCVY.mTWLV().r5PETn()) {
            this.aXYSYCVY.dUI84().ceTXybVl().eszJ2B0a("Retrying trigger URI registration in foreground");
            this.aXYSYCVY.mTWLV().gGesuy64();
        }
    }
}
