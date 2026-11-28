package p489q;

import Q.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XR9Xco implements AAnYcst {
    public static final Object eLbhX59K = new Object();
    public volatile AAnYcst aXYSYCVY;
    public volatile Object eszJ2B0a = eLbhX59K;

    public XR9Xco(AAnYcst aAnYcst) {
        this.aXYSYCVY = aAnYcst;
    }

    @Override // Q.AAnYcst
    public Object get() {
        Object obj;
        Object obj2 = this.eszJ2B0a;
        Object obj3 = eLbhX59K;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.eszJ2B0a;
                if (obj == obj3) {
                    obj = this.aXYSYCVY.get();
                    this.eszJ2B0a = obj;
                    this.aXYSYCVY = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
