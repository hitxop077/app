package Qs;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements wt.N1vNRFSd {
    public final byte[] gmzPK;
    public final N1vNRFSd njNibPNp;
    public final byte[] vo5p9AUA;

    public W7Cnq5(N1vNRFSd n1vNRFSd, byte[] bArr, byte[] bArr2) {
        this.njNibPNp = n1vNRFSd;
        this.vo5p9AUA = bArr;
        this.gmzPK = bArr2;
    }

    public static W7Cnq5 eszJ2B0a(Object obj) throws Throwable {
        if (obj instanceof W7Cnq5) {
            return (W7Cnq5) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            N1vNRFSd n1vNRFSdOsx7Pl0E = N1vNRFSd.osx7Pl0E(dataInputStream.readInt());
            byte[] bArr = new byte[n1vNRFSdOsx7Pl0E.zDWsfFRp()];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[n1vNRFSdOsx7Pl0E.ivfTYNl() * n1vNRFSdOsx7Pl0E.zDWsfFRp()];
            dataInputStream.readFully(bArr2);
            return new W7Cnq5(n1vNRFSdOsx7Pl0E, bArr, bArr2);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return eszJ2B0a(yt.AAnYcst.zDWsfFRp((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                W7Cnq5 w7Cnq5EszJ2B0a = eszJ2B0a(dataInputStream3);
                dataInputStream3.close();
                return w7Cnq5EszJ2B0a;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd == null ? w7Cnq5.njNibPNp != null : !n1vNRFSd.equals(w7Cnq5.njNibPNp)) {
            return false;
        }
        if (Arrays.equals(this.vo5p9AUA, w7Cnq5.vo5p9AUA)) {
            return Arrays.equals(this.gmzPK, w7Cnq5.gmzPK);
        }
        return false;
    }

    @Override // wt.N1vNRFSd
    public byte[] getEncoded() {
        return MY3jR.osx7Pl0E().rjljd6i(this.njNibPNp.dUI84()).zDWsfFRp(this.vo5p9AUA).zDWsfFRp(this.gmzPK).aXYSYCVY();
    }

    public int hashCode() {
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        return ((((n1vNRFSd != null ? n1vNRFSd.hashCode() : 0) * 31) + Arrays.hashCode(this.vo5p9AUA)) * 31) + Arrays.hashCode(this.gmzPK);
    }
}
