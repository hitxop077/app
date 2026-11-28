package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import Or.AliKj1I;
import Or.H8UuVVi;
import Or.XR9Xco;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.AAnYcst;
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p304js.MY3jR;
import p334kr.XbU7b;
import p547rs.RFQ3AA8;
import p577ss.LNd998w;
import p577ss.W7Cnq5;
import p638us.HicDZW;
import p638us.N1vNRFSd;
import p696wr.O0DWnU;
import p725xr.GU39Hcg;
import p725xr.JQAVH;

/* JADX INFO: loaded from: classes5.dex */
public class BCECGOST3410_2012PublicKey implements ECPublicKey, RFQ3AA8 {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient AliKj1I ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient XbU7b gostParams;
    private boolean withCompression;

    public BCECGOST3410_2012PublicKey(String str, AliKj1I aliKj1I) {
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, XR9Xco xR9Xco) {
        return new ECParameterSpec(ellipticCurve, EC5Util.convertPoint(xR9Xco.aXYSYCVY()), xR9Xco.ivfTYNl(), xR9Xco.eLbhX59K().intValue());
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

    private void populateFromPubKeyInfo(O0DWnU o0DWnU) {
        JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
        AAnYcst aAnYcstDUI84 = o0DWnU.dUI84();
        this.algorithm = "ECGOST3410-2012";
        try {
            byte[] bArrEgsKh = ((Jg4Z0Io9) RkdvoZ.sMxPLer(aAnYcstDUI84.wtGiK9b())).egsKh();
            int i10 = jmXmcSiZDWsfFRp.mTWLV(MY3jR.oZ7qYn) ? 64 : 32;
            int i11 = i10 * 2;
            byte[] bArr = new byte[i11 + 1];
            bArr[0] = 4;
            for (int i12 = 1; i12 <= i10; i12++) {
                bArr[i12] = bArrEgsKh[i10 - i12];
                bArr[i12 + i10] = bArrEgsKh[i11 - i12];
            }
            XbU7b xbU7bDUI84 = XbU7b.dUI84(o0DWnU.zDWsfFRp().qLLw0g());
            this.gostParams = xbU7bDUI84;
            p577ss.RFQ3AA8 rfq3aa8EszJ2B0a = p487ps.MY3jR.eszJ2B0a(p334kr.AAnYcst.q1ORKN(xbU7bDUI84.qLLw0g()));
            N1vNRFSd n1vNRFSdEszJ2B0a = rfq3aa8EszJ2B0a.eszJ2B0a();
            EllipticCurve ellipticCurveConvertCurve = EC5Util.convertCurve(n1vNRFSdEszJ2B0a, rfq3aa8EszJ2B0a.ivfTYNl());
            this.ecPublicKey = new AliKj1I(n1vNRFSdEszJ2B0a.qLLw0g(bArr), ECUtil.getDomainParameters((ProviderConfiguration) null, rfq3aa8EszJ2B0a));
            this.ecSpec = new LNd998w(p334kr.AAnYcst.q1ORKN(this.gostParams.qLLw0g()), ellipticCurveConvertCurve, EC5Util.convertPoint(rfq3aa8EszJ2B0a.aXYSYCVY()), rfq3aa8EszJ2B0a.zDWsfFRp(), rfq3aa8EszJ2B0a.eLbhX59K());
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(O0DWnU.ivfTYNl(RkdvoZ.sMxPLer((byte[]) objectInputStream.readObject())));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public AliKj1I engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    public p577ss.N1vNRFSd engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PublicKey)) {
            return false;
        }
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = (BCECGOST3410_2012PublicKey) obj;
        return this.ecPublicKey.eLbhX59K().ivfTYNl(bCECGOST3410_2012PublicKey.ecPublicKey.eLbhX59K()) && engineGetSpec().equals(bCECGOST3410_2012PublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        JmXmcSi jmXmcSi;
        int i10;
        XbU7b xbU7b;
        BigInteger bigIntegerOyaOvpOs = this.ecPublicKey.eLbhX59K().osx7Pl0E().oyaOvpOs();
        BigInteger bigIntegerOyaOvpOs2 = this.ecPublicKey.eLbhX59K().dUI84().oyaOvpOs();
        boolean z10 = bigIntegerOyaOvpOs.bitLength() > 256;
        p211gr.XbU7b gostParams = getGostParams();
        if (gostParams == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof LNd998w) {
                JmXmcSi jmXmcSiUYRSwDm = p334kr.AAnYcst.uYRSwDm(((LNd998w) eCParameterSpec).eLbhX59K());
                if (z10) {
                    xbU7b = new XbU7b(jmXmcSiUYRSwDm, MY3jR.zDWsfFRp);
                } else {
                    xbU7b = (jmXmcSiUYRSwDm.mTWLV(MY3jR.mTWLV) || jmXmcSiUYRSwDm.mTWLV(MY3jR.rJCQt16) || jmXmcSiUYRSwDm.mTWLV(MY3jR.jAM6dcNA)) ? new XbU7b(jmXmcSiUYRSwDm, null) : new XbU7b(jmXmcSiUYRSwDm, MY3jR.eLbhX59K);
                }
                gostParams = xbU7b;
            } else {
                N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                gostParams = new p725xr.XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
        }
        int i11 = 64;
        if (z10) {
            jmXmcSi = MY3jR.oZ7qYn;
            i10 = 64;
            i11 = 128;
        } else {
            jmXmcSi = MY3jR.dUI84;
            i10 = 32;
        }
        byte[] bArr = new byte[i11];
        int i12 = i11 / 2;
        extractBytes(bArr, i12, 0, bigIntegerOyaOvpOs);
        extractBytes(bArr, i12, i10, bigIntegerOyaOvpOs2);
        try {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(new O0DWnU(new p696wr.AAnYcst(jmXmcSi, gostParams), new BcXKTU(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public XbU7b getGostParams() {
        XbU7b xbU7b;
        if (this.gostParams == null && (this.ecSpec instanceof LNd998w)) {
            boolean z10 = this.ecPublicKey.eLbhX59K().osx7Pl0E().oyaOvpOs().bitLength() > 256;
            JmXmcSi jmXmcSiUYRSwDm = p334kr.AAnYcst.uYRSwDm(((LNd998w) this.ecSpec).eLbhX59K());
            if (z10) {
                xbU7b = new XbU7b(jmXmcSiUYRSwDm, MY3jR.zDWsfFRp);
            } else {
                xbU7b = (jmXmcSiUYRSwDm.mTWLV(MY3jR.mTWLV) || jmXmcSiUYRSwDm.mTWLV(MY3jR.rJCQt16) || jmXmcSiUYRSwDm.mTWLV(MY3jR.jAM6dcNA)) ? new XbU7b(jmXmcSiUYRSwDm, null) : new XbU7b(jmXmcSiUYRSwDm, MY3jR.eLbhX59K);
            }
            this.gostParams = xbU7b;
        }
        return this.gostParams;
    }

    @Override // p547rs.RFQ3AA8, p547rs.MY3jR
    public p577ss.N1vNRFSd getParameters() {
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

    @Override // p547rs.RFQ3AA8
    public HicDZW getQ() {
        return this.ecSpec == null ? this.ecPublicKey.eLbhX59K().qLLw0g() : this.ecPublicKey.eLbhX59K();
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return EC5Util.convertPoint(this.ecPublicKey.eLbhX59K());
    }

    public int hashCode() {
        return this.ecPublicKey.eLbhX59K().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return ECUtil.publicKeyToString(this.algorithm, this.ecPublicKey.eLbhX59K(), engineGetSpec());
    }

    public BCECGOST3410_2012PublicKey(String str, AliKj1I aliKj1I, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410-2012";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        if (xR9XcoAXYSYCVY instanceof H8UuVVi) {
            H8UuVVi h8UuVVi = (H8UuVVi) xR9XcoAXYSYCVY;
            this.gostParams = new XbU7b(h8UuVVi.uTIfLNK0(), h8UuVVi.qLLw0g(), h8UuVVi.q1ORKN());
        }
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCECGOST3410_2012PublicKey(String str, AliKj1I aliKj1I, p577ss.N1vNRFSd n1vNRFSd) {
        this.algorithm = "ECGOST3410-2012";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        this.ecSpec = n1vNRFSd == null ? createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY) : EC5Util.convertSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), n1vNRFSd);
    }

    public BCECGOST3410_2012PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new AliKj1I(EC5Util.convertPoint(params, eCPublicKey.getW()), EC5Util.getDomainParameters(null, eCPublicKey.getParams()));
    }

    public BCECGOST3410_2012PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "ECGOST3410-2012";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new AliKj1I(EC5Util.convertPoint(params, eCPublicKeySpec.getW()), EC5Util.getDomainParameters(null, eCPublicKeySpec.getParams()));
    }

    public BCECGOST3410_2012PublicKey(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.ecPublicKey = bCECGOST3410_2012PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410_2012PublicKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PublicKey.withCompression;
        this.gostParams = bCECGOST3410_2012PublicKey.gostParams;
    }

    public BCECGOST3410_2012PublicKey(W7Cnq5 w7Cnq5, ProviderConfiguration providerConfiguration) {
        this.algorithm = "ECGOST3410-2012";
        if (w7Cnq5.eszJ2B0a() == null) {
            this.ecPublicKey = new AliKj1I(providerConfiguration.getEcImplicitlyCa().eszJ2B0a().oZ7qYn(w7Cnq5.aXYSYCVY().osx7Pl0E().oyaOvpOs(), w7Cnq5.aXYSYCVY().dUI84().oyaOvpOs()), EC5Util.getDomainParameters(providerConfiguration, null));
            this.ecSpec = null;
        } else {
            EllipticCurve ellipticCurveConvertCurve = EC5Util.convertCurve(w7Cnq5.eszJ2B0a().eszJ2B0a(), w7Cnq5.eszJ2B0a().ivfTYNl());
            this.ecPublicKey = new AliKj1I(w7Cnq5.aXYSYCVY(), ECUtil.getDomainParameters(providerConfiguration, w7Cnq5.eszJ2B0a()));
            this.ecSpec = EC5Util.convertSpec(ellipticCurveConvertCurve, w7Cnq5.eszJ2B0a());
        }
    }

    public BCECGOST3410_2012PublicKey(O0DWnU o0DWnU) {
        this.algorithm = "ECGOST3410-2012";
        populateFromPubKeyInfo(o0DWnU);
    }
}
