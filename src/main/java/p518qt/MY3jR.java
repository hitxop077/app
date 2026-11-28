package p518qt;

import Hs.VVpVRy;
import Zs.AAnYcst;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.crypto.JQAVH;
import p032at.O5Z56VT6;
import p062bt.XR9Xco;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p486pr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements PrivateKey, XR9Xco {
    private static final long serialVersionUID = 7682140473044521395L;
    private transient ItX6BnZf attributes;
    private transient O5Z56VT6 keyParams;
    private transient JmXmcSi treeDigest;

    public MY3jR(JmXmcSi jmXmcSi, O5Z56VT6 o5z56vt6) {
        this.treeDigest = jmXmcSi;
        this.keyParams = o5z56vt6;
    }

    private void init(VI3TfJlk vI3TfJlk) throws IOException {
        this.attributes = vI3TfJlk.zDWsfFRp();
        this.treeDigest = VVpVRy.ivfTYNl(vI3TfJlk.qLLw0g().qLLw0g()).qLLw0g().zDWsfFRp();
        this.keyParams = (O5Z56VT6) Zs.MY3jR.aXYSYCVY(vI3TfJlk);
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
            if (this.treeDigest.mTWLV(mY3jR.treeDigest) && wt.MY3jR.eLbhX59K(this.keyParams.oZ7qYn(), mY3jR.keyParams.oZ7qYn())) {
                return true;
            }
        }
        return false;
    }

    @Override // p062bt.XR9Xco
    public XR9Xco extractKeyShard(int i10) {
        return new MY3jR(this.treeDigest, this.keyParams.eLbhX59K(i10));
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSSMT";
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

    @Override // p062bt.XR9Xco
    public int getHeight() {
        return this.keyParams.ivfTYNl().eszJ2B0a();
    }

    @Override // p062bt.XR9Xco
    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            return this.keyParams.zDWsfFRp();
        }
        throw new IllegalStateException("key exhausted");
    }

    public JQAVH getKeyParams() {
        return this.keyParams;
    }

    @Override // p062bt.XR9Xco
    public int getLayers() {
        return this.keyParams.ivfTYNl().aXYSYCVY();
    }

    @Override // p062bt.XR9Xco
    public String getTreeDigest() {
        return N1vNRFSd.aXYSYCVY(this.treeDigest);
    }

    public JmXmcSi getTreeDigestOID() {
        return this.treeDigest;
    }

    @Override // p062bt.XR9Xco
    public long getUsagesRemaining() {
        return this.keyParams.osx7Pl0E();
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (wt.MY3jR.z3luKc(this.keyParams.oZ7qYn()) * 37);
    }

    public MY3jR(VI3TfJlk vI3TfJlk) throws IOException {
        init(vI3TfJlk);
    }
}
