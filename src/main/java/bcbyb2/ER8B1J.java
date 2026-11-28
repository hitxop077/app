package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ER8B1J implements Runnable {
    public final /* synthetic */ boolean njNibPNp;
    public final /* synthetic */ QFe8e vo5p9AUA;

    public ER8B1J(QFe8e qFe8e, boolean z10) {
        this.njNibPNp = z10;
        this.vo5p9AUA = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zUYRSwDm = this.vo5p9AUA.eszJ2B0a.uYRSwDm();
        boolean zUTIfLNK0 = this.vo5p9AUA.eszJ2B0a.uTIfLNK0();
        this.vo5p9AUA.eszJ2B0a.zPJpxWz(this.njNibPNp);
        if (zUTIfLNK0 == this.njNibPNp) {
            this.vo5p9AUA.eszJ2B0a.dUI84().ceTXybVl().aXYSYCVY("Default data collection state already set to", Boolean.valueOf(this.njNibPNp));
        }
        if (this.vo5p9AUA.eszJ2B0a.uYRSwDm() == zUYRSwDm || this.vo5p9AUA.eszJ2B0a.uYRSwDm() != this.vo5p9AUA.eszJ2B0a.uTIfLNK0()) {
            this.vo5p9AUA.eszJ2B0a.dUI84().f4bPf().eLbhX59K("Default data collection is different than actual status", Boolean.valueOf(this.njNibPNp), Boolean.valueOf(zUYRSwDm));
        }
        this.vo5p9AUA.pfHToxF();
    }
}
