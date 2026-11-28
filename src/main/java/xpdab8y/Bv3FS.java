package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS implements VVpVRy {
    public final l1vhbl.LksRT6[] aXYSYCVY;
    public boolean eLbhX59K;
    public final List eszJ2B0a;
    public int ivfTYNl;
    public long osx7Pl0E = -9223372036854775807L;
    public int zDWsfFRp;

    public Bv3FS(List list) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = new l1vhbl.LksRT6[list.size()];
    }

    public final boolean aXYSYCVY(t3jmd7k.ZKBAd zKBAd, int i10) {
        if (zKBAd.eszJ2B0a() == 0) {
            return false;
        }
        if (zKBAd.jdF33N() != i10) {
            this.eLbhX59K = false;
        }
        this.zDWsfFRp--;
        return this.eLbhX59K;
    }

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.eLbhX59K = false;
        this.osx7Pl0E = -9223372036854775807L;
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        if (this.eLbhX59K) {
            if (this.zDWsfFRp != 2 || aXYSYCVY(zKBAd, 32)) {
                if (this.zDWsfFRp != 1 || aXYSYCVY(zKBAd, 0)) {
                    int iIvfTYNl = zKBAd.ivfTYNl();
                    int iEszJ2B0a = zKBAd.eszJ2B0a();
                    for (l1vhbl.LksRT6 lksRT6 : this.aXYSYCVY) {
                        zKBAd.fIz14cTt(iIvfTYNl);
                        lksRT6.eLbhX59K(zKBAd, iEszJ2B0a);
                    }
                    this.ivfTYNl += iEszJ2B0a;
                }
            }
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        for (int i10 = 0; i10 < this.aXYSYCVY.length; i10++) {
            AfGFIA.MY3jR mY3jR = (AfGFIA.MY3jR) this.eszJ2B0a.get(i10);
            lNd998w.eszJ2B0a();
            l1vhbl.LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(lNd998w.eLbhX59K(), 3);
            lksRT6RJCQt16.aXYSYCVY(new LzHtV.AAnYcst().rrOpSI(lNd998w.aXYSYCVY()).pXVfQS("application/dvbsubs").hOK23P5(Collections.singletonList(mY3jR.eLbhX59K)).gOqrBax(mY3jR.eszJ2B0a).gA0EO());
            this.aXYSYCVY[i10] = lksRT6RJCQt16;
        }
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.eLbhX59K = true;
        if (j10 != -9223372036854775807L) {
            this.osx7Pl0E = j10;
        }
        this.ivfTYNl = 0;
        this.zDWsfFRp = 2;
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
        if (this.eLbhX59K) {
            if (this.osx7Pl0E != -9223372036854775807L) {
                for (l1vhbl.LksRT6 lksRT6 : this.aXYSYCVY) {
                    lksRT6.osx7Pl0E(this.osx7Pl0E, 1, this.ivfTYNl, 0, null);
                }
            }
            this.eLbhX59K = false;
        }
    }
}
