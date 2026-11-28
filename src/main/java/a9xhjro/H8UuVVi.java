package a9xhjro;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi extends AXWzg4r {
    public final /* synthetic */ ItX6BnZf vo5p9AUA;

    public H8UuVVi(ItX6BnZf itX6BnZf) {
        this.vo5p9AUA = itX6BnZf;
    }

    @Override // a9xhjro.AXWzg4r
    public final void eszJ2B0a() {
        synchronized (this.vo5p9AUA.osx7Pl0E) {
            try {
                if (this.vo5p9AUA.qLLw0g.get() > 0 && this.vo5p9AUA.qLLw0g.decrementAndGet() > 0) {
                    this.vo5p9AUA.aXYSYCVY.zDWsfFRp("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                ItX6BnZf itX6BnZf = this.vo5p9AUA;
                if (itX6BnZf.uTIfLNK0 != null) {
                    itX6BnZf.aXYSYCVY.zDWsfFRp("Unbind from service.", new Object[0]);
                    ItX6BnZf itX6BnZf2 = this.vo5p9AUA;
                    itX6BnZf2.eszJ2B0a.unbindService(itX6BnZf2.q1ORKN);
                    this.vo5p9AUA.dUI84 = false;
                    this.vo5p9AUA.uTIfLNK0 = null;
                    this.vo5p9AUA.q1ORKN = null;
                }
                this.vo5p9AUA.sMxPLer();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
