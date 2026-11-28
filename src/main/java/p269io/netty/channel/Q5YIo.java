package p269io.netty.channel;

import p269io.netty.util.internal.VVpVRy;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Q5YIo {
    public static final Q5YIo eLbhX59K = new Q5YIo(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE, 65536, false);
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public Q5YIo(int i10, int i11, boolean z10) {
        if (z10) {
            VVpVRy.oZ7qYn(i10, "low");
            if (i11 < i10) {
                throw new IllegalArgumentException("write buffer's high water mark cannot be less than  low water mark (" + i10 + "): " + i11);
            }
        }
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("WriteBufferWaterMark(low: ");
        sb2.append(this.eszJ2B0a);
        sb2.append(", high: ");
        sb2.append(this.aXYSYCVY);
        sb2.append(")");
        return sb2.toString();
    }
}
