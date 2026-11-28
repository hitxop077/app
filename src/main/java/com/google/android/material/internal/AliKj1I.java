package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AliKj1I implements ItX6BnZf {
    public final ViewOverlay eszJ2B0a;

    public AliKj1I(View view) {
        this.eszJ2B0a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.ItX6BnZf
    public void aXYSYCVY(Drawable drawable) {
        this.eszJ2B0a.add(drawable);
    }

    @Override // com.google.android.material.internal.ItX6BnZf
    public void eszJ2B0a(Drawable drawable) {
        this.eszJ2B0a.remove(drawable);
    }
}
