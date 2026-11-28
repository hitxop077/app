package j5fm6f;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import java.io.EOFException;
import l1vhbl.AXWzg4r;
import l1vhbl.JQAVH;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.LksRT6;
import l1vhbl.O5Z56VT6;
import l1vhbl.VVpVRy;
import p497q7.SFMiYa;
import q57uv07c.QLaNltKD;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements l1vhbl.GU39Hcg {
    public final long aXYSYCVY;
    public final LksRT6 dUI84;
    public final ZKBAd eLbhX59K;
    public final int eszJ2B0a;
    public final O5Z56VT6 ivfTYNl;
    public boolean jAM6dcNA;
    public int mTWLV;
    public JQAVH oZ7qYn;
    public final AXWzg4r osx7Pl0E;
    public long oyaOvpOs;
    public Metadata q1ORKN;
    public int qLLw0g;
    public W7Cnq5 rJCQt16;
    public LksRT6 rjljd6i;
    public boolean rtsRj;
    public long uTIfLNK0;
    public long uYRSwDm;
    public long yxejkub;
    public final QLaNltKD.MY3jR zDWsfFRp;
    public LksRT6 zPJpxWz;
    public static final VVpVRy n84TFkA9 = new VVpVRy() { // from class: j5fm6f.LNd998w
        @Override // l1vhbl.VVpVRy
        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
            return XbU7b.eLbhX59K();
        }
    };
    public static final ac4fz.AAnYcst.MY3jR bsO5Vo = new ac4fz.AAnYcst.MY3jR() { // from class: j5fm6f.N1vNRFSd
        @Override // ac4fz.AAnYcst.MY3jR
        public final boolean eszJ2B0a(int i10, int i11, int i12, int i13, int i14) {
            return XbU7b.zDWsfFRp(i10, i11, i12, i13, i14);
        }
    };

    public XbU7b() {
        this(0);
    }

    private void dUI84() {
        t3jmd7k.MY3jR.oZ7qYn(this.rjljd6i);
        YcaGN.zPJpxWz(this.oZ7qYn);
    }

    public static /* synthetic */ l1vhbl.GU39Hcg[] eLbhX59K() {
        return new l1vhbl.GU39Hcg[]{new XbU7b()};
    }

    public static long q1ORKN(Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int iZDWsfFRp = metadata.zDWsfFRp();
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            Metadata.Entry entryELbhX59K = metadata.eLbhX59K(i10);
            if (entryELbhX59K instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entryELbhX59K;
                if (textInformationFrame.njNibPNp.equals("TLEN")) {
                    return YcaGN.asrpyB(Long.parseLong(textInformationFrame.gmzPK));
                }
            }
        }
        return -9223372036854775807L;
    }

    private int rtsRj(l1vhbl.HicDZW hicDZW) {
        if (this.mTWLV == 0) {
            hicDZW.zPJpxWz();
            if (rJCQt16(hicDZW)) {
                return -1;
            }
            this.eLbhX59K.fIz14cTt(0);
            int iUYRSwDm = this.eLbhX59K.uYRSwDm();
            if (!uYRSwDm(iUYRSwDm, this.qLLw0g) || QLaNltKD.zPJpxWz(iUYRSwDm) == -1) {
                hicDZW.uTIfLNK0(1);
                this.qLLw0g = 0;
                return 0;
            }
            this.zDWsfFRp.eszJ2B0a(iUYRSwDm);
            if (this.uTIfLNK0 == -9223372036854775807L) {
                this.uTIfLNK0 = this.rJCQt16.oZ7qYn(hicDZW.getPosition());
                if (this.aXYSYCVY != -9223372036854775807L) {
                    this.uTIfLNK0 += this.aXYSYCVY - this.rJCQt16.oZ7qYn(0L);
                }
            }
            QLaNltKD.MY3jR mY3jR = this.zDWsfFRp;
            this.mTWLV = mY3jR.eLbhX59K;
            W7Cnq5 w7Cnq5 = this.rJCQt16;
            if (w7Cnq5 instanceof AAnYcst) {
                AAnYcst aAnYcst = (AAnYcst) w7Cnq5;
                aAnYcst.aXYSYCVY(rjljd6i(this.uYRSwDm + ((long) mY3jR.dUI84)), hicDZW.getPosition() + ((long) this.zDWsfFRp.eLbhX59K));
                if (this.rtsRj && aAnYcst.eszJ2B0a(this.oyaOvpOs)) {
                    this.rtsRj = false;
                    this.zPJpxWz = this.rjljd6i;
                }
            }
        }
        int iIvfTYNl = this.zPJpxWz.ivfTYNl(hicDZW, this.mTWLV, true);
        if (iIvfTYNl == -1) {
            return -1;
        }
        int i10 = this.mTWLV - iIvfTYNl;
        this.mTWLV = i10;
        if (i10 > 0) {
            return 0;
        }
        this.zPJpxWz.osx7Pl0E(rjljd6i(this.uYRSwDm), 1, this.zDWsfFRp.eLbhX59K, 0, null);
        this.uYRSwDm += (long) this.zDWsfFRp.dUI84;
        this.mTWLV = 0;
        return 0;
    }

    public static int uTIfLNK0(ZKBAd zKBAd, int i10) {
        if (zKBAd.osx7Pl0E() >= i10 + 4) {
            zKBAd.fIz14cTt(i10);
            int iUYRSwDm = zKBAd.uYRSwDm();
            if (iUYRSwDm == 1483304551 || iUYRSwDm == 1231971951) {
                return iUYRSwDm;
            }
        }
        if (zKBAd.osx7Pl0E() < 40) {
            return 0;
        }
        zKBAd.fIz14cTt(36);
        return zKBAd.uYRSwDm() == 1447187017 ? 1447187017 : 0;
    }

    public static boolean uYRSwDm(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    public static RFQ3AA8 yxejkub(Metadata metadata, long j10) {
        if (metadata == null) {
            return null;
        }
        int iZDWsfFRp = metadata.zDWsfFRp();
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            Metadata.Entry entryELbhX59K = metadata.eLbhX59K(i10);
            if (entryELbhX59K instanceof MlltFrame) {
                return RFQ3AA8.eszJ2B0a(j10, (MlltFrame) entryELbhX59K, q1ORKN(metadata));
            }
        }
        return null;
    }

    public static /* synthetic */ boolean zDWsfFRp(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(JQAVH jqavh) {
        this.oZ7qYn = jqavh;
        LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(0, 1);
        this.rjljd6i = lksRT6RJCQt16;
        this.zPJpxWz = lksRT6RJCQt16;
        this.oZ7qYn.uYRSwDm();
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        this.qLLw0g = 0;
        this.uTIfLNK0 = -9223372036854775807L;
        this.uYRSwDm = 0L;
        this.mTWLV = 0;
        this.oyaOvpOs = j11;
        W7Cnq5 w7Cnq5 = this.rJCQt16;
        if (!(w7Cnq5 instanceof AAnYcst) || ((AAnYcst) w7Cnq5).eszJ2B0a(j11)) {
            return;
        }
        this.rtsRj = true;
        this.zPJpxWz = this.dUI84;
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws Throwable {
        dUI84();
        int iJAM6dcNA = jAM6dcNA(hicDZW);
        if (iJAM6dcNA == -1 && (this.rJCQt16 instanceof AAnYcst)) {
            long jRjljd6i = rjljd6i(this.uYRSwDm);
            if (this.rJCQt16.rjljd6i() != jRjljd6i) {
                ((AAnYcst) this.rJCQt16).ivfTYNl(jRjljd6i);
                this.oZ7qYn.osx7Pl0E(this.rJCQt16);
            }
        }
        return iJAM6dcNA;
    }

    public final int jAM6dcNA(l1vhbl.HicDZW hicDZW) throws Throwable {
        if (this.qLLw0g == 0) {
            try {
                oyaOvpOs(hicDZW, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.rJCQt16 == null) {
            W7Cnq5 w7Cnq5OZ7qYn = oZ7qYn(hicDZW);
            this.rJCQt16 = w7Cnq5OZ7qYn;
            this.oZ7qYn.osx7Pl0E(w7Cnq5OZ7qYn);
            this.zPJpxWz.aXYSYCVY(new LzHtV.AAnYcst().pXVfQS(this.zDWsfFRp.aXYSYCVY).bzHsCEa(4096).egsKh(this.zDWsfFRp.ivfTYNl).baBvqf(this.zDWsfFRp.zDWsfFRp).ydGaB1bU(this.ivfTYNl.eszJ2B0a).aNB31q(this.ivfTYNl.aXYSYCVY).jNLC3lHE((this.eszJ2B0a & 8) != 0 ? null : this.q1ORKN).gA0EO());
            this.yxejkub = hicDZW.getPosition();
        } else if (this.yxejkub != 0) {
            long position = hicDZW.getPosition();
            long j10 = this.yxejkub;
            if (position < j10) {
                hicDZW.uTIfLNK0((int) (j10 - position));
            }
        }
        return rtsRj(hicDZW);
    }

    public final W7Cnq5 mTWLV(l1vhbl.HicDZW hicDZW) {
        ZKBAd zKBAd = new ZKBAd(this.zDWsfFRp.eLbhX59K);
        hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 0, this.zDWsfFRp.eLbhX59K);
        QLaNltKD.MY3jR mY3jR = this.zDWsfFRp;
        int i10 = 21;
        if ((mY3jR.eszJ2B0a & 1) != 0) {
            if (mY3jR.ivfTYNl != 1) {
                i10 = 36;
            }
        } else if (mY3jR.ivfTYNl == 1) {
            i10 = 13;
        }
        int i11 = i10;
        int iUTIfLNK0 = uTIfLNK0(zKBAd, i11);
        if (iUTIfLNK0 != 1483304551 && iUTIfLNK0 != 1231971951) {
            if (iUTIfLNK0 != 1447187017) {
                hicDZW.zPJpxWz();
                return null;
            }
            GU39Hcg gU39HcgEszJ2B0a = GU39Hcg.eszJ2B0a(hicDZW.getLength(), hicDZW.getPosition(), this.zDWsfFRp, zKBAd);
            hicDZW.uTIfLNK0(this.zDWsfFRp.eLbhX59K);
            return gU39HcgEszJ2B0a;
        }
        HicDZW hicDZWEszJ2B0a = HicDZW.eszJ2B0a(hicDZW.getLength(), hicDZW.getPosition(), this.zDWsfFRp, zKBAd);
        if (hicDZWEszJ2B0a != null && !this.ivfTYNl.eszJ2B0a()) {
            hicDZW.zPJpxWz();
            hicDZW.q1ORKN(i11 + 141);
            hicDZW.oZ7qYn(this.eLbhX59K.zDWsfFRp(), 0, 3);
            this.eLbhX59K.fIz14cTt(0);
            this.ivfTYNl.zDWsfFRp(this.eLbhX59K.z3luKc());
        }
        hicDZW.uTIfLNK0(this.zDWsfFRp.eLbhX59K);
        return (hicDZWEszJ2B0a == null || hicDZWEszJ2B0a.zDWsfFRp() || iUTIfLNK0 != 1231971951) ? hicDZWEszJ2B0a : qLLw0g(hicDZW, false);
    }

    public final W7Cnq5 oZ7qYn(l1vhbl.HicDZW hicDZW) {
        long jQ1ORKN;
        long jDUI84;
        W7Cnq5 w7Cnq5MTWLV = mTWLV(hicDZW);
        RFQ3AA8 rfq3aa8Yxejkub = yxejkub(this.q1ORKN, hicDZW.getPosition());
        if (this.jAM6dcNA) {
            return new W7Cnq5.MY3jR();
        }
        if ((this.eszJ2B0a & 4) != 0) {
            if (rfq3aa8Yxejkub != null) {
                jQ1ORKN = rfq3aa8Yxejkub.rjljd6i();
                jDUI84 = rfq3aa8Yxejkub.dUI84();
            } else if (w7Cnq5MTWLV != null) {
                jQ1ORKN = w7Cnq5MTWLV.rjljd6i();
                jDUI84 = w7Cnq5MTWLV.dUI84();
            } else {
                jQ1ORKN = q1ORKN(this.q1ORKN);
                jDUI84 = -1;
            }
            w7Cnq5MTWLV = new AAnYcst(jQ1ORKN, hicDZW.getPosition(), jDUI84);
        } else if (rfq3aa8Yxejkub != null) {
            w7Cnq5MTWLV = rfq3aa8Yxejkub;
        } else if (w7Cnq5MTWLV == null) {
            w7Cnq5MTWLV = null;
        }
        if (w7Cnq5MTWLV == null || !(w7Cnq5MTWLV.zDWsfFRp() || (this.eszJ2B0a & 1) == 0)) {
            return qLLw0g(hicDZW, (this.eszJ2B0a & 2) != 0);
        }
        return w7Cnq5MTWLV;
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        return oyaOvpOs(hicDZW, true);
    }

    public final boolean oyaOvpOs(l1vhbl.HicDZW hicDZW, boolean z10) throws Throwable {
        int iQLLw0g;
        int i10;
        int iZPJpxWz;
        int i11 = z10 ? SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE : 131072;
        hicDZW.zPJpxWz();
        if (hicDZW.getPosition() == 0) {
            Metadata metadataEszJ2B0a = this.osx7Pl0E.eszJ2B0a(hicDZW, (this.eszJ2B0a & 8) == 0 ? null : bsO5Vo);
            this.q1ORKN = metadataEszJ2B0a;
            if (metadataEszJ2B0a != null) {
                this.ivfTYNl.eLbhX59K(metadataEszJ2B0a);
            }
            iQLLw0g = (int) hicDZW.qLLw0g();
            if (!z10) {
                hicDZW.uTIfLNK0(iQLLw0g);
            }
            i10 = 0;
        } else {
            iQLLw0g = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (rJCQt16(hicDZW)) {
                if (i12 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.eLbhX59K.fIz14cTt(0);
            int iUYRSwDm = this.eLbhX59K.uYRSwDm();
            if ((i10 == 0 || uYRSwDm(iUYRSwDm, i10)) && (iZPJpxWz = QLaNltKD.zPJpxWz(iUYRSwDm)) != -1) {
                i12++;
                if (i12 != 1) {
                    if (i12 == 4) {
                        break;
                    }
                } else {
                    this.zDWsfFRp.eszJ2B0a(iUYRSwDm);
                    i10 = iUYRSwDm;
                }
                hicDZW.q1ORKN(iZPJpxWz - 4);
            } else {
                int i14 = i13 + 1;
                if (i13 == i11) {
                    if (z10) {
                        return false;
                    }
                    throw IGWlX.createForMalformedContainer("Searched too many bytes.", null);
                }
                if (z10) {
                    hicDZW.zPJpxWz();
                    hicDZW.q1ORKN(iQLLw0g + i14);
                } else {
                    hicDZW.uTIfLNK0(1);
                }
                i12 = 0;
                i13 = i14;
                i10 = 0;
            }
        }
        if (z10) {
            hicDZW.uTIfLNK0(iQLLw0g + i13);
        } else {
            hicDZW.zPJpxWz();
        }
        this.qLLw0g = i10;
        return true;
    }

    public final W7Cnq5 qLLw0g(l1vhbl.HicDZW hicDZW, boolean z10) {
        hicDZW.oZ7qYn(this.eLbhX59K.zDWsfFRp(), 0, 4);
        this.eLbhX59K.fIz14cTt(0);
        this.zDWsfFRp.eszJ2B0a(this.eLbhX59K.uYRSwDm());
        return new MY3jR(hicDZW.getLength(), hicDZW.getPosition(), this.zDWsfFRp, z10);
    }

    public final boolean rJCQt16(l1vhbl.HicDZW hicDZW) {
        W7Cnq5 w7Cnq5 = this.rJCQt16;
        if (w7Cnq5 != null) {
            long jDUI84 = w7Cnq5.dUI84();
            if (jDUI84 != -1 && hicDZW.qLLw0g() > jDUI84 - 4) {
                return true;
            }
        }
        try {
            return !hicDZW.rjljd6i(this.eLbhX59K.zDWsfFRp(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final long rjljd6i(long j10) {
        return this.uTIfLNK0 + ((j10 * 1000000) / ((long) this.zDWsfFRp.zDWsfFRp));
    }

    public void zPJpxWz() {
        this.jAM6dcNA = true;
    }

    public XbU7b(int i10) {
        this(i10, -9223372036854775807L);
    }

    public XbU7b(int i10, long j10) {
        this.eszJ2B0a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.aXYSYCVY = j10;
        this.eLbhX59K = new ZKBAd(10);
        this.zDWsfFRp = new QLaNltKD.MY3jR();
        this.ivfTYNl = new O5Z56VT6();
        this.uTIfLNK0 = -9223372036854775807L;
        this.osx7Pl0E = new AXWzg4r();
        l1vhbl.W7Cnq5 w7Cnq5 = new l1vhbl.W7Cnq5();
        this.dUI84 = w7Cnq5;
        this.zPJpxWz = w7Cnq5;
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
