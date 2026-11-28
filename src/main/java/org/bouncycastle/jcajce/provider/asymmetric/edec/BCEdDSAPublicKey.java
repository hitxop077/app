package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Or.AAnYcst;
import Or.AfGFIA;
import Or.ZKBAd;
import Yr.MY3jR;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import p366ls.RFQ3AA8;
import p696wr.O0DWnU;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class BCEdDSAPublicKey implements RFQ3AA8 {
    static final long serialVersionUID = 1;
    transient AAnYcst eddsaPublicKey;

    public BCEdDSAPublicKey(AAnYcst aAnYcst) {
        this.eddsaPublicKey = aAnYcst;
    }

    private void populateFromPubKeyInfo(O0DWnU o0DWnU) {
        byte[] bArrCeTXybVl = o0DWnU.dUI84().ceTXybVl();
        this.eddsaPublicKey = MY3jR.ivfTYNl.mTWLV(o0DWnU.zDWsfFRp().zDWsfFRp()) ? new AfGFIA(bArrCeTXybVl) : new ZKBAd(bArrCeTXybVl);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(O0DWnU.ivfTYNl((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public AAnYcst engineGetKeyParameters() {
        return this.eddsaPublicKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PublicKey) {
            return wt.MY3jR.eLbhX59K(((PublicKey) obj).getEncoded(), getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        if (U080F.zDWsfFRp("org.bouncycastle.emulate.oracle")) {
            return "EdDSA";
        }
        return this.eddsaPublicKey instanceof AfGFIA ? "Ed448" : "Ed25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.eddsaPublicKey instanceof AfGFIA) {
            byte[] bArr = KeyFactorySpi.Ed448Prefix;
            byte[] bArr2 = new byte[bArr.length + 57];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            ((AfGFIA) this.eddsaPublicKey).aXYSYCVY(bArr2, bArr.length);
            return bArr2;
        }
        byte[] bArr3 = KeyFactorySpi.Ed25519Prefix;
        byte[] bArr4 = new byte[bArr3.length + 32];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        ((ZKBAd) this.eddsaPublicKey).aXYSYCVY(bArr4, bArr3.length);
        return bArr4;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // p366ls.RFQ3AA8
    public byte[] getPointEncoding() {
        AAnYcst aAnYcst = this.eddsaPublicKey;
        return aAnYcst instanceof AfGFIA ? ((AfGFIA) aAnYcst).getEncoded() : ((ZKBAd) aAnYcst).getEncoded();
    }

    public int hashCode() {
        return wt.MY3jR.z3luKc(getEncoded());
    }

    public String toString() {
        return Utils.keyToString("Public Key", getAlgorithm(), this.eddsaPublicKey);
    }

    public BCEdDSAPublicKey(O0DWnU o0DWnU) {
        populateFromPubKeyInfo(o0DWnU);
    }

    public BCEdDSAPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        AAnYcst zKBAd;
        int length = bArr.length;
        if (!Utils.isValidPrefix(bArr, bArr2)) {
            throw new InvalidKeySpecException("raw key data not recognised");
        }
        if (bArr2.length - length == 57) {
            zKBAd = new AfGFIA(bArr2, length);
        } else {
            if (bArr2.length - length != 32) {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            zKBAd = new ZKBAd(bArr2, length);
        }
        this.eddsaPublicKey = zKBAd;
    }
}
