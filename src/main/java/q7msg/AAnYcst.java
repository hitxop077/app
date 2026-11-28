package q7msg;

import android.util.Pair;
import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.paytm.network.HttpStatusCodes;
import easypay.manager.Constants;
import kotlin.UByte;
import l1vhbl.GU39Hcg;
import l1vhbl.HicDZW;
import l1vhbl.JQAVH;
import l1vhbl.Jg4Z0Io9;
import l1vhbl.LksRT6;
import l1vhbl.VVpVRy;
import q57uv07c.ZTkvew3;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements GU39Hcg {
    public static final VVpVRy oZ7qYn = new VVpVRy() { // from class: q7msg.MY3jR
        @Override // l1vhbl.VVpVRy
        public final GU39Hcg[] aXYSYCVY() {
            return AAnYcst.eLbhX59K();
        }
    };
    public LksRT6 aXYSYCVY;
    public JQAVH eszJ2B0a;
    public InterfaceC2204AAnYcst ivfTYNl;
    public int eLbhX59K = 0;
    public long zDWsfFRp = -1;
    public int osx7Pl0E = -1;
    public long dUI84 = -1;

    /* JADX INFO: renamed from: q7msg.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2204AAnYcst {
        void aXYSYCVY(int i10, long j10);

        void eLbhX59K(long j10);

        boolean eszJ2B0a(HicDZW hicDZW, long j10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements InterfaceC2204AAnYcst {
        public static final int[] uTIfLNK0 = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        public static final int[] uYRSwDm = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, Constants.ACTION_SAVE_CUST_ID, 173, 190, 209, 230, 253, 279, HttpStatusCodes.STATUS_CODE_TEMPORARY_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        public final LksRT6 aXYSYCVY;
        public final int dUI84;
        public final q7msg.RFQ3AA8 eLbhX59K;
        public final JQAVH eszJ2B0a;
        public final byte[] ivfTYNl;
        public final LzHtV oZ7qYn;
        public final ZKBAd osx7Pl0E;
        public long q1ORKN;
        public int qLLw0g;
        public int rjljd6i;
        public final int zDWsfFRp;
        public long zPJpxWz;

        public MY3jR(JQAVH jqavh, LksRT6 lksRT6, q7msg.RFQ3AA8 rfq3aa8) throws IGWlX {
            this.eszJ2B0a = jqavh;
            this.aXYSYCVY = lksRT6;
            this.eLbhX59K = rfq3aa8;
            int iMax = Math.max(1, rfq3aa8.eLbhX59K / 10);
            this.dUI84 = iMax;
            ZKBAd zKBAd = new ZKBAd(rfq3aa8.dUI84);
            zKBAd.bsO5Vo();
            int iBsO5Vo = zKBAd.bsO5Vo();
            this.zDWsfFRp = iBsO5Vo;
            int i10 = rfq3aa8.aXYSYCVY;
            int i11 = (((rfq3aa8.ivfTYNl - (i10 * 4)) * 8) / (rfq3aa8.osx7Pl0E * i10)) + 1;
            if (iBsO5Vo == i11) {
                int iQ1ORKN = YcaGN.q1ORKN(iMax, iBsO5Vo);
                this.ivfTYNl = new byte[rfq3aa8.ivfTYNl * iQ1ORKN];
                this.osx7Pl0E = new ZKBAd(iQ1ORKN * oZ7qYn(iBsO5Vo, i10));
                int i12 = ((rfq3aa8.eLbhX59K * rfq3aa8.ivfTYNl) * 8) / iBsO5Vo;
                this.oZ7qYn = new LzHtV.AAnYcst().pXVfQS("audio/raw").z3luKc(i12).wZvYQ(i12).bzHsCEa(oZ7qYn(iMax, i10)).egsKh(rfq3aa8.aXYSYCVY).baBvqf(rfq3aa8.eLbhX59K).kOOHmYh(2).gA0EO();
                return;
            }
            StringBuilder sb2 = new StringBuilder(56);
            sb2.append("Expected frames per block: ");
            sb2.append(i11);
            sb2.append("; got: ");
            sb2.append(iBsO5Vo);
            throw IGWlX.createForMalformedContainer(sb2.toString(), null);
        }

        public static int oZ7qYn(int i10, int i11) {
            return i10 * 2 * i11;
        }

        @Override // q7msg.AAnYcst.InterfaceC2204AAnYcst
        public void aXYSYCVY(int i10, long j10) {
            this.eszJ2B0a.osx7Pl0E(new N1vNRFSd(this.eLbhX59K, this.zDWsfFRp, i10, j10));
            this.aXYSYCVY.aXYSYCVY(this.oZ7qYn);
        }

        public final int dUI84(int i10) {
            return oZ7qYn(i10, this.eLbhX59K.aXYSYCVY);
        }

        @Override // q7msg.AAnYcst.InterfaceC2204AAnYcst
        public void eLbhX59K(long j10) {
            this.rjljd6i = 0;
            this.zPJpxWz = j10;
            this.qLLw0g = 0;
            this.q1ORKN = 0L;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // q7msg.AAnYcst.InterfaceC2204AAnYcst
        public boolean eszJ2B0a(l1vhbl.HicDZW r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.dUI84
                int r1 = r6.qLLw0g
                int r1 = r6.osx7Pl0E(r1)
                int r0 = r0 - r1
                int r1 = r6.zDWsfFRp
                int r0 = t3jmd7k.YcaGN.q1ORKN(r0, r1)
                q7msg.RFQ3AA8 r1 = r6.eLbhX59K
                int r1 = r1.ivfTYNl
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.rjljd6i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.ivfTYNl
                int r5 = r6.rjljd6i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.rjljd6i
                int r4 = r4 + r3
                r6.rjljd6i = r4
                goto L1e
            L3e:
                int r7 = r6.rjljd6i
                q7msg.RFQ3AA8 r8 = r6.eLbhX59K
                int r8 = r8.ivfTYNl
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.ivfTYNl
                t3jmd7k.ZKBAd r9 = r6.osx7Pl0E
                r6.zDWsfFRp(r8, r7, r9)
                int r8 = r6.rjljd6i
                q7msg.RFQ3AA8 r9 = r6.eLbhX59K
                int r9 = r9.ivfTYNl
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.rjljd6i = r8
                t3jmd7k.ZKBAd r7 = r6.osx7Pl0E
                int r7 = r7.osx7Pl0E()
                l1vhbl.LksRT6 r8 = r6.aXYSYCVY
                t3jmd7k.ZKBAd r9 = r6.osx7Pl0E
                r8.eLbhX59K(r9, r7)
                int r8 = r6.qLLw0g
                int r8 = r8 + r7
                r6.qLLw0g = r8
                int r7 = r6.osx7Pl0E(r8)
                int r8 = r6.dUI84
                if (r7 < r8) goto L75
                r6.rjljd6i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.qLLw0g
                int r7 = r6.osx7Pl0E(r7)
                if (r7 <= 0) goto L82
                r6.rjljd6i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: q7msg.AAnYcst.MY3jR.eszJ2B0a(l1vhbl.HicDZW, long):boolean");
        }

        public final void ivfTYNl(byte[] bArr, int i10, int i11, byte[] bArr2) {
            q7msg.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
            int i12 = rfq3aa8.ivfTYNl;
            int i13 = rfq3aa8.aXYSYCVY;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iMTWLV = (short) (((bArr[i14 + 1] & UByte.MAX_VALUE) << 8) | (bArr[i14] & UByte.MAX_VALUE));
            int iMin = Math.min(bArr[i14 + 2] & UByte.MAX_VALUE, 88);
            int i17 = uYRSwDm[iMin];
            int i18 = ((i10 * this.zDWsfFRp * i13) + i11) * 2;
            bArr2[i18] = (byte) (iMTWLV & 255);
            bArr2[i18 + 1] = (byte) (iMTWLV >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & UByte.MAX_VALUE) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iMTWLV = YcaGN.mTWLV(iMTWLV + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iMTWLV & 255);
                bArr2[i18 + 1] = (byte) (iMTWLV >> 8);
                int i22 = iMin + uTIfLNK0[i20];
                int[] iArr = uYRSwDm;
                iMin = YcaGN.mTWLV(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        public final int osx7Pl0E(int i10) {
            return i10 / (this.eLbhX59K.aXYSYCVY * 2);
        }

        public final void rjljd6i(int i10) {
            long jNZaGFW = this.zPJpxWz + YcaGN.nZaGFW(this.q1ORKN, 1000000L, this.eLbhX59K.eLbhX59K);
            int iDUI84 = dUI84(i10);
            this.aXYSYCVY.osx7Pl0E(jNZaGFW, 1, iDUI84, this.qLLw0g - iDUI84, null);
            this.q1ORKN += (long) i10;
            this.qLLw0g -= iDUI84;
        }

        public final void zDWsfFRp(byte[] bArr, int i10, ZKBAd zKBAd) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.eLbhX59K.aXYSYCVY; i12++) {
                    ivfTYNl(bArr, i11, i12, zKBAd.zDWsfFRp());
                }
            }
            int iDUI84 = dUI84(this.zDWsfFRp * i10);
            zKBAd.fIz14cTt(0);
            zKBAd.aNB31q(iDUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements InterfaceC2204AAnYcst {
        public final LksRT6 aXYSYCVY;
        public int dUI84;
        public final q7msg.RFQ3AA8 eLbhX59K;
        public final JQAVH eszJ2B0a;
        public final int ivfTYNl;
        public long oZ7qYn;
        public long osx7Pl0E;
        public final LzHtV zDWsfFRp;

        public RFQ3AA8(JQAVH jqavh, LksRT6 lksRT6, q7msg.RFQ3AA8 rfq3aa8, String str, int i10) throws IGWlX {
            this.eszJ2B0a = jqavh;
            this.aXYSYCVY = lksRT6;
            this.eLbhX59K = rfq3aa8;
            int i11 = (rfq3aa8.aXYSYCVY * rfq3aa8.osx7Pl0E) / 8;
            int i12 = rfq3aa8.ivfTYNl;
            if (i12 == i11) {
                int i13 = rfq3aa8.eLbhX59K;
                int i14 = i13 * i11 * 8;
                int iMax = Math.max(i11, (i13 * i11) / 10);
                this.ivfTYNl = iMax;
                this.zDWsfFRp = new LzHtV.AAnYcst().pXVfQS(str).z3luKc(i14).wZvYQ(i14).bzHsCEa(iMax).egsKh(rfq3aa8.aXYSYCVY).baBvqf(rfq3aa8.eLbhX59K).kOOHmYh(i10).gA0EO();
                return;
            }
            StringBuilder sb2 = new StringBuilder(50);
            sb2.append("Expected block size: ");
            sb2.append(i11);
            sb2.append("; got: ");
            sb2.append(i12);
            throw IGWlX.createForMalformedContainer(sb2.toString(), null);
        }

        @Override // q7msg.AAnYcst.InterfaceC2204AAnYcst
        public void aXYSYCVY(int i10, long j10) {
            this.eszJ2B0a.osx7Pl0E(new N1vNRFSd(this.eLbhX59K, 1, i10, j10));
            this.aXYSYCVY.aXYSYCVY(this.zDWsfFRp);
        }

        @Override // q7msg.AAnYcst.InterfaceC2204AAnYcst
        public void eLbhX59K(long j10) {
            this.osx7Pl0E = j10;
            this.dUI84 = 0;
            this.oZ7qYn = 0L;
        }

        @Override // q7msg.AAnYcst.InterfaceC2204AAnYcst
        public boolean eszJ2B0a(HicDZW hicDZW, long j10) {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.dUI84) < (i11 = this.ivfTYNl)) {
                int iIvfTYNl = this.aXYSYCVY.ivfTYNl(hicDZW, (int) Math.min(i11 - i10, j11), true);
                if (iIvfTYNl == -1) {
                    j11 = 0;
                } else {
                    this.dUI84 += iIvfTYNl;
                    j11 -= (long) iIvfTYNl;
                }
            }
            q7msg.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
            int i12 = rfq3aa8.ivfTYNl;
            int i13 = this.dUI84 / i12;
            if (i13 > 0) {
                long jNZaGFW = this.osx7Pl0E + YcaGN.nZaGFW(this.oZ7qYn, 1000000L, rfq3aa8.eLbhX59K);
                int i14 = i13 * i12;
                int i15 = this.dUI84 - i14;
                this.aXYSYCVY.osx7Pl0E(jNZaGFW, 1, i14, i15, null);
                this.oZ7qYn += (long) i13;
                this.dUI84 = i15;
            }
            return j11 <= 0;
        }
    }

    public static /* synthetic */ GU39Hcg[] eLbhX59K() {
        return new GU39Hcg[]{new AAnYcst()};
    }

    private void zDWsfFRp() {
        t3jmd7k.MY3jR.oZ7qYn(this.aXYSYCVY);
        YcaGN.zPJpxWz(this.eszJ2B0a);
    }

    @Override // l1vhbl.GU39Hcg
    public void aXYSYCVY(JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = jqavh.rJCQt16(0, 1);
        jqavh.uYRSwDm();
    }

    public final void dUI84(HicDZW hicDZW) throws IGWlX {
        t3jmd7k.MY3jR.osx7Pl0E(hicDZW.getPosition() == 0);
        int i10 = this.osx7Pl0E;
        if (i10 != -1) {
            hicDZW.uTIfLNK0(i10);
            this.eLbhX59K = 4;
        } else {
            if (!LNd998w.eszJ2B0a(hicDZW)) {
                throw IGWlX.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
            }
            hicDZW.uTIfLNK0((int) (hicDZW.qLLw0g() - hicDZW.getPosition()));
            this.eLbhX59K = 1;
        }
    }

    @Override // l1vhbl.GU39Hcg
    public void eszJ2B0a(long j10, long j11) {
        this.eLbhX59K = j10 == 0 ? 0 : 4;
        InterfaceC2204AAnYcst interfaceC2204AAnYcst = this.ivfTYNl;
        if (interfaceC2204AAnYcst != null) {
            interfaceC2204AAnYcst.eLbhX59K(j11);
        }
    }

    @Override // l1vhbl.GU39Hcg
    public int ivfTYNl(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) throws IGWlX {
        zDWsfFRp();
        int i10 = this.eLbhX59K;
        if (i10 == 0) {
            dUI84(hicDZW);
            return 0;
        }
        if (i10 == 1) {
            rjljd6i(hicDZW);
            return 0;
        }
        if (i10 == 2) {
            oZ7qYn(hicDZW);
            return 0;
        }
        if (i10 == 3) {
            qLLw0g(hicDZW);
            return 0;
        }
        if (i10 == 4) {
            return zPJpxWz(hicDZW);
        }
        throw new IllegalStateException();
    }

    public final void oZ7qYn(HicDZW hicDZW) throws IGWlX {
        q7msg.RFQ3AA8 rfq3aa8AXYSYCVY = LNd998w.aXYSYCVY(hicDZW);
        int i10 = rfq3aa8AXYSYCVY.eszJ2B0a;
        if (i10 == 17) {
            this.ivfTYNl = new MY3jR(this.eszJ2B0a, this.aXYSYCVY, rfq3aa8AXYSYCVY);
        } else if (i10 == 6) {
            this.ivfTYNl = new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, rfq3aa8AXYSYCVY, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.ivfTYNl = new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, rfq3aa8AXYSYCVY, "audio/g711-mlaw", -1);
        } else {
            int iEszJ2B0a = ZTkvew3.eszJ2B0a(i10, rfq3aa8AXYSYCVY.osx7Pl0E);
            if (iEszJ2B0a == 0) {
                int i11 = rfq3aa8AXYSYCVY.eszJ2B0a;
                StringBuilder sb2 = new StringBuilder(40);
                sb2.append("Unsupported WAV format type: ");
                sb2.append(i11);
                throw IGWlX.createForUnsupportedContainerFeature(sb2.toString());
            }
            this.ivfTYNl = new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, rfq3aa8AXYSYCVY, "audio/raw", iEszJ2B0a);
        }
        this.eLbhX59K = 3;
    }

    @Override // l1vhbl.GU39Hcg
    public boolean osx7Pl0E(HicDZW hicDZW) {
        return LNd998w.eszJ2B0a(hicDZW);
    }

    public final void qLLw0g(HicDZW hicDZW) throws IGWlX {
        Pair pairIvfTYNl = LNd998w.ivfTYNl(hicDZW);
        this.osx7Pl0E = ((Long) pairIvfTYNl.first).intValue();
        long jLongValue = ((Long) pairIvfTYNl.second).longValue();
        long j10 = this.zDWsfFRp;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.dUI84 = ((long) this.osx7Pl0E) + jLongValue;
        long length = hicDZW.getLength();
        if (length != -1) {
            long j11 = this.dUI84;
            if (j11 > length) {
                StringBuilder sb2 = new StringBuilder(69);
                sb2.append("Data exceeds input length: ");
                sb2.append(j11);
                sb2.append(", ");
                sb2.append(length);
                O5Z56VT6.rjljd6i("WavExtractor", sb2.toString());
                this.dUI84 = length;
            }
        }
        ((InterfaceC2204AAnYcst) t3jmd7k.MY3jR.ivfTYNl(this.ivfTYNl)).aXYSYCVY(this.osx7Pl0E, this.dUI84);
        this.eLbhX59K = 4;
    }

    public final void rjljd6i(HicDZW hicDZW) {
        this.zDWsfFRp = LNd998w.eLbhX59K(hicDZW);
        this.eLbhX59K = 2;
    }

    public final int zPJpxWz(HicDZW hicDZW) {
        t3jmd7k.MY3jR.osx7Pl0E(this.dUI84 != -1);
        return ((InterfaceC2204AAnYcst) t3jmd7k.MY3jR.ivfTYNl(this.ivfTYNl)).eszJ2B0a(hicDZW, this.dUI84 - hicDZW.getPosition()) ? -1 : 0;
    }

    @Override // l1vhbl.GU39Hcg
    public void release() {
    }
}
