package qxcom4;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements MY3jR {
    public static final String n84TFkA9 = "N1vNRFSd";
    public final int[] aXYSYCVY;
    public byte[] dUI84;
    public final MY3jR.InterfaceC2212MY3jR eLbhX59K;
    public int[] eszJ2B0a;
    public byte[] ivfTYNl;
    public int jAM6dcNA;
    public int mTWLV;
    public byte[] oZ7qYn;
    public short[] osx7Pl0E;
    public Bitmap.Config oyaOvpOs;
    public RFQ3AA8 q1ORKN;
    public int qLLw0g;
    public int rJCQt16;
    public byte[] rjljd6i;
    public Boolean rtsRj;
    public Bitmap uTIfLNK0;
    public boolean uYRSwDm;
    public int yxejkub;
    public ByteBuffer zDWsfFRp;
    public int[] zPJpxWz;

    public N1vNRFSd(MY3jR.InterfaceC2212MY3jR interfaceC2212MY3jR, RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer, int i10) {
        this(interfaceC2212MY3jR);
        rJCQt16(rfq3aa8, byteBuffer, i10);
    }

    @Override // qxcom4.MY3jR
    public void aXYSYCVY() {
        this.qLLw0g = -1;
    }

    @Override // qxcom4.MY3jR
    public void clear() {
        this.q1ORKN = null;
        byte[] bArr = this.rjljd6i;
        if (bArr != null) {
            this.eLbhX59K.ivfTYNl(bArr);
        }
        int[] iArr = this.zPJpxWz;
        if (iArr != null) {
            this.eLbhX59K.osx7Pl0E(iArr);
        }
        Bitmap bitmap = this.uTIfLNK0;
        if (bitmap != null) {
            this.eLbhX59K.eLbhX59K(bitmap);
        }
        this.uTIfLNK0 = null;
        this.zDWsfFRp = null;
        this.rtsRj = null;
        byte[] bArr2 = this.ivfTYNl;
        if (bArr2 != null) {
            this.eLbhX59K.ivfTYNl(bArr2);
        }
    }

    @Override // qxcom4.MY3jR
    public int dUI84() {
        int i10 = this.q1ORKN.uTIfLNK0;
        if (i10 == -1) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // qxcom4.MY3jR
    public int eLbhX59K() {
        return this.qLLw0g;
    }

    @Override // qxcom4.MY3jR
    public void eszJ2B0a(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.oyaOvpOs = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // qxcom4.MY3jR
    public ByteBuffer getData() {
        return this.zDWsfFRp;
    }

    @Override // qxcom4.MY3jR
    public synchronized Bitmap getNextFrame() {
        try {
            if (this.q1ORKN.eLbhX59K <= 0 || this.qLLw0g < 0) {
                if (Log.isLoggable(n84TFkA9, 3)) {
                    int i10 = this.q1ORKN.eLbhX59K;
                }
                this.yxejkub = 1;
            }
            int i11 = this.yxejkub;
            if (i11 != 1 && i11 != 2) {
                this.yxejkub = 0;
                if (this.ivfTYNl == null) {
                    this.ivfTYNl = this.eLbhX59K.eszJ2B0a(255);
                }
                AAnYcst aAnYcst = (AAnYcst) this.q1ORKN.ivfTYNl.get(this.qLLw0g);
                int i12 = this.qLLw0g - 1;
                AAnYcst aAnYcst2 = i12 >= 0 ? (AAnYcst) this.q1ORKN.ivfTYNl.get(i12) : null;
                int[] iArr = aAnYcst.qLLw0g;
                if (iArr == null) {
                    iArr = this.q1ORKN.eszJ2B0a;
                }
                this.eszJ2B0a = iArr;
                if (iArr == null) {
                    Log.isLoggable(n84TFkA9, 3);
                    this.yxejkub = 1;
                    return null;
                }
                if (aAnYcst.osx7Pl0E) {
                    System.arraycopy(iArr, 0, this.aXYSYCVY, 0, iArr.length);
                    int[] iArr2 = this.aXYSYCVY;
                    this.eszJ2B0a = iArr2;
                    iArr2[aAnYcst.oZ7qYn] = 0;
                    if (aAnYcst.dUI84 == 2 && this.qLLw0g == 0) {
                        this.rtsRj = Boolean.TRUE;
                    }
                }
                return jAM6dcNA(aAnYcst, aAnYcst2);
            }
            Log.isLoggable(n84TFkA9, 3);
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // qxcom4.MY3jR
    public void ivfTYNl() {
        this.qLLw0g = (this.qLLw0g + 1) % this.q1ORKN.eLbhX59K;
    }

    public final Bitmap jAM6dcNA(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.zPJpxWz;
        int i12 = 0;
        if (aAnYcst2 == null) {
            Bitmap bitmap2 = this.uTIfLNK0;
            if (bitmap2 != null) {
                this.eLbhX59K.eLbhX59K(bitmap2);
            }
            this.uTIfLNK0 = null;
            Arrays.fill(iArr, 0);
        }
        if (aAnYcst2 != null && aAnYcst2.dUI84 == 3 && this.uTIfLNK0 == null) {
            Arrays.fill(iArr, 0);
        }
        if (aAnYcst2 != null && (i11 = aAnYcst2.dUI84) > 0) {
            if (i11 == 2) {
                if (!aAnYcst.osx7Pl0E) {
                    RFQ3AA8 rfq3aa8 = this.q1ORKN;
                    int i13 = rfq3aa8.q1ORKN;
                    if (aAnYcst.qLLw0g == null || rfq3aa8.zPJpxWz != aAnYcst.oZ7qYn) {
                        i12 = i13;
                    }
                }
                int i14 = aAnYcst2.zDWsfFRp;
                int i15 = this.mTWLV;
                int i16 = i14 / i15;
                int i17 = aAnYcst2.aXYSYCVY / i15;
                int i18 = aAnYcst2.eLbhX59K / i15;
                int i19 = aAnYcst2.eszJ2B0a / i15;
                int i20 = this.jAM6dcNA;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.jAM6dcNA;
                }
            } else if (i11 == 3 && (bitmap = this.uTIfLNK0) != null) {
                int i25 = this.jAM6dcNA;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.rJCQt16);
            }
        }
        q1ORKN(aAnYcst);
        if (aAnYcst.ivfTYNl || this.mTWLV != 1) {
            zPJpxWz(aAnYcst);
        } else {
            qLLw0g(aAnYcst);
        }
        if (this.uYRSwDm && ((i10 = aAnYcst.dUI84) == 0 || i10 == 1)) {
            if (this.uTIfLNK0 == null) {
                this.uTIfLNK0 = uYRSwDm();
            }
            Bitmap bitmap3 = this.uTIfLNK0;
            int i26 = this.jAM6dcNA;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.rJCQt16);
        }
        Bitmap bitmapUYRSwDm = uYRSwDm();
        int i27 = this.jAM6dcNA;
        bitmapUYRSwDm.setPixels(iArr, 0, i27, 0, 0, i27, this.rJCQt16);
        return bitmapUYRSwDm;
    }

    public final int mTWLV() {
        return this.zDWsfFRp.get() & UByte.MAX_VALUE;
    }

    @Override // qxcom4.MY3jR
    public int oZ7qYn() {
        int i10;
        if (this.q1ORKN.eLbhX59K <= 0 || (i10 = this.qLLw0g) < 0) {
            return 0;
        }
        return uTIfLNK0(i10);
    }

    @Override // qxcom4.MY3jR
    public int osx7Pl0E() {
        return this.q1ORKN.eLbhX59K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void q1ORKN(AAnYcst aAnYcst) {
        int i10;
        int i11;
        short s10;
        N1vNRFSd n1vNRFSd = this;
        if (aAnYcst != null) {
            n1vNRFSd.zDWsfFRp.position(aAnYcst.zPJpxWz);
        }
        if (aAnYcst == null) {
            RFQ3AA8 rfq3aa8 = n1vNRFSd.q1ORKN;
            i10 = rfq3aa8.osx7Pl0E;
            i11 = rfq3aa8.dUI84;
        } else {
            i10 = aAnYcst.eLbhX59K;
            i11 = aAnYcst.zDWsfFRp;
        }
        int i12 = i10 * i11;
        byte[] bArr = n1vNRFSd.rjljd6i;
        if (bArr == null || bArr.length < i12) {
            n1vNRFSd.rjljd6i = n1vNRFSd.eLbhX59K.eszJ2B0a(i12);
        }
        byte[] bArr2 = n1vNRFSd.rjljd6i;
        if (n1vNRFSd.osx7Pl0E == null) {
            n1vNRFSd.osx7Pl0E = new short[4096];
        }
        short[] sArr = n1vNRFSd.osx7Pl0E;
        if (n1vNRFSd.dUI84 == null) {
            n1vNRFSd.dUI84 = new byte[4096];
        }
        byte[] bArr3 = n1vNRFSd.dUI84;
        if (n1vNRFSd.oZ7qYn == null) {
            n1vNRFSd.oZ7qYn = new byte[4097];
        }
        byte[] bArr4 = n1vNRFSd.oZ7qYn;
        int iMTWLV = n1vNRFSd.mTWLV();
        int i13 = 1 << iMTWLV;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iMTWLV + 1;
        int i17 = (1 << i16) - 1;
        byte b10 = 0;
        for (int i18 = 0; i18 < i13; i18++) {
            sArr[i18] = 0;
            bArr3[i18] = (byte) i18;
        }
        byte[] bArr5 = n1vNRFSd.ivfTYNl;
        int i19 = i16;
        int i20 = i15;
        int i21 = i17;
        int i22 = 0;
        int iYxejkub = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (i22 < i12) {
            if (iYxejkub == 0) {
                iYxejkub = n1vNRFSd.yxejkub();
                if (iYxejkub <= 0) {
                    n1vNRFSd.yxejkub = 3;
                    break;
                }
                i23 = b10;
            }
            i25 += (bArr5[i23] & UByte.MAX_VALUE) << i24;
            i23++;
            iYxejkub--;
            int i30 = i24 + 8;
            i20 = i20;
            int i31 = i29;
            int i32 = i19;
            short[] sArr2 = sArr;
            int i33 = i28;
            while (true) {
                bArr3 = bArr3;
                if (i30 < i32) {
                    i28 = i33;
                    break;
                }
                int i34 = i25 & i21;
                i25 >>= i32;
                i30 -= i32;
                if (i34 == i13) {
                    i32 = i16;
                    i20 = i15;
                    i21 = i17;
                    i31 = -1;
                } else {
                    if (i34 == i14) {
                        i28 = i33;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i31 == -1) {
                        bArr2[i26] = bArr3[i34];
                        i26++;
                        i22++;
                        i31 = i34;
                        i33 = i31;
                        bArr4 = bArr6;
                    } else {
                        if (i34 >= i20) {
                            bArr6[i27] = (byte) i33;
                            i27++;
                            s10 = i31;
                        } else {
                            s10 = i34;
                        }
                        while (s10 >= i13) {
                            bArr6[i27] = bArr3[s10];
                            i27++;
                            s10 = sArr2[s10];
                        }
                        int i35 = bArr3[s10] & UByte.MAX_VALUE;
                        byte b11 = (byte) i35;
                        bArr2[i26] = b11;
                        while (true) {
                            i26++;
                            i22++;
                            if (i27 <= 0) {
                                break;
                            }
                            i27--;
                            bArr2[i26] = bArr6[i27];
                        }
                        if (i20 < 4096) {
                            sArr2[i20] = (short) i31;
                            bArr3[i20] = b11;
                            i20++;
                            if ((i20 & i21) == 0 && i20 < 4096) {
                                i32++;
                                i21 += i20;
                            }
                        }
                        i31 = i34;
                        bArr4 = bArr6;
                        i33 = i35;
                    }
                }
            }
            i24 = i30;
            sArr = sArr2;
            bArr3 = bArr3;
            b10 = 0;
            i29 = i31;
            i19 = i32;
            n1vNRFSd = this;
        }
        Arrays.fill(bArr2, i26, i12, b10);
    }

    public final void qLLw0g(AAnYcst aAnYcst) {
        AAnYcst aAnYcst2 = aAnYcst;
        int[] iArr = this.zPJpxWz;
        int i10 = aAnYcst2.zDWsfFRp;
        int i11 = aAnYcst2.aXYSYCVY;
        int i12 = aAnYcst2.eLbhX59K;
        int i13 = aAnYcst2.eszJ2B0a;
        boolean z10 = this.qLLw0g == 0;
        int i14 = this.jAM6dcNA;
        byte[] bArr = this.rjljd6i;
        int[] iArr2 = this.eszJ2B0a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = aAnYcst2.eLbhX59K * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int[] iArr3 = iArr;
                int i22 = b11 & UByte.MAX_VALUE;
                if (i22 != b10) {
                    int i23 = iArr2[i22];
                    if (i23 != 0) {
                        iArr3[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                iArr = iArr3;
            }
            i15++;
            aAnYcst2 = aAnYcst;
        }
        Boolean bool = this.rtsRj;
        this.rtsRj = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.rtsRj == null && z10 && b10 != -1));
    }

    public synchronized void rJCQt16(RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.yxejkub = 0;
            this.q1ORKN = rfq3aa8;
            this.qLLw0g = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.zDWsfFRp = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.zDWsfFRp.order(ByteOrder.LITTLE_ENDIAN);
            this.uYRSwDm = false;
            Iterator it2 = rfq3aa8.ivfTYNl.iterator();
            while (it2.hasNext()) {
                if (((AAnYcst) it2.next()).dUI84 == 3) {
                    this.uYRSwDm = true;
                    break;
                }
            }
            this.mTWLV = iHighestOneBit;
            int i11 = rfq3aa8.osx7Pl0E;
            this.jAM6dcNA = i11 / iHighestOneBit;
            int i12 = rfq3aa8.dUI84;
            this.rJCQt16 = i12 / iHighestOneBit;
            this.rjljd6i = this.eLbhX59K.eszJ2B0a(i11 * i12);
            this.zPJpxWz = this.eLbhX59K.zDWsfFRp(this.jAM6dcNA * this.rJCQt16);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final int rjljd6i(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.mTWLV + i10; i18++) {
            byte[] bArr = this.rjljd6i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.eszJ2B0a[bArr[i18] & UByte.MAX_VALUE];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.mTWLV + i20; i21++) {
            byte[] bArr2 = this.rjljd6i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.eszJ2B0a[bArr2[i21] & UByte.MAX_VALUE];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    public int uTIfLNK0(int i10) {
        if (i10 < 0) {
            return -1;
        }
        RFQ3AA8 rfq3aa8 = this.q1ORKN;
        if (i10 < rfq3aa8.eLbhX59K) {
            return ((AAnYcst) rfq3aa8.ivfTYNl.get(i10)).rjljd6i;
        }
        return -1;
    }

    public final Bitmap uYRSwDm() {
        Boolean bool = this.rtsRj;
        Bitmap bitmapAXYSYCVY = this.eLbhX59K.aXYSYCVY(this.jAM6dcNA, this.rJCQt16, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.oyaOvpOs);
        bitmapAXYSYCVY.setHasAlpha(true);
        return bitmapAXYSYCVY;
    }

    public final int yxejkub() {
        int iMTWLV = mTWLV();
        if (iMTWLV <= 0) {
            return iMTWLV;
        }
        ByteBuffer byteBuffer = this.zDWsfFRp;
        byteBuffer.get(this.ivfTYNl, 0, Math.min(iMTWLV, byteBuffer.remaining()));
        return iMTWLV;
    }

    @Override // qxcom4.MY3jR
    public int zDWsfFRp() {
        return this.zDWsfFRp.limit() + this.rjljd6i.length + (this.zPJpxWz.length * 4);
    }

    public final void zPJpxWz(AAnYcst aAnYcst) {
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr = this.zPJpxWz;
        int i14 = aAnYcst.zDWsfFRp;
        int i15 = this.mTWLV;
        int i16 = i14 / i15;
        int i17 = aAnYcst.aXYSYCVY / i15;
        int i18 = aAnYcst.eLbhX59K / i15;
        int i19 = aAnYcst.eszJ2B0a / i15;
        boolean z10 = this.qLLw0g == 0;
        int i20 = this.jAM6dcNA;
        int i21 = this.rJCQt16;
        byte[] bArr = this.rjljd6i;
        int[] iArr2 = this.eszJ2B0a;
        Boolean bool = this.rtsRj;
        int i22 = 8;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1;
        while (i24 < i16) {
            int[] iArr3 = iArr;
            if (aAnYcst.ivfTYNl) {
                if (i23 >= i16) {
                    int i26 = i25 + 1;
                    i10 = i16;
                    if (i26 == 2) {
                        i25 = i26;
                        i23 = 4;
                    } else if (i26 == 3) {
                        i25 = i26;
                        i22 = 4;
                        i23 = 2;
                    } else if (i26 != 4) {
                        i25 = i26;
                    } else {
                        i25 = i26;
                        i23 = 1;
                        i22 = 2;
                    }
                } else {
                    i10 = i16;
                }
                i11 = i23 + i22;
            } else {
                i10 = i16;
                i11 = i23;
                i23 = i24;
            }
            int i27 = i23 + i17;
            boolean z11 = i15 == 1;
            if (i27 < i21) {
                int i28 = i27 * i20;
                int i29 = i28 + i19;
                int i30 = i29 + i18;
                int i31 = i28 + i20;
                if (i31 < i30) {
                    i30 = i31;
                }
                i12 = i11;
                int i32 = i24 * i15 * aAnYcst.eLbhX59K;
                if (z11) {
                    int i33 = i29;
                    while (i33 < i30) {
                        int i34 = i33;
                        int i35 = iArr2[bArr[i32] & UByte.MAX_VALUE];
                        if (i35 != 0) {
                            iArr3[i34] = i35;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i15;
                        i33 = i34 + 1;
                    }
                } else {
                    int i36 = ((i30 - i29) * i15) + i32;
                    i13 = i15;
                    int i37 = i29;
                    while (i37 < i30) {
                        int i38 = i30;
                        int iRjljd6i = rjljd6i(i32, i36, aAnYcst.eLbhX59K);
                        if (iRjljd6i != 0) {
                            iArr3[i37] = iRjljd6i;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i13;
                        i37++;
                        i30 = i38;
                    }
                }
                i24++;
                i15 = i13;
                iArr = iArr3;
                i16 = i10;
                i23 = i12;
            } else {
                i12 = i11;
            }
            i13 = i15;
            i24++;
            i15 = i13;
            iArr = iArr3;
            i16 = i10;
            i23 = i12;
        }
        if (this.rtsRj == null) {
            this.rtsRj = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    public N1vNRFSd(MY3jR.InterfaceC2212MY3jR interfaceC2212MY3jR) {
        this.aXYSYCVY = new int[256];
        this.oyaOvpOs = Bitmap.Config.ARGB_8888;
        this.eLbhX59K = interfaceC2212MY3jR;
        this.q1ORKN = new RFQ3AA8();
    }
}
