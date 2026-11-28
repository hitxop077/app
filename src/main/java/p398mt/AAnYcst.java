package p398mt;

import Us.LNd998w;
import Zs.RFQ3AA8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import p062bt.NUIvmoc;
import p548rt.GU39Hcg;
import p696wr.O0DWnU;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements PublicKey, NUIvmoc {
    private static final long serialVersionUID = 1;
    private transient LNd998w params;

    public AAnYcst(LNd998w lNd998w) {
        this.params = lNd998w;
    }

    private void init(O0DWnU o0DWnU) throws IOException {
        this.params = (LNd998w) RFQ3AA8.eszJ2B0a(o0DWnU);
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
            return MY3jR.eLbhX59K(this.params.getEncoded(), ((AAnYcst) obj).params.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Picnic";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return Zs.LNd998w.eszJ2B0a(this.params).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public LNd998w getKeyParams() {
        return this.params;
    }

    @Override // p062bt.NUIvmoc
    public GU39Hcg getParameterSpec() {
        return GU39Hcg.eszJ2B0a(this.params.aXYSYCVY().eszJ2B0a());
    }

    public int hashCode() {
        return MY3jR.z3luKc(this.params.getEncoded());
    }

    public AAnYcst(O0DWnU o0DWnU) throws IOException {
        init(o0DWnU);
    }
}
