package p152et;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import p062bt.N1vNRFSd;
import p548rt.RFQ3AA8;
import p696wr.O0DWnU;
import wt.AXWzg4r;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements N1vNRFSd {
    private static final long serialVersionUID = 1;
    private transient String algorithm;
    private transient byte[] encoding;
    private transient Ls.N1vNRFSd params;

    public AAnYcst(Ls.N1vNRFSd n1vNRFSd) {
        init(n1vNRFSd);
    }

    private void init(Ls.N1vNRFSd n1vNRFSd) {
        this.params = n1vNRFSd;
        this.algorithm = AXWzg4r.q1ORKN(n1vNRFSd.aXYSYCVY().aXYSYCVY());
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
            return MY3jR.eLbhX59K(getEncoded(), ((AAnYcst) obj).getEncoded());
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
            this.encoding = p488pt.AAnYcst.eLbhX59K(this.params);
        }
        return MY3jR.oZ7qYn(this.encoding);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public Ls.N1vNRFSd getKeyParams() {
        return this.params;
    }

    @Override // p062bt.N1vNRFSd, p062bt.RFQ3AA8
    public RFQ3AA8 getParameterSpec() {
        return RFQ3AA8.eszJ2B0a(this.params.aXYSYCVY().aXYSYCVY());
    }

    public int hashCode() {
        return MY3jR.z3luKc(getEncoded());
    }

    public AAnYcst(O0DWnU o0DWnU) throws IOException {
        init(o0DWnU);
    }

    private void init(O0DWnU o0DWnU) throws IOException {
        init((Ls.N1vNRFSd) Zs.RFQ3AA8.eszJ2B0a(o0DWnU));
    }
}
