package q57uv07c;

import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.drm.DrmInitData;
import easypay.manager.Constants;
import java.nio.ByteBuffer;
import kotlin.UByte;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final int[] eszJ2B0a = {1, 2, 3, 6};
    public static final int[] aXYSYCVY = {48000, 44100, 32000};
    public static final int[] eLbhX59K = {24000, 22050, 16000};
    public static final int[] zDWsfFRp = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] ivfTYNl = {32, 40, 48, 56, 64, 80, 96, 112, 128, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, 192, 224, 256, 320, 384, 448, ConstantsKt.MINIMUM_BLOCK_SIZE, 576, 640};
    public static final int[] osx7Pl0E = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: q57uv07c.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2201AAnYcst {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;
        public final int ivfTYNl;
        public final int osx7Pl0E;
        public final int zDWsfFRp;

        public C2201AAnYcst(String str, int i10, int i11, int i12, int i13, int i14) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.zDWsfFRp = i11;
            this.eLbhX59K = i12;
            this.ivfTYNl = i13;
            this.osx7Pl0E = i14;
        }
    }

    public static int aXYSYCVY(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = aXYSYCVY;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = osx7Pl0E;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = ivfTYNl[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static LzHtV dUI84(t3jmd7k.ZKBAd zKBAd, String str, String str2, DrmInitData drmInitData) {
        zKBAd.sVizei(2);
        int i10 = aXYSYCVY[(zKBAd.jdF33N() & 192) >> 6];
        int iJdF33N = zKBAd.jdF33N();
        int i11 = zDWsfFRp[(iJdF33N & 14) >> 1];
        if ((iJdF33N & 1) != 0) {
            i11++;
        }
        if (((zKBAd.jdF33N() & 30) >> 1) > 0 && (2 & zKBAd.jdF33N()) != 0) {
            i11 += 2;
        }
        return new LzHtV.AAnYcst().rrOpSI(str).pXVfQS((zKBAd.eszJ2B0a() <= 0 || (zKBAd.jdF33N() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").egsKh(i11).baBvqf(i10).sgXstV(drmInitData).gOqrBax(str2).gA0EO();
    }

    public static LzHtV eLbhX59K(t3jmd7k.ZKBAd zKBAd, String str, String str2, DrmInitData drmInitData) {
        int i10 = aXYSYCVY[(zKBAd.jdF33N() & 192) >> 6];
        int iJdF33N = zKBAd.jdF33N();
        int i11 = zDWsfFRp[(iJdF33N & 56) >> 3];
        if ((iJdF33N & 4) != 0) {
            i11++;
        }
        return new LzHtV.AAnYcst().rrOpSI(str).pXVfQS("audio/ac3").egsKh(i11).baBvqf(i10).sgXstV(drmInitData).gOqrBax(str2).gA0EO();
    }

    public static int eszJ2B0a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((t3jmd7k.YcaGN.fk0tr(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    public static C2201AAnYcst ivfTYNl(t3jmd7k.GMtmhHQ gMtmhHQ) {
        int iAXYSYCVY;
        int i10;
        int i11;
        int i12;
        String str;
        int iOZ7qYn;
        int i13;
        int i14;
        int i15;
        int i16;
        int iIvfTYNl = gMtmhHQ.ivfTYNl();
        gMtmhHQ.jAM6dcNA(40);
        boolean z10 = gMtmhHQ.oZ7qYn(5) > 10;
        gMtmhHQ.mTWLV(iIvfTYNl);
        int i17 = -1;
        if (z10) {
            gMtmhHQ.jAM6dcNA(16);
            int iOZ7qYn2 = gMtmhHQ.oZ7qYn(2);
            if (iOZ7qYn2 == 0) {
                i17 = 0;
            } else if (iOZ7qYn2 == 1) {
                i17 = 1;
            } else if (iOZ7qYn2 == 2) {
                i17 = 2;
            }
            gMtmhHQ.jAM6dcNA(3);
            iAXYSYCVY = (gMtmhHQ.oZ7qYn(11) + 1) * 2;
            int iOZ7qYn3 = gMtmhHQ.oZ7qYn(2);
            if (iOZ7qYn3 == 3) {
                i10 = eLbhX59K[gMtmhHQ.oZ7qYn(2)];
                i13 = 6;
                iOZ7qYn = 3;
            } else {
                iOZ7qYn = gMtmhHQ.oZ7qYn(2);
                i13 = eszJ2B0a[iOZ7qYn];
                i10 = aXYSYCVY[iOZ7qYn3];
            }
            i12 = i13 * 256;
            int iOZ7qYn4 = gMtmhHQ.oZ7qYn(3);
            boolean zDUI84 = gMtmhHQ.dUI84();
            i11 = zDWsfFRp[iOZ7qYn4] + (zDUI84 ? 1 : 0);
            gMtmhHQ.jAM6dcNA(10);
            if (gMtmhHQ.dUI84()) {
                gMtmhHQ.jAM6dcNA(8);
            }
            if (iOZ7qYn4 == 0) {
                gMtmhHQ.jAM6dcNA(5);
                if (gMtmhHQ.dUI84()) {
                    gMtmhHQ.jAM6dcNA(8);
                }
            }
            if (i17 == 1 && gMtmhHQ.dUI84()) {
                gMtmhHQ.jAM6dcNA(16);
            }
            if (gMtmhHQ.dUI84()) {
                if (iOZ7qYn4 > 2) {
                    gMtmhHQ.jAM6dcNA(2);
                }
                if ((iOZ7qYn4 & 1) == 0 || iOZ7qYn4 <= 2) {
                    i15 = 6;
                } else {
                    i15 = 6;
                    gMtmhHQ.jAM6dcNA(6);
                }
                if ((iOZ7qYn4 & 4) != 0) {
                    gMtmhHQ.jAM6dcNA(i15);
                }
                if (zDUI84 && gMtmhHQ.dUI84()) {
                    gMtmhHQ.jAM6dcNA(5);
                }
                if (i17 == 0) {
                    if (gMtmhHQ.dUI84()) {
                        i16 = 6;
                        gMtmhHQ.jAM6dcNA(6);
                    } else {
                        i16 = 6;
                    }
                    if (iOZ7qYn4 == 0 && gMtmhHQ.dUI84()) {
                        gMtmhHQ.jAM6dcNA(i16);
                    }
                    if (gMtmhHQ.dUI84()) {
                        gMtmhHQ.jAM6dcNA(i16);
                    }
                    int iOZ7qYn5 = gMtmhHQ.oZ7qYn(2);
                    if (iOZ7qYn5 == 1) {
                        gMtmhHQ.jAM6dcNA(5);
                    } else if (iOZ7qYn5 == 2) {
                        gMtmhHQ.jAM6dcNA(12);
                    } else if (iOZ7qYn5 == 3) {
                        int iOZ7qYn6 = gMtmhHQ.oZ7qYn(5);
                        if (gMtmhHQ.dUI84()) {
                            gMtmhHQ.jAM6dcNA(5);
                            if (gMtmhHQ.dUI84()) {
                                gMtmhHQ.jAM6dcNA(4);
                            }
                            if (gMtmhHQ.dUI84()) {
                                gMtmhHQ.jAM6dcNA(4);
                            }
                            if (gMtmhHQ.dUI84()) {
                                gMtmhHQ.jAM6dcNA(4);
                            }
                            if (gMtmhHQ.dUI84()) {
                                gMtmhHQ.jAM6dcNA(4);
                            }
                            if (gMtmhHQ.dUI84()) {
                                gMtmhHQ.jAM6dcNA(4);
                            }
                            if (gMtmhHQ.dUI84()) {
                                gMtmhHQ.jAM6dcNA(4);
                            }
                            if (gMtmhHQ.dUI84()) {
                                gMtmhHQ.jAM6dcNA(4);
                            }
                            if (gMtmhHQ.dUI84()) {
                                if (gMtmhHQ.dUI84()) {
                                    gMtmhHQ.jAM6dcNA(4);
                                }
                                if (gMtmhHQ.dUI84()) {
                                    gMtmhHQ.jAM6dcNA(4);
                                }
                            }
                        }
                        if (gMtmhHQ.dUI84()) {
                            gMtmhHQ.jAM6dcNA(5);
                            if (gMtmhHQ.dUI84()) {
                                gMtmhHQ.jAM6dcNA(7);
                                if (gMtmhHQ.dUI84()) {
                                    gMtmhHQ.jAM6dcNA(8);
                                }
                            }
                        }
                        gMtmhHQ.jAM6dcNA((iOZ7qYn6 + 2) * 8);
                        gMtmhHQ.eLbhX59K();
                    }
                    if (iOZ7qYn4 < 2) {
                        if (gMtmhHQ.dUI84()) {
                            gMtmhHQ.jAM6dcNA(14);
                        }
                        if (iOZ7qYn4 == 0 && gMtmhHQ.dUI84()) {
                            gMtmhHQ.jAM6dcNA(14);
                        }
                    }
                    if (gMtmhHQ.dUI84()) {
                        if (iOZ7qYn == 0) {
                            gMtmhHQ.jAM6dcNA(5);
                        } else {
                            for (int i18 = 0; i18 < i13; i18++) {
                                if (gMtmhHQ.dUI84()) {
                                    gMtmhHQ.jAM6dcNA(5);
                                }
                            }
                        }
                    }
                }
            }
            if (gMtmhHQ.dUI84()) {
                gMtmhHQ.jAM6dcNA(5);
                if (iOZ7qYn4 == 2) {
                    gMtmhHQ.jAM6dcNA(4);
                }
                if (iOZ7qYn4 >= 6) {
                    gMtmhHQ.jAM6dcNA(2);
                }
                if (gMtmhHQ.dUI84()) {
                    gMtmhHQ.jAM6dcNA(8);
                }
                if (iOZ7qYn4 == 0 && gMtmhHQ.dUI84()) {
                    gMtmhHQ.jAM6dcNA(8);
                }
                if (iOZ7qYn3 < 3) {
                    gMtmhHQ.rJCQt16();
                }
            }
            if (i17 == 0 && iOZ7qYn != 3) {
                gMtmhHQ.rJCQt16();
            }
            if (i17 == 2 && (iOZ7qYn == 3 || gMtmhHQ.dUI84())) {
                i14 = 6;
                gMtmhHQ.jAM6dcNA(6);
            } else {
                i14 = 6;
            }
            str = (gMtmhHQ.dUI84() && gMtmhHQ.oZ7qYn(i14) == 1 && gMtmhHQ.oZ7qYn(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
        } else {
            gMtmhHQ.jAM6dcNA(32);
            int iOZ7qYn7 = gMtmhHQ.oZ7qYn(2);
            String str2 = iOZ7qYn7 == 3 ? null : "audio/ac3";
            iAXYSYCVY = aXYSYCVY(iOZ7qYn7, gMtmhHQ.oZ7qYn(6));
            gMtmhHQ.jAM6dcNA(8);
            int iOZ7qYn8 = gMtmhHQ.oZ7qYn(3);
            if ((iOZ7qYn8 & 1) != 0 && iOZ7qYn8 != 1) {
                gMtmhHQ.jAM6dcNA(2);
            }
            if ((iOZ7qYn8 & 4) != 0) {
                gMtmhHQ.jAM6dcNA(2);
            }
            if (iOZ7qYn8 == 2) {
                gMtmhHQ.jAM6dcNA(2);
            }
            int[] iArr = aXYSYCVY;
            i10 = iOZ7qYn7 < iArr.length ? iArr[iOZ7qYn7] : -1;
            i11 = zDWsfFRp[iOZ7qYn8] + (gMtmhHQ.dUI84() ? 1 : 0);
            i12 = 1536;
            str = str2;
        }
        return new C2201AAnYcst(str, i17, i11, i10, iAXYSYCVY, i12);
    }

    public static int oZ7qYn(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & UByte.MAX_VALUE) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int osx7Pl0E(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & UByte.MAX_VALUE) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return aXYSYCVY((b10 & 192) >> 6, b10 & 63);
    }

    public static int rjljd6i(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & UByte.MAX_VALUE) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    public static int zDWsfFRp(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return eszJ2B0a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }
}
