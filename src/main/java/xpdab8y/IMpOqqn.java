package xpdab8y;

import android.util.SparseArray;
import kotlin.UByte;
import t3jmd7k.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn implements l1vhbl.GU39Hcg {
    public static final l1vhbl.VVpVRy q1ORKN = new l1vhbl.VVpVRy() { // from class: xpdab8y.RkdvoZ
        @Override // l1vhbl.VVpVRy
        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
            return IMpOqqn.eLbhX59K();
        }
    };
    public final SparseArray aXYSYCVY;
    public boolean dUI84;
    public final t3jmd7k.ZKBAd eLbhX59K;
    public final QChIE25g eszJ2B0a;
    public boolean ivfTYNl;
    public long oZ7qYn;
    public boolean osx7Pl0E;
    public boolean qLLw0g;
    public H8UuVVi rjljd6i;
    public final LksRT6 zDWsfFRp;
    public l1vhbl.JQAVH zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final QChIE25g aXYSYCVY;
        public int dUI84;
        public final t3jmd7k.GMtmhHQ eLbhX59K = new t3jmd7k.GMtmhHQ(new byte[64]);
        public final VVpVRy eszJ2B0a;
        public boolean ivfTYNl;
        public long oZ7qYn;
        public boolean osx7Pl0E;
        public boolean zDWsfFRp;

        public MY3jR(VVpVRy vVpVRy, QChIE25g qChIE25g) {
            this.eszJ2B0a = vVpVRy;
            this.aXYSYCVY = qChIE25g;
        }

        public final void aXYSYCVY() {
            this.eLbhX59K.jAM6dcNA(8);
            this.zDWsfFRp = this.eLbhX59K.dUI84();
            this.ivfTYNl = this.eLbhX59K.dUI84();
            this.eLbhX59K.jAM6dcNA(6);
            this.dUI84 = this.eLbhX59K.oZ7qYn(8);
        }

        public final void eLbhX59K() {
            this.oZ7qYn = 0L;
            if (this.zDWsfFRp) {
                this.eLbhX59K.jAM6dcNA(4);
                long jOZ7qYn = ((long) this.eLbhX59K.oZ7qYn(3)) << 30;
                this.eLbhX59K.jAM6dcNA(1);
                long jOZ7qYn2 = jOZ7qYn | ((long) (this.eLbhX59K.oZ7qYn(15) << 15));
                this.eLbhX59K.jAM6dcNA(1);
                long jOZ7qYn3 = jOZ7qYn2 | ((long) this.eLbhX59K.oZ7qYn(15));
                this.eLbhX59K.jAM6dcNA(1);
                if (!this.osx7Pl0E && this.ivfTYNl) {
                    this.eLbhX59K.jAM6dcNA(4);
                    long jOZ7qYn4 = ((long) this.eLbhX59K.oZ7qYn(3)) << 30;
                    this.eLbhX59K.jAM6dcNA(1);
                    long jOZ7qYn5 = jOZ7qYn4 | ((long) (this.eLbhX59K.oZ7qYn(15) << 15));
                    this.eLbhX59K.jAM6dcNA(1);
                    long jOZ7qYn6 = jOZ7qYn5 | ((long) this.eLbhX59K.oZ7qYn(15));
                    this.eLbhX59K.jAM6dcNA(1);
                    this.aXYSYCVY.aXYSYCVY(jOZ7qYn6);
                    this.osx7Pl0E = true;
                }
                this.oZ7qYn = this.aXYSYCVY.aXYSYCVY(jOZ7qYn3);
            }
        }

        public void eszJ2B0a(t3jmd7k.ZKBAd zKBAd) {
            zKBAd.zPJpxWz(this.eLbhX59K.eszJ2B0a, 0, 3);
            this.eLbhX59K.mTWLV(0);
            aXYSYCVY();
            zKBAd.zPJpxWz(this.eLbhX59K.eszJ2B0a, 0, this.dUI84);
            this.eLbhX59K.mTWLV(0);
            eLbhX59K();
            this.eszJ2B0a.osx7Pl0E(this.oZ7qYn, 4);
            this.eszJ2B0a.eszJ2B0a(zKBAd);
            this.eszJ2B0a.zDWsfFRp();
        }

        public void zDWsfFRp() {
            this.osx7Pl0E = false;
            this.eszJ2B0a.eLbhX59K();
        }
    }

    public IMpOqqn() {
        this(new QChIE25g(0L));
    }

    public static /* synthetic */ l1vhbl.GU39Hcg[] eLbhX59K() {
        return new l1vhbl.GU39Hcg[]{new IMpOqqn()};
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
        this.zPJpxWz = jqavh;
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        boolean z10 = this.eszJ2B0a.ivfTYNl() == -9223372036854775807L;
        if (!z10) {
            long jELbhX59K = this.eszJ2B0a.eLbhX59K();
            z10 = (jELbhX59K == -9223372036854775807L || jELbhX59K == 0 || jELbhX59K == j11) ? false : true;
        }
        if (z10) {
            this.eszJ2B0a.dUI84(j11);
        }
        H8UuVVi h8UuVVi = this.rjljd6i;
        if (h8UuVVi != null) {
            h8UuVVi.oZ7qYn(j11);
        }
        for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
            ((MY3jR) this.aXYSYCVY.valueAt(i10)).zDWsfFRp();
        }
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, l1vhbl.Jg4Z0Io9 jg4Z0Io9) {
        VVpVRy sFMiYa;
        t3jmd7k.MY3jR.oZ7qYn(this.zPJpxWz);
        long length = hicDZW.getLength();
        if (length != -1 && !this.zDWsfFRp.ivfTYNl()) {
            return this.zDWsfFRp.dUI84(hicDZW, jg4Z0Io9);
        }
        zDWsfFRp(length);
        H8UuVVi h8UuVVi = this.rjljd6i;
        if (h8UuVVi != null && h8UuVVi.zDWsfFRp()) {
            return this.rjljd6i.eLbhX59K(hicDZW, jg4Z0Io9);
        }
        hicDZW.zPJpxWz();
        long jQLLw0g = length != -1 ? length - hicDZW.qLLw0g() : -1L;
        if ((jQLLw0g != -1 && jQLLw0g < 4) || !hicDZW.rjljd6i(this.eLbhX59K.zDWsfFRp(), 0, 4, true)) {
            return -1;
        }
        this.eLbhX59K.fIz14cTt(0);
        int iUYRSwDm = this.eLbhX59K.uYRSwDm();
        if (iUYRSwDm == 441) {
            return -1;
        }
        if (iUYRSwDm == 442) {
            hicDZW.oZ7qYn(this.eLbhX59K.zDWsfFRp(), 0, 10);
            this.eLbhX59K.fIz14cTt(9);
            hicDZW.uTIfLNK0((this.eLbhX59K.jdF33N() & 7) + 14);
            return 0;
        }
        if (iUYRSwDm == 443) {
            hicDZW.oZ7qYn(this.eLbhX59K.zDWsfFRp(), 0, 2);
            this.eLbhX59K.fIz14cTt(0);
            hicDZW.uTIfLNK0(this.eLbhX59K.d3penA() + 6);
            return 0;
        }
        if (((iUYRSwDm & (-256)) >> 8) != 1) {
            hicDZW.uTIfLNK0(1);
            return 0;
        }
        int i10 = iUYRSwDm & 255;
        MY3jR mY3jR = (MY3jR) this.aXYSYCVY.get(i10);
        if (!this.ivfTYNl) {
            if (mY3jR == null) {
                if (i10 == 189) {
                    sFMiYa = new RFQ3AA8();
                    this.osx7Pl0E = true;
                    this.oZ7qYn = hicDZW.getPosition();
                } else if ((iUYRSwDm & 224) == 192) {
                    sFMiYa = new AXWzg4r();
                    this.osx7Pl0E = true;
                    this.oZ7qYn = hicDZW.getPosition();
                } else if ((iUYRSwDm & 240) == 224) {
                    sFMiYa = new SFMiYa();
                    this.dUI84 = true;
                    this.oZ7qYn = hicDZW.getPosition();
                } else {
                    sFMiYa = null;
                }
                if (sFMiYa != null) {
                    sFMiYa.ivfTYNl(this.zPJpxWz, new AfGFIA.LNd998w(i10, 256));
                    mY3jR = new MY3jR(sFMiYa, this.eszJ2B0a);
                    this.aXYSYCVY.put(i10, mY3jR);
                }
            }
            if (hicDZW.getPosition() > ((this.osx7Pl0E && this.dUI84) ? this.oZ7qYn + 8192 : 1048576L)) {
                this.ivfTYNl = true;
                this.zPJpxWz.uYRSwDm();
            }
        }
        hicDZW.oZ7qYn(this.eLbhX59K.zDWsfFRp(), 0, 2);
        this.eLbhX59K.fIz14cTt(0);
        int iD3penA = this.eLbhX59K.d3penA() + 6;
        if (mY3jR == null) {
            hicDZW.uTIfLNK0(iD3penA);
        } else {
            this.eLbhX59K.myMyVU(iD3penA);
            hicDZW.readFully(this.eLbhX59K.zDWsfFRp(), 0, iD3penA);
            this.eLbhX59K.fIz14cTt(6);
            mY3jR.eszJ2B0a(this.eLbhX59K);
            t3jmd7k.ZKBAd zKBAd = this.eLbhX59K;
            zKBAd.aNB31q(zKBAd.aXYSYCVY());
        }
        return 0;
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        byte[] bArr = new byte[14];
        hicDZW.oZ7qYn(bArr, 0, 14);
        if (442 != (((bArr[0] & UByte.MAX_VALUE) << 24) | ((bArr[1] & UByte.MAX_VALUE) << 16) | ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[3] & UByte.MAX_VALUE)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        hicDZW.q1ORKN(bArr[13] & 7);
        hicDZW.oZ7qYn(bArr, 0, 3);
        return 1 == ((((bArr[0] & UByte.MAX_VALUE) << 16) | ((bArr[1] & UByte.MAX_VALUE) << 8)) | (bArr[2] & UByte.MAX_VALUE));
    }

    public final void zDWsfFRp(long j10) {
        if (this.qLLw0g) {
            return;
        }
        this.qLLw0g = true;
        if (this.zDWsfFRp.eLbhX59K() == -9223372036854775807L) {
            this.zPJpxWz.osx7Pl0E(new l1vhbl.XR9Xco.AAnYcst(this.zDWsfFRp.eLbhX59K()));
            return;
        }
        H8UuVVi h8UuVVi = new H8UuVVi(this.zDWsfFRp.zDWsfFRp(), this.zDWsfFRp.eLbhX59K(), j10);
        this.rjljd6i = h8UuVVi;
        this.zPJpxWz.osx7Pl0E(h8UuVVi.aXYSYCVY());
    }

    public IMpOqqn(QChIE25g qChIE25g) {
        this.eszJ2B0a = qChIE25g;
        this.eLbhX59K = new t3jmd7k.ZKBAd(4096);
        this.aXYSYCVY = new SparseArray();
        this.zDWsfFRp = new LksRT6();
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
