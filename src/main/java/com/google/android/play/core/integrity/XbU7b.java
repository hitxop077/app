package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements AliKj1I {
    public Context eszJ2B0a;

    public /* synthetic */ XbU7b(GU39Hcg gU39Hcg) {
    }

    @Override // com.google.android.play.core.integrity.AliKj1I
    public final W7Cnq5 b() {
        com.google.android.play.integrity.internal.RkdvoZ.eszJ2B0a(this.eszJ2B0a, Context.class);
        return new W7Cnq5(this.eszJ2B0a);
    }

    public final XbU7b eszJ2B0a(Context context) {
        context.getClass();
        this.eszJ2B0a = context;
        return this;
    }
}
