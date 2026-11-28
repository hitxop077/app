package hw7y7j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 {
    public final MY3jR eszJ2B0a = new MY3jR();
    public final Map aXYSYCVY = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public List aXYSYCVY;
        public MY3jR eLbhX59K;
        public final Object eszJ2B0a;
        public MY3jR zDWsfFRp;

        public MY3jR() {
            this(null);
        }

        public Object aXYSYCVY() {
            int iELbhX59K = eLbhX59K();
            if (iELbhX59K > 0) {
                return this.aXYSYCVY.remove(iELbhX59K - 1);
            }
            return null;
        }

        public int eLbhX59K() {
            List list = this.aXYSYCVY;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public void eszJ2B0a(Object obj) {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new ArrayList();
            }
            this.aXYSYCVY.add(obj);
        }

        public MY3jR(Object obj) {
            this.zDWsfFRp = this;
            this.eLbhX59K = this;
            this.eszJ2B0a = obj;
        }
    }

    public static void dUI84(MY3jR mY3jR) {
        mY3jR.eLbhX59K.zDWsfFRp = mY3jR;
        mY3jR.zDWsfFRp.eLbhX59K = mY3jR;
    }

    public static void ivfTYNl(MY3jR mY3jR) {
        MY3jR mY3jR2 = mY3jR.zDWsfFRp;
        mY3jR2.eLbhX59K = mY3jR.eLbhX59K;
        mY3jR.eLbhX59K.zDWsfFRp = mY3jR2;
    }

    public final void aXYSYCVY(MY3jR mY3jR) {
        ivfTYNl(mY3jR);
        MY3jR mY3jR2 = this.eszJ2B0a;
        mY3jR.zDWsfFRp = mY3jR2;
        mY3jR.eLbhX59K = mY3jR2.eLbhX59K;
        dUI84(mY3jR);
    }

    public final void eLbhX59K(MY3jR mY3jR) {
        ivfTYNl(mY3jR);
        MY3jR mY3jR2 = this.eszJ2B0a;
        mY3jR.zDWsfFRp = mY3jR2.zDWsfFRp;
        mY3jR.eLbhX59K = mY3jR2;
        dUI84(mY3jR);
    }

    public Object eszJ2B0a(Bv3FS bv3FS) {
        MY3jR mY3jR = (MY3jR) this.aXYSYCVY.get(bv3FS);
        if (mY3jR == null) {
            mY3jR = new MY3jR(bv3FS);
            this.aXYSYCVY.put(bv3FS, mY3jR);
        } else {
            bv3FS.eszJ2B0a();
        }
        aXYSYCVY(mY3jR);
        return mY3jR.aXYSYCVY();
    }

    public Object osx7Pl0E() {
        for (MY3jR mY3jR = this.eszJ2B0a.zDWsfFRp; !mY3jR.equals(this.eszJ2B0a); mY3jR = mY3jR.zDWsfFRp) {
            Object objAXYSYCVY = mY3jR.aXYSYCVY();
            if (objAXYSYCVY != null) {
                return objAXYSYCVY;
            }
            ivfTYNl(mY3jR);
            this.aXYSYCVY.remove(mY3jR.eszJ2B0a);
            ((Bv3FS) mY3jR.eszJ2B0a).eszJ2B0a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        MY3jR mY3jR = this.eszJ2B0a.eLbhX59K;
        boolean z10 = false;
        while (!mY3jR.equals(this.eszJ2B0a)) {
            sb2.append('{');
            sb2.append(mY3jR.eszJ2B0a);
            sb2.append(':');
            sb2.append(mY3jR.eLbhX59K());
            sb2.append("}, ");
            mY3jR = mY3jR.eLbhX59K;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }

    public void zDWsfFRp(Bv3FS bv3FS, Object obj) {
        MY3jR mY3jR = (MY3jR) this.aXYSYCVY.get(bv3FS);
        if (mY3jR == null) {
            mY3jR = new MY3jR(bv3FS);
            eLbhX59K(mY3jR);
            this.aXYSYCVY.put(bv3FS, mY3jR);
        } else {
            bv3FS.eszJ2B0a();
        }
        mY3jR.eszJ2B0a(obj);
    }
}
