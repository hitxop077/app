package p429nt;

import Hs.GU39Hcg;
import Hs.HicDZW;
import Xs.AAnYcst;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.crypto.JQAVH;
import p062bt.O5Z56VT6;
import p211gr.BcXKTU;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p486pr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements PrivateKey, O5Z56VT6 {
    private static final long serialVersionUID = 1;
    private transient ItX6BnZf attributes;
    private transient AAnYcst params;
    private transient JmXmcSi treeDigest;

    public MY3jR(JmXmcSi jmXmcSi, AAnYcst aAnYcst) {
        this.treeDigest = jmXmcSi;
        this.params = aAnYcst;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.treeDigest = HicDZW.zDWsfFRp(vI3TfJlk.qLLw0g().qLLw0g()).ivfTYNl().zDWsfFRp();
        this.params = (AAnYcst) Zs.MY3jR.aXYSYCVY(vI3TfJlk);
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
            MY3jR mY3jR = (MY3jR) obj;
            if (this.treeDigest.mTWLV(mY3jR.treeDigest) && wt.MY3jR.eLbhX59K(this.params.eLbhX59K(), mY3jR.params.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return (this.params.aXYSYCVY() != null ? Zs.AAnYcst.eszJ2B0a(this.params, this.attributes) : new VI3TfJlk(new p696wr.AAnYcst(GU39Hcg.jAM6dcNA, new HicDZW(new p696wr.AAnYcst(this.treeDigest))), new BcXKTU(this.params.eLbhX59K()), this.attributes)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // p062bt.O5Z56VT6
    public byte[] getKeyData() {
        return this.params.eLbhX59K();
    }

    public JQAVH getKeyParams() {
        return this.params;
    }

    public JmXmcSi getTreeDigest() {
        return this.treeDigest;
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (wt.MY3jR.z3luKc(this.params.eLbhX59K()) * 37);
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
