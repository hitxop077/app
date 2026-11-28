package Ar;

import java.util.Date;
import kotlin.UByte;
import p754yr.I1KGSb0S;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa extends I1KGSb0S {
    public SFMiYa(boolean z10, Date date) {
        super(2, z10, false, zDWsfFRp(date));
    }

    public static byte[] zDWsfFRp(Date date) {
        long time = date.getTime() / 1000;
        return new byte[]{(byte) (time >> 24), (byte) (time >> 16), (byte) (time >> 8), (byte) time};
    }

    public Date eLbhX59K() {
        byte[] bArr = this.zDWsfFRp;
        return new Date(((((long) (bArr[0] & UByte.MAX_VALUE)) << 24) | ((long) ((bArr[1] & UByte.MAX_VALUE) << 16)) | ((long) ((bArr[2] & UByte.MAX_VALUE) << 8)) | ((long) (bArr[3] & UByte.MAX_VALUE))) * 1000);
    }

    public SFMiYa(boolean z10, boolean z11, byte[] bArr) {
        super(2, z10, z11, bArr);
    }
}
