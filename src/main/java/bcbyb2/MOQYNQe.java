package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MOQYNQe implements Runnable {
    public final /* synthetic */ boolean gmzPK;
    public final /* synthetic */ MoZI6DVe njNibPNp;
    public final /* synthetic */ long vo5p9AUA;
    public final /* synthetic */ QFe8e xINpNt2d;
    public final /* synthetic */ MoZI6DVe zYD7SXW6;

    public MOQYNQe(QFe8e qFe8e, MoZI6DVe moZI6DVe, long j10, boolean z10, MoZI6DVe moZI6DVe2) {
        this.njNibPNp = moZI6DVe;
        this.vo5p9AUA = j10;
        this.gmzPK = z10;
        this.zYD7SXW6 = moZI6DVe2;
        this.xINpNt2d = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.xINpNt2d.aNB31q(this.njNibPNp);
        QFe8e.yiLiUsMh(this.xINpNt2d, this.njNibPNp, this.vo5p9AUA, false, this.gmzPK);
        QFe8e.gOqrBax(this.xINpNt2d, this.njNibPNp, this.zYD7SXW6);
    }
}
