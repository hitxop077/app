package q57uv07c;

import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.paytm.network.utils.RedirectTrail;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QChIE25g {
    public static final int[] eszJ2B0a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] aXYSYCVY = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] eLbhX59K = {64, 112, 128, 192, 224, 256, 384, 448, ConstantsKt.MINIMUM_BLOCK_SIZE, 640, 768, 896, RedirectTrail.MAX_SERIALIZED_LEN, 1152, 1280, 1536, 1920, EmiUtil.EMI_PLAN_REQUEST_CODE, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static t3jmd7k.GMtmhHQ aXYSYCVY(byte[] bArr) {
        if (bArr[0] == 127) {
            return new t3jmd7k.GMtmhHQ(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (eLbhX59K(bArrCopyOf)) {
            for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                byte b10 = bArrCopyOf[i10];
                int i11 = i10 + 1;
                bArrCopyOf[i10] = bArrCopyOf[i11];
                bArrCopyOf[i11] = b10;
            }
        }
        t3jmd7k.GMtmhHQ gMtmhHQ = new t3jmd7k.GMtmhHQ(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            t3jmd7k.GMtmhHQ gMtmhHQ2 = new t3jmd7k.GMtmhHQ(bArrCopyOf);
            while (gMtmhHQ2.aXYSYCVY() >= 16) {
                gMtmhHQ2.jAM6dcNA(2);
                gMtmhHQ.osx7Pl0E(gMtmhHQ2.oZ7qYn(14), 14);
            }
        }
        gMtmhHQ.uYRSwDm(bArrCopyOf);
        return gMtmhHQ;
    }

    public static LzHtV dUI84(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        t3jmd7k.GMtmhHQ gMtmhHQAXYSYCVY = aXYSYCVY(bArr);
        gMtmhHQAXYSYCVY.jAM6dcNA(60);
        int i10 = eszJ2B0a[gMtmhHQAXYSYCVY.oZ7qYn(6)];
        int i11 = aXYSYCVY[gMtmhHQAXYSYCVY.oZ7qYn(4)];
        int iOZ7qYn = gMtmhHQAXYSYCVY.oZ7qYn(5);
        int[] iArr = eLbhX59K;
        int i12 = iOZ7qYn >= iArr.length ? -1 : (iArr[iOZ7qYn] * 1000) / 2;
        gMtmhHQAXYSYCVY.jAM6dcNA(10);
        return new LzHtV.AAnYcst().rrOpSI(str).pXVfQS("audio/vnd.dts").z3luKc(i12).egsKh(i10 + (gMtmhHQAXYSYCVY.oZ7qYn(2) > 0 ? 1 : 0)).baBvqf(i11).sgXstV(drmInitData).gOqrBax(str2).gA0EO();
    }

    public static boolean eLbhX59K(byte[] bArr) {
        byte b10 = bArr[0];
        return b10 == -2 || b10 == -1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int eszJ2B0a(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        int i12;
        byte b11;
        boolean z10 = false;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i12 = ((bArr[7] & 3) << 12) | ((bArr[6] & UByte.MAX_VALUE) << 4);
                b11 = bArr[9];
            } else if (b12 != 31) {
                i10 = ((bArr[5] & 3) << 12) | ((bArr[6] & UByte.MAX_VALUE) << 4);
                b10 = bArr[7];
            } else {
                i12 = ((bArr[6] & 3) << 12) | ((bArr[7] & UByte.MAX_VALUE) << 4);
                b11 = bArr[8];
            }
            i11 = (((b11 & 60) >> 2) | i12) + 1;
            z10 = true;
            if (z10) {
                return (i11 * 16) / 14;
            }
            return i11;
        }
        i10 = ((bArr[4] & 3) << 12) | ((bArr[7] & UByte.MAX_VALUE) << 4);
        b10 = bArr[6];
        i11 = (((b10 & 240) >> 4) | i10) + 1;
        if (z10) {
            return (i11 * 16) / 14;
        }
        return i11;
    }

    public static int ivfTYNl(ByteBuffer byteBuffer) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        int iPosition = byteBuffer.position();
        byte b12 = byteBuffer.get(iPosition);
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 7);
            } else if (b12 != 31) {
                i10 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b10 = byteBuffer.get(iPosition + 5);
            } else {
                i10 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 6);
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b10 = byteBuffer.get(iPosition + 4);
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    public static int osx7Pl0E(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (bArr[4] & 7) << 4;
                b11 = bArr[7];
            } else if (b12 != 31) {
                i10 = (bArr[4] & 1) << 6;
                b10 = bArr[5];
            } else {
                i10 = (bArr[5] & 7) << 4;
                b11 = bArr[6];
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (bArr[5] & 1) << 6;
        b10 = bArr[4];
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    public static boolean zDWsfFRp(int i10) {
        return i10 == 2147385345 || i10 == -25230976 || i10 == 536864768 || i10 == -14745368;
    }
}
