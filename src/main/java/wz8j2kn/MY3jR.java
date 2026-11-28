package wz8j2kn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements p134eb.MY3jR {
    public static final Object zDWsfFRp = new Object();
    public volatile p134eb.MY3jR aXYSYCVY;
    public volatile Object eLbhX59K = zDWsfFRp;

    public MY3jR(p134eb.MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static Object aXYSYCVY(Object obj, Object obj2) {
        if (obj == zDWsfFRp || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public static p134eb.MY3jR eszJ2B0a(p134eb.MY3jR mY3jR) {
        LNd998w.aXYSYCVY(mY3jR);
        return mY3jR instanceof MY3jR ? mY3jR : new MY3jR(mY3jR);
    }

    @Override // p134eb.MY3jR
    public Object get() {
        Object obj;
        Object obj2 = this.eLbhX59K;
        Object obj3 = zDWsfFRp;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.eLbhX59K;
                if (obj == obj3) {
                    obj = this.aXYSYCVY.get();
                    this.eLbhX59K = aXYSYCVY(this.eLbhX59K, obj);
                    this.aXYSYCVY = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
