package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AL02fFI implements Runnable {
    public final /* synthetic */ MY3jR gmzPK;
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ long vo5p9AUA;

    public AL02fFI(MY3jR mY3jR, String str, long j10) {
        this.njNibPNp = str;
        this.vo5p9AUA = j10;
        this.gmzPK = mY3jR;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MY3jR.sMxPLer(this.gmzPK, this.njNibPNp, this.vo5p9AUA);
    }
}
