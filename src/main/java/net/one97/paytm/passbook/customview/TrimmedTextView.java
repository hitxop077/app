package net.one97.paytm.passbook.customview;

import Ac.HicDZW;
import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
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
import net.one97.paytm.passbook.customview.TrimmedTextView;
import p293jh.RFQ3AA8;
import p293jh.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lnet/one97/paytm/passbook/customview/TrimmedTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/text/Layout;", "layout", "", "getMaxLineWidth", "(Landroid/text/Layout;)F", "Landroid/graphics/Canvas;", "canvas", "xTranslation", "Lkotlin/Function1;", "", "drawingAction", "rjljd6i", "(Landroid/graphics/Canvas;ILkotlin/jvm/functions/Function1;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "onDraw", "(Landroid/graphics/Canvas;)V", "getCompoundPaddingRight", "()I", "njNibPNp", "Ljava/lang/Integer;", "extraPaddingRight", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TrimmedTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Integer extraPaddingRight;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.CENTER.ordinal()] = 2;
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

    private final float getMaxLineWidth(Layout layout) {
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

    public static final Unit qLLw0g(TrimmedTextView trimmedTextView, Canvas it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        super.onDraw(it2);
        return Unit.INSTANCE;
    }

    private final void rjljd6i(Canvas canvas, int xTranslation, Function1 drawingAction) {
        this.extraPaddingRight = Integer.valueOf(xTranslation);
        canvas.save();
        canvas.translate(xTranslation, 0.0f);
        drawingAction.invoke(canvas);
        this.extraPaddingRight = null;
        canvas.restore();
    }

    public static final Unit zPJpxWz(TrimmedTextView trimmedTextView, Canvas it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        super.onDraw(it2);
        return Unit.INSTANCE;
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
                RFQ3AA8 rfq3aa8AXYSYCVY = XbU7b.aXYSYCVY(layout);
                if (rfq3aa8AXYSYCVY == RFQ3AA8.MIXED) {
                    super.onDraw(canvas);
                    return;
                }
                int width = getLayout().getWidth();
                Layout layout2 = getLayout();
                Intrinsics.checkNotNullExpressionValue(layout2, "getLayout(...)");
                int iCeil = (int) Math.ceil(getMaxLineWidth(layout2));
                if (width == iCeil) {
                    super.onDraw(canvas);
                    return;
                }
                int i10 = MY3jR.eszJ2B0a[rfq3aa8AXYSYCVY.ordinal()];
                if (i10 == 1) {
                    rjljd6i(canvas, (width - iCeil) * (-1), new Function1() { // from class: jh.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TrimmedTextView.zPJpxWz(this.njNibPNp, (Canvas) obj);
                        }
                    });
                    return;
                } else if (i10 != 2) {
                    super.onDraw(canvas);
                    return;
                } else {
                    rjljd6i(canvas, ((width - iCeil) * (-1)) / 2, new Function1() { // from class: jh.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TrimmedTextView.qLLw0g(this.njNibPNp, (Canvas) obj);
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
        setMeasuredDimension(getMeasuredWidth() - (getLayout().getWidth() - ((int) Math.ceil(getMaxLineWidth(layout)))), getMeasuredHeight());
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
