package X9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w implements JQAVH {
    public static final Object zDWsfFRp = new Object();
    public volatile JQAVH aXYSYCVY;
    public volatile Object eLbhX59K = zDWsfFRp;

    public LNd998w(JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static JQAVH aXYSYCVY(JQAVH jqavh) {
        HicDZW.aXYSYCVY(jqavh);
        return jqavh instanceof LNd998w ? jqavh : new LNd998w(jqavh);
    }

    public static p134eb.MY3jR eLbhX59K(p134eb.MY3jR mY3jR) {
        return aXYSYCVY(Lx1jI.eszJ2B0a(mY3jR));
    }

    private static Object zDWsfFRp(Object obj, Object obj2) {
        if (obj == zDWsfFRp || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public final synchronized Object eszJ2B0a() {
        Object obj;
        obj = this.eLbhX59K;
        if (obj == zDWsfFRp) {
            obj = this.aXYSYCVY.get();
            this.eLbhX59K = zDWsfFRp(this.eLbhX59K, obj);
            this.aXYSYCVY = null;
        }
        return obj;
    }

    @Override // p134eb.MY3jR
    public Object get() {
        Object obj = this.eLbhX59K;
        return obj == zDWsfFRp ? eszJ2B0a() : obj;
    }
}
