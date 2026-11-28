package Qs;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends JQAVH {
    public final N1vNRFSd gmzPK;
    public final SFMiYa vo5p9AUA;
    public final byte[] xINpNt2d;
    public final byte[] zYD7SXW6;

    public Bv3FS(SFMiYa sFMiYa, N1vNRFSd n1vNRFSd, byte[] bArr, byte[] bArr2) {
        super(false);
        this.vo5p9AUA = sFMiYa;
        this.gmzPK = n1vNRFSd;
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr2);
        this.xINpNt2d = wt.MY3jR.oZ7qYn(bArr);
    }

    public static Bv3FS aXYSYCVY(Object obj) throws Throwable {
        if (obj instanceof Bv3FS) {
            return (Bv3FS) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            SFMiYa sFMiYaIvfTYNl = SFMiYa.ivfTYNl(dataInputStream.readInt());
            N1vNRFSd n1vNRFSdOsx7Pl0E = N1vNRFSd.osx7Pl0E(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[sFMiYaIvfTYNl.zDWsfFRp()];
            dataInputStream.readFully(bArr2);
            return new Bv3FS(sFMiYaIvfTYNl, n1vNRFSdOsx7Pl0E, bArr2, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return aXYSYCVY(yt.AAnYcst.zDWsfFRp((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                Bv3FS bv3FSAXYSYCVY = aXYSYCVY(dataInputStream3);
                dataInputStream3.close();
                return bv3FSAXYSYCVY;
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

    public byte[] eLbhX59K() {
        return MY3jR.osx7Pl0E().rjljd6i(this.vo5p9AUA.osx7Pl0E()).rjljd6i(this.gmzPK.dUI84()).zDWsfFRp(this.zYD7SXW6).zDWsfFRp(this.xINpNt2d).aXYSYCVY();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        if (this.vo5p9AUA.equals(bv3FS.vo5p9AUA) && this.gmzPK.equals(bv3FS.gmzPK) && wt.MY3jR.eLbhX59K(this.zYD7SXW6, bv3FS.zYD7SXW6)) {
            return wt.MY3jR.eLbhX59K(this.xINpNt2d, bv3FS.xINpNt2d);
        }
        return false;
    }

    @Override // Qs.JQAVH, wt.N1vNRFSd
    public byte[] getEncoded() {
        return eLbhX59K();
    }

    public int hashCode() {
        return (((((this.vo5p9AUA.hashCode() * 31) + this.gmzPK.hashCode()) * 31) + wt.MY3jR.z3luKc(this.zYD7SXW6)) * 31) + wt.MY3jR.z3luKc(this.xINpNt2d);
    }
}
