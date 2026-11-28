package ce98vs;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.paytm.network.utils.RedirectTrail;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.JmXmcSi;
import l1vhbl.LksRT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Lx1jI implements l1vhbl.GU39Hcg {
    public l1vhbl.JQAVH dUI84;
    public final GU39Hcg eszJ2B0a;
    public LksRT6 oZ7qYn;
    public int rjljd6i;
    public final LzHtV zDWsfFRp;
    public final LNd998w aXYSYCVY = new LNd998w();
    public final ZKBAd eLbhX59K = new ZKBAd();
    public final List ivfTYNl = new ArrayList();
    public final List osx7Pl0E = new ArrayList();
    public int zPJpxWz = 0;
    public long qLLw0g = -9223372036854775807L;

    public Lx1jI(GU39Hcg gU39Hcg, LzHtV lzHtV) {
        this.eszJ2B0a = gU39Hcg;
        this.zDWsfFRp = lzHtV.aXYSYCVY().pXVfQS("text/x-exoplayer-cues").ceTXybVl(lzHtV.ca3iT).gA0EO();
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
        t3jmd7k.MY3jR.osx7Pl0E(this.zPJpxWz == 0);
        this.dUI84 = jqavh;
        this.oZ7qYn = jqavh.rJCQt16(0, 3);
        this.dUI84.uYRSwDm();
        this.dUI84.osx7Pl0E(new JmXmcSi(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.oZ7qYn.aXYSYCVY(this.zDWsfFRp);
        this.zPJpxWz = 1;
    }

    public final boolean dUI84(l1vhbl.HicDZW hicDZW) {
        return hicDZW.eszJ2B0a((hicDZW.getLength() > (-1L) ? 1 : (hicDZW.getLength() == (-1L) ? 0 : -1)) != 0 ? com.google.common.primitives.LNd998w.zDWsfFRp(hicDZW.getLength()) : RedirectTrail.MAX_SERIALIZED_LEN) == -1;
    }

    public final void eLbhX59K() throws IGWlX, InterruptedIOException {
        try {
            Bv3FS bv3FS = (Bv3FS) this.eszJ2B0a.eszJ2B0a();
            while (bv3FS == null) {
                Thread.sleep(5L);
                bv3FS = (Bv3FS) this.eszJ2B0a.eszJ2B0a();
            }
            bv3FS.oyaOvpOs(this.rjljd6i);
            bv3FS.gmzPK.put(this.eLbhX59K.zDWsfFRp(), 0, this.rjljd6i);
            bv3FS.gmzPK.limit(this.rjljd6i);
            this.eszJ2B0a.zDWsfFRp(bv3FS);
            VVpVRy vVpVRy = (VVpVRy) this.eszJ2B0a.eLbhX59K();
            while (vVpVRy == null) {
                Thread.sleep(5L);
                vVpVRy = (VVpVRy) this.eszJ2B0a.eLbhX59K();
            }
            for (int i10 = 0; i10 < vVpVRy.osx7Pl0E(); i10++) {
                byte[] bArrEszJ2B0a = this.aXYSYCVY.eszJ2B0a(vVpVRy.oZ7qYn(vVpVRy.eszJ2B0a(i10)));
                this.ivfTYNl.add(Long.valueOf(vVpVRy.eszJ2B0a(i10)));
                this.osx7Pl0E.add(new ZKBAd(bArrEszJ2B0a));
            }
            vVpVRy.rtsRj();
        } catch (HicDZW e10) {
            throw IGWlX.createForMalformedContainer("SubtitleDecoder failed.", e10);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        int i10 = this.zPJpxWz;
        t3jmd7k.MY3jR.osx7Pl0E((i10 == 0 || i10 == 5) ? false : true);
        this.qLLw0g = j11;
        if (this.zPJpxWz == 2) {
            this.zPJpxWz = 1;
        }
        if (this.zPJpxWz == 4) {
            this.zPJpxWz = 3;
        }
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws IGWlX, InterruptedIOException {
        int i10 = this.zPJpxWz;
        t3jmd7k.MY3jR.osx7Pl0E((i10 == 0 || i10 == 5) ? false : true);
        if (this.zPJpxWz == 1) {
            this.eLbhX59K.myMyVU(hicDZW.getLength() != -1 ? com.google.common.primitives.LNd998w.zDWsfFRp(hicDZW.getLength()) : RedirectTrail.MAX_SERIALIZED_LEN);
            this.rjljd6i = 0;
            this.zPJpxWz = 2;
        }
        if (this.zPJpxWz == 2 && zDWsfFRp(hicDZW)) {
            eLbhX59K();
            oZ7qYn();
            this.zPJpxWz = 4;
        }
        if (this.zPJpxWz == 3 && dUI84(hicDZW)) {
            oZ7qYn();
            this.zPJpxWz = 4;
        }
        return this.zPJpxWz == 4 ? -1 : 0;
    }

    public final void oZ7qYn() {
        t3jmd7k.MY3jR.oZ7qYn(this.oZ7qYn);
        t3jmd7k.MY3jR.osx7Pl0E(this.ivfTYNl.size() == this.osx7Pl0E.size());
        long j10 = this.qLLw0g;
        for (int iOsx7Pl0E = j10 == -9223372036854775807L ? 0 : YcaGN.osx7Pl0E(this.ivfTYNl, Long.valueOf(j10), true, true); iOsx7Pl0E < this.osx7Pl0E.size(); iOsx7Pl0E++) {
            ZKBAd zKBAd = (ZKBAd) this.osx7Pl0E.get(iOsx7Pl0E);
            zKBAd.fIz14cTt(0);
            int length = zKBAd.zDWsfFRp().length;
            this.oZ7qYn.eLbhX59K(zKBAd, length);
            this.oZ7qYn.osx7Pl0E(((Long) this.ivfTYNl.get(iOsx7Pl0E)).longValue(), 1, length, 0, null);
        }
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        return true;
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
        if (this.zPJpxWz == 5) {
            return;
        }
        this.eszJ2B0a.release();
        this.zPJpxWz = 5;
    }

    public final boolean zDWsfFRp(l1vhbl.HicDZW hicDZW) {
        int iAXYSYCVY = this.eLbhX59K.aXYSYCVY();
        int i10 = this.rjljd6i;
        if (iAXYSYCVY == i10) {
            this.eLbhX59K.eLbhX59K(i10 + RedirectTrail.MAX_SERIALIZED_LEN);
        }
        int i11 = hicDZW.read(this.eLbhX59K.zDWsfFRp(), this.rjljd6i, this.eLbhX59K.aXYSYCVY() - this.rjljd6i);
        if (i11 != -1) {
            this.rjljd6i += i11;
        }
        long length = hicDZW.getLength();
        return (length != -1 && ((long) this.rjljd6i) == length) || i11 == -1;
    }
}
