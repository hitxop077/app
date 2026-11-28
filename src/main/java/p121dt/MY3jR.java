package p121dt;

import Ks.W7Cnq5;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p062bt.AAnYcst;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements PrivateKey, AAnYcst {
    private static final long serialVersionUID = 1;
    private transient ItX6BnZf attributes;
    private transient W7Cnq5 params;

    public MY3jR(W7Cnq5 w7Cnq5) {
        this.params = w7Cnq5;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.params = (W7Cnq5) Zs.MY3jR.aXYSYCVY(vI3TfJlk);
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
        return AXWzg4r.q1ORKN(this.params.aXYSYCVY().aXYSYCVY());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return Zs.AAnYcst.eszJ2B0a(this.params, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public W7Cnq5 getKeyParams() {
        return this.params;
    }

    @Override // p062bt.AAnYcst
    public p548rt.AAnYcst getParameterSpec() {
        return p548rt.AAnYcst.eszJ2B0a(this.params.aXYSYCVY().aXYSYCVY());
    }

    public int hashCode() {
        return wt.MY3jR.z3luKc(this.params.getEncoded());
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
