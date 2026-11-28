package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Wg91SLQ {
    public static final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static int zPJpxWz(ByteBuffer byteBuffer, int i10, int i11) {
            int iQ1ORKN = i10 + Wg91SLQ.q1ORKN(byteBuffer, i10, i11);
            while (iQ1ORKN < i11) {
                int i12 = iQ1ORKN + 1;
                byte b10 = byteBuffer.get(iQ1ORKN);
                if (b10 >= 0) {
                    iQ1ORKN = i12;
                } else if (b10 < -32) {
                    if (i12 >= i11) {
                        return b10;
                    }
                    if (b10 < -62 || byteBuffer.get(i12) > -65) {
                        return -1;
                    }
                    iQ1ORKN += 2;
                } else {
                    if (b10 >= -16) {
                        if (i12 >= i11 - 2) {
                            return Wg91SLQ.mTWLV(byteBuffer, b10, i12, i11 - i12);
                        }
                        int i13 = iQ1ORKN + 2;
                        byte b11 = byteBuffer.get(i12);
                        if (b11 <= -65 && (((b10 << 28) + (b11 + 112)) >> 30) == 0) {
                            int i14 = iQ1ORKN + 3;
                            if (byteBuffer.get(i13) <= -65) {
                                iQ1ORKN += 4;
                                if (byteBuffer.get(i14) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i12 >= i11 - 1) {
                        return Wg91SLQ.mTWLV(byteBuffer, b10, i12, i11 - i12);
                    }
                    int i15 = iQ1ORKN + 2;
                    byte b12 = byteBuffer.get(i12);
                    if (b12 > -65 || ((b10 == -32 && b12 < -96) || ((b10 == -19 && b12 >= -96) || byteBuffer.get(i15) > -65))) {
                        return -1;
                    }
                    iQ1ORKN += 3;
                }
            }
            return 0;
        }

        public abstract String aXYSYCVY(byte[] bArr, int i10, int i11);

        public final boolean dUI84(byte[] bArr, int i10, int i11) {
            return rjljd6i(0, bArr, i10, i11) == 0;
        }

        public final String eLbhX59K(ByteBuffer byteBuffer, int i10, int i11) throws PGzD6265 {
            if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = byteBuffer.get(i10);
                if (!MY3jR.uYRSwDm(b10)) {
                    break;
                }
                i10++;
                MY3jR.rjljd6i(b10, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte b11 = byteBuffer.get(i10);
                if (MY3jR.uYRSwDm(b11)) {
                    int i16 = i14 + 1;
                    MY3jR.rjljd6i(b11, cArr, i14);
                    int i17 = i15;
                    while (i17 < i12) {
                        byte b12 = byteBuffer.get(i17);
                        if (!MY3jR.uYRSwDm(b12)) {
                            break;
                        }
                        i17++;
                        MY3jR.rjljd6i(b12, cArr, i16);
                        i16++;
                    }
                    i14 = i16;
                    i10 = i17;
                } else if (MY3jR.mTWLV(b11)) {
                    if (i15 >= i12) {
                        throw PGzD6265.invalidUtf8();
                    }
                    i10 += 2;
                    MY3jR.qLLw0g(b11, byteBuffer.get(i15), cArr, i14);
                    i14++;
                } else if (MY3jR.yxejkub(b11)) {
                    if (i15 >= i12 - 1) {
                        throw PGzD6265.invalidUtf8();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    MY3jR.zPJpxWz(b11, byteBuffer.get(i15), byteBuffer.get(i18), cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw PGzD6265.invalidUtf8();
                    }
                    byte b13 = byteBuffer.get(i15);
                    int i19 = i10 + 3;
                    byte b14 = byteBuffer.get(i10 + 2);
                    i10 += 4;
                    MY3jR.oZ7qYn(b11, b13, b14, byteBuffer.get(i19), cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        public final String eszJ2B0a(ByteBuffer byteBuffer, int i10, int i11) {
            if (byteBuffer.hasArray()) {
                return aXYSYCVY(byteBuffer.array(), byteBuffer.arrayOffset() + i10, i11);
            }
            return byteBuffer.isDirect() ? zDWsfFRp(byteBuffer, i10, i11) : eLbhX59K(byteBuffer, i10, i11);
        }

        public abstract int ivfTYNl(CharSequence charSequence, byte[] bArr, int i10, int i11);

        public final int oZ7qYn(int i10, ByteBuffer byteBuffer, int i11, int i12) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? q1ORKN(i10, byteBuffer, i11, i12) : qLLw0g(i10, byteBuffer, i11, i12);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return rjljd6i(i10, byteBuffer.array(), i11 + iArrayOffset, iArrayOffset + i12);
        }

        public final boolean osx7Pl0E(ByteBuffer byteBuffer, int i10, int i11) {
            return oZ7qYn(0, byteBuffer, i10, i11) == 0;
        }

        public abstract int q1ORKN(int i10, ByteBuffer byteBuffer, int i11, int i12);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int qLLw0g(int r7, java.nio.ByteBuffer r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L92
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1e
                r7 = -62
                if (r0 < r7) goto L1d
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
                goto L1d
            L1a:
                r9 = r7
                goto L92
            L1d:
                return r2
            L1e:
                r4 = -16
                if (r0 >= r4) goto L4f
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L38
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r7 < r10) goto L35
                int r7 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.eszJ2B0a(r0, r9)
                return r7
            L35:
                r5 = r9
                r9 = r7
                r7 = r5
            L38:
                if (r7 > r3) goto L4e
                r4 = -96
                if (r0 != r1) goto L40
                if (r7 < r4) goto L4e
            L40:
                r1 = -19
                if (r0 != r1) goto L46
                if (r7 >= r4) goto L4e
            L46:
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
            L4e:
                return r2
            L4f:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L64
                int r7 = r9 + 1
                byte r1 = r8.get(r9)
                if (r7 < r10) goto L62
                int r7 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.eszJ2B0a(r0, r1)
                return r7
            L62:
                r9 = 0
                goto L6a
            L64:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L6a:
                if (r9 != 0) goto L7c
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r9 < r10) goto L79
                int r7 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.aXYSYCVY(r0, r1, r7)
                return r7
            L79:
                r5 = r9
                r9 = r7
                r7 = r5
            L7c:
                if (r1 > r3) goto L91
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L91
                if (r9 > r3) goto L91
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r7 <= r3) goto L92
            L91:
                return r2
            L92:
                int r7 = zPJpxWz(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst.qLLw0g(int, java.nio.ByteBuffer, int, int):int");
        }

        public abstract int rjljd6i(int i10, byte[] bArr, int i11, int i12);

        public abstract String zDWsfFRp(ByteBuffer byteBuffer, int i10, int i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends IllegalArgumentException {
        public LNd998w(int i10, int i11) {
            super("Unpaired surrogate at index " + i10 + " of " + i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static int jAM6dcNA(byte b10) {
            return b10 & 63;
        }

        public static boolean mTWLV(byte b10) {
            return b10 < -32;
        }

        public static void oZ7qYn(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws PGzD6265 {
            if (uTIfLNK0(b11) || (((b10 << 28) + (b11 + 112)) >> 30) != 0 || uTIfLNK0(b12) || uTIfLNK0(b13)) {
                throw PGzD6265.invalidUtf8();
            }
            int iJAM6dcNA = ((b10 & 7) << 18) | (jAM6dcNA(b11) << 12) | (jAM6dcNA(b12) << 6) | jAM6dcNA(b13);
            cArr[i10] = q1ORKN(iJAM6dcNA);
            cArr[i10 + 1] = rJCQt16(iJAM6dcNA);
        }

        public static char q1ORKN(int i10) {
            return (char) ((i10 >>> 10) + 55232);
        }

        public static void qLLw0g(byte b10, byte b11, char[] cArr, int i10) throws PGzD6265 {
            if (b10 < -62 || uTIfLNK0(b11)) {
                throw PGzD6265.invalidUtf8();
            }
            cArr[i10] = (char) (((b10 & 31) << 6) | jAM6dcNA(b11));
        }

        public static char rJCQt16(int i10) {
            return (char) ((i10 & 1023) + 56320);
        }

        public static void rjljd6i(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        public static boolean uTIfLNK0(byte b10) {
            return b10 > -65;
        }

        public static boolean uYRSwDm(byte b10) {
            return b10 >= 0;
        }

        public static boolean yxejkub(byte b10) {
            return b10 < -16;
        }

        public static void zPJpxWz(byte b10, byte b11, byte b12, char[] cArr, int i10) throws PGzD6265 {
            if (uTIfLNK0(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || uTIfLNK0(b12)))) {
                throw PGzD6265.invalidUtf8();
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | (jAM6dcNA(b11) << 6) | jAM6dcNA(b12));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AAnYcst {
        public static int jAM6dcNA(long j10, int i10, int i11) {
            if (i11 == 0) {
                return Wg91SLQ.uTIfLNK0(i10);
            }
            if (i11 == 1) {
                return Wg91SLQ.uYRSwDm(i10, AjKBk.n84TFkA9(j10));
            }
            if (i11 == 2) {
                return Wg91SLQ.yxejkub(i10, AjKBk.n84TFkA9(j10), AjKBk.n84TFkA9(j10 + 1));
            }
            throw new AssertionError();
        }

        public static int mTWLV(long j10, int i10) {
            if (i10 < 16) {
                return 0;
            }
            int i11 = 8 - (((int) j10) & 7);
            int i12 = i11;
            while (i12 > 0) {
                long j11 = 1 + j10;
                if (AjKBk.n84TFkA9(j10) < 0) {
                    return i11 - i12;
                }
                i12--;
                j10 = j11;
            }
            int i13 = i10 - i11;
            while (i13 >= 8 && (AjKBk.nyeBEo(j10) & (-9187201950435737472L)) == 0) {
                j10 += 8;
                i13 -= 8;
            }
            return i10 - i13;
        }

        public static int rJCQt16(byte[] bArr, long j10, int i10) {
            int i11 = 0;
            if (i10 < 16) {
                return 0;
            }
            while (i11 < i10) {
                long j11 = 1 + j10;
                if (AjKBk.bsO5Vo(bArr, j10) < 0) {
                    return i11;
                }
                i11++;
                j10 = j11;
            }
            return i10;
        }

        public static int rtsRj(byte[] bArr, int i10, long j10, int i11) {
            if (i11 == 0) {
                return Wg91SLQ.uTIfLNK0(i10);
            }
            if (i11 == 1) {
                return Wg91SLQ.uYRSwDm(i10, AjKBk.bsO5Vo(bArr, j10));
            }
            if (i11 == 2) {
                return Wg91SLQ.yxejkub(i10, AjKBk.bsO5Vo(bArr, j10), AjKBk.bsO5Vo(bArr, j10 + 1));
            }
            throw new AssertionError();
        }

        public static boolean uTIfLNK0() {
            return AjKBk.z3luKc() && AjKBk.egsKh();
        }

        public static int uYRSwDm(long j10, int i10) {
            int iMTWLV = mTWLV(j10, i10);
            long j11 = j10 + ((long) iMTWLV);
            int i11 = i10 - iMTWLV;
            while (true) {
                byte bN84TFkA9 = 0;
                while (i11 > 0) {
                    long j12 = j11 + 1;
                    bN84TFkA9 = AjKBk.n84TFkA9(j11);
                    if (bN84TFkA9 < 0) {
                        j11 = j12;
                        break;
                    }
                    i11--;
                    j11 = j12;
                }
                if (i11 == 0) {
                    return 0;
                }
                int i12 = i11 - 1;
                if (bN84TFkA9 < -32) {
                    if (i12 == 0) {
                        return bN84TFkA9;
                    }
                    i11 -= 2;
                    if (bN84TFkA9 >= -62) {
                        long j13 = 1 + j11;
                        if (AjKBk.n84TFkA9(j11) <= -65) {
                            j11 = j13;
                        }
                    }
                    return -1;
                }
                if (bN84TFkA9 >= -16) {
                    if (i12 < 3) {
                        return jAM6dcNA(j11, bN84TFkA9, i12);
                    }
                    i11 -= 4;
                    long j14 = 1 + j11;
                    byte bN84TFkA10 = AjKBk.n84TFkA9(j11);
                    if (bN84TFkA10 <= -65 && (((bN84TFkA9 << 28) + (bN84TFkA10 + 112)) >> 30) == 0) {
                        long j15 = 2 + j11;
                        if (AjKBk.n84TFkA9(j14) <= -65) {
                            j11 += 3;
                            if (AjKBk.n84TFkA9(j15) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i12 < 2) {
                    return jAM6dcNA(j11, bN84TFkA9, i12);
                }
                i11 -= 3;
                long j16 = 1 + j11;
                byte bN84TFkA11 = AjKBk.n84TFkA9(j11);
                if (bN84TFkA11 <= -65 && ((bN84TFkA9 != -32 || bN84TFkA11 >= -96) && (bN84TFkA9 != -19 || bN84TFkA11 < -96))) {
                    j11 += 2;
                    if (AjKBk.n84TFkA9(j16) > -65) {
                    }
                }
                return -1;
            }
        }

        public static int yxejkub(byte[] bArr, long j10, int i10) {
            int iRJCQt16 = rJCQt16(bArr, j10, i10);
            int i11 = i10 - iRJCQt16;
            long j11 = j10 + ((long) iRJCQt16);
            while (true) {
                byte bBsO5Vo = 0;
                while (i11 > 0) {
                    long j12 = j11 + 1;
                    bBsO5Vo = AjKBk.bsO5Vo(bArr, j11);
                    if (bBsO5Vo < 0) {
                        j11 = j12;
                        break;
                    }
                    i11--;
                    j11 = j12;
                }
                if (i11 == 0) {
                    return 0;
                }
                int i12 = i11 - 1;
                if (bBsO5Vo < -32) {
                    if (i12 == 0) {
                        return bBsO5Vo;
                    }
                    i11 -= 2;
                    if (bBsO5Vo >= -62) {
                        long j13 = 1 + j11;
                        if (AjKBk.bsO5Vo(bArr, j11) <= -65) {
                            j11 = j13;
                        }
                    }
                    return -1;
                }
                if (bBsO5Vo >= -16) {
                    if (i12 < 3) {
                        return rtsRj(bArr, bBsO5Vo, j11, i12);
                    }
                    i11 -= 4;
                    long j14 = 1 + j11;
                    byte bBsO5Vo2 = AjKBk.bsO5Vo(bArr, j11);
                    if (bBsO5Vo2 <= -65 && (((bBsO5Vo << 28) + (bBsO5Vo2 + 112)) >> 30) == 0) {
                        long j15 = 2 + j11;
                        if (AjKBk.bsO5Vo(bArr, j14) <= -65) {
                            j11 += 3;
                            if (AjKBk.bsO5Vo(bArr, j15) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i12 < 2) {
                    return rtsRj(bArr, bBsO5Vo, j11, i12);
                }
                i11 -= 3;
                long j16 = 1 + j11;
                byte bBsO5Vo3 = AjKBk.bsO5Vo(bArr, j11);
                if (bBsO5Vo3 <= -65 && ((bBsO5Vo != -32 || bBsO5Vo3 >= -96) && (bBsO5Vo != -19 || bBsO5Vo3 < -96))) {
                    j11 += 2;
                    if (AjKBk.bsO5Vo(bArr, j16) > -65) {
                    }
                }
                return -1;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        public String aXYSYCVY(byte[] bArr, int i10, int i11) throws PGzD6265 {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte bBsO5Vo = AjKBk.bsO5Vo(bArr, i10);
                if (!MY3jR.uYRSwDm(bBsO5Vo)) {
                    break;
                }
                i10++;
                MY3jR.rjljd6i(bBsO5Vo, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte bBsO5Vo2 = AjKBk.bsO5Vo(bArr, i10);
                if (MY3jR.uYRSwDm(bBsO5Vo2)) {
                    int i16 = i14 + 1;
                    MY3jR.rjljd6i(bBsO5Vo2, cArr, i14);
                    while (i15 < i12) {
                        byte bBsO5Vo3 = AjKBk.bsO5Vo(bArr, i15);
                        if (!MY3jR.uYRSwDm(bBsO5Vo3)) {
                            break;
                        }
                        i15++;
                        MY3jR.rjljd6i(bBsO5Vo3, cArr, i16);
                        i16++;
                    }
                    i14 = i16;
                    i10 = i15;
                } else if (MY3jR.mTWLV(bBsO5Vo2)) {
                    if (i15 >= i12) {
                        throw PGzD6265.invalidUtf8();
                    }
                    i10 += 2;
                    MY3jR.qLLw0g(bBsO5Vo2, AjKBk.bsO5Vo(bArr, i15), cArr, i14);
                    i14++;
                } else if (MY3jR.yxejkub(bBsO5Vo2)) {
                    if (i15 >= i12 - 1) {
                        throw PGzD6265.invalidUtf8();
                    }
                    int i17 = i10 + 2;
                    i10 += 3;
                    MY3jR.zPJpxWz(bBsO5Vo2, AjKBk.bsO5Vo(bArr, i15), AjKBk.bsO5Vo(bArr, i17), cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw PGzD6265.invalidUtf8();
                    }
                    byte bBsO5Vo4 = AjKBk.bsO5Vo(bArr, i15);
                    int i18 = i10 + 3;
                    byte bBsO5Vo5 = AjKBk.bsO5Vo(bArr, i10 + 2);
                    i10 += 4;
                    MY3jR.oZ7qYn(bBsO5Vo2, bBsO5Vo4, bBsO5Vo5, AjKBk.bsO5Vo(bArr, i18), cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        public int ivfTYNl(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            long j10;
            long j11;
            long j12;
            int i12;
            char cCharAt;
            long j13 = i10;
            long j14 = ((long) i11) + j13;
            int length = charSequence.length();
            if (length > i11 || bArr.length - i11 < i10) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i10 + i11));
            }
            int i13 = 0;
            while (true) {
                j10 = 1;
                if (i13 >= length || (cCharAt = charSequence.charAt(i13)) >= 128) {
                    break;
                }
                AjKBk.sgXstV(bArr, j13, (byte) cCharAt);
                i13++;
                j13 = 1 + j13;
            }
            if (i13 == length) {
                return (int) j13;
            }
            while (i13 < length) {
                char cCharAt2 = charSequence.charAt(i13);
                if (cCharAt2 < 128 && j13 < j14) {
                    AjKBk.sgXstV(bArr, j13, (byte) cCharAt2);
                    j12 = j14;
                    j11 = j10;
                    j13 += j10;
                } else if (cCharAt2 >= 2048 || j13 > j14 - 2) {
                    j11 = j10;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j13 > j14 - 3) {
                        j12 = j14;
                        if (j13 > j12 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i13 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i12)))) {
                                throw new LNd998w(i13, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j13);
                        }
                        int i14 = i13 + 1;
                        if (i14 != length) {
                            char cCharAt3 = charSequence.charAt(i14);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                AjKBk.sgXstV(bArr, j13, (byte) ((codePoint >>> 18) | 240));
                                AjKBk.sgXstV(bArr, j13 + j11, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j15 = j13 + 3;
                                AjKBk.sgXstV(bArr, j13 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j13 += 4;
                                AjKBk.sgXstV(bArr, j15, (byte) ((codePoint & 63) | 128));
                                i13 = i14;
                            } else {
                                i13 = i14;
                            }
                        }
                        throw new LNd998w(i13 - 1, length);
                    }
                    AjKBk.sgXstV(bArr, j13, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j16 = j13 + 2;
                    j12 = j14;
                    AjKBk.sgXstV(bArr, j13 + j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j13 += 3;
                    AjKBk.sgXstV(bArr, j16, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j11 = j10;
                    long j17 = j13 + j11;
                    AjKBk.sgXstV(bArr, j13, (byte) ((cCharAt2 >>> 6) | 960));
                    j13 += 2;
                    AjKBk.sgXstV(bArr, j17, (byte) ((cCharAt2 & '?') | 128));
                    j12 = j14;
                }
                i13++;
                j10 = j11;
                j14 = j12;
            }
            return (int) j13;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r0) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r0) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AjKBk.n84TFkA9(r0) > (-65)) goto L57;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int q1ORKN(int r10, java.nio.ByteBuffer r11, int r12, int r13) {
            /*
                Method dump skipped, instruction units count: 205
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Wg91SLQ.N1vNRFSd.q1ORKN(int, java.nio.ByteBuffer, int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AjKBk.bsO5Vo(r12, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AjKBk.bsO5Vo(r12, r0) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int rjljd6i(int r11, byte[] r12, int r13, int r14) {
            /*
                r10 = this;
                r0 = r13 | r14
                int r1 = r12.length
                int r1 = r1 - r14
                r0 = r0 | r1
                if (r0 < 0) goto La8
                long r0 = (long) r13
                long r13 = (long) r14
                if (r11 == 0) goto La1
                int r2 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
                if (r2 < 0) goto L10
                return r11
            L10:
                byte r2 = (byte) r11
                r3 = -32
                r4 = -1
                r5 = -65
                r6 = 1
                if (r2 >= r3) goto L2a
                r11 = -62
                if (r2 < r11) goto L29
                long r6 = r6 + r0
                byte r11 = com.google.crypto.tink.shaded.protobuf.AjKBk.bsO5Vo(r12, r0)
                if (r11 <= r5) goto L26
                goto L29
            L26:
                r0 = r6
                goto La1
            L29:
                return r4
            L2a:
                r8 = -16
                if (r2 >= r8) goto L5e
                int r11 = r11 >> 8
                int r11 = ~r11
                byte r11 = (byte) r11
                if (r11 != 0) goto L44
                long r8 = r0 + r6
                byte r11 = com.google.crypto.tink.shaded.protobuf.AjKBk.bsO5Vo(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L43
                int r11 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.eszJ2B0a(r2, r11)
                return r11
            L43:
                r0 = r8
            L44:
                if (r11 > r5) goto L5d
                r8 = -96
                if (r2 != r3) goto L4c
                if (r11 < r8) goto L5d
            L4c:
                r3 = -19
                if (r2 != r3) goto L52
                if (r11 >= r8) goto L5d
            L52:
                long r2 = r0 + r6
                byte r11 = com.google.crypto.tink.shaded.protobuf.AjKBk.bsO5Vo(r12, r0)
                if (r11 <= r5) goto L5b
                goto L5d
            L5b:
                r0 = r2
                goto La1
            L5d:
                return r4
            L5e:
                int r3 = r11 >> 8
                int r3 = ~r3
                byte r3 = (byte) r3
                if (r3 != 0) goto L76
                long r8 = r0 + r6
                byte r3 = com.google.crypto.tink.shaded.protobuf.AjKBk.bsO5Vo(r12, r0)
                int r11 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r11 < 0) goto L73
                int r11 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.eszJ2B0a(r2, r3)
                return r11
            L73:
                r11 = 0
                r0 = r8
                goto L79
            L76:
                int r11 = r11 >> 16
                byte r11 = (byte) r11
            L79:
                if (r11 != 0) goto L8b
                long r8 = r0 + r6
                byte r11 = com.google.crypto.tink.shaded.protobuf.AjKBk.bsO5Vo(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L8a
                int r11 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.aXYSYCVY(r2, r3, r11)
                return r11
            L8a:
                r0 = r8
            L8b:
                if (r3 > r5) goto La0
                int r2 = r2 << 28
                int r3 = r3 + 112
                int r2 = r2 + r3
                int r2 = r2 >> 30
                if (r2 != 0) goto La0
                if (r11 > r5) goto La0
                long r2 = r0 + r6
                byte r11 = com.google.crypto.tink.shaded.protobuf.AjKBk.bsO5Vo(r12, r0)
                if (r11 <= r5) goto L5b
            La0:
                return r4
            La1:
                long r13 = r13 - r0
                int r11 = (int) r13
                int r11 = yxejkub(r12, r0, r11)
                return r11
            La8:
                java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
                int r12 = r12.length
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
                java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
                java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r14}
                java.lang.String r13 = "Array length=%d, index=%d, limit=%d"
                java.lang.String r12 = java.lang.String.format(r13, r12)
                r11.<init>(r12)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Wg91SLQ.N1vNRFSd.rjljd6i(int, byte[], int, int):int");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        public String zDWsfFRp(ByteBuffer byteBuffer, int i10, int i11) throws PGzD6265 {
            if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            long jRjljd6i = AjKBk.rjljd6i(byteBuffer) + ((long) i10);
            long j10 = ((long) i11) + jRjljd6i;
            char[] cArr = new char[i11];
            int i12 = 0;
            while (jRjljd6i < j10) {
                byte bN84TFkA9 = AjKBk.n84TFkA9(jRjljd6i);
                if (!MY3jR.uYRSwDm(bN84TFkA9)) {
                    break;
                }
                jRjljd6i++;
                MY3jR.rjljd6i(bN84TFkA9, cArr, i12);
                i12++;
            }
            int i13 = i12;
            while (jRjljd6i < j10) {
                long j11 = jRjljd6i + 1;
                byte bN84TFkA10 = AjKBk.n84TFkA9(jRjljd6i);
                if (MY3jR.uYRSwDm(bN84TFkA10)) {
                    int i14 = i13 + 1;
                    MY3jR.rjljd6i(bN84TFkA10, cArr, i13);
                    long j12 = j11;
                    while (j12 < j10) {
                        byte bN84TFkA11 = AjKBk.n84TFkA9(j12);
                        if (!MY3jR.uYRSwDm(bN84TFkA11)) {
                            break;
                        }
                        j12++;
                        MY3jR.rjljd6i(bN84TFkA11, cArr, i14);
                        i14++;
                    }
                    i13 = i14;
                    jRjljd6i = j12;
                } else if (MY3jR.mTWLV(bN84TFkA10)) {
                    if (j11 >= j10) {
                        throw PGzD6265.invalidUtf8();
                    }
                    jRjljd6i += 2;
                    MY3jR.qLLw0g(bN84TFkA10, AjKBk.n84TFkA9(j11), cArr, i13);
                    i13++;
                } else if (MY3jR.yxejkub(bN84TFkA10)) {
                    if (j11 >= j10 - 1) {
                        throw PGzD6265.invalidUtf8();
                    }
                    long j13 = 2 + jRjljd6i;
                    jRjljd6i += 3;
                    MY3jR.zPJpxWz(bN84TFkA10, AjKBk.n84TFkA9(j11), AjKBk.n84TFkA9(j13), cArr, i13);
                    i13++;
                } else {
                    if (j11 >= j10 - 2) {
                        throw PGzD6265.invalidUtf8();
                    }
                    byte bN84TFkA12 = AjKBk.n84TFkA9(j11);
                    long j14 = jRjljd6i + 3;
                    byte bN84TFkA13 = AjKBk.n84TFkA9(2 + jRjljd6i);
                    jRjljd6i += 4;
                    MY3jR.oZ7qYn(bN84TFkA10, bN84TFkA12, bN84TFkA13, AjKBk.n84TFkA9(j14), cArr, i13);
                    i13 += 2;
                }
            }
            return new String(cArr, 0, i13);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public static int uTIfLNK0(byte[] bArr, int i10, int i11) {
            while (i10 < i11 && bArr[i10] >= 0) {
                i10++;
            }
            if (i10 >= i11) {
                return 0;
            }
            return uYRSwDm(bArr, i10, i11);
        }

        public static int uYRSwDm(byte[] bArr, int i10, int i11) {
            while (i10 < i11) {
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 < 0) {
                    if (b10 < -32) {
                        if (i12 >= i11) {
                            return b10;
                        }
                        if (b10 >= -62) {
                            i10 += 2;
                            if (bArr[i12] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b10 >= -16) {
                        if (i12 >= i11 - 2) {
                            return Wg91SLQ.rJCQt16(bArr, i12, i11);
                        }
                        int i13 = i10 + 2;
                        byte b11 = bArr[i12];
                        if (b11 <= -65 && (((b10 << 28) + (b11 + 112)) >> 30) == 0) {
                            int i14 = i10 + 3;
                            if (bArr[i13] <= -65) {
                                i10 += 4;
                                if (bArr[i14] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i12 >= i11 - 1) {
                        return Wg91SLQ.rJCQt16(bArr, i12, i11);
                    }
                    int i15 = i10 + 2;
                    byte b12 = bArr[i12];
                    if (b12 <= -65 && ((b10 != -32 || b12 >= -96) && (b10 != -19 || b12 < -96))) {
                        i10 += 3;
                        if (bArr[i15] > -65) {
                        }
                    }
                    return -1;
                }
                i10 = i12;
            }
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        public String aXYSYCVY(byte[] bArr, int i10, int i11) throws PGzD6265 {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = bArr[i10];
                if (!MY3jR.uYRSwDm(b10)) {
                    break;
                }
                i10++;
                MY3jR.rjljd6i(b10, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte b11 = bArr[i10];
                if (MY3jR.uYRSwDm(b11)) {
                    int i16 = i14 + 1;
                    MY3jR.rjljd6i(b11, cArr, i14);
                    int i17 = i15;
                    while (i17 < i12) {
                        byte b12 = bArr[i17];
                        if (!MY3jR.uYRSwDm(b12)) {
                            break;
                        }
                        i17++;
                        MY3jR.rjljd6i(b12, cArr, i16);
                        i16++;
                    }
                    i14 = i16;
                    i10 = i17;
                } else if (MY3jR.mTWLV(b11)) {
                    if (i15 >= i12) {
                        throw PGzD6265.invalidUtf8();
                    }
                    i10 += 2;
                    MY3jR.qLLw0g(b11, bArr[i15], cArr, i14);
                    i14++;
                } else if (MY3jR.yxejkub(b11)) {
                    if (i15 >= i12 - 1) {
                        throw PGzD6265.invalidUtf8();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    MY3jR.zPJpxWz(b11, bArr[i15], bArr[i18], cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw PGzD6265.invalidUtf8();
                    }
                    byte b13 = bArr[i15];
                    int i19 = i10 + 3;
                    byte b14 = bArr[i10 + 2];
                    i10 += 4;
                    MY3jR.oZ7qYn(b11, b13, b14, bArr[i19], cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        public int ivfTYNl(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            int i12;
            int i13;
            char cCharAt;
            int length = charSequence.length();
            int i14 = i11 + i10;
            int i15 = 0;
            while (i15 < length && (i13 = i15 + i10) < i14 && (cCharAt = charSequence.charAt(i15)) < 128) {
                bArr[i13] = (byte) cCharAt;
                i15++;
            }
            if (i15 == length) {
                return i10 + length;
            }
            int i16 = i10 + i15;
            while (i15 < length) {
                char cCharAt2 = charSequence.charAt(i15);
                if (cCharAt2 < 128 && i16 < i14) {
                    bArr[i16] = (byte) cCharAt2;
                    i16++;
                } else if (cCharAt2 < 2048 && i16 <= i14 - 2) {
                    int i17 = i16 + 1;
                    bArr[i16] = (byte) ((cCharAt2 >>> 6) | 960);
                    i16 += 2;
                    bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i16 > i14 - 3) {
                        if (i16 > i14 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i15 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i12)))) {
                                throw new LNd998w(i15, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i16);
                        }
                        int i18 = i15 + 1;
                        if (i18 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i18);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i19 = i16 + 3;
                                bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i16 += 4;
                                bArr[i19] = (byte) ((codePoint & 63) | 128);
                                i15 = i18;
                            } else {
                                i15 = i18;
                            }
                        }
                        throw new LNd998w(i15 - 1, length);
                    }
                    bArr[i16] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i20 = i16 + 2;
                    bArr[i16 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i16 += 3;
                    bArr[i20] = (byte) ((cCharAt2 & '?') | 128);
                }
                i15++;
            }
            return i16;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        public int q1ORKN(int i10, ByteBuffer byteBuffer, int i11, int i12) {
            return qLLw0g(i10, byteBuffer, i11, i12);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int rjljd6i(int r7, byte[] r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L86
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1c
                r7 = -62
                if (r0 < r7) goto L1b
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
                goto L1b
            L18:
                r9 = r7
                goto L86
            L1b:
                return r2
            L1c:
                r4 = -16
                if (r0 >= r4) goto L49
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L34
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r7 < r10) goto L31
                int r7 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.eszJ2B0a(r0, r9)
                return r7
            L31:
                r5 = r9
                r9 = r7
                r7 = r5
            L34:
                if (r7 > r3) goto L48
                r4 = -96
                if (r0 != r1) goto L3c
                if (r7 < r4) goto L48
            L3c:
                r1 = -19
                if (r0 != r1) goto L42
                if (r7 >= r4) goto L48
            L42:
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
            L48:
                return r2
            L49:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L5c
                int r7 = r9 + 1
                r1 = r8[r9]
                if (r7 < r10) goto L5a
                int r7 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.eszJ2B0a(r0, r1)
                return r7
            L5a:
                r9 = 0
                goto L62
            L5c:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L62:
                if (r9 != 0) goto L72
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r9 < r10) goto L6f
                int r7 = com.google.crypto.tink.shaded.protobuf.Wg91SLQ.aXYSYCVY(r0, r1, r7)
                return r7
            L6f:
                r5 = r9
                r9 = r7
                r7 = r5
            L72:
                if (r1 > r3) goto L85
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L85
                if (r9 > r3) goto L85
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r7 <= r3) goto L86
            L85:
                return r2
            L86:
                int r7 = uTIfLNK0(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Wg91SLQ.RFQ3AA8.rjljd6i(int, byte[], int, int):int");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Wg91SLQ.AAnYcst
        public String zDWsfFRp(ByteBuffer byteBuffer, int i10, int i11) {
            return eLbhX59K(byteBuffer, i10, i11);
        }
    }

    static {
        eszJ2B0a = (!N1vNRFSd.uTIfLNK0() || com.google.crypto.tink.shaded.protobuf.LNd998w.eLbhX59K()) ? new RFQ3AA8() : new N1vNRFSd();
    }

    public static int bsO5Vo(int i10, byte[] bArr, int i11, int i12) {
        return eszJ2B0a.rjljd6i(i10, bArr, i11, i12);
    }

    public static String dUI84(ByteBuffer byteBuffer, int i10, int i11) {
        return eszJ2B0a.eszJ2B0a(byteBuffer, i10, i11);
    }

    public static boolean jAM6dcNA(ByteBuffer byteBuffer) {
        return eszJ2B0a.osx7Pl0E(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    public static int mTWLV(ByteBuffer byteBuffer, int i10, int i11, int i12) {
        if (i12 == 0) {
            return uTIfLNK0(i10);
        }
        if (i12 == 1) {
            return uYRSwDm(i10, byteBuffer.get(i11));
        }
        if (i12 == 2) {
            return yxejkub(i10, byteBuffer.get(i11), byteBuffer.get(i11 + 1));
        }
        throw new AssertionError();
    }

    public static int n84TFkA9(int i10, ByteBuffer byteBuffer, int i11, int i12) {
        return eszJ2B0a.oZ7qYn(i10, byteBuffer, i11, i12);
    }

    public static String oZ7qYn(byte[] bArr, int i10, int i11) {
        return eszJ2B0a.aXYSYCVY(bArr, i10, i11);
    }

    public static boolean oyaOvpOs(byte[] bArr, int i10, int i11) {
        return eszJ2B0a.dUI84(bArr, i10, i11);
    }

    public static int q1ORKN(ByteBuffer byteBuffer, int i10, int i11) {
        int i12 = i11 - 7;
        int i13 = i10;
        while (i13 < i12 && (byteBuffer.getLong(i13) & (-9187201950435737472L)) == 0) {
            i13 += 8;
        }
        return i13 - i10;
    }

    public static int qLLw0g(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt < 2048) {
                i11 += (127 - cCharAt) >>> 31;
            } else {
                i11 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i10) < 65536) {
                        throw new LNd998w(i10, length);
                    }
                    i10++;
                }
            }
            i10++;
        }
        return i11;
    }

    public static int rJCQt16(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            return uTIfLNK0(b10);
        }
        if (i12 == 1) {
            return uYRSwDm(b10, bArr[i10]);
        }
        if (i12 == 2) {
            return yxejkub(b10, bArr[i10], bArr[i10 + 1]);
        }
        throw new AssertionError();
    }

    public static int rjljd6i(CharSequence charSequence, byte[] bArr, int i10, int i11) {
        return eszJ2B0a.ivfTYNl(charSequence, bArr, i10, i11);
    }

    public static boolean rtsRj(byte[] bArr) {
        return eszJ2B0a.dUI84(bArr, 0, bArr.length);
    }

    public static int uTIfLNK0(int i10) {
        if (i10 > -12) {
            return -1;
        }
        return i10;
    }

    public static int uYRSwDm(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    public static int yxejkub(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }

    public static int zPJpxWz(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length && charSequence.charAt(i10) < 128) {
            i10++;
        }
        int iQLLw0g = length;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt >= 2048) {
                iQLLw0g += qLLw0g(charSequence, i10);
                break;
            }
            iQLLw0g += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (iQLLw0g >= length) {
            return iQLLw0g;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iQLLw0g) + 4294967296L));
    }
}
