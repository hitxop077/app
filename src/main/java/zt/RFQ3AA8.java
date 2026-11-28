package zt;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends BufferedWriter {
    public final int njNibPNp;
    public char[] vo5p9AUA;

    public RFQ3AA8(Writer writer) {
        super(writer);
        this.vo5p9AUA = new char[64];
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        this.njNibPNp = strZDWsfFRp != null ? strZDWsfFRp.length() : 2;
    }

    public final void dUI84(String str) throws IOException {
        write("-----BEGIN " + str + "-----");
        newLine();
    }

    public final void eszJ2B0a(byte[] bArr) throws IOException {
        char[] cArr;
        int i10;
        byte[] bArrELbhX59K = xt.MY3jR.eLbhX59K(bArr);
        int length = 0;
        while (length < bArrELbhX59K.length) {
            int i11 = 0;
            while (true) {
                cArr = this.vo5p9AUA;
                if (i11 == cArr.length || (i10 = length + i11) >= bArrELbhX59K.length) {
                    break;
                }
                cArr[i11] = (char) bArrELbhX59K[i10];
                i11++;
            }
            write(cArr, 0, i11);
            newLine();
            length += this.vo5p9AUA.length;
        }
    }

    public void ivfTYNl(AAnYcst aAnYcst) throws IOException {
        MY3jR mY3jRGenerate = aAnYcst.generate();
        dUI84(mY3jRGenerate.eLbhX59K());
        if (!mY3jRGenerate.aXYSYCVY().isEmpty()) {
            Iterator it2 = mY3jRGenerate.aXYSYCVY().iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                throw null;
            }
            newLine();
        }
        eszJ2B0a(mY3jRGenerate.eszJ2B0a());
        osx7Pl0E(mY3jRGenerate.eLbhX59K());
    }

    public final void osx7Pl0E(String str) throws IOException {
        write("-----END " + str + "-----");
        newLine();
    }
}
