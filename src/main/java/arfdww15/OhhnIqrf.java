package arfdww15;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class OhhnIqrf implements Runnable {
    public final a4dh7ol.HicDZW njNibPNp;

    public OhhnIqrf() {
        this.njNibPNp = null;
    }

    public final void aXYSYCVY(Exception exc) {
        a4dh7ol.HicDZW hicDZW = this.njNibPNp;
        if (hicDZW != null) {
            hicDZW.zDWsfFRp(exc);
        }
    }

    public abstract void eLbhX59K();

    public final a4dh7ol.HicDZW eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            eLbhX59K();
        } catch (Exception e10) {
            aXYSYCVY(e10);
        }
    }

    public OhhnIqrf(a4dh7ol.HicDZW hicDZW) {
        this.njNibPNp = hicDZW;
    }
}
