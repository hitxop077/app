package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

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
import p211gr.XbU7b;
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
public class BCECGOST3410PrivateKey implements ECPrivateKey, AAnYcst, Lx1jI {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f4119d;
    private transient ECParameterSpec ecSpec;
    private transient XbU7b gostParams;
    private transient p211gr.AAnYcst publicKey;
    private boolean withCompression;

    public BCECGOST3410PrivateKey() {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void extractBytes(byte[] bArr, int i10, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(byteArray, 0, bArr2, 32 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i11 = 0; i11 != 32; i11++) {
            bArr[i10 + i11] = byteArray[(byteArray.length - 1) - i11];
        }
    }

    private p211gr.AAnYcst getPublicKeyDetails(BCECGOST3410PublicKey bCECGOST3410PublicKey) {
        try {
            return O0DWnU.ivfTYNl(RkdvoZ.sMxPLer(bCECGOST3410PublicKey.getEncoded())).dUI84();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0129  */
    private void populateFromPrivKeyInfo(VI3TfJlk vI3TfJlk) throws IOException {
        ECParameterSpec eCParameterSpec;
        XbU7b xbU7bC1pvtY;
        XbU7b xbU7bQLLw0g = vI3TfJlk.qLLw0g().qLLw0g();
        RkdvoZ aSN1Primitive = xbU7bQLLw0g.toASN1Primitive();
        if ((aSN1Primitive instanceof AliKj1I) && (AliKj1I.egsKh(aSN1Primitive).size() == 2 || AliKj1I.egsKh(aSN1Primitive).size() == 3)) {
            p334kr.XbU7b xbU7bDUI84 = p334kr.XbU7b.dUI84(xbU7bQLLw0g);
            this.gostParams = xbU7bDUI84;
            RFQ3AA8 rfq3aa8EszJ2B0a = MY3jR.eszJ2B0a(p334kr.AAnYcst.q1ORKN(xbU7bDUI84.qLLw0g()));
            this.ecSpec = new LNd998w(p334kr.AAnYcst.q1ORKN(xbU7bDUI84.qLLw0g()), EC5Util.convertCurve(rfq3aa8EszJ2B0a.eszJ2B0a(), rfq3aa8EszJ2B0a.ivfTYNl()), EC5Util.convertPoint(rfq3aa8EszJ2B0a.aXYSYCVY()), rfq3aa8EszJ2B0a.zDWsfFRp(), rfq3aa8EszJ2B0a.eLbhX59K());
            XbU7b xbU7bC1pvtY2 = vI3TfJlk.c1pvtY();
            if (xbU7bC1pvtY2 instanceof p211gr.VI3TfJlk) {
                this.f4119d = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY2).egsKh();
                return;
            }
            byte[] bArrEgsKh = Jg4Z0Io9.fk0tr(xbU7bC1pvtY2).egsKh();
            byte[] bArr = new byte[bArrEgsKh.length];
            for (int i10 = 0; i10 != bArrEgsKh.length; i10++) {
                bArr[i10] = bArrEgsKh[(bArrEgsKh.length - 1) - i10];
            }
            this.f4119d = new BigInteger(1, bArr);
            return;
        }
        p725xr.XbU7b xbU7bZDWsfFRp = p725xr.XbU7b.zDWsfFRp(xbU7bQLLw0g);
        if (!xbU7bZDWsfFRp.qLLw0g()) {
            if (xbU7bZDWsfFRp.dUI84()) {
                this.ecSpec = null;
            } else {
                GU39Hcg gU39HcgQLLw0g = GU39Hcg.qLLw0g(xbU7bZDWsfFRp.ivfTYNl());
                eCParameterSpec = new ECParameterSpec(EC5Util.convertCurve(gU39HcgQLLw0g.zDWsfFRp(), gU39HcgQLLw0g.yxejkub()), EC5Util.convertPoint(gU39HcgQLLw0g.ivfTYNl()), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84().intValue());
            }
            xbU7bC1pvtY = vI3TfJlk.c1pvtY();
            if (xbU7bC1pvtY instanceof p211gr.VI3TfJlk) {
                this.f4119d = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY).ceTXybVl();
                return;
            }
            p516qr.MY3jR mY3jRZDWsfFRp = p516qr.MY3jR.zDWsfFRp(xbU7bC1pvtY);
            this.f4119d = mY3jRZDWsfFRp.ivfTYNl();
            this.publicKey = mY3jRZDWsfFRp.q1ORKN();
        }
        JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(xbU7bZDWsfFRp.ivfTYNl());
        GU39Hcg namedCurveByOid = ECUtil.getNamedCurveByOid(jmXmcSiSgXstV);
        if (namedCurveByOid == null) {
            throw new IllegalStateException();
        }
        eCParameterSpec = new LNd998w(ECUtil.getCurveName(jmXmcSiSgXstV), EC5Util.convertCurve(namedCurveByOid.zDWsfFRp(), namedCurveByOid.yxejkub()), EC5Util.convertPoint(namedCurveByOid.ivfTYNl()), namedCurveByOid.q1ORKN(), namedCurveByOid.dUI84());
        this.ecSpec = eCParameterSpec;
        xbU7bC1pvtY = vI3TfJlk.c1pvtY();
        if (xbU7bC1pvtY instanceof p211gr.VI3TfJlk) {
            this.f4119d = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY).ceTXybVl();
            return;
        }
        p516qr.MY3jR mY3jRZDWsfFRp2 = p516qr.MY3jR.zDWsfFRp(xbU7bC1pvtY);
        this.f4119d = mY3jRZDWsfFRp2.ivfTYNl();
        this.publicKey = mY3jRZDWsfFRp2.q1ORKN();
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
        if (!(obj instanceof BCECGOST3410PrivateKey)) {
            return false;
        }
        BCECGOST3410PrivateKey bCECGOST3410PrivateKey = (BCECGOST3410PrivateKey) obj;
        return getD().equals(bCECGOST3410PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410PrivateKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // p547rs.Lx1jI
    public XbU7b getBagAttribute(JmXmcSi jmXmcSi) {
        return this.attrCarrier.getBagAttribute(jmXmcSi);
    }

    @Override // p547rs.Lx1jI
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // p547rs.AAnYcst
    public BigInteger getD() {
        return this.f4119d;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        p725xr.XbU7b xbU7b;
        int orderBitLength;
        if (this.gostParams != null) {
            byte[] bArr = new byte[32];
            extractBytes(bArr, 0, getS());
            try {
                return new VI3TfJlk(new p696wr.AAnYcst(p334kr.MY3jR.uTIfLNK0, this.gostParams), new BcXKTU(bArr)).eLbhX59K(ASN1Encoding.DER);
            } catch (IOException unused) {
                return null;
            }
        }
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec instanceof LNd998w) {
            JmXmcSi namedCurveOid = ECUtil.getNamedCurveOid(((LNd998w) eCParameterSpec).eLbhX59K());
            if (namedCurveOid == null) {
                namedCurveOid = new JmXmcSi(((LNd998w) this.ecSpec).eLbhX59K());
            }
            xbU7b = new p725xr.XbU7b(namedCurveOid);
            orderBitLength = ECUtil.getOrderBitLength(BouncyCastleProvider.CONFIGURATION, this.ecSpec.getOrder(), getS());
        } else if (eCParameterSpec == null) {
            xbU7b = new p725xr.XbU7b((Gyx10a) ROakya.vo5p9AUA);
            orderBitLength = ECUtil.getOrderBitLength(BouncyCastleProvider.CONFIGURATION, null, getS());
        } else {
            p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            xbU7b = new p725xr.XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            orderBitLength = ECUtil.getOrderBitLength(BouncyCastleProvider.CONFIGURATION, this.ecSpec.getOrder(), getS());
        }
        try {
            return new VI3TfJlk(new p696wr.AAnYcst(p334kr.MY3jR.uTIfLNK0, xbU7b.toASN1Primitive()), (this.publicKey != null ? new p516qr.MY3jR(orderBitLength, getS(), this.publicKey, xbU7b) : new p516qr.MY3jR(orderBitLength, getS(), xbU7b)).toASN1Primitive()).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused2) {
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
        return this.f4119d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return ECUtil.privateKeyToString(this.algorithm, this.f4119d, engineGetSpec());
    }

    public BCECGOST3410PrivateKey(String str, PGzD6265 pGzD6265) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4119d = pGzD6265.eLbhX59K();
        this.ecSpec = null;
    }

    public BCECGOST3410PrivateKey(String str, PGzD6265 pGzD6265, BCECGOST3410PublicKey bCECGOST3410PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4119d = pGzD6265.eLbhX59K();
        if (eCParameterSpec == null) {
            XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
            eCParameterSpec = new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue());
        }
        this.ecSpec = eCParameterSpec;
        this.gostParams = bCECGOST3410PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410PublicKey);
    }

    public BCECGOST3410PrivateKey(String str, PGzD6265 pGzD6265, BCECGOST3410PublicKey bCECGOST3410PublicKey, N1vNRFSd n1vNRFSd) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4119d = pGzD6265.eLbhX59K();
        if (n1vNRFSd == null) {
            XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue());
        } else {
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), EC5Util.convertPoint(n1vNRFSd.aXYSYCVY()), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K().intValue());
        }
        this.gostParams = bCECGOST3410PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410PublicKey);
    }

    public BCECGOST3410PrivateKey(ECPrivateKey eCPrivateKey) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4119d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4119d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCECGOST3410PrivateKey(BCECGOST3410PrivateKey bCECGOST3410PrivateKey) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4119d = bCECGOST3410PrivateKey.f4119d;
        this.ecSpec = bCECGOST3410PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410PrivateKey.publicKey;
        this.gostParams = bCECGOST3410PrivateKey.gostParams;
    }

    public BCECGOST3410PrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        populateFromPrivKeyInfo(vI3TfJlk);
    }

    public BCECGOST3410PrivateKey(p577ss.XbU7b xbU7b) {
        this.algorithm = "ECGOST3410";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4119d = xbU7b.aXYSYCVY();
        this.ecSpec = xbU7b.eszJ2B0a() != null ? EC5Util.convertSpec(EC5Util.convertCurve(xbU7b.eszJ2B0a().eszJ2B0a(), xbU7b.eszJ2B0a().ivfTYNl()), xbU7b.eszJ2B0a()) : null;
    }
}
