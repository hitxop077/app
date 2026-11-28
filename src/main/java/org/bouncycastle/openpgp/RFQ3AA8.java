package org.bouncycastle.openpgp;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p754yr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {
    public InputStream aXYSYCVY;
    public MY3jR eLbhX59K;
    public p754yr.JmXmcSi eszJ2B0a;
    public Es.Bv3FS zDWsfFRp;

    public class MY3jR extends InputStream {
        public InputStream gmzPK;
        public int[] njNibPNp = new int[22];
        public int vo5p9AUA;

        public MY3jR(InputStream inputStream) throws IOException {
            int i10 = 0;
            while (true) {
                int[] iArr = this.njNibPNp;
                if (i10 == iArr.length) {
                    this.vo5p9AUA = 0;
                    this.gmzPK = inputStream;
                    return;
                } else {
                    int i11 = inputStream.read();
                    iArr[i10] = i11;
                    if (i11 < 0) {
                        throw new EOFException();
                    }
                    i10++;
                }
            }
        }

        public int[] eszJ2B0a() {
            int[] iArr = new int[this.njNibPNp.length];
            int i10 = this.vo5p9AUA;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int[] iArr2 = this.njNibPNp;
                if (i10 == iArr2.length) {
                    break;
                }
                iArr[i12] = iArr2[i10];
                i10++;
                i12++;
            }
            while (i11 != this.vo5p9AUA) {
                iArr[i12] = this.njNibPNp[i11];
                i11++;
                i12++;
            }
            return iArr;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i10 = this.gmzPK.read();
            if (i10 < 0) {
                return -1;
            }
            int[] iArr = this.njNibPNp;
            int i11 = this.vo5p9AUA;
            int i12 = iArr[i11];
            iArr[i11] = i10;
            this.vo5p9AUA = (i11 + 1) % iArr.length;
            return i12;
        }
    }

    public RFQ3AA8(p754yr.JmXmcSi jmXmcSi) {
        this.eszJ2B0a = jmXmcSi;
    }

    public boolean aXYSYCVY() throws XbU7b, IOException {
        if (!eszJ2B0a()) {
            throw new XbU7b("data not integrity protected.");
        }
        while (this.aXYSYCVY.read() >= 0) {
        }
        int[] iArrEszJ2B0a = this.eLbhX59K.eszJ2B0a();
        OutputStream outputStreamEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
        outputStreamEszJ2B0a.write((byte) iArrEszJ2B0a[0]);
        outputStreamEszJ2B0a.write((byte) iArrEszJ2B0a[1]);
        byte[] bArrAXYSYCVY = this.zDWsfFRp.aXYSYCVY();
        int length = bArrAXYSYCVY.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) iArrEszJ2B0a[i10 + 2];
        }
        return wt.MY3jR.n84TFkA9(bArrAXYSYCVY, bArr);
    }

    public boolean eszJ2B0a() {
        return this.eszJ2B0a instanceof O0DWnU;
    }
}
