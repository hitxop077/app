package net.one97.paytm.v2.features.scratchcard.v2;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 F2\u00020\u0001:\u0003GHIB)\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u0018J\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0015¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010'\u001a\u0004\u0018\u00010\u00002\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\fJ\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00100R\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00100R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010E\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00100¨\u0006J"}, d2 = {"Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onDetachedFromWindow", "()V", "fromValue", "toValue", "qLLw0g", "(II)V", "", "duration", "q1ORKN", "(J)Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "", "isRupee", "oyaOvpOs", "(Z)Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "Landroid/view/View;", SFConstants.VIEW, "rtsRj", "(Landroid/view/View;)Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "isCommaSeparated", "rJCQt16", "color", "uYRSwDm", "(I)Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "mTWLV", "background", "uTIfLNK0", "Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView$AAnYcst;", "countAnimationListener", "jAM6dcNA", "(Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView$AAnYcst;)Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView;", "n84TFkA9", "", "text", "Landroid/text/SpannableStringBuilder;", "yxejkub", "(Ljava/lang/String;)Landroid/text/SpannableStringBuilder;", "njNibPNp", "Z", "isAnimating", "Landroid/animation/ValueAnimator;", "vo5p9AUA", "Landroid/animation/ValueAnimator;", "counterAnimator", "gmzPK", "Lnet/one97/paytm/v2/features/scratchcard/v2/CounterAnimationTextView$AAnYcst;", "counterAnimationListener", "zYD7SXW6", "Landroid/view/View;", "counterLine", "xINpNt2d", "isRupeeFormat", "fdmP9GD", "vskcqLTQ", "I", "backgroundColorForEachCharacter", "pz7TsV", "charTextColor", "dNE3s", "setBackground", "i2VlO", "AAnYcst", "MY3jR", "RFQ3AA8", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CounterAnimationTextView extends AppCompatTextView {
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean setBackground;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isCommaSeparated;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AAnYcst counterAnimationListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isAnimating;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int charTextColor;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ValueAnimator counterAnimator;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int backgroundColorForEachCharacter;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isRupeeFormat;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public View counterLine;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(Object obj);

        void eszJ2B0a(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Animator.AnimatorListener {
        public LNd998w() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            CounterAnimationTextView.this.isAnimating = false;
            if (CounterAnimationTextView.this.counterAnimationListener == null) {
                return;
            }
            AAnYcst aAnYcst = CounterAnimationTextView.this.counterAnimationListener;
            Intrinsics.checkNotNull(aAnYcst);
            ValueAnimator valueAnimator = CounterAnimationTextView.this.counterAnimator;
            Intrinsics.checkNotNull(valueAnimator);
            aAnYcst.aXYSYCVY(valueAnimator.getAnimatedValue());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            CounterAnimationTextView.this.isAnimating = true;
            if (CounterAnimationTextView.this.counterAnimationListener == null) {
                return;
            }
            AAnYcst aAnYcst = CounterAnimationTextView.this.counterAnimationListener;
            Intrinsics.checkNotNull(aAnYcst);
            ValueAnimator valueAnimator = CounterAnimationTextView.this.counterAnimator;
            Intrinsics.checkNotNull(valueAnimator);
            aAnYcst.eszJ2B0a(valueAnimator.getAnimatedValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends ReplacementSpan {
        public final int gmzPK = 8;
        public int njNibPNp;
        public int vo5p9AUA;

        public RFQ3AA8() {
        }

        public final RFQ3AA8 aXYSYCVY(int i10) {
            this.njNibPNp = i10;
            return this;
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence text, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(paint, "paint");
            RectF rectF = new RectF(f10 == 0.0f ? f10 : f10 - 8.0f, i12, eszJ2B0a(paint, text, i10, i11) + f10, i14);
            paint.setColor(this.njNibPNp);
            int i15 = this.gmzPK;
            canvas.drawRoundRect(rectF, i15, i15, paint);
            paint.setColor(this.vo5p9AUA);
            canvas.drawText(text, i10, i11, f10, i13, paint);
        }

        public final RFQ3AA8 eLbhX59K(int i10) {
            this.vo5p9AUA = i10;
            return this;
        }

        public final float eszJ2B0a(Paint paint, CharSequence charSequence, int i10, int i11) {
            return paint.measureText(charSequence, i10, i11);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
            Intrinsics.checkNotNullParameter(paint, "paint");
            return MathKt.roundToInt(paint.measureText(charSequence, i10, i11));
        }
    }

    public CounterAnimationTextView(Context context) {
        this(context, null, 0, 6, null);
    }

    public static final void bsO5Vo(CounterAnimationTextView counterAnimationTextView, ValueAnimator animation) {
        String string;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (counterAnimationTextView.isCommaSeparated) {
            string = p682wc.LNd998w.eszJ2B0a(Double.parseDouble(animation.getAnimatedValue().toString()));
            Intrinsics.checkNotNull(string);
        } else {
            string = animation.getAnimatedValue().toString();
        }
        if (counterAnimationTextView.isRupeeFormat) {
            string = "₹" + string;
        }
        if (counterAnimationTextView.setBackground) {
            super.setText(counterAnimationTextView.yxejkub(string));
        } else {
            super.setText(string);
        }
    }

    public final CounterAnimationTextView jAM6dcNA(AAnYcst countAnimationListener) {
        Intrinsics.checkNotNullParameter(countAnimationListener, "countAnimationListener");
        this.counterAnimationListener = countAnimationListener;
        return this;
    }

    public final CounterAnimationTextView mTWLV(int color) {
        this.charTextColor = color;
        return this;
    }

    public final void n84TFkA9() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.counterAnimator = valueAnimator;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.v2.features.scratchcard.v2.MY3jR
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                CounterAnimationTextView.bsO5Vo(this.eszJ2B0a, valueAnimator2);
            }
        });
        ValueAnimator valueAnimator2 = this.counterAnimator;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.addListener(new LNd998w());
        ValueAnimator valueAnimator3 = this.counterAnimator;
        Intrinsics.checkNotNull(valueAnimator3);
        valueAnimator3.setDuration(1000L);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.counterAnimator;
        if (valueAnimator != null) {
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.cancel();
        }
    }

    public final CounterAnimationTextView oyaOvpOs(boolean isRupee) {
        this.isRupeeFormat = isRupee;
        return this;
    }

    public final CounterAnimationTextView q1ORKN(long duration) {
        ValueAnimator valueAnimator = this.counterAnimator;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setDuration(duration);
        return this;
    }

    public final void qLLw0g(int fromValue, int toValue) {
        if (this.isAnimating) {
            return;
        }
        ValueAnimator valueAnimator = this.counterAnimator;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setIntValues(fromValue, toValue);
        ValueAnimator valueAnimator2 = this.counterAnimator;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.start();
    }

    public final CounterAnimationTextView rJCQt16(boolean isCommaSeparated) {
        this.isCommaSeparated = isCommaSeparated;
        return this;
    }

    public final CounterAnimationTextView rtsRj(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.counterLine = view;
        return this;
    }

    public final CounterAnimationTextView uTIfLNK0(boolean background) {
        this.setBackground = background;
        return this;
    }

    public final CounterAnimationTextView uYRSwDm(int color) {
        this.backgroundColorForEachCharacter = color;
        return this;
    }

    public final SpannableStringBuilder yxejkub(String text) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = text.length();
        String str = "";
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = text.charAt(i10);
            spannableStringBuilder.append((CharSequence) str);
            if (str.length() == 0) {
                str = " ";
            }
            String str2 = " " + cCharAt + " ";
            if (text.length() != 1 || this.isRupeeFormat) {
                spannableStringBuilder.append((CharSequence) str2);
                spannableStringBuilder.setSpan(new RFQ3AA8().aXYSYCVY(this.backgroundColorForEachCharacter).eLbhX59K(this.charTextColor), spannableStringBuilder.length() - str2.length(), (spannableStringBuilder.length() - str2.length()) + str2.length(), 33);
                View view = this.counterLine;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                spannableStringBuilder.append((CharSequence) ("  " + str2));
                spannableStringBuilder.setSpan(new RFQ3AA8().aXYSYCVY(this.backgroundColorForEachCharacter).eLbhX59K(this.charTextColor), spannableStringBuilder.length() - str2.length(), (spannableStringBuilder.length() - str2.length()) + str2.length(), 33);
                View view2 = this.counterLine;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        }
        return spannableStringBuilder;
    }

    public CounterAnimationTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ CounterAnimationTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CounterAnimationTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNull(context);
        this.setBackground = true;
        n84TFkA9();
    }
}
