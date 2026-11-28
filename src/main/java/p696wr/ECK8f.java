package p696wr;

import java.io.IOException;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.LNd998w;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class ECK8f {
    public Jg4Z0Io9 aXYSYCVY;
    public boolean eszJ2B0a;
    public static final JmXmcSi eLbhX59K = new JmXmcSi("2.5.29.9");
    public static final JmXmcSi zDWsfFRp = new JmXmcSi("2.5.29.14");
    public static final JmXmcSi ivfTYNl = new JmXmcSi("2.5.29.15");
    public static final JmXmcSi osx7Pl0E = new JmXmcSi("2.5.29.16");
    public static final JmXmcSi dUI84 = new JmXmcSi("2.5.29.17");
    public static final JmXmcSi oZ7qYn = new JmXmcSi("2.5.29.18");
    public static final JmXmcSi rjljd6i = new JmXmcSi("2.5.29.19");
    public static final JmXmcSi zPJpxWz = new JmXmcSi("2.5.29.20");
    public static final JmXmcSi qLLw0g = new JmXmcSi("2.5.29.21");
    public static final JmXmcSi q1ORKN = new JmXmcSi("2.5.29.23");
    public static final JmXmcSi uTIfLNK0 = new JmXmcSi("2.5.29.24");
    public static final JmXmcSi uYRSwDm = new JmXmcSi("2.5.29.27");
    public static final JmXmcSi yxejkub = new JmXmcSi("2.5.29.28");
    public static final JmXmcSi mTWLV = new JmXmcSi("2.5.29.29");
    public static final JmXmcSi rJCQt16 = new JmXmcSi("2.5.29.30");
    public static final JmXmcSi jAM6dcNA = new JmXmcSi("2.5.29.31");
    public static final JmXmcSi rtsRj = new JmXmcSi("2.5.29.32");
    public static final JmXmcSi oyaOvpOs = new JmXmcSi("2.5.29.33");
    public static final JmXmcSi n84TFkA9 = new JmXmcSi("2.5.29.35");
    public static final JmXmcSi bsO5Vo = new JmXmcSi("2.5.29.36");
    public static final JmXmcSi sMxPLer = new JmXmcSi("2.5.29.37");
    public static final JmXmcSi c1pvtY = new JmXmcSi("2.5.29.46");
    public static final JmXmcSi eImdmIyv = new JmXmcSi("2.5.29.54");
    public static final JmXmcSi mK94T = new JmXmcSi("1.3.6.1.5.5.7.1.1");
    public static final JmXmcSi eTQUrp = new JmXmcSi("1.3.6.1.5.5.7.1.11");
    public static final JmXmcSi nyeBEo = new JmXmcSi("1.3.6.1.5.5.7.1.12");
    public static final JmXmcSi wtGiK9b = new JmXmcSi("1.3.6.1.5.5.7.1.2");
    public static final JmXmcSi jdF33N = new JmXmcSi("1.3.6.1.5.5.7.1.3");
    public static final JmXmcSi gA0EO = new JmXmcSi("1.3.6.1.5.5.7.1.4");
    public static final JmXmcSi fk0tr = new JmXmcSi("2.5.29.56");
    public static final JmXmcSi z3luKc = new JmXmcSi("2.5.29.55");

    public ECK8f(LNd998w lNd998w, Jg4Z0Io9 jg4Z0Io9) {
        this.eszJ2B0a = lNd998w.ceTXybVl();
        this.aXYSYCVY = jg4Z0Io9;
    }

    public static RkdvoZ eszJ2B0a(ECK8f eCK8f) {
        try {
            return RkdvoZ.sMxPLer(eCK8f.aXYSYCVY().egsKh());
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't convert extension: " + e10);
        }
    }

    public Jg4Z0Io9 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ECK8f)) {
            return false;
        }
        ECK8f eCK8f = (ECK8f) obj;
        return eCK8f.aXYSYCVY().mTWLV(aXYSYCVY()) && eCK8f.eLbhX59K() == eLbhX59K();
    }

    public int hashCode() {
        return eLbhX59K() ? aXYSYCVY().hashCode() : ~aXYSYCVY().hashCode();
    }

    public ECK8f(boolean z10, Jg4Z0Io9 jg4Z0Io9) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = jg4Z0Io9;
    }
}
