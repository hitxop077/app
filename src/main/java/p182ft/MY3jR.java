package p182ft;

import Ns.RFQ3AA8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import p062bt.GU39Hcg;
import p062bt.W7Cnq5;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;
import p488pt.AAnYcst;
import p548rt.LNd998w;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements W7Cnq5 {
    private static final long serialVersionUID = 1;
    private transient String algorithm;
    private transient ItX6BnZf attributes;
    private transient byte[] encoding;
    private transient RFQ3AA8 params;

    public MY3jR(RFQ3AA8 rfq3aa8) {
        init(rfq3aa8, null);
    }

    private void init(RFQ3AA8 rfq3aa8, ItX6BnZf itX6BnZf) {
        this.attributes = itX6BnZf;
        this.params = rfq3aa8;
        this.algorithm = AXWzg4r.q1ORKN(rfq3aa8.aXYSYCVY().aXYSYCVY());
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

    public RFQ3AA8 getKeyParams() {
        return this.params;
    }

    @Override // p062bt.W7Cnq5, p062bt.XbU7b
    public LNd998w getParameterSpec() {
        return LNd998w.eszJ2B0a(this.params.aXYSYCVY().aXYSYCVY());
    }

    @Override // p062bt.W7Cnq5
    public GU39Hcg getPublicKey() {
        return new AAnYcst(new Ns.LNd998w(this.params.aXYSYCVY(), this.params.zDWsfFRp()));
    }

    public int hashCode() {
        return wt.MY3jR.z3luKc(getEncoded());
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        init((RFQ3AA8) Zs.MY3jR.aXYSYCVY(vI3TfJlk), vI3TfJlk.zDWsfFRp());
    }
}
