package p153f;

import b9h6jsx2.MY3jR;
import b9h6jsx2.U080F;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS implements MY3jR {
    public final U080F aXYSYCVY;
    public final int eLbhX59K;
    public final VI3TfJlk eszJ2B0a;

    public Bv3FS(VI3TfJlk vI3TfJlk, U080F u080f, int i10) {
        this.eszJ2B0a = vI3TfJlk;
        this.aXYSYCVY = u080f;
        this.eLbhX59K = i10;
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.eLbhX59K;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i10);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.eLbhX59K, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.aXYSYCVY.eszJ2B0a(bArrCopyOfRange2, W7Cnq5.eszJ2B0a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.eszJ2B0a.aXYSYCVY(bArrCopyOfRange);
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) {
        byte[] bArrEszJ2B0a = this.eszJ2B0a.eszJ2B0a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return W7Cnq5.eszJ2B0a(bArrEszJ2B0a, this.aXYSYCVY.aXYSYCVY(W7Cnq5.eszJ2B0a(bArr2, bArrEszJ2B0a, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }
}
