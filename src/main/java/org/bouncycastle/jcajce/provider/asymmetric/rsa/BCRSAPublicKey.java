package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Or.FtRxP0tp;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p211gr.ROakya;
import p486pr.AXWzg4r;
import p486pr.SFMiYa;
import p696wr.AAnYcst;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class BCRSAPublicKey implements RSAPublicKey {
    static final AAnYcst DEFAULT_ALGORITHM_IDENTIFIER = new AAnYcst(SFMiYa.gA0EO, ROakya.vo5p9AUA);
    static final long serialVersionUID = 2675817738516720772L;
    private transient AAnYcst algorithmIdentifier;
    private BigInteger modulus;
    private BigInteger publicExponent;
    private transient FtRxP0tp rsaPublicKey;

    public BCRSAPublicKey(FtRxP0tp ftRxP0tp) {
        this(DEFAULT_ALGORITHM_IDENTIFIER, ftRxP0tp);
    }

    private void populateFromPublicKeyInfo(O0DWnU o0DWnU) {
        try {
            AXWzg4r aXWzg4rZDWsfFRp = AXWzg4r.zDWsfFRp(o0DWnU.qLLw0g());
            this.algorithmIdentifier = o0DWnU.zDWsfFRp();
            this.modulus = aXWzg4rZDWsfFRp.ivfTYNl();
            this.publicExponent = aXWzg4rZDWsfFRp.dUI84();
            this.rsaPublicKey = new FtRxP0tp(false, this.modulus, this.publicExponent);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in RSA public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        try {
            this.algorithmIdentifier = AAnYcst.dUI84(objectInputStream.readObject());
        } catch (Exception unused) {
            this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        }
        this.rsaPublicKey = new FtRxP0tp(false, this.modulus, this.publicExponent);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        if (this.algorithmIdentifier.equals(DEFAULT_ALGORITHM_IDENTIFIER)) {
            return;
        }
        objectOutputStream.writeObject(this.algorithmIdentifier.getEncoded());
    }

    public FtRxP0tp engineGetKeyParameters() {
        return this.rsaPublicKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPublicKey)) {
            return false;
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) obj;
        return getModulus().equals(rSAPublicKey.getModulus()) && getPublicExponent().equals(rSAPublicKey.getPublicExponent());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithmIdentifier.zDWsfFRp().mTWLV(SFMiYa.ydGaB1bU) ? "RSASSA-PSS" : "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return KeyUtil.getEncodedSubjectPublicKeyInfo(this.algorithmIdentifier, new AXWzg4r(getModulus(), getPublicExponent()));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        return this.modulus;
    }

    @Override // java.security.interfaces.RSAPublicKey
    public BigInteger getPublicExponent() {
        return this.publicExponent;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPublicExponent().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = wt.AXWzg4r.zDWsfFRp();
        stringBuffer.append("RSA Public Key [");
        stringBuffer.append(RSAUtil.generateKeyFingerprint(getModulus()));
        stringBuffer.append("]");
        stringBuffer.append(",[");
        stringBuffer.append(RSAUtil.generateExponentFingerprint(getPublicExponent()));
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("        modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("public exponent: ");
        stringBuffer.append(getPublicExponent().toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public BCRSAPublicKey(RSAPublicKey rSAPublicKey) {
        this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        this.modulus = rSAPublicKey.getModulus();
        this.publicExponent = rSAPublicKey.getPublicExponent();
        this.rsaPublicKey = new FtRxP0tp(false, this.modulus, this.publicExponent);
    }

    public BCRSAPublicKey(RSAPublicKeySpec rSAPublicKeySpec) {
        this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        this.modulus = rSAPublicKeySpec.getModulus();
        this.publicExponent = rSAPublicKeySpec.getPublicExponent();
        this.rsaPublicKey = new FtRxP0tp(false, this.modulus, this.publicExponent);
    }

    public BCRSAPublicKey(AAnYcst aAnYcst, FtRxP0tp ftRxP0tp) {
        this.algorithmIdentifier = aAnYcst;
        this.modulus = ftRxP0tp.zDWsfFRp();
        this.publicExponent = ftRxP0tp.aXYSYCVY();
        this.rsaPublicKey = ftRxP0tp;
    }

    public BCRSAPublicKey(O0DWnU o0DWnU) {
        populateFromPublicKeyInfo(o0DWnU);
    }
}
