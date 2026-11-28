package a4dh7ol;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco implements Runnable {
    public final /* synthetic */ H8UuVVi njNibPNp;

    public XR9Xco(H8UuVVi h8UuVVi) {
        this.njNibPNp = h8UuVVi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.njNibPNp.aXYSYCVY) {
            try {
                H8UuVVi h8UuVVi = this.njNibPNp;
                if (h8UuVVi.eLbhX59K != null) {
                    h8UuVVi.eLbhX59K.aXYSYCVY();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
