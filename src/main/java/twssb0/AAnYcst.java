package twssb0;

import android.util.Pair;
import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.common.collect.UhFXwfhx;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.XR9Xco;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final byte[] eszJ2B0a = YcaGN.oFBLnx7("OpusHead");

    /* JADX INFO: renamed from: twssb0.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2271AAnYcst {
        int aXYSYCVY();

        int eLbhX59K();

        int eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements InterfaceC2271AAnYcst {
        public final int aXYSYCVY;
        public final ZKBAd eLbhX59K;
        public final int eszJ2B0a;

        public LNd998w(twssb0.MY3jR.AAnYcst aAnYcst, LzHtV lzHtV) {
            ZKBAd zKBAd = aAnYcst.aXYSYCVY;
            this.eLbhX59K = zKBAd;
            zKBAd.fIz14cTt(12);
            int iEgsKh = zKBAd.egsKh();
            if ("audio/raw".equals(lzHtV.ca3iT)) {
                int iKOOHmYh = YcaGN.kOOHmYh(lzHtV.jac3rpKK, lzHtV.c7YX1WU9);
                if (iEgsKh == 0 || iEgsKh % iKOOHmYh != 0) {
                    StringBuilder sb2 = new StringBuilder(88);
                    sb2.append("Audio sample size mismatch. stsd sample size: ");
                    sb2.append(iKOOHmYh);
                    sb2.append(", stsz sample size: ");
                    sb2.append(iEgsKh);
                    O5Z56VT6.rjljd6i("AtomParsers", sb2.toString());
                    iEgsKh = iKOOHmYh;
                }
            }
            this.eszJ2B0a = iEgsKh == 0 ? -1 : iEgsKh;
            this.aXYSYCVY = zKBAd.egsKh();
        }

        @Override // twssb0.AAnYcst.InterfaceC2271AAnYcst
        public int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // twssb0.AAnYcst.InterfaceC2271AAnYcst
        public int eLbhX59K() {
            return this.eszJ2B0a;
        }

        @Override // twssb0.AAnYcst.InterfaceC2271AAnYcst
        public int eszJ2B0a() {
            int i10 = this.eszJ2B0a;
            return i10 == -1 ? this.eLbhX59K.egsKh() : i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public int aXYSYCVY;
        public final ZKBAd dUI84;
        public int eLbhX59K;
        public final int eszJ2B0a;
        public final boolean ivfTYNl;
        public int oZ7qYn;
        public final ZKBAd osx7Pl0E;
        public int rjljd6i;
        public long zDWsfFRp;

        public MY3jR(ZKBAd zKBAd, ZKBAd zKBAd2, boolean z10) throws IGWlX {
            this.dUI84 = zKBAd;
            this.osx7Pl0E = zKBAd2;
            this.ivfTYNl = z10;
            zKBAd2.fIz14cTt(12);
            this.eszJ2B0a = zKBAd2.egsKh();
            zKBAd.fIz14cTt(12);
            this.rjljd6i = zKBAd.egsKh();
            l1vhbl.Lx1jI.eszJ2B0a(zKBAd.uYRSwDm() == 1, "first_chunk must be 1");
            this.aXYSYCVY = -1;
        }

        public boolean eszJ2B0a() {
            int i10 = this.aXYSYCVY + 1;
            this.aXYSYCVY = i10;
            if (i10 == this.eszJ2B0a) {
                return false;
            }
            this.zDWsfFRp = this.ivfTYNl ? this.osx7Pl0E.ceTXybVl() : this.osx7Pl0E.fk0tr();
            if (this.aXYSYCVY == this.oZ7qYn) {
                this.eLbhX59K = this.dUI84.egsKh();
                this.dUI84.sVizei(4);
                int i11 = this.rjljd6i - 1;
                this.rjljd6i = i11;
                this.oZ7qYn = i11 > 0 ? this.dUI84.egsKh() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements InterfaceC2271AAnYcst {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final ZKBAd eszJ2B0a;
        public int ivfTYNl;
        public int zDWsfFRp;

        public N1vNRFSd(twssb0.MY3jR.AAnYcst aAnYcst) {
            ZKBAd zKBAd = aAnYcst.aXYSYCVY;
            this.eszJ2B0a = zKBAd;
            zKBAd.fIz14cTt(12);
            this.eLbhX59K = zKBAd.egsKh() & 255;
            this.aXYSYCVY = zKBAd.egsKh();
        }

        @Override // twssb0.AAnYcst.InterfaceC2271AAnYcst
        public int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // twssb0.AAnYcst.InterfaceC2271AAnYcst
        public int eLbhX59K() {
            return -1;
        }

        @Override // twssb0.AAnYcst.InterfaceC2271AAnYcst
        public int eszJ2B0a() {
            int i10 = this.eLbhX59K;
            if (i10 == 8) {
                return this.eszJ2B0a.jdF33N();
            }
            if (i10 == 16) {
                return this.eszJ2B0a.d3penA();
            }
            int i11 = this.zDWsfFRp;
            this.zDWsfFRp = i11 + 1;
            if (i11 % 2 != 0) {
                return this.ivfTYNl & 15;
            }
            int iJdF33N = this.eszJ2B0a.jdF33N();
            this.ivfTYNl = iJdF33N;
            return (iJdF33N & 240) >> 4;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public LzHtV aXYSYCVY;
        public int eLbhX59K;
        public final VI3TfJlk[] eszJ2B0a;
        public int zDWsfFRp = 0;

        public RFQ3AA8(int i10) {
            this.eszJ2B0a = new VI3TfJlk[i10];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public final long aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;

        public XbU7b(int i10, long j10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
            this.eLbhX59K = i11;
        }
    }

    public static boolean aXYSYCVY(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[YcaGN.mTWLV(4, 0, length)] && jArr[YcaGN.mTWLV(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [int] */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    public static NUIvmoc bsO5Vo(U080F u080f, twssb0.MY3jR.C2272MY3jR c2272MY3jR, l1vhbl.O5Z56VT6 o5z56vt6) throws IGWlX {
        InterfaceC2271AAnYcst n1vNRFSd;
        boolean z10;
        int iEgsKh;
        int iEgsKh2;
        int iEgsKh3;
        boolean z11;
        long j10;
        long[] jArrCopyOf;
        int i10;
        int i11;
        long j11;
        boolean z12;
        int[] iArr;
        long[] jArr;
        ?? r10;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i12;
        boolean z13;
        int i13;
        int i14;
        twssb0.MY3jR.AAnYcst aAnYcstDUI84 = c2272MY3jR.dUI84(1937011578);
        if (aAnYcstDUI84 != null) {
            n1vNRFSd = new LNd998w(aAnYcstDUI84, u080f.osx7Pl0E);
        } else {
            twssb0.MY3jR.AAnYcst aAnYcstDUI85 = c2272MY3jR.dUI84(1937013298);
            if (aAnYcstDUI85 == null) {
                throw IGWlX.createForMalformedContainer("Track has no sample table size information", null);
            }
            n1vNRFSd = new N1vNRFSd(aAnYcstDUI85);
        }
        int iAXYSYCVY = n1vNRFSd.aXYSYCVY();
        if (iAXYSYCVY == 0) {
            return new NUIvmoc(u080f, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        twssb0.MY3jR.AAnYcst aAnYcstDUI86 = c2272MY3jR.dUI84(1937007471);
        if (aAnYcstDUI86 == null) {
            aAnYcstDUI86 = (twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR.dUI84(1668232756));
            z10 = true;
        } else {
            z10 = false;
        }
        ZKBAd zKBAd = aAnYcstDUI86.aXYSYCVY;
        ZKBAd zKBAd2 = ((twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR.dUI84(1937011555))).aXYSYCVY;
        ZKBAd zKBAd3 = ((twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR.dUI84(1937011827))).aXYSYCVY;
        twssb0.MY3jR.AAnYcst aAnYcstDUI87 = c2272MY3jR.dUI84(1937011571);
        ZKBAd zKBAd4 = aAnYcstDUI87 != null ? aAnYcstDUI87.aXYSYCVY : null;
        twssb0.MY3jR.AAnYcst aAnYcstDUI88 = c2272MY3jR.dUI84(1668576371);
        ZKBAd zKBAd5 = aAnYcstDUI88 != null ? aAnYcstDUI88.aXYSYCVY : null;
        MY3jR mY3jR = new MY3jR(zKBAd2, zKBAd, z10);
        zKBAd3.fIz14cTt(12);
        int iEgsKh4 = zKBAd3.egsKh() - 1;
        int iEgsKh5 = zKBAd3.egsKh();
        int iEgsKh6 = zKBAd3.egsKh();
        if (zKBAd5 != null) {
            zKBAd5.fIz14cTt(12);
            iEgsKh = zKBAd5.egsKh();
        } else {
            iEgsKh = 0;
        }
        if (zKBAd4 != null) {
            zKBAd4.fIz14cTt(12);
            iEgsKh3 = zKBAd4.egsKh();
            if (iEgsKh3 > 0) {
                iEgsKh2 = zKBAd4.egsKh() - 1;
                z11 = false;
            } else {
                iEgsKh2 = -1;
                z11 = false;
                zKBAd4 = null;
            }
        } else {
            iEgsKh2 = -1;
            iEgsKh3 = 0;
            z11 = false;
        }
        int iELbhX59K = n1vNRFSd.eLbhX59K();
        String str = u080f.osx7Pl0E.ca3iT;
        boolean z14 = (iELbhX59K == -1 || !(("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iEgsKh4 == 0 && iEgsKh == 0 && iEgsKh3 == 0)) ? z11 ? 1 : 0 : true;
        InterfaceC2271AAnYcst interfaceC2271AAnYcst = n1vNRFSd;
        if (z14) {
            int i15 = mY3jR.eszJ2B0a;
            long[] jArr2 = new long[i15];
            int[] iArr5 = new int[i15];
            while (mY3jR.eszJ2B0a()) {
                int i16 = mY3jR.aXYSYCVY;
                jArr2[i16] = mY3jR.zDWsfFRp;
                iArr5[i16] = mY3jR.eLbhX59K;
            }
            twssb0.LNd998w.AAnYcst aAnYcstEszJ2B0a = twssb0.LNd998w.eszJ2B0a(iELbhX59K, jArr2, iArr5, iEgsKh6);
            long[] jArr3 = aAnYcstEszJ2B0a.eszJ2B0a;
            iArr = aAnYcstEszJ2B0a.aXYSYCVY;
            int i17 = aAnYcstEszJ2B0a.eLbhX59K;
            long[] jArr4 = aAnYcstEszJ2B0a.zDWsfFRp;
            int[] iArr6 = aAnYcstEszJ2B0a.ivfTYNl;
            j11 = aAnYcstEszJ2B0a.osx7Pl0E;
            jArr = jArr3;
            r10 = i17;
            jArrCopyOf = jArr4;
            iArr2 = iArr6;
            j10 = 0;
        } else {
            long[] jArr5 = new long[iAXYSYCVY];
            j10 = 0;
            int[] iArrCopyOf = new int[iAXYSYCVY];
            jArrCopyOf = new long[iAXYSYCVY];
            ZKBAd zKBAd6 = zKBAd5;
            int[] iArrCopyOf2 = new int[iAXYSYCVY];
            ZKBAd zKBAd7 = zKBAd4;
            int iEgsKh7 = iEgsKh2;
            int i18 = z11 ? 1 : 0;
            int iUYRSwDm = i18;
            int i19 = iUYRSwDm == true ? 1 : 0;
            int i20 = i19;
            long j12 = 0;
            long j13 = 0;
            int i21 = iEgsKh;
            int iUYRSwDm2 = iEgsKh6;
            int i22 = iEgsKh5;
            int i23 = iEgsKh4;
            int i24 = i20 == true ? 1 : 0;
            while (true) {
                if (i18 >= iAXYSYCVY) {
                    boolean z15 = iAXYSYCVY == true ? 1 : 0;
                    i10 = i22;
                    i11 = i19;
                    break;
                }
                long j14 = j13;
                int i25 = i19;
                boolean zEszJ2B0a = true;
                while (i25 == 0) {
                    zEszJ2B0a = mY3jR.eszJ2B0a();
                    if (!zEszJ2B0a) {
                        break;
                    }
                    int i26 = i22;
                    long j15 = mY3jR.zDWsfFRp;
                    i25 = mY3jR.eLbhX59K;
                    j14 = j15;
                    i22 = i26;
                    iUYRSwDm2 = iUYRSwDm2;
                    iAXYSYCVY = iAXYSYCVY == true ? 1 : 0;
                }
                int i27 = iAXYSYCVY;
                i10 = i22;
                int i28 = iUYRSwDm2;
                if (!zEszJ2B0a) {
                    O5Z56VT6.rjljd6i("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr5, i18);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i18);
                    jArr5 = jArrCopyOf2;
                    iAXYSYCVY = i18;
                    i11 = i25;
                    break;
                }
                if (zKBAd6 != null) {
                    int iEgsKh8 = i20 == true ? 1 : 0;
                    while (iEgsKh8 == 0 && i21 > 0) {
                        iEgsKh8 = zKBAd6.egsKh();
                        iUYRSwDm = zKBAd6.uYRSwDm();
                        i21--;
                    }
                    i20 = iEgsKh8 - 1;
                }
                jArr5[i18] = j14;
                int iEszJ2B0a = interfaceC2271AAnYcst.eszJ2B0a();
                iArrCopyOf[i18] = iEszJ2B0a;
                if (iEszJ2B0a > i24) {
                    i24 = iEszJ2B0a;
                }
                jArrCopyOf[i18] = j12 + ((long) iUYRSwDm);
                iArrCopyOf2[i18] = zKBAd7 == null ? 1 : z11 ? 1 : 0;
                if (i18 == iEgsKh7) {
                    iArrCopyOf2[i18] = 1;
                    iEgsKh3--;
                    if (iEgsKh3 > 0) {
                        iEgsKh7 = ((ZKBAd) t3jmd7k.MY3jR.ivfTYNl(zKBAd7)).egsKh() - 1;
                    }
                }
                j12 += (long) i28;
                int iEgsKh9 = i10 - 1;
                if (iEgsKh9 != 0 || i23 <= 0) {
                    iUYRSwDm2 = i28;
                } else {
                    iEgsKh9 = zKBAd3.egsKh();
                    i23--;
                    iUYRSwDm2 = zKBAd3.uYRSwDm();
                }
                i22 = iEgsKh9;
                long j16 = j14 + ((long) iArrCopyOf[i18]);
                i19 = i25 - 1;
                i18++;
                j13 = j16;
                iAXYSYCVY = i27 == true ? 1 : 0;
            }
            j11 = j12 + ((long) iUYRSwDm);
            if (zKBAd6 == null) {
                z12 = true;
                break;
            }
            while (true) {
                if (i21 <= 0) {
                    z12 = true;
                    break;
                }
                if (zKBAd6.egsKh() != 0) {
                    z12 = z11 ? 1 : 0;
                    break;
                }
                zKBAd6.uYRSwDm();
                i21--;
            }
            if (iEgsKh3 != 0 || i10 != 0 || i11 != 0 || i23 != 0 || i20 != 0 || !z12) {
                int i29 = u080f.eszJ2B0a;
                String str2 = !z12 ? ", ctts invalid" : "";
                StringBuilder sb2 = new StringBuilder(str2.length() + 262);
                sb2.append("Inconsistent stbl box for track ");
                sb2.append(i29);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(iEgsKh3);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i10);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i11);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i23);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i20 == true ? 1 : 0 ? 1 : 0);
                sb2.append(str2);
                O5Z56VT6.rjljd6i("AtomParsers", sb2.toString());
            }
            iArr = iArrCopyOf;
            jArr = jArr5;
            r10 = i24 == true ? 1 : 0;
            iArr2 = iArrCopyOf2;
        }
        long j17 = j11;
        long jNZaGFW = YcaGN.nZaGFW(j17, 1000000L, u080f.eLbhX59K);
        long[] jArr6 = u080f.oZ7qYn;
        if (jArr6 == null) {
            YcaGN.rE2D9ww(jArrCopyOf, 1000000L, u080f.eLbhX59K);
            return new NUIvmoc(u080f, jArr, iArr, r10 == true ? 1 : 0, jArrCopyOf, iArr2, jNZaGFW);
        }
        int[] iArr7 = iArr;
        int i30 = iAXYSYCVY;
        int[] iArr8 = iArr7;
        int[] iArr9 = iArr8;
        if (jArr6.length == 1) {
            iArr9 = iArr8;
            if (u080f.aXYSYCVY == 1) {
                iArr9 = iArr8;
                if (jArrCopyOf.length >= 2) {
                    long j18 = ((long[]) t3jmd7k.MY3jR.ivfTYNl(u080f.rjljd6i))[z11 ? 1 : 0];
                    long jNZaGFW2 = j18 + YcaGN.nZaGFW(u080f.oZ7qYn[z11 ? 1 : 0], u080f.eLbhX59K, u080f.zDWsfFRp);
                    long[] jArr7 = jArr;
                    long[] jArr8 = jArrCopyOf;
                    boolean zAXYSYCVY = aXYSYCVY(jArr8, j17, j18, jNZaGFW2);
                    jArrCopyOf = jArr8;
                    j17 = j17;
                    if (zAXYSYCVY) {
                        long jNZaGFW3 = YcaGN.nZaGFW(j18 - jArrCopyOf[z11 ? 1 : 0], u080f.osx7Pl0E.unpHX, u080f.eLbhX59K);
                        long jNZaGFW4 = YcaGN.nZaGFW(j17 - jNZaGFW2, u080f.osx7Pl0E.unpHX, u080f.eLbhX59K);
                        if ((jNZaGFW3 != j10 || jNZaGFW4 != j10) && jNZaGFW3 <= 2147483647L && jNZaGFW4 <= 2147483647L) {
                            o5z56vt6.eszJ2B0a = (int) jNZaGFW3;
                            o5z56vt6.aXYSYCVY = (int) jNZaGFW4;
                            YcaGN.rE2D9ww(jArrCopyOf, 1000000L, u080f.eLbhX59K);
                            return new NUIvmoc(u080f, jArr7, iArr8, r10 == true ? 1 : 0, jArrCopyOf, iArr2, YcaGN.nZaGFW(u080f.oZ7qYn[z11 ? 1 : 0], 1000000L, u080f.zDWsfFRp));
                        }
                    }
                    jArr = jArr7;
                    iArr9 = iArr8;
                }
            }
        }
        long[] jArr9 = u080f.oZ7qYn;
        if (jArr9.length == 1 && jArr9[z11 ? 1 : 0] == j10) {
            long j19 = ((long[]) t3jmd7k.MY3jR.ivfTYNl(u080f.rjljd6i))[z11 ? 1 : 0];
            for (int i31 = z11 ? 1 : 0; i31 < jArrCopyOf.length; i31++) {
                jArrCopyOf[i31] = YcaGN.nZaGFW(jArrCopyOf[i31] - j19, 1000000L, u080f.eLbhX59K);
            }
            return new NUIvmoc(u080f, jArr, iArr9, r10 == true ? 1 : 0, jArrCopyOf, iArr2, YcaGN.nZaGFW(j17 - j19, 1000000L, u080f.eLbhX59K));
        }
        boolean z16 = u080f.aXYSYCVY == 1 ? true : z11 ? 1 : 0;
        int[] iArr10 = new int[jArr9.length];
        int[] iArr11 = new int[jArr9.length];
        long[] jArr10 = (long[]) t3jmd7k.MY3jR.ivfTYNl(u080f.rjljd6i);
        int i32 = z11 ? 1 : 0;
        boolean z17 = i32 == true ? 1 : 0;
        int i33 = z17 ? 1 : 0;
        int i34 = i33;
        boolean z18 = z17;
        while (true) {
            long[] jArr11 = u080f.oZ7qYn;
            iArr3 = iArr11;
            if (i32 >= jArr11.length) {
                break;
            }
            int[] iArr12 = iArr10;
            long[] jArr12 = jArr10;
            long j20 = jArr12[i32];
            if (j20 != -1) {
                long j21 = jArr11[i32];
                i12 = i32;
                boolean z19 = z18 ? 1 : 0;
                long jNZaGFW5 = YcaGN.nZaGFW(j21, u080f.eLbhX59K, u080f.zDWsfFRp);
                iArr4 = iArr12;
                iArr4[i12 == true ? 1 : 0] = YcaGN.rjljd6i(jArrCopyOf, j20, true, true);
                long j22 = j20 + jNZaGFW5;
                z13 = z11;
                iArr3[i12 == true ? 1 : 0] = YcaGN.ivfTYNl(jArrCopyOf, j22, z16, z13);
                while (true) {
                    i13 = iArr4[i12 == true ? 1 : 0];
                    i14 = iArr3[i12 == true ? 1 : 0];
                    if (i13 >= i14 || (iArr2[i13] & 1) != 0) {
                        break;
                    }
                    iArr4[i12 == true ? 1 : 0] = i13 + 1;
                }
                i33 += i14 - i13;
                z18 = (z19 ? 1 : 0) | (i34 != i13 ? true : z13 ? 1 : 0);
                i34 = i14;
            } else {
                iArr4 = iArr12;
                i12 = i32;
                boolean z20 = z18 ? 1 : 0;
                z13 = z11;
            }
            jArr10 = jArr12;
            z11 = z13;
            iArr11 = iArr3;
            i32 = i12 + 1;
            iArr10 = iArr4;
            z18 = z18;
        }
        int[] iArr13 = iArr10;
        boolean z21 = z11;
        boolean z22 = (z18 ? 1 : 0 ? 1 : 0) | (i33 != i30 ? true : z21);
        long[] jArr13 = z22 != 0 ? new long[i33] : jArr;
        int[] iArr14 = z22 != 0 ? new int[i33] : iArr9;
        if (z22 != 0) {
            r10 = z21;
        }
        int[] iArr15 = z22 != 0 ? new int[i33] : iArr2;
        long[] jArr14 = new long[i33];
        ?? r12 = z21;
        long j23 = j10;
        boolean z23 = z22;
        int[] iArr16 = iArr9;
        ?? r11 = r10;
        ?? r13 = z21;
        while (r13 < u080f.oZ7qYn.length) {
            long j24 = u080f.rjljd6i[r13];
            int i35 = iArr13[r13];
            boolean z24 = z23;
            int i36 = iArr3[r13];
            ?? r38 = r11;
            if (z24 != 0) {
                int i37 = i36 - i35;
                System.arraycopy(jArr, i35, jArr13, r12, i37);
                System.arraycopy(iArr16, i35, iArr14, r12, i37);
                System.arraycopy(iArr2, i35, iArr15, r12, i37);
            }
            int i38 = r38 == true ? 1 : 0;
            int[] iArr17 = iArr16;
            ?? r14 = r12;
            while (i35 < i36) {
                long[] jArr15 = jArr;
                int[] iArr18 = iArr17;
                long jNZaGFW6 = YcaGN.nZaGFW(j23, 1000000L, u080f.zDWsfFRp);
                long j25 = jArrCopyOf[i35] - j24;
                long[] jArr16 = jArrCopyOf;
                int[] iArr19 = iArr2;
                long j26 = j10;
                jArr14[r14] = jNZaGFW6 + YcaGN.nZaGFW(Math.max(j26, j25), 1000000L, u080f.eLbhX59K);
                if (z24 != 0 && iArr14[r14] > i38) {
                    i38 = iArr18[i35];
                }
                i35++;
                j10 = j26;
                jArr = jArr15;
                iArr17 = iArr18;
                iArr2 = iArr19;
                jArrCopyOf = jArr16;
                i38 = i38;
                r14++;
            }
            j23 += u080f.oZ7qYn[r13];
            z23 = z24;
            jArr = jArr;
            iArr16 = iArr17;
            iArr2 = iArr2;
            jArrCopyOf = jArrCopyOf;
            r11 = i38;
            r13++;
            r12 = r14;
        }
        return new NUIvmoc(u080f, jArr13, iArr14, r11, jArr14, iArr15, YcaGN.nZaGFW(j23, 1000000L, u080f.zDWsfFRp));
    }

    public static void c1pvtY(ZKBAd zKBAd, int i10, int i11, int i12, int i13, String str, RFQ3AA8 rfq3aa8) {
        zKBAd.fIz14cTt(i11 + 16);
        String str2 = "application/ttml+xml";
        UhFXwfhx uhFXwfhxOf = null;
        long j10 = LongCompanionObject.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                zKBAd.zPJpxWz(bArr, 0, i14);
                uhFXwfhxOf = UhFXwfhx.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else {
                if (i10 != 1664495672) {
                    throw new IllegalStateException();
                }
                rfq3aa8.zDWsfFRp = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        rfq3aa8.aXYSYCVY = new LzHtV.AAnYcst().m7KrVcu(i13).pXVfQS(str2).gOqrBax(str).gbFHS2(j10).hOK23P5(uhFXwfhxOf).gA0EO();
    }

    public static Pair dUI84(ZKBAd zKBAd, int i10, int i11) throws IGWlX {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String strETQUrp = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            zKBAd.fIz14cTt(i12);
            int iUYRSwDm = zKBAd.uYRSwDm();
            int iUYRSwDm2 = zKBAd.uYRSwDm();
            if (iUYRSwDm2 == 1718775137) {
                numValueOf = Integer.valueOf(zKBAd.uYRSwDm());
            } else if (iUYRSwDm2 == 1935894637) {
                zKBAd.sVizei(4);
                strETQUrp = zKBAd.eTQUrp(4);
            } else if (iUYRSwDm2 == 1935894633) {
                i13 = i12;
                i14 = iUYRSwDm;
            }
            i12 += iUYRSwDm;
        }
        if (!"cenc".equals(strETQUrp) && !"cbc1".equals(strETQUrp) && !"cens".equals(strETQUrp) && !"cbcs".equals(strETQUrp)) {
            return null;
        }
        l1vhbl.Lx1jI.eszJ2B0a(numValueOf != null, "frma atom is mandatory");
        l1vhbl.Lx1jI.eszJ2B0a(i13 != -1, "schi atom is mandatory");
        VI3TfJlk vI3TfJlkOyaOvpOs = oyaOvpOs(zKBAd, i13, i14, strETQUrp);
        l1vhbl.Lx1jI.eszJ2B0a(vI3TfJlkOyaOvpOs != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (VI3TfJlk) YcaGN.zPJpxWz(vI3TfJlkOyaOvpOs));
    }

    public static XbU7b eImdmIyv(ZKBAd zKBAd) {
        long j10;
        zKBAd.fIz14cTt(8);
        int iELbhX59K = twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm());
        zKBAd.sVizei(iELbhX59K == 0 ? 8 : 16);
        int iUYRSwDm = zKBAd.uYRSwDm();
        zKBAd.sVizei(4);
        int iIvfTYNl = zKBAd.ivfTYNl();
        int i10 = iELbhX59K == 0 ? 4 : 8;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i12 >= i10) {
                zKBAd.sVizei(i10);
                break;
            }
            if (zKBAd.zDWsfFRp()[iIvfTYNl + i12] != -1) {
                long jFk0tr = iELbhX59K == 0 ? zKBAd.fk0tr() : zKBAd.ceTXybVl();
                if (jFk0tr == 0) {
                    break;
                }
                j10 = jFk0tr;
                break;
            }
            i12++;
        }
        zKBAd.sVizei(16);
        int iUYRSwDm2 = zKBAd.uYRSwDm();
        int iUYRSwDm3 = zKBAd.uYRSwDm();
        zKBAd.sVizei(4);
        int iUYRSwDm4 = zKBAd.uYRSwDm();
        int iUYRSwDm5 = zKBAd.uYRSwDm();
        if (iUYRSwDm2 == 0 && iUYRSwDm3 == 65536 && iUYRSwDm4 == -65536 && iUYRSwDm5 == 0) {
            i11 = 90;
        } else if (iUYRSwDm2 == 0 && iUYRSwDm3 == -65536 && iUYRSwDm4 == 65536 && iUYRSwDm5 == 0) {
            i11 = 270;
        } else if (iUYRSwDm2 == -65536 && iUYRSwDm3 == 0 && iUYRSwDm4 == 0 && iUYRSwDm5 == -65536) {
            i11 = 180;
        }
        return new XbU7b(iUYRSwDm, j10, i11);
    }

    public static int eLbhX59K(ZKBAd zKBAd, int i10, int i11, int i12) throws IGWlX {
        int iIvfTYNl = zKBAd.ivfTYNl();
        l1vhbl.Lx1jI.eszJ2B0a(iIvfTYNl >= i11, null);
        while (iIvfTYNl - i11 < i12) {
            zKBAd.fIz14cTt(iIvfTYNl);
            int iUYRSwDm = zKBAd.uYRSwDm();
            l1vhbl.Lx1jI.eszJ2B0a(iUYRSwDm > 0, "childAtomSize must be positive");
            if (zKBAd.uYRSwDm() == i10) {
                return iIvfTYNl;
            }
            iIvfTYNl += iUYRSwDm;
        }
        return -1;
    }

    public static List eTQUrp(twssb0.MY3jR.C2272MY3jR c2272MY3jR, l1vhbl.O5Z56VT6 o5z56vt6, long j10, DrmInitData drmInitData, boolean z10, boolean z11, com.google.common.base.GU39Hcg gU39Hcg) {
        U080F u080f;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c2272MY3jR.zDWsfFRp.size(); i10++) {
            twssb0.MY3jR.C2272MY3jR c2272MY3jR2 = (twssb0.MY3jR.C2272MY3jR) c2272MY3jR.zDWsfFRp.get(i10);
            if (c2272MY3jR2.eszJ2B0a == 1953653099 && (u080f = (U080F) gU39Hcg.apply(mK94T(c2272MY3jR2, (twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR.dUI84(1836476516)), j10, drmInitData, z10, z11))) != null) {
                arrayList.add(bsO5Vo(u080f, (twssb0.MY3jR.C2272MY3jR) t3jmd7k.MY3jR.ivfTYNl(((twssb0.MY3jR.C2272MY3jR) t3jmd7k.MY3jR.ivfTYNl(((twssb0.MY3jR.C2272MY3jR) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR2.osx7Pl0E(1835297121))).osx7Pl0E(1835626086))).osx7Pl0E(1937007212)), o5z56vt6));
            }
        }
        return arrayList;
    }

    public static ByteBuffer eszJ2B0a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static void ivfTYNl(ZKBAd zKBAd) {
        int iIvfTYNl = zKBAd.ivfTYNl();
        zKBAd.sVizei(4);
        if (zKBAd.uYRSwDm() != 1751411826) {
            iIvfTYNl += 4;
        }
        zKBAd.fIz14cTt(iIvfTYNl);
    }

    public static byte[] jAM6dcNA(ZKBAd zKBAd, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            zKBAd.fIz14cTt(i12);
            int iUYRSwDm = zKBAd.uYRSwDm();
            if (zKBAd.uYRSwDm() == 1886547818) {
                return Arrays.copyOfRange(zKBAd.zDWsfFRp(), i12, iUYRSwDm + i12);
            }
            i12 += iUYRSwDm;
        }
        return null;
    }

    public static void jdF33N(ZKBAd zKBAd, int i10, int i11, int i12, int i13, int i14, DrmInitData drmInitData, RFQ3AA8 rfq3aa8, int i15) throws IGWlX {
        String str;
        byte[] bArr;
        float f10;
        List list;
        String str2;
        int i16 = i11;
        int i17 = i12;
        DrmInitData drmInitDataAXYSYCVY = drmInitData;
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        zKBAd.fIz14cTt(i16 + 16);
        zKBAd.sVizei(16);
        int iD3penA = zKBAd.d3penA();
        int iD3penA2 = zKBAd.d3penA();
        zKBAd.sVizei(50);
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair pairRtsRj = rtsRj(zKBAd, i16, i17);
            if (pairRtsRj != null) {
                iIntValue = ((Integer) pairRtsRj.first).intValue();
                drmInitDataAXYSYCVY = drmInitDataAXYSYCVY == null ? null : drmInitDataAXYSYCVY.aXYSYCVY(((VI3TfJlk) pairRtsRj.second).aXYSYCVY);
                rfq3aa9.eszJ2B0a[i15] = (VI3TfJlk) pairRtsRj.second;
            }
            zKBAd.fIz14cTt(iIvfTYNl);
        }
        String str3 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fRJCQt16 = 1.0f;
        byte[] bArrJAM6dcNA = null;
        String str4 = null;
        List listOf = null;
        int i18 = -1;
        int iAXYSYCVY = -1;
        int i19 = -1;
        int iELbhX59K = -1;
        ByteBuffer byteBufferEszJ2B0a = null;
        boolean z10 = false;
        while (iIvfTYNl - i16 < i17) {
            zKBAd.fIz14cTt(iIvfTYNl);
            int iIvfTYNl2 = zKBAd.ivfTYNl();
            int iUYRSwDm = zKBAd.uYRSwDm();
            if (iUYRSwDm == 0 && zKBAd.ivfTYNl() - i11 == i17) {
                break;
            }
            l1vhbl.Lx1jI.eszJ2B0a(iUYRSwDm > 0, "childAtomSize must be positive");
            int iUYRSwDm2 = zKBAd.uYRSwDm();
            if (iUYRSwDm2 == 1635148611) {
                l1vhbl.Lx1jI.eszJ2B0a(str == null, null);
                zKBAd.fIz14cTt(iIvfTYNl2 + 8);
                tbabm.MY3jR mY3jRAXYSYCVY = tbabm.MY3jR.aXYSYCVY(zKBAd);
                listOf = mY3jRAXYSYCVY.eszJ2B0a;
                rfq3aa9.eLbhX59K = mY3jRAXYSYCVY.aXYSYCVY;
                if (!z10) {
                    fRJCQt16 = mY3jRAXYSYCVY.ivfTYNl;
                }
                str4 = mY3jRAXYSYCVY.osx7Pl0E;
                str2 = "video/avc";
            } else if (iUYRSwDm2 == 1752589123) {
                l1vhbl.Lx1jI.eszJ2B0a(str == null, null);
                zKBAd.fIz14cTt(iIvfTYNl2 + 8);
                tbabm.XbU7b xbU7bEszJ2B0a = tbabm.XbU7b.eszJ2B0a(zKBAd);
                listOf = xbU7bEszJ2B0a.eszJ2B0a;
                rfq3aa9.eLbhX59K = xbU7bEszJ2B0a.aXYSYCVY;
                if (!z10) {
                    fRJCQt16 = xbU7bEszJ2B0a.ivfTYNl;
                }
                str4 = xbU7bEszJ2B0a.osx7Pl0E;
                str2 = "video/hevc";
            } else {
                if (iUYRSwDm2 == 1685480259 || iUYRSwDm2 == 1685485123) {
                    drmInitDataAXYSYCVY = drmInitDataAXYSYCVY;
                    iIntValue = iIntValue;
                    str3 = str3;
                    bArr = bArrJAM6dcNA;
                    f10 = fRJCQt16;
                    list = listOf;
                    tbabm.LNd998w lNd998wEszJ2B0a = tbabm.LNd998w.eszJ2B0a(zKBAd);
                    if (lNd998wEszJ2B0a != null) {
                        str4 = lNd998wEszJ2B0a.eLbhX59K;
                        str = "video/dolby-vision";
                    }
                } else if (iUYRSwDm2 == 1987076931) {
                    l1vhbl.Lx1jI.eszJ2B0a(str == null, null);
                    str2 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                } else {
                    if (iUYRSwDm2 == 1635135811) {
                        l1vhbl.Lx1jI.eszJ2B0a(str == null, null);
                        str2 = "video/av01";
                    } else if (iUYRSwDm2 == 1668050025) {
                        if (byteBufferEszJ2B0a == null) {
                            byteBufferEszJ2B0a = eszJ2B0a();
                        }
                        ByteBuffer byteBuffer = byteBufferEszJ2B0a;
                        byteBuffer.position(21);
                        byteBuffer.putShort(zKBAd.mK94T());
                        byteBuffer.putShort(zKBAd.mK94T());
                        byteBufferEszJ2B0a = byteBuffer;
                    } else if (iUYRSwDm2 == 1835295606) {
                        if (byteBufferEszJ2B0a == null) {
                            byteBufferEszJ2B0a = eszJ2B0a();
                        }
                        ByteBuffer byteBuffer2 = byteBufferEszJ2B0a;
                        short sMK94T = zKBAd.mK94T();
                        short sMK94T2 = zKBAd.mK94T();
                        short sMK94T3 = zKBAd.mK94T();
                        short sMK94T4 = zKBAd.mK94T();
                        short sMK94T5 = zKBAd.mK94T();
                        short sMK94T6 = zKBAd.mK94T();
                        List list2 = listOf;
                        short sMK94T7 = zKBAd.mK94T();
                        byte[] bArr2 = bArrJAM6dcNA;
                        short sMK94T8 = zKBAd.mK94T();
                        long jFk0tr = zKBAd.fk0tr();
                        long jFk0tr2 = zKBAd.fk0tr();
                        byteBuffer2.position(1);
                        byteBuffer2.putShort(sMK94T5);
                        byteBuffer2.putShort(sMK94T6);
                        byteBuffer2.putShort(sMK94T);
                        byteBuffer2.putShort(sMK94T2);
                        byteBuffer2.putShort(sMK94T3);
                        byteBuffer2.putShort(sMK94T4);
                        byteBuffer2.putShort(sMK94T7);
                        byteBuffer2.putShort(sMK94T8);
                        byteBuffer2.putShort((short) (jFk0tr / 10000));
                        byteBuffer2.putShort((short) (jFk0tr2 / 10000));
                        byteBufferEszJ2B0a = byteBuffer2;
                        listOf = list2;
                        bArrJAM6dcNA = bArr2;
                        fRJCQt16 = fRJCQt16;
                    } else {
                        drmInitDataAXYSYCVY = drmInitDataAXYSYCVY;
                        iIntValue = iIntValue;
                        str3 = str3;
                        bArr = bArrJAM6dcNA;
                        f10 = fRJCQt16;
                        list = listOf;
                        if (iUYRSwDm2 == 1681012275) {
                            l1vhbl.Lx1jI.eszJ2B0a(str == null, null);
                            str = str3;
                        } else if (iUYRSwDm2 == 1702061171) {
                            l1vhbl.Lx1jI.eszJ2B0a(str == null, null);
                            Pair pairRjljd6i = rjljd6i(zKBAd, iIvfTYNl2);
                            String str5 = (String) pairRjljd6i.first;
                            byte[] bArr3 = (byte[]) pairRjljd6i.second;
                            listOf = bArr3 != null ? UhFXwfhx.of(bArr3) : list;
                            str = str5;
                            bArrJAM6dcNA = bArr;
                            fRJCQt16 = f10;
                        } else if (iUYRSwDm2 == 1885434736) {
                            fRJCQt16 = rJCQt16(zKBAd, iIvfTYNl2);
                            listOf = list;
                            bArrJAM6dcNA = bArr;
                            z10 = true;
                        } else {
                            if (iUYRSwDm2 == 1937126244) {
                                bArrJAM6dcNA = jAM6dcNA(zKBAd, iIvfTYNl2, iUYRSwDm);
                                listOf = list;
                            } else if (iUYRSwDm2 == 1936995172) {
                                int iJdF33N = zKBAd.jdF33N();
                                zKBAd.sVizei(3);
                                if (iJdF33N == 0) {
                                    int iJdF33N2 = zKBAd.jdF33N();
                                    if (iJdF33N2 == 0) {
                                        i18 = 0;
                                    } else if (iJdF33N2 == 1) {
                                        i18 = 1;
                                    } else if (iJdF33N2 == 2) {
                                        i18 = 2;
                                    } else if (iJdF33N2 == 3) {
                                        i18 = 3;
                                    }
                                }
                            } else if (iUYRSwDm2 == 1668246642) {
                                int iUYRSwDm3 = zKBAd.uYRSwDm();
                                if (iUYRSwDm3 == 1852009592 || iUYRSwDm3 == 1852009571) {
                                    int iD3penA3 = zKBAd.d3penA();
                                    int iD3penA4 = zKBAd.d3penA();
                                    zKBAd.sVizei(2);
                                    boolean z11 = iUYRSwDm == 19 && (zKBAd.jdF33N() & 128) != 0;
                                    iAXYSYCVY = tbabm.RFQ3AA8.aXYSYCVY(iD3penA3);
                                    i19 = z11 ? 1 : 2;
                                    iELbhX59K = tbabm.RFQ3AA8.eLbhX59K(iD3penA4);
                                } else {
                                    String strValueOf = String.valueOf(twssb0.MY3jR.eszJ2B0a(iUYRSwDm3));
                                    O5Z56VT6.rjljd6i("AtomParsers", strValueOf.length() != 0 ? "Unsupported color type: ".concat(strValueOf) : new String("Unsupported color type: "));
                                }
                            }
                            fRJCQt16 = f10;
                        }
                    }
                    iIvfTYNl += iUYRSwDm;
                    i16 = i11;
                    i17 = i12;
                    rfq3aa9 = rfq3aa8;
                    iIntValue = iIntValue;
                    str3 = str3;
                    drmInitDataAXYSYCVY = drmInitDataAXYSYCVY;
                }
                listOf = list;
                bArrJAM6dcNA = bArr;
                fRJCQt16 = f10;
                iIvfTYNl += iUYRSwDm;
                i16 = i11;
                i17 = i12;
                rfq3aa9 = rfq3aa8;
                iIntValue = iIntValue;
                str3 = str3;
                drmInitDataAXYSYCVY = drmInitDataAXYSYCVY;
            }
            str = str2;
            iIvfTYNl += iUYRSwDm;
            i16 = i11;
            i17 = i12;
            rfq3aa9 = rfq3aa8;
            iIntValue = iIntValue;
            str3 = str3;
            drmInitDataAXYSYCVY = drmInitDataAXYSYCVY;
        }
        DrmInitData drmInitData2 = drmInitDataAXYSYCVY;
        byte[] bArr4 = bArrJAM6dcNA;
        float f11 = fRJCQt16;
        List list3 = listOf;
        if (str == null) {
            return;
        }
        LzHtV.AAnYcst aAnYcstSgXstV = new LzHtV.AAnYcst().m7KrVcu(i13).pXVfQS(str).ceTXybVl(str4).supclA(iD3penA).sVizei(iD3penA2).akPTh9t(f11).dhljW(i14).oqgjooY(bArr4).oFBLnx7(i18).hOK23P5(list3).sgXstV(drmInitData2);
        int i20 = iAXYSYCVY;
        int i21 = i19;
        int i22 = iELbhX59K;
        if (i20 != -1 || i21 != -1 || i22 != -1 || byteBufferEszJ2B0a != null) {
            aAnYcstSgXstV.d3penA(new tbabm.RFQ3AA8(i20, i21, i22, byteBufferEszJ2B0a != null ? byteBufferEszJ2B0a.array() : null));
        }
        rfq3aa8.aXYSYCVY = aAnYcstSgXstV.gA0EO();
    }

    public static U080F mK94T(twssb0.MY3jR.C2272MY3jR c2272MY3jR, twssb0.MY3jR.AAnYcst aAnYcst, long j10, DrmInitData drmInitData, boolean z10, boolean z11) throws IGWlX {
        long[] jArr;
        long[] jArr2;
        twssb0.MY3jR.C2272MY3jR c2272MY3jROsx7Pl0E;
        Pair pairOZ7qYn;
        twssb0.MY3jR.C2272MY3jR c2272MY3jR2 = (twssb0.MY3jR.C2272MY3jR) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR.osx7Pl0E(1835297121));
        int iZDWsfFRp = zDWsfFRp(qLLw0g(((twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR2.dUI84(1751411826))).aXYSYCVY));
        if (iZDWsfFRp == -1) {
            return null;
        }
        XbU7b xbU7bEImdmIyv = eImdmIyv(((twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR.dUI84(1953196132))).aXYSYCVY);
        long j11 = j10 == -9223372036854775807L ? xbU7bEImdmIyv.aXYSYCVY : j10;
        long jMTWLV = mTWLV(aAnYcst.aXYSYCVY);
        long jNZaGFW = j11 != -9223372036854775807L ? YcaGN.nZaGFW(j11, 1000000L, jMTWLV) : -9223372036854775807L;
        twssb0.MY3jR.C2272MY3jR c2272MY3jR3 = (twssb0.MY3jR.C2272MY3jR) t3jmd7k.MY3jR.ivfTYNl(((twssb0.MY3jR.C2272MY3jR) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR2.osx7Pl0E(1835626086))).osx7Pl0E(1937007212));
        Pair pairUTIfLNK0 = uTIfLNK0(((twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR2.dUI84(1835296868))).aXYSYCVY);
        RFQ3AA8 rfq3aa8SMxPLer = sMxPLer(((twssb0.MY3jR.AAnYcst) t3jmd7k.MY3jR.ivfTYNl(c2272MY3jR3.dUI84(1937011556))).aXYSYCVY, xbU7bEImdmIyv.eszJ2B0a, xbU7bEImdmIyv.eLbhX59K, (String) pairUTIfLNK0.second, drmInitData, z11);
        if (z10 || (c2272MY3jROsx7Pl0E = c2272MY3jR.osx7Pl0E(1701082227)) == null || (pairOZ7qYn = oZ7qYn(c2272MY3jROsx7Pl0E)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairOZ7qYn.first;
            jArr2 = (long[]) pairOZ7qYn.second;
            jArr = jArr3;
        }
        if (rfq3aa8SMxPLer.aXYSYCVY == null) {
            return null;
        }
        return new U080F(xbU7bEImdmIyv.eszJ2B0a, iZDWsfFRp, ((Long) pairUTIfLNK0.first).longValue(), jMTWLV, jNZaGFW, rfq3aa8SMxPLer.aXYSYCVY, rfq3aa8SMxPLer.zDWsfFRp, rfq3aa8SMxPLer.eszJ2B0a, rfq3aa8SMxPLer.eLbhX59K, jArr, jArr2);
    }

    public static long mTWLV(ZKBAd zKBAd) {
        zKBAd.fIz14cTt(8);
        zKBAd.sVizei(twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm()) != 0 ? 16 : 8);
        return zKBAd.fk0tr();
    }

    public static Metadata n84TFkA9(ZKBAd zKBAd, int i10) {
        zKBAd.sVizei(12);
        while (zKBAd.ivfTYNl() < i10) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            int iUYRSwDm = zKBAd.uYRSwDm();
            if (zKBAd.uYRSwDm() == 1935766900) {
                if (iUYRSwDm < 14) {
                    return null;
                }
                zKBAd.sVizei(5);
                int iJdF33N = zKBAd.jdF33N();
                if (iJdF33N != 12 && iJdF33N != 13) {
                    return null;
                }
                float f10 = iJdF33N == 12 ? 240.0f : 120.0f;
                zKBAd.sVizei(1);
                return new Metadata(new SmtaMetadataEntry(f10, zKBAd.jdF33N()));
            }
            zKBAd.fIz14cTt(iIvfTYNl + iUYRSwDm);
        }
        return null;
    }

    public static Pair nyeBEo(twssb0.MY3jR.AAnYcst aAnYcst) {
        ZKBAd zKBAd = aAnYcst.aXYSYCVY;
        zKBAd.fIz14cTt(8);
        Metadata metadataWtGiK9b = null;
        Metadata metadataN84TFkA9 = null;
        while (zKBAd.eszJ2B0a() >= 8) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            int iUYRSwDm = zKBAd.uYRSwDm();
            int iUYRSwDm2 = zKBAd.uYRSwDm();
            if (iUYRSwDm2 == 1835365473) {
                zKBAd.fIz14cTt(iIvfTYNl);
                metadataWtGiK9b = wtGiK9b(zKBAd, iIvfTYNl + iUYRSwDm);
            } else if (iUYRSwDm2 == 1936553057) {
                zKBAd.fIz14cTt(iIvfTYNl);
                metadataN84TFkA9 = n84TFkA9(zKBAd, iIvfTYNl + iUYRSwDm);
            }
            zKBAd.fIz14cTt(iIvfTYNl + iUYRSwDm);
        }
        return Pair.create(metadataWtGiK9b, metadataN84TFkA9);
    }

    public static Pair oZ7qYn(twssb0.MY3jR.C2272MY3jR c2272MY3jR) {
        twssb0.MY3jR.AAnYcst aAnYcstDUI84 = c2272MY3jR.dUI84(1701606260);
        if (aAnYcstDUI84 == null) {
            return null;
        }
        ZKBAd zKBAd = aAnYcstDUI84.aXYSYCVY;
        zKBAd.fIz14cTt(8);
        int iELbhX59K = twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm());
        int iEgsKh = zKBAd.egsKh();
        long[] jArr = new long[iEgsKh];
        long[] jArr2 = new long[iEgsKh];
        for (int i10 = 0; i10 < iEgsKh; i10++) {
            jArr[i10] = iELbhX59K == 1 ? zKBAd.ceTXybVl() : zKBAd.fk0tr();
            jArr2[i10] = iELbhX59K == 1 ? zKBAd.sMxPLer() : zKBAd.uYRSwDm();
            if (zKBAd.mK94T() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            zKBAd.sVizei(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0171  */
    /* JADX WARN: Code duplicated, block: B:102:0x0174  */
    /* JADX WARN: Code duplicated, block: B:105:0x0183  */
    /* JADX WARN: Code duplicated, block: B:108:0x019a  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:149:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:151:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0168  */
    public static void osx7Pl0E(ZKBAd zKBAd, int i10, int i11, int i12, int i13, String str, boolean z10, DrmInitData drmInitData, RFQ3AA8 rfq3aa8, int i14) throws IGWlX {
        int iD3penA;
        int iGA0EO;
        int iUYRSwDm;
        int iEgsKh;
        String str2;
        String str3;
        int i15;
        String str4;
        String str5;
        List listOf;
        int iUYRSwDm2;
        boolean z11;
        int iUYRSwDm3;
        int iELbhX59K;
        byte[] bArr;
        boolean z12;
        int i16 = i11;
        int i17 = i12;
        DrmInitData drmInitDataAXYSYCVY = drmInitData;
        zKBAd.fIz14cTt(i16 + 16);
        if (z10) {
            iD3penA = zKBAd.d3penA();
            zKBAd.sVizei(6);
        } else {
            zKBAd.sVizei(8);
            iD3penA = 0;
        }
        if (iD3penA == 0 || iD3penA == 1) {
            int iD3penA2 = zKBAd.d3penA();
            zKBAd.sVizei(6);
            iGA0EO = zKBAd.gA0EO();
            zKBAd.fIz14cTt(zKBAd.ivfTYNl() - 4);
            iUYRSwDm = zKBAd.uYRSwDm();
            if (iD3penA == 1) {
                zKBAd.sVizei(16);
            }
            iEgsKh = iD3penA2;
        } else {
            if (iD3penA != 2) {
                return;
            }
            zKBAd.sVizei(16);
            iGA0EO = (int) Math.round(zKBAd.q1ORKN());
            iEgsKh = zKBAd.egsKh();
            zKBAd.sVizei(20);
            iUYRSwDm = 0;
        }
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iIntValue = i10;
        if (iIntValue == 1701733217) {
            Pair pairRtsRj = rtsRj(zKBAd, i16, i17);
            if (pairRtsRj != null) {
                iIntValue = ((Integer) pairRtsRj.first).intValue();
                drmInitDataAXYSYCVY = drmInitDataAXYSYCVY == null ? null : drmInitDataAXYSYCVY.aXYSYCVY(((VI3TfJlk) pairRtsRj.second).aXYSYCVY);
                rfq3aa8.eszJ2B0a[i14] = (VI3TfJlk) pairRtsRj.second;
            }
            zKBAd.fIz14cTt(iIvfTYNl);
        }
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue != 1935767394) {
                str3 = "audio/raw";
                if (iIntValue == 1819304813 || iIntValue == 1936684916) {
                    i15 = 2;
                } else if (iIntValue == 1953984371) {
                    i15 = 268435456;
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = "audio/mpeg";
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    str2 = "audio/mhm1";
                } else if (iIntValue == 1634492771) {
                    str2 = "audio/alac";
                } else if (iIntValue == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (iIntValue == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (iIntValue == 1332770163) {
                    str2 = "audio/opus";
                } else if (iIntValue == 1716281667) {
                    str2 = "audio/flac";
                } else if (iIntValue == 1835823201) {
                    str2 = "audio/true-hd";
                } else {
                    i15 = -1;
                    str3 = null;
                }
                str4 = str3;
                str5 = null;
                listOf = null;
                while (iIvfTYNl - i16 < i17) {
                    zKBAd.fIz14cTt(iIvfTYNl);
                    iUYRSwDm2 = zKBAd.uYRSwDm();
                    if (iUYRSwDm2 > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    l1vhbl.Lx1jI.eszJ2B0a(z11, "childAtomSize must be positive");
                    iUYRSwDm3 = zKBAd.uYRSwDm();
                    if (iUYRSwDm3 == 1835557187) {
                        int i18 = iUYRSwDm2 - 13;
                        byte[] bArr2 = new byte[i18];
                        zKBAd.fIz14cTt(iIvfTYNl + 13);
                        zKBAd.zPJpxWz(bArr2, 0, i18);
                        listOf = UhFXwfhx.of(bArr2);
                    } else {
                        if (iUYRSwDm3 != 1702061171 || (z10 && iUYRSwDm3 == 2002876005)) {
                            if (iUYRSwDm3 == 1702061171) {
                                iELbhX59K = iIvfTYNl;
                            } else {
                                iELbhX59K = eLbhX59K(zKBAd, 1702061171, iIvfTYNl, iUYRSwDm2);
                            }
                            if (iELbhX59K != -1) {
                                Pair pairRjljd6i = rjljd6i(zKBAd, iELbhX59K);
                                str4 = (String) pairRjljd6i.first;
                                bArr = (byte[]) pairRjljd6i.second;
                                if (bArr != null) {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        q57uv07c.MY3jR.AAnYcst aAnYcstIvfTYNl = q57uv07c.MY3jR.ivfTYNl(bArr);
                                        iGA0EO = aAnYcstIvfTYNl.eszJ2B0a;
                                        iEgsKh = aAnYcstIvfTYNl.aXYSYCVY;
                                        str5 = aAnYcstIvfTYNl.eLbhX59K;
                                    }
                                    listOf = UhFXwfhx.of(bArr);
                                }
                            }
                        } else {
                            if (iUYRSwDm3 == 1684103987) {
                                zKBAd.fIz14cTt(iIvfTYNl + 8);
                                rfq3aa8.aXYSYCVY = q57uv07c.AAnYcst.eLbhX59K(zKBAd, Integer.toString(i13), str, drmInitDataAXYSYCVY);
                            } else if (iUYRSwDm3 == 1684366131) {
                                zKBAd.fIz14cTt(iIvfTYNl + 8);
                                rfq3aa8.aXYSYCVY = q57uv07c.AAnYcst.dUI84(zKBAd, Integer.toString(i13), str, drmInitDataAXYSYCVY);
                            } else if (iUYRSwDm3 == 1684103988) {
                                zKBAd.fIz14cTt(iIvfTYNl + 8);
                                rfq3aa8.aXYSYCVY = q57uv07c.RFQ3AA8.aXYSYCVY(zKBAd, Integer.toString(i13), str, drmInitDataAXYSYCVY);
                            } else if (iUYRSwDm3 == 1684892784) {
                                if (iUYRSwDm <= 0) {
                                    StringBuilder sb2 = new StringBuilder(60);
                                    sb2.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                    sb2.append(iUYRSwDm);
                                    throw IGWlX.createForMalformedContainer(sb2.toString(), null);
                                }
                                iGA0EO = iUYRSwDm;
                                iEgsKh = 2;
                            } else if (iUYRSwDm3 == 1684305011) {
                                rfq3aa8.aXYSYCVY = new LzHtV.AAnYcst().m7KrVcu(i13).pXVfQS(str4).egsKh(iEgsKh).baBvqf(iGA0EO).sgXstV(drmInitDataAXYSYCVY).gOqrBax(str).gA0EO();
                            } else if (iUYRSwDm3 == 1682927731) {
                                int i19 = iUYRSwDm2 - 8;
                                byte[] bArr3 = eszJ2B0a;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i19);
                                zKBAd.fIz14cTt(iIvfTYNl + 8);
                                zKBAd.zPJpxWz(bArrCopyOf, bArr3.length, i19);
                                listOf = q57uv07c.YcaGN.eszJ2B0a(bArrCopyOf);
                            } else if (iUYRSwDm3 == 1684425825) {
                                byte[] bArr4 = new byte[iUYRSwDm2 - 8];
                                bArr4[0] = 102;
                                bArr4[1] = 76;
                                bArr4[2] = 97;
                                bArr4[3] = 67;
                                zKBAd.fIz14cTt(iIvfTYNl + 12);
                                zKBAd.zPJpxWz(bArr4, 4, iUYRSwDm2 - 12);
                                listOf = UhFXwfhx.of(bArr4);
                            } else if (iUYRSwDm3 == 1634492771) {
                                int i20 = iUYRSwDm2 - 12;
                                byte[] bArr5 = new byte[i20];
                                zKBAd.fIz14cTt(iIvfTYNl + 12);
                                zKBAd.zPJpxWz(bArr5, 0, i20);
                                Pair pairIvfTYNl = t3jmd7k.N1vNRFSd.ivfTYNl(bArr5);
                                int iIntValue2 = ((Integer) pairIvfTYNl.first).intValue();
                                int iIntValue3 = ((Integer) pairIvfTYNl.second).intValue();
                                listOf = UhFXwfhx.of(bArr5);
                                iGA0EO = iIntValue2;
                                iEgsKh = iIntValue3;
                            } else {
                                z12 = false;
                            }
                            z12 = false;
                        }
                        iIvfTYNl += iUYRSwDm2;
                        i16 = i11;
                        i17 = i12;
                    }
                    iIvfTYNl += iUYRSwDm2;
                    i16 = i11;
                    i17 = i12;
                }
                if (rfq3aa8.aXYSYCVY == null || str4 == null) {
                }
                rfq3aa8.aXYSYCVY = new LzHtV.AAnYcst().m7KrVcu(i13).pXVfQS(str4).ceTXybVl(str5).egsKh(iEgsKh).baBvqf(iGA0EO).kOOHmYh(i15).hOK23P5(listOf).sgXstV(drmInitDataAXYSYCVY).gOqrBax(str).gA0EO();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i15 = -1;
        str4 = str3;
        str5 = null;
        listOf = null;
        while (iIvfTYNl - i16 < i17) {
            zKBAd.fIz14cTt(iIvfTYNl);
            iUYRSwDm2 = zKBAd.uYRSwDm();
            if (iUYRSwDm2 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            l1vhbl.Lx1jI.eszJ2B0a(z11, "childAtomSize must be positive");
            iUYRSwDm3 = zKBAd.uYRSwDm();
            if (iUYRSwDm3 == 1835557187) {
                int i110 = iUYRSwDm2 - 13;
                byte[] bArr6 = new byte[i110];
                zKBAd.fIz14cTt(iIvfTYNl + 13);
                zKBAd.zPJpxWz(bArr6, 0, i110);
                listOf = UhFXwfhx.of(bArr6);
            } else {
                if (iUYRSwDm3 != 1702061171) {
                    if (iUYRSwDm3 == 1702061171) {
                        iELbhX59K = iIvfTYNl;
                    } else {
                        iELbhX59K = eLbhX59K(zKBAd, 1702061171, iIvfTYNl, iUYRSwDm2);
                    }
                    if (iELbhX59K != -1) {
                        Pair pairRjljd6i2 = rjljd6i(zKBAd, iELbhX59K);
                        str4 = (String) pairRjljd6i2.first;
                        bArr = (byte[]) pairRjljd6i2.second;
                        if (bArr != null) {
                            if ("audio/mp4a-latm".equals(str4)) {
                                q57uv07c.MY3jR.AAnYcst aAnYcstIvfTYNl2 = q57uv07c.MY3jR.ivfTYNl(bArr);
                                iGA0EO = aAnYcstIvfTYNl2.eszJ2B0a;
                                iEgsKh = aAnYcstIvfTYNl2.aXYSYCVY;
                                str5 = aAnYcstIvfTYNl2.eLbhX59K;
                            }
                            listOf = UhFXwfhx.of(bArr);
                        }
                    }
                } else {
                    if (iUYRSwDm3 == 1702061171) {
                        iELbhX59K = iIvfTYNl;
                    } else {
                        iELbhX59K = eLbhX59K(zKBAd, 1702061171, iIvfTYNl, iUYRSwDm2);
                    }
                    if (iELbhX59K != -1) {
                        Pair pairRjljd6i3 = rjljd6i(zKBAd, iELbhX59K);
                        str4 = (String) pairRjljd6i3.first;
                        bArr = (byte[]) pairRjljd6i3.second;
                        if (bArr != null) {
                            if ("audio/mp4a-latm".equals(str4)) {
                                q57uv07c.MY3jR.AAnYcst aAnYcstIvfTYNl3 = q57uv07c.MY3jR.ivfTYNl(bArr);
                                iGA0EO = aAnYcstIvfTYNl3.eszJ2B0a;
                                iEgsKh = aAnYcstIvfTYNl3.aXYSYCVY;
                                str5 = aAnYcstIvfTYNl3.eLbhX59K;
                            }
                            listOf = UhFXwfhx.of(bArr);
                        }
                    }
                }
                iIvfTYNl += iUYRSwDm2;
                i16 = i11;
                i17 = i12;
            }
            iIvfTYNl += iUYRSwDm2;
            i16 = i11;
            i17 = i12;
        }
        if (rfq3aa8.aXYSYCVY == null) {
        }
    }

    public static VI3TfJlk oyaOvpOs(ZKBAd zKBAd, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            zKBAd.fIz14cTt(i14);
            int iUYRSwDm = zKBAd.uYRSwDm();
            if (zKBAd.uYRSwDm() == 1952804451) {
                int iELbhX59K = twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm());
                zKBAd.sVizei(1);
                if (iELbhX59K == 0) {
                    zKBAd.sVizei(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int iJdF33N = zKBAd.jdF33N();
                    i12 = iJdF33N & 15;
                    i13 = (iJdF33N & 240) >> 4;
                }
                boolean z10 = zKBAd.jdF33N() == 1;
                int iJdF33N2 = zKBAd.jdF33N();
                byte[] bArr2 = new byte[16];
                zKBAd.zPJpxWz(bArr2, 0, 16);
                if (z10 && iJdF33N2 == 0) {
                    int iJdF33N3 = zKBAd.jdF33N();
                    bArr = new byte[iJdF33N3];
                    zKBAd.zPJpxWz(bArr, 0, iJdF33N3);
                }
                return new VI3TfJlk(z10, str, iJdF33N2, bArr2, i13, i12, bArr);
            }
            i14 += iUYRSwDm;
        }
    }

    public static Metadata q1ORKN(ZKBAd zKBAd, int i10) {
        zKBAd.sVizei(8);
        ArrayList arrayList = new ArrayList();
        while (zKBAd.ivfTYNl() < i10) {
            Metadata.Entry entryELbhX59K = GU39Hcg.eLbhX59K(zKBAd);
            if (entryELbhX59K != null) {
                arrayList.add(entryELbhX59K);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static int qLLw0g(ZKBAd zKBAd) {
        zKBAd.fIz14cTt(16);
        return zKBAd.uYRSwDm();
    }

    public static float rJCQt16(ZKBAd zKBAd, int i10) {
        zKBAd.fIz14cTt(i10 + 8);
        return zKBAd.egsKh() / zKBAd.egsKh();
    }

    public static Pair rjljd6i(ZKBAd zKBAd, int i10) {
        zKBAd.fIz14cTt(i10 + 12);
        zKBAd.sVizei(1);
        zPJpxWz(zKBAd);
        zKBAd.sVizei(2);
        int iJdF33N = zKBAd.jdF33N();
        if ((iJdF33N & 128) != 0) {
            zKBAd.sVizei(2);
        }
        if ((iJdF33N & 64) != 0) {
            zKBAd.sVizei(zKBAd.d3penA());
        }
        if ((iJdF33N & 32) != 0) {
            zKBAd.sVizei(2);
        }
        zKBAd.sVizei(1);
        zPJpxWz(zKBAd);
        String strOsx7Pl0E = XR9Xco.osx7Pl0E(zKBAd.jdF33N());
        if ("audio/mpeg".equals(strOsx7Pl0E) || "audio/vnd.dts".equals(strOsx7Pl0E) || "audio/vnd.dts.hd".equals(strOsx7Pl0E)) {
            return Pair.create(strOsx7Pl0E, null);
        }
        zKBAd.sVizei(12);
        zKBAd.sVizei(1);
        int iZPJpxWz = zPJpxWz(zKBAd);
        byte[] bArr = new byte[iZPJpxWz];
        zKBAd.zPJpxWz(bArr, 0, iZPJpxWz);
        return Pair.create(strOsx7Pl0E, bArr);
    }

    public static Pair rtsRj(ZKBAd zKBAd, int i10, int i11) throws IGWlX {
        Pair pairDUI84;
        int iIvfTYNl = zKBAd.ivfTYNl();
        while (iIvfTYNl - i10 < i11) {
            zKBAd.fIz14cTt(iIvfTYNl);
            int iUYRSwDm = zKBAd.uYRSwDm();
            l1vhbl.Lx1jI.eszJ2B0a(iUYRSwDm > 0, "childAtomSize must be positive");
            if (zKBAd.uYRSwDm() == 1936289382 && (pairDUI84 = dUI84(zKBAd, iIvfTYNl, iUYRSwDm)) != null) {
                return pairDUI84;
            }
            iIvfTYNl += iUYRSwDm;
        }
        return null;
    }

    public static RFQ3AA8 sMxPLer(ZKBAd zKBAd, int i10, int i11, String str, DrmInitData drmInitData, boolean z10) throws IGWlX {
        zKBAd.fIz14cTt(12);
        int iUYRSwDm = zKBAd.uYRSwDm();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(iUYRSwDm);
        int i12 = 0;
        while (i12 < iUYRSwDm) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            int iUYRSwDm2 = zKBAd.uYRSwDm();
            l1vhbl.Lx1jI.eszJ2B0a(iUYRSwDm2 > 0, "childAtomSize must be positive");
            int iUYRSwDm3 = zKBAd.uYRSwDm();
            if (iUYRSwDm3 == 1635148593 || iUYRSwDm3 == 1635148595 || iUYRSwDm3 == 1701733238 || iUYRSwDm3 == 1831958048 || iUYRSwDm3 == 1836070006 || iUYRSwDm3 == 1752589105 || iUYRSwDm3 == 1751479857 || iUYRSwDm3 == 1932670515 || iUYRSwDm3 == 1211250227 || iUYRSwDm3 == 1987063864 || iUYRSwDm3 == 1987063865 || iUYRSwDm3 == 1635135537 || iUYRSwDm3 == 1685479798 || iUYRSwDm3 == 1685479729 || iUYRSwDm3 == 1685481573 || iUYRSwDm3 == 1685481521) {
                RFQ3AA8 rfq3aa9 = rfq3aa8;
                int i13 = i12;
                jdF33N(zKBAd, iUYRSwDm3, iIvfTYNl, iUYRSwDm2, i10, i11, drmInitData, rfq3aa9, i13);
                rfq3aa8 = rfq3aa9;
                i12 = i13;
            } else if (iUYRSwDm3 == 1836069985 || iUYRSwDm3 == 1701733217 || iUYRSwDm3 == 1633889587 || iUYRSwDm3 == 1700998451 || iUYRSwDm3 == 1633889588 || iUYRSwDm3 == 1835823201 || iUYRSwDm3 == 1685353315 || iUYRSwDm3 == 1685353317 || iUYRSwDm3 == 1685353320 || iUYRSwDm3 == 1685353324 || iUYRSwDm3 == 1685353336 || iUYRSwDm3 == 1935764850 || iUYRSwDm3 == 1935767394 || iUYRSwDm3 == 1819304813 || iUYRSwDm3 == 1936684916 || iUYRSwDm3 == 1953984371 || iUYRSwDm3 == 778924082 || iUYRSwDm3 == 778924083 || iUYRSwDm3 == 1835557169 || iUYRSwDm3 == 1835560241 || iUYRSwDm3 == 1634492771 || iUYRSwDm3 == 1634492791 || iUYRSwDm3 == 1970037111 || iUYRSwDm3 == 1332770163 || iUYRSwDm3 == 1716281667) {
                RFQ3AA8 rfq3aa10 = rfq3aa8;
                osx7Pl0E(zKBAd, iUYRSwDm3, iIvfTYNl, iUYRSwDm2, i10, str, z10, drmInitData, rfq3aa10, i12);
                rfq3aa8 = rfq3aa10;
            } else if (iUYRSwDm3 == 1414810956 || iUYRSwDm3 == 1954034535 || iUYRSwDm3 == 2004251764 || iUYRSwDm3 == 1937010800 || iUYRSwDm3 == 1664495672) {
                c1pvtY(zKBAd, iUYRSwDm3, iIvfTYNl, iUYRSwDm2, i10, str, rfq3aa8);
            } else if (iUYRSwDm3 == 1835365492) {
                yxejkub(zKBAd, iUYRSwDm3, iIvfTYNl, i10, rfq3aa8);
            } else if (iUYRSwDm3 == 1667329389) {
                rfq3aa8.aXYSYCVY = new LzHtV.AAnYcst().m7KrVcu(i10).pXVfQS("application/x-camera-motion").gA0EO();
            }
            zKBAd.fIz14cTt(iIvfTYNl + iUYRSwDm2);
            i12++;
        }
        return rfq3aa8;
    }

    public static Pair uTIfLNK0(ZKBAd zKBAd) {
        zKBAd.fIz14cTt(8);
        int iELbhX59K = twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm());
        zKBAd.sVizei(iELbhX59K == 0 ? 8 : 16);
        long jFk0tr = zKBAd.fk0tr();
        zKBAd.sVizei(iELbhX59K == 0 ? 4 : 8);
        int iD3penA = zKBAd.d3penA();
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append((char) (((iD3penA >> 10) & 31) + 96));
        sb2.append((char) (((iD3penA >> 5) & 31) + 96));
        sb2.append((char) ((iD3penA & 31) + 96));
        return Pair.create(Long.valueOf(jFk0tr), sb2.toString());
    }

    public static Metadata uYRSwDm(twssb0.MY3jR.C2272MY3jR c2272MY3jR) {
        twssb0.MY3jR.AAnYcst aAnYcstDUI84 = c2272MY3jR.dUI84(1751411826);
        twssb0.MY3jR.AAnYcst aAnYcstDUI85 = c2272MY3jR.dUI84(1801812339);
        twssb0.MY3jR.AAnYcst aAnYcstDUI86 = c2272MY3jR.dUI84(1768715124);
        if (aAnYcstDUI84 == null || aAnYcstDUI85 == null || aAnYcstDUI86 == null || qLLw0g(aAnYcstDUI84.aXYSYCVY) != 1835299937) {
            return null;
        }
        ZKBAd zKBAd = aAnYcstDUI85.aXYSYCVY;
        zKBAd.fIz14cTt(12);
        int iUYRSwDm = zKBAd.uYRSwDm();
        String[] strArr = new String[iUYRSwDm];
        for (int i10 = 0; i10 < iUYRSwDm; i10++) {
            int iUYRSwDm2 = zKBAd.uYRSwDm();
            zKBAd.sVizei(4);
            strArr[i10] = zKBAd.eTQUrp(iUYRSwDm2 - 8);
        }
        ZKBAd zKBAd2 = aAnYcstDUI86.aXYSYCVY;
        zKBAd2.fIz14cTt(8);
        ArrayList arrayList = new ArrayList();
        while (zKBAd2.eszJ2B0a() > 8) {
            int iIvfTYNl = zKBAd2.ivfTYNl();
            int iUYRSwDm3 = zKBAd2.uYRSwDm();
            int iUYRSwDm4 = zKBAd2.uYRSwDm() - 1;
            if (iUYRSwDm4 < 0 || iUYRSwDm4 >= iUYRSwDm) {
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Skipped metadata with unknown key index: ");
                sb2.append(iUYRSwDm4);
                O5Z56VT6.rjljd6i("AtomParsers", sb2.toString());
            } else {
                MdtaMetadataEntry mdtaMetadataEntryOsx7Pl0E = GU39Hcg.osx7Pl0E(zKBAd2, iIvfTYNl + iUYRSwDm3, strArr[iUYRSwDm4]);
                if (mdtaMetadataEntryOsx7Pl0E != null) {
                    arrayList.add(mdtaMetadataEntryOsx7Pl0E);
                }
            }
            zKBAd2.fIz14cTt(iIvfTYNl + iUYRSwDm3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Metadata wtGiK9b(ZKBAd zKBAd, int i10) {
        zKBAd.sVizei(8);
        ivfTYNl(zKBAd);
        while (zKBAd.ivfTYNl() < i10) {
            int iIvfTYNl = zKBAd.ivfTYNl();
            int iUYRSwDm = zKBAd.uYRSwDm();
            if (zKBAd.uYRSwDm() == 1768715124) {
                zKBAd.fIz14cTt(iIvfTYNl);
                return q1ORKN(zKBAd, iIvfTYNl + iUYRSwDm);
            }
            zKBAd.fIz14cTt(iIvfTYNl + iUYRSwDm);
        }
        return null;
    }

    public static void yxejkub(ZKBAd zKBAd, int i10, int i11, int i12, RFQ3AA8 rfq3aa8) {
        zKBAd.fIz14cTt(i11 + 16);
        if (i10 == 1835365492) {
            zKBAd.c1pvtY();
            String strC1pvtY = zKBAd.c1pvtY();
            if (strC1pvtY != null) {
                rfq3aa8.aXYSYCVY = new LzHtV.AAnYcst().m7KrVcu(i12).pXVfQS(strC1pvtY).gA0EO();
            }
        }
    }

    public static int zDWsfFRp(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    public static int zPJpxWz(ZKBAd zKBAd) {
        int iJdF33N = zKBAd.jdF33N();
        int i10 = iJdF33N & 127;
        while ((iJdF33N & 128) == 128) {
            iJdF33N = zKBAd.jdF33N();
            i10 = (i10 << 7) | (iJdF33N & 127);
        }
        return i10;
    }
}
