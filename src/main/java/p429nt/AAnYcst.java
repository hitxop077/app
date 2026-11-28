package p429nt;

import Hs.GU39Hcg;
import Hs.HicDZW;
import Xs.RFQ3AA8;
import Zs.LNd998w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.crypto.JQAVH;
import p062bt.O5Z56VT6;
import p211gr.JmXmcSi;
import p696wr.O0DWnU;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements PublicKey, O5Z56VT6 {
    private static final long serialVersionUID = 1;
    private transient RFQ3AA8 params;
    private transient JmXmcSi treeDigest;

    public AAnYcst(JmXmcSi jmXmcSi, RFQ3AA8 rfq3aa8) {
        this.treeDigest = jmXmcSi;
        this.params = rfq3aa8;
    }

    private void init(O0DWnU o0DWnU) throws IOException {
        this.treeDigest = HicDZW.zDWsfFRp(o0DWnU.zDWsfFRp().qLLw0g()).ivfTYNl().zDWsfFRp();
        this.params = (RFQ3AA8) Zs.RFQ3AA8.eszJ2B0a(o0DWnU);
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
            if (this.treeDigest.mTWLV(aAnYcst.treeDigest) && MY3jR.eLbhX59K(this.params.eLbhX59K(), aAnYcst.params.eLbhX59K())) {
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
            return (this.params.aXYSYCVY() != null ? LNd998w.eszJ2B0a(this.params) : new O0DWnU(new p696wr.AAnYcst(GU39Hcg.jAM6dcNA, new HicDZW(new p696wr.AAnYcst(this.treeDigest))), this.params.eLbhX59K())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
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
        return this.treeDigest.hashCode() + (MY3jR.z3luKc(this.params.eLbhX59K()) * 37);
    }

    public AAnYcst(O0DWnU o0DWnU) throws IOException {
        init(o0DWnU);
    }
}
