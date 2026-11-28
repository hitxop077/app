package org.bouncycastle.jcajce.provider.asymmetric.dstu;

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
import p211gr.Gyx10a;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p486pr.VI3TfJlk;
import p547rs.AAnYcst;
import p547rs.Lx1jI;
import p576sr.MY3jR;
import p576sr.RFQ3AA8;
import p577ss.LNd998w;
import p577ss.N1vNRFSd;
import p696wr.O0DWnU;
import p725xr.GU39Hcg;
import p725xr.JQAVH;
import p725xr.SFMiYa;
import p725xr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class BCDSTU4145PrivateKey implements ECPrivateKey, AAnYcst, Lx1jI {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f4117d;
    private transient ECParameterSpec ecSpec;
    private transient p211gr.AAnYcst publicKey;
    private boolean withCompression;

    public BCDSTU4145PrivateKey() {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private p211gr.AAnYcst getPublicKeyDetails(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        try {
            return O0DWnU.ivfTYNl(RkdvoZ.sMxPLer(bCDSTU4145PublicKey.getEncoded())).dUI84();
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(VI3TfJlk vI3TfJlk) throws IOException {
        N1vNRFSd n1vNRFSd;
        LNd998w lNd998w;
        XbU7b xbU7bZDWsfFRp = XbU7b.zDWsfFRp(vI3TfJlk.qLLw0g().qLLw0g());
        if (xbU7bZDWsfFRp.qLLw0g()) {
            JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(xbU7bZDWsfFRp.ivfTYNl());
            GU39Hcg namedCurveByOid = ECUtil.getNamedCurveByOid(jmXmcSiSgXstV);
            if (namedCurveByOid == null) {
                XR9Xco xR9XcoEszJ2B0a = RFQ3AA8.eszJ2B0a(jmXmcSiSgXstV);
                lNd998w = new LNd998w(jmXmcSiSgXstV.d3penA(), EC5Util.convertCurve(xR9XcoEszJ2B0a.eszJ2B0a(), xR9XcoEszJ2B0a.osx7Pl0E()), EC5Util.convertPoint(xR9XcoEszJ2B0a.aXYSYCVY()), xR9XcoEszJ2B0a.ivfTYNl(), xR9XcoEszJ2B0a.eLbhX59K());
            } else {
                lNd998w = new LNd998w(ECUtil.getCurveName(jmXmcSiSgXstV), EC5Util.convertCurve(namedCurveByOid.zDWsfFRp(), namedCurveByOid.yxejkub()), EC5Util.convertPoint(namedCurveByOid.ivfTYNl()), namedCurveByOid.q1ORKN(), namedCurveByOid.dUI84());
            }
            this.ecSpec = lNd998w;
        } else if (xbU7bZDWsfFRp.dUI84()) {
            this.ecSpec = null;
        } else {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(xbU7bZDWsfFRp.ivfTYNl());
            if (aliKj1IEgsKh.ceTXybVl(0) instanceof p211gr.VI3TfJlk) {
                GU39Hcg gU39HcgQLLw0g = GU39Hcg.qLLw0g(xbU7bZDWsfFRp.ivfTYNl());
                this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(gU39HcgQLLw0g.zDWsfFRp(), gU39HcgQLLw0g.yxejkub()), EC5Util.convertPoint(gU39HcgQLLw0g.ivfTYNl()), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84().intValue());
            } else {
                p576sr.LNd998w lNd998wQLLw0g = p576sr.LNd998w.qLLw0g(aliKj1IEgsKh);
                if (lNd998wQLLw0g.yxejkub()) {
                    JmXmcSi jmXmcSiQ1ORKN = lNd998wQLLw0g.q1ORKN();
                    XR9Xco xR9XcoEszJ2B0a2 = RFQ3AA8.eszJ2B0a(jmXmcSiQ1ORKN);
                    n1vNRFSd = new p577ss.RFQ3AA8(jmXmcSiQ1ORKN.d3penA(), xR9XcoEszJ2B0a2.eszJ2B0a(), xR9XcoEszJ2B0a2.aXYSYCVY(), xR9XcoEszJ2B0a2.ivfTYNl(), xR9XcoEszJ2B0a2.eLbhX59K(), xR9XcoEszJ2B0a2.osx7Pl0E());
                } else {
                    p576sr.AAnYcst aAnYcstDUI84 = lNd998wQLLw0g.dUI84();
                    byte[] bArrIvfTYNl = aAnYcstDUI84.ivfTYNl();
                    JmXmcSi jmXmcSiZDWsfFRp = vI3TfJlk.qLLw0g().zDWsfFRp();
                    JmXmcSi jmXmcSi = p576sr.XbU7b.aXYSYCVY;
                    if (jmXmcSiZDWsfFRp.mTWLV(jmXmcSi)) {
                        reverseBytes(bArrIvfTYNl);
                    }
                    MY3jR mY3jRDUI84 = aAnYcstDUI84.dUI84();
                    p638us.N1vNRFSd.C2289N1vNRFSd c2289N1vNRFSd = new p638us.N1vNRFSd.C2289N1vNRFSd(mY3jRDUI84.q1ORKN(), mY3jRDUI84.ivfTYNl(), mY3jRDUI84.dUI84(), mY3jRDUI84.qLLw0g(), aAnYcstDUI84.zDWsfFRp(), new BigInteger(1, bArrIvfTYNl), (BigInteger) null, (BigInteger) null);
                    byte[] bArrQLLw0g = aAnYcstDUI84.qLLw0g();
                    if (vI3TfJlk.qLLw0g().zDWsfFRp().mTWLV(jmXmcSi)) {
                        reverseBytes(bArrQLLw0g);
                    }
                    n1vNRFSd = new N1vNRFSd(c2289N1vNRFSd, p576sr.N1vNRFSd.eszJ2B0a(c2289N1vNRFSd, bArrQLLw0g), aAnYcstDUI84.yxejkub());
                }
                this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), EC5Util.convertPoint(n1vNRFSd.aXYSYCVY()), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K().intValue());
            }
        }
        p211gr.XbU7b xbU7bC1pvtY = vI3TfJlk.c1pvtY();
        if (xbU7bC1pvtY instanceof p211gr.VI3TfJlk) {
            this.f4117d = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY).ceTXybVl();
            return;
        }
        p516qr.MY3jR mY3jRZDWsfFRp = p516qr.MY3jR.zDWsfFRp(xbU7bC1pvtY);
        this.f4117d = mY3jRZDWsfFRp.ivfTYNl();
        this.publicKey = mY3jRZDWsfFRp.q1ORKN();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(VI3TfJlk.ivfTYNl(RkdvoZ.sMxPLer((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void reverseBytes(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = bArr[(bArr.length - 1) - i10];
            bArr[(bArr.length - 1) - i10] = b10;
        }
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
        if (!(obj instanceof BCDSTU4145PrivateKey)) {
            return false;
        }
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey = (BCDSTU4145PrivateKey) obj;
        return getD().equals(bCDSTU4145PrivateKey.getD()) && engineGetSpec().equals(bCDSTU4145PrivateKey.engineGetSpec());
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
        return this.f4117d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x008d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0099  */
    /* JADX WARN: Code duplicated, block: B:18:0x00ac A[Catch: IOException -> 0x00dc, TryCatch #0 {IOException -> 0x00dc, blocks: (B:16:0x00a2, B:18:0x00ac, B:20:0x00d5, B:19:0x00c1), top: B:23:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00c1 A[Catch: IOException -> 0x00dc, TryCatch #0 {IOException -> 0x00dc, blocks: (B:16:0x00a2, B:18:0x00ac, B:20:0x00d5, B:19:0x00c1), top: B:23:0x00a2 }] */
    @Override // java.security.Key
    public byte[] getEncoded() {
        XbU7b xbU7b;
        int orderBitLength;
        p516qr.MY3jR mY3jR;
        VI3TfJlk vI3TfJlk;
        ECParameterSpec eCParameterSpec = this.ecSpec;
        try {
            if (!(eCParameterSpec instanceof LNd998w)) {
                if (eCParameterSpec == null) {
                    xbU7b = new XbU7b((Gyx10a) ROakya.vo5p9AUA);
                    orderBitLength = ECUtil.getOrderBitLength(BouncyCastleProvider.CONFIGURATION, null, getS());
                } else {
                    p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                    xbU7b = new XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                }
                if (this.publicKey != null) {
                    mY3jR = new p516qr.MY3jR(orderBitLength, getS(), this.publicKey, xbU7b);
                } else {
                    mY3jR = new p516qr.MY3jR(orderBitLength, getS(), xbU7b);
                }
                if (this.algorithm.equals("DSTU4145")) {
                    vI3TfJlk = new VI3TfJlk(new p696wr.AAnYcst(p576sr.XbU7b.eLbhX59K, xbU7b.toASN1Primitive()), mY3jR.toASN1Primitive());
                } else {
                    vI3TfJlk = new VI3TfJlk(new p696wr.AAnYcst(SFMiYa.eeLOeo0r, xbU7b.toASN1Primitive()), mY3jR.toASN1Primitive());
                }
                return vI3TfJlk.eLbhX59K(ASN1Encoding.DER);
            }
            JmXmcSi namedCurveOid = ECUtil.getNamedCurveOid(((LNd998w) eCParameterSpec).eLbhX59K());
            if (namedCurveOid == null) {
                namedCurveOid = new JmXmcSi(((LNd998w) this.ecSpec).eLbhX59K());
            }
            xbU7b = new XbU7b(namedCurveOid);
            if (this.algorithm.equals("DSTU4145")) {
                vI3TfJlk = new VI3TfJlk(new p696wr.AAnYcst(p576sr.XbU7b.eLbhX59K, xbU7b.toASN1Primitive()), mY3jR.toASN1Primitive());
            } else {
                vI3TfJlk = new VI3TfJlk(new p696wr.AAnYcst(SFMiYa.eeLOeo0r, xbU7b.toASN1Primitive()), mY3jR.toASN1Primitive());
            }
            return vI3TfJlk.eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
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
        return this.f4117d;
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
        return ECUtil.privateKeyToString(this.algorithm, this.f4117d, engineGetSpec());
    }

    public BCDSTU4145PrivateKey(String str, PGzD6265 pGzD6265) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.algorithm = str;
        this.f4117d = pGzD6265.eLbhX59K();
        this.ecSpec = null;
    }

    public BCDSTU4145PrivateKey(String str, PGzD6265 pGzD6265, BCDSTU4145PublicKey bCDSTU4145PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
        this.algorithm = str;
        this.f4117d = pGzD6265.eLbhX59K();
        if (eCParameterSpec == null) {
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue());
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.publicKey = getPublicKeyDetails(bCDSTU4145PublicKey);
    }

    public BCDSTU4145PrivateKey(String str, PGzD6265 pGzD6265, BCDSTU4145PublicKey bCDSTU4145PublicKey, N1vNRFSd n1vNRFSd) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        XR9Xco xR9XcoAXYSYCVY = pGzD6265.aXYSYCVY();
        this.algorithm = str;
        this.f4117d = pGzD6265.eLbhX59K();
        this.ecSpec = n1vNRFSd == null ? new ECParameterSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), EC5Util.convertPoint(xR9XcoAXYSYCVY.aXYSYCVY()), xR9XcoAXYSYCVY.ivfTYNl(), xR9XcoAXYSYCVY.eLbhX59K().intValue()) : new ECParameterSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), EC5Util.convertPoint(n1vNRFSd.aXYSYCVY()), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K().intValue());
        this.publicKey = getPublicKeyDetails(bCDSTU4145PublicKey);
    }

    public BCDSTU4145PrivateKey(ECPrivateKey eCPrivateKey) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4117d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCDSTU4145PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4117d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCDSTU4145PrivateKey(BCDSTU4145PrivateKey bCDSTU4145PrivateKey) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4117d = bCDSTU4145PrivateKey.f4117d;
        this.ecSpec = bCDSTU4145PrivateKey.ecSpec;
        this.withCompression = bCDSTU4145PrivateKey.withCompression;
        this.attrCarrier = bCDSTU4145PrivateKey.attrCarrier;
        this.publicKey = bCDSTU4145PrivateKey.publicKey;
    }

    public BCDSTU4145PrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        populateFromPrivKeyInfo(vI3TfJlk);
    }

    public BCDSTU4145PrivateKey(p577ss.XbU7b xbU7b) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.f4117d = xbU7b.aXYSYCVY();
        this.ecSpec = xbU7b.eszJ2B0a() != null ? EC5Util.convertSpec(EC5Util.convertCurve(xbU7b.eszJ2B0a().eszJ2B0a(), xbU7b.eszJ2B0a().ivfTYNl()), xbU7b.eszJ2B0a()) : null;
    }
}
