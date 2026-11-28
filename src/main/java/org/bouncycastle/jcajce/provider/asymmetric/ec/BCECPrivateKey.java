package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Or.IMpOqqn;
import Or.PGzD6265;
import Or.XR9Xco;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p486pr.VI3TfJlk;
import p516qr.MY3jR;
import p547rs.AAnYcst;
import p547rs.Lx1jI;
import p577ss.N1vNRFSd;
import p577ss.RFQ3AA8;
import p696wr.O0DWnU;
import p725xr.SFMiYa;
import p725xr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class BCECPrivateKey implements ECPrivateKey, AAnYcst, Lx1jI {
    static final long serialVersionUID = 994553197664784084L;
    private String algorithm;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier;
    private transient PGzD6265 baseKey;
    private transient ProviderConfiguration configuration;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f4118d;
    private transient ECParameterSpec ecSpec;
    private transient byte[] encoding;
    private transient VI3TfJlk privateKeyInfo;
    private transient p211gr.AAnYcst publicKey;
    private boolean withCompression;

    public BCECPrivateKey() {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private static PGzD6265 convertToBaseKey(BCECPrivateKey bCECPrivateKey) {
        String strOsx7Pl0E;
        N1vNRFSd parameters = bCECPrivateKey.getParameters();
        if (parameters == null) {
            parameters = BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
        }
        return (!(bCECPrivateKey.getParameters() instanceof RFQ3AA8) || (strOsx7Pl0E = ((RFQ3AA8) bCECPrivateKey.getParameters()).osx7Pl0E()) == null) ? new PGzD6265(bCECPrivateKey.getD(), new XR9Xco(parameters.eszJ2B0a(), parameters.aXYSYCVY(), parameters.zDWsfFRp(), parameters.eLbhX59K(), parameters.ivfTYNl())) : new PGzD6265(bCECPrivateKey.getD(), new IMpOqqn(p725xr.RFQ3AA8.dUI84(strOsx7Pl0E), parameters.eszJ2B0a(), parameters.aXYSYCVY(), parameters.zDWsfFRp(), parameters.eLbhX59K(), parameters.ivfTYNl()));
    }

    private VI3TfJlk getPrivateKeyInfo() {
        if (this.privateKeyInfo == null) {
            XbU7b domainParametersFromName = ECUtils.getDomainParametersFromName(this.ecSpec, this.withCompression);
            ECParameterSpec eCParameterSpec = this.ecSpec;
            int orderBitLength = eCParameterSpec == null ? ECUtil.getOrderBitLength(this.configuration, null, getS()) : ECUtil.getOrderBitLength(this.configuration, eCParameterSpec.getOrder(), getS());
            try {
                this.privateKeyInfo = new VI3TfJlk(new p696wr.AAnYcst(SFMiYa.eeLOeo0r, domainParametersFromName), this.publicKey != null ? new MY3jR(orderBitLength, getS(), this.publicKey, domainParametersFromName) : new MY3jR(orderBitLength, getS(), domainParametersFromName));
            } catch (IOException unused) {
                return null;
            }
        }
        return this.privateKeyInfo;
    }

    private p211gr.AAnYcst getPublicKeyDetails(BCECPublicKey bCECPublicKey) {
        try {
            return O0DWnU.ivfTYNl(RkdvoZ.sMxPLer(bCECPublicKey.getEncoded())).dUI84();
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(VI3TfJlk vI3TfJlk) throws IOException {
        XbU7b xbU7bZDWsfFRp = XbU7b.zDWsfFRp(vI3TfJlk.qLLw0g().qLLw0g());
        this.ecSpec = EC5Util.convertToSpec(xbU7bZDWsfFRp, EC5Util.getCurve(this.configuration, xbU7bZDWsfFRp));
        p211gr.XbU7b xbU7bC1pvtY = vI3TfJlk.c1pvtY();
        if (xbU7bC1pvtY instanceof p211gr.VI3TfJlk) {
            this.f4118d = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY).ceTXybVl();
        } else {
            MY3jR mY3jRZDWsfFRp = MY3jR.zDWsfFRp(xbU7bC1pvtY);
            this.f4118d = mY3jRZDWsfFRp.ivfTYNl();
            this.publicKey = mY3jRZDWsfFRp.q1ORKN();
        }
        this.baseKey = convertToBaseKey(this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        byte[] bArr = (byte[]) objectInputStream.readObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPrivKeyInfo(VI3TfJlk.ivfTYNl(RkdvoZ.sMxPLer(bArr)));
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public PGzD6265 engineGetKeyParameters() {
        return this.baseKey;
    }

    public N1vNRFSd engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : this.configuration.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPrivateKey) {
            ECPrivateKey eCPrivateKey = (ECPrivateKey) obj;
            VI3TfJlk privateKeyInfo = getPrivateKeyInfo();
            VI3TfJlk privateKeyInfo2 = eCPrivateKey instanceof BCECPrivateKey ? ((BCECPrivateKey) eCPrivateKey).getPrivateKeyInfo() : VI3TfJlk.ivfTYNl(eCPrivateKey.getEncoded());
            if (privateKeyInfo != null && privateKeyInfo2 != null) {
                try {
                    return wt.MY3jR.n84TFkA9(getS().toByteArray(), eCPrivateKey.getS().toByteArray()) & wt.MY3jR.n84TFkA9(privateKeyInfo.qLLw0g().getEncoded(), privateKeyInfo2.qLLw0g().getEncoded());
                } catch (IOException unused) {
                }
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // p547rs.Lx1jI
    public p211gr.XbU7b getBagAttribute(JmXmcSi jmXmcSi) {
        return this.attrCarrier.getBagAttribute(jmXmcSi);
    }

    @Override // p547rs.Lx1jI
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // p547rs.AAnYcst
    public BigInteger getD() {
        return this.f4118d;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.encoding == null) {
            VI3TfJlk privateKeyInfo = getPrivateKeyInfo();
            if (privateKeyInfo == null) {
                return null;
            }
            try {
                this.encoding = privateKeyInfo.eLbhX59K(ASN1Encoding.DER);
            } catch (IOException unused) {
                return null;
            }
        }
        return wt.MY3jR.oZ7qYn(this.encoding);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // p547rs.AAnYcst, p547rs.MY3jR
    public N1vNRFSd getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.convertSpec(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return this.f4118d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, p211gr.XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return ECUtil.privateKeyToString("EC", this.f4118d, engineGetSpec());
    }

    public BCECPrivateKey(String str, PGzD6265 pGzD6265, BCECPublicKey bCECPublicKey, ECParameterSpec eCParameterSpec, ProviderConfiguration providerConfiguration) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4118d = pGzD6265.eLbhX59K();
        this.configuration = providerConfiguration;
        this.baseKey = pGzD6265;
        if (eCParameterSpec == null) {
            XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
            eCParameterSpec = new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue());
        }
        this.ecSpec = eCParameterSpec;
        this.publicKey = getPublicKeyDetails(bCECPublicKey);
    }

    public BCECPrivateKey(String str, PGzD6265 pGzD6265, BCECPublicKey bCECPublicKey, N1vNRFSd n1vNRFSd, ProviderConfiguration providerConfiguration) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4118d = pGzD6265.eLbhX59K();
        this.configuration = providerConfiguration;
        this.baseKey = pGzD6265;
        if (n1vNRFSd == null) {
            XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue());
        } else {
            this.ecSpec = EC5Util.convertSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), n1vNRFSd);
        }
        try {
            this.publicKey = getPublicKeyDetails(bCECPublicKey);
        } catch (Exception unused) {
            this.publicKey = null;
        }
    }

    public BCECPrivateKey(String str, PGzD6265 pGzD6265, ProviderConfiguration providerConfiguration) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4118d = pGzD6265.eLbhX59K();
        this.ecSpec = null;
        this.configuration = providerConfiguration;
        this.baseKey = pGzD6265;
    }

    public BCECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec, ProviderConfiguration providerConfiguration) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4118d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
        this.configuration = providerConfiguration;
        this.baseKey = convertToBaseKey(this);
    }

    public BCECPrivateKey(String str, BCECPrivateKey bCECPrivateKey) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4118d = bCECPrivateKey.f4118d;
        this.ecSpec = bCECPrivateKey.ecSpec;
        this.withCompression = bCECPrivateKey.withCompression;
        this.attrCarrier = bCECPrivateKey.attrCarrier;
        this.publicKey = bCECPrivateKey.publicKey;
        this.configuration = bCECPrivateKey.configuration;
        this.baseKey = bCECPrivateKey.baseKey;
    }

    public BCECPrivateKey(String str, VI3TfJlk vI3TfJlk, ProviderConfiguration providerConfiguration) throws IOException {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.configuration = providerConfiguration;
        populateFromPrivKeyInfo(vI3TfJlk);
    }

    public BCECPrivateKey(String str, p577ss.XbU7b xbU7b, ProviderConfiguration providerConfiguration) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4118d = xbU7b.aXYSYCVY();
        this.ecSpec = xbU7b.eszJ2B0a() != null ? EC5Util.convertSpec(EC5Util.convertCurve(xbU7b.eszJ2B0a().eszJ2B0a(), xbU7b.eszJ2B0a().ivfTYNl()), xbU7b.eszJ2B0a()) : null;
        this.configuration = providerConfiguration;
        this.baseKey = convertToBaseKey(this);
    }

    public BCECPrivateKey(ECPrivateKey eCPrivateKey, ProviderConfiguration providerConfiguration) {
        this.algorithm = lOwuPvixBgDWa.nHgqFNRwYdF;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4118d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
        this.configuration = providerConfiguration;
        this.baseKey = convertToBaseKey(this);
    }
}
