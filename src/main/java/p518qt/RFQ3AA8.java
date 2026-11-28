package p518qt;

import Hs.Bv3FS;
import Zs.AAnYcst;
import Zs.MY3jR;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.crypto.JQAVH;
import p032at.LksRT6;
import p062bt.H8UuVVi;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p486pr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements PrivateKey, H8UuVVi {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient ItX6BnZf attributes;
    private transient LksRT6 keyParams;
    private transient JmXmcSi treeDigest;

    public RFQ3AA8(JmXmcSi jmXmcSi, LksRT6 lksRT6) {
        this.treeDigest = jmXmcSi;
        this.keyParams = lksRT6;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.treeDigest = Bv3FS.ivfTYNl(vI3TfJlk.qLLw0g().qLLw0g()).dUI84().zDWsfFRp();
        this.keyParams = (LksRT6) MY3jR.aXYSYCVY(vI3TfJlk);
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
        if (obj instanceof RFQ3AA8) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            if (this.treeDigest.mTWLV(rfq3aa8.treeDigest) && wt.MY3jR.eLbhX59K(this.keyParams.dUI84(), rfq3aa8.keyParams.dUI84())) {
                return true;
            }
        }
        return false;
    }

    @Override // p062bt.H8UuVVi
    public H8UuVVi extractKeyShard(int i10) {
        return new RFQ3AA8(this.treeDigest, this.keyParams.eLbhX59K(i10));
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return AAnYcst.eszJ2B0a(this.keyParams, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // p062bt.H8UuVVi
    public int getHeight() {
        return this.keyParams.ivfTYNl().aXYSYCVY();
    }

    @Override // p062bt.H8UuVVi
    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            return this.keyParams.zDWsfFRp();
        }
        throw new IllegalStateException("key exhausted");
    }

    public JQAVH getKeyParams() {
        return this.keyParams;
    }

    @Override // p062bt.H8UuVVi
    public String getTreeDigest() {
        return N1vNRFSd.aXYSYCVY(this.treeDigest);
    }

    public JmXmcSi getTreeDigestOID() {
        return this.treeDigest;
    }

    @Override // p062bt.H8UuVVi
    public long getUsagesRemaining() {
        return this.keyParams.osx7Pl0E();
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (wt.MY3jR.z3luKc(this.keyParams.dUI84()) * 37);
    }

    public RFQ3AA8(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
