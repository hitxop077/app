package p637ur;

import java.util.Vector;
import p211gr.JmXmcSi;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w {
    public Vector aXYSYCVY = new Vector();
    public N1vNRFSd eszJ2B0a;

    public LNd998w(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }

    public LNd998w aXYSYCVY(JmXmcSi[] jmXmcSiArr, String[] strArr) {
        int length = strArr.length;
        XbU7b[] xbU7bArr = new XbU7b[length];
        for (int i10 = 0; i10 != length; i10++) {
            xbU7bArr[i10] = this.eszJ2B0a.zDWsfFRp(jmXmcSiArr[i10], strArr[i10]);
        }
        return eszJ2B0a(jmXmcSiArr, xbU7bArr);
    }

    public LNd998w eLbhX59K(MY3jR[] mY3jRArr) {
        this.aXYSYCVY.addElement(new AAnYcst(mY3jRArr));
        return this;
    }

    public LNd998w eszJ2B0a(JmXmcSi[] jmXmcSiArr, XbU7b[] xbU7bArr) {
        MY3jR[] mY3jRArr = new MY3jR[jmXmcSiArr.length];
        for (int i10 = 0; i10 != jmXmcSiArr.length; i10++) {
            mY3jRArr[i10] = new MY3jR(jmXmcSiArr[i10], xbU7bArr[i10]);
        }
        return eLbhX59K(mY3jRArr);
    }

    public LNd998w ivfTYNl(JmXmcSi jmXmcSi, String str) {
        zDWsfFRp(jmXmcSi, this.eszJ2B0a.zDWsfFRp(jmXmcSi, str));
        return this;
    }

    public RFQ3AA8 osx7Pl0E() {
        int size = this.aXYSYCVY.size();
        AAnYcst[] aAnYcstArr = new AAnYcst[size];
        for (int i10 = 0; i10 != size; i10++) {
            aAnYcstArr[i10] = (AAnYcst) this.aXYSYCVY.elementAt(i10);
        }
        return new RFQ3AA8(this.eszJ2B0a, aAnYcstArr);
    }

    public LNd998w zDWsfFRp(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.aXYSYCVY.addElement(new AAnYcst(jmXmcSi, xbU7b));
        return this;
    }
}
