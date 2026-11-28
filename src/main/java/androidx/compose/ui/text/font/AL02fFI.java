package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI {
    public static final AL02fFI eszJ2B0a = new AL02fFI();
    public static ThreadLocal aXYSYCVY = new ThreadLocal();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ fxz8mb.LNd998w $density;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(fxz8mb.LNd998w lNd998w) {
            super(1);
            this.$density = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            return invoke((ItX6BnZf) null);
        }

        public final CharSequence invoke(ItX6BnZf itX6BnZf) {
            return '\'' + itX6BnZf.aXYSYCVY() + "' " + itX6BnZf.eszJ2B0a(this.$density);
        }
    }

    public final String aXYSYCVY(GMtmhHQ gMtmhHQ, Context context) {
        return bz1me5.MY3jR.ivfTYNl(gMtmhHQ.eszJ2B0a(), null, null, null, 0, null, new MY3jR(fxz8mb.MY3jR.eszJ2B0a(context)), 31, null);
    }

    public final Typeface eszJ2B0a(Typeface typeface, GMtmhHQ gMtmhHQ, Context context) {
        if (typeface == null) {
            return null;
        }
        if (gMtmhHQ.eszJ2B0a().isEmpty()) {
            return typeface;
        }
        Paint paint = (Paint) aXYSYCVY.get();
        if (paint == null) {
            paint = new Paint();
            aXYSYCVY.set(paint);
        }
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(aXYSYCVY(gMtmhHQ, context));
        return paint.getTypeface();
    }
}
