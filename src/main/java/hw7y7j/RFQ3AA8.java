package hw7y7j;

import java.util.Queue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public final Queue eszJ2B0a = wjvz9nzo.Bv3FS.dUI84(20);

    public Bv3FS aXYSYCVY() {
        Bv3FS bv3FS = (Bv3FS) this.eszJ2B0a.poll();
        return bv3FS == null ? eszJ2B0a() : bv3FS;
    }

    public void eLbhX59K(Bv3FS bv3FS) {
        if (this.eszJ2B0a.size() < 20) {
            this.eszJ2B0a.offer(bv3FS);
        }
    }

    public abstract Bv3FS eszJ2B0a();
}
