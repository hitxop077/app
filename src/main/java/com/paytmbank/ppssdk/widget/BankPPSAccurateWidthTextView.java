package com.paytmbank.ppssdk.widget;

import M8.CkUmZ9;
import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytmbank.ppssdk.widget.BankPPSAccurateWidthTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/paytmbank/ppssdk/widget/BankPPSAccurateWidthTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getCompoundPaddingRight", "()I", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BankPPSAccurateWidthTextView extends AppCompatTextView {
    public Integer njNibPNp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSAccurateWidthTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit dUI84(BankPPSAccurateWidthTextView bankPPSAccurateWidthTextView, Canvas it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        super.onDraw(it2);
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(BankPPSAccurateWidthTextView bankPPSAccurateWidthTextView, Canvas it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        super.onDraw(it2);
        return Unit.INSTANCE;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Integer num = this.njNibPNp;
        return num != null ? num.intValue() : super.getCompoundPaddingRight();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        CkUmZ9 ckUmZ9;
        CkUmZ9 ckUmZ10;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getLayout() == null || getLayout().getLineCount() < 2) {
            super.onDraw(canvas);
            return;
        }
        Layout layout = getLayout();
        Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
        Intrinsics.checkNotNullParameter(layout, "<this>");
        if (layout.getLineCount() == 0) {
            ckUmZ9 = CkUmZ9.LEFT;
        } else {
            IntRange intRangeUntil = RangesKt.until(0, layout.getLineCount());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                int iNextInt = ((IntIterator) it2).nextInt();
                if (iNextInt < 0 || iNextInt >= layout.getLineCount()) {
                    ckUmZ10 = null;
                } else {
                    boolean z10 = layout.getParagraphDirection(iNextInt) == 1;
                    Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(iNextInt);
                    if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_RIGHT")) {
                        ckUmZ10 = CkUmZ9.RIGHT;
                    } else if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_LEFT")) {
                        ckUmZ10 = CkUmZ9.LEFT;
                    } else if (paragraphAlignment == Layout.Alignment.ALIGN_CENTER) {
                        ckUmZ10 = CkUmZ9.CENTER;
                    } else if (z10 && paragraphAlignment == Layout.Alignment.ALIGN_NORMAL) {
                        ckUmZ10 = CkUmZ9.LEFT;
                    } else {
                        ckUmZ10 = ((z10 && paragraphAlignment == Layout.Alignment.ALIGN_OPPOSITE) || paragraphAlignment == Layout.Alignment.ALIGN_NORMAL) ? CkUmZ9.RIGHT : CkUmZ9.LEFT;
                    }
                }
                if (ckUmZ10 != null) {
                    arrayList.add(ckUmZ10);
                }
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            if (listDistinct.size() > 1) {
                ckUmZ9 = CkUmZ9.MIXED;
            } else {
                ckUmZ9 = (CkUmZ9) CollectionsKt.firstOrNull(listDistinct);
                if (ckUmZ9 == null) {
                    ckUmZ9 = CkUmZ9.LEFT;
                }
            }
        }
        if (ckUmZ9 == CkUmZ9.MIXED) {
            super.onDraw(canvas);
            return;
        }
        int width = getLayout().getWidth();
        Layout layout2 = getLayout();
        Intrinsics.checkNotNullExpressionValue(layout2, "getLayout(...)");
        Intrinsics.checkNotNullParameter(layout2, "layout");
        IntRange intRangeUntil2 = RangesKt.until(0, layout2.getLineCount());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
        Iterator<Integer> it3 = intRangeUntil2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(Float.valueOf(layout2.getLineWidth(((IntIterator) it3).nextInt())));
        }
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList2);
        int iCeil = (int) Math.ceil(fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f);
        if (width == iCeil) {
            super.onDraw(canvas);
            return;
        }
        int iOrdinal = ckUmZ9.ordinal();
        if (iOrdinal == 1) {
            int i10 = ((width - iCeil) * (-1)) / 2;
            Function1 drawingAction = new Function1() { // from class: R8.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BankPPSAccurateWidthTextView.oZ7qYn(this.njNibPNp, (Canvas) obj);
                }
            };
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(drawingAction, "drawingAction");
            this.njNibPNp = Integer.valueOf(i10);
            canvas.save();
            canvas.translate(i10, 0.0f);
            drawingAction.invoke(canvas);
            this.njNibPNp = null;
            canvas.restore();
            return;
        }
        if (iOrdinal != 2) {
            super.onDraw(canvas);
            return;
        }
        int i11 = (width - iCeil) * (-1);
        Function1 drawingAction2 = new Function1() { // from class: R8.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BankPPSAccurateWidthTextView.dUI84(this.njNibPNp, (Canvas) obj);
            }
        };
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(drawingAction2, "drawingAction");
        this.njNibPNp = Integer.valueOf(i11);
        canvas.save();
        canvas.translate(i11, 0.0f);
        drawingAction2.invoke(canvas);
        this.njNibPNp = null;
        canvas.restore();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSAccurateWidthTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BankPPSAccurateWidthTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        float fFloatValue;
        super.onMeasure(i10, i11);
        if (getLayout() != null && getLayout().getLineCount() >= 2) {
            Layout layout = getLayout();
            Intrinsics.checkNotNullExpressionValue(layout, gVZkz.sjxLKJEx);
            Intrinsics.checkNotNullParameter(layout, "layout");
            IntRange intRangeUntil = RangesKt.until(0, layout.getLineCount());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                arrayList.add(Float.valueOf(layout.getLineWidth(((IntIterator) it2).nextInt())));
            }
            Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList);
            if (fMaxOrNull != null) {
                fFloatValue = fMaxOrNull.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            setMeasuredDimension(getMeasuredWidth() - (getLayout().getWidth() - ((int) Math.ceil(fFloatValue))), getMeasuredHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSAccurateWidthTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
