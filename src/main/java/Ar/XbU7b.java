package Ar;

import kotlin.UByte;
import p754yr.I1KGSb0S;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends I1KGSb0S {
    public XbU7b(boolean z10, long j10) {
        super(16, z10, false, zDWsfFRp(j10));
    }

    public static byte[] zDWsfFRp(long j10) {
        return new byte[]{(byte) (j10 >> 56), (byte) (j10 >> 48), (byte) (j10 >> 40), (byte) (j10 >> 32), (byte) (j10 >> 24), (byte) (j10 >> 16), (byte) (j10 >> 8), (byte) j10};
    }

    public long eLbhX59K() {
        byte[] bArr = this.zDWsfFRp;
        return (((long) (bArr[0] & UByte.MAX_VALUE)) << 56) | (((long) (bArr[1] & UByte.MAX_VALUE)) << 48) | (((long) (bArr[2] & UByte.MAX_VALUE)) << 40) | (((long) (bArr[3] & UByte.MAX_VALUE)) << 32) | (((long) (bArr[4] & UByte.MAX_VALUE)) << 24) | ((long) ((bArr[5] & UByte.MAX_VALUE) << 16)) | ((long) ((bArr[6] & UByte.MAX_VALUE) << 8)) | ((long) (bArr[7] & UByte.MAX_VALUE));
    }

    public XbU7b(boolean z10, boolean z11, byte[] bArr) {
        super(16, z10, z11, bArr);
    }
}
