package p754yr;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends OutputStream implements AutoCloseable {
    public static final byte[] lw3QOa = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public int fdmP9GD;
    public String i2VlO;
    public OutputStream njNibPNp;
    public String zigsCJW;
    public int[] vo5p9AUA = new int[3];
    public int gmzPK = 0;
    public W7Cnq5 zYD7SXW6 = new W7Cnq5();
    public int xINpNt2d = 0;
    public boolean vskcqLTQ = true;
    public boolean pz7TsV = false;
    public boolean dNE3s = false;
    public String ca3iT = "-----BEGIN PGP ";
    public String bBHqyf = "-----";
    public String xnFvJEz = "-----END PGP ";
    public String cOkM2 = "-----";
    public String sRtu3PUY = "BCPG v1.67";
    public Hashtable ytgMq = new Hashtable();

    public AAnYcst(OutputStream outputStream) {
        this.i2VlO = AXWzg4r.zDWsfFRp();
        this.njNibPNp = outputStream;
        if (this.i2VlO == null) {
            this.i2VlO = "\r\n";
        }
        ivfTYNl("Version", this.sRtu3PUY);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.zigsCJW != null) {
            eszJ2B0a(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
            for (int i10 = 0; i10 != this.i2VlO.length(); i10++) {
                this.njNibPNp.write(this.i2VlO.charAt(i10));
            }
            this.njNibPNp.write(61);
            int iEszJ2B0a = this.zYD7SXW6.eszJ2B0a();
            int[] iArr = this.vo5p9AUA;
            iArr[0] = (iEszJ2B0a >> 16) & 255;
            iArr[1] = (iEszJ2B0a >> 8) & 255;
            iArr[2] = iEszJ2B0a & 255;
            eszJ2B0a(this.njNibPNp, iArr, 3);
            for (int i11 = 0; i11 != this.i2VlO.length(); i11++) {
                this.njNibPNp.write(this.i2VlO.charAt(i11));
            }
            for (int i12 = 0; i12 != this.xnFvJEz.length(); i12++) {
                this.njNibPNp.write(this.xnFvJEz.charAt(i12));
            }
            for (int i13 = 0; i13 != this.zigsCJW.length(); i13++) {
                this.njNibPNp.write(this.zigsCJW.charAt(i13));
            }
            for (int i14 = 0; i14 != this.cOkM2.length(); i14++) {
                this.njNibPNp.write(this.cOkM2.charAt(i14));
            }
            for (int i15 = 0; i15 != this.i2VlO.length(); i15++) {
                this.njNibPNp.write(this.i2VlO.charAt(i15));
            }
            this.njNibPNp.flush();
            this.zigsCJW = null;
            this.vskcqLTQ = true;
        }
    }

    public void ivfTYNl(String str, String str2) {
        if (str2 == null) {
            this.ytgMq.remove(str);
            return;
        }
        ArrayList arrayList = (ArrayList) this.ytgMq.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.ytgMq.put(str, arrayList);
        } else {
            arrayList.clear();
        }
        arrayList.add(str2);
    }

    public final void osx7Pl0E(String str, String str2) throws IOException {
        for (int i10 = 0; i10 != str.length(); i10++) {
            this.njNibPNp.write(str.charAt(i10));
        }
        this.njNibPNp.write(58);
        this.njNibPNp.write(32);
        for (int i11 = 0; i11 != str2.length(); i11++) {
            this.njNibPNp.write(str2.charAt(i11));
        }
        for (int i12 = 0; i12 != this.i2VlO.length(); i12++) {
            this.njNibPNp.write(this.i2VlO.charAt(i12));
        }
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        String str;
        if (this.pz7TsV) {
            this.njNibPNp.write(i10);
            if (this.dNE3s) {
                if (i10 != 10 || this.fdmP9GD != 13) {
                    this.dNE3s = false;
                }
                if (i10 == 45) {
                    this.njNibPNp.write(32);
                    this.njNibPNp.write(45);
                }
            }
            if (i10 == 13 || (i10 == 10 && this.fdmP9GD != 13)) {
                this.dNE3s = true;
            }
            this.fdmP9GD = i10;
            return;
        }
        if (this.vskcqLTQ) {
            int i11 = (i10 & 64) != 0 ? i10 & 63 : (i10 & 63) >> 2;
            if (i11 == 2) {
                str = "SIGNATURE";
            } else if (i11 != 5) {
                str = i11 != 6 ? "MESSAGE" : "PUBLIC KEY BLOCK";
            } else {
                str = "PRIVATE KEY BLOCK";
            }
            this.zigsCJW = str;
            for (int i12 = 0; i12 != this.ca3iT.length(); i12++) {
                this.njNibPNp.write(this.ca3iT.charAt(i12));
            }
            for (int i13 = 0; i13 != this.zigsCJW.length(); i13++) {
                this.njNibPNp.write(this.zigsCJW.charAt(i13));
            }
            for (int i14 = 0; i14 != this.bBHqyf.length(); i14++) {
                this.njNibPNp.write(this.bBHqyf.charAt(i14));
            }
            for (int i15 = 0; i15 != this.i2VlO.length(); i15++) {
                this.njNibPNp.write(this.i2VlO.charAt(i15));
            }
            if (this.ytgMq.containsKey("Version")) {
                osx7Pl0E("Version", ((ArrayList) this.ytgMq.get("Version")).get(0).toString());
            }
            Enumeration enumerationKeys = this.ytgMq.keys();
            while (enumerationKeys.hasMoreElements()) {
                String str2 = (String) enumerationKeys.nextElement();
                if (!str2.equals("Version")) {
                    Iterator it2 = ((ArrayList) this.ytgMq.get(str2)).iterator();
                    while (it2.hasNext()) {
                        osx7Pl0E(str2, it2.next().toString());
                    }
                }
            }
            for (int i16 = 0; i16 != this.i2VlO.length(); i16++) {
                this.njNibPNp.write(this.i2VlO.charAt(i16));
            }
            this.vskcqLTQ = false;
        }
        int i17 = this.gmzPK;
        if (i17 == 3) {
            eszJ2B0a(this.njNibPNp, this.vo5p9AUA, i17);
            this.gmzPK = 0;
            int i18 = this.xINpNt2d + 1;
            this.xINpNt2d = i18;
            if ((i18 & 15) == 0) {
                for (int i19 = 0; i19 != this.i2VlO.length(); i19++) {
                    this.njNibPNp.write(this.i2VlO.charAt(i19));
                }
            }
        }
        this.zYD7SXW6.eLbhX59K(i10);
        int[] iArr = this.vo5p9AUA;
        int i20 = this.gmzPK;
        this.gmzPK = i20 + 1;
        iArr[i20] = i10 & 255;
    }

    public final void eszJ2B0a(OutputStream outputStream, int[] iArr, int i10) throws IOException {
        if (i10 != 0) {
            if (i10 == 1) {
                int i11 = iArr[0];
                byte[] bArr = lw3QOa;
                outputStream.write(bArr[(i11 >>> 2) & 63]);
                outputStream.write(bArr[(i11 << 4) & 63]);
                outputStream.write(61);
                outputStream.write(61);
                return;
            }
            if (i10 == 2) {
                int i12 = iArr[0];
                int i13 = iArr[1];
                byte[] bArr2 = lw3QOa;
                outputStream.write(bArr2[(i12 >>> 2) & 63]);
                outputStream.write(bArr2[((i12 << 4) | (i13 >>> 4)) & 63]);
                outputStream.write(bArr2[(i13 << 2) & 63]);
                outputStream.write(61);
                return;
            }
            if (i10 != 3) {
                throw new IOException(gVZkz.XUze);
            }
            int i14 = iArr[0];
            int i15 = iArr[1];
            int i16 = iArr[2];
            byte[] bArr3 = lw3QOa;
            outputStream.write(bArr3[(i14 >>> 2) & 63]);
            outputStream.write(bArr3[((i14 << 4) | (i15 >>> 4)) & 63]);
            outputStream.write(bArr3[((i15 << 2) | (i16 >>> 6)) & 63]);
            outputStream.write(bArr3[i16 & 63]);
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }
}
