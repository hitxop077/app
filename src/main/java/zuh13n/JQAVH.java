package zuh13n;

import b9h6jsx2.NUIvmoc;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p122e.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements b9h6jsx2.MY3jR {
    public static final byte[] eLbhX59K = new byte[0];
    public final b9h6jsx2.MY3jR aXYSYCVY;
    public final IMpOqqn eszJ2B0a;

    public JQAVH(IMpOqqn iMpOqqn, b9h6jsx2.MY3jR mY3jR) {
        this.eszJ2B0a = iMpOqqn;
        this.aXYSYCVY = mY3jR;
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i10 = byteBufferWrap.getInt();
            if (i10 <= 0 || i10 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i10];
            byteBufferWrap.get(bArr3, 0, i10);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((b9h6jsx2.MY3jR) NUIvmoc.rjljd6i(this.eszJ2B0a.sVizei(), this.aXYSYCVY.aXYSYCVY(bArr3, eLbhX59K), b9h6jsx2.MY3jR.class)).aXYSYCVY(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    public final byte[] eLbhX59K(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) {
        byte[] bArrOsx7Pl0E = NUIvmoc.yxejkub(this.eszJ2B0a).osx7Pl0E();
        return eLbhX59K(this.aXYSYCVY.eszJ2B0a(bArrOsx7Pl0E, eLbhX59K), ((b9h6jsx2.MY3jR) NUIvmoc.rjljd6i(this.eszJ2B0a.sVizei(), bArrOsx7Pl0E, b9h6jsx2.MY3jR.class)).eszJ2B0a(bArr, bArr2));
    }
}
