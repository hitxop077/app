package org.bouncycastle.jcajce.provider.asymmetric.util;

import Or.AAnYcst;
import Or.AliKj1I;
import Or.IMpOqqn;
import Or.PGzD6265;
import Or.XR9Xco;
import java.math.BigInteger;
import java.security.AccessController;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Enumeration;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.JmXmcSi;
import p486pr.VI3TfJlk;
import p577ss.N1vNRFSd;
import p577ss.RFQ3AA8;
import p638us.HicDZW;
import p638us.Lx1jI;
import p696wr.O0DWnU;
import p725xr.GU39Hcg;
import p725xr.XbU7b;
import wt.AXWzg4r;
import wt.MY3jR;
import wt.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class ECUtil {
    public static int[] convertMidTerms(int[] iArr) {
        int i10;
        int[] iArr2 = new int[3];
        if (iArr.length == 1) {
            iArr2[0] = iArr[0];
            return iArr2;
        }
        if (iArr.length != 3) {
            throw new IllegalArgumentException("Only Trinomials and pentanomials supported");
        }
        int i11 = iArr[0];
        int i12 = iArr[1];
        if (i11 < i12 && i11 < (i10 = iArr[2])) {
            iArr2[0] = i11;
            if (i12 < i10) {
                iArr2[1] = i12;
                iArr2[2] = i10;
                return iArr2;
            }
            iArr2[1] = i10;
            iArr2[2] = iArr[1];
            return iArr2;
        }
        int i13 = iArr[2];
        if (i12 < i13) {
            iArr2[0] = i12;
            int i14 = iArr[0];
            if (i14 < i13) {
                iArr2[1] = i14;
                iArr2[2] = i13;
                return iArr2;
            }
            iArr2[1] = i13;
            iArr2[2] = i14;
            return iArr2;
        }
        iArr2[0] = i13;
        int i15 = iArr[0];
        if (i15 < i12) {
            iArr2[1] = i15;
            iArr2[2] = iArr[1];
            return iArr2;
        }
        iArr2[1] = i12;
        iArr2[2] = i15;
        return iArr2;
    }

    public static String generateKeyFingerprint(HicDZW hicDZW, N1vNRFSd n1vNRFSd) {
        p638us.N1vNRFSd n1vNRFSdEszJ2B0a = n1vNRFSd.eszJ2B0a();
        return n1vNRFSdEszJ2B0a != null ? new W7Cnq5(MY3jR.jAM6dcNA(hicDZW.q1ORKN(false), n1vNRFSdEszJ2B0a.yxejkub().ivfTYNl(), n1vNRFSdEszJ2B0a.mTWLV().ivfTYNl(), n1vNRFSd.aXYSYCVY().q1ORKN(false))).toString() : new W7Cnq5(hicDZW.q1ORKN(false)).toString();
    }

    public static AAnYcst generatePrivateKeyParameter(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof p547rs.AAnYcst) {
            p547rs.AAnYcst aAnYcst = (p547rs.AAnYcst) privateKey;
            N1vNRFSd parameters = aAnYcst.getParameters();
            if (parameters == null) {
                parameters = BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
            }
            if (!(aAnYcst.getParameters() instanceof RFQ3AA8)) {
                return new PGzD6265(aAnYcst.getD(), new XR9Xco(parameters.eszJ2B0a(), parameters.aXYSYCVY(), parameters.zDWsfFRp(), parameters.eLbhX59K(), parameters.ivfTYNl()));
            }
            return new PGzD6265(aAnYcst.getD(), new IMpOqqn(p725xr.RFQ3AA8.dUI84(((RFQ3AA8) aAnYcst.getParameters()).osx7Pl0E()), parameters.eszJ2B0a(), parameters.aXYSYCVY(), parameters.zDWsfFRp(), parameters.eLbhX59K(), parameters.ivfTYNl()));
        }
        if (privateKey instanceof ECPrivateKey) {
            ECPrivateKey eCPrivateKey = (ECPrivateKey) privateKey;
            N1vNRFSd n1vNRFSdConvertSpec = EC5Util.convertSpec(eCPrivateKey.getParams());
            return new PGzD6265(eCPrivateKey.getS(), new XR9Xco(n1vNRFSdConvertSpec.eszJ2B0a(), n1vNRFSdConvertSpec.aXYSYCVY(), n1vNRFSdConvertSpec.zDWsfFRp(), n1vNRFSdConvertSpec.eLbhX59K(), n1vNRFSdConvertSpec.ivfTYNl()));
        }
        try {
            byte[] encoded = privateKey.getEncoded();
            if (encoded == null) {
                throw new InvalidKeyException("no encoding for EC private key");
            }
            PrivateKey privateKey2 = BouncyCastleProvider.getPrivateKey(VI3TfJlk.ivfTYNl(encoded));
            if (privateKey2 instanceof ECPrivateKey) {
                return generatePrivateKeyParameter(privateKey2);
            }
            throw new InvalidKeyException("can't identify EC private key.");
        } catch (Exception e10) {
            throw new InvalidKeyException("cannot identify EC private key: " + e10.toString());
        }
    }

    public static AAnYcst generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof p547rs.RFQ3AA8) {
            p547rs.RFQ3AA8 rfq3aa8 = (p547rs.RFQ3AA8) publicKey;
            N1vNRFSd parameters = rfq3aa8.getParameters();
            return new AliKj1I(rfq3aa8.getQ(), new XR9Xco(parameters.eszJ2B0a(), parameters.aXYSYCVY(), parameters.zDWsfFRp(), parameters.eLbhX59K(), parameters.ivfTYNl()));
        }
        if (publicKey instanceof ECPublicKey) {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            N1vNRFSd n1vNRFSdConvertSpec = EC5Util.convertSpec(eCPublicKey.getParams());
            return new AliKj1I(EC5Util.convertPoint(eCPublicKey.getParams(), eCPublicKey.getW()), new XR9Xco(n1vNRFSdConvertSpec.eszJ2B0a(), n1vNRFSdConvertSpec.aXYSYCVY(), n1vNRFSdConvertSpec.zDWsfFRp(), n1vNRFSdConvertSpec.eLbhX59K(), n1vNRFSdConvertSpec.ivfTYNl()));
        }
        try {
            byte[] encoded = publicKey.getEncoded();
            if (encoded == null) {
                throw new InvalidKeyException("no encoding for EC public key");
            }
            PublicKey publicKey2 = BouncyCastleProvider.getPublicKey(O0DWnU.ivfTYNl(encoded));
            if (publicKey2 instanceof ECPublicKey) {
                return generatePublicKeyParameter(publicKey2);
            }
            throw new InvalidKeyException("cannot identify EC public key.");
        } catch (Exception e10) {
            throw new InvalidKeyException("cannot identify EC public key: " + e10.toString());
        }
    }

    public static String getCurveName(JmXmcSi jmXmcSi) {
        return p725xr.RFQ3AA8.ivfTYNl(jmXmcSi);
    }

    public static XR9Xco getDomainParameters(ProviderConfiguration providerConfiguration, N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd instanceof RFQ3AA8) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) n1vNRFSd;
            return new IMpOqqn(getNamedCurveOid(rfq3aa8.osx7Pl0E()), rfq3aa8.eszJ2B0a(), rfq3aa8.aXYSYCVY(), rfq3aa8.zDWsfFRp(), rfq3aa8.eLbhX59K(), rfq3aa8.ivfTYNl());
        }
        if (n1vNRFSd != null) {
            return new XR9Xco(n1vNRFSd.eszJ2B0a(), n1vNRFSd.aXYSYCVY(), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K(), n1vNRFSd.ivfTYNl());
        }
        N1vNRFSd ecImplicitlyCa = providerConfiguration.getEcImplicitlyCa();
        return new XR9Xco(ecImplicitlyCa.eszJ2B0a(), ecImplicitlyCa.aXYSYCVY(), ecImplicitlyCa.zDWsfFRp(), ecImplicitlyCa.eLbhX59K(), ecImplicitlyCa.ivfTYNl());
    }

    public static String getNameFrom(final AlgorithmParameterSpec algorithmParameterSpec) {
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    return algorithmParameterSpec.getClass().getMethod("getName", null).invoke(algorithmParameterSpec, null);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static GU39Hcg getNamedCurveByName(String str) {
        GU39Hcg byName = CustomNamedCurves.getByName(str);
        return byName == null ? p725xr.RFQ3AA8.aXYSYCVY(str) : byName;
    }

    public static GU39Hcg getNamedCurveByOid(JmXmcSi jmXmcSi) {
        GU39Hcg byOID = CustomNamedCurves.getByOID(jmXmcSi);
        return byOID == null ? p725xr.RFQ3AA8.zDWsfFRp(jmXmcSi) : byOID;
    }

    public static JmXmcSi getNamedCurveOid(String str) {
        if (str == null || str.length() < 1) {
            return null;
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 1);
        }
        JmXmcSi oid = getOID(str);
        return oid != null ? oid : p725xr.RFQ3AA8.dUI84(str);
    }

    private static JmXmcSi getOID(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt < '0' || cCharAt > '2') {
            return null;
        }
        try {
            return new JmXmcSi(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static int getOrderBitLength(ProviderConfiguration providerConfiguration, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger != null) {
            return bigInteger.bitLength();
        }
        if (providerConfiguration == null) {
            return bigInteger2.bitLength();
        }
        N1vNRFSd ecImplicitlyCa = providerConfiguration.getEcImplicitlyCa();
        return ecImplicitlyCa == null ? bigInteger2.bitLength() : ecImplicitlyCa.zDWsfFRp().bitLength();
    }

    public static String privateKeyToString(String str, BigInteger bigInteger, N1vNRFSd n1vNRFSd) {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        HicDZW hicDZWETQUrp = new Lx1jI().eszJ2B0a(n1vNRFSd.aXYSYCVY(), bigInteger).eTQUrp();
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(generateKeyFingerprint(hicDZWETQUrp, n1vNRFSd));
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            X: ");
        stringBuffer.append(hicDZWETQUrp.osx7Pl0E().oyaOvpOs().toString(16));
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            Y: ");
        stringBuffer.append(hicDZWETQUrp.dUI84().oyaOvpOs().toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public static String publicKeyToString(String str, HicDZW hicDZW, N1vNRFSd n1vNRFSd) {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(generateKeyFingerprint(hicDZW, n1vNRFSd));
        stringBuffer.append("]");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            X: ");
        stringBuffer.append(hicDZW.osx7Pl0E().oyaOvpOs().toString(16));
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            Y: ");
        stringBuffer.append(hicDZW.dUI84().oyaOvpOs().toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public static XR9Xco getDomainParameters(ProviderConfiguration providerConfiguration, XbU7b xbU7b) {
        if (xbU7b.qLLw0g()) {
            JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(xbU7b.ivfTYNl());
            GU39Hcg namedCurveByOid = getNamedCurveByOid(jmXmcSiSgXstV);
            if (namedCurveByOid == null) {
                namedCurveByOid = (GU39Hcg) providerConfiguration.getAdditionalECParameters().get(jmXmcSiSgXstV);
            }
            return new IMpOqqn(jmXmcSiSgXstV, namedCurveByOid);
        }
        if (xbU7b.dUI84()) {
            N1vNRFSd ecImplicitlyCa = providerConfiguration.getEcImplicitlyCa();
            return new XR9Xco(ecImplicitlyCa.eszJ2B0a(), ecImplicitlyCa.aXYSYCVY(), ecImplicitlyCa.zDWsfFRp(), ecImplicitlyCa.eLbhX59K(), ecImplicitlyCa.ivfTYNl());
        }
        GU39Hcg gU39HcgQLLw0g = GU39Hcg.qLLw0g(xbU7b.ivfTYNl());
        return new XR9Xco(gU39HcgQLLw0g.zDWsfFRp(), gU39HcgQLLw0g.ivfTYNl(), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84(), gU39HcgQLLw0g.yxejkub());
    }

    public static JmXmcSi getNamedCurveOid(N1vNRFSd n1vNRFSd) {
        Enumeration enumerationOsx7Pl0E = p725xr.RFQ3AA8.osx7Pl0E();
        while (enumerationOsx7Pl0E.hasMoreElements()) {
            String str = (String) enumerationOsx7Pl0E.nextElement();
            GU39Hcg gU39HcgAXYSYCVY = p725xr.RFQ3AA8.aXYSYCVY(str);
            if (gU39HcgAXYSYCVY.q1ORKN().equals(n1vNRFSd.zDWsfFRp()) && gU39HcgAXYSYCVY.dUI84().equals(n1vNRFSd.eLbhX59K()) && gU39HcgAXYSYCVY.zDWsfFRp().uTIfLNK0(n1vNRFSd.eszJ2B0a()) && gU39HcgAXYSYCVY.ivfTYNl().ivfTYNl(n1vNRFSd.aXYSYCVY())) {
                return p725xr.RFQ3AA8.dUI84(str);
            }
        }
        return null;
    }
}
