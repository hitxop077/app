package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Or.AAnYcst;
import Or.BcXKTU;
import Or.CPitRVD;
import Or.Wg91SLQ;
import Or.ZIAa4n;
import Tr.XbU7b;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p211gr.ItX6BnZf;
import p211gr.Jg4Z0Io9;
import p366ls.N1vNRFSd;
import p486pr.VI3TfJlk;
import wt.MY3jR;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class BCXDHPrivateKey implements N1vNRFSd {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    private final boolean hasPublicKey;
    transient int hashCode;
    transient AAnYcst xdhPrivateKey;
    transient AAnYcst xdhPublicKey;

    public BCXDHPrivateKey(AAnYcst aAnYcst) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.xdhPrivateKey = aAnYcst;
        this.xdhPublicKey = aAnYcst instanceof Wg91SLQ ? ((Wg91SLQ) aAnYcst).aXYSYCVY() : ((CPitRVD) aAnYcst).aXYSYCVY();
        this.hashCode = calculateHashCode();
    }

    private int calculateHashCode() {
        AAnYcst aAnYcst = this.xdhPublicKey;
        return (getAlgorithm().hashCode() * 31) + MY3jR.z3luKc(aAnYcst instanceof ZIAa4n ? ((ZIAa4n) aAnYcst).getEncoded() : ((BcXKTU) aAnYcst).getEncoded());
    }

    private VI3TfJlk getPrivateKeyInfo() {
        try {
            ItX6BnZf itX6BnZfFk0tr = ItX6BnZf.fk0tr(this.attributes);
            VI3TfJlk vI3TfJlkAXYSYCVY = XbU7b.aXYSYCVY(this.xdhPrivateKey, itX6BnZfFk0tr);
            return (!this.hasPublicKey || U080F.zDWsfFRp("org.bouncycastle.pkcs8.v1_info_only")) ? new VI3TfJlk(vI3TfJlkAXYSYCVY.qLLw0g(), vI3TfJlkAXYSYCVY.c1pvtY(), itX6BnZfFk0tr) : vI3TfJlkAXYSYCVY;
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivateKeyInfo(VI3TfJlk vI3TfJlk) throws IOException {
        AAnYcst aAnYcstAXYSYCVY;
        int iQ1ORKN = vI3TfJlk.q1ORKN();
        byte[] bArrEgsKh = ((iQ1ORKN == 32 || iQ1ORKN == 56) ? vI3TfJlk.dUI84() : Jg4Z0Io9.fk0tr(vI3TfJlk.c1pvtY())).egsKh();
        if (Yr.MY3jR.eLbhX59K.mTWLV(vI3TfJlk.qLLw0g().zDWsfFRp())) {
            Wg91SLQ wg91SLQ = new Wg91SLQ(bArrEgsKh);
            this.xdhPrivateKey = wg91SLQ;
            aAnYcstAXYSYCVY = wg91SLQ.aXYSYCVY();
        } else {
            CPitRVD cPitRVD = new CPitRVD(bArrEgsKh);
            this.xdhPrivateKey = cPitRVD;
            aAnYcstAXYSYCVY = cPitRVD.aXYSYCVY();
        }
        this.xdhPublicKey = aAnYcstAXYSYCVY;
        this.hashCode = calculateHashCode();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPrivateKeyInfo(VI3TfJlk.ivfTYNl((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public AAnYcst engineGetKeyParameters() {
        return this.xdhPrivateKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrivateKey)) {
            return false;
        }
        PrivateKey privateKey = (PrivateKey) obj;
        VI3TfJlk privateKeyInfo = getPrivateKeyInfo();
        VI3TfJlk privateKeyInfo2 = privateKey instanceof BCXDHPrivateKey ? ((BCXDHPrivateKey) privateKey).getPrivateKeyInfo() : VI3TfJlk.ivfTYNl(privateKey.getEncoded());
        if (privateKeyInfo != null && privateKeyInfo2 != null) {
            try {
                return MY3jR.n84TFkA9(privateKeyInfo.dUI84().getEncoded(), privateKeyInfo2.dUI84().getEncoded()) & MY3jR.n84TFkA9(privateKeyInfo.qLLw0g().getEncoded(), privateKeyInfo2.qLLw0g().getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        if (U080F.zDWsfFRp("org.bouncycastle.emulate.oracle")) {
            return "XDH";
        }
        return this.xdhPrivateKey instanceof Wg91SLQ ? "X448" : "X25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            VI3TfJlk privateKeyInfo = getPrivateKeyInfo();
            if (privateKeyInfo == null) {
                return null;
            }
            return privateKeyInfo.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // p366ls.N1vNRFSd
    public p366ls.XbU7b getPublicKey() {
        return new BCXDHPublicKey(this.xdhPublicKey);
    }

    public int hashCode() {
        return this.hashCode;
    }

    public String toString() {
        return Utils.keyToString("Private Key", getAlgorithm(), this.xdhPublicKey);
    }

    public BCXDHPrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        this.hasPublicKey = vI3TfJlk.sMxPLer();
        this.attributes = vI3TfJlk.zDWsfFRp() != null ? vI3TfJlk.zDWsfFRp().getEncoded() : null;
        populateFromPrivateKeyInfo(vI3TfJlk);
    }
}
