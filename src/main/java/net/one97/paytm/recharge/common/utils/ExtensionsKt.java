package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ExtensionsKt {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView eszJ2B0a;

        public MY3jR(ImageView imageView) {
            this.eszJ2B0a = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (drawable != null) {
                ImageView imageView = this.eszJ2B0a;
                imageView.setImageDrawable(drawable);
                ExtensionsKt.qLLw0g(imageView);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ExtensionsKt.eszJ2B0a(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView eszJ2B0a;

        public N1vNRFSd(ImageView imageView) {
            this.eszJ2B0a = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ExtensionsKt.qLLw0g(this.eszJ2B0a);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ExtensionsKt.eszJ2B0a(this.eszJ2B0a);
        }
    }

    public static final String aXYSYCVY(String str, String str2) {
        if (str == null || StringsKt.isBlank(str)) {
            return str2 == null ? "" : str2;
        }
        return str;
    }

    public static final void dUI84(ImageView imageView, String url, int i10, int i11, int i12, z7.RFQ3AA8.MY3jR cornerType, B7.RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cornerType, "cornerType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).aB0u11(Integer.valueOf(i10)).gGesuy64(i11, i12, cornerType).gbFHS2(imageView, callback);
        } catch (Throwable unused) {
        }
    }

    public static final void eLbhX59K(ImageView imageView, String url) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).gbFHS2(null, new MY3jR(imageView));
        } catch (Throwable unused) {
        }
    }

    public static final void eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void ivfTYNl(ImageView imageView, String url, int i10, int i11) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i11)).qLLw0g(Integer.valueOf(i11)).gbFHS2(imageView, new RFQ3AA8(imageView));
        } catch (Throwable unused) {
        }
    }

    public static final void oZ7qYn(ImageView imageView, String url, int i10, int i11, z7.RFQ3AA8.MY3jR cornerType) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cornerType, "cornerType");
        try {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).gGesuy64(i10, i11, cornerType).gbFHS2(imageView, new N1vNRFSd(imageView));
        } catch (Throwable unused) {
        }
    }

    public static final void osx7Pl0E(ImageView imageView, String url, int i10, int i11, int i12, z7.RFQ3AA8.MY3jR cornerType) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cornerType, "cornerType");
        try {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).aB0u11(Integer.valueOf(i10)).gGesuy64(i11, i12, cornerType).gbFHS2(imageView, new LNd998w(imageView));
        } catch (Throwable unused) {
        }
    }

    public static final void qLLw0g(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final void rjljd6i(ImageView imageView, String url, B7.RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).gbFHS2(imageView, callback);
        } catch (Throwable unused) {
        }
    }

    public static final void zDWsfFRp(ImageView imageView, String url, int i10) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).aB0u11(Integer.valueOf(i10)).gbFHS2(imageView, new AAnYcst(imageView));
        } catch (Throwable unused) {
        }
    }

    public static final void zPJpxWz(final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        SpannableString spannableString = new SpannableString(textView.getText());
        Iterator it2 = ArrayIteratorKt.iterator(spannableString.getSpans(0, spannableString.length(), URLSpan.class));
        while (it2.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it2.next();
            final String url = uRLSpan.getURL();
            spannableString.setSpan(new URLSpan(url) { // from class: net.one97.paytm.recharge.common.utils.ExtensionsKt$removeLinksUnderline$1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds2) {
                    Intrinsics.checkNotNullParameter(ds2, "ds");
                    super.updateDrawState(ds2);
                    ds2.setUnderlineText(false);
                    ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), net.one97.paytm.recharge.JQAVH.color_00b9f5));
                }
            }, spannableString.getSpanStart(uRLSpan), spannableString.getSpanEnd(uRLSpan), 0);
        }
        textView.setText(spannableString);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView eszJ2B0a;

        public AAnYcst(ImageView imageView) {
            this.eszJ2B0a = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ExtensionsKt.qLLw0g(this.eszJ2B0a);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView eszJ2B0a;

        public LNd998w(ImageView imageView) {
            this.eszJ2B0a = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ExtensionsKt.qLLw0g(this.eszJ2B0a);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView eszJ2B0a;

        public RFQ3AA8(ImageView imageView) {
            this.eszJ2B0a = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ExtensionsKt.qLLw0g(this.eszJ2B0a);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }
}
