package twssb0;

import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.LksRT6;
import l1vhbl.XR9Xco;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import t3jmd7k.H8UuVVi;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.QChIE25g;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 implements l1vhbl.GU39Hcg {
    public static final l1vhbl.VVpVRy ceTXybVl = new l1vhbl.VVpVRy() { // from class: twssb0.N1vNRFSd
        @Override // l1vhbl.VVpVRy
        public final l1vhbl.GU39Hcg[] aXYSYCVY() {
            return W7Cnq5.eLbhX59K();
        }
    };
    public static final byte[] d3penA = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final LzHtV f4bPf = new LzHtV.AAnYcst().pXVfQS("application/x-emsg").gA0EO();
    public final U080F aXYSYCVY;
    public int bsO5Vo;
    public long c1pvtY;
    public final ZKBAd dUI84;
    public long eImdmIyv;
    public final List eLbhX59K;
    public int eTQUrp;
    public boolean egsKh;
    public final int eszJ2B0a;
    public LksRT6[] fk0tr;
    public l1vhbl.JQAVH gA0EO;
    public final ZKBAd ivfTYNl;
    public long jAM6dcNA;
    public boolean jdF33N;
    public AAnYcst mK94T;
    public int mTWLV;
    public long n84TFkA9;
    public int nyeBEo;
    public final byte[] oZ7qYn;
    public final ZKBAd osx7Pl0E;
    public ZKBAd oyaOvpOs;
    public final ZKBAd q1ORKN;
    public final zvuu85k0.AAnYcst qLLw0g;
    public int rJCQt16;
    public final ZKBAd rjljd6i;
    public int rtsRj;
    public long sMxPLer;
    public final ArrayDeque uTIfLNK0;
    public final ArrayDeque uYRSwDm;
    public int wtGiK9b;
    public final LksRT6 yxejkub;
    public LksRT6[] z3luKc;
    public final SparseArray zDWsfFRp;
    public final QChIE25g zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public int dUI84;
        public final LksRT6 eszJ2B0a;
        public RFQ3AA8 ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public boolean q1ORKN;
        public int rjljd6i;
        public NUIvmoc zDWsfFRp;
        public final Gyx10a aXYSYCVY = new Gyx10a();
        public final ZKBAd eLbhX59K = new ZKBAd();
        public final ZKBAd zPJpxWz = new ZKBAd(1);
        public final ZKBAd qLLw0g = new ZKBAd();

        public AAnYcst(LksRT6 lksRT6, NUIvmoc nUIvmoc, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = lksRT6;
            this.zDWsfFRp = nUIvmoc;
            this.ivfTYNl = rfq3aa8;
            zPJpxWz(nUIvmoc, rfq3aa8);
        }

        public VI3TfJlk dUI84() {
            if (!this.q1ORKN) {
                return null;
            }
            int i10 = ((RFQ3AA8) YcaGN.zPJpxWz(this.aXYSYCVY.eszJ2B0a)).eszJ2B0a;
            VI3TfJlk vI3TfJlkEszJ2B0a = this.aXYSYCVY.uYRSwDm;
            if (vI3TfJlkEszJ2B0a == null) {
                vI3TfJlkEszJ2B0a = this.zDWsfFRp.eszJ2B0a.eszJ2B0a(i10);
            }
            if (vI3TfJlkEszJ2B0a == null || !vI3TfJlkEszJ2B0a.eszJ2B0a) {
                return null;
            }
            return vI3TfJlkEszJ2B0a;
        }

        public int eLbhX59K() {
            int i10;
            if (this.q1ORKN) {
                i10 = this.aXYSYCVY.qLLw0g[this.osx7Pl0E] ? 1 : 0;
            } else {
                i10 = this.zDWsfFRp.dUI84[this.osx7Pl0E];
            }
            return dUI84() != null ? i10 | 1073741824 : i10;
        }

        public long ivfTYNl() {
            return !this.q1ORKN ? this.zDWsfFRp.osx7Pl0E[this.osx7Pl0E] : this.aXYSYCVY.eLbhX59K(this.osx7Pl0E);
        }

        public boolean oZ7qYn() {
            this.osx7Pl0E++;
            if (!this.q1ORKN) {
                return false;
            }
            int i10 = this.dUI84 + 1;
            this.dUI84 = i10;
            int[] iArr = this.aXYSYCVY.oZ7qYn;
            int i11 = this.oZ7qYn;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.oZ7qYn = i11 + 1;
            this.dUI84 = 0;
            return false;
        }

        public int osx7Pl0E() {
            return !this.q1ORKN ? this.zDWsfFRp.zDWsfFRp[this.osx7Pl0E] : this.aXYSYCVY.rjljd6i[this.osx7Pl0E];
        }

        public void q1ORKN(long j10) {
            int i10 = this.osx7Pl0E;
            while (true) {
                Gyx10a gyx10a = this.aXYSYCVY;
                if (i10 >= gyx10a.osx7Pl0E || gyx10a.eLbhX59K(i10) >= j10) {
                    return;
                }
                if (this.aXYSYCVY.qLLw0g[i10]) {
                    this.rjljd6i = i10;
                }
                i10++;
            }
        }

        public void qLLw0g() {
            this.aXYSYCVY.osx7Pl0E();
            this.osx7Pl0E = 0;
            this.oZ7qYn = 0;
            this.dUI84 = 0;
            this.rjljd6i = 0;
            this.q1ORKN = false;
        }

        public int rjljd6i(int i10, int i11) {
            ZKBAd zKBAd;
            VI3TfJlk vI3TfJlkDUI84 = dUI84();
            if (vI3TfJlkDUI84 == null) {
                return 0;
            }
            int length = vI3TfJlkDUI84.zDWsfFRp;
            if (length != 0) {
                zKBAd = this.aXYSYCVY.yxejkub;
            } else {
                byte[] bArr = (byte[]) YcaGN.zPJpxWz(vI3TfJlkDUI84.ivfTYNl);
                this.qLLw0g.ydGaB1bU(bArr, bArr.length);
                ZKBAd zKBAd2 = this.qLLw0g;
                length = bArr.length;
                zKBAd = zKBAd2;
            }
            boolean zDUI84 = this.aXYSYCVY.dUI84(this.osx7Pl0E);
            boolean z10 = zDUI84 || i11 != 0;
            this.zPJpxWz.zDWsfFRp()[0] = (byte) ((z10 ? 128 : 0) | length);
            this.zPJpxWz.fIz14cTt(0);
            this.eszJ2B0a.zDWsfFRp(this.zPJpxWz, 1, 1);
            this.eszJ2B0a.zDWsfFRp(zKBAd, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zDUI84) {
                this.eLbhX59K.myMyVU(8);
                byte[] bArrZDWsfFRp = this.eLbhX59K.zDWsfFRp();
                bArrZDWsfFRp[0] = 0;
                bArrZDWsfFRp[1] = 1;
                bArrZDWsfFRp[2] = (byte) ((i11 >> 8) & 255);
                bArrZDWsfFRp[3] = (byte) (i11 & 255);
                bArrZDWsfFRp[4] = (byte) ((i10 >> 24) & 255);
                bArrZDWsfFRp[5] = (byte) ((i10 >> 16) & 255);
                bArrZDWsfFRp[6] = (byte) ((i10 >> 8) & 255);
                bArrZDWsfFRp[7] = (byte) (i10 & 255);
                this.eszJ2B0a.zDWsfFRp(this.eLbhX59K, 8, 1);
                return length + 9;
            }
            ZKBAd zKBAd3 = this.aXYSYCVY.yxejkub;
            int iD3penA = zKBAd3.d3penA();
            zKBAd3.sVizei(-2);
            int i12 = (iD3penA * 6) + 2;
            if (i11 != 0) {
                this.eLbhX59K.myMyVU(i12);
                byte[] bArrZDWsfFRp2 = this.eLbhX59K.zDWsfFRp();
                zKBAd3.zPJpxWz(bArrZDWsfFRp2, 0, i12);
                int i13 = (((bArrZDWsfFRp2[2] & UByte.MAX_VALUE) << 8) | (bArrZDWsfFRp2[3] & UByte.MAX_VALUE)) + i11;
                bArrZDWsfFRp2[2] = (byte) ((i13 >> 8) & 255);
                bArrZDWsfFRp2[3] = (byte) (i13 & 255);
                zKBAd3 = this.eLbhX59K;
            }
            this.eszJ2B0a.zDWsfFRp(zKBAd3, i12, 1);
            return length + 1 + i12;
        }

        public void uTIfLNK0() {
            VI3TfJlk vI3TfJlkDUI84 = dUI84();
            if (vI3TfJlkDUI84 == null) {
                return;
            }
            ZKBAd zKBAd = this.aXYSYCVY.yxejkub;
            int i10 = vI3TfJlkDUI84.zDWsfFRp;
            if (i10 != 0) {
                zKBAd.sVizei(i10);
            }
            if (this.aXYSYCVY.dUI84(this.osx7Pl0E)) {
                zKBAd.sVizei(zKBAd.d3penA() * 6);
            }
        }

        public void uYRSwDm(DrmInitData drmInitData) {
            VI3TfJlk vI3TfJlkEszJ2B0a = this.zDWsfFRp.eszJ2B0a.eszJ2B0a(((RFQ3AA8) YcaGN.zPJpxWz(this.aXYSYCVY.eszJ2B0a)).eszJ2B0a);
            this.eszJ2B0a.aXYSYCVY(this.zDWsfFRp.eszJ2B0a.osx7Pl0E.aXYSYCVY().sgXstV(drmInitData.aXYSYCVY(vI3TfJlkEszJ2B0a != null ? vI3TfJlkEszJ2B0a.aXYSYCVY : null)).gA0EO());
        }

        public long zDWsfFRp() {
            return !this.q1ORKN ? this.zDWsfFRp.eLbhX59K[this.osx7Pl0E] : this.aXYSYCVY.dUI84[this.oZ7qYn];
        }

        public void zPJpxWz(NUIvmoc nUIvmoc, RFQ3AA8 rfq3aa8) {
            this.zDWsfFRp = nUIvmoc;
            this.ivfTYNl = rfq3aa8;
            this.eszJ2B0a.aXYSYCVY(nUIvmoc.eszJ2B0a.osx7Pl0E);
            qLLw0g();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final boolean aXYSYCVY;
        public final int eLbhX59K;
        public final long eszJ2B0a;

        public MY3jR(long j10, boolean z10, int i10) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = i10;
        }
    }

    public W7Cnq5() {
        this(0);
    }

    public static void bsO5Vo(VI3TfJlk vI3TfJlk, ZKBAd zKBAd, Gyx10a gyx10a) throws IGWlX {
        int i10;
        int i11 = vI3TfJlk.zDWsfFRp;
        zKBAd.fIz14cTt(8);
        if ((twssb0.MY3jR.aXYSYCVY(zKBAd.uYRSwDm()) & 1) == 1) {
            zKBAd.sVizei(8);
        }
        int iJdF33N = zKBAd.jdF33N();
        int iEgsKh = zKBAd.egsKh();
        int i12 = gyx10a.osx7Pl0E;
        if (iEgsKh > i12) {
            StringBuilder sb2 = new StringBuilder(78);
            sb2.append("Saiz sample count ");
            sb2.append(iEgsKh);
            sb2.append(" is greater than fragment sample count");
            sb2.append(i12);
            throw IGWlX.createForMalformedContainer(sb2.toString(), null);
        }
        if (iJdF33N == 0) {
            boolean[] zArr = gyx10a.uTIfLNK0;
            i10 = 0;
            for (int i13 = 0; i13 < iEgsKh; i13++) {
                int iJdF33N2 = zKBAd.jdF33N();
                i10 += iJdF33N2;
                zArr[i13] = iJdF33N2 > i11;
            }
        } else {
            i10 = iJdF33N * iEgsKh;
            Arrays.fill(gyx10a.uTIfLNK0, 0, iEgsKh, iJdF33N > i11);
        }
        Arrays.fill(gyx10a.uTIfLNK0, iEgsKh, gyx10a.osx7Pl0E, false);
        if (i10 > 0) {
            gyx10a.zDWsfFRp(i10);
        }
    }

    public static void c1pvtY(ZKBAd zKBAd, int i10, Gyx10a gyx10a) throws IGWlX {
        zKBAd.fIz14cTt(i10 + 8);
        int iAXYSYCVY = twssb0.MY3jR.aXYSYCVY(zKBAd.uYRSwDm());
        if ((iAXYSYCVY & 1) != 0) {
            throw IGWlX.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iAXYSYCVY & 2) != 0;
        int iEgsKh = zKBAd.egsKh();
        if (iEgsKh == 0) {
            Arrays.fill(gyx10a.uTIfLNK0, 0, gyx10a.osx7Pl0E, false);
            return;
        }
        int i11 = gyx10a.osx7Pl0E;
        if (iEgsKh == i11) {
            Arrays.fill(gyx10a.uTIfLNK0, 0, iEgsKh, z10);
            gyx10a.zDWsfFRp(zKBAd.eszJ2B0a());
            gyx10a.aXYSYCVY(zKBAd);
        } else {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("Senc sample count ");
            sb2.append(iEgsKh);
            sb2.append(" is different from fragment sample count");
            sb2.append(i11);
            throw IGWlX.createForMalformedContainer(sb2.toString(), null);
        }
    }

    private boolean ceTXybVl(l1vhbl.HicDZW hicDZW) throws IGWlX {
        if (this.rtsRj == 0) {
            if (!hicDZW.ivfTYNl(this.q1ORKN.zDWsfFRp(), 0, 8, true)) {
                return false;
            }
            this.rtsRj = 8;
            this.q1ORKN.fIz14cTt(0);
            this.jAM6dcNA = this.q1ORKN.fk0tr();
            this.rJCQt16 = this.q1ORKN.uYRSwDm();
        }
        long j10 = this.jAM6dcNA;
        if (j10 == 1) {
            hicDZW.readFully(this.q1ORKN.zDWsfFRp(), 8, 8);
            this.rtsRj += 8;
            this.jAM6dcNA = this.q1ORKN.ceTXybVl();
        } else if (j10 == 0) {
            long length = hicDZW.getLength();
            if (length == -1 && !this.uTIfLNK0.isEmpty()) {
                length = ((twssb0.MY3jR.C2272MY3jR) this.uTIfLNK0.peek()).aXYSYCVY;
            }
            if (length != -1) {
                this.jAM6dcNA = (length - hicDZW.getPosition()) + ((long) this.rtsRj);
            }
        }
        if (this.jAM6dcNA < this.rtsRj) {
            throw IGWlX.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        long position = hicDZW.getPosition() - ((long) this.rtsRj);
        int i10 = this.rJCQt16;
        if ((i10 == 1836019558 || i10 == 1835295092) && !this.egsKh) {
            this.gA0EO.osx7Pl0E(new XR9Xco.AAnYcst(this.c1pvtY, position));
            this.egsKh = true;
        }
        if (this.rJCQt16 == 1836019558) {
            int size = this.zDWsfFRp.size();
            for (int i11 = 0; i11 < size; i11++) {
                Gyx10a gyx10a = ((AAnYcst) this.zDWsfFRp.valueAt(i11)).aXYSYCVY;
                gyx10a.aXYSYCVY = position;
                gyx10a.zDWsfFRp = position;
                gyx10a.eLbhX59K = position;
            }
        }
        int i12 = this.rJCQt16;
        if (i12 == 1835295092) {
            this.mK94T = null;
            this.n84TFkA9 = position + this.jAM6dcNA;
            this.mTWLV = 2;
            return true;
        }
        if (sgXstV(i12)) {
            long position2 = (hicDZW.getPosition() + this.jAM6dcNA) - 8;
            this.uTIfLNK0.push(new twssb0.MY3jR.C2272MY3jR(this.rJCQt16, position2));
            if (this.jAM6dcNA == this.rtsRj) {
                egsKh(position2);
            } else {
                dUI84();
            }
        } else if (ydGaB1bU(this.rJCQt16)) {
            if (this.rtsRj != 8) {
                throw IGWlX.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
            }
            long j11 = this.jAM6dcNA;
            if (j11 > 2147483647L) {
                throw IGWlX.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
            }
            ZKBAd zKBAd = new ZKBAd((int) j11);
            System.arraycopy(this.q1ORKN.zDWsfFRp(), 0, zKBAd.zDWsfFRp(), 0, 8);
            this.oyaOvpOs = zKBAd;
            this.mTWLV = 1;
        } else {
            if (this.jAM6dcNA > 2147483647L) {
                throw IGWlX.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.oyaOvpOs = null;
            this.mTWLV = 1;
        }
        return true;
    }

    private void dUI84() {
        this.mTWLV = 0;
        this.rtsRj = 0;
    }

    public static void eImdmIyv(ZKBAd zKBAd, Gyx10a gyx10a) throws IGWlX {
        c1pvtY(zKBAd, 0, gyx10a);
    }

    public static /* synthetic */ l1vhbl.GU39Hcg[] eLbhX59K() {
        return new l1vhbl.GU39Hcg[]{new W7Cnq5()};
    }

    public static long eTQUrp(ZKBAd zKBAd) {
        zKBAd.fIz14cTt(8);
        return twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm()) == 1 ? zKBAd.ceTXybVl() : zKBAd.fk0tr();
    }

    private void egsKh(long j10) throws IGWlX {
        while (!this.uTIfLNK0.isEmpty() && ((twssb0.MY3jR.C2272MY3jR) this.uTIfLNK0.peek()).aXYSYCVY == j10) {
            uTIfLNK0((twssb0.MY3jR.C2272MY3jR) this.uTIfLNK0.pop());
        }
        dUI84();
    }

    public static void fk0tr(twssb0.MY3jR.C2272MY3jR c2272MY3jR, AAnYcst aAnYcst, int i10) throws IGWlX {
        List list = c2272MY3jR.eLbhX59K;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            twssb0.MY3jR.AAnYcst aAnYcst2 = (twssb0.MY3jR.AAnYcst) list.get(i13);
            if (aAnYcst2.eszJ2B0a == 1953658222) {
                ZKBAd zKBAd = aAnYcst2.aXYSYCVY;
                zKBAd.fIz14cTt(12);
                int iEgsKh = zKBAd.egsKh();
                if (iEgsKh > 0) {
                    i12 += iEgsKh;
                    i11++;
                }
            }
        }
        aAnYcst.oZ7qYn = 0;
        aAnYcst.dUI84 = 0;
        aAnYcst.osx7Pl0E = 0;
        aAnYcst.aXYSYCVY.ivfTYNl(i11, i12);
        int i14 = 0;
        int iGA0EO = 0;
        for (int i15 = 0; i15 < size; i15++) {
            twssb0.MY3jR.AAnYcst aAnYcst3 = (twssb0.MY3jR.AAnYcst) list.get(i15);
            if (aAnYcst3.eszJ2B0a == 1953658222) {
                iGA0EO = gA0EO(aAnYcst, i14, i10, aAnYcst3.aXYSYCVY, iGA0EO);
                i14++;
            }
        }
    }

    public static int gA0EO(AAnYcst aAnYcst, int i10, int i11, ZKBAd zKBAd, int i12) throws IGWlX {
        int iUYRSwDm;
        zKBAd.fIz14cTt(8);
        int iAXYSYCVY = twssb0.MY3jR.aXYSYCVY(zKBAd.uYRSwDm());
        U080F u080f = aAnYcst.zDWsfFRp.eszJ2B0a;
        Gyx10a gyx10a = aAnYcst.aXYSYCVY;
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) YcaGN.zPJpxWz(gyx10a.eszJ2B0a);
        gyx10a.oZ7qYn[i10] = zKBAd.egsKh();
        long[] jArr = gyx10a.dUI84;
        long j10 = gyx10a.eLbhX59K;
        jArr[i10] = j10;
        if ((iAXYSYCVY & 1) != 0) {
            jArr[i10] = j10 + ((long) zKBAd.uYRSwDm());
        }
        boolean z10 = (iAXYSYCVY & 4) != 0;
        int iUYRSwDm2 = rfq3aa8.zDWsfFRp;
        if (z10) {
            iUYRSwDm2 = zKBAd.uYRSwDm();
        }
        boolean z11 = (iAXYSYCVY & 256) != 0;
        boolean z12 = (iAXYSYCVY & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0;
        boolean z13 = (iAXYSYCVY & RedirectTrail.MAX_SERIALIZED_LEN) != 0;
        boolean z14 = (iAXYSYCVY & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0;
        long[] jArr2 = u080f.oZ7qYn;
        long j11 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j11 = ((long[]) YcaGN.zPJpxWz(u080f.rjljd6i))[0];
        }
        int[] iArr = gyx10a.rjljd6i;
        long[] jArr3 = gyx10a.zPJpxWz;
        boolean[] zArr = gyx10a.qLLw0g;
        boolean z15 = z14;
        boolean z16 = u080f.aXYSYCVY == 2 && (i11 & 1) != 0;
        int i13 = i12 + gyx10a.oZ7qYn[i10];
        boolean z17 = z10;
        long j12 = u080f.eLbhX59K;
        long j13 = gyx10a.rJCQt16;
        int i14 = i12;
        while (i14 < i13) {
            int iZDWsfFRp = zDWsfFRp(z11 ? zKBAd.uYRSwDm() : rfq3aa8.aXYSYCVY);
            int iZDWsfFRp2 = zDWsfFRp(z12 ? zKBAd.uYRSwDm() : rfq3aa8.eLbhX59K);
            if (z13) {
                iUYRSwDm = zKBAd.uYRSwDm();
            } else {
                iUYRSwDm = (i14 == 0 && z17) ? iUYRSwDm2 : rfq3aa8.zDWsfFRp;
            }
            int i15 = i14;
            long jNZaGFW = YcaGN.nZaGFW((((long) (z15 ? zKBAd.uYRSwDm() : 0)) + j13) - j11, 1000000L, j12);
            jArr3[i15] = jNZaGFW;
            if (!gyx10a.jAM6dcNA) {
                jArr3[i15] = jNZaGFW + aAnYcst.zDWsfFRp.oZ7qYn;
            }
            iArr[i15] = iZDWsfFRp2;
            zArr[i15] = ((iUYRSwDm >> 16) & 1) == 0 && (!z16 || i15 == 0);
            j13 += (long) iZDWsfFRp;
            i14 = i15 + 1;
            i13 = i13;
            z16 = z16;
        }
        int i16 = i13;
        gyx10a.rJCQt16 = j13;
        return i16;
    }

    public static Pair jdF33N(ZKBAd zKBAd) {
        zKBAd.fIz14cTt(12);
        return Pair.create(Integer.valueOf(zKBAd.uYRSwDm()), new RFQ3AA8(zKBAd.uYRSwDm() - 1, zKBAd.uYRSwDm(), zKBAd.uYRSwDm(), zKBAd.uYRSwDm()));
    }

    public static Pair mK94T(ZKBAd zKBAd, long j10) throws IGWlX {
        long jCeTXybVl;
        long jCeTXybVl2;
        zKBAd.fIz14cTt(8);
        int iELbhX59K = twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm());
        zKBAd.sVizei(4);
        long jFk0tr = zKBAd.fk0tr();
        if (iELbhX59K == 0) {
            jCeTXybVl = zKBAd.fk0tr();
            jCeTXybVl2 = zKBAd.fk0tr();
        } else {
            jCeTXybVl = zKBAd.ceTXybVl();
            jCeTXybVl2 = zKBAd.ceTXybVl();
        }
        long j11 = j10 + jCeTXybVl2;
        long jNZaGFW = YcaGN.nZaGFW(jCeTXybVl, 1000000L, jFk0tr);
        zKBAd.sVizei(2);
        int iD3penA = zKBAd.d3penA();
        int[] iArr = new int[iD3penA];
        long[] jArr = new long[iD3penA];
        long[] jArr2 = new long[iD3penA];
        long[] jArr3 = new long[iD3penA];
        long j12 = j11;
        long jNZaGFW2 = jNZaGFW;
        int i10 = 0;
        while (i10 < iD3penA) {
            int iUYRSwDm = zKBAd.uYRSwDm();
            if ((Integer.MIN_VALUE & iUYRSwDm) != 0) {
                throw IGWlX.createForMalformedContainer("Unhandled indirect reference", null);
            }
            long jFk0tr2 = zKBAd.fk0tr();
            iArr[i10] = iUYRSwDm & IntCompanionObject.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = jNZaGFW2;
            jCeTXybVl += jFk0tr2;
            long[] jArr4 = jArr3;
            jNZaGFW2 = YcaGN.nZaGFW(jCeTXybVl, 1000000L, jFk0tr);
            jArr2[i10] = jNZaGFW2 - jArr4[i10];
            zKBAd.sVizei(4);
            j12 += (long) iArr[i10];
            i10++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jNZaGFW), new l1vhbl.RFQ3AA8(iArr, jArr, jArr2, jArr3));
    }

    public static void n84TFkA9(ZKBAd zKBAd, Gyx10a gyx10a) throws IGWlX {
        zKBAd.fIz14cTt(8);
        int iUYRSwDm = zKBAd.uYRSwDm();
        if ((twssb0.MY3jR.aXYSYCVY(iUYRSwDm) & 1) == 1) {
            zKBAd.sVizei(8);
        }
        int iEgsKh = zKBAd.egsKh();
        if (iEgsKh == 1) {
            gyx10a.zDWsfFRp += twssb0.MY3jR.eLbhX59K(iUYRSwDm) == 0 ? zKBAd.fk0tr() : zKBAd.ceTXybVl();
        } else {
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Unexpected saio entry count: ");
            sb2.append(iEgsKh);
            throw IGWlX.createForMalformedContainer(sb2.toString(), null);
        }
    }

    public static AAnYcst nyeBEo(ZKBAd zKBAd, SparseArray sparseArray, boolean z10) {
        zKBAd.fIz14cTt(8);
        int iAXYSYCVY = twssb0.MY3jR.aXYSYCVY(zKBAd.uYRSwDm());
        AAnYcst aAnYcst = (AAnYcst) (z10 ? sparseArray.valueAt(0) : sparseArray.get(zKBAd.uYRSwDm()));
        if (aAnYcst == null) {
            return null;
        }
        if ((iAXYSYCVY & 1) != 0) {
            long jCeTXybVl = zKBAd.ceTXybVl();
            Gyx10a gyx10a = aAnYcst.aXYSYCVY;
            gyx10a.eLbhX59K = jCeTXybVl;
            gyx10a.zDWsfFRp = jCeTXybVl;
        }
        RFQ3AA8 rfq3aa8 = aAnYcst.ivfTYNl;
        aAnYcst.aXYSYCVY.eszJ2B0a = new RFQ3AA8((iAXYSYCVY & 2) != 0 ? zKBAd.uYRSwDm() - 1 : rfq3aa8.eszJ2B0a, (iAXYSYCVY & 8) != 0 ? zKBAd.uYRSwDm() : rfq3aa8.aXYSYCVY, (iAXYSYCVY & 16) != 0 ? zKBAd.uYRSwDm() : rfq3aa8.eLbhX59K, (iAXYSYCVY & 32) != 0 ? zKBAd.uYRSwDm() : rfq3aa8.zDWsfFRp);
        return aAnYcst;
    }

    public static void oyaOvpOs(twssb0.MY3jR.C2272MY3jR c2272MY3jR, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws IGWlX {
        int size = c2272MY3jR.zDWsfFRp.size();
        for (int i11 = 0; i11 < size; i11++) {
            twssb0.MY3jR.C2272MY3jR c2272MY3jR2 = (twssb0.MY3jR.C2272MY3jR) c2272MY3jR.zDWsfFRp.get(i11);
            if (c2272MY3jR2.eszJ2B0a == 1953653094) {
                wtGiK9b(c2272MY3jR2, sparseArray, z10, i10, bArr);
            }
        }
    }

    public static DrmInitData rjljd6i(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            twssb0.MY3jR.AAnYcst aAnYcst = (twssb0.MY3jR.AAnYcst) list.get(i10);
            if (aAnYcst.eszJ2B0a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrZDWsfFRp = aAnYcst.aXYSYCVY.zDWsfFRp();
                UUID uuidOsx7Pl0E = Bv3FS.osx7Pl0E(bArrZDWsfFRp);
                if (uuidOsx7Pl0E == null) {
                    O5Z56VT6.rjljd6i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidOsx7Pl0E, "video/mp4", bArrZDWsfFRp));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    public static long rtsRj(ZKBAd zKBAd) {
        zKBAd.fIz14cTt(8);
        return twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm()) == 0 ? zKBAd.fk0tr() : zKBAd.ceTXybVl();
    }

    public static void sMxPLer(twssb0.MY3jR.C2272MY3jR c2272MY3jR, String str, Gyx10a gyx10a) throws IGWlX {
        byte[] bArr = null;
        ZKBAd zKBAd = null;
        ZKBAd zKBAd2 = null;
        for (int i10 = 0; i10 < c2272MY3jR.eLbhX59K.size(); i10++) {
            twssb0.MY3jR.AAnYcst aAnYcst = (twssb0.MY3jR.AAnYcst) c2272MY3jR.eLbhX59K.get(i10);
            ZKBAd zKBAd3 = aAnYcst.aXYSYCVY;
            int i11 = aAnYcst.eszJ2B0a;
            if (i11 == 1935828848) {
                zKBAd3.fIz14cTt(12);
                if (zKBAd3.uYRSwDm() == 1936025959) {
                    zKBAd = zKBAd3;
                }
            } else if (i11 == 1936158820) {
                zKBAd3.fIz14cTt(12);
                if (zKBAd3.uYRSwDm() == 1936025959) {
                    zKBAd2 = zKBAd3;
                }
            }
        }
        if (zKBAd == null || zKBAd2 == null) {
            return;
        }
        zKBAd.fIz14cTt(8);
        int iELbhX59K = twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm());
        zKBAd.sVizei(4);
        if (iELbhX59K == 1) {
            zKBAd.sVizei(4);
        }
        if (zKBAd.uYRSwDm() != 1) {
            throw IGWlX.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
        }
        zKBAd2.fIz14cTt(8);
        int iELbhX59K2 = twssb0.MY3jR.eLbhX59K(zKBAd2.uYRSwDm());
        zKBAd2.sVizei(4);
        if (iELbhX59K2 == 1) {
            if (zKBAd2.fk0tr() == 0) {
                throw IGWlX.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
            }
        } else if (iELbhX59K2 >= 2) {
            zKBAd2.sVizei(4);
        }
        if (zKBAd2.fk0tr() != 1) {
            throw IGWlX.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        zKBAd2.sVizei(1);
        int iJdF33N = zKBAd2.jdF33N();
        int i12 = (iJdF33N & 240) >> 4;
        int i13 = iJdF33N & 15;
        boolean z10 = zKBAd2.jdF33N() == 1;
        if (z10) {
            int iJdF33N2 = zKBAd2.jdF33N();
            byte[] bArr2 = new byte[16];
            zKBAd2.zPJpxWz(bArr2, 0, 16);
            if (iJdF33N2 == 0) {
                int iJdF33N3 = zKBAd2.jdF33N();
                bArr = new byte[iJdF33N3];
                zKBAd2.zPJpxWz(bArr, 0, iJdF33N3);
            }
            gyx10a.q1ORKN = true;
            gyx10a.uYRSwDm = new VI3TfJlk(z10, str, iJdF33N2, bArr2, i12, i13, bArr);
        }
    }

    private static boolean sgXstV(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227;
    }

    public static void wtGiK9b(twssb0.MY3jR.C2272MY3jR c2272MY3jR, SparseArray sparseArray, boolean z10, int i10, byte[] bArr) throws IGWlX {
        AAnYcst aAnYcstNyeBEo = nyeBEo(((twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR.dUI84(1952868452))).aXYSYCVY, sparseArray, z10);
        if (aAnYcstNyeBEo == null) {
            return;
        }
        Gyx10a gyx10a = aAnYcstNyeBEo.aXYSYCVY;
        long j10 = gyx10a.rJCQt16;
        boolean z11 = gyx10a.jAM6dcNA;
        aAnYcstNyeBEo.qLLw0g();
        aAnYcstNyeBEo.q1ORKN = true;
        twssb0.MY3jR.AAnYcst aAnYcstDUI84 = c2272MY3jR.dUI84(1952867444);
        if (aAnYcstDUI84 == null || (i10 & 2) != 0) {
            gyx10a.rJCQt16 = j10;
            gyx10a.jAM6dcNA = z11;
        } else {
            gyx10a.rJCQt16 = eTQUrp(aAnYcstDUI84.aXYSYCVY);
            gyx10a.jAM6dcNA = true;
        }
        fk0tr(c2272MY3jR, aAnYcstNyeBEo, i10);
        VI3TfJlk vI3TfJlkEszJ2B0a = aAnYcstNyeBEo.zDWsfFRp.eszJ2B0a.eszJ2B0a(((RFQ3AA8) t3jmd7k.MY3jR.ivfTYNl(gyx10a.eszJ2B0a)).eszJ2B0a);
        twssb0.MY3jR.AAnYcst aAnYcstDUI85 = c2272MY3jR.dUI84(1935763834);
        if (aAnYcstDUI85 != null) {
            bsO5Vo((VI3TfJlk) t3jmd7k.MY3jR.ivfTYNl(vI3TfJlkEszJ2B0a), aAnYcstDUI85.aXYSYCVY, gyx10a);
        }
        twssb0.MY3jR.AAnYcst aAnYcstDUI86 = c2272MY3jR.dUI84(1935763823);
        if (aAnYcstDUI86 != null) {
            n84TFkA9(aAnYcstDUI86.aXYSYCVY, gyx10a);
        }
        twssb0.MY3jR.AAnYcst aAnYcstDUI87 = c2272MY3jR.dUI84(1936027235);
        if (aAnYcstDUI87 != null) {
            eImdmIyv(aAnYcstDUI87.aXYSYCVY, gyx10a);
        }
        sMxPLer(c2272MY3jR, vI3TfJlkEszJ2B0a != null ? vI3TfJlkEszJ2B0a.aXYSYCVY : null, gyx10a);
        int size = c2272MY3jR.eLbhX59K.size();
        for (int i11 = 0; i11 < size; i11++) {
            twssb0.MY3jR.AAnYcst aAnYcst = (twssb0.MY3jR.AAnYcst) c2272MY3jR.eLbhX59K.get(i11);
            if (aAnYcst.eszJ2B0a == 1970628964) {
                z3luKc(aAnYcst.aXYSYCVY, gyx10a, bArr);
            }
        }
    }

    private static boolean ydGaB1bU(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783;
    }

    public static void z3luKc(ZKBAd zKBAd, Gyx10a gyx10a, byte[] bArr) throws IGWlX {
        zKBAd.fIz14cTt(8);
        zKBAd.zPJpxWz(bArr, 0, 16);
        if (Arrays.equals(bArr, d3penA)) {
            c1pvtY(zKBAd, 16, gyx10a);
        }
    }

    public static int zDWsfFRp(int i10) throws IGWlX {
        if (i10 >= 0) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Unexpected negative value: ");
        sb2.append(i10);
        throw IGWlX.createForMalformedContainer(sb2.toString(), null);
    }

    public static AAnYcst zPJpxWz(SparseArray sparseArray) {
        int size = sparseArray.size();
        AAnYcst aAnYcst = null;
        long j10 = LongCompanionObject.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            AAnYcst aAnYcst2 = (AAnYcst) sparseArray.valueAt(i10);
            if ((aAnYcst2.q1ORKN || aAnYcst2.osx7Pl0E != aAnYcst2.zDWsfFRp.aXYSYCVY) && (!aAnYcst2.q1ORKN || aAnYcst2.oZ7qYn != aAnYcst2.aXYSYCVY.ivfTYNl)) {
                long jZDWsfFRp = aAnYcst2.zDWsfFRp();
                if (jZDWsfFRp < j10) {
                    aAnYcst = aAnYcst2;
                    j10 = jZDWsfFRp;
                }
            }
        }
        return aAnYcst;
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(l1vhbl.JQAVH jqavh) {
        this.gA0EO = jqavh;
        dUI84();
        qLLw0g();
        U080F u080f = this.aXYSYCVY;
        if (u080f != null) {
            this.zDWsfFRp.put(0, new AAnYcst(jqavh.rJCQt16(0, u080f.aXYSYCVY), new NUIvmoc(this.aXYSYCVY, new long[0], new int[0], 0, new long[0], new int[0], 0L), new RFQ3AA8(0, 0, 0, 0)));
            this.gA0EO.uYRSwDm();
        }
    }

    public final void d3penA(l1vhbl.HicDZW hicDZW) throws IGWlX {
        int i10 = ((int) this.jAM6dcNA) - this.rtsRj;
        ZKBAd zKBAd = this.oyaOvpOs;
        if (zKBAd != null) {
            hicDZW.readFully(zKBAd.zDWsfFRp(), 8, i10);
            yxejkub(new twssb0.MY3jR.AAnYcst(this.rJCQt16, zKBAd), hicDZW.getPosition());
        } else {
            hicDZW.uTIfLNK0(i10);
        }
        egsKh(hicDZW.getPosition());
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        int size = this.zDWsfFRp.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AAnYcst) this.zDWsfFRp.valueAt(i10)).qLLw0g();
        }
        this.uYRSwDm.clear();
        this.bsO5Vo = 0;
        this.sMxPLer = j11;
        this.uTIfLNK0.clear();
        dUI84();
    }

    public final void f4bPf(l1vhbl.HicDZW hicDZW) throws IGWlX {
        int size = this.zDWsfFRp.size();
        long j10 = LongCompanionObject.MAX_VALUE;
        AAnYcst aAnYcst = null;
        for (int i10 = 0; i10 < size; i10++) {
            Gyx10a gyx10a = ((AAnYcst) this.zDWsfFRp.valueAt(i10)).aXYSYCVY;
            if (gyx10a.mTWLV) {
                long j11 = gyx10a.zDWsfFRp;
                if (j11 < j10) {
                    aAnYcst = (AAnYcst) this.zDWsfFRp.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (aAnYcst == null) {
            this.mTWLV = 3;
            return;
        }
        int position = (int) (j10 - hicDZW.getPosition());
        if (position < 0) {
            throw IGWlX.createForMalformedContainer("Offset to encryption data was negative.", null);
        }
        hicDZW.uTIfLNK0(position);
        aAnYcst.aXYSYCVY.eszJ2B0a(hicDZW);
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(l1vhbl.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        while (true) {
            int i10 = this.mTWLV;
            if (i10 != 0) {
                if (i10 == 1) {
                    d3penA(hicDZW);
                } else if (i10 == 2) {
                    f4bPf(hicDZW);
                } else if (myMyVU(hicDZW)) {
                    return 0;
                }
            } else if (!ceTXybVl(hicDZW)) {
                return -1;
            }
        }
    }

    public final void jAM6dcNA(long j10) {
        while (!this.uYRSwDm.isEmpty()) {
            MY3jR mY3jR = (MY3jR) this.uYRSwDm.removeFirst();
            this.bsO5Vo -= mY3jR.eLbhX59K;
            long jEszJ2B0a = mY3jR.eszJ2B0a;
            if (mY3jR.aXYSYCVY) {
                jEszJ2B0a += j10;
            }
            QChIE25g qChIE25g = this.zPJpxWz;
            if (qChIE25g != null) {
                jEszJ2B0a = qChIE25g.eszJ2B0a(jEszJ2B0a);
            }
            long j11 = jEszJ2B0a;
            for (LksRT6 lksRT6 : this.fk0tr) {
                lksRT6.osx7Pl0E(j11, 1, mY3jR.eLbhX59K, this.bsO5Vo, null);
            }
        }
    }

    public final void mTWLV(twssb0.MY3jR.C2272MY3jR c2272MY3jR) throws IGWlX {
        oyaOvpOs(c2272MY3jR, this.zDWsfFRp, this.aXYSYCVY != null, this.eszJ2B0a, this.oZ7qYn);
        DrmInitData drmInitDataRjljd6i = rjljd6i(c2272MY3jR.eLbhX59K);
        if (drmInitDataRjljd6i != null) {
            int size = this.zDWsfFRp.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AAnYcst) this.zDWsfFRp.valueAt(i10)).uYRSwDm(drmInitDataRjljd6i);
            }
        }
        if (this.sMxPLer != -9223372036854775807L) {
            int size2 = this.zDWsfFRp.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((AAnYcst) this.zDWsfFRp.valueAt(i11)).q1ORKN(this.sMxPLer);
            }
            this.sMxPLer = -9223372036854775807L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean myMyVU(l1vhbl.HicDZW hicDZW) throws IGWlX {
        boolean z10;
        int iIvfTYNl;
        AAnYcst aAnYcstZPJpxWz = this.mK94T;
        Throwable th2 = null;
        if (aAnYcstZPJpxWz == null) {
            aAnYcstZPJpxWz = zPJpxWz(this.zDWsfFRp);
            if (aAnYcstZPJpxWz == null) {
                int position = (int) (this.n84TFkA9 - hicDZW.getPosition());
                if (position < 0) {
                    throw IGWlX.createForMalformedContainer("Offset to end of mdat was negative.", null);
                }
                hicDZW.uTIfLNK0(position);
                dUI84();
                return false;
            }
            int iZDWsfFRp = (int) (aAnYcstZPJpxWz.zDWsfFRp() - hicDZW.getPosition());
            if (iZDWsfFRp < 0) {
                O5Z56VT6.rjljd6i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iZDWsfFRp = 0;
            }
            hicDZW.uTIfLNK0(iZDWsfFRp);
            this.mK94T = aAnYcstZPJpxWz;
        }
        int i10 = 4;
        int i11 = 1;
        if (this.mTWLV == 3) {
            int iOsx7Pl0E = aAnYcstZPJpxWz.osx7Pl0E();
            this.eTQUrp = iOsx7Pl0E;
            if (aAnYcstZPJpxWz.osx7Pl0E < aAnYcstZPJpxWz.rjljd6i) {
                hicDZW.uTIfLNK0(iOsx7Pl0E);
                aAnYcstZPJpxWz.uTIfLNK0();
                if (!aAnYcstZPJpxWz.oZ7qYn()) {
                    this.mK94T = null;
                }
                this.mTWLV = 3;
                return true;
            }
            if (aAnYcstZPJpxWz.zDWsfFRp.eszJ2B0a.dUI84 == 1) {
                this.eTQUrp = iOsx7Pl0E - 8;
                hicDZW.uTIfLNK0(8);
            }
            if ("audio/ac4".equals(aAnYcstZPJpxWz.zDWsfFRp.eszJ2B0a.osx7Pl0E.ca3iT)) {
                this.nyeBEo = aAnYcstZPJpxWz.rjljd6i(this.eTQUrp, 7);
                q57uv07c.RFQ3AA8.eszJ2B0a(this.eTQUrp, this.rjljd6i);
                aAnYcstZPJpxWz.eszJ2B0a.eLbhX59K(this.rjljd6i, 7);
                this.nyeBEo += 7;
            } else {
                this.nyeBEo = aAnYcstZPJpxWz.rjljd6i(this.eTQUrp, 0);
            }
            this.eTQUrp += this.nyeBEo;
            this.mTWLV = 4;
            this.wtGiK9b = 0;
        }
        U080F u080f = aAnYcstZPJpxWz.zDWsfFRp.eszJ2B0a;
        LksRT6 lksRT6 = aAnYcstZPJpxWz.eszJ2B0a;
        long jIvfTYNl = aAnYcstZPJpxWz.ivfTYNl();
        QChIE25g qChIE25g = this.zPJpxWz;
        if (qChIE25g != null) {
            jIvfTYNl = qChIE25g.eszJ2B0a(jIvfTYNl);
        }
        if (u080f.zPJpxWz == 0) {
            z10 = 1;
            while (true) {
                int i12 = this.nyeBEo;
                int i13 = this.eTQUrp;
                if (i12 >= i13) {
                    break;
                }
                this.nyeBEo += lksRT6.ivfTYNl(hicDZW, i13 - i12, false);
            }
        } else {
            byte[] bArrZDWsfFRp = this.osx7Pl0E.zDWsfFRp();
            bArrZDWsfFRp[0] = 0;
            bArrZDWsfFRp[1] = 0;
            bArrZDWsfFRp[2] = 0;
            int i14 = u080f.zPJpxWz;
            int i15 = i14 + 1;
            int i16 = 4 - i14;
            while (this.nyeBEo < this.eTQUrp) {
                int i17 = this.wtGiK9b;
                if (i17 == 0) {
                    hicDZW.readFully(bArrZDWsfFRp, i16, i15);
                    this.osx7Pl0E.fIz14cTt(0);
                    int iUYRSwDm = this.osx7Pl0E.uYRSwDm();
                    if (iUYRSwDm < i11) {
                        throw IGWlX.createForMalformedContainer("Invalid NAL length", th2);
                    }
                    this.wtGiK9b = iUYRSwDm - 1;
                    this.ivfTYNl.fIz14cTt(0);
                    lksRT6.eLbhX59K(this.ivfTYNl, i10);
                    lksRT6.eLbhX59K(this.osx7Pl0E, i11);
                    this.jdF33N = (this.z3luKc.length <= 0 || !H8UuVVi.dUI84(u080f.osx7Pl0E.ca3iT, bArrZDWsfFRp[i10])) ? 0 : i11;
                    this.nyeBEo += 5;
                    this.eTQUrp += i16;
                } else {
                    if (this.jdF33N) {
                        this.dUI84.myMyVU(i17);
                        hicDZW.readFully(this.dUI84.zDWsfFRp(), 0, this.wtGiK9b);
                        lksRT6.eLbhX59K(this.dUI84, this.wtGiK9b);
                        iIvfTYNl = this.wtGiK9b;
                        int iRJCQt16 = H8UuVVi.rJCQt16(this.dUI84.zDWsfFRp(), this.dUI84.osx7Pl0E());
                        this.dUI84.fIz14cTt("video/hevc".equals(u080f.osx7Pl0E.ca3iT) ? 1 : 0);
                        this.dUI84.aNB31q(iRJCQt16);
                        l1vhbl.AAnYcst.eszJ2B0a(jIvfTYNl, this.dUI84, this.z3luKc);
                    } else {
                        iIvfTYNl = lksRT6.ivfTYNl(hicDZW, i17, false);
                    }
                    this.nyeBEo += iIvfTYNl;
                    this.wtGiK9b -= iIvfTYNl;
                    i11 = i11;
                    th2 = null;
                    i10 = 4;
                }
            }
            z10 = i11;
        }
        int iELbhX59K = aAnYcstZPJpxWz.eLbhX59K();
        VI3TfJlk vI3TfJlkDUI84 = aAnYcstZPJpxWz.dUI84();
        lksRT6.osx7Pl0E(jIvfTYNl, iELbhX59K, this.eTQUrp, 0, vI3TfJlkDUI84 != null ? vI3TfJlkDUI84.eLbhX59K : null);
        jAM6dcNA(jIvfTYNl);
        if (!aAnYcstZPJpxWz.oZ7qYn()) {
            this.mK94T = null;
        }
        this.mTWLV = 3;
        return z10;
    }

    public final RFQ3AA8 oZ7qYn(SparseArray sparseArray, int i10) {
        return sparseArray.size() == 1 ? (RFQ3AA8) sparseArray.valueAt(0) : (RFQ3AA8) t3jmd7k.MY3jR.ivfTYNl((RFQ3AA8) sparseArray.get(i10));
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(l1vhbl.HicDZW hicDZW) {
        return SFMiYa.aXYSYCVY(hicDZW);
    }

    public final void qLLw0g() {
        int i10;
        LksRT6[] lksRT6Arr = new LksRT6[2];
        this.fk0tr = lksRT6Arr;
        LksRT6 lksRT6 = this.yxejkub;
        int i11 = 0;
        if (lksRT6 != null) {
            lksRT6Arr[0] = lksRT6;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.eszJ2B0a & 4) != 0) {
            lksRT6Arr[i10] = this.gA0EO.rJCQt16(100, 5);
            i12 = 101;
            i10++;
        }
        LksRT6[] lksRT6Arr2 = (LksRT6[]) YcaGN.u4hrVG5i(this.fk0tr, i10);
        this.fk0tr = lksRT6Arr2;
        for (LksRT6 lksRT7 : lksRT6Arr2) {
            lksRT7.aXYSYCVY(f4bPf);
        }
        this.z3luKc = new LksRT6[this.eLbhX59K.size()];
        while (i11 < this.z3luKc.length) {
            LksRT6 lksRT6RJCQt16 = this.gA0EO.rJCQt16(i12, 3);
            lksRT6RJCQt16.aXYSYCVY((LzHtV) this.eLbhX59K.get(i11));
            this.z3luKc[i11] = lksRT6RJCQt16;
            i11++;
            i12++;
        }
    }

    public final void rJCQt16(twssb0.MY3jR.C2272MY3jR c2272MY3jR) {
        int i10 = 0;
        t3jmd7k.MY3jR.dUI84(this.aXYSYCVY == null, "Unexpected moov box.");
        DrmInitData drmInitDataRjljd6i = rjljd6i(c2272MY3jR.eLbhX59K);
        twssb0.MY3jR.C2272MY3jR c2272MY3jR2 = (twssb0.MY3jR.C2272MY3jR) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR.osx7Pl0E(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = c2272MY3jR2.eLbhX59K.size();
        long jRtsRj = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            twssb0.MY3jR.AAnYcst aAnYcst = (twssb0.MY3jR.AAnYcst) c2272MY3jR2.eLbhX59K.get(i11);
            int i12 = aAnYcst.eszJ2B0a;
            if (i12 == 1953654136) {
                Pair pairJdF33N = jdF33N(aAnYcst.aXYSYCVY);
                sparseArray.put(((Integer) pairJdF33N.first).intValue(), (RFQ3AA8) pairJdF33N.second);
            } else if (i12 == 1835362404) {
                jRtsRj = rtsRj(aAnYcst.aXYSYCVY);
            }
        }
        List listETQUrp = twssb0.AAnYcst.eTQUrp(c2272MY3jR, new l1vhbl.O5Z56VT6(), jRtsRj, drmInitDataRjljd6i, (this.eszJ2B0a & 16) != 0, false, new com.google.common.base.GU39Hcg() { // from class: twssb0.XbU7b
            @Override // com.google.common.base.GU39Hcg
            public final Object apply(Object obj) {
                return this.njNibPNp.q1ORKN((U080F) obj);
            }
        });
        int size2 = listETQUrp.size();
        if (this.zDWsfFRp.size() != 0) {
            t3jmd7k.MY3jR.osx7Pl0E(this.zDWsfFRp.size() == size2);
            while (i10 < size2) {
                NUIvmoc nUIvmoc = (NUIvmoc) listETQUrp.get(i10);
                U080F u080f = nUIvmoc.eszJ2B0a;
                ((AAnYcst) this.zDWsfFRp.get(u080f.eszJ2B0a)).zPJpxWz(nUIvmoc, oZ7qYn(sparseArray, u080f.eszJ2B0a));
                i10++;
            }
            return;
        }
        while (i10 < size2) {
            NUIvmoc nUIvmoc2 = (NUIvmoc) listETQUrp.get(i10);
            U080F u080f2 = nUIvmoc2.eszJ2B0a;
            this.zDWsfFRp.put(u080f2.eszJ2B0a, new AAnYcst(this.gA0EO.rJCQt16(i10, u080f2.aXYSYCVY), nUIvmoc2, oZ7qYn(sparseArray, u080f2.eszJ2B0a)));
            this.c1pvtY = Math.max(this.c1pvtY, u080f2.ivfTYNl);
            i10++;
        }
        this.gA0EO.uYRSwDm();
    }

    public final void uTIfLNK0(twssb0.MY3jR.C2272MY3jR c2272MY3jR) throws IGWlX {
        int i10 = c2272MY3jR.eszJ2B0a;
        if (i10 == 1836019574) {
            rJCQt16(c2272MY3jR);
        } else if (i10 == 1836019558) {
            mTWLV(c2272MY3jR);
        } else {
            if (this.uTIfLNK0.isEmpty()) {
                return;
            }
            ((twssb0.MY3jR.C2272MY3jR) this.uTIfLNK0.peek()).zDWsfFRp(c2272MY3jR);
        }
    }

    public final void uYRSwDm(ZKBAd zKBAd) {
        String str;
        String str2;
        long jNZaGFW;
        long jNZaGFW2;
        long jFk0tr;
        long jEszJ2B0a;
        if (this.fk0tr.length == 0) {
            return;
        }
        zKBAd.fIz14cTt(8);
        int iELbhX59K = twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm());
        if (iELbhX59K == 0) {
            str = (String) t3jmd7k.MY3jR.ivfTYNl(zKBAd.c1pvtY());
            str2 = (String) t3jmd7k.MY3jR.ivfTYNl(zKBAd.c1pvtY());
            long jFk0tr2 = zKBAd.fk0tr();
            jNZaGFW = YcaGN.nZaGFW(zKBAd.fk0tr(), 1000000L, jFk0tr2);
            long j10 = this.eImdmIyv;
            long j11 = j10 != -9223372036854775807L ? j10 + jNZaGFW : -9223372036854775807L;
            jNZaGFW2 = YcaGN.nZaGFW(zKBAd.fk0tr(), 1000L, jFk0tr2);
            jFk0tr = zKBAd.fk0tr();
            jEszJ2B0a = j11;
        } else {
            if (iELbhX59K != 1) {
                StringBuilder sb2 = new StringBuilder(46);
                sb2.append("Skipping unsupported emsg version: ");
                sb2.append(iELbhX59K);
                O5Z56VT6.rjljd6i("FragmentedMp4Extractor", sb2.toString());
                return;
            }
            long jFk0tr3 = zKBAd.fk0tr();
            jEszJ2B0a = YcaGN.nZaGFW(zKBAd.ceTXybVl(), 1000000L, jFk0tr3);
            long jNZaGFW3 = YcaGN.nZaGFW(zKBAd.fk0tr(), 1000L, jFk0tr3);
            long jFk0tr4 = zKBAd.fk0tr();
            str = (String) t3jmd7k.MY3jR.ivfTYNl(zKBAd.c1pvtY());
            str2 = (String) t3jmd7k.MY3jR.ivfTYNl(zKBAd.c1pvtY());
            jNZaGFW2 = jNZaGFW3;
            jFk0tr = jFk0tr4;
            jNZaGFW = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[zKBAd.eszJ2B0a()];
        zKBAd.zPJpxWz(bArr, 0, zKBAd.eszJ2B0a());
        ZKBAd zKBAd2 = new ZKBAd(this.qLLw0g.eszJ2B0a(new EventMessage(str3, str4, jNZaGFW2, jFk0tr, bArr)));
        int iEszJ2B0a = zKBAd2.eszJ2B0a();
        for (LksRT6 lksRT6 : this.fk0tr) {
            zKBAd2.fIz14cTt(0);
            lksRT6.eLbhX59K(zKBAd2, iEszJ2B0a);
        }
        if (jEszJ2B0a == -9223372036854775807L) {
            this.uYRSwDm.addLast(new MY3jR(jNZaGFW, true, iEszJ2B0a));
            this.bsO5Vo += iEszJ2B0a;
            return;
        }
        if (!this.uYRSwDm.isEmpty()) {
            this.uYRSwDm.addLast(new MY3jR(jEszJ2B0a, false, iEszJ2B0a));
            this.bsO5Vo += iEszJ2B0a;
            return;
        }
        QChIE25g qChIE25g = this.zPJpxWz;
        if (qChIE25g != null) {
            jEszJ2B0a = qChIE25g.eszJ2B0a(jEszJ2B0a);
        }
        long j12 = jEszJ2B0a;
        for (LksRT6 lksRT7 : this.fk0tr) {
            lksRT7.osx7Pl0E(j12, 1, iEszJ2B0a, 0, null);
        }
    }

    public final void yxejkub(twssb0.MY3jR.AAnYcst aAnYcst, long j10) throws IGWlX {
        if (!this.uTIfLNK0.isEmpty()) {
            ((twssb0.MY3jR.C2272MY3jR) this.uTIfLNK0.peek()).ivfTYNl(aAnYcst);
            return;
        }
        int i10 = aAnYcst.eszJ2B0a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                uYRSwDm(aAnYcst.aXYSYCVY);
            }
        } else {
            Pair pairMK94T = mK94T(aAnYcst.aXYSYCVY, j10);
            this.eImdmIyv = ((Long) pairMK94T.first).longValue();
            this.gA0EO.osx7Pl0E((XR9Xco) pairMK94T.second);
            this.egsKh = true;
        }
    }

    public W7Cnq5(int i10) {
        this(i10, null);
    }

    public W7Cnq5(int i10, QChIE25g qChIE25g) {
        this(i10, qChIE25g, null, Collections.EMPTY_LIST);
    }

    public W7Cnq5(int i10, QChIE25g qChIE25g, U080F u080f, List list) {
        this(i10, qChIE25g, u080f, list, null);
    }

    public W7Cnq5(int i10, QChIE25g qChIE25g, U080F u080f, List list, LksRT6 lksRT6) {
        this.eszJ2B0a = i10;
        this.zPJpxWz = qChIE25g;
        this.aXYSYCVY = u080f;
        this.eLbhX59K = Collections.unmodifiableList(list);
        this.yxejkub = lksRT6;
        this.qLLw0g = new zvuu85k0.AAnYcst();
        this.q1ORKN = new ZKBAd(16);
        this.ivfTYNl = new ZKBAd(H8UuVVi.eszJ2B0a);
        this.osx7Pl0E = new ZKBAd(5);
        this.dUI84 = new ZKBAd();
        byte[] bArr = new byte[16];
        this.oZ7qYn = bArr;
        this.rjljd6i = new ZKBAd(bArr);
        this.uTIfLNK0 = new ArrayDeque();
        this.uYRSwDm = new ArrayDeque();
        this.zDWsfFRp = new SparseArray();
        this.c1pvtY = -9223372036854775807L;
        this.sMxPLer = -9223372036854775807L;
        this.eImdmIyv = -9223372036854775807L;
        this.gA0EO = l1vhbl.JQAVH.wtGiK9b;
        this.fk0tr = new LksRT6[0];
        this.z3luKc = new LksRT6[0];
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }

    public U080F q1ORKN(U080F u080f) {
        return u080f;
    }
}
