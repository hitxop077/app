package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements com.google.android.play.integrity.internal.H8UuVVi {
    public final com.google.android.play.integrity.internal.IMpOqqn aXYSYCVY;
    public final com.google.android.play.integrity.internal.IMpOqqn eszJ2B0a;

    public IMpOqqn(com.google.android.play.integrity.internal.IMpOqqn iMpOqqn, com.google.android.play.integrity.internal.IMpOqqn iMpOqqn2) {
        this.eszJ2B0a = iMpOqqn;
        this.aXYSYCVY = iMpOqqn2;
    }

    public static IMpOqqn aXYSYCVY(com.google.android.play.integrity.internal.IMpOqqn iMpOqqn, com.google.android.play.integrity.internal.IMpOqqn iMpOqqn2) {
        return new IMpOqqn(iMpOqqn, iMpOqqn2);
    }

    @Override // com.google.android.play.integrity.internal.AliKj1I
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public final RkdvoZ a() {
        return new RkdvoZ(this.eszJ2B0a, this.aXYSYCVY);
    }
}
