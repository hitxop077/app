package byve9e8;

import java.util.Arrays;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import l1vhbl.Gyx10a;
import l1vhbl.SFMiYa;
import l1vhbl.U080F;
import l1vhbl.VI3TfJlk;
import l1vhbl.XR9Xco;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends HicDZW {
    public Gyx10a uYRSwDm;
    public MY3jR yxejkub;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements W7Cnq5 {
        public Gyx10a.MY3jR aXYSYCVY;
        public Gyx10a eszJ2B0a;
        public long eLbhX59K = -1;
        public long zDWsfFRp = -1;

        public MY3jR(Gyx10a gyx10a, Gyx10a.MY3jR mY3jR) {
            this.eszJ2B0a = gyx10a;
            this.aXYSYCVY = mY3jR;
        }

        @Override // byve9e8.W7Cnq5
        public XR9Xco aXYSYCVY() {
            t3jmd7k.MY3jR.osx7Pl0E(this.eLbhX59K != -1);
            return new VI3TfJlk(this.eszJ2B0a, this.eLbhX59K);
        }

        @Override // byve9e8.W7Cnq5
        public void eLbhX59K(long j10) {
            long[] jArr = this.aXYSYCVY.eszJ2B0a;
            this.zDWsfFRp = jArr[YcaGN.rjljd6i(jArr, j10, true, true)];
        }

        @Override // byve9e8.W7Cnq5
        public long eszJ2B0a(l1vhbl.HicDZW hicDZW) {
            long j10 = this.zDWsfFRp;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.zDWsfFRp = -1L;
            return j11;
        }

        public void zDWsfFRp(long j10) {
            this.eLbhX59K = j10;
        }
    }

    public static boolean mTWLV(ZKBAd zKBAd) {
        return zKBAd.eszJ2B0a() >= 5 && zKBAd.jdF33N() == 127 && zKBAd.fk0tr() == 1179402563;
    }

    public static boolean yxejkub(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // byve9e8.HicDZW
    public long osx7Pl0E(ZKBAd zKBAd) {
        if (yxejkub(zKBAd.zDWsfFRp())) {
            return uYRSwDm(zKBAd);
        }
        return -1L;
    }

    @Override // byve9e8.HicDZW
    public void q1ORKN(boolean z10) {
        super.q1ORKN(z10);
        if (z10) {
            this.uYRSwDm = null;
            this.yxejkub = null;
        }
    }

    @Override // byve9e8.HicDZW
    public boolean rjljd6i(ZKBAd zKBAd, long j10, HicDZW.AAnYcst aAnYcst) {
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        Gyx10a gyx10a = this.uYRSwDm;
        if (gyx10a == null) {
            Gyx10a gyx10a2 = new Gyx10a(bArrZDWsfFRp, 17);
            this.uYRSwDm = gyx10a2;
            aAnYcst.eszJ2B0a = gyx10a2.dUI84(Arrays.copyOfRange(bArrZDWsfFRp, 9, zKBAd.osx7Pl0E()), null);
            return true;
        }
        if ((bArrZDWsfFRp[0] & ByteCompanionObject.MAX_VALUE) == 3) {
            Gyx10a.MY3jR mY3jRDUI84 = U080F.dUI84(zKBAd);
            Gyx10a gyx10aAXYSYCVY = gyx10a.aXYSYCVY(mY3jRDUI84);
            this.uYRSwDm = gyx10aAXYSYCVY;
            this.yxejkub = new MY3jR(gyx10aAXYSYCVY, mY3jRDUI84);
            return true;
        }
        if (!yxejkub(bArrZDWsfFRp)) {
            return true;
        }
        MY3jR mY3jR = this.yxejkub;
        if (mY3jR != null) {
            mY3jR.zDWsfFRp(j10);
            aAnYcst.aXYSYCVY = this.yxejkub;
        }
        t3jmd7k.MY3jR.ivfTYNl(aAnYcst.eszJ2B0a);
        return false;
    }

    public final int uYRSwDm(ZKBAd zKBAd) {
        int i10 = (zKBAd.zDWsfFRp()[2] & UByte.MAX_VALUE) >> 4;
        if (i10 == 6 || i10 == 7) {
            zKBAd.sVizei(4);
            zKBAd.f4bPf();
        }
        int iZPJpxWz = SFMiYa.zPJpxWz(zKBAd, i10);
        zKBAd.fIz14cTt(0);
        return iZPJpxWz;
    }
}
