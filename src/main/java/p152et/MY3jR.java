package p152et;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import p062bt.LNd998w;
import p062bt.N1vNRFSd;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;
import p488pt.AAnYcst;
import p548rt.RFQ3AA8;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements LNd998w {
    private static final long serialVersionUID = 1;
    private transient String algorithm;
    private transient ItX6BnZf attributes;
    private transient byte[] encoding;
    private transient Ls.LNd998w params;

    public MY3jR(Ls.LNd998w lNd998w) {
        init(lNd998w, null);
    }

    private void init(Ls.LNd998w lNd998w, ItX6BnZf itX6BnZf) {
        this.attributes = itX6BnZf;
        this.params = lNd998w;
        this.algorithm = AXWzg4r.q1ORKN(lNd998w.aXYSYCVY().aXYSYCVY());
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
            return wt.MY3jR.eLbhX59K(getEncoded(), ((MY3jR) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.encoding == null) {
            this.encoding = AAnYcst.eszJ2B0a(this.params, this.attributes);
        }
        return wt.MY3jR.oZ7qYn(this.encoding);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public Ls.LNd998w getKeyParams() {
        return this.params;
    }

    @Override // p062bt.LNd998w, p062bt.RFQ3AA8
    public RFQ3AA8 getParameterSpec() {
        return RFQ3AA8.eszJ2B0a(this.params.aXYSYCVY().aXYSYCVY());
    }

    @Override // p062bt.LNd998w
    public N1vNRFSd getPublicKey() {
        return new AAnYcst(this.params.eLbhX59K());
    }

    public int hashCode() {
        return wt.MY3jR.z3luKc(getEncoded());
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        init((Ls.LNd998w) Zs.MY3jR.aXYSYCVY(vI3TfJlk), vI3TfJlk.zDWsfFRp());
    }
}
