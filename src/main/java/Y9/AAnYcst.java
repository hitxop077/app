package Y9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements Runnable {
    public volatile boolean gmzPK;
    public final HicDZW njNibPNp = new HicDZW();
    public final RFQ3AA8 vo5p9AUA;

    public AAnYcst(RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA = rfq3aa8;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                this.njNibPNp.aXYSYCVY(1000);
                synchronized (this) {
                    this.njNibPNp.eszJ2B0a();
                    this.gmzPK = false;
                }
                this.gmzPK = false;
            } catch (InterruptedException unused) {
                Thread.currentThread().getName();
                this.gmzPK = false;
            }
        } catch (Throwable th2) {
            this.gmzPK = false;
            throw th2;
        }
    }
}
