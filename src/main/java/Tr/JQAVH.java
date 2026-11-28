package Tr;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH {
    public final ByteArrayOutputStream eszJ2B0a = new ByteArrayOutputStream();

    public byte[] aXYSYCVY() {
        return eLbhX59K(8);
    }

    public void dUI84(byte[] bArr) {
        try {
            this.eszJ2B0a.write(bArr);
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage(), e10);
        }
    }

    public byte[] eLbhX59K(int i10) {
        int size = this.eszJ2B0a.size() % i10;
        if (size != 0) {
            int i11 = i10 - size;
            for (int i12 = 1; i12 <= i11; i12++) {
                this.eszJ2B0a.write(i12);
            }
        }
        return this.eszJ2B0a.toByteArray();
    }

    public byte[] eszJ2B0a() {
        return this.eszJ2B0a.toByteArray();
    }

    public void ivfTYNl(BigInteger bigInteger) {
        osx7Pl0E(bigInteger.toByteArray());
    }

    public void oZ7qYn(String str) {
        osx7Pl0E(AXWzg4r.dUI84(str));
    }

    public void osx7Pl0E(byte[] bArr) {
        zDWsfFRp(bArr.length);
        try {
            this.eszJ2B0a.write(bArr);
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage(), e10);
        }
    }

    public void zDWsfFRp(int i10) {
        this.eszJ2B0a.write((i10 >>> 24) & 255);
        this.eszJ2B0a.write((i10 >>> 16) & 255);
        this.eszJ2B0a.write((i10 >>> 8) & 255);
        this.eszJ2B0a.write(i10 & 255);
    }
}
