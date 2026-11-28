package bcbyb2;

import com.google.android.gms.internal.measurement.TcuEr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JdrFMi implements Runnable {
    public final /* synthetic */ QFe8e fdmP9GD;
    public final /* synthetic */ long gmzPK;
    public final /* synthetic */ MoZI6DVe njNibPNp;
    public final /* synthetic */ long vo5p9AUA;
    public final /* synthetic */ MoZI6DVe xINpNt2d;
    public final /* synthetic */ boolean zYD7SXW6;

    public JdrFMi(QFe8e qFe8e, MoZI6DVe moZI6DVe, long j10, long j11, boolean z10, MoZI6DVe moZI6DVe2) {
        this.njNibPNp = moZI6DVe;
        this.vo5p9AUA = j10;
        this.gmzPK = j11;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = moZI6DVe2;
        this.fdmP9GD = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.fdmP9GD.aNB31q(this.njNibPNp);
        if (!TcuEr.eszJ2B0a() || !this.fdmP9GD.eLbhX59K().jAM6dcNA(Qq2TyU2J.wzitIAJ8)) {
            this.fdmP9GD.egsKh(this.vo5p9AUA, false);
        }
        QFe8e.yiLiUsMh(this.fdmP9GD, this.njNibPNp, this.gmzPK, true, this.zYD7SXW6);
        QFe8e.gOqrBax(this.fdmP9GD, this.njNibPNp, this.xINpNt2d);
    }
}
