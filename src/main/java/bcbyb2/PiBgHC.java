package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PiBgHC implements Runnable {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ BlcPEwBI xINpNt2d;
    public final /* synthetic */ long zYD7SXW6;

    public PiBgHC(BlcPEwBI blcPEwBI, String str, String str2, String str3, long j10) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = str3;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = blcPEwBI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.njNibPNp;
        if (str == null) {
            this.xINpNt2d.njNibPNp.nyeBEo(this.vo5p9AUA, null);
        } else {
            this.xINpNt2d.njNibPNp.nyeBEo(this.vo5p9AUA, new ZNtCTIY(this.gmzPK, str, this.zYD7SXW6));
        }
    }
}
