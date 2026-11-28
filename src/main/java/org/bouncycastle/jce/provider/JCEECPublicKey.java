package org.bouncycastle.jce.provider;

import Or.AliKj1I;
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
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p211gr.BcXKTU;
import p211gr.Gyx10a;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p334kr.AAnYcst;
import p334kr.MY3jR;
import p334kr.XbU7b;
import p547rs.RFQ3AA8;
import p577ss.LNd998w;
import p577ss.N1vNRFSd;
import p577ss.W7Cnq5;
import p638us.HicDZW;
import p696wr.O0DWnU;
import p725xr.GU39Hcg;
import p725xr.JQAVH;
import p725xr.SFMiYa;
import p725xr.VVpVRy;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class JCEECPublicKey implements ECPublicKey, RFQ3AA8 {
    private String algorithm;
    private ECParameterSpec ecSpec;
    private XbU7b gostParams;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HicDZW f4133q;
    private boolean withCompression;

    public JCEECPublicKey(String str, AliKj1I aliKj1I) {
        this.algorithm = str;
        this.f4133q = aliKj1I.eLbhX59K();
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

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPubKeyInfo(O0DWnU.ivfTYNl(RkdvoZ.sMxPLer((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
    }

    public HicDZW engineGetQ() {
        return this.f4133q;
    }

    public N1vNRFSd engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPublicKey)) {
            return false;
        }
        JCEECPublicKey jCEECPublicKey = (JCEECPublicKey) obj;
        return engineGetQ().ivfTYNl(jCEECPublicKey.engineGetQ()) && engineGetSpec().equals(jCEECPublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        p725xr.XbU7b xbU7b;
        O0DWnU o0DWnU;
        if (this.algorithm.equals("ECGOST3410")) {
            p211gr.XbU7b xbU7b2 = this.gostParams;
            if (xbU7b2 == null) {
                ECParameterSpec eCParameterSpec = this.ecSpec;
                if (eCParameterSpec instanceof LNd998w) {
                    xbU7b2 = new XbU7b(AAnYcst.uYRSwDm(((LNd998w) eCParameterSpec).eLbhX59K()), MY3jR.mTWLV);
                } else {
                    p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                    xbU7b2 = new p725xr.XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                }
            }
            BigInteger bigIntegerOyaOvpOs = this.f4133q.osx7Pl0E().oyaOvpOs();
            BigInteger bigIntegerOyaOvpOs2 = this.f4133q.dUI84().oyaOvpOs();
            byte[] bArr = new byte[64];
            extractBytes(bArr, 0, bigIntegerOyaOvpOs);
            extractBytes(bArr, 32, bigIntegerOyaOvpOs2);
            try {
                o0DWnU = new O0DWnU(new p696wr.AAnYcst(MY3jR.uTIfLNK0, xbU7b2), new BcXKTU(bArr));
            } catch (IOException unused) {
                return null;
            }
        } else {
            ECParameterSpec eCParameterSpec2 = this.ecSpec;
            if (eCParameterSpec2 instanceof LNd998w) {
                JmXmcSi namedCurveOid = ECUtil.getNamedCurveOid(((LNd998w) eCParameterSpec2).eLbhX59K());
                if (namedCurveOid == null) {
                    namedCurveOid = new JmXmcSi(((LNd998w) this.ecSpec).eLbhX59K());
                }
                xbU7b = new p725xr.XbU7b(namedCurveOid);
            } else if (eCParameterSpec2 == null) {
                xbU7b = new p725xr.XbU7b((Gyx10a) ROakya.vo5p9AUA);
            } else {
                p638us.N1vNRFSd n1vNRFSdConvertCurve2 = EC5Util.convertCurve(eCParameterSpec2.getCurve());
                xbU7b = new p725xr.XbU7b(new GU39Hcg(n1vNRFSdConvertCurve2, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve2, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            o0DWnU = new O0DWnU(new p696wr.AAnYcst(SFMiYa.eeLOeo0r, xbU7b), getQ().q1ORKN(this.withCompression));
        }
        return KeyUtil.getEncodedSubjectPublicKeyInfo(o0DWnU);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // p547rs.RFQ3AA8, p547rs.MY3jR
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

    @Override // p547rs.RFQ3AA8
    public HicDZW getQ() {
        return this.ecSpec == null ? this.f4133q.qLLw0g() : this.f4133q;
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return EC5Util.convertPoint(this.f4133q);
    }

    public int hashCode() {
        return engineGetQ().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append("EC Public Key");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            X: ");
        stringBuffer.append(this.f4133q.osx7Pl0E().oyaOvpOs().toString(16));
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            Y: ");
        stringBuffer.append(this.f4133q.dUI84().oyaOvpOs().toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public JCEECPublicKey(String str, AliKj1I aliKj1I, ECParameterSpec eCParameterSpec) {
        this.algorithm = "EC";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.f4133q = aliKj1I.eLbhX59K();
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public JCEECPublicKey(String str, AliKj1I aliKj1I, N1vNRFSd n1vNRFSd) {
        this.algorithm = "EC";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.f4133q = aliKj1I.eLbhX59K();
        this.ecSpec = n1vNRFSd == null ? createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY) : EC5Util.convertSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), n1vNRFSd);
    }

    private void populateFromPubKeyInfo(O0DWnU o0DWnU) {
        p638us.N1vNRFSd n1vNRFSdZDWsfFRp;
        byte b10;
        p696wr.AAnYcst aAnYcstZDWsfFRp = o0DWnU.zDWsfFRp();
        if (aAnYcstZDWsfFRp.zDWsfFRp().mTWLV(MY3jR.uTIfLNK0)) {
            p211gr.AAnYcst aAnYcstDUI84 = o0DWnU.dUI84();
            this.algorithm = lqJkkIVotwJU.YfCOwgBag;
            try {
                byte[] bArrEgsKh = ((Jg4Z0Io9) RkdvoZ.sMxPLer(aAnYcstDUI84.wtGiK9b())).egsKh();
                byte[] bArr = new byte[65];
                bArr[0] = 4;
                for (int i10 = 1; i10 <= 32; i10++) {
                    bArr[i10] = bArrEgsKh[32 - i10];
                    bArr[i10 + 32] = bArrEgsKh[64 - i10];
                }
                XbU7b xbU7bDUI84 = XbU7b.dUI84(aAnYcstZDWsfFRp.qLLw0g());
                this.gostParams = xbU7bDUI84;
                p577ss.RFQ3AA8 rfq3aa8EszJ2B0a = p487ps.MY3jR.eszJ2B0a(AAnYcst.q1ORKN(xbU7bDUI84.qLLw0g()));
                p638us.N1vNRFSd n1vNRFSdEszJ2B0a = rfq3aa8EszJ2B0a.eszJ2B0a();
                EllipticCurve ellipticCurveConvertCurve = EC5Util.convertCurve(n1vNRFSdEszJ2B0a, rfq3aa8EszJ2B0a.ivfTYNl());
                this.f4133q = n1vNRFSdEszJ2B0a.qLLw0g(bArr);
                this.ecSpec = new LNd998w(AAnYcst.q1ORKN(this.gostParams.qLLw0g()), ellipticCurveConvertCurve, EC5Util.convertPoint(rfq3aa8EszJ2B0a.aXYSYCVY()), rfq3aa8EszJ2B0a.zDWsfFRp(), rfq3aa8EszJ2B0a.eLbhX59K());
                return;
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        p725xr.XbU7b xbU7bZDWsfFRp = p725xr.XbU7b.zDWsfFRp(aAnYcstZDWsfFRp.qLLw0g());
        if (xbU7bZDWsfFRp.qLLw0g()) {
            JmXmcSi jmXmcSi = (JmXmcSi) xbU7bZDWsfFRp.ivfTYNl();
            GU39Hcg namedCurveByOid = ECUtil.getNamedCurveByOid(jmXmcSi);
            n1vNRFSdZDWsfFRp = namedCurveByOid.zDWsfFRp();
            this.ecSpec = new LNd998w(ECUtil.getCurveName(jmXmcSi), EC5Util.convertCurve(n1vNRFSdZDWsfFRp, namedCurveByOid.yxejkub()), EC5Util.convertPoint(namedCurveByOid.ivfTYNl()), namedCurveByOid.q1ORKN(), namedCurveByOid.dUI84());
        } else if (xbU7bZDWsfFRp.dUI84()) {
            this.ecSpec = null;
            n1vNRFSdZDWsfFRp = BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa().eszJ2B0a();
        } else {
            GU39Hcg gU39HcgQLLw0g = GU39Hcg.qLLw0g(xbU7bZDWsfFRp.ivfTYNl());
            n1vNRFSdZDWsfFRp = gU39HcgQLLw0g.zDWsfFRp();
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(n1vNRFSdZDWsfFRp, gU39HcgQLLw0g.yxejkub()), EC5Util.convertPoint(gU39HcgQLLw0g.ivfTYNl()), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84().intValue());
        }
        byte[] bArrWtGiK9b = o0DWnU.dUI84().wtGiK9b();
        Jg4Z0Io9 bcXKTU = new BcXKTU(bArrWtGiK9b);
        if (bArrWtGiK9b[0] == 4 && bArrWtGiK9b[1] == bArrWtGiK9b.length - 2 && (((b10 = bArrWtGiK9b[2]) == 2 || b10 == 3) && new VVpVRy().eszJ2B0a(n1vNRFSdZDWsfFRp) >= bArrWtGiK9b.length - 3)) {
            try {
                bcXKTU = (Jg4Z0Io9) RkdvoZ.sMxPLer(bArrWtGiK9b);
            } catch (IOException unused2) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        this.f4133q = new JQAVH(n1vNRFSdZDWsfFRp, bcXKTU).zDWsfFRp();
    }

    public JCEECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.f4133q = EC5Util.convertPoint(params, eCPublicKeySpec.getW());
    }

    public JCEECPublicKey(String str, JCEECPublicKey jCEECPublicKey) {
        this.algorithm = str;
        this.f4133q = jCEECPublicKey.f4133q;
        this.ecSpec = jCEECPublicKey.ecSpec;
        this.withCompression = jCEECPublicKey.withCompression;
        this.gostParams = jCEECPublicKey.gostParams;
    }

    public JCEECPublicKey(String str, W7Cnq5 w7Cnq5) {
        ECParameterSpec eCParameterSpecConvertSpec;
        this.algorithm = str;
        this.f4133q = w7Cnq5.aXYSYCVY();
        if (w7Cnq5.eszJ2B0a() != null) {
            eCParameterSpecConvertSpec = EC5Util.convertSpec(EC5Util.convertCurve(w7Cnq5.eszJ2B0a().eszJ2B0a(), w7Cnq5.eszJ2B0a().ivfTYNl()), w7Cnq5.eszJ2B0a());
        } else {
            if (this.f4133q.rjljd6i() == null) {
                this.f4133q = BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa().eszJ2B0a().oZ7qYn(this.f4133q.osx7Pl0E().oyaOvpOs(), this.f4133q.dUI84().oyaOvpOs());
            }
            eCParameterSpecConvertSpec = null;
        }
        this.ecSpec = eCParameterSpecConvertSpec;
    }

    public JCEECPublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.f4133q = EC5Util.convertPoint(params, eCPublicKey.getW());
    }

    public JCEECPublicKey(O0DWnU o0DWnU) {
        this.algorithm = "EC";
        populateFromPubKeyInfo(o0DWnU);
    }
}
