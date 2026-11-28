package p211gr;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class TPlO3 extends InputStream {
    public InputStream gmzPK;
    public final GMtmhHQ njNibPNp;
    public boolean vo5p9AUA = true;

    public TPlO3(GMtmhHQ gMtmhHQ) {
        this.njNibPNp = gMtmhHQ;
    }

    public final XR9Xco eszJ2B0a() throws IOException {
        XbU7b xbU7bDUI84 = this.njNibPNp.dUI84();
        if (xbU7bDUI84 == null) {
            return null;
        }
        if (xbU7bDUI84 instanceof XR9Xco) {
            return (XR9Xco) xbU7bDUI84;
        }
        throw new IOException("unknown object encountered: " + xbU7bDUI84.getClass());
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        XR9Xco xR9XcoEszJ2B0a;
        if (this.gmzPK == null) {
            if (!this.vo5p9AUA || (xR9XcoEszJ2B0a = eszJ2B0a()) == null) {
                return -1;
            }
            this.vo5p9AUA = false;
            this.gmzPK = xR9XcoEszJ2B0a.getOctetStream();
        }
        while (true) {
            int i10 = this.gmzPK.read();
            if (i10 >= 0) {
                return i10;
            }
            XR9Xco xR9XcoEszJ2B0a2 = eszJ2B0a();
            if (xR9XcoEszJ2B0a2 == null) {
                this.gmzPK = null;
                return -1;
            }
            this.gmzPK = xR9XcoEszJ2B0a2.getOctetStream();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        XR9Xco xR9XcoEszJ2B0a;
        int i12 = 0;
        if (this.gmzPK == null) {
            if (!this.vo5p9AUA || (xR9XcoEszJ2B0a = eszJ2B0a()) == null) {
                return -1;
            }
            this.vo5p9AUA = false;
            this.gmzPK = xR9XcoEszJ2B0a.getOctetStream();
        }
        while (true) {
            int i13 = this.gmzPK.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                XR9Xco xR9XcoEszJ2B0a2 = eszJ2B0a();
                if (xR9XcoEszJ2B0a2 == null) {
                    this.gmzPK = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.gmzPK = xR9XcoEszJ2B0a2.getOctetStream();
            }
        }
    }
}
