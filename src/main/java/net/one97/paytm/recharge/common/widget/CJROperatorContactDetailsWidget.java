package net.one97.paytm.recharge.common.widget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/recharge/common/widget/CJROperatorContactDetailsWidget;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/text/Spanned;", "getOperatorContactDetailsWithFormatting", "()Landroid/text/Spanned;", "", "operatorContactMessage", "", "setOperatorContactDetailsMessage", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "onLinkClicked", "setLinkClickListener", "(Lkotlin/jvm/functions/Function0;)V", "njNibPNp", "Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJROperatorContactDetailsWidget extends AppCompatTextView {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String operatorContactMessage;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ClickableSpan {
        public final /* synthetic */ URLSpan gmzPK;
        public final /* synthetic */ Function0 njNibPNp;
        public final /* synthetic */ CJROperatorContactDetailsWidget vo5p9AUA;

        public MY3jR(Function0 function0, CJROperatorContactDetailsWidget cJROperatorContactDetailsWidget, URLSpan uRLSpan) {
            this.njNibPNp = function0;
            this.vo5p9AUA = cJROperatorContactDetailsWidget;
            this.gmzPK = uRLSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            Function0 function0 = this.njNibPNp;
            if (function0 != null) {
                function0.invoke();
            }
            Context context = this.vo5p9AUA.getContext();
            if (context != null) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.gmzPK.getURL())));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJROperatorContactDetailsWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Spanned getOperatorContactDetailsWithFormatting() {
        String str = this.operatorContactMessage;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("operatorContactMessage");
            str = null;
        }
        Spanned spannedFromHtml = Html.fromHtml(str, 63);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    public final void setLinkClickListener(Function0<Unit> onLinkClicked) {
        CharSequence text = getText();
        if (text == null || text.length() == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(getText());
        Object[] spans = spannableStringBuilderValueOf.getSpans(0, spannableStringBuilderValueOf.length(), URLSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        for (Object obj : spans) {
            URLSpan uRLSpan = (URLSpan) obj;
            spannableStringBuilderValueOf.setSpan(new MY3jR(onLinkClicked, this, uRLSpan), spannableStringBuilderValueOf.getSpanStart(uRLSpan), spannableStringBuilderValueOf.getSpanEnd(uRLSpan), 17);
            spannableStringBuilderValueOf.removeSpan(uRLSpan);
        }
        setText(spannableStringBuilderValueOf);
        setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void setOperatorContactDetailsMessage(String operatorContactMessage) {
        if (operatorContactMessage == null) {
            return;
        }
        this.operatorContactMessage = operatorContactMessage;
        setMovementMethod(LinkMovementMethod.getInstance());
        setText(getOperatorContactDetailsWithFormatting());
    }
}
