package p367lt;

import Ss.RFQ3AA8;
import Zs.AAnYcst;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p062bt.Gyx10a;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;
import p548rt.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements PrivateKey, Gyx10a {
    private static final long serialVersionUID = 1;
    private transient ItX6BnZf attributes;
    private transient RFQ3AA8 params;

    public MY3jR(RFQ3AA8 rfq3aa8) {
        this.params = rfq3aa8;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.params = (RFQ3AA8) Zs.MY3jR.aXYSYCVY(vI3TfJlk);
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
        return "NTRU";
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

    public RFQ3AA8 getKeyParams() {
        return this.params;
    }

    @Override // p062bt.Gyx10a
    public W7Cnq5 getParameterSpec() {
        return W7Cnq5.eszJ2B0a(this.params.aXYSYCVY().eszJ2B0a());
    }

    public int hashCode() {
        return wt.MY3jR.z3luKc(this.params.getEncoded());
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
