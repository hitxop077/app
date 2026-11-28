package p213gt;

import Ps.N1vNRFSd;
import Zs.AAnYcst;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p062bt.HicDZW;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements PrivateKey, HicDZW {
    private static final long serialVersionUID = 1;
    private transient ItX6BnZf attributes;
    private transient N1vNRFSd params;

    public MY3jR(N1vNRFSd n1vNRFSd) {
        this.params = n1vNRFSd;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.params = (N1vNRFSd) Zs.MY3jR.aXYSYCVY(vI3TfJlk);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(VI3TfJlk.ivfTYNl((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MY3jR) {
            return wt.MY3jR.eLbhX59K(this.params.getEncoded(), ((MY3jR) obj).params.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AXWzg4r.q1ORKN(this.params.aXYSYCVY().eszJ2B0a());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AAnYcst.eszJ2B0a(this.params, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public N1vNRFSd getKeyParams() {
        return this.params;
    }

    @Override // p062bt.HicDZW
    public p548rt.N1vNRFSd getParameterSpec() {
        return p548rt.N1vNRFSd.eszJ2B0a(this.params.aXYSYCVY().eszJ2B0a());
    }

    public int hashCode() {
        return wt.MY3jR.z3luKc(this.params.getEncoded());
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
