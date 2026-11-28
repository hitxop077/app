package androidx.camera.core.impl;

import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class HicDZW extends D4KLUvX.MY3jR {
    public final Class aXYSYCVY;
    public final Object eLbhX59K;
    public final String eszJ2B0a;

    public HicDZW(String str, Class cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.eszJ2B0a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.aXYSYCVY = cls;
        this.eLbhX59K = obj;
    }

    @Override // androidx.camera.core.impl.D4KLUvX.MY3jR
    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof D4KLUvX.MY3jR) {
            D4KLUvX.MY3jR mY3jR = (D4KLUvX.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.eLbhX59K()) && this.aXYSYCVY.equals(mY3jR.ivfTYNl()) && ((obj2 = this.eLbhX59K) != null ? obj2.equals(mY3jR.zDWsfFRp()) : mY3jR.zDWsfFRp() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003;
        Object obj = this.eLbhX59K;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    @Override // androidx.camera.core.impl.D4KLUvX.MY3jR
    public Class ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.D4KLUvX.MY3jR
    public Object zDWsfFRp() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "Option{id=" + this.eszJ2B0a + lkIInf.Zkbar + this.aXYSYCVY + ", token=" + this.eLbhX59K + "}";
    }
}
