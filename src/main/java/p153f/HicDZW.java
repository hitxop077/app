package p153f;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW implements VI3TfJlk {
    public static final int[] eLbhX59K = uTIfLNK0(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});
    public final int aXYSYCVY;
    public int[] eszJ2B0a;

    public HicDZW(byte[] bArr, int i10) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.eszJ2B0a = uTIfLNK0(bArr);
        this.aXYSYCVY = i10;
    }

    public static void q1ORKN(int[] iArr) {
        for (int i10 = 0; i10 < 10; i10++) {
            rjljd6i(iArr, 0, 4, 8, 12);
            rjljd6i(iArr, 1, 5, 9, 13);
            rjljd6i(iArr, 2, 6, 10, 14);
            rjljd6i(iArr, 3, 7, 11, 15);
            rjljd6i(iArr, 0, 5, 10, 15);
            rjljd6i(iArr, 1, 6, 11, 12);
            rjljd6i(iArr, 2, 7, 8, 13);
            rjljd6i(iArr, 3, 4, 9, 14);
        }
    }

    public static void qLLw0g(int[] iArr, int[] iArr2) {
        int[] iArr3 = eLbhX59K;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    public static void rjljd6i(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = iArr[i10] + iArr[i11];
        iArr[i10] = i14;
        int iZPJpxWz = zPJpxWz(i14 ^ iArr[i13], 16);
        iArr[i13] = iZPJpxWz;
        int i15 = iArr[i12] + iZPJpxWz;
        iArr[i12] = i15;
        int iZPJpxWz2 = zPJpxWz(iArr[i11] ^ i15, 12);
        iArr[i11] = iZPJpxWz2;
        int i16 = iArr[i10] + iZPJpxWz2;
        iArr[i10] = i16;
        int iZPJpxWz3 = zPJpxWz(iArr[i13] ^ i16, 8);
        iArr[i13] = iZPJpxWz3;
        int i17 = iArr[i12] + iZPJpxWz3;
        iArr[i12] = i17;
        iArr[i11] = zPJpxWz(iArr[i11] ^ i17, 7);
    }

    public static int[] uTIfLNK0(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    public static int zPJpxWz(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    @Override // p153f.VI3TfJlk
    public byte[] aXYSYCVY(byte[] bArr) {
        return ivfTYNl(ByteBuffer.wrap(bArr));
    }

    public abstract int dUI84();

    public ByteBuffer eLbhX59K(byte[] bArr, int i10) {
        int[] iArrZDWsfFRp = zDWsfFRp(uTIfLNK0(bArr), i10);
        int[] iArr = (int[]) iArrZDWsfFRp.clone();
        q1ORKN(iArr);
        for (int i11 = 0; i11 < iArrZDWsfFRp.length; i11++) {
            iArrZDWsfFRp[i11] = iArrZDWsfFRp[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrZDWsfFRp, 0, 16);
        return byteBufferOrder;
    }

    @Override // p153f.VI3TfJlk
    public byte[] eszJ2B0a(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length > IntCompanionObject.MAX_VALUE - dUI84()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(dUI84() + bArr.length);
        osx7Pl0E(byteBufferAllocate, bArr);
        return byteBufferAllocate.array();
    }

    public byte[] ivfTYNl(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < dUI84()) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr = new byte[dUI84()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        oZ7qYn(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    public final void oZ7qYn(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer2.remaining();
        int i10 = iRemaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBufferELbhX59K = eLbhX59K(bArr, this.aXYSYCVY + i12);
            if (i12 == i10) {
                W7Cnq5.eLbhX59K(byteBuffer, byteBuffer2, byteBufferELbhX59K, iRemaining % 64);
            } else {
                W7Cnq5.eLbhX59K(byteBuffer, byteBuffer2, byteBufferELbhX59K, 64);
            }
        }
    }

    public void osx7Pl0E(ByteBuffer byteBuffer, byte[] bArr) {
        if (byteBuffer.remaining() - dUI84() < bArr.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        byte[] bArrELbhX59K = JmXmcSi.eLbhX59K(dUI84());
        byteBuffer.put(bArrELbhX59K);
        oZ7qYn(bArrELbhX59K, byteBuffer, ByteBuffer.wrap(bArr));
    }

    public abstract int[] zDWsfFRp(int[] iArr, int i10);
}
