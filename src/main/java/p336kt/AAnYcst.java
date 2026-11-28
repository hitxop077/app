package p336kt;

import Zs.LNd998w;
import Zs.RFQ3AA8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.bouncycastle.crypto.JQAVH;
import p062bt.VI3TfJlk;
import p696wr.O0DWnU;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements VI3TfJlk {
    private static final long serialVersionUID = 1;
    private transient Rs.AAnYcst params;

    public AAnYcst(Rs.AAnYcst aAnYcst) {
        this.params = aAnYcst;
    }

    private void init(O0DWnU o0DWnU) throws IOException {
        this.params = (Rs.AAnYcst) RFQ3AA8.eszJ2B0a(o0DWnU);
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
        if (obj == null || !(obj instanceof AAnYcst)) {
            return false;
        }
        return MY3jR.eLbhX59K(this.params.aXYSYCVY(), ((AAnYcst) obj).params.aXYSYCVY());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return LNd998w.eszJ2B0a(this.params).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public JQAVH getKeyParams() {
        return this.params;
    }

    @Override // p062bt.VI3TfJlk
    public byte[] getPublicData() {
        return this.params.aXYSYCVY();
    }

    public int hashCode() {
        return MY3jR.z3luKc(this.params.aXYSYCVY());
    }

    public AAnYcst(O0DWnU o0DWnU) throws IOException {
        init(o0DWnU);
    }
}
