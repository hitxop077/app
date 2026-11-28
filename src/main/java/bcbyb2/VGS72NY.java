package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VGS72NY implements Runnable {
    public final /* synthetic */ DTIDQgE gmzPK;
    public long njNibPNp;
    public long vo5p9AUA;

    public VGS72NY(DTIDQgE dTIDQgE, long j10, long j11) {
        this.gmzPK = dTIDQgE;
        this.njNibPNp = j10;
        this.vo5p9AUA = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.gmzPK.aXYSYCVY.qLLw0g().nyeBEo(new Runnable() { // from class: bcbyb2.JhemOkF
            @Override // java.lang.Runnable
            public final void run() {
                VGS72NY vgs72ny = this.njNibPNp;
                DTIDQgE dTIDQgE = vgs72ny.gmzPK;
                long j10 = vgs72ny.njNibPNp;
                long j11 = vgs72ny.vo5p9AUA;
                dTIDQgE.aXYSYCVY.q1ORKN();
                dTIDQgE.aXYSYCVY.dUI84().jdF33N().eszJ2B0a("Application going to the background");
                dTIDQgE.aXYSYCVY.osx7Pl0E().n84TFkA9.eszJ2B0a(true);
                dTIDQgE.aXYSYCVY.nyeBEo(true);
                if (!dTIDQgE.aXYSYCVY.eLbhX59K().jNLC3lHE()) {
                    if (dTIDQgE.aXYSYCVY.eLbhX59K().jAM6dcNA(Qq2TyU2J.h50zL1N)) {
                        dTIDQgE.aXYSYCVY.wtGiK9b(false, false, j11);
                        dTIDQgE.aXYSYCVY.osx7Pl0E.ivfTYNl(j11);
                    } else {
                        dTIDQgE.aXYSYCVY.osx7Pl0E.ivfTYNl(j11);
                        dTIDQgE.aXYSYCVY.wtGiK9b(false, false, j11);
                    }
                }
                dTIDQgE.aXYSYCVY.dUI84().egsKh().aXYSYCVY("Application backgrounded at: timestamp_millis", Long.valueOf(j10));
                if (dTIDQgE.aXYSYCVY.eLbhX59K().jAM6dcNA(Qq2TyU2J.xtDvlagA)) {
                    dTIDQgE.aXYSYCVY.mTWLV().aB0u11();
                }
            }
        });
    }
}
