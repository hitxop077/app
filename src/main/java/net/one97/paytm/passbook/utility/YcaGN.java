package net.one97.paytm.passbook.utility;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class YcaGN {
    public static final YcaGN eszJ2B0a = new YcaGN();

    public static final void eLbhX59K(ImageView imageView, int i10) {
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setColorFilter(UvR31Td.dUI84(context, i10), PorterDuff.Mode.SRC_IN);
    }

    public final void aXYSYCVY(final ImageView imageView, final int i10) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.post(new Runnable() { // from class: net.one97.paytm.passbook.utility.QLaNltKD
            @Override // java.lang.Runnable
            public final void run() {
                YcaGN.eLbhX59K(imageView, i10);
            }
        });
    }

    public final void zDWsfFRp(TextView textView, int i10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        for (Drawable drawable : textView.getCompoundDrawables()) {
            if (drawable != null) {
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawable.setColorFilter(new PorterDuffColorFilter(UvR31Td.dUI84(context, i10), PorterDuff.Mode.SRC_IN));
            }
        }
    }
}
