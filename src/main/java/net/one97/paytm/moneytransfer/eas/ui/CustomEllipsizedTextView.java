package net.one97.paytm.moneytransfer.eas.ui;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.VI3TfJlk;
import net.one97.paytm.moneytransfer.eas.ui.CustomEllipsizedTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R*\u0010%\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010,\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R*\u00103\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/ui/CustomEllipsizedTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "qLLw0g", "()V", "", "availableWidth", "", "rjljd6i", "(Ljava/lang/String;I)Z", "", "maxWidth", "zPJpxWz", "(Ljava/lang/CharSequence;F)Ljava/lang/CharSequence;", "value", "njNibPNp", "Z", "isExpanded", "()Z", "setExpanded", "(Z)V", "vo5p9AUA", "getKeepExpanded", "setKeepExpanded", "keepExpanded", "gmzPK", "I", "getMoreTextColor", "()I", "setMoreTextColor", "(I)V", "moreTextColor", "zYD7SXW6", "Ljava/lang/CharSequence;", "originalText", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomEllipsizedTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int moreTextColor;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isExpanded;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean keepExpanded;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public CharSequence originalText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomEllipsizedTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void oZ7qYn(CustomEllipsizedTextView customEllipsizedTextView, View view) {
        customEllipsizedTextView.setKeepExpanded(true);
        customEllipsizedTextView.setExpanded(true);
        customEllipsizedTextView.qLLw0g();
    }

    public final boolean getKeepExpanded() {
        return this.keepExpanded;
    }

    public final int getMoreTextColor() {
        return this.moreTextColor;
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        if (w10 != oldw) {
            qLLw0g();
        }
    }

    public final void qLLw0g() {
        CharSequence charSequence = this.originalText;
        if (charSequence == null) {
            return;
        }
        if (StringsKt.isBlank(charSequence)) {
            super.setText(charSequence, TextView.BufferType.NORMAL);
            return;
        }
        if (this.isExpanded || this.keepExpanded) {
            setMaxLines(IntCompanionObject.MAX_VALUE);
            super.setText(charSequence, TextView.BufferType.NORMAL);
            return;
        }
        setMaxLines(1);
        int width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (width <= 0) {
            super.setText(charSequence, TextView.BufferType.NORMAL);
            return;
        }
        float fMeasureText = width - getPaint().measureText("...more");
        if (!rjljd6i(charSequence.toString(), width)) {
            super.setText(charSequence, TextView.BufferType.NORMAL);
            return;
        }
        CharSequence charSequenceZPJpxWz = zPJpxWz(charSequence, fMeasureText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceZPJpxWz);
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Object[] spans = spanned.getSpans(0, charSequenceZPJpxWz.length(), Object.class);
            Intrinsics.checkNotNull(spans);
            for (Object obj : spans) {
                spannableStringBuilder.setSpan(obj, spanned.getSpanStart(obj), RangesKt.coerceAtMost(spanned.getSpanEnd(obj), charSequenceZPJpxWz.length()), spanned.getSpanFlags(obj));
            }
        }
        spannableStringBuilder.append((CharSequence) "...more");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.moreTextColor), spannableStringBuilder.length() - 7, spannableStringBuilder.length(), 33);
        super.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }

    public final boolean rjljd6i(String text, int availableWidth) {
        if (availableWidth <= 0) {
            return false;
        }
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(text, 0, text.length(), getPaint(), availableWidth).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        return staticLayoutBuild.getLineCount() > 1;
    }

    public final void setExpanded(boolean z10) {
        this.isExpanded = z10;
        qLLw0g();
    }

    public final void setKeepExpanded(boolean z10) {
        this.keepExpanded = z10;
    }

    public final void setMoreTextColor(int i10) {
        this.moreTextColor = i10;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        if (text == null || StringsKt.isBlank(text)) {
            super.setText(text, type);
        } else {
            this.originalText = text;
            qLLw0g();
        }
    }

    public final CharSequence zPJpxWz(CharSequence text, float maxWidth) {
        int length = text.length();
        while (length > 0 && getPaint().measureText(text.subSequence(0, length).toString()) > maxWidth) {
            length--;
        }
        return text.subSequence(0, length);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomEllipsizedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomEllipsizedTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomEllipsizedTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.moreTextColor = context.getColor(VI3TfJlk.mt_grey_color);
        setClickable(true);
        setFocusable(true);
        setOnClickListener(new View.OnClickListener() { // from class: Ze.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomEllipsizedTextView.oZ7qYn(this.njNibPNp, view);
            }
        });
    }
}
