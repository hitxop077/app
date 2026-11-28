package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ {
    public final com.google.android.play.integrity.internal.AliKj1I aXYSYCVY;
    public final com.google.android.play.integrity.internal.AliKj1I eszJ2B0a;

    public RkdvoZ(com.google.android.play.integrity.internal.AliKj1I aliKj1I, com.google.android.play.integrity.internal.AliKj1I aliKj1I2) {
        this.eszJ2B0a = aliKj1I;
        this.aXYSYCVY = aliKj1I2;
    }

    public final LksRT6 eszJ2B0a(Activity activity, a4dh7ol.HicDZW hicDZW, com.google.android.play.integrity.internal.XbU7b xbU7b) {
        Context context = (Context) this.eszJ2B0a.a();
        context.getClass();
        AjKBk ajKBk = (AjKBk) this.aXYSYCVY.a();
        ajKBk.getClass();
        activity.getClass();
        xbU7b.getClass();
        return new LksRT6(context, ajKBk, activity, hicDZW, xbU7b);
    }
}
