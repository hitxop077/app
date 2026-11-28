package Je;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.VI3TfJlk;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: renamed from: Je.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0092AAnYcst extends ClickableSpan {
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ URLSpan njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public C0092AAnYcst(URLSpan uRLSpan, Context context, Function1 function1, String str) {
            this.njNibPNp = uRLSpan;
            this.vo5p9AUA = context;
            this.gmzPK = function1;
            this.zYD7SXW6 = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            try {
                URLSpan uRLSpan = this.njNibPNp;
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(uRLSpan != null ? uRLSpan.getURL() : null));
                Context context = this.vo5p9AUA;
                if (context != null) {
                    context.startActivity(intent);
                }
            } catch (Exception e10) {
                Context context2 = this.vo5p9AUA;
                if (context2 != null) {
                    String str = this.zYD7SXW6;
                    net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "Link Click " + str;
                    }
                    net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K, context2, message, "Binding", "LinkClicking", null, 16, null);
                }
            }
            this.gmzPK.invoke(this.zYD7SXW6);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            Context context = this.vo5p9AUA;
            if (context != null) {
                ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, VI3TfJlk.color_00b9f5));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;
        public final /* synthetic */ TextView eszJ2B0a;

        public MY3jR(TextView textView, String str, int i10) {
            this.eszJ2B0a = textView;
            this.aXYSYCVY = str;
            this.eLbhX59K = i10;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ZKBAd.eszJ2B0a(this.eszJ2B0a);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.setText(ZTkvew3.egsKh(ZKBAd.dUI84(this.aXYSYCVY)));
            this.eszJ2B0a.setTextColor(this.eLbhX59K);
            ZKBAd.osx7Pl0E(this.eszJ2B0a);
        }
    }

    public static final void eLbhX59K(TextView textView, String str, Context context, Function1 callback) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Spanned spannedFromHtml = Html.fromHtml(str);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        Iterator it2 = ArrayIteratorKt.iterator((URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class));
        while (it2.hasNext()) {
            eszJ2B0a.aXYSYCVY(spannableStringBuilder, (URLSpan) it2.next(), context, callback);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static final void eszJ2B0a(UpiCircularImageView upiCircularImageView, String str, String str2, TextView textView, Integer num) {
        Intrinsics.checkNotNullParameter(upiCircularImageView, "<this>");
        Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(str2 == null ? "" : str2);
        int iIntValue = ((Number) pairZDWsfFRp.component1()).intValue();
        int iIntValue2 = ((Number) pairZDWsfFRp.component2()).intValue();
        if (str2 == null || StringsKt.isBlank(str2) || textView == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            ZKBAd.eszJ2B0a(textView);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = upiCircularImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).bJd1xA("TPAP_MONEYTRANSFER", "/money-transfer-home"), str, null, 2, null).aB0u11(new ColorDrawable(iIntValue)).oZ7qYn().gbFHS2(upiCircularImageView, new MY3jR(textView, str2, iIntValue2));
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context2 = upiCircularImageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2).bJd1xA("TPAP_MONEYTRANSFER", "/money-transfer-home"), new ColorDrawable(iIntValue), null, 2, null).aB0u11(new ColorDrawable(iIntValue)).oZ7qYn(), upiCircularImageView, null, 2, null);
        textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(str2)));
        textView.setTextColor(iIntValue2);
        ZKBAd.osx7Pl0E(textView);
    }

    public final void aXYSYCVY(SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan, Context context, Function1 function1) {
        int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
        int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
        spannableStringBuilder.setSpan(new C0092AAnYcst(uRLSpan, context, function1, spannableStringBuilder.subSequence(spanStart, spanEnd).toString()), spanStart, spanEnd, spannableStringBuilder.getSpanFlags(uRLSpan));
        spannableStringBuilder.removeSpan(uRLSpan);
    }
}
