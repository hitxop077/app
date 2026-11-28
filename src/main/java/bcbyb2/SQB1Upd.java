package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SQB1Upd implements Runnable {
    public final /* synthetic */ Object gmzPK;
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ QFe8e xINpNt2d;
    public final /* synthetic */ long zYD7SXW6;

    public SQB1Upd(QFe8e qFe8e, String str, String str2, Object obj, long j10) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = obj;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.xINpNt2d.gbFHS2(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }
}
