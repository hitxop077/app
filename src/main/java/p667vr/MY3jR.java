package p667vr;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import p211gr.HUwff;
import p211gr.JmXmcSi;
import p211gr.LksRT6;
import p211gr.XbU7b;
import p637ur.AAnYcst;
import p637ur.N1vNRFSd;
import p637ur.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR implements N1vNRFSd {
    public static Hashtable oZ7qYn(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    @Override // p637ur.N1vNRFSd
    public boolean aXYSYCVY(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        if (rfq3aa8.size() != rfq3aa9.size()) {
            return false;
        }
        AAnYcst[] aAnYcstArrQLLw0g = rfq3aa8.qLLw0g();
        AAnYcst[] aAnYcstArrQLLw0g2 = rfq3aa9.qLLw0g();
        p637ur.MY3jR mY3jRIvfTYNl = aAnYcstArrQLLw0g[0].ivfTYNl();
        p637ur.MY3jR mY3jRIvfTYNl2 = aAnYcstArrQLLw0g2[0].ivfTYNl();
        boolean z10 = (mY3jRIvfTYNl == null || mY3jRIvfTYNl2 == null) ? false : !mY3jRIvfTYNl.ivfTYNl().mTWLV(mY3jRIvfTYNl2.ivfTYNl());
        for (int i10 = 0; i10 != aAnYcstArrQLLw0g.length; i10++) {
            if (!zPJpxWz(z10, aAnYcstArrQLLw0g[i10], aAnYcstArrQLLw0g2)) {
                return false;
            }
        }
        return true;
    }

    public final int dUI84(XbU7b xbU7b) {
        return LNd998w.dUI84(xbU7b).hashCode();
    }

    @Override // p637ur.N1vNRFSd
    public int eLbhX59K(RFQ3AA8 rfq3aa8) {
        AAnYcst[] aAnYcstArrQLLw0g = rfq3aa8.qLLw0g();
        int iHashCode = 0;
        for (int i10 = 0; i10 != aAnYcstArrQLLw0g.length; i10++) {
            if (aAnYcstArrQLLw0g[i10].q1ORKN()) {
                p637ur.MY3jR[] mY3jRArrQLLw0g = aAnYcstArrQLLw0g[i10].qLLw0g();
                for (int i11 = 0; i11 != mY3jRArrQLLw0g.length; i11++) {
                    iHashCode = (iHashCode ^ mY3jRArrQLLw0g[i11].ivfTYNl().hashCode()) ^ dUI84(mY3jRArrQLLw0g[i11].dUI84());
                }
            } else {
                iHashCode = (iHashCode ^ aAnYcstArrQLLw0g[i10].ivfTYNl().ivfTYNl().hashCode()) ^ dUI84(aAnYcstArrQLLw0g[i10].ivfTYNl().dUI84());
            }
        }
        return iHashCode;
    }

    public boolean qLLw0g(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        return LNd998w.yxejkub(aAnYcst, aAnYcst2);
    }

    public XbU7b rjljd6i(JmXmcSi jmXmcSi, String str) {
        return new HUwff(str);
    }

    @Override // p637ur.N1vNRFSd
    public XbU7b zDWsfFRp(JmXmcSi jmXmcSi, String str) {
        if (str.length() == 0 || str.charAt(0) != '#') {
            if (str.length() != 0 && str.charAt(0) == '\\') {
                str = str.substring(1);
            }
            return rjljd6i(jmXmcSi, str);
        }
        try {
            return LNd998w.n84TFkA9(str, 1);
        } catch (IOException unused) {
            throw new LksRT6("can't recode value for oid " + jmXmcSi.d3penA());
        }
    }

    public final boolean zPJpxWz(boolean z10, AAnYcst aAnYcst, AAnYcst[] aAnYcstArr) {
        if (z10) {
            for (int length = aAnYcstArr.length - 1; length >= 0; length--) {
                AAnYcst aAnYcst2 = aAnYcstArr[length];
                if (aAnYcst2 != null && qLLw0g(aAnYcst, aAnYcst2)) {
                    aAnYcstArr[length] = null;
                    return true;
                }
            }
        } else {
            for (int i10 = 0; i10 != aAnYcstArr.length; i10++) {
                AAnYcst aAnYcst3 = aAnYcstArr[i10];
                if (aAnYcst3 != null && qLLw0g(aAnYcst, aAnYcst3)) {
                    aAnYcstArr[i10] = null;
                    return true;
                }
            }
        }
        return false;
    }
}
