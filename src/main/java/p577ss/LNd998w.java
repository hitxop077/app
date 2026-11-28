package p577ss;

import Bs.MY3jR;
import Bs.N1vNRFSd;
import Bs.XbU7b;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import p638us.HicDZW;
import p638us.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends ECParameterSpec {
    public String njNibPNp;

    public LNd998w(String str, EllipticCurve ellipticCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        super(ellipticCurve, eCPoint, bigInteger, bigInteger2.intValue());
        this.njNibPNp = str;
    }

    public static ECField aXYSYCVY(MY3jR mY3jR) {
        if (RFQ3AA8.yxejkub(mY3jR)) {
            return new ECFieldFp(mY3jR.aXYSYCVY());
        }
        N1vNRFSd n1vNRFSdELbhX59K = ((XbU7b) mY3jR).eLbhX59K();
        int[] iArrEszJ2B0a = n1vNRFSdELbhX59K.eszJ2B0a();
        return new ECFieldF2m(n1vNRFSdELbhX59K.aXYSYCVY(), wt.MY3jR.hOK23P5(wt.MY3jR.eImdmIyv(iArrEszJ2B0a, 1, iArrEszJ2B0a.length - 1)));
    }

    public static EllipticCurve eszJ2B0a(p638us.N1vNRFSd n1vNRFSd, byte[] bArr) {
        return new EllipticCurve(aXYSYCVY(n1vNRFSd.oyaOvpOs()), n1vNRFSd.yxejkub().oyaOvpOs(), n1vNRFSd.mTWLV().oyaOvpOs(), bArr);
    }

    public String eLbhX59K() {
        return this.njNibPNp;
    }

    public LNd998w(String str, p638us.N1vNRFSd n1vNRFSd, HicDZW hicDZW, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(eszJ2B0a(n1vNRFSd, bArr), EC5Util.convertPoint(hicDZW), bigInteger, bigInteger2.intValue());
        this.njNibPNp = str;
    }
}
