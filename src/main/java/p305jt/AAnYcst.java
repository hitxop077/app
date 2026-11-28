package p305jt;

import Qs.Bv3FS;
import Qs.JQAVH;
import Zs.LNd998w;
import Zs.RFQ3AA8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import p062bt.VVpVRy;
import p696wr.O0DWnU;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements PublicKey, VVpVRy {
    private static final long serialVersionUID = -5617456225328969766L;
    private transient JQAVH keyParams;

    public AAnYcst(JQAVH jqavh) {
        this.keyParams = jqavh;
    }

    private void init(O0DWnU o0DWnU) throws IOException {
        this.keyParams = (JQAVH) RFQ3AA8.eszJ2B0a(o0DWnU);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(O0DWnU.ivfTYNl((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AAnYcst) {
            try {
                return MY3jR.eLbhX59K(this.keyParams.getEncoded(), ((AAnYcst) obj).keyParams.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return LNd998w.eszJ2B0a(this.keyParams).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public org.bouncycastle.crypto.JQAVH getKeyParams() {
        return this.keyParams;
    }

    @Override // p062bt.VVpVRy
    public int getLevels() {
        JQAVH jqavh = this.keyParams;
        if (jqavh instanceof Bv3FS) {
            return 1;
        }
        return ((Qs.LNd998w) jqavh).eLbhX59K();
    }

    public int hashCode() {
        try {
            return MY3jR.z3luKc(this.keyParams.getEncoded());
        } catch (IOException unused) {
            return -1;
        }
    }

    public AAnYcst(O0DWnU o0DWnU) throws IOException {
        init(o0DWnU);
    }
}
