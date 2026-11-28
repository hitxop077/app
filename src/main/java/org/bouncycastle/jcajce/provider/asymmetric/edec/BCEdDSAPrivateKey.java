package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Or.AfGFIA;
import Or.GMtmhHQ;
import Or.Qq2TyU2J;
import Or.ZKBAd;
import Tr.XbU7b;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import p211gr.ItX6BnZf;
import p211gr.Jg4Z0Io9;
import p366ls.AAnYcst;
import p366ls.RFQ3AA8;
import p486pr.VI3TfJlk;
import wt.MY3jR;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class BCEdDSAPrivateKey implements AAnYcst {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    transient Or.AAnYcst eddsaPrivateKey;
    transient Or.AAnYcst eddsaPublicKey;
    private final boolean hasPublicKey;
    transient int hashCode;

    public BCEdDSAPrivateKey(Or.AAnYcst aAnYcst) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.eddsaPrivateKey = aAnYcst;
        this.eddsaPublicKey = aAnYcst instanceof Qq2TyU2J ? ((Qq2TyU2J) aAnYcst).aXYSYCVY() : ((GMtmhHQ) aAnYcst).aXYSYCVY();
        this.hashCode = calculateHashCode();
    }

    private int calculateHashCode() {
        Or.AAnYcst aAnYcst = this.eddsaPublicKey;
        return (getAlgorithm().hashCode() * 31) + MY3jR.z3luKc(aAnYcst instanceof AfGFIA ? ((AfGFIA) aAnYcst).getEncoded() : ((ZKBAd) aAnYcst).getEncoded());
    }

    private VI3TfJlk getPrivateKeyInfo() {
        try {
            ItX6BnZf itX6BnZfFk0tr = ItX6BnZf.fk0tr(this.attributes);
            VI3TfJlk vI3TfJlkAXYSYCVY = XbU7b.aXYSYCVY(this.eddsaPrivateKey, itX6BnZfFk0tr);
            return (!this.hasPublicKey || U080F.zDWsfFRp("org.bouncycastle.pkcs8.v1_info_only")) ? new VI3TfJlk(vI3TfJlkAXYSYCVY.qLLw0g(), vI3TfJlkAXYSYCVY.c1pvtY(), itX6BnZfFk0tr) : vI3TfJlkAXYSYCVY;
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivateKeyInfo(VI3TfJlk vI3TfJlk) throws IOException {
        Or.AAnYcst aAnYcstAXYSYCVY;
        byte[] bArrEgsKh = Jg4Z0Io9.fk0tr(vI3TfJlk.c1pvtY()).egsKh();
        if (Yr.MY3jR.ivfTYNl.mTWLV(vI3TfJlk.qLLw0g().zDWsfFRp())) {
            Qq2TyU2J qq2TyU2J = new Qq2TyU2J(bArrEgsKh);
            this.eddsaPrivateKey = qq2TyU2J;
            aAnYcstAXYSYCVY = qq2TyU2J.aXYSYCVY();
        } else {
            GMtmhHQ gMtmhHQ = new GMtmhHQ(bArrEgsKh);
            this.eddsaPrivateKey = gMtmhHQ;
            aAnYcstAXYSYCVY = gMtmhHQ.aXYSYCVY();
        }
        this.eddsaPublicKey = aAnYcstAXYSYCVY;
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

    public Or.AAnYcst engineGetKeyParameters() {
        return this.eddsaPrivateKey;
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
        VI3TfJlk privateKeyInfo2 = privateKey instanceof BCEdDSAPrivateKey ? ((BCEdDSAPrivateKey) privateKey).getPrivateKeyInfo() : VI3TfJlk.ivfTYNl(privateKey.getEncoded());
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
            return "EdDSA";
        }
        return this.eddsaPrivateKey instanceof Qq2TyU2J ? "Ed448" : "Ed25519";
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

    @Override // p366ls.AAnYcst
    public RFQ3AA8 getPublicKey() {
        return new BCEdDSAPublicKey(this.eddsaPublicKey);
    }

    public int hashCode() {
        return this.hashCode;
    }

    public String toString() {
        return Utils.keyToString("Private Key", getAlgorithm(), this.eddsaPublicKey);
    }

    public BCEdDSAPrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        this.hasPublicKey = vI3TfJlk.sMxPLer();
        this.attributes = vI3TfJlk.zDWsfFRp() != null ? vI3TfJlk.zDWsfFRp().getEncoded() : null;
        populateFromPrivateKeyInfo(vI3TfJlk);
    }
}
