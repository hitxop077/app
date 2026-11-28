package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KWmkxbj implements Runnable {
    public final /* synthetic */ Rdh1Vb njNibPNp;
    public final /* synthetic */ BKEAPb vo5p9AUA;

    public KWmkxbj(BKEAPb bKEAPb, Rdh1Vb rdh1Vb) {
        this.njNibPNp = rdh1Vb;
        this.vo5p9AUA = bKEAPb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.vo5p9AUA) {
            try {
                this.vo5p9AUA.njNibPNp = false;
                if (!this.vo5p9AUA.gmzPK.pXVfQS()) {
                    this.vo5p9AUA.gmzPK.dUI84().jdF33N().eszJ2B0a("Connected to remote service");
                    this.vo5p9AUA.gmzPK.nyeBEo(this.njNibPNp);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
