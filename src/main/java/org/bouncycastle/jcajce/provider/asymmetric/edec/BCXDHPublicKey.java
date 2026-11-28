package org.bouncycastle.jcajce.provider.asymmetric.edec;

import Or.AAnYcst;
import Or.BcXKTU;
import Or.ZIAa4n;
import Yr.MY3jR;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import p366ls.XbU7b;
import p696wr.O0DWnU;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class BCXDHPublicKey implements XbU7b {
    static final long serialVersionUID = 1;
    transient AAnYcst xdhPublicKey;

    public BCXDHPublicKey(AAnYcst aAnYcst) {
        this.xdhPublicKey = aAnYcst;
    }

    private void populateFromPubKeyInfo(O0DWnU o0DWnU) {
        byte[] bArrCeTXybVl = o0DWnU.dUI84().ceTXybVl();
        this.xdhPublicKey = MY3jR.eLbhX59K.mTWLV(o0DWnU.zDWsfFRp().zDWsfFRp()) ? new ZIAa4n(bArrCeTXybVl) : new BcXKTU(bArrCeTXybVl);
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
        return this.xdhPublicKey;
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
            return "XDH";
        }
        return this.xdhPublicKey instanceof ZIAa4n ? "X448" : "X25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.xdhPublicKey instanceof ZIAa4n) {
            byte[] bArr = KeyFactorySpi.x448Prefix;
            byte[] bArr2 = new byte[bArr.length + 56];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            ((ZIAa4n) this.xdhPublicKey).aXYSYCVY(bArr2, bArr.length);
            return bArr2;
        }
        byte[] bArr3 = KeyFactorySpi.x25519Prefix;
        byte[] bArr4 = new byte[bArr3.length + 32];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        ((BcXKTU) this.xdhPublicKey).aXYSYCVY(bArr4, bArr3.length);
        return bArr4;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // p366ls.XbU7b
    public BigInteger getU() {
        byte[] uEncoding = getUEncoding();
        wt.MY3jR.rrOpSI(uEncoding);
        return new BigInteger(1, uEncoding);
    }

    @Override // p366ls.XbU7b
    public byte[] getUEncoding() {
        AAnYcst aAnYcst = this.xdhPublicKey;
        return aAnYcst instanceof ZIAa4n ? ((ZIAa4n) aAnYcst).getEncoded() : ((BcXKTU) aAnYcst).getEncoded();
    }

    public int hashCode() {
        return wt.MY3jR.z3luKc(getEncoded());
    }

    public String toString() {
        return Utils.keyToString("Public Key", getAlgorithm(), this.xdhPublicKey);
    }

    public BCXDHPublicKey(O0DWnU o0DWnU) {
        populateFromPubKeyInfo(o0DWnU);
    }

    public BCXDHPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        AAnYcst bcXKTU;
        int length = bArr.length;
        if (!Utils.isValidPrefix(bArr, bArr2)) {
            throw new InvalidKeySpecException("raw key data not recognised");
        }
        if (bArr2.length - length == 56) {
            bcXKTU = new ZIAa4n(bArr2, length);
        } else {
            if (bArr2.length - length != 32) {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            bcXKTU = new BcXKTU(bArr2, length);
        }
        this.xdhPublicKey = bcXKTU;
    }
}
