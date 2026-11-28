package xpdab8y;

import com.google.android.exoplayer2.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc implements VVpVRy {
    public l1vhbl.LksRT6 aXYSYCVY;
    public boolean eLbhX59K;
    public int ivfTYNl;
    public int osx7Pl0E;
    public final t3jmd7k.ZKBAd eszJ2B0a = new t3jmd7k.ZKBAd(10);
    public long zDWsfFRp = -9223372036854775807L;

    @Override // xpdab8y.VVpVRy
    public void eLbhX59K() {
        this.eLbhX59K = false;
        this.zDWsfFRp = -9223372036854775807L;
    }

    @Override // xpdab8y.VVpVRy
    public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
        t3jmd7k.MY3jR.oZ7qYn(this.aXYSYCVY);
        if (this.eLbhX59K) {
            int iEszJ2B0a = zKBAd.eszJ2B0a();
            int i10 = this.osx7Pl0E;
            if (i10 < 10) {
                int iMin = Math.min(iEszJ2B0a, 10 - i10);
                System.arraycopy(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl(), this.eszJ2B0a.zDWsfFRp(), this.osx7Pl0E, iMin);
                if (this.osx7Pl0E + iMin == 10) {
                    this.eszJ2B0a.fIz14cTt(0);
                    if (73 != this.eszJ2B0a.jdF33N() || 68 != this.eszJ2B0a.jdF33N() || 51 != this.eszJ2B0a.jdF33N()) {
                        t3jmd7k.O5Z56VT6.rjljd6i("Id3Reader", "Discarding invalid ID3 tag");
                        this.eLbhX59K = false;
                        return;
                    } else {
                        this.eszJ2B0a.sVizei(3);
                        this.ivfTYNl = this.eszJ2B0a.wtGiK9b() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iEszJ2B0a, this.ivfTYNl - this.osx7Pl0E);
            this.aXYSYCVY.eLbhX59K(zKBAd, iMin2);
            this.osx7Pl0E += iMin2;
        }
    }

    @Override // xpdab8y.VVpVRy
    public void ivfTYNl(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        lNd998w.eszJ2B0a();
        l1vhbl.LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(lNd998w.eLbhX59K(), 5);
        this.aXYSYCVY = lksRT6RJCQt16;
        lksRT6RJCQt16.aXYSYCVY(new LzHtV.AAnYcst().rrOpSI(lNd998w.aXYSYCVY()).pXVfQS("application/id3").gA0EO());
    }

    @Override // xpdab8y.VVpVRy
    public void osx7Pl0E(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.eLbhX59K = true;
        if (j10 != -9223372036854775807L) {
            this.zDWsfFRp = j10;
        }
        this.ivfTYNl = 0;
        this.osx7Pl0E = 0;
    }

    @Override // xpdab8y.VVpVRy
    public void zDWsfFRp() {
        int i10;
        t3jmd7k.MY3jR.oZ7qYn(this.aXYSYCVY);
        if (this.eLbhX59K && (i10 = this.ivfTYNl) != 0 && this.osx7Pl0E == i10) {
            long j10 = this.zDWsfFRp;
            if (j10 != -9223372036854775807L) {
                this.aXYSYCVY.osx7Pl0E(j10, 1, i10, 0, null);
            }
            this.eLbhX59K = false;
        }
    }
}
