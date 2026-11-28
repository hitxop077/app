package arfdww15;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements Runnable {
    public final /* synthetic */ Bv3FS gmzPK;
    public final /* synthetic */ List njNibPNp;
    public final /* synthetic */ fe6rs.QChIE25g vo5p9AUA;

    public Lx1jI(Bv3FS bv3FS, List list, fe6rs.QChIE25g qChIE25g) {
        this.gmzPK = bv3FS;
        this.njNibPNp = list;
        this.vo5p9AUA = qChIE25g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.gmzPK.eLbhX59K.aXYSYCVY(this.njNibPNp)) {
                Bv3FS.zDWsfFRp(this.gmzPK, this.vo5p9AUA);
            } else {
                Bv3FS.eLbhX59K(this.gmzPK, this.njNibPNp, this.vo5p9AUA);
            }
        } catch (Exception unused) {
            this.vo5p9AUA.rjljd6i(-11);
        }
    }
}
