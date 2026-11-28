package arfdww15;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VX4rr implements B7egvu, AL02fFI {
    public static final Object eLbhX59K = new Object();
    public volatile Object aXYSYCVY = eLbhX59K;
    public volatile B7egvu eszJ2B0a;

    public VX4rr(B7egvu b7egvu) {
        this.eszJ2B0a = b7egvu;
    }

    public static B7egvu aXYSYCVY(B7egvu b7egvu) {
        b7egvu.getClass();
        return b7egvu instanceof VX4rr ? b7egvu : new VX4rr(b7egvu);
    }

    public static AL02fFI eszJ2B0a(B7egvu b7egvu) {
        return b7egvu instanceof AL02fFI ? (AL02fFI) b7egvu : new VX4rr(b7egvu);
    }

    @Override // arfdww15.B7egvu, arfdww15.AL02fFI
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
