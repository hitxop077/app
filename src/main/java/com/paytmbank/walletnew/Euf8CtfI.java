package com.paytmbank.walletnew;

import android.graphics.PorterDuff;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Euf8CtfI {
    public static final Euf8CtfI eszJ2B0a = new Euf8CtfI();

    public static final void aXYSYCVY(ImageView imageView) {
        imageView.setColorFilter(imageView.getContext().getColor(GOEop.wallet_black_300), PorterDuff.Mode.SRC_IN);
    }

    public static final void zDWsfFRp(ImageView imageView) {
        imageView.setColorFilter(imageView.getContext().getColor(GOEop.icon_dark_medium_emphasis), PorterDuff.Mode.SRC_IN);
    }

    public final void eLbhX59K(final ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.post(new Runnable() { // from class: com.paytmbank.walletnew.LafXZkl4
            @Override // java.lang.Runnable
            public final void run() {
                Euf8CtfI.zDWsfFRp(imageView);
            }
        });
    }

    public final void eszJ2B0a(final ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.post(new Runnable() { // from class: com.paytmbank.walletnew.W6kfw9Mg
            @Override // java.lang.Runnable
            public final void run() {
                Euf8CtfI.aXYSYCVY(imageView);
            }
        });
    }
}
