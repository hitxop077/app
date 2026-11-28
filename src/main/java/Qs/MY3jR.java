package Qs;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR {
    public final ByteArrayOutputStream eszJ2B0a = new ByteArrayOutputStream();

    public static MY3jR osx7Pl0E() {
        return new MY3jR();
    }

    public byte[] aXYSYCVY() {
        return this.eszJ2B0a.toByteArray();
    }

    public MY3jR dUI84(int i10, int i11) {
        while (this.eszJ2B0a.size() < i11) {
            this.eszJ2B0a.write(i10);
        }
        return this;
    }

    public MY3jR eLbhX59K(wt.N1vNRFSd n1vNRFSd) {
        try {
            this.eszJ2B0a.write(n1vNRFSd.getEncoded());
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public MY3jR eszJ2B0a(boolean z10) {
        this.eszJ2B0a.write(z10 ? 1 : 0);
        return this;
    }

    public MY3jR ivfTYNl(byte[][] bArr) {
        try {
            for (byte[] bArr2 : bArr) {
                this.eszJ2B0a.write(bArr2);
            }
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public MY3jR oZ7qYn(int i10) {
        int i11 = i10 & 65535;
        this.eszJ2B0a.write((byte) (i11 >>> 8));
        this.eszJ2B0a.write((byte) i11);
        return this;
    }

    public MY3jR rjljd6i(int i10) {
        this.eszJ2B0a.write((byte) (i10 >>> 24));
        this.eszJ2B0a.write((byte) (i10 >>> 16));
        this.eszJ2B0a.write((byte) (i10 >>> 8));
        this.eszJ2B0a.write((byte) i10);
        return this;
    }

    public MY3jR zDWsfFRp(byte[] bArr) {
        try {
            this.eszJ2B0a.write(bArr);
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public MY3jR zPJpxWz(long j10) {
        rjljd6i((int) (j10 >>> 32));
        rjljd6i((int) j10);
        return this;
    }
}
