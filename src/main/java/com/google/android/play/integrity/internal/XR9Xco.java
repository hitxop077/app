package com.google.android.play.integrity.internal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco implements IMpOqqn {
    public static final Object eLbhX59K = new Object();
    public volatile Object aXYSYCVY = eLbhX59K;
    public volatile IMpOqqn eszJ2B0a;

    public XR9Xco(IMpOqqn iMpOqqn) {
        this.eszJ2B0a = iMpOqqn;
    }

    public static IMpOqqn eszJ2B0a(IMpOqqn iMpOqqn) {
        return iMpOqqn instanceof XR9Xco ? iMpOqqn : new XR9Xco(iMpOqqn);
    }

    @Override // com.google.android.play.integrity.internal.AliKj1I
    public final Object a() {
        Object obj = this.aXYSYCVY;
        return obj == eLbhX59K ? aXYSYCVY() : obj;
    }

    public final synchronized Object aXYSYCVY() {
        try {
            Object obj = this.aXYSYCVY;
            Object obj2 = eLbhX59K;
            if (obj != obj2) {
                return obj;
            }
            Object objA = this.eszJ2B0a.a();
            Object obj3 = this.aXYSYCVY;
            if (obj3 != obj2 && obj3 != objA) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
            }
            this.aXYSYCVY = objA;
            this.eszJ2B0a = null;
            return objA;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
