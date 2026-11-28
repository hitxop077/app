package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Or.FtRxP0tp;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p211gr.JmXmcSi;
import p211gr.XbU7b;
import p486pr.O5Z56VT6;
import p486pr.SFMiYa;
import p547rs.Lx1jI;
import p696wr.AAnYcst;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class BCRSAPrivateKey implements RSAPrivateKey, Lx1jI {
    private static BigInteger ZERO = BigInteger.valueOf(0);
    static final long serialVersionUID = 5110188922551353628L;
    protected transient AAnYcst algorithmIdentifier;
    private byte[] algorithmIdentifierEnc;
    protected transient PKCS12BagAttributeCarrierImpl attrCarrier;
    protected BigInteger modulus;
    protected BigInteger privateExponent;
    protected transient FtRxP0tp rsaPrivateKey;

    public BCRSAPrivateKey(FtRxP0tp ftRxP0tp) {
        AAnYcst aAnYcst = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aAnYcst);
        this.algorithmIdentifier = aAnYcst;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.modulus = ftRxP0tp.zDWsfFRp();
        this.privateExponent = ftRxP0tp.aXYSYCVY();
        this.rsaPrivateKey = ftRxP0tp;
    }

    private static byte[] getEncoding(AAnYcst aAnYcst) {
        try {
            return aAnYcst.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        if (this.algorithmIdentifierEnc == null) {
            this.algorithmIdentifierEnc = getEncoding(BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER);
        }
        this.algorithmIdentifier = AAnYcst.dUI84(this.algorithmIdentifierEnc);
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.rsaPrivateKey = new FtRxP0tp(true, this.modulus, this.privateExponent);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public FtRxP0tp engineGetKeyParameters() {
        return this.rsaPrivateKey;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RSAPrivateKey)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) obj;
        return getModulus().equals(rSAPrivateKey.getModulus()) && getPrivateExponent().equals(rSAPrivateKey.getPrivateExponent());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithmIdentifier.zDWsfFRp().mTWLV(SFMiYa.ydGaB1bU) ? "RSASSA-PSS" : "RSA";
    }

    @Override // p547rs.Lx1jI
    public XbU7b getBagAttribute(JmXmcSi jmXmcSi) {
        return this.attrCarrier.getBagAttribute(jmXmcSi);
    }

    @Override // p547rs.Lx1jI
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        AAnYcst aAnYcst = this.algorithmIdentifier;
        BigInteger modulus = getModulus();
        BigInteger bigInteger = ZERO;
        BigInteger privateExponent = getPrivateExponent();
        BigInteger bigInteger2 = ZERO;
        return KeyUtil.getEncodedPrivateKeyInfo(aAnYcst, new O5Z56VT6(modulus, bigInteger, privateExponent, bigInteger2, bigInteger2, bigInteger2, bigInteger2, bigInteger2));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        return this.modulus;
    }

    @Override // java.security.interfaces.RSAPrivateKey
    public BigInteger getPrivateExponent() {
        return this.privateExponent;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPrivateExponent().hashCode();
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append("RSA Private Key [");
        stringBuffer.append(RSAUtil.generateKeyFingerprint(getModulus()));
        stringBuffer.append("],[]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public BCRSAPrivateKey(RSAPrivateKey rSAPrivateKey) {
        AAnYcst aAnYcst = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aAnYcst);
        this.algorithmIdentifier = aAnYcst;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.modulus = rSAPrivateKey.getModulus();
        this.privateExponent = rSAPrivateKey.getPrivateExponent();
        this.rsaPrivateKey = new FtRxP0tp(true, this.modulus, this.privateExponent);
    }

    public BCRSAPrivateKey(RSAPrivateKeySpec rSAPrivateKeySpec) {
        AAnYcst aAnYcst = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aAnYcst);
        this.algorithmIdentifier = aAnYcst;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.modulus = rSAPrivateKeySpec.getModulus();
        this.privateExponent = rSAPrivateKeySpec.getPrivateExponent();
        this.rsaPrivateKey = new FtRxP0tp(true, this.modulus, this.privateExponent);
    }

    public BCRSAPrivateKey(AAnYcst aAnYcst, FtRxP0tp ftRxP0tp) {
        AAnYcst aAnYcst2 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aAnYcst2);
        this.algorithmIdentifier = aAnYcst2;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithmIdentifier = aAnYcst;
        this.algorithmIdentifierEnc = getEncoding(aAnYcst);
        this.modulus = ftRxP0tp.zDWsfFRp();
        this.privateExponent = ftRxP0tp.aXYSYCVY();
        this.rsaPrivateKey = ftRxP0tp;
    }

    public BCRSAPrivateKey(AAnYcst aAnYcst, O5Z56VT6 o5z56vt6) {
        AAnYcst aAnYcst2 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(aAnYcst2);
        this.algorithmIdentifier = aAnYcst2;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithmIdentifier = aAnYcst;
        this.algorithmIdentifierEnc = getEncoding(aAnYcst);
        this.modulus = o5z56vt6.q1ORKN();
        this.privateExponent = o5z56vt6.sMxPLer();
        this.rsaPrivateKey = new FtRxP0tp(true, this.modulus, this.privateExponent);
    }
}
