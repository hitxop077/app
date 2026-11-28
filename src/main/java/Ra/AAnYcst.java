package Ra;

import java.util.ArrayList;
import java.util.Objects;
import p269io.reactivex.rxjava3.internal.util.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements RFQ3AA8, LNd998w {
    public GU39Hcg njNibPNp;
    public volatile boolean vo5p9AUA;

    @Override // Ra.LNd998w
    public boolean aXYSYCVY(RFQ3AA8 rfq3aa8) {
        if (!eLbhX59K(rfq3aa8)) {
            return false;
        }
        rfq3aa8.dispose();
        return true;
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        if (this.vo5p9AUA) {
            return;
        }
        synchronized (this) {
            try {
                if (this.vo5p9AUA) {
                    return;
                }
                this.vo5p9AUA = true;
                GU39Hcg gU39Hcg = this.njNibPNp;
                this.njNibPNp = null;
                rjljd6i(gU39Hcg);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ra.LNd998w
    public boolean eLbhX59K(RFQ3AA8 rfq3aa8) {
        Objects.requireNonNull(rfq3aa8, "disposable is null");
        if (this.vo5p9AUA) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.vo5p9AUA) {
                    return false;
                }
                GU39Hcg gU39Hcg = this.njNibPNp;
                if (gU39Hcg != null && gU39Hcg.ivfTYNl(rfq3aa8)) {
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return this.vo5p9AUA;
    }

    public void ivfTYNl() {
        if (this.vo5p9AUA) {
            return;
        }
        synchronized (this) {
            try {
                if (this.vo5p9AUA) {
                    return;
                }
                GU39Hcg gU39Hcg = this.njNibPNp;
                this.njNibPNp = null;
                rjljd6i(gU39Hcg);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void rjljd6i(GU39Hcg gU39Hcg) {
        if (gU39Hcg == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : gU39Hcg.aXYSYCVY()) {
            if (obj instanceof RFQ3AA8) {
                try {
                    ((RFQ3AA8) obj).dispose();
                } catch (Throwable th2) {
                    Sa.AAnYcst.aXYSYCVY(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new Sa.MY3jR(arrayList);
            }
            throw p269io.reactivex.rxjava3.internal.util.N1vNRFSd.osx7Pl0E((Throwable) arrayList.get(0));
        }
    }

    @Override // Ra.LNd998w
    public boolean zDWsfFRp(RFQ3AA8 rfq3aa8) {
        Objects.requireNonNull(rfq3aa8, "disposable is null");
        if (!this.vo5p9AUA) {
            synchronized (this) {
                try {
                    if (!this.vo5p9AUA) {
                        GU39Hcg gU39Hcg = this.njNibPNp;
                        if (gU39Hcg == null) {
                            gU39Hcg = new GU39Hcg();
                            this.njNibPNp = gU39Hcg;
                        }
                        gU39Hcg.eszJ2B0a(rfq3aa8);
                        return true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        rfq3aa8.dispose();
        return false;
    }
}
