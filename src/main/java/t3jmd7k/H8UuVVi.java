package t3jmd7k;

import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class H8UuVVi {
    public static final byte[] eszJ2B0a = {0, 0, 0, 1};
    public static final float[] aXYSYCVY = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object eLbhX59K = new Object();
    public static int[] zDWsfFRp = new int[10];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;

        public AAnYcst(int i10, int i11, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final boolean aXYSYCVY;
        public final int dUI84;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int[] ivfTYNl;
        public final int oZ7qYn;
        public final int osx7Pl0E;
        public final int rjljd6i;
        public final int zDWsfFRp;
        public final float zPJpxWz;

        public MY3jR(int i10, boolean z10, int i11, int i12, int[] iArr, int i13, int i14, int i15, int i16, float f10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            this.ivfTYNl = iArr;
            this.osx7Pl0E = i13;
            this.dUI84 = i14;
            this.oZ7qYn = i15;
            this.rjljd6i = i16;
            this.zPJpxWz = f10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final int aXYSYCVY;
        public final float dUI84;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int ivfTYNl;
        public final boolean oZ7qYn;
        public final int osx7Pl0E;
        public final int q1ORKN;
        public final int qLLw0g;
        public final boolean rjljd6i;
        public final boolean uTIfLNK0;
        public final int zDWsfFRp;
        public final int zPJpxWz;

        public RFQ3AA8(int i10, int i11, int i12, int i13, int i14, int i15, float f10, boolean z10, boolean z11, int i16, int i17, int i18, boolean z12) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.zDWsfFRp = i13;
            this.ivfTYNl = i14;
            this.osx7Pl0E = i15;
            this.dUI84 = f10;
            this.oZ7qYn = z10;
            this.rjljd6i = z11;
            this.zPJpxWz = i16;
            this.qLLw0g = i17;
            this.q1ORKN = i18;
            this.uTIfLNK0 = z12;
        }
    }

    public static void aXYSYCVY(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 1;
            if (i12 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i13 = byteBuffer.get(i10) & UByte.MAX_VALUE;
            if (i11 == 3) {
                if (i13 == 1 && (byteBuffer.get(i12) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i10 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i13 == 0) {
                i11++;
            }
            if (i13 != 0) {
                i11 = 0;
            }
            i10 = i12;
        }
    }

    public static boolean dUI84(String str, byte b10) {
        return ("video/avc".equals(str) && (b10 & 31) == 6) || ("video/hevc".equals(str) && ((b10 & 126) >> 1) == 39);
    }

    public static int eLbhX59K(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        t3jmd7k.MY3jR.osx7Pl0E(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            eszJ2B0a(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            eszJ2B0a(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            eszJ2B0a(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    eszJ2B0a(zArr);
                    return i15;
                }
                i14 -= 2;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    public static void eszJ2B0a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int ivfTYNl(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 126) >> 1;
    }

    public static void mTWLV(EY5bX eY5bX) {
        int iOZ7qYn = eY5bX.oZ7qYn();
        boolean zZDWsfFRp = false;
        int i10 = 0;
        for (int i11 = 0; i11 < iOZ7qYn; i11++) {
            if (i11 != 0) {
                zZDWsfFRp = eY5bX.zDWsfFRp();
            }
            if (zZDWsfFRp) {
                eY5bX.qLLw0g();
                eY5bX.oZ7qYn();
                for (int i12 = 0; i12 <= i10; i12++) {
                    if (!eY5bX.zDWsfFRp()) {
                        eY5bX.qLLw0g();
                    }
                }
            } else {
                int iOZ7qYn2 = eY5bX.oZ7qYn();
                int iOZ7qYn3 = eY5bX.oZ7qYn();
                int i13 = iOZ7qYn2 + iOZ7qYn3;
                for (int i14 = 0; i14 < iOZ7qYn2; i14++) {
                    eY5bX.oZ7qYn();
                    eY5bX.qLLw0g();
                }
                for (int i15 = 0; i15 < iOZ7qYn3; i15++) {
                    eY5bX.oZ7qYn();
                    eY5bX.qLLw0g();
                }
                i10 = i13;
            }
        }
    }

    public static MY3jR oZ7qYn(byte[] bArr, int i10, int i11) {
        return rjljd6i(bArr, i10 + 2, i11);
    }

    public static int osx7Pl0E(byte[] bArr, int i10) {
        return bArr[i10 + 3] & 31;
    }

    public static RFQ3AA8 q1ORKN(byte[] bArr, int i10, int i11) {
        return uTIfLNK0(bArr, i10 + 1, i11);
    }

    public static AAnYcst qLLw0g(byte[] bArr, int i10, int i11) {
        EY5bX eY5bX = new EY5bX(bArr, i10, i11);
        int iOZ7qYn = eY5bX.oZ7qYn();
        int iOZ7qYn2 = eY5bX.oZ7qYn();
        eY5bX.qLLw0g();
        return new AAnYcst(iOZ7qYn, iOZ7qYn2, eY5bX.zDWsfFRp());
    }

    public static int rJCQt16(byte[] bArr, int i10) {
        int i11;
        synchronized (eLbhX59K) {
            int iZDWsfFRp = 0;
            int i12 = 0;
            while (iZDWsfFRp < i10) {
                try {
                    iZDWsfFRp = zDWsfFRp(bArr, iZDWsfFRp, i10);
                    if (iZDWsfFRp < i10) {
                        int[] iArr = zDWsfFRp;
                        if (iArr.length <= i12) {
                            zDWsfFRp = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        zDWsfFRp[i12] = iZDWsfFRp;
                        iZDWsfFRp += 3;
                        i12++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i11 = i10 - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = zDWsfFRp[i15] - i14;
                System.arraycopy(bArr, i14, bArr, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                bArr[i17] = 0;
                i13 = i17 + 2;
                bArr[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i13, i11 - i13);
        }
        return i11;
    }

    public static MY3jR rjljd6i(byte[] bArr, int i10, int i11) {
        EY5bX eY5bX = new EY5bX(bArr, i10, i11);
        eY5bX.q1ORKN(4);
        int iIvfTYNl = eY5bX.ivfTYNl(3);
        eY5bX.qLLw0g();
        int iIvfTYNl2 = eY5bX.ivfTYNl(2);
        boolean zZDWsfFRp = eY5bX.zDWsfFRp();
        int iIvfTYNl3 = eY5bX.ivfTYNl(5);
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= 32) {
                break;
            }
            if (eY5bX.zDWsfFRp()) {
                i12 |= 1 << i13;
            }
            i13++;
        }
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = eY5bX.ivfTYNl(8);
        }
        int iIvfTYNl4 = eY5bX.ivfTYNl(8);
        int i15 = 0;
        for (int i16 = 0; i16 < iIvfTYNl; i16++) {
            if (eY5bX.zDWsfFRp()) {
                i15 += 89;
            }
            if (eY5bX.zDWsfFRp()) {
                i15 += 8;
            }
        }
        eY5bX.q1ORKN(i15);
        if (iIvfTYNl > 0) {
            eY5bX.q1ORKN((8 - iIvfTYNl) * 2);
        }
        int iOZ7qYn = eY5bX.oZ7qYn();
        int iOZ7qYn2 = eY5bX.oZ7qYn();
        if (iOZ7qYn2 == 3) {
            eY5bX.qLLw0g();
        }
        int iOZ7qYn3 = eY5bX.oZ7qYn();
        int iOZ7qYn4 = eY5bX.oZ7qYn();
        if (eY5bX.zDWsfFRp()) {
            int iOZ7qYn5 = eY5bX.oZ7qYn();
            int iOZ7qYn6 = eY5bX.oZ7qYn();
            int iOZ7qYn7 = eY5bX.oZ7qYn();
            int iOZ7qYn8 = eY5bX.oZ7qYn();
            iOZ7qYn3 -= ((iOZ7qYn2 == 1 || iOZ7qYn2 == 2) ? 2 : 1) * (iOZ7qYn5 + iOZ7qYn6);
            iOZ7qYn4 -= (iOZ7qYn2 == 1 ? 2 : 1) * (iOZ7qYn7 + iOZ7qYn8);
        }
        int i17 = iOZ7qYn3;
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        int iOZ7qYn9 = eY5bX.oZ7qYn();
        for (int i18 = eY5bX.zDWsfFRp() ? 0 : iIvfTYNl; i18 <= iIvfTYNl; i18++) {
            eY5bX.oZ7qYn();
            eY5bX.oZ7qYn();
            eY5bX.oZ7qYn();
        }
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        eY5bX.oZ7qYn();
        if (eY5bX.zDWsfFRp() && eY5bX.zDWsfFRp()) {
            uYRSwDm(eY5bX);
        }
        eY5bX.q1ORKN(2);
        if (eY5bX.zDWsfFRp()) {
            eY5bX.q1ORKN(8);
            eY5bX.oZ7qYn();
            eY5bX.oZ7qYn();
            eY5bX.qLLw0g();
        }
        mTWLV(eY5bX);
        if (eY5bX.zDWsfFRp()) {
            for (int i19 = 0; i19 < eY5bX.oZ7qYn(); i19++) {
                eY5bX.q1ORKN(iOZ7qYn9 + 5);
            }
        }
        eY5bX.q1ORKN(2);
        float f10 = 1.0f;
        if (eY5bX.zDWsfFRp()) {
            if (eY5bX.zDWsfFRp()) {
                int iIvfTYNl5 = eY5bX.ivfTYNl(8);
                if (iIvfTYNl5 == 255) {
                    int iIvfTYNl6 = eY5bX.ivfTYNl(16);
                    int iIvfTYNl7 = eY5bX.ivfTYNl(16);
                    if (iIvfTYNl6 != 0 && iIvfTYNl7 != 0) {
                        f10 = iIvfTYNl6 / iIvfTYNl7;
                    }
                } else {
                    float[] fArr = aXYSYCVY;
                    if (iIvfTYNl5 < fArr.length) {
                        f10 = fArr[iIvfTYNl5];
                    } else {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Unexpected aspect_ratio_idc value: ");
                        sb2.append(iIvfTYNl5);
                        O5Z56VT6.rjljd6i("NalUnitUtil", sb2.toString());
                    }
                }
            }
            if (eY5bX.zDWsfFRp()) {
                eY5bX.qLLw0g();
            }
            if (eY5bX.zDWsfFRp()) {
                eY5bX.q1ORKN(4);
                if (eY5bX.zDWsfFRp()) {
                    eY5bX.q1ORKN(24);
                }
            }
            if (eY5bX.zDWsfFRp()) {
                eY5bX.oZ7qYn();
                eY5bX.oZ7qYn();
            }
            eY5bX.qLLw0g();
            if (eY5bX.zDWsfFRp()) {
                iOZ7qYn4 *= 2;
            }
        }
        return new MY3jR(iIvfTYNl2, zZDWsfFRp, iIvfTYNl3, i12, iArr, iIvfTYNl4, iOZ7qYn, i17, iOZ7qYn4, f10);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:62:0x010b  */
    /* JADX WARN: Code duplicated, block: B:64:0x010f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0112  */
    /* JADX WARN: Code duplicated, block: B:68:0x0119  */
    /* JADX WARN: Code duplicated, block: B:77:0x0142  */
    /* JADX WARN: Code duplicated, block: B:81:0x0155  */
    /* JADX WARN: Code duplicated, block: B:83:0x015a  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x010b, please report this as an issue */
    /*  JADX ERROR: StackOverflowError in pass: IfRegionVisitor
        java.lang.StackOverflowError
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1755)
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1743)
        	at jadx.core.dex.instructions.args.SSAVar.removeUse(SSAVar.java:139)
        	at jadx.core.dex.instructions.args.SSAVar.use(SSAVar.java:132)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:514)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:96)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:100)
        */
    public static t3jmd7k.H8UuVVi.RFQ3AA8 uTIfLNK0(byte[] r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t3jmd7k.H8UuVVi.uTIfLNK0(byte[], int, int):t3jmd7k.H8UuVVi$RFQ3AA8");
    }

    public static void uYRSwDm(EY5bX eY5bX) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (eY5bX.zDWsfFRp()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        eY5bX.dUI84();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        eY5bX.dUI84();
                    }
                } else {
                    eY5bX.oZ7qYn();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    public static void yxejkub(EY5bX eY5bX, int i10) {
        int iDUI84 = 8;
        int i11 = 8;
        for (int i12 = 0; i12 < i10; i12++) {
            if (iDUI84 != 0) {
                iDUI84 = ((eY5bX.dUI84() + i11) + 256) % 256;
            }
            if (iDUI84 != 0) {
                i11 = iDUI84;
            }
        }
    }

    public static int zDWsfFRp(byte[] bArr, int i10, int i11) {
        while (i10 < i11 - 2) {
            if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static AAnYcst zPJpxWz(byte[] bArr, int i10, int i11) {
        return qLLw0g(bArr, i10 + 1, i11);
    }
}
