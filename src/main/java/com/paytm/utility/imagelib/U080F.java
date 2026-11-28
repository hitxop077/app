package com.paytm.utility.imagelib;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class U080F extends as0iydu.XbU7b {
    public final Function0 dNE3s;
    public boolean i2VlO;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(ImageView imageView, Function0 decreaseImageLoadCounter) {
        super(imageView);
        Intrinsics.checkNotNullParameter(decreaseImageLoadCounter, "decreaseImageLoadCounter");
        this.dNE3s = decreaseImageLoadCounter;
    }

    @Override // as0iydu.XbU7b, as0iydu.Lx1jI, as0iydu.MY3jR, as0iydu.JQAVH
    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        if (this.i2VlO) {
            return;
        }
        this.dNE3s.invoke();
    }

    @Override // as0iydu.XbU7b
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void oZ7qYn(Drawable drawable) {
        if (drawable != null) {
            ((ImageView) this.njNibPNp).setImageDrawable(drawable);
            this.i2VlO = true;
            this.dNE3s.invoke();
        }
    }
}
