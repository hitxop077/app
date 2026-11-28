package p754yr;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class I1KGSb0S {
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public int eszJ2B0a;
    public byte[] zDWsfFRp;

    public I1KGSb0S(int i10, boolean z10, boolean z11, byte[] bArr) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = bArr;
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    public void eszJ2B0a(OutputStream outputStream) throws IOException {
        byte b10;
        int length = this.zDWsfFRp.length;
        int i10 = length + 1;
        if (this.eLbhX59K) {
            outputStream.write(255);
            outputStream.write((byte) (i10 >> 24));
            outputStream.write((byte) (i10 >> 16));
            outputStream.write((byte) (i10 >> 8));
            b10 = (byte) i10;
        } else if (i10 < 192) {
            b10 = (byte) i10;
        } else if (i10 <= 8383) {
            int i11 = length - 191;
            outputStream.write((byte) (((i11 >> 8) & 255) + 192));
            b10 = (byte) i11;
        } else {
            outputStream.write(255);
            outputStream.write((byte) (i10 >> 24));
            outputStream.write((byte) (i10 >> 16));
            outputStream.write((byte) (i10 >> 8));
            b10 = (byte) i10;
        }
        outputStream.write(b10);
        outputStream.write(this.aXYSYCVY ? this.eszJ2B0a | 128 : this.eszJ2B0a);
        outputStream.write(this.zDWsfFRp);
    }
}
