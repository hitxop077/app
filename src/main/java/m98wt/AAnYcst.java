package m98wt;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import java.io.EOFException;
import java.util.Arrays;
import l1vhbl.GU39Hcg;
import l1vhbl.HicDZW;
import l1vhbl.JQAVH;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.LNd998w;
import l1vhbl.LksRT6;
import l1vhbl.VVpVRy;
import l1vhbl.XR9Xco;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements GU39Hcg {
    public static final int[] jAM6dcNA;
    public static final int n84TFkA9;
    public final int aXYSYCVY;
    public boolean dUI84;
    public boolean eLbhX59K;
    public final byte[] eszJ2B0a;
    public int ivfTYNl;
    public long oZ7qYn;
    public int osx7Pl0E;
    public JQAVH q1ORKN;
    public long qLLw0g;
    public int rjljd6i;
    public LksRT6 uTIfLNK0;
    public XR9Xco uYRSwDm;
    public boolean yxejkub;
    public long zDWsfFRp;
    public int zPJpxWz;
    public static final VVpVRy mTWLV = new VVpVRy() { // from class: m98wt.MY3jR
        @Override // l1vhbl.VVpVRy
        public final GU39Hcg[] aXYSYCVY() {
            return AAnYcst.eLbhX59K();
        }
    };
    public static final int[] rJCQt16 = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final byte[] rtsRj = YcaGN.oFBLnx7("#!AMR\n");
    public static final byte[] oyaOvpOs = YcaGN.oFBLnx7("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        jAM6dcNA = iArr;
        n84TFkA9 = iArr[8];
    }

    public AAnYcst() {
        this(0);
    }

    public static int dUI84(int i10, long j10) {
        return (int) ((((long) (i10 * 8)) * 1000000) / j10);
    }

    public static /* synthetic */ GU39Hcg[] eLbhX59K() {
        return new GU39Hcg[]{new AAnYcst()};
    }

    public static boolean yxejkub(HicDZW hicDZW, byte[] bArr) {
        hicDZW.zPJpxWz();
        byte[] bArr2 = new byte[bArr.length];
        hicDZW.oZ7qYn(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(JQAVH jqavh) {
        this.q1ORKN = jqavh;
        this.uTIfLNK0 = jqavh.rJCQt16(0, 1);
        jqavh.uYRSwDm();
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        this.zDWsfFRp = 0L;
        this.ivfTYNl = 0;
        this.osx7Pl0E = 0;
        if (j10 != 0) {
            XR9Xco xR9Xco = this.uYRSwDm;
            if (xR9Xco instanceof LNd998w) {
                this.qLLw0g = ((LNd998w) xR9Xco).aXYSYCVY(j10);
                return;
            }
        }
        this.qLLw0g = 0L;
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        zDWsfFRp();
        if (hicDZW.getPosition() == 0 && !rJCQt16(hicDZW)) {
            throw IGWlX.createForMalformedContainer("Could not find AMR header.", null);
        }
        uTIfLNK0();
        int iJAM6dcNA = jAM6dcNA(hicDZW);
        uYRSwDm(hicDZW.getLength(), iJAM6dcNA);
        return iJAM6dcNA;
    }

    public final int jAM6dcNA(HicDZW hicDZW) throws IGWlX {
        if (this.osx7Pl0E == 0) {
            try {
                int iMTWLV = mTWLV(hicDZW);
                this.ivfTYNl = iMTWLV;
                this.osx7Pl0E = iMTWLV;
                if (this.rjljd6i == -1) {
                    this.oZ7qYn = hicDZW.getPosition();
                    this.rjljd6i = this.ivfTYNl;
                }
                if (this.rjljd6i == this.ivfTYNl) {
                    this.zPJpxWz++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iIvfTYNl = this.uTIfLNK0.ivfTYNl(hicDZW, this.osx7Pl0E, true);
        if (iIvfTYNl == -1) {
            return -1;
        }
        int i10 = this.osx7Pl0E - iIvfTYNl;
        this.osx7Pl0E = i10;
        if (i10 > 0) {
            return 0;
        }
        this.uTIfLNK0.osx7Pl0E(this.qLLw0g + this.zDWsfFRp, 1, this.ivfTYNl, 0, null);
        this.zDWsfFRp += 20000;
        return 0;
    }

    public final int mTWLV(HicDZW hicDZW) throws IGWlX {
        hicDZW.zPJpxWz();
        hicDZW.oZ7qYn(this.eszJ2B0a, 0, 1);
        byte b10 = this.eszJ2B0a[0];
        if ((b10 & 131) <= 0) {
            return rjljd6i((b10 >> 3) & 15);
        }
        StringBuilder sb2 = new StringBuilder(42);
        sb2.append("Invalid padding bits for frame header ");
        sb2.append((int) b10);
        throw IGWlX.createForMalformedContainer(sb2.toString(), null);
    }

    public final XR9Xco oZ7qYn(long j10, boolean z10) {
        return new LNd998w(j10, this.oZ7qYn, dUI84(this.rjljd6i, 20000L), this.rjljd6i, z10);
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(HicDZW hicDZW) {
        return rJCQt16(hicDZW);
    }

    public final boolean q1ORKN(int i10) {
        if (this.eLbhX59K) {
            return i10 < 10 || i10 > 13;
        }
        return false;
    }

    public final boolean qLLw0g(int i10) {
        if (i10 < 0 || i10 > 15) {
            return false;
        }
        return q1ORKN(i10) || zPJpxWz(i10);
    }

    public final boolean rJCQt16(HicDZW hicDZW) {
        byte[] bArr = rtsRj;
        if (yxejkub(hicDZW, bArr)) {
            this.eLbhX59K = false;
            hicDZW.uTIfLNK0(bArr.length);
            return true;
        }
        byte[] bArr2 = oyaOvpOs;
        if (!yxejkub(hicDZW, bArr2)) {
            return false;
        }
        this.eLbhX59K = true;
        hicDZW.uTIfLNK0(bArr2.length);
        return true;
    }

    public final int rjljd6i(int i10) throws IGWlX {
        if (qLLw0g(i10)) {
            return this.eLbhX59K ? jAM6dcNA[i10] : rJCQt16[i10];
        }
        String str = this.eLbhX59K ? "WB" : "NB";
        StringBuilder sb2 = new StringBuilder(str.length() + 35);
        sb2.append("Illegal AMR ");
        sb2.append(str);
        sb2.append(" frame type ");
        sb2.append(i10);
        throw IGWlX.createForMalformedContainer(sb2.toString(), null);
    }

    public final void uTIfLNK0() {
        if (this.yxejkub) {
            return;
        }
        this.yxejkub = true;
        boolean z10 = this.eLbhX59K;
        this.uTIfLNK0.aXYSYCVY(new LzHtV.AAnYcst().pXVfQS(z10 ? "audio/amr-wb" : "audio/3gpp").bzHsCEa(n84TFkA9).egsKh(1).baBvqf(z10 ? 16000 : 8000).gA0EO());
    }

    public final void uYRSwDm(long j10, int i10) {
        int i11;
        if (this.dUI84) {
            return;
        }
        int i12 = this.aXYSYCVY;
        if ((i12 & 1) == 0 || j10 == -1 || !((i11 = this.rjljd6i) == -1 || i11 == this.ivfTYNl)) {
            XR9Xco.AAnYcst aAnYcst = new XR9Xco.AAnYcst(-9223372036854775807L);
            this.uYRSwDm = aAnYcst;
            this.q1ORKN.osx7Pl0E(aAnYcst);
            this.dUI84 = true;
            return;
        }
        if (this.zPJpxWz >= 20 || i10 == -1) {
            XR9Xco xR9XcoOZ7qYn = oZ7qYn(j10, (i12 & 2) != 0);
            this.uYRSwDm = xR9XcoOZ7qYn;
            this.q1ORKN.osx7Pl0E(xR9XcoOZ7qYn);
            this.dUI84 = true;
        }
    }

    public final void zDWsfFRp() {
        t3jmd7k.MY3jR.oZ7qYn(this.uTIfLNK0);
        YcaGN.zPJpxWz(this.q1ORKN);
    }

    public final boolean zPJpxWz(int i10) {
        if (this.eLbhX59K) {
            return false;
        }
        return i10 < 12 || i10 > 14;
    }

    public AAnYcst(int i10) {
        this.aXYSYCVY = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.eszJ2B0a = new byte[1];
        this.rjljd6i = -1;
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
