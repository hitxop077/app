package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VisibilityAwareImageButton extends ImageButton {
    public int njNibPNp;

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    public final void aXYSYCVY(int i10, boolean z10) {
        super.setVisibility(i10);
        if (z10) {
            this.njNibPNp = i10;
        }
    }

    public final int getUserSetVisibility() {
        return this.njNibPNp;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        aXYSYCVY(i10, true);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = getVisibility();
    }
}
