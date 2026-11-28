package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import t3jmd7k.QChIE25g;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 implements PGzD6265 {
    public QChIE25g aXYSYCVY;
    public l1vhbl.LksRT6 eLbhX59K;
    public LzHtV eszJ2B0a;

    public Jg4Z0Io9(String str) {
        this.eszJ2B0a = new LzHtV.AAnYcst().pXVfQS(str).gA0EO();
    }

    @Override // xpdab8y.PGzD6265
    public void aXYSYCVY(QChIE25g qChIE25g, l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        this.aXYSYCVY = qChIE25g;
        lNd998w.eszJ2B0a();
        l1vhbl.LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(lNd998w.eLbhX59K(), 5);
        this.eLbhX59K = lksRT6RJCQt16;
        lksRT6RJCQt16.aXYSYCVY(this.eszJ2B0a);
    }

    public final void eLbhX59K() {
        t3jmd7k.MY3jR.oZ7qYn(this.aXYSYCVY);
        YcaGN.zPJpxWz(this.eLbhX59K);
    }

    @Override // xpdab8y.PGzD6265
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        eLbhX59K();
        long jZDWsfFRp = this.aXYSYCVY.zDWsfFRp();
        long jIvfTYNl = this.aXYSYCVY.ivfTYNl();
        if (jZDWsfFRp == -9223372036854775807L || jIvfTYNl == -9223372036854775807L) {
            return;
        }
        LzHtV lzHtV = this.eszJ2B0a;
        if (jIvfTYNl != lzHtV.sRtu3PUY) {
            LzHtV lzHtVGA0EO = lzHtV.aXYSYCVY().gbFHS2(jIvfTYNl).gA0EO();
            this.eszJ2B0a = lzHtVGA0EO;
            this.eLbhX59K.aXYSYCVY(lzHtVGA0EO);
        }
        int iEszJ2B0a = zKBAd.eszJ2B0a();
        this.eLbhX59K.eLbhX59K(zKBAd, iEszJ2B0a);
        this.eLbhX59K.osx7Pl0E(jZDWsfFRp, 1, iEszJ2B0a, 0, null);
    }
}
