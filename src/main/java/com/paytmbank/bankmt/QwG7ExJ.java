package com.paytmbank.bankmt;

import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class QwG7ExJ {
    public static void eszJ2B0a(ImageView imageView, int i10) {
        imageView.clearAnimation();
        imageView.animate().rotation(i10 == 0 ? 180.0f : 0.0f).setDuration(300L).start();
    }
}
