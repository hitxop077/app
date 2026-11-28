package a9xhjro;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements W7Cnq5 {
    public static final Object eLbhX59K = new Object();
    public volatile Object aXYSYCVY = eLbhX59K;
    public volatile W7Cnq5 eszJ2B0a;

    public N1vNRFSd(W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
    }

    public static W7Cnq5 eszJ2B0a(W7Cnq5 w7Cnq5) {
        w7Cnq5.getClass();
        return w7Cnq5 instanceof N1vNRFSd ? w7Cnq5 : new N1vNRFSd(w7Cnq5);
    }

    @Override // a9xhjro.W7Cnq5
    public final Object zza() {
        Object objZza;
        Object obj = this.aXYSYCVY;
        Object obj2 = eLbhX59K;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.aXYSYCVY;
                if (objZza == obj2) {
                    objZza = this.eszJ2B0a.zza();
                    Object obj3 = this.aXYSYCVY;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.aXYSYCVY = objZza;
                    this.eszJ2B0a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objZza;
    }
}
