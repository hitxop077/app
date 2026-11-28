package org.bouncycastle.jcajce.provider.asymmetric.util;

import Bs.MY3jR;
import Bs.XbU7b;
import Or.XR9Xco;
import com.aa.util.EncryptionUtil;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p334kr.AAnYcst;
import p577ss.LNd998w;
import p638us.N1vNRFSd;
import p725xr.GU39Hcg;
import p725xr.HicDZW;
import p725xr.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class EC5Util {

    public static class CustomCurves {
        private static Map CURVE_MAP = createCurveMap();

        private CustomCurves() {
        }

        private static Map createCurveMap() {
            HashMap map = new HashMap();
            Enumeration names = CustomNamedCurves.getNames();
            while (names.hasMoreElements()) {
                String str = (String) names.nextElement();
                HicDZW hicDZWELbhX59K = RFQ3AA8.eLbhX59K(str);
                if (hicDZWELbhX59K != null) {
                    N1vNRFSd curve = hicDZWELbhX59K.getCurve();
                    if (p638us.RFQ3AA8.uYRSwDm(curve)) {
                        map.put(curve, CustomNamedCurves.getByNameLazy(str).getCurve());
                    }
                }
            }
            N1vNRFSd curve2 = CustomNamedCurves.getByNameLazy(EncryptionUtil.CURVE25519).getCurve();
            map.put(new N1vNRFSd.XbU7b(curve2.oyaOvpOs().aXYSYCVY(), curve2.yxejkub().oyaOvpOs(), curve2.mTWLV().oyaOvpOs(), curve2.eImdmIyv(), curve2.rJCQt16(), true), curve2);
            return map;
        }

        public static N1vNRFSd substitute(N1vNRFSd n1vNRFSd) {
            N1vNRFSd n1vNRFSd2 = (N1vNRFSd) CURVE_MAP.get(n1vNRFSd);
            return n1vNRFSd2 != null ? n1vNRFSd2 : n1vNRFSd;
        }
    }

    public static EllipticCurve convertCurve(N1vNRFSd n1vNRFSd, byte[] bArr) {
        return new EllipticCurve(convertField(n1vNRFSd.oyaOvpOs()), n1vNRFSd.yxejkub().oyaOvpOs(), n1vNRFSd.mTWLV().oyaOvpOs(), null);
    }

    public static ECField convertField(MY3jR mY3jR) {
        if (p638us.RFQ3AA8.yxejkub(mY3jR)) {
            return new ECFieldFp(mY3jR.aXYSYCVY());
        }
        Bs.N1vNRFSd n1vNRFSdELbhX59K = ((XbU7b) mY3jR).eLbhX59K();
        int[] iArrEszJ2B0a = n1vNRFSdELbhX59K.eszJ2B0a();
        return new ECFieldF2m(n1vNRFSdELbhX59K.aXYSYCVY(), wt.MY3jR.hOK23P5(wt.MY3jR.eImdmIyv(iArrEszJ2B0a, 1, iArrEszJ2B0a.length - 1)));
    }

    public static ECPoint convertPoint(p638us.HicDZW hicDZW) {
        p638us.HicDZW hicDZWETQUrp = hicDZW.eTQUrp();
        return new ECPoint(hicDZWETQUrp.osx7Pl0E().oyaOvpOs(), hicDZWETQUrp.dUI84().oyaOvpOs());
    }

    public static ECParameterSpec convertSpec(EllipticCurve ellipticCurve, p577ss.N1vNRFSd n1vNRFSd) {
        ECPoint eCPointConvertPoint = convertPoint(n1vNRFSd.aXYSYCVY());
        return n1vNRFSd instanceof p577ss.RFQ3AA8 ? new LNd998w(((p577ss.RFQ3AA8) n1vNRFSd).osx7Pl0E(), ellipticCurve, eCPointConvertPoint, n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K()) : new ECParameterSpec(ellipticCurve, eCPointConvertPoint, n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K().intValue());
    }

    public static ECParameterSpec convertToSpec(XR9Xco xR9Xco) {
        return new ECParameterSpec(convertCurve(xR9Xco.eszJ2B0a(), null), convertPoint(xR9Xco.aXYSYCVY()), xR9Xco.ivfTYNl(), xR9Xco.eLbhX59K().intValue());
    }

    public static N1vNRFSd getCurve(ProviderConfiguration providerConfiguration, p725xr.XbU7b xbU7b) {
        Set acceptableNamedCurves = providerConfiguration.getAcceptableNamedCurves();
        if (!xbU7b.qLLw0g()) {
            if (xbU7b.dUI84()) {
                return providerConfiguration.getEcImplicitlyCa().eszJ2B0a();
            }
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(xbU7b.ivfTYNl());
            if (acceptableNamedCurves.isEmpty()) {
                return aliKj1IEgsKh.size() > 3 ? GU39Hcg.qLLw0g(aliKj1IEgsKh).zDWsfFRp() : AAnYcst.qLLw0g(JmXmcSi.sgXstV(aliKj1IEgsKh.ceTXybVl(0))).zDWsfFRp();
            }
            throw new IllegalStateException("encoded parameters not acceptable");
        }
        JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(xbU7b.ivfTYNl());
        if (!acceptableNamedCurves.isEmpty() && !acceptableNamedCurves.contains(jmXmcSiSgXstV)) {
            throw new IllegalStateException("named curve not acceptable");
        }
        GU39Hcg namedCurveByOid = ECUtil.getNamedCurveByOid(jmXmcSiSgXstV);
        if (namedCurveByOid == null) {
            namedCurveByOid = (GU39Hcg) providerConfiguration.getAdditionalECParameters().get(jmXmcSiSgXstV);
        }
        return namedCurveByOid.zDWsfFRp();
    }

    public static XR9Xco getDomainParameters(ProviderConfiguration providerConfiguration, ECParameterSpec eCParameterSpec) {
        if (eCParameterSpec != null) {
            return ECUtil.getDomainParameters(providerConfiguration, convertSpec(eCParameterSpec));
        }
        p577ss.N1vNRFSd ecImplicitlyCa = providerConfiguration.getEcImplicitlyCa();
        return new XR9Xco(ecImplicitlyCa.eszJ2B0a(), ecImplicitlyCa.aXYSYCVY(), ecImplicitlyCa.zDWsfFRp(), ecImplicitlyCa.eLbhX59K(), ecImplicitlyCa.ivfTYNl());
    }

    public static N1vNRFSd convertCurve(EllipticCurve ellipticCurve) {
        ECField field = ellipticCurve.getField();
        BigInteger a10 = ellipticCurve.getA();
        BigInteger b10 = ellipticCurve.getB();
        if (field instanceof ECFieldFp) {
            return CustomCurves.substitute(new N1vNRFSd.XbU7b(((ECFieldFp) field).getP(), a10, b10, null, null));
        }
        ECFieldF2m eCFieldF2m = (ECFieldF2m) field;
        int m10 = eCFieldF2m.getM();
        int[] iArrConvertMidTerms = ECUtil.convertMidTerms(eCFieldF2m.getMidTermsOfReductionPolynomial());
        return new N1vNRFSd.C2289N1vNRFSd(m10, iArrConvertMidTerms[0], iArrConvertMidTerms[1], iArrConvertMidTerms[2], a10, b10, (BigInteger) null, (BigInteger) null);
    }

    public static p638us.HicDZW convertPoint(ECParameterSpec eCParameterSpec, ECPoint eCPoint) {
        return convertPoint(convertCurve(eCParameterSpec.getCurve()), eCPoint);
    }

    public static p577ss.N1vNRFSd convertSpec(ECParameterSpec eCParameterSpec) {
        N1vNRFSd n1vNRFSdConvertCurve = convertCurve(eCParameterSpec.getCurve());
        p638us.HicDZW hicDZWConvertPoint = convertPoint(n1vNRFSdConvertCurve, eCParameterSpec.getGenerator());
        BigInteger order = eCParameterSpec.getOrder();
        BigInteger bigIntegerValueOf = BigInteger.valueOf(eCParameterSpec.getCofactor());
        byte[] seed = eCParameterSpec.getCurve().getSeed();
        return eCParameterSpec instanceof LNd998w ? new p577ss.RFQ3AA8(((LNd998w) eCParameterSpec).eLbhX59K(), n1vNRFSdConvertCurve, hicDZWConvertPoint, order, bigIntegerValueOf, seed) : new p577ss.N1vNRFSd(n1vNRFSdConvertCurve, hicDZWConvertPoint, order, bigIntegerValueOf, seed);
    }

    public static ECParameterSpec convertToSpec(p725xr.XbU7b xbU7b, N1vNRFSd n1vNRFSd) {
        if (xbU7b.qLLw0g()) {
            JmXmcSi jmXmcSi = (JmXmcSi) xbU7b.ivfTYNl();
            GU39Hcg namedCurveByOid = ECUtil.getNamedCurveByOid(jmXmcSi);
            if (namedCurveByOid == null) {
                Map additionalECParameters = BouncyCastleProvider.CONFIGURATION.getAdditionalECParameters();
                if (!additionalECParameters.isEmpty()) {
                    namedCurveByOid = (GU39Hcg) additionalECParameters.get(jmXmcSi);
                }
            }
            return new LNd998w(ECUtil.getCurveName(jmXmcSi), convertCurve(n1vNRFSd, namedCurveByOid.yxejkub()), convertPoint(namedCurveByOid.ivfTYNl()), namedCurveByOid.q1ORKN(), namedCurveByOid.dUI84());
        }
        if (xbU7b.dUI84()) {
            return null;
        }
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(xbU7b.ivfTYNl());
        if (aliKj1IEgsKh.size() > 3) {
            GU39Hcg gU39HcgQLLw0g = GU39Hcg.qLLw0g(aliKj1IEgsKh);
            EllipticCurve ellipticCurveConvertCurve = convertCurve(n1vNRFSd, gU39HcgQLLw0g.yxejkub());
            return gU39HcgQLLw0g.dUI84() != null ? new ECParameterSpec(ellipticCurveConvertCurve, convertPoint(gU39HcgQLLw0g.ivfTYNl()), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84().intValue()) : new ECParameterSpec(ellipticCurveConvertCurve, convertPoint(gU39HcgQLLw0g.ivfTYNl()), gU39HcgQLLw0g.q1ORKN(), 1);
        }
        p334kr.XbU7b xbU7bDUI84 = p334kr.XbU7b.dUI84(aliKj1IEgsKh);
        p577ss.RFQ3AA8 rfq3aa8EszJ2B0a = p487ps.MY3jR.eszJ2B0a(AAnYcst.q1ORKN(xbU7bDUI84.qLLw0g()));
        return new LNd998w(AAnYcst.q1ORKN(xbU7bDUI84.qLLw0g()), convertCurve(rfq3aa8EszJ2B0a.eszJ2B0a(), rfq3aa8EszJ2B0a.ivfTYNl()), convertPoint(rfq3aa8EszJ2B0a.aXYSYCVY()), rfq3aa8EszJ2B0a.zDWsfFRp(), rfq3aa8EszJ2B0a.eLbhX59K());
    }

    public static p638us.HicDZW convertPoint(N1vNRFSd n1vNRFSd, ECPoint eCPoint) {
        return n1vNRFSd.oZ7qYn(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    public static ECParameterSpec convertToSpec(GU39Hcg gU39Hcg) {
        return new ECParameterSpec(convertCurve(gU39Hcg.zDWsfFRp(), null), convertPoint(gU39Hcg.ivfTYNl()), gU39Hcg.q1ORKN(), gU39Hcg.dUI84().intValue());
    }
}
