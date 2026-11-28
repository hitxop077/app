package org.bouncycastle.jce.provider;

import Or.PGzD6265;
import Or.XR9Xco;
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
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.Gyx10a;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p486pr.VI3TfJlk;
import p516qr.MY3jR;
import p547rs.AAnYcst;
import p547rs.Lx1jI;
import p577ss.LNd998w;
import p577ss.N1vNRFSd;
import p696wr.O0DWnU;
import p725xr.GU39Hcg;
import p725xr.JQAVH;
import p725xr.SFMiYa;
import p725xr.XbU7b;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class JCEECPrivateKey implements ECPrivateKey, AAnYcst, Lx1jI {
    private String algorithm;
    private PKCS12BagAttributeCarrierImpl attrCarrier;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f4132d;
    private ECParameterSpec ecSpec;
    private p211gr.AAnYcst publicKey;
    private boolean withCompression;

    public JCEECPrivateKey() {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private p211gr.AAnYcst getPublicKeyDetails(JCEECPublicKey jCEECPublicKey) {
        try {
            return O0DWnU.ivfTYNl(RkdvoZ.sMxPLer(jCEECPublicKey.getEncoded())).dUI84();
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(VI3TfJlk vI3TfJlk) throws IOException {
        XbU7b xbU7bZDWsfFRp = XbU7b.zDWsfFRp(vI3TfJlk.qLLw0g().qLLw0g());
        if (xbU7bZDWsfFRp.qLLw0g()) {
            JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(xbU7bZDWsfFRp.ivfTYNl());
            GU39Hcg namedCurveByOid = ECUtil.getNamedCurveByOid(jmXmcSiSgXstV);
            if (namedCurveByOid != null) {
                this.ecSpec = new LNd998w(ECUtil.getCurveName(jmXmcSiSgXstV), EC5Util.convertCurve(namedCurveByOid.zDWsfFRp(), namedCurveByOid.yxejkub()), EC5Util.convertPoint(namedCurveByOid.ivfTYNl()), namedCurveByOid.q1ORKN(), namedCurveByOid.dUI84());
            }
        } else if (xbU7bZDWsfFRp.dUI84()) {
            this.ecSpec = null;
        } else {
            GU39Hcg gU39HcgQLLw0g = GU39Hcg.qLLw0g(xbU7bZDWsfFRp.ivfTYNl());
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(gU39HcgQLLw0g.zDWsfFRp(), gU39HcgQLLw0g.yxejkub()), EC5Util.convertPoint(gU39HcgQLLw0g.ivfTYNl()), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84().intValue());
        }
        p211gr.XbU7b xbU7bC1pvtY = vI3TfJlk.c1pvtY();
        if (xbU7bC1pvtY instanceof p211gr.VI3TfJlk) {
            this.f4132d = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY).ceTXybVl();
            return;
        }
        MY3jR mY3jRZDWsfFRp = MY3jR.zDWsfFRp(xbU7bC1pvtY);
        this.f4132d = mY3jRZDWsfFRp.ivfTYNl();
        this.publicKey = mY3jRZDWsfFRp.q1ORKN();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPrivKeyInfo(VI3TfJlk.ivfTYNl(RkdvoZ.sMxPLer((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
        PKCS12BagAttributeCarrierImpl pKCS12BagAttributeCarrierImpl = new PKCS12BagAttributeCarrierImpl();
        this.attrCarrier = pKCS12BagAttributeCarrierImpl;
        pKCS12BagAttributeCarrierImpl.readObject(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
        this.attrCarrier.writeObject(objectOutputStream);
    }

    public N1vNRFSd engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPrivateKey)) {
            return false;
        }
        JCEECPrivateKey jCEECPrivateKey = (JCEECPrivateKey) obj;
        return getD().equals(jCEECPrivateKey.getD()) && engineGetSpec().equals(jCEECPrivateKey.engineGetSpec());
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
        return this.f4132d;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        XbU7b xbU7b;
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec instanceof LNd998w) {
            JmXmcSi namedCurveOid = ECUtil.getNamedCurveOid(((LNd998w) eCParameterSpec).eLbhX59K());
            if (namedCurveOid == null) {
                namedCurveOid = new JmXmcSi(((LNd998w) this.ecSpec).eLbhX59K());
            }
            xbU7b = new XbU7b(namedCurveOid);
        } else if (eCParameterSpec == null) {
            xbU7b = new XbU7b((Gyx10a) ROakya.vo5p9AUA);
        } else {
            p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            xbU7b = new XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
        }
        ECParameterSpec eCParameterSpec2 = this.ecSpec;
        int orderBitLength = eCParameterSpec2 == null ? ECUtil.getOrderBitLength(null, null, getS()) : ECUtil.getOrderBitLength(null, eCParameterSpec2.getOrder(), getS());
        MY3jR mY3jR = this.publicKey != null ? new MY3jR(orderBitLength, getS(), this.publicKey, xbU7b) : new MY3jR(orderBitLength, getS(), xbU7b);
        try {
            return (this.algorithm.equals("ECGOST3410") ? new VI3TfJlk(new p696wr.AAnYcst(p334kr.MY3jR.uTIfLNK0, xbU7b.toASN1Primitive()), mY3jR.toASN1Primitive()) : new VI3TfJlk(new p696wr.AAnYcst(SFMiYa.eeLOeo0r, xbU7b.toASN1Primitive()), mY3jR.toASN1Primitive())).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            return null;
        }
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
        return this.f4132d;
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
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append("EC Private Key");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("             S: ");
        stringBuffer.append(this.f4132d.toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public JCEECPrivateKey(String str, PGzD6265 pGzD6265) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4132d = pGzD6265.eLbhX59K();
        this.ecSpec = null;
    }

    public JCEECPrivateKey(String str, PGzD6265 pGzD6265, JCEECPublicKey jCEECPublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4132d = pGzD6265.eLbhX59K();
        if (eCParameterSpec == null) {
            XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
            eCParameterSpec = new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue());
        }
        this.ecSpec = eCParameterSpec;
        this.publicKey = getPublicKeyDetails(jCEECPublicKey);
    }

    public JCEECPrivateKey(String str, PGzD6265 pGzD6265, JCEECPublicKey jCEECPublicKey, N1vNRFSd n1vNRFSd) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4132d = pGzD6265.eLbhX59K();
        if (n1vNRFSd == null) {
            XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue());
        } else {
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), EC5Util.convertPoint(n1vNRFSd.aXYSYCVY()), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K().intValue());
        }
        this.publicKey = getPublicKeyDetails(jCEECPublicKey);
    }

    public JCEECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4132d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public JCEECPrivateKey(String str, JCEECPrivateKey jCEECPrivateKey) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4132d = jCEECPrivateKey.f4132d;
        this.ecSpec = jCEECPrivateKey.ecSpec;
        this.withCompression = jCEECPrivateKey.withCompression;
        this.attrCarrier = jCEECPrivateKey.attrCarrier;
        this.publicKey = jCEECPrivateKey.publicKey;
    }

    public JCEECPrivateKey(String str, p577ss.XbU7b xbU7b) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4132d = xbU7b.aXYSYCVY();
        this.ecSpec = xbU7b.eszJ2B0a() != null ? EC5Util.convertSpec(EC5Util.convertCurve(xbU7b.eszJ2B0a().eszJ2B0a(), xbU7b.eszJ2B0a().ivfTYNl()), xbU7b.eszJ2B0a()) : null;
    }

    public JCEECPrivateKey(ECPrivateKey eCPrivateKey) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4132d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public JCEECPrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        populateFromPrivKeyInfo(vI3TfJlk);
    }
}
