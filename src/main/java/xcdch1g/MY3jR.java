package xcdch1g;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static int dUI84 = 150;
    public static int oZ7qYn = 550;
    public static final double qLLw0g;
    public static int rjljd6i = 2000;
    public static final double zPJpxWz;
    public volatile boolean aXYSYCVY;
    public AtomicReference eLbhX59K;
    public XbU7b eszJ2B0a;
    public ArrayList ivfTYNl;
    public int osx7Pl0E;
    public AtomicReference zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static final MY3jR eszJ2B0a = new MY3jR();
    }

    /* JADX INFO: renamed from: xcdch1g.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static /* synthetic */ class C2334MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[xcdch1g.RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[xcdch1g.RFQ3AA8.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[xcdch1g.RFQ3AA8.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[xcdch1g.RFQ3AA8.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[xcdch1g.RFQ3AA8.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void onBandwidthStateChange(xcdch1g.RFQ3AA8 rfq3aa8, Double d10);
    }

    static {
        double d10 = 100.0d - 20;
        zPJpxWz = 100.0d / d10;
        qLLw0g = d10 / 100.0d;
    }

    public static void rjljd6i(int i10, int i11, int i12) {
        dUI84 = i10;
        oZ7qYn = i11;
        rjljd6i = i12;
    }

    public static MY3jR zDWsfFRp() {
        return AAnYcst.eszJ2B0a;
    }

    public synchronized xcdch1g.RFQ3AA8 aXYSYCVY() {
        XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b == null) {
            return xcdch1g.RFQ3AA8.UNKNOWN;
        }
        return ivfTYNl(xbU7b.aXYSYCVY());
    }

    public xcdch1g.RFQ3AA8 dUI84(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 != null) {
            this.ivfTYNl.add(rfq3aa8);
        }
        return (xcdch1g.RFQ3AA8) this.eLbhX59K.get();
    }

    public synchronized double eLbhX59K() {
        XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b == null) {
            return -1.0d;
        }
        return xbU7b.aXYSYCVY();
    }

    public synchronized void eszJ2B0a(long j10, long j11) {
        double d10 = ((j10 * 1.0d) / j11) * 8.0d;
        if (j11 == 0 || d10 < 1.0d) {
            return;
        }
        try {
            this.eszJ2B0a.eszJ2B0a(d10);
            if (!this.aXYSYCVY) {
                if (this.eLbhX59K.get() != aXYSYCVY()) {
                    this.aXYSYCVY = true;
                    this.zDWsfFRp = new AtomicReference(aXYSYCVY());
                }
                return;
            }
            this.osx7Pl0E++;
            if (aXYSYCVY() != this.zDWsfFRp.get()) {
                this.aXYSYCVY = false;
                this.osx7Pl0E = 1;
            }
            if (this.osx7Pl0E < 5.0d || !zPJpxWz()) {
                return;
            }
            this.aXYSYCVY = false;
            this.osx7Pl0E = 1;
            this.eLbhX59K.set((xcdch1g.RFQ3AA8) this.zDWsfFRp.get());
            osx7Pl0E();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final xcdch1g.RFQ3AA8 ivfTYNl(double d10) {
        if (d10 < 0.0d) {
            return xcdch1g.RFQ3AA8.UNKNOWN;
        }
        if (d10 < dUI84) {
            return xcdch1g.RFQ3AA8.POOR;
        }
        if (d10 < oZ7qYn) {
            return xcdch1g.RFQ3AA8.MODERATE;
        }
        return d10 < ((double) rjljd6i) ? xcdch1g.RFQ3AA8.GOOD : xcdch1g.RFQ3AA8.EXCELLENT;
    }

    public void oZ7qYn(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 != null) {
            this.ivfTYNl.remove(rfq3aa8);
        }
    }

    public final void osx7Pl0E() {
        int size = this.ivfTYNl.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((RFQ3AA8) this.ivfTYNl.get(i10)).onBandwidthStateChange((xcdch1g.RFQ3AA8) this.eLbhX59K.get(), Double.valueOf(eLbhX59K()));
        }
    }

    public final boolean zPJpxWz() {
        double d10;
        double d11;
        int i10;
        if (this.eszJ2B0a == null) {
            return false;
        }
        int i11 = C2334MY3jR.eszJ2B0a[((xcdch1g.RFQ3AA8) this.eLbhX59K.get()).ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                d11 = dUI84;
                i10 = oZ7qYn;
            } else if (i11 == 3) {
                d11 = oZ7qYn;
                i10 = rjljd6i;
            } else {
                if (i11 != 4) {
                    return true;
                }
                d11 = rjljd6i;
                d10 = 3.4028234663852886E38d;
            }
            d10 = i10;
        } else {
            d10 = dUI84;
            d11 = 0.0d;
        }
        double dAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        if (dAXYSYCVY > d10) {
            if (dAXYSYCVY > d10 * zPJpxWz) {
                return true;
            }
        } else if (dAXYSYCVY < d11 * qLLw0g) {
            return true;
        }
        return false;
    }

    public MY3jR() {
        this.eszJ2B0a = new XbU7b(0.05d);
        this.aXYSYCVY = false;
        this.eLbhX59K = new AtomicReference(xcdch1g.RFQ3AA8.UNKNOWN);
        this.ivfTYNl = new ArrayList();
    }
}
