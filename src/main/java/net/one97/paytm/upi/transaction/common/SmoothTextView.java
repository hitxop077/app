package net.one97.paytm.upi.transaction.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.transaction.common.SmoothTextView;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001e\u001a\u00020\u0010*\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\t2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u00020\u0010*\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001cH\u0002¢\u0006\u0004\b \u0010!JA\u0010\"\u001a\u00020\u0010*\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/SmoothTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "Landroid/widget/TextView;", SFConstants.VIEW, "updateText", "oyaOvpOs", "(Landroid/widget/TextView;Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "Landroid/view/View;", "", "duration", "visibility", "Lkotlin/Function0;", SFMiYa.CASHBACK_SCREEN_COMPLETION, "rJCQt16", "(Landroid/view/View;JILkotlin/jvm/functions/Function0;)V", "yxejkub", "(Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "qLLw0g", "(Landroid/widget/TextView;Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;JLkotlin/jvm/functions/Function0;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmoothTextView extends AppCompatTextView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmoothTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void jAM6dcNA(SmoothTextView smoothTextView, View view, long j10, int i10, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = 300;
        }
        long j11 = j10;
        int i12 = (i11 & 2) != 0 ? 4 : i10;
        if ((i11 & 4) != 0) {
            function0 = null;
        }
        smoothTextView.rJCQt16(view, j11, i12, function0);
    }

    public static final void mTWLV(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static /* synthetic */ void q1ORKN(SmoothTextView smoothTextView, TextView textView, CharSequence charSequence, TextView.BufferType bufferType, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = 300;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            function0 = null;
        }
        smoothTextView.qLLw0g(textView, charSequence, bufferType, j11, function0);
    }

    public static final void rtsRj(View view, int i10, Function0 function0) {
        view.setVisibility(i10);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final Unit uTIfLNK0(SmoothTextView smoothTextView, CharSequence charSequence, TextView.BufferType bufferType, TextView textView, long j10, final Function0 function0) {
        super.setText(charSequence, bufferType);
        smoothTextView.yxejkub(textView, j10, new Function0() { // from class: so.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SmoothTextView.uYRSwDm(function0);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public final void oyaOvpOs(TextView view, CharSequence updateText, TextView.BufferType type) {
        if (updateText != null) {
            q1ORKN(this, view, updateText, type, 0L, null, 12, null);
        }
    }

    public final void qLLw0g(final TextView textView, final CharSequence charSequence, final TextView.BufferType bufferType, final long j10, final Function0 function0) {
        jAM6dcNA(this, textView, j10, 0, new Function0() { // from class: so.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SmoothTextView.uTIfLNK0(this.njNibPNp, charSequence, bufferType, textView, j10, function0);
            }
        }, 2, null);
    }

    public final void rJCQt16(final View view, long j10, final int i10, final Function0 function0) {
        view.animate().alpha(0.0f).setDuration(j10).withEndAction(new Runnable() { // from class: so.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                SmoothTextView.rtsRj(view, i10, function0);
            }
        });
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        CharSequence text2 = getText();
        if (text2 == null || text2.length() == 0 || getText().equals(text)) {
            super.setText(text, type);
        } else {
            oyaOvpOs(this, text, type);
        }
    }

    public final void yxejkub(View view, long j10, final Function0 function0) {
        view.setAlpha(0.0f);
        view.setVisibility(0);
        view.animate().alpha(1.0f).setDuration(j10).withEndAction(new Runnable() { // from class: so.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                SmoothTextView.mTWLV(function0);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmoothTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmoothTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
