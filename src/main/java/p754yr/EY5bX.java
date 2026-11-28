package p754yr;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class EY5bX extends N1vNRFSd {
    public byte[] gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public int xINpNt2d;
    public int zYD7SXW6;

    public EY5bX(InputStream inputStream) throws IOException {
        this.zYD7SXW6 = -1;
        this.xINpNt2d = -1;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.njNibPNp = dataInputStream.read();
        this.vo5p9AUA = dataInputStream.read();
        int i10 = this.njNibPNp;
        if (i10 == 101) {
            dataInputStream.read();
            dataInputStream.read();
            dataInputStream.read();
            this.xINpNt2d = dataInputStream.read();
            return;
        }
        if (i10 != 0) {
            byte[] bArr = new byte[8];
            this.gmzPK = bArr;
            dataInputStream.readFully(bArr, 0, bArr.length);
            if (this.njNibPNp == 3) {
                this.zYD7SXW6 = dataInputStream.read();
            }
        }
    }

    public int aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public byte[] eLbhX59K() {
        return this.gmzPK;
    }

    @Override // p754yr.N1vNRFSd
    public void eszJ2B0a(XbU7b xbU7b) throws IOException {
        int i10;
        xbU7b.write(this.njNibPNp);
        xbU7b.write(this.vo5p9AUA);
        int i11 = this.njNibPNp;
        if (i11 != 101) {
            if (i11 != 0) {
                xbU7b.write(this.gmzPK);
            }
            if (this.njNibPNp != 3) {
                return;
            } else {
                i10 = this.zYD7SXW6;
            }
        } else {
            xbU7b.write(71);
            xbU7b.write(78);
            xbU7b.write(85);
            i10 = this.xINpNt2d;
        }
        xbU7b.write(i10);
    }

    public int ivfTYNl() {
        return this.xINpNt2d;
    }

    public int osx7Pl0E() {
        return this.njNibPNp;
    }

    public long zDWsfFRp() {
        int i10 = this.zYD7SXW6;
        return ((i10 & 15) + 16) << ((i10 >> 4) + 6);
    }
}
