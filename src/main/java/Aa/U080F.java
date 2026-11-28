package Aa;

import com.paytm.network.utils.RedirectTrail;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class U080F {
    public static final Ia.Gyx10a aXYSYCVY;
    public static final p269io.netty.util.GU39Hcg dUI84;
    public static final int eLbhX59K;
    public static final p269io.netty.util.internal.logging.LNd998w eszJ2B0a;
    public static final int ivfTYNl;
    public static final VVpVRy osx7Pl0E;
    public static final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements p269io.netty.util.GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends CWlPQz9u {
        public static final p269io.netty.util.internal.Bv3FS nhkrxQ = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());
        public final io.netty.util.AXWzg4r.N1vNRFSd kEFka3;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
            @Override // io.netty.util.internal.Bv3FS.AAnYcst
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public LNd998w eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
                return new LNd998w(mY3jR, null);
            }
        }

        public /* synthetic */ LNd998w(io.netty.util.internal.Bv3FS.MY3jR mY3jR, MY3jR mY3jR2) {
            this(mY3jR);
        }

        public static LNd998w g6RGH0() {
            LNd998w lNd998w = (LNd998w) nhkrxQ.eszJ2B0a();
            lNd998w.rxiMtKDl();
            return lNd998w;
        }

        @Override // Aa.CWlPQz9u, Aa.N1vNRFSd
        public void tV9jQB5() {
            if (capacity() > U080F.zDWsfFRp) {
                super.tV9jQB5();
            } else {
                u4hrVG5i();
                this.kEFka3.eszJ2B0a(this);
            }
        }

        public LNd998w(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
            super(YcaGN.ivfTYNl, 256, IntCompanionObject.MAX_VALUE);
            this.kEFka3 = (io.netty.util.AXWzg4r.N1vNRFSd) mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Ia.Gyx10a {
        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public byte[] ivfTYNl() {
            return p269io.netty.util.internal.U080F.qLLw0g(RedirectTrail.MAX_SERIALIZED_LEN);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ECK8f {
        public static final p269io.netty.util.internal.Bv3FS gzG2nSGx = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());
        public final io.netty.util.AXWzg4r.N1vNRFSd nhkrxQ;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
            @Override // io.netty.util.internal.Bv3FS.AAnYcst
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public N1vNRFSd eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
                return new N1vNRFSd(mY3jR, null);
            }
        }

        public /* synthetic */ N1vNRFSd(io.netty.util.internal.Bv3FS.MY3jR mY3jR, MY3jR mY3jR2) {
            this(mY3jR);
        }

        public static N1vNRFSd e0iijGfH() {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) gzG2nSGx.eszJ2B0a();
            n1vNRFSd.rxiMtKDl();
            return n1vNRFSd;
        }

        @Override // Aa.CWlPQz9u, Aa.N1vNRFSd
        public void tV9jQB5() {
            if (capacity() > U080F.zDWsfFRp) {
                super.tV9jQB5();
            } else {
                u4hrVG5i();
                this.nhkrxQ.eszJ2B0a(this);
            }
        }

        public N1vNRFSd(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
            super(YcaGN.ivfTYNl, 256, IntCompanionObject.MAX_VALUE);
            this.nhkrxQ = (io.netty.util.AXWzg4r.N1vNRFSd) mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final char[] eszJ2B0a = new char[256];
        public static final char[] aXYSYCVY = new char[RedirectTrail.MAX_SERIALIZED_LEN];
        public static final String[] eLbhX59K = new String[16];
        public static final String[] zDWsfFRp = new String[4096];
        public static final String[] ivfTYNl = new String[256];
        public static final String[] osx7Pl0E = new String[16];

        static {
            char[] charArray = "0123456789abcdef".toCharArray();
            int i10 = 0;
            for (int i11 = 0; i11 < 256; i11++) {
                char[] cArr = aXYSYCVY;
                int i12 = i11 << 1;
                cArr[i12] = charArray[(i11 >>> 4) & 15];
                cArr[i12 + 1] = charArray[i11 & 15];
            }
            int i13 = 0;
            while (true) {
                String[] strArr = eLbhX59K;
                if (i13 >= strArr.length) {
                    break;
                }
                int length = strArr.length - i13;
                StringBuilder sb2 = new StringBuilder(length * 3);
                for (int i14 = 0; i14 < length; i14++) {
                    sb2.append("   ");
                }
                eLbhX59K[i13] = sb2.toString();
                i13++;
            }
            int i15 = 0;
            while (true) {
                String[] strArr2 = zDWsfFRp;
                if (i15 >= strArr2.length) {
                    break;
                }
                StringBuilder sb3 = new StringBuilder(12);
                sb3.append(p269io.netty.util.internal.H8UuVVi.eszJ2B0a);
                sb3.append(Long.toHexString((((long) (i15 << 4)) & 4294967295L) | 4294967296L));
                sb3.setCharAt(sb3.length() - 9, '|');
                sb3.append('|');
                strArr2[i15] = sb3.toString();
                i15++;
            }
            int i16 = 0;
            while (true) {
                String[] strArr3 = ivfTYNl;
                if (i16 >= strArr3.length) {
                    break;
                }
                strArr3[i16] = ' ' + p269io.netty.util.internal.H8UuVVi.eszJ2B0a(i16);
                i16++;
            }
            int i17 = 0;
            while (true) {
                String[] strArr4 = osx7Pl0E;
                if (i17 >= strArr4.length) {
                    break;
                }
                int length2 = strArr4.length - i17;
                StringBuilder sb4 = new StringBuilder(length2);
                for (int i18 = 0; i18 < length2; i18++) {
                    sb4.append(' ');
                }
                osx7Pl0E[i17] = sb4.toString();
                i17++;
            }
            while (true) {
                char[] cArr2 = eszJ2B0a;
                if (i10 >= cArr2.length) {
                    return;
                }
                if (i10 <= 31 || i10 >= 127) {
                    cArr2[i10] = '.';
                } else {
                    cArr2[i10] = (char) i10;
                }
                i10++;
            }
        }

        public static String aXYSYCVY(byte[] bArr, int i10, int i11) {
            p269io.netty.util.internal.VVpVRy.oZ7qYn(i11, "length");
            if (i11 == 0) {
                return "";
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11 << 1];
            int i13 = 0;
            while (i10 < i12) {
                System.arraycopy(aXYSYCVY, (bArr[i10] & UByte.MAX_VALUE) << 1, cArr, i13, 2);
                i10++;
                i13 += 2;
            }
            return new String(cArr);
        }
    }

    static {
        VVpVRy gU39Hcg;
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(U080F.class);
        eszJ2B0a = lNd998wAXYSYCVY;
        aXYSYCVY = new MY3jR();
        ivfTYNl = (int) p269io.netty.util.HicDZW.eszJ2B0a(p269io.netty.util.HicDZW.zDWsfFRp).maxBytesPerChar();
        String strELbhX59K = p269io.netty.util.internal.LksRT6.eLbhX59K("io.netty.allocator.type", p269io.netty.util.internal.U080F.yiLiUsMh() ? "unpooled" : "pooled");
        if ("unpooled".equals(strELbhX59K)) {
            gU39Hcg = YcaGN.ivfTYNl;
            lNd998wAXYSYCVY.debug("-Dio.netty.allocator.type: {}", strELbhX59K);
        } else if ("pooled".equals(strELbhX59K)) {
            gU39Hcg = ItX6BnZf.mK94T;
            lNd998wAXYSYCVY.debug("-Dio.netty.allocator.type: {}", strELbhX59K);
        } else if ("adaptive".equals(strELbhX59K)) {
            gU39Hcg = new GU39Hcg();
            lNd998wAXYSYCVY.debug("-Dio.netty.allocator.type: {}", strELbhX59K);
        } else {
            gU39Hcg = ItX6BnZf.mK94T;
            lNd998wAXYSYCVY.debug("-Dio.netty.allocator.type: pooled (unknown: {})", strELbhX59K);
        }
        osx7Pl0E = gU39Hcg;
        int iIvfTYNl = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.threadLocalDirectBufferSize", 0);
        zDWsfFRp = iIvfTYNl;
        lNd998wAXYSYCVY.debug("-Dio.netty.threadLocalDirectBufferSize: {}", Integer.valueOf(iIvfTYNl));
        int iIvfTYNl2 = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.maxThreadLocalCharBufferSize", p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        eLbhX59K = iIvfTYNl2;
        lNd998wAXYSYCVY.debug("-Dio.netty.maxThreadLocalCharBufferSize: {}", Integer.valueOf(iIvfTYNl2));
        dUI84 = new AAnYcst();
    }

    public static int aXYSYCVY(Bv3FS bv3FS, Bv3FS bv3FS2) {
        long jZDWsfFRp;
        if (bv3FS == bv3FS2) {
            return 0;
        }
        int i10 = bv3FS.readableBytes();
        int i11 = bv3FS2.readableBytes();
        int iMin = Math.min(i10, i11);
        int i12 = iMin >>> 2;
        int i13 = iMin & 3;
        int i14 = bv3FS.readerIndex();
        int i15 = bv3FS2.readerIndex();
        if (i12 > 0) {
            boolean z10 = bv3FS.order() == ByteOrder.BIG_ENDIAN;
            int i16 = i12 << 2;
            if (bv3FS.order() == bv3FS2.order()) {
                jZDWsfFRp = z10 ? eLbhX59K(bv3FS, bv3FS2, i14, i15, i16) : osx7Pl0E(bv3FS, bv3FS2, i14, i15, i16);
            } else {
                jZDWsfFRp = z10 ? zDWsfFRp(bv3FS, bv3FS2, i14, i15, i16) : ivfTYNl(bv3FS, bv3FS2, i14, i15, i16);
            }
            if (jZDWsfFRp != 0) {
                return (int) Math.min(2147483647L, Math.max(-2147483648L, jZDWsfFRp));
            }
            i14 += i16;
            i15 += i16;
        }
        int i17 = i13 + i14;
        while (i14 < i17) {
            int unsignedByte = bv3FS.getUnsignedByte(i14) - bv3FS2.getUnsignedByte(i15);
            if (unsignedByte != 0) {
                return unsignedByte;
            }
            i14++;
            i15++;
        }
        return i10 - i11;
    }

    public static void bsO5Vo(Aa.MY3jR mY3jR, int i10, p269io.netty.util.RFQ3AA8 rfq3aa8, int i11, int i12) {
        int iOsx7Pl0E = rfq3aa8.osx7Pl0E() + i11;
        int i13 = i12 - i11;
        if (p269io.netty.util.internal.U080F.sVizei()) {
            if (mY3jR.hasArray()) {
                p269io.netty.util.internal.U080F.rJCQt16(rfq3aa8.eszJ2B0a(), iOsx7Pl0E, mY3jR.array(), mY3jR.arrayOffset() + i10, i13);
                return;
            } else if (mY3jR.hasMemoryAddress()) {
                p269io.netty.util.internal.U080F.mTWLV(rfq3aa8.eszJ2B0a(), iOsx7Pl0E, mY3jR.memoryAddress() + ((long) i10), i13);
                return;
            }
        }
        if (mY3jR.hasArray()) {
            System.arraycopy(rfq3aa8.eszJ2B0a(), iOsx7Pl0E, mY3jR.array(), mY3jR.arrayOffset() + i10, i13);
        } else {
            mY3jR.setBytes(i10, rfq3aa8.eszJ2B0a(), iOsx7Pl0E, i13);
        }
    }

    public static String dUI84(Bv3FS bv3FS, int i10, int i11, Charset charset) {
        byte[] bArrRJCQt16;
        int iArrayOffset;
        if (i11 == 0) {
            return "";
        }
        if (bv3FS.hasArray()) {
            bArrRJCQt16 = bv3FS.array();
            iArrayOffset = bv3FS.arrayOffset() + i10;
        } else {
            bArrRJCQt16 = rJCQt16(i11);
            bv3FS.getBytes(i10, bArrRJCQt16, 0, i11);
            iArrayOffset = 0;
        }
        return p269io.netty.util.HicDZW.osx7Pl0E.equals(charset) ? new String(bArrRJCQt16, 0, iArrayOffset, i11) : new String(bArrRJCQt16, iArrayOffset, i11, charset);
    }

    public static long eLbhX59K(Bv3FS bv3FS, Bv3FS bv3FS2, int i10, int i11, int i12) {
        int i13 = i12 + i10;
        while (i10 < i13) {
            long unsignedInt = bv3FS.getUnsignedInt(i10) - bv3FS2.getUnsignedInt(i11);
            if (unsignedInt != 0) {
                return unsignedInt;
            }
            i10 += 4;
            i11 += 4;
        }
        return 0L;
    }

    public static long ivfTYNl(Bv3FS bv3FS, Bv3FS bv3FS2, int i10, int i11, int i12) {
        int i13 = i12 + i10;
        while (i10 < i13) {
            long jJAM6dcNA = jAM6dcNA(bv3FS.getUnsignedIntLE(i10)) - bv3FS2.getUnsignedInt(i11);
            if (jJAM6dcNA != 0) {
                return jJAM6dcNA;
            }
            i10 += 4;
            i11 += 4;
        }
        return 0L;
    }

    public static long jAM6dcNA(long j10) {
        return Long.reverseBytes(j10) >>> 32;
    }

    public static Bv3FS mTWLV() {
        if (zDWsfFRp <= 0) {
            return null;
        }
        return p269io.netty.util.internal.U080F.sVizei() ? N1vNRFSd.e0iijGfH() : LNd998w.g6RGH0();
    }

    public static int n84TFkA9(Aa.MY3jR mY3jR, int i10, CharSequence charSequence, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            mY3jR.baBvqf(i10, p269io.netty.util.RFQ3AA8.rjljd6i(charSequence.charAt(i12)));
            i12++;
            i10++;
        }
        return i11;
    }

    public static boolean oZ7qYn(Bv3FS bv3FS, int i10, Bv3FS bv3FS2, int i11, int i12) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS, p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A);
        p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS2, "b");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "aStartIndex");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i11, "bStartIndex");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i12, "length");
        if (bv3FS.writerIndex() - i12 < i10 || bv3FS2.writerIndex() - i12 < i11) {
            return false;
        }
        int i13 = i12 >>> 3;
        if (bv3FS.order() == bv3FS2.order()) {
            while (i13 > 0) {
                if (bv3FS.getLong(i10) != bv3FS2.getLong(i11)) {
                    return false;
                }
                i10 += 8;
                i11 += 8;
                i13--;
            }
        } else {
            while (i13 > 0) {
                if (bv3FS.getLong(i10) != uTIfLNK0(bv3FS2.getLong(i11))) {
                    return false;
                }
                i10 += 8;
                i11 += 8;
                i13--;
            }
        }
        for (int i14 = i12 & 7; i14 > 0; i14--) {
            if (bv3FS.getByte(i10) != bv3FS2.getByte(i11)) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static long osx7Pl0E(Bv3FS bv3FS, Bv3FS bv3FS2, int i10, int i11, int i12) {
        int i13 = i12 + i10;
        while (i10 < i13) {
            long jJAM6dcNA = jAM6dcNA(bv3FS.getUnsignedIntLE(i10)) - jAM6dcNA(bv3FS2.getUnsignedIntLE(i11));
            if (jJAM6dcNA != 0) {
                return jJAM6dcNA;
            }
            i10 += 4;
            i11 += 4;
        }
        return 0L;
    }

    public static int oyaOvpOs(Bv3FS bv3FS, CharSequence charSequence) {
        while (true) {
            if (bv3FS instanceof B7egvu) {
                bv3FS = bv3FS.unwrap();
            } else {
                if (bv3FS instanceof Aa.MY3jR) {
                    int length = charSequence.length();
                    Aa.MY3jR mY3jR = (Aa.MY3jR) bv3FS;
                    mY3jR.nZaGFW(length);
                    if (charSequence instanceof p269io.netty.util.RFQ3AA8) {
                        bsO5Vo(mY3jR, mY3jR.vo5p9AUA, (p269io.netty.util.RFQ3AA8) charSequence, 0, length);
                    } else {
                        rtsRj(mY3jR, mY3jR.vo5p9AUA, charSequence, length);
                    }
                    mY3jR.vo5p9AUA += length;
                    return length;
                }
                if (!(bv3FS instanceof DrXCNOo9)) {
                    byte[] bytes = charSequence.toString().getBytes(p269io.netty.util.HicDZW.osx7Pl0E);
                    bv3FS.writeBytes(bytes);
                    return bytes.length;
                }
                bv3FS = bv3FS.unwrap();
            }
        }
    }

    public static int q1ORKN(int i10) {
        return Integer.reverseBytes(i10);
    }

    public static String qLLw0g(byte[] bArr, int i10, int i11) {
        return RFQ3AA8.aXYSYCVY(bArr, i10, i11);
    }

    public static byte[] rJCQt16(int i10) {
        return (i10 > 1024 || !(Thread.currentThread() instanceof Ia.O5Z56VT6)) ? p269io.netty.util.internal.U080F.qLLw0g(i10) : (byte[]) aXYSYCVY.aXYSYCVY();
    }

    public static boolean rjljd6i(Bv3FS bv3FS, Bv3FS bv3FS2) {
        if (bv3FS == bv3FS2) {
            return true;
        }
        int i10 = bv3FS.readableBytes();
        if (i10 != bv3FS2.readableBytes()) {
            return false;
        }
        return oZ7qYn(bv3FS, bv3FS.readerIndex(), bv3FS2, bv3FS2.readerIndex(), i10);
    }

    public static int rtsRj(Aa.MY3jR mY3jR, int i10, CharSequence charSequence, int i11) {
        if (charSequence instanceof p269io.netty.util.RFQ3AA8) {
            bsO5Vo(mY3jR, i10, (p269io.netty.util.RFQ3AA8) charSequence, 0, i11);
            return i11;
        }
        n84TFkA9(mY3jR, i10, charSequence, i11);
        return i11;
    }

    public static long uTIfLNK0(long j10) {
        return Long.reverseBytes(j10);
    }

    public static int uYRSwDm(int i10) {
        int i11 = ((i10 >>> 16) & 255) | ((i10 << 16) & 16711680) | (65280 & i10);
        return (8388608 & i11) != 0 ? i11 | p497q7.SFMiYa.QR_KEY_BLACK : i11;
    }

    public static short yxejkub(short s10) {
        return Short.reverseBytes(s10);
    }

    public static long zDWsfFRp(Bv3FS bv3FS, Bv3FS bv3FS2, int i10, int i11, int i12) {
        int i13 = i12 + i10;
        while (i10 < i13) {
            long unsignedInt = bv3FS.getUnsignedInt(i10) - jAM6dcNA(bv3FS2.getUnsignedIntLE(i11));
            if (unsignedInt != 0) {
                return unsignedInt;
            }
            i10 += 4;
            i11 += 4;
        }
        return 0L;
    }

    public static int zPJpxWz(Bv3FS bv3FS) {
        int iQ1ORKN;
        int i10 = bv3FS.readableBytes();
        int i11 = i10 >>> 2;
        int i12 = i10 & 3;
        int i13 = bv3FS.readerIndex();
        if (bv3FS.order() == ByteOrder.BIG_ENDIAN) {
            iQ1ORKN = 1;
            while (i11 > 0) {
                iQ1ORKN = (iQ1ORKN * 31) + bv3FS.getInt(i13);
                i13 += 4;
                i11--;
            }
        } else {
            iQ1ORKN = 1;
            while (i11 > 0) {
                iQ1ORKN = (iQ1ORKN * 31) + q1ORKN(bv3FS.getInt(i13));
                i13 += 4;
                i11--;
            }
        }
        while (i12 > 0) {
            iQ1ORKN = (iQ1ORKN * 31) + bv3FS.getByte(i13);
            i12--;
            i13++;
        }
        if (iQ1ORKN == 0) {
            return 1;
        }
        return iQ1ORKN;
    }
}
