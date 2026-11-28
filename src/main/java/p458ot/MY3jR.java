package p458ot;

import Ys.W7Cnq5;
import Ys.XbU7b;
import Zs.AAnYcst;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p062bt.Jg4Z0Io9;
import p062bt.JmXmcSi;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;
import p548rt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements PrivateKey, JmXmcSi {
    private static final long serialVersionUID = 1;
    private transient ItX6BnZf attributes;
    private transient XbU7b params;

    public MY3jR(XbU7b xbU7b) {
        this.params = xbU7b;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.params = (XbU7b) Zs.MY3jR.aXYSYCVY(vI3TfJlk);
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
        return "SPHINCS+";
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

    public XbU7b getKeyParams() {
        return this.params;
    }

    @Override // p062bt.JmXmcSi, p062bt.AXWzg4r
    public HicDZW getParameterSpec() {
        return HicDZW.eszJ2B0a(this.params.aXYSYCVY().eLbhX59K());
    }

    @Override // p062bt.JmXmcSi
    public Jg4Z0Io9 getPublicKey() {
        return new AAnYcst(new W7Cnq5(this.params.aXYSYCVY(), this.params.eLbhX59K()));
    }

    public int hashCode() {
        return wt.MY3jR.z3luKc(this.params.getEncoded());
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
