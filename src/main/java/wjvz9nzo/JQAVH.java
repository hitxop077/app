package wjvz9nzo;

import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class JQAVH {
    public Class aXYSYCVY;
    public Class eLbhX59K;
    public Class eszJ2B0a;

    public JQAVH() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return this.eszJ2B0a.equals(jqavh.eszJ2B0a) && this.aXYSYCVY.equals(jqavh.aXYSYCVY) && Bv3FS.ivfTYNl(this.eLbhX59K, jqavh.eLbhX59K);
    }

    public void eszJ2B0a(Class cls, Class cls2, Class cls3) {
        this.eszJ2B0a = cls;
        this.aXYSYCVY = cls2;
        this.eLbhX59K = cls3;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        Class cls = this.eLbhX59K;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public JQAVH(Class cls, Class cls2, Class cls3) {
        eszJ2B0a(cls, cls2, cls3);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.eszJ2B0a + lkIInf.dpPyj + this.aXYSYCVY + '}';
    }
}
