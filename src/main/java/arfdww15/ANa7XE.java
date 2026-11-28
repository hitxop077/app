package arfdww15;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ANa7XE extends OhhnIqrf {
    public final /* synthetic */ W7Cnq5 vo5p9AUA;

    public ANa7XE(W7Cnq5 w7Cnq5) {
        this.vo5p9AUA = w7Cnq5;
    }

    @Override // arfdww15.OhhnIqrf
    public final void eLbhX59K() {
        synchronized (this.vo5p9AUA.osx7Pl0E) {
            try {
                if (this.vo5p9AUA.qLLw0g.get() > 0 && this.vo5p9AUA.qLLw0g.decrementAndGet() > 0) {
                    this.vo5p9AUA.aXYSYCVY.zDWsfFRp("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                W7Cnq5 w7Cnq5 = this.vo5p9AUA;
                if (w7Cnq5.uTIfLNK0 != null) {
                    w7Cnq5.aXYSYCVY.zDWsfFRp("Unbind from service.", new Object[0]);
                    W7Cnq5 w7Cnq6 = this.vo5p9AUA;
                    w7Cnq6.eszJ2B0a.unbindService(w7Cnq6.q1ORKN);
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
