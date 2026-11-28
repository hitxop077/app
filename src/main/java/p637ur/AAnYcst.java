package p637ur;

import p211gr.Ctz0A;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends O5Z56VT6 {
    public ItX6BnZf njNibPNp;

    public AAnYcst(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this(new MY3jR(jmXmcSi, xbU7b));
    }

    public static AAnYcst dUI84(Object obj) {
        if (obj instanceof AAnYcst) {
            return (AAnYcst) obj;
        }
        if (obj != null) {
            return new AAnYcst(ItX6BnZf.fk0tr(obj));
        }
        return null;
    }

    public MY3jR ivfTYNl() {
        if (this.njNibPNp.size() == 0) {
            return null;
        }
        return MY3jR.zDWsfFRp(this.njNibPNp.egsKh(0));
    }

    public boolean q1ORKN() {
        return this.njNibPNp.size() > 1;
    }

    public MY3jR[] qLLw0g() {
        int size = this.njNibPNp.size();
        MY3jR[] mY3jRArr = new MY3jR[size];
        for (int i10 = 0; i10 != size; i10++) {
            mY3jRArr[i10] = MY3jR.zDWsfFRp(this.njNibPNp.egsKh(i10));
        }
        return mY3jRArr;
    }

    public int size() {
        return this.njNibPNp.size();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public boolean zDWsfFRp(JmXmcSi jmXmcSi) {
        int size = this.njNibPNp.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (MY3jR.zDWsfFRp(this.njNibPNp.egsKh(i10)).ivfTYNl().mTWLV(jmXmcSi)) {
                return true;
            }
        }
        return false;
    }

    public AAnYcst(ItX6BnZf itX6BnZf) {
        this.njNibPNp = itX6BnZf;
    }

    public AAnYcst(MY3jR mY3jR) {
        this.njNibPNp = new Ctz0A(mY3jR);
    }

    public AAnYcst(MY3jR[] mY3jRArr) {
        this.njNibPNp = new Ctz0A(mY3jRArr);
    }
}
