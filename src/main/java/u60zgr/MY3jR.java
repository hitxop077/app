package u60zgr;

import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.paytm.network.utils.RedirectTrail;
import l1vhbl.GU39Hcg;
import l1vhbl.HicDZW;
import l1vhbl.JQAVH;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.XR9Xco;
import t3jmd7k.ZKBAd;
import twssb0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements GU39Hcg {
    public JQAVH aXYSYCVY;
    public MotionPhotoMetadata dUI84;
    public int eLbhX59K;
    public int ivfTYNl;
    public HicDZW oZ7qYn;
    public RFQ3AA8 rjljd6i;
    public int zDWsfFRp;
    public Lx1jI zPJpxWz;
    public final ZKBAd eszJ2B0a = new ZKBAd(6);
    public long osx7Pl0E = -1;

    public static MotionPhotoMetadata dUI84(String str, long j10) {
        AAnYcst aAnYcstEszJ2B0a;
        if (j10 == -1 || (aAnYcstEszJ2B0a = N1vNRFSd.eszJ2B0a(str)) == null) {
            return null;
        }
        return aAnYcstEszJ2B0a.eszJ2B0a(j10);
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public final void eLbhX59K(HicDZW hicDZW) {
        this.eszJ2B0a.myMyVU(2);
        hicDZW.oZ7qYn(this.eszJ2B0a.zDWsfFRp(), 0, 2);
        hicDZW.q1ORKN(this.eszJ2B0a.d3penA() - 2);
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        if (j10 == 0) {
            this.eLbhX59K = 0;
            this.zPJpxWz = null;
        } else if (this.eLbhX59K == 5) {
            ((Lx1jI) t3jmd7k.MY3jR.ivfTYNl(this.zPJpxWz)).eszJ2B0a(j10, j11);
        }
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
        int i10 = this.eLbhX59K;
        if (i10 == 0) {
            zPJpxWz(hicDZW);
            return 0;
        }
        if (i10 == 1) {
            q1ORKN(hicDZW);
            return 0;
        }
        if (i10 == 2) {
            qLLw0g(hicDZW);
            return 0;
        }
        if (i10 == 4) {
            long position = hicDZW.getPosition();
            long j10 = this.osx7Pl0E;
            if (position != j10) {
                jg4Z0Io9.eszJ2B0a = j10;
                return 1;
            }
            uTIfLNK0(hicDZW);
            return 0;
        }
        if (i10 != 5) {
            if (i10 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.rjljd6i == null || hicDZW != this.oZ7qYn) {
            this.oZ7qYn = hicDZW;
            this.rjljd6i = new RFQ3AA8(hicDZW, this.osx7Pl0E);
        }
        int iIvfTYNl = ((Lx1jI) t3jmd7k.MY3jR.ivfTYNl(this.zPJpxWz)).ivfTYNl(this.rjljd6i, jg4Z0Io9);
        if (iIvfTYNl == 1) {
            jg4Z0Io9.eszJ2B0a += this.osx7Pl0E;
        }
        return iIvfTYNl;
    }

    public final void oZ7qYn(Metadata.Entry... entryArr) {
        ((JQAVH) t3jmd7k.MY3jR.ivfTYNl(this.aXYSYCVY)).rJCQt16(RedirectTrail.MAX_SERIALIZED_LEN, 4).aXYSYCVY(new LzHtV.AAnYcst().f4bPf("image/jpeg").jNLC3lHE(new Metadata(entryArr)).gA0EO());
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(HicDZW hicDZW) {
        if (rjljd6i(hicDZW) != 65496) {
            return false;
        }
        int iRjljd6i = rjljd6i(hicDZW);
        this.zDWsfFRp = iRjljd6i;
        if (iRjljd6i == 65504) {
            eLbhX59K(hicDZW);
            this.zDWsfFRp = rjljd6i(hicDZW);
        }
        if (this.zDWsfFRp != 65505) {
            return false;
        }
        hicDZW.q1ORKN(2);
        this.eszJ2B0a.myMyVU(6);
        hicDZW.oZ7qYn(this.eszJ2B0a.zDWsfFRp(), 0, 6);
        return this.eszJ2B0a.fk0tr() == 1165519206 && this.eszJ2B0a.d3penA() == 0;
    }

    public final void q1ORKN(HicDZW hicDZW) {
        this.eszJ2B0a.myMyVU(2);
        hicDZW.readFully(this.eszJ2B0a.zDWsfFRp(), 0, 2);
        this.ivfTYNl = this.eszJ2B0a.d3penA() - 2;
        this.eLbhX59K = 2;
    }

    public final void qLLw0g(HicDZW hicDZW) {
        String strC1pvtY;
        if (this.zDWsfFRp == 65505) {
            ZKBAd zKBAd = new ZKBAd(this.ivfTYNl);
            hicDZW.readFully(zKBAd.zDWsfFRp(), 0, this.ivfTYNl);
            if (this.dUI84 == null && "http://ns.adobe.com/xap/1.0/".equals(zKBAd.c1pvtY()) && (strC1pvtY = zKBAd.c1pvtY()) != null) {
                MotionPhotoMetadata motionPhotoMetadataDUI84 = dUI84(strC1pvtY, hicDZW.getLength());
                this.dUI84 = motionPhotoMetadataDUI84;
                if (motionPhotoMetadataDUI84 != null) {
                    this.osx7Pl0E = motionPhotoMetadataDUI84.zYD7SXW6;
                }
            }
        } else {
            hicDZW.uTIfLNK0(this.ivfTYNl);
        }
        this.eLbhX59K = 0;
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
        Lx1jI lx1jI = this.zPJpxWz;
        if (lx1jI != null) {
            lx1jI.release();
        }
    }

    public final int rjljd6i(HicDZW hicDZW) {
        this.eszJ2B0a.myMyVU(2);
        hicDZW.oZ7qYn(this.eszJ2B0a.zDWsfFRp(), 0, 2);
        return this.eszJ2B0a.d3penA();
    }

    public final void uTIfLNK0(HicDZW hicDZW) {
        if (!hicDZW.rjljd6i(this.eszJ2B0a.zDWsfFRp(), 0, 1, true)) {
            zDWsfFRp();
            return;
        }
        hicDZW.zPJpxWz();
        if (this.zPJpxWz == null) {
            this.zPJpxWz = new Lx1jI();
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(hicDZW, this.osx7Pl0E);
        this.rjljd6i = rfq3aa8;
        if (!this.zPJpxWz.osx7Pl0E(rfq3aa8)) {
            zDWsfFRp();
        } else {
            this.zPJpxWz.aXYSYCVY(new LNd998w(this.osx7Pl0E, (JQAVH) t3jmd7k.MY3jR.ivfTYNl(this.aXYSYCVY)));
            uYRSwDm();
        }
    }

    public final void uYRSwDm() {
        oZ7qYn((Metadata.Entry) t3jmd7k.MY3jR.ivfTYNl(this.dUI84));
        this.eLbhX59K = 5;
    }

    public final void zDWsfFRp() {
        oZ7qYn(new Metadata.Entry[0]);
        ((JQAVH) t3jmd7k.MY3jR.ivfTYNl(this.aXYSYCVY)).uYRSwDm();
        this.aXYSYCVY.osx7Pl0E(new XR9Xco.AAnYcst(-9223372036854775807L));
        this.eLbhX59K = 6;
    }

    public final void zPJpxWz(HicDZW hicDZW) {
        this.eszJ2B0a.myMyVU(2);
        hicDZW.readFully(this.eszJ2B0a.zDWsfFRp(), 0, 2);
        int iD3penA = this.eszJ2B0a.d3penA();
        this.zDWsfFRp = iD3penA;
        if (iD3penA == 65498) {
            if (this.osx7Pl0E != -1) {
                this.eLbhX59K = 4;
                return;
            } else {
                zDWsfFRp();
                return;
            }
        }
        if ((iD3penA < 65488 || iD3penA > 65497) && iD3penA != 65281) {
            this.eLbhX59K = 1;
        }
    }
}
