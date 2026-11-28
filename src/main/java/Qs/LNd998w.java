package Qs;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends JQAVH {
    public final Bv3FS gmzPK;
    public final int vo5p9AUA;

    public LNd998w(int i10, Bv3FS bv3FS) {
        super(false);
        if (bv3FS == null) {
            throw new NullPointerException("lmsPublicKey");
        }
        this.vo5p9AUA = i10;
        this.gmzPK = bv3FS;
    }

    public static LNd998w aXYSYCVY(Object obj) throws Throwable {
        if (obj instanceof LNd998w) {
            return (LNd998w) obj;
        }
        if (obj instanceof DataInputStream) {
            return new LNd998w(((DataInputStream) obj).readInt(), Bv3FS.aXYSYCVY(obj));
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return aXYSYCVY(yt.AAnYcst.zDWsfFRp((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                LNd998w lNd998wAXYSYCVY = aXYSYCVY(dataInputStream2);
                dataInputStream2.close();
                return lNd998wAXYSYCVY;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    dataInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public int eLbhX59K() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        if (this.vo5p9AUA != lNd998w.vo5p9AUA) {
            return false;
        }
        return this.gmzPK.equals(lNd998w.gmzPK);
    }

    @Override // Qs.JQAVH, wt.N1vNRFSd
    public byte[] getEncoded() {
        return MY3jR.osx7Pl0E().rjljd6i(this.vo5p9AUA).zDWsfFRp(this.gmzPK.getEncoded()).aXYSYCVY();
    }

    public int hashCode() {
        return (this.vo5p9AUA * 31) + this.gmzPK.hashCode();
    }

    public Bv3FS zDWsfFRp() {
        return this.gmzPK;
    }
}
