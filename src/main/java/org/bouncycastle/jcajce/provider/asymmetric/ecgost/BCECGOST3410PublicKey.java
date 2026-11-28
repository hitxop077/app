package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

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
import p211gr.XbU7b;
import p487ps.MY3jR;
import p547rs.RFQ3AA8;
import p577ss.LNd998w;
import p577ss.W7Cnq5;
import p638us.HicDZW;
import p638us.N1vNRFSd;
import p696wr.O0DWnU;
import p725xr.GU39Hcg;
import p725xr.JQAVH;

/* JADX INFO: loaded from: classes5.dex */
public class BCECGOST3410PublicKey implements ECPublicKey, RFQ3AA8 {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient AliKj1I ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient XbU7b gostParams;
    private boolean withCompression;

    public BCECGOST3410PublicKey(String str, AliKj1I aliKj1I) {
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, XR9Xco xR9Xco) {
        return new ECParameterSpec(ellipticCurve, EC5Util.convertPoint(xR9Xco.aXYSYCVY()), xR9Xco.ivfTYNl(), xR9Xco.eLbhX59K().intValue());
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

    private void populateFromPubKeyInfo(O0DWnU o0DWnU) {
        JmXmcSi jmXmcSiQLLw0g;
        AAnYcst aAnYcstDUI84 = o0DWnU.dUI84();
        this.algorithm = "ECGOST3410";
        try {
            byte[] bArrEgsKh = ((Jg4Z0Io9) RkdvoZ.sMxPLer(aAnYcstDUI84.wtGiK9b())).egsKh();
            byte[] bArr = new byte[65];
            bArr[0] = 4;
            for (int i10 = 1; i10 <= 32; i10++) {
                bArr[i10] = bArrEgsKh[32 - i10];
                bArr[i10 + 32] = bArrEgsKh[64 - i10];
            }
            boolean z10 = o0DWnU.zDWsfFRp().qLLw0g() instanceof JmXmcSi;
            XbU7b xbU7bQLLw0g = o0DWnU.zDWsfFRp().qLLw0g();
            if (z10) {
                jmXmcSiQLLw0g = JmXmcSi.sgXstV(xbU7bQLLw0g);
                this.gostParams = jmXmcSiQLLw0g;
            } else {
                p334kr.XbU7b xbU7bDUI84 = p334kr.XbU7b.dUI84(xbU7bQLLw0g);
                this.gostParams = xbU7bDUI84;
                jmXmcSiQLLw0g = xbU7bDUI84.qLLw0g();
            }
            p577ss.RFQ3AA8 rfq3aa8EszJ2B0a = MY3jR.eszJ2B0a(p334kr.AAnYcst.q1ORKN(jmXmcSiQLLw0g));
            N1vNRFSd n1vNRFSdEszJ2B0a = rfq3aa8EszJ2B0a.eszJ2B0a();
            EllipticCurve ellipticCurveConvertCurve = EC5Util.convertCurve(n1vNRFSdEszJ2B0a, rfq3aa8EszJ2B0a.ivfTYNl());
            this.ecPublicKey = new AliKj1I(n1vNRFSdEszJ2B0a.qLLw0g(bArr), ECUtil.getDomainParameters((ProviderConfiguration) null, rfq3aa8EszJ2B0a));
            this.ecSpec = new LNd998w(p334kr.AAnYcst.q1ORKN(jmXmcSiQLLw0g), ellipticCurveConvertCurve, EC5Util.convertPoint(rfq3aa8EszJ2B0a.aXYSYCVY()), rfq3aa8EszJ2B0a.zDWsfFRp(), rfq3aa8EszJ2B0a.eLbhX59K());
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
        if (!(obj instanceof BCECGOST3410PublicKey)) {
            return false;
        }
        BCECGOST3410PublicKey bCECGOST3410PublicKey = (BCECGOST3410PublicKey) obj;
        return this.ecPublicKey.eLbhX59K().ivfTYNl(bCECGOST3410PublicKey.ecPublicKey.eLbhX59K()) && engineGetSpec().equals(bCECGOST3410PublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        XbU7b gostParams = getGostParams();
        if (gostParams == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof LNd998w) {
                gostParams = new p334kr.XbU7b(p334kr.AAnYcst.uYRSwDm(((LNd998w) eCParameterSpec).eLbhX59K()), p334kr.MY3jR.mTWLV);
            } else {
                N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                gostParams = new p725xr.XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
        }
        BigInteger bigIntegerOyaOvpOs = this.ecPublicKey.eLbhX59K().osx7Pl0E().oyaOvpOs();
        BigInteger bigIntegerOyaOvpOs2 = this.ecPublicKey.eLbhX59K().dUI84().oyaOvpOs();
        byte[] bArr = new byte[64];
        extractBytes(bArr, 0, bigIntegerOyaOvpOs);
        extractBytes(bArr, 32, bigIntegerOyaOvpOs2);
        try {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(new O0DWnU(new p696wr.AAnYcst(p334kr.MY3jR.uTIfLNK0, gostParams), new BcXKTU(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public XbU7b getGostParams() {
        if (this.gostParams == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof LNd998w) {
                this.gostParams = new p334kr.XbU7b(p334kr.AAnYcst.uYRSwDm(((LNd998w) eCParameterSpec).eLbhX59K()), p334kr.MY3jR.mTWLV);
            }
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

    public BCECGOST3410PublicKey(String str, AliKj1I aliKj1I, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        if (xR9XcoAXYSYCVY instanceof H8UuVVi) {
            H8UuVVi h8UuVVi = (H8UuVVi) xR9XcoAXYSYCVY;
            this.gostParams = new p334kr.XbU7b(h8UuVVi.uTIfLNK0(), h8UuVVi.qLLw0g(), h8UuVVi.q1ORKN());
        }
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCECGOST3410PublicKey(String str, AliKj1I aliKj1I, p577ss.N1vNRFSd n1vNRFSd) {
        this.algorithm = "ECGOST3410";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        this.ecSpec = n1vNRFSd == null ? createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY) : EC5Util.convertSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), n1vNRFSd);
    }

    public BCECGOST3410PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "ECGOST3410";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new AliKj1I(EC5Util.convertPoint(params, eCPublicKey.getW()), EC5Util.getDomainParameters(null, eCPublicKey.getParams()));
    }

    public BCECGOST3410PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "ECGOST3410";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new AliKj1I(EC5Util.convertPoint(params, eCPublicKeySpec.getW()), EC5Util.getDomainParameters(null, eCPublicKeySpec.getParams()));
    }

    public BCECGOST3410PublicKey(BCECGOST3410PublicKey bCECGOST3410PublicKey) {
        this.algorithm = "ECGOST3410";
        this.ecPublicKey = bCECGOST3410PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410PublicKey.ecSpec;
        this.withCompression = bCECGOST3410PublicKey.withCompression;
        this.gostParams = bCECGOST3410PublicKey.gostParams;
    }

    public BCECGOST3410PublicKey(W7Cnq5 w7Cnq5, ProviderConfiguration providerConfiguration) {
        this.algorithm = "ECGOST3410";
        if (w7Cnq5.eszJ2B0a() == null) {
            this.ecPublicKey = new AliKj1I(providerConfiguration.getEcImplicitlyCa().eszJ2B0a().oZ7qYn(w7Cnq5.aXYSYCVY().osx7Pl0E().oyaOvpOs(), w7Cnq5.aXYSYCVY().dUI84().oyaOvpOs()), EC5Util.getDomainParameters(providerConfiguration, null));
            this.ecSpec = null;
        } else {
            EllipticCurve ellipticCurveConvertCurve = EC5Util.convertCurve(w7Cnq5.eszJ2B0a().eszJ2B0a(), w7Cnq5.eszJ2B0a().ivfTYNl());
            this.ecPublicKey = new AliKj1I(w7Cnq5.aXYSYCVY(), ECUtil.getDomainParameters(providerConfiguration, w7Cnq5.eszJ2B0a()));
            this.ecSpec = EC5Util.convertSpec(ellipticCurveConvertCurve, w7Cnq5.eszJ2B0a());
        }
    }

    public BCECGOST3410PublicKey(O0DWnU o0DWnU) {
        this.algorithm = "ECGOST3410";
        populateFromPubKeyInfo(o0DWnU);
    }
}
