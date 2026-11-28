package b0p387t;

import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements LNd998w {
    public final JQAVH aXYSYCVY;
    public final Object eLbhX59K = new Object();
    public final HicDZW eszJ2B0a;

    public XbU7b(HicDZW hicDZW, JQAVH jqavh) {
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = jqavh;
    }

    @Override // b0p387t.LNd998w
    public long aXYSYCVY() {
        long jAXYSYCVY;
        synchronized (this.eLbhX59K) {
            jAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        }
        return jAXYSYCVY;
    }

    @Override // b0p387t.LNd998w
    public void clear() {
        synchronized (this.eLbhX59K) {
            this.eszJ2B0a.clear();
            this.aXYSYCVY.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public boolean eLbhX59K(LNd998w.AAnYcst aAnYcst) {
        boolean z10;
        synchronized (this.eLbhX59K) {
            z10 = this.eszJ2B0a.ivfTYNl(aAnYcst) || this.aXYSYCVY.ivfTYNl(aAnYcst);
        }
        return z10;
    }

    @Override // b0p387t.LNd998w
    public LNd998w.RFQ3AA8 eszJ2B0a(LNd998w.AAnYcst aAnYcst) {
        LNd998w.RFQ3AA8 rfq3aa8EszJ2B0a;
        synchronized (this.eLbhX59K) {
            try {
                rfq3aa8EszJ2B0a = this.eszJ2B0a.eszJ2B0a(aAnYcst);
                if (rfq3aa8EszJ2B0a == null) {
                    rfq3aa8EszJ2B0a = this.aXYSYCVY.eszJ2B0a(aAnYcst);
                }
                if (rfq3aa8EszJ2B0a != null && !rfq3aa8EszJ2B0a.aXYSYCVY().eszJ2B0a()) {
                    eLbhX59K(aAnYcst);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rfq3aa8EszJ2B0a;
    }

    @Override // b0p387t.LNd998w
    public void ivfTYNl(LNd998w.AAnYcst aAnYcst, LNd998w.RFQ3AA8 rfq3aa8) {
        synchronized (this.eLbhX59K) {
            long jAXYSYCVY = rfq3aa8.aXYSYCVY().aXYSYCVY();
            if (jAXYSYCVY < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + jAXYSYCVY).toString());
            }
            this.eszJ2B0a.eLbhX59K(aAnYcst, rfq3aa8.aXYSYCVY(), rfq3aa8.eszJ2B0a(), jAXYSYCVY);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // b0p387t.LNd998w
    public void zDWsfFRp(long j10) {
        synchronized (this.eLbhX59K) {
            this.eszJ2B0a.zDWsfFRp(j10);
            Unit unit = Unit.INSTANCE;
        }
    }
}
