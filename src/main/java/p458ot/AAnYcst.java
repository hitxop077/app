package p458ot;

import Ys.W7Cnq5;
import Zs.LNd998w;
import Zs.RFQ3AA8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.bouncycastle.crypto.JQAVH;
import p062bt.Jg4Z0Io9;
import p548rt.HicDZW;
import p696wr.O0DWnU;
import wt.AXWzg4r;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements Jg4Z0Io9 {
    private static final long serialVersionUID = 1;
    private transient W7Cnq5 params;

    public AAnYcst(W7Cnq5 w7Cnq5) {
        this.params = w7Cnq5;
    }

    private void init(O0DWnU o0DWnU) throws IOException {
        this.params = (W7Cnq5) RFQ3AA8.eszJ2B0a(o0DWnU);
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
        return "SPHINCS+-" + AXWzg4r.q1ORKN(this.params.aXYSYCVY().eLbhX59K());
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

    @Override // p062bt.Jg4Z0Io9, p062bt.AXWzg4r
    public HicDZW getParameterSpec() {
        return HicDZW.eszJ2B0a(this.params.aXYSYCVY().eLbhX59K());
    }

    public int hashCode() {
        return MY3jR.z3luKc(this.params.getEncoded());
    }

    public AAnYcst(O0DWnU o0DWnU) throws IOException {
        init(o0DWnU);
    }
}
