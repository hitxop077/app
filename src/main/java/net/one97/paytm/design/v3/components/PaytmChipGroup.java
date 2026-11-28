package net.one97.paytm.design.v3.components;

import Pc.W7Cnq5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.v3.components.PaytmChipGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%¨\u0006)"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmChipGroup;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onFinishInflate", "()V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/ViewGroup$LayoutParams;", "generateLayoutParams", "(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "p", "checkLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Z", "Lnet/one97/paytm/design/v3/components/PaytmChipView;", "njNibPNp", "Lnet/one97/paytm/design/v3/components/PaytmChipView;", "selectedChip", "vo5p9AUA", "I", "horizontalSpacing", "gmzPK", "verticalSpacing", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmChipGroup extends ViewGroup {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int verticalSpacing;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PaytmChipView selectedChip;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int horizontalSpacing;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmChipGroup(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void aXYSYCVY(View view, PaytmChipGroup paytmChipGroup, View view2) {
        if (Intrinsics.areEqual(view, paytmChipGroup.selectedChip)) {
            return;
        }
        PaytmChipView paytmChipView = paytmChipGroup.selectedChip;
        if (paytmChipView != null) {
            paytmChipView.setSelectedChip(false);
        }
        PaytmChipView paytmChipView2 = (PaytmChipView) view;
        paytmChipView2.setSelectedChip(true);
        paytmChipGroup.selectedChip = paytmChipView2;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams p10) {
        return p10 instanceof ViewGroup.MarginLayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new ViewGroup.MarginLayoutParams(getContext(), attrs);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            final View childAt = getChildAt(i10);
            if (childAt instanceof PaytmChipView) {
                ((PaytmChipView) childAt).setOnClickListener(new View.OnClickListener() { // from class: dd.BcXKTU
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaytmChipGroup.aXYSYCVY(childAt, this, view);
                    }
                });
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        int i10 = r10 - l10;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int iMax = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (paddingStart + measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + getPaddingEnd() > i10 && paddingStart > getPaddingStart()) {
                        paddingStart = getPaddingStart();
                        paddingTop += iMax + this.verticalSpacing;
                        iMax = 0;
                    }
                    int i12 = marginLayoutParams.leftMargin + paddingStart;
                    int i13 = marginLayoutParams.topMargin + paddingTop;
                    childAt.layout(i12, i13, i12 + measuredWidth, i13 + measuredHeight);
                    iMax = Math.max(iMax, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                    paddingStart += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + this.horizontalSpacing;
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMax;
        int i10;
        int iMax2;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int i11 = mode == 0 ? Integer.MAX_VALUE : size;
        int childCount = getChildCount();
        int iMin = paddingTop;
        int i12 = 0;
        int i13 = 0;
        int iMax3 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            int i15 = i12;
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                i10 = i15;
                measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    if (i13 + measuredWidth + getPaddingStart() + getPaddingEnd() <= i11 || i13 <= 0) {
                        iMax2 = i10;
                    } else {
                        iMin += iMax3 + this.verticalSpacing;
                        iMax2 = Math.max(i10, i13);
                        i13 = 0;
                        iMax3 = 0;
                    }
                    i13 += measuredWidth + this.horizontalSpacing;
                    iMax3 = Math.max(iMax3, measuredHeight);
                    i12 = iMax2;
                }
            } else {
                i10 = i15;
            }
            i12 = i10;
        }
        int i16 = i12;
        if (i13 > 0) {
            iMin += iMax3;
            iMax = Math.max(i16, i13);
        } else {
            iMax = i16;
        }
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(iMax + getPaddingStart() + getPaddingEnd(), size);
        } else if (mode != 1073741824) {
            size = iMax + getPaddingStart() + getPaddingEnd();
        }
        if (mode2 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, View.MeasureSpec.getSize(heightMeasureSpec));
        } else if (mode2 == 1073741824) {
            iMin = View.MeasureSpec.getSize(heightMeasureSpec);
        }
        setMeasuredDimension(size, iMin);
    }

    public /* synthetic */ PaytmChipGroup(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmChipGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.horizontalSpacing = W7Cnq5.zDWsfFRp(this, 8);
        this.verticalSpacing = W7Cnq5.zDWsfFRp(this, 4);
    }
}
