package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZTkvew3 implements com.google.android.play.integrity.internal.H8UuVVi {
    public final com.google.android.play.integrity.internal.IMpOqqn aXYSYCVY;
    public final com.google.android.play.integrity.internal.IMpOqqn eLbhX59K;
    public final com.google.android.play.integrity.internal.IMpOqqn eszJ2B0a;

    public ZTkvew3(com.google.android.play.integrity.internal.IMpOqqn iMpOqqn, com.google.android.play.integrity.internal.IMpOqqn iMpOqqn2, com.google.android.play.integrity.internal.IMpOqqn iMpOqqn3, com.google.android.play.integrity.internal.IMpOqqn iMpOqqn4) {
        this.eszJ2B0a = iMpOqqn;
        this.aXYSYCVY = iMpOqqn2;
        this.eLbhX59K = iMpOqqn3;
    }

    public static ZTkvew3 eszJ2B0a(com.google.android.play.integrity.internal.IMpOqqn iMpOqqn, com.google.android.play.integrity.internal.IMpOqqn iMpOqqn2, com.google.android.play.integrity.internal.IMpOqqn iMpOqqn3, com.google.android.play.integrity.internal.IMpOqqn iMpOqqn4) {
        return new ZTkvew3(iMpOqqn, iMpOqqn2, iMpOqqn3, iMpOqqn4);
    }

    @Override // com.google.android.play.integrity.internal.AliKj1I
    public final /* bridge */ /* synthetic */ Object a() {
        return new Kuh1mAB7((Context) this.eszJ2B0a.a(), (com.google.android.play.integrity.internal.FsJiNjAN) this.aXYSYCVY.a(), ((IMpOqqn) this.eLbhX59K).a(), new BcXKTU());
    }
}
