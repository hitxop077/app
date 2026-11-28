package q57uv07c;

import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.nio.ByteBuffer;
import kotlin.UByte;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static final int[] eszJ2B0a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, EmiUtil.EMI_PLAN_REQUEST_CODE};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int ivfTYNl;
        public final int zDWsfFRp;

        public AAnYcst(int i10, int i11, int i12, int i13, int i14) {
            this.eszJ2B0a = i10;
            this.eLbhX59K = i11;
            this.aXYSYCVY = i12;
            this.zDWsfFRp = i13;
            this.ivfTYNl = i14;
        }
    }

    public static LzHtV aXYSYCVY(t3jmd7k.ZKBAd zKBAd, String str, String str2, DrmInitData drmInitData) {
        zKBAd.sVizei(1);
        return new LzHtV.AAnYcst().rrOpSI(str).pXVfQS("audio/ac4").egsKh(2).baBvqf(((zKBAd.jdF33N() & 32) >> 5) == 1 ? 48000 : 44100).sgXstV(drmInitData).gOqrBax(str2).gA0EO();
    }

    public static int eLbhX59K(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return zDWsfFRp(new t3jmd7k.GMtmhHQ(bArr)).ivfTYNl;
    }

    public static void eszJ2B0a(int i10, t3jmd7k.ZKBAd zKBAd) {
        zKBAd.myMyVU(7);
        byte[] bArrZDWsfFRp = zKBAd.zDWsfFRp();
        bArrZDWsfFRp[0] = -84;
        bArrZDWsfFRp[1] = 64;
        bArrZDWsfFRp[2] = -1;
        bArrZDWsfFRp[3] = -1;
        bArrZDWsfFRp[4] = (byte) ((i10 >> 16) & 255);
        bArrZDWsfFRp[5] = (byte) ((i10 >> 8) & 255);
        bArrZDWsfFRp[6] = (byte) (i10 & 255);
    }

    public static int ivfTYNl(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[3] & UByte.MAX_VALUE);
        if (i12 == 65535) {
            i12 = ((bArr[4] & UByte.MAX_VALUE) << 16) | ((bArr[5] & UByte.MAX_VALUE) << 8) | (bArr[6] & UByte.MAX_VALUE);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    public static int osx7Pl0E(t3jmd7k.GMtmhHQ gMtmhHQ, int i10) {
        int i11 = 0;
        while (true) {
            int iOZ7qYn = i11 + gMtmhHQ.oZ7qYn(i10);
            if (!gMtmhHQ.dUI84()) {
                return iOZ7qYn;
            }
            i11 = (iOZ7qYn + 1) << i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    public static AAnYcst zDWsfFRp(t3jmd7k.GMtmhHQ gMtmhHQ) {
        int i10;
        int i11;
        int i12;
        int iOZ7qYn = gMtmhHQ.oZ7qYn(16);
        int iOZ7qYn2 = gMtmhHQ.oZ7qYn(16);
        if (iOZ7qYn2 == 65535) {
            iOZ7qYn2 = gMtmhHQ.oZ7qYn(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i13 = iOZ7qYn2 + i10;
        if (iOZ7qYn == 44097) {
            i13 += 2;
        }
        int i14 = i13;
        int iOZ7qYn3 = gMtmhHQ.oZ7qYn(2);
        if (iOZ7qYn3 == 3) {
            iOZ7qYn3 += osx7Pl0E(gMtmhHQ, 2);
        }
        int i15 = iOZ7qYn3;
        int iOZ7qYn4 = gMtmhHQ.oZ7qYn(10);
        if (gMtmhHQ.dUI84() && gMtmhHQ.oZ7qYn(3) > 0) {
            gMtmhHQ.jAM6dcNA(2);
        }
        int i16 = 48000;
        if (!gMtmhHQ.dUI84()) {
            i16 = 44100;
        }
        int iOZ7qYn5 = gMtmhHQ.oZ7qYn(4);
        if (i16 != 44100 || iOZ7qYn5 != 13) {
            if (i16 == 48000) {
                int[] iArr = eszJ2B0a;
                if (iOZ7qYn5 < iArr.length) {
                    int i17 = iArr[iOZ7qYn5];
                    int i18 = iOZ7qYn4 % 5;
                    if (i18 == 1) {
                        if (iOZ7qYn5 != 3 || iOZ7qYn5 == 8) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (i18 != 2) {
                        if (i18 == 3) {
                            if (iOZ7qYn5 != 3) {
                            }
                            i11 = i17 + 1;
                        } else if (i18 == 4 && (iOZ7qYn5 == 3 || iOZ7qYn5 == 8 || iOZ7qYn5 == 11)) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (iOZ7qYn5 == 8 || iOZ7qYn5 == 11) {
                        i11 = i17 + 1;
                    } else {
                        i12 = i17;
                    }
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            return new AAnYcst(i15, 2, i16, i14, i12);
        }
        i11 = eszJ2B0a[iOZ7qYn5];
        i12 = i11;
        return new AAnYcst(i15, 2, i16, i14, i12);
    }
}
