package Nr;

import java.security.SecureRandom;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements MY3jR {
    @Override // Nr.MY3jR
    public int aXYSYCVY(byte[] bArr) {
        int length = bArr.length - 1;
        int i10 = bArr[length] & UByte.MAX_VALUE;
        int i11 = -1;
        int i12 = 1;
        while (true) {
            length--;
            if (length < 0) {
                return i12;
            }
            i11 &= (((bArr[length] & UByte.MAX_VALUE) ^ i10) - 1) >> 31;
            i12 -= i11;
        }
    }

    @Override // Nr.MY3jR
    public int eszJ2B0a(byte[] bArr, int i10) {
        int length = bArr.length - i10;
        int i11 = 0;
        if (i10 <= 0 ? (bArr[bArr.length - 1] & 1) == 0 : (bArr[i10 - 1] & 1) == 0) {
            i11 = 255;
        }
        byte b10 = (byte) i11;
        while (i10 < bArr.length) {
            bArr[i10] = b10;
            i10++;
        }
        return length;
    }

    @Override // Nr.MY3jR
    public void eLbhX59K(SecureRandom secureRandom) {
    }
}
