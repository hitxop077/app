package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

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
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.Gyx10a;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p334kr.XbU7b;
import p486pr.VI3TfJlk;
import p487ps.MY3jR;
import p547rs.AAnYcst;
import p547rs.Lx1jI;
import p577ss.LNd998w;
import p577ss.N1vNRFSd;
import p577ss.RFQ3AA8;
import p696wr.O0DWnU;
import p725xr.GU39Hcg;
import p725xr.JQAVH;

/* JADX INFO: loaded from: classes5.dex */
public class BCECGOST3410_2012PrivateKey implements ECPrivateKey, AAnYcst, Lx1jI {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f4120d;
    private transient ECParameterSpec ecSpec;
    private transient XbU7b gostParams;
    private transient p211gr.AAnYcst publicKey;
    private boolean withCompression;

    public BCECGOST3410_2012PrivateKey() {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void extractBytes(byte[] bArr, int i10, int i11, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(byteArray, 0, bArr2, i10 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i12 = 0; i12 != i10; i12++) {
            bArr[i11 + i12] = byteArray[(byteArray.length - 1) - i12];
        }
    }

    private p211gr.AAnYcst getPublicKeyDetails(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        return O0DWnU.ivfTYNl(bCECGOST3410_2012PublicKey.getEncoded()).dUI84();
    }

    private void populateFromPrivKeyInfo(VI3TfJlk vI3TfJlk) throws IOException {
        LNd998w lNd998w;
        RkdvoZ aSN1Primitive = vI3TfJlk.qLLw0g().qLLw0g().toASN1Primitive();
        if ((aSN1Primitive instanceof AliKj1I) && AliKj1I.egsKh(aSN1Primitive).size() <= 3) {
            XbU7b xbU7bDUI84 = XbU7b.dUI84(vI3TfJlk.qLLw0g().qLLw0g());
            this.gostParams = xbU7bDUI84;
            RFQ3AA8 rfq3aa8EszJ2B0a = MY3jR.eszJ2B0a(p334kr.AAnYcst.q1ORKN(xbU7bDUI84.qLLw0g()));
            this.ecSpec = new LNd998w(p334kr.AAnYcst.q1ORKN(this.gostParams.qLLw0g()), EC5Util.convertCurve(rfq3aa8EszJ2B0a.eszJ2B0a(), rfq3aa8EszJ2B0a.ivfTYNl()), EC5Util.convertPoint(rfq3aa8EszJ2B0a.aXYSYCVY()), rfq3aa8EszJ2B0a.zDWsfFRp(), rfq3aa8EszJ2B0a.eLbhX59K());
            Jg4Z0Io9 jg4Z0Io9DUI84 = vI3TfJlk.dUI84();
            if (jg4Z0Io9DUI84.egsKh().length == 32 || jg4Z0Io9DUI84.egsKh().length == 64) {
                this.f4120d = new BigInteger(1, wt.MY3jR.sVizei(jg4Z0Io9DUI84.egsKh()));
                return;
            }
            p211gr.XbU7b xbU7bC1pvtY = vI3TfJlk.c1pvtY();
            if (xbU7bC1pvtY instanceof p211gr.VI3TfJlk) {
                this.f4120d = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY).egsKh();
                return;
            } else {
                this.f4120d = new BigInteger(1, wt.MY3jR.sVizei(Jg4Z0Io9.fk0tr(xbU7bC1pvtY).egsKh()));
                return;
            }
        }
        p725xr.XbU7b xbU7bZDWsfFRp = p725xr.XbU7b.zDWsfFRp(vI3TfJlk.qLLw0g().qLLw0g());
        if (xbU7bZDWsfFRp.qLLw0g()) {
            JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(xbU7bZDWsfFRp.ivfTYNl());
            GU39Hcg namedCurveByOid = ECUtil.getNamedCurveByOid(jmXmcSiSgXstV);
            if (namedCurveByOid == null) {
                GU39Hcg gU39HcgQLLw0g = p334kr.AAnYcst.qLLw0g(jmXmcSiSgXstV);
                lNd998w = new LNd998w(p334kr.AAnYcst.q1ORKN(jmXmcSiSgXstV), EC5Util.convertCurve(gU39HcgQLLw0g.zDWsfFRp(), gU39HcgQLLw0g.yxejkub()), EC5Util.convertPoint(gU39HcgQLLw0g.ivfTYNl()), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84());
            } else {
                lNd998w = new LNd998w(ECUtil.getCurveName(jmXmcSiSgXstV), EC5Util.convertCurve(namedCurveByOid.zDWsfFRp(), namedCurveByOid.yxejkub()), EC5Util.convertPoint(namedCurveByOid.ivfTYNl()), namedCurveByOid.q1ORKN(), namedCurveByOid.dUI84());
            }
            this.ecSpec = lNd998w;
        } else if (xbU7bZDWsfFRp.dUI84()) {
            this.ecSpec = null;
        } else {
            GU39Hcg gU39HcgQLLw0g2 = GU39Hcg.qLLw0g(xbU7bZDWsfFRp.ivfTYNl());
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(gU39HcgQLLw0g2.zDWsfFRp(), gU39HcgQLLw0g2.yxejkub()), EC5Util.convertPoint(gU39HcgQLLw0g2.ivfTYNl()), gU39HcgQLLw0g2.q1ORKN(), gU39HcgQLLw0g2.dUI84().intValue());
        }
        p211gr.XbU7b xbU7bC1pvtY2 = vI3TfJlk.c1pvtY();
        if (xbU7bC1pvtY2 instanceof p211gr.VI3TfJlk) {
            this.f4120d = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY2).ceTXybVl();
            return;
        }
        p516qr.MY3jR mY3jRZDWsfFRp = p516qr.MY3jR.zDWsfFRp(xbU7bC1pvtY2);
        this.f4120d = mY3jRZDWsfFRp.ivfTYNl();
        this.publicKey = mY3jRZDWsfFRp.q1ORKN();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(VI3TfJlk.ivfTYNl(RkdvoZ.sMxPLer((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public N1vNRFSd engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PrivateKey)) {
            return false;
        }
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = (BCECGOST3410_2012PrivateKey) obj;
        return getD().equals(bCECGOST3410_2012PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410_2012PrivateKey.engineGetSpec());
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
        return this.f4120d;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00db  */
    @Override // java.security.Key
    public byte[] getEncoded() {
        p725xr.XbU7b xbU7b;
        int orderBitLength;
        p516qr.MY3jR mY3jR;
        boolean z10 = this.f4120d.bitLength() > 256;
        JmXmcSi jmXmcSi = z10 ? p304js.MY3jR.oZ7qYn : p304js.MY3jR.dUI84;
        int i10 = z10 ? 64 : 32;
        if (this.gostParams != null) {
            byte[] bArr = new byte[i10];
            extractBytes(bArr, i10, 0, getS());
            try {
                return new VI3TfJlk(new p696wr.AAnYcst(jmXmcSi, this.gostParams), new BcXKTU(bArr)).eLbhX59K(ASN1Encoding.DER);
            } catch (IOException unused) {
                return null;
            }
        }
        ECParameterSpec eCParameterSpec = this.ecSpec;
        try {
            if (!(eCParameterSpec instanceof LNd998w)) {
                if (eCParameterSpec == null) {
                    xbU7b = new p725xr.XbU7b((Gyx10a) ROakya.vo5p9AUA);
                    orderBitLength = ECUtil.getOrderBitLength(BouncyCastleProvider.CONFIGURATION, null, getS());
                } else {
                    p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                    xbU7b = new p725xr.XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                }
                if (this.publicKey != null) {
                    mY3jR = new p516qr.MY3jR(orderBitLength, getS(), this.publicKey, xbU7b);
                } else {
                    mY3jR = new p516qr.MY3jR(orderBitLength, getS(), xbU7b);
                }
                return new VI3TfJlk(new p696wr.AAnYcst(jmXmcSi, xbU7b.toASN1Primitive()), mY3jR.toASN1Primitive()).eLbhX59K(ASN1Encoding.DER);
            }
            JmXmcSi namedCurveOid = ECUtil.getNamedCurveOid(((LNd998w) eCParameterSpec).eLbhX59K());
            if (namedCurveOid == null) {
                namedCurveOid = new JmXmcSi(((LNd998w) this.ecSpec).eLbhX59K());
            }
            xbU7b = new p725xr.XbU7b(namedCurveOid);
            return new VI3TfJlk(new p696wr.AAnYcst(jmXmcSi, xbU7b.toASN1Primitive()), mY3jR.toASN1Primitive()).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused2) {
            return null;
        }
        orderBitLength = ECUtil.getOrderBitLength(BouncyCastleProvider.CONFIGURATION, this.ecSpec.getOrder(), getS());
        if (this.publicKey != null) {
            mY3jR = new p516qr.MY3jR(orderBitLength, getS(), this.publicKey, xbU7b);
        } else {
            mY3jR = new p516qr.MY3jR(orderBitLength, getS(), xbU7b);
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
        return this.f4120d;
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
        return ECUtil.privateKeyToString(this.algorithm, this.f4120d, engineGetSpec());
    }

    public BCECGOST3410_2012PrivateKey(String str, PGzD6265 pGzD6265) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4120d = pGzD6265.eLbhX59K();
        this.ecSpec = null;
    }

    public BCECGOST3410_2012PrivateKey(String str, PGzD6265 pGzD6265, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
        this.algorithm = str;
        this.f4120d = pGzD6265.eLbhX59K();
        if (eCParameterSpec == null) {
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue());
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.gostParams = bCECGOST3410_2012PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410_2012PublicKey);
    }

    public BCECGOST3410_2012PrivateKey(String str, PGzD6265 pGzD6265, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, N1vNRFSd n1vNRFSd) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
        this.algorithm = str;
        this.f4120d = pGzD6265.eLbhX59K();
        this.ecSpec = n1vNRFSd == null ? new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue()) : new ECParameterSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), EC5Util.convertPoint(n1vNRFSd.aXYSYCVY()), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K().intValue());
        this.gostParams = bCECGOST3410_2012PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410_2012PublicKey);
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKey eCPrivateKey) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4120d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4120d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCECGOST3410_2012PrivateKey(BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4120d = bCECGOST3410_2012PrivateKey.f4120d;
        this.ecSpec = bCECGOST3410_2012PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410_2012PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410_2012PrivateKey.publicKey;
        this.gostParams = bCECGOST3410_2012PrivateKey.gostParams;
    }

    public BCECGOST3410_2012PrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        populateFromPrivKeyInfo(vI3TfJlk);
    }

    public BCECGOST3410_2012PrivateKey(p577ss.XbU7b xbU7b) {
        this.algorithm = "ECGOST3410-2012";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4120d = xbU7b.aXYSYCVY();
        this.ecSpec = xbU7b.eszJ2B0a() != null ? EC5Util.convertSpec(EC5Util.convertCurve(xbU7b.eszJ2B0a().eszJ2B0a(), xbU7b.eszJ2B0a().ivfTYNl()), xbU7b.eszJ2B0a()) : null;
    }
}
