package p153f;

import b9h6jsx2.MY3jR;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Lx1jI implements MY3jR {
    public final HicDZW aXYSYCVY;
    public final HicDZW eszJ2B0a;

    public Lx1jI(byte[] bArr) {
        this.eszJ2B0a = dUI84(bArr, 1);
        this.aXYSYCVY = dUI84(bArr, 0);
    }

    public static byte[] osx7Pl0E(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining % 16;
        int i11 = (i10 == 0 ? iRemaining : (iRemaining + 16) - i10) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i11 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i11);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) {
        return eLbhX59K(ByteBuffer.wrap(bArr), bArr2);
    }

    public abstract HicDZW dUI84(byte[] bArr, int i10);

    public final byte[] eLbhX59K(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
        if (byteBuffer.remaining() < this.eszJ2B0a.dUI84() + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr2 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr2);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        byte[] bArr3 = new byte[this.eszJ2B0a.dUI84()];
        byteBuffer.get(bArr3);
        if (bArr == null) {
            bArr = new byte[0];
        }
        try {
            Gyx10a.osx7Pl0E(ivfTYNl(bArr3), osx7Pl0E(bArr, byteBuffer), bArr2);
            byteBuffer.position(iPosition);
            return this.eszJ2B0a.ivfTYNl(byteBuffer);
        } catch (GeneralSecurityException e10) {
            throw new AEADBadTagException(e10.toString());
        }
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631 - this.eszJ2B0a.dUI84()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + this.eszJ2B0a.dUI84() + 16);
        zDWsfFRp(byteBufferAllocate, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    public final byte[] ivfTYNl(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        this.aXYSYCVY.eLbhX59K(bArr, 0).get(bArr2);
        return bArr2;
    }

    public final void zDWsfFRp(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() < bArr.length + this.eszJ2B0a.dUI84() + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBuffer.position();
        this.eszJ2B0a.osx7Pl0E(byteBuffer, bArr);
        byteBuffer.position(iPosition);
        byte[] bArr3 = new byte[this.eszJ2B0a.dUI84()];
        byteBuffer.get(bArr3);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrEszJ2B0a = Gyx10a.eszJ2B0a(ivfTYNl(bArr3), osx7Pl0E(bArr2, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrEszJ2B0a);
    }
}
