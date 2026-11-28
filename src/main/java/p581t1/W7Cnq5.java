package p581t1;

import java.util.Formatter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 {
    public final LNd998w[] aXYSYCVY;
    public final RFQ3AA8 eszJ2B0a;

    public W7Cnq5(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = new RFQ3AA8(rfq3aa8);
        this.aXYSYCVY = new LNd998w[(rfq3aa8.ivfTYNl() - rfq3aa8.dUI84()) + 1];
    }

    public final LNd998w aXYSYCVY(int i10) {
        return this.aXYSYCVY[ivfTYNl(i10)];
    }

    public final LNd998w eLbhX59K(int i10) {
        LNd998w lNd998w;
        LNd998w lNd998w2;
        LNd998w lNd998wAXYSYCVY = aXYSYCVY(i10);
        if (lNd998wAXYSYCVY != null) {
            return lNd998wAXYSYCVY;
        }
        for (int i11 = 1; i11 < 5; i11++) {
            int iIvfTYNl = ivfTYNl(i10) - i11;
            if (iIvfTYNl >= 0 && (lNd998w2 = this.aXYSYCVY[iIvfTYNl]) != null) {
                return lNd998w2;
            }
            int iIvfTYNl2 = ivfTYNl(i10) + i11;
            LNd998w[] lNd998wArr = this.aXYSYCVY;
            if (iIvfTYNl2 < lNd998wArr.length && (lNd998w = lNd998wArr[iIvfTYNl2]) != null) {
                return lNd998w;
            }
        }
        return null;
    }

    public final RFQ3AA8 eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int ivfTYNl(int i10) {
        return i10 - this.eszJ2B0a.dUI84();
    }

    public final void osx7Pl0E(int i10, LNd998w lNd998w) {
        this.aXYSYCVY[ivfTYNl(i10)] = lNd998w;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i10 = 0;
            for (LNd998w lNd998w : this.aXYSYCVY) {
                if (lNd998w == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i10));
                    i10++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i10), Integer.valueOf(lNd998w.eLbhX59K()), Integer.valueOf(lNd998w.ivfTYNl()));
                    i10++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    formatter.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    public final LNd998w[] zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
