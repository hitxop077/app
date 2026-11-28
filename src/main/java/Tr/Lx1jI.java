package Tr;

import Or.IMpOqqn;
import Or.XR9Xco;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Lx1jI {
    public static final Map aXYSYCVY = Collections.unmodifiableMap(new MY3jR());
    public static final Map eLbhX59K = Collections.unmodifiableMap(new AAnYcst());
    public static HashMap zDWsfFRp = new RFQ3AA8();
    public static final Map eszJ2B0a = Collections.unmodifiableMap(new LNd998w());

    public static class AAnYcst extends HashMap {
        public AAnYcst() {
            String[][] strArr = {new String[]{"secp256r1", "nistp256"}, new String[]{"secp384r1", "nistp384"}, new String[]{"secp521r1", "nistp521"}, new String[]{"sect163k1", "nistk163"}, new String[]{"secp192r1", "nistp192"}, new String[]{"secp224r1", "nistp224"}, new String[]{"sect233k1", "nistk233"}, new String[]{"sect233r1", "nistb233"}, new String[]{"sect283k1", "nistk283"}, new String[]{"sect409k1", "nistk409"}, new String[]{"sect409r1", "nistb409"}, new String[]{"sect571k1", "nistt571"}};
            for (int i10 = 0; i10 != 12; i10++) {
                String[] strArr2 = strArr[i10];
                put(strArr2[0], strArr2[1]);
            }
        }
    }

    public static class LNd998w extends HashMap {
        public LNd998w() {
            for (String str : Lx1jI.aXYSYCVY.keySet()) {
                put(Lx1jI.aXYSYCVY.get(str), str);
            }
        }
    }

    public static class MY3jR extends HashMap {
        public MY3jR() {
            put("nistp256", p516qr.RFQ3AA8.egsKh);
            put("nistp384", p516qr.RFQ3AA8.eTQUrp);
            put("nistp521", p516qr.RFQ3AA8.nyeBEo);
            put("nistk163", p516qr.RFQ3AA8.aXYSYCVY);
            put("nistp192", p516qr.RFQ3AA8.z3luKc);
            put("nistp224", p516qr.RFQ3AA8.mK94T);
            put("nistk233", p516qr.RFQ3AA8.rtsRj);
            put("nistb233", p516qr.RFQ3AA8.oyaOvpOs);
            put("nistk283", p516qr.RFQ3AA8.uTIfLNK0);
            put("nistk409", p516qr.RFQ3AA8.wtGiK9b);
            put("nistb409", p516qr.RFQ3AA8.jdF33N);
            put("nistt571", p516qr.RFQ3AA8.gA0EO);
        }
    }

    public static class RFQ3AA8 extends HashMap {
        public RFQ3AA8() {
            Enumeration names = CustomNamedCurves.getNames();
            while (names.hasMoreElements()) {
                String str = (String) names.nextElement();
                put(CustomNamedCurves.getByNameLazy(str).getCurve(), str);
            }
        }
    }

    public static JmXmcSi aXYSYCVY(String str) {
        return (JmXmcSi) aXYSYCVY.get(str);
    }

    public static String eLbhX59K(JmXmcSi jmXmcSi) {
        return (String) eszJ2B0a.get(jmXmcSi);
    }

    public static String ivfTYNl(p638us.N1vNRFSd n1vNRFSd) {
        return (String) eLbhX59K.get(zDWsfFRp.get(n1vNRFSd));
    }

    public static p725xr.GU39Hcg osx7Pl0E(JmXmcSi jmXmcSi) {
        return p427nr.MY3jR.zDWsfFRp(jmXmcSi);
    }

    public static String zDWsfFRp(XR9Xco xR9Xco) {
        return xR9Xco instanceof IMpOqqn ? eLbhX59K(((IMpOqqn) xR9Xco).zPJpxWz()) : ivfTYNl(xR9Xco.eszJ2B0a());
    }
}
