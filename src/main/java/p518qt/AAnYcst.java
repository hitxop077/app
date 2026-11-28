package p518qt;

import Zs.LNd998w;
import Zs.RFQ3AA8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.crypto.JQAVH;
import p032at.AXWzg4r;
import p211gr.JmXmcSi;
import p696wr.O0DWnU;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements PublicKey {
    private static final long serialVersionUID = 3230324130542413475L;
    private transient AXWzg4r keyParams;
    private transient JmXmcSi treeDigest;

    public AAnYcst(JmXmcSi jmXmcSi, AXWzg4r aXWzg4r) {
        this.treeDigest = jmXmcSi;
        this.keyParams = aXWzg4r;
    }

    private void init(O0DWnU o0DWnU) throws IOException {
        AXWzg4r aXWzg4r = (AXWzg4r) RFQ3AA8.eszJ2B0a(o0DWnU);
        this.keyParams = aXWzg4r;
        this.treeDigest = N1vNRFSd.eszJ2B0a(aXWzg4r.aXYSYCVY());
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
            AAnYcst aAnYcst = (AAnYcst) obj;
            if (this.treeDigest.mTWLV(aAnYcst.treeDigest) && MY3jR.eLbhX59K(this.keyParams.osx7Pl0E(), aAnYcst.keyParams.osx7Pl0E())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return LNd998w.eszJ2B0a(this.keyParams).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int getHeight() {
        return this.keyParams.eLbhX59K().eszJ2B0a();
    }

    public JQAVH getKeyParams() {
        return this.keyParams;
    }

    public int getLayers() {
        return this.keyParams.eLbhX59K().aXYSYCVY();
    }

    public String getTreeDigest() {
        return N1vNRFSd.aXYSYCVY(this.treeDigest);
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (MY3jR.z3luKc(this.keyParams.osx7Pl0E()) * 37);
    }

    public AAnYcst(O0DWnU o0DWnU) throws IOException {
        init(o0DWnU);
    }
}
