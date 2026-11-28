package com.paytmbank.walletnew.passbook.customview;

import Ac.HicDZW;
import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytmbank.walletnew.FoJ5l;
import com.paytmbank.walletnew.Sh1NeVwP;
import com.paytmbank.walletnew.passbook.customview.TrimmedTextView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00062\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/paytmbank/walletnew/passbook/customview/TrimmedTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "getCompoundPaddingRight", "()I", "Landroid/text/Layout;", "layout", "", "dUI84", "(Landroid/text/Layout;)F", "xTranslation", "Lkotlin/Function1;", "drawingAction", "rjljd6i", "(Landroid/graphics/Canvas;ILkotlin/jvm/functions/Function1;)V", "njNibPNp", "Ljava/lang/Integer;", "extraPaddingRight", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TrimmedTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Integer extraPaddingRight;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Sh1NeVwP.values().length];
            try {
                iArr[Sh1NeVwP.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Sh1NeVwP.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrimmedTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit oZ7qYn(TrimmedTextView trimmedTextView, Canvas it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        super.onDraw(it2);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(TrimmedTextView trimmedTextView, Canvas it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        super.onDraw(it2);
        return Unit.INSTANCE;
    }

    public final float dUI84(Layout layout) {
        IntRange intRangeUntil = RangesKt.until(0, layout.getLineCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            arrayList.add(Float.valueOf(layout.getLineWidth(((IntIterator) it2).nextInt())));
        }
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList);
        if (fMaxOrNull != null) {
            return fMaxOrNull.floatValue();
        }
        return 0.0f;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Integer num = this.extraPaddingRight;
        return num != null ? num.intValue() : super.getCompoundPaddingRight();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            if (getLayout() != null && getLayout().getLineCount() >= 2) {
                Layout layout = getLayout();
                Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
                Sh1NeVwP sh1NeVwPELbhX59K = FoJ5l.eLbhX59K(layout);
                if (sh1NeVwPELbhX59K == Sh1NeVwP.MIXED) {
                    super.onDraw(canvas);
                    return;
                }
                int width = getLayout().getWidth();
                Layout layout2 = getLayout();
                Intrinsics.checkNotNullExpressionValue(layout2, "getLayout(...)");
                int iCeil = (int) Math.ceil(dUI84(layout2));
                if (width == iCeil) {
                    super.onDraw(canvas);
                    return;
                }
                int i10 = MY3jR.eszJ2B0a[sh1NeVwPELbhX59K.ordinal()];
                if (i10 == 1) {
                    rjljd6i(canvas, (width - iCeil) * (-1), new Function1() { // from class: b9.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TrimmedTextView.oZ7qYn(this.njNibPNp, (Canvas) obj);
                        }
                    });
                    return;
                } else if (i10 != 2) {
                    super.onDraw(canvas);
                    return;
                } else {
                    rjljd6i(canvas, ((width - iCeil) * (-1)) / 2, new Function1() { // from class: b9.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TrimmedTextView.zPJpxWz(this.njNibPNp, (Canvas) obj);
                        }
                    });
                    return;
                }
            }
            super.onDraw(canvas);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            super.onDraw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayout() == null || getLayout().getLineCount() < 2) {
            return;
        }
        Layout layout = getLayout();
        Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
        setMeasuredDimension(getMeasuredWidth() - (getLayout().getWidth() - ((int) Math.ceil(dUI84(layout)))), getMeasuredHeight());
    }

    public final void rjljd6i(Canvas canvas, int xTranslation, Function1 drawingAction) {
        this.extraPaddingRight = Integer.valueOf(xTranslation);
        canvas.save();
        canvas.translate(xTranslation, 0.0f);
        drawingAction.invoke(canvas);
        this.extraPaddingRight = null;
        canvas.restore();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrimmedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TrimmedTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrimmedTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
