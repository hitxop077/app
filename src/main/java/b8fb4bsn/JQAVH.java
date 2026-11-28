package b8fb4bsn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH implements Runnable {
    public final a4dh7ol.HicDZW njNibPNp;

    public JQAVH() {
        this.njNibPNp = null;
    }

    public final a4dh7ol.HicDZW aXYSYCVY() {
        return this.njNibPNp;
    }

    public final void eLbhX59K(Exception exc) {
        a4dh7ol.HicDZW hicDZW = this.njNibPNp;
        if (hicDZW != null) {
            hicDZW.zDWsfFRp(exc);
        }
    }

    public abstract void eszJ2B0a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            eszJ2B0a();
        } catch (Exception e10) {
            eLbhX59K(e10);
        }
    }

    public JQAVH(a4dh7ol.HicDZW hicDZW) {
        this.njNibPNp = hicDZW;
    }
}
