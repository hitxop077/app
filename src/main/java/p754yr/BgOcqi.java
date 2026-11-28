package p754yr;

import java.io.IOException;
import java.io.OutputStream;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class BgOcqi {
    public boolean aXYSYCVY;
    public byte[] eLbhX59K;
    public int eszJ2B0a;

    public BgOcqi(int i10, boolean z10, byte[] bArr) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = bArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BgOcqi)) {
            return false;
        }
        BgOcqi bgOcqi = (BgOcqi) obj;
        return this.eszJ2B0a == bgOcqi.eszJ2B0a && MY3jR.eLbhX59K(this.eLbhX59K, bgOcqi.eLbhX59K);
    }

    public void eszJ2B0a(OutputStream outputStream) throws IOException {
        byte b10;
        int length = this.eLbhX59K.length;
        int i10 = length + 1;
        if (i10 < 192 && !this.aXYSYCVY) {
            b10 = (byte) i10;
        } else if (i10 > 8383 || this.aXYSYCVY) {
            outputStream.write(255);
            outputStream.write((byte) (i10 >> 24));
            outputStream.write((byte) (i10 >> 16));
            outputStream.write((byte) (i10 >> 8));
            b10 = (byte) i10;
        } else {
            int i11 = length - 191;
            outputStream.write((byte) (((i11 >> 8) & 255) + 192));
            b10 = (byte) i11;
        }
        outputStream.write(b10);
        outputStream.write(this.eszJ2B0a);
        outputStream.write(this.eLbhX59K);
    }

    public int hashCode() {
        return this.eszJ2B0a ^ MY3jR.z3luKc(this.eLbhX59K);
    }
}
