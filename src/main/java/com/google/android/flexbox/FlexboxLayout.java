package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FlexboxLayout extends ViewGroup implements MY3jR {
    public int[] bBHqyf;
    public RFQ3AA8 cOkM2;
    public int ca3iT;
    public int dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public int i2VlO;
    public int njNibPNp;
    public Drawable pz7TsV;
    public List sRtu3PUY;
    public int vo5p9AUA;
    public Drawable vskcqLTQ;
    public int xINpNt2d;
    public SparseIntArray xnFvJEz;
    public RFQ3AA8.AAnYcst ytgMq;
    public int zYD7SXW6;
    public int zigsCJW;

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    @Override // com.google.android.flexbox.MY3jR
    public void aXYSYCVY(View view, int i10, int i11, AAnYcst aAnYcst) {
        if (rtsRj(i10, i11)) {
            if (uYRSwDm()) {
                int i12 = aAnYcst.ivfTYNl;
                int i13 = this.ca3iT;
                aAnYcst.ivfTYNl = i12 + i13;
                aAnYcst.osx7Pl0E += i13;
                return;
            }
            int i14 = aAnYcst.ivfTYNl;
            int i15 = this.zigsCJW;
            aAnYcst.ivfTYNl = i14 + i15;
            aAnYcst.osx7Pl0E += i15;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.xnFvJEz == null) {
            this.xnFvJEz = new SparseIntArray(getChildCount());
        }
        this.bBHqyf = this.cOkM2.uYRSwDm(view, i10, layoutParams, this.xnFvJEz);
        super.addView(view, i10, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:63:0x0157  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x0185  */
    /* JADX WARN: Code duplicated, block: B:67:0x019f  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01de  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ef  */
    public final void bsO5Vo(boolean z10, int i10, int i11, int i12, int i13) {
        float measuredWidth;
        float f10;
        float f11;
        float fMax;
        int i14;
        int i15;
        View viewJAM6dcNA;
        boolean z11;
        int i16;
        int i17;
        float f12;
        float f13;
        int i18;
        float f14;
        int i19;
        View view;
        AAnYcst aAnYcst;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i20 = i12 - i10;
        int paddingBottom = (i13 - i11) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.sRtu3PUY.size();
        for (int i21 = 0; i21 < size; i21++) {
            AAnYcst aAnYcst2 = (AAnYcst) this.sRtu3PUY.get(i21);
            if (oyaOvpOs(i21)) {
                int i22 = this.zigsCJW;
                paddingBottom -= i22;
                paddingTop += i22;
            }
            int i23 = paddingBottom;
            int i24 = this.gmzPK;
            char c10 = 4;
            int i25 = 2;
            boolean z12 = true;
            if (i24 == 0) {
                measuredWidth = paddingLeft;
                f10 = i20 - paddingRight;
            } else if (i24 != 1) {
                if (i24 == 2) {
                    int i26 = aAnYcst2.ivfTYNl;
                    measuredWidth = paddingLeft + ((i20 - i26) / 2.0f);
                    f10 = (i20 - paddingRight) - ((i20 - i26) / 2.0f);
                } else if (i24 == 3) {
                    measuredWidth = paddingLeft;
                    int iELbhX59K = aAnYcst2.eLbhX59K();
                    f11 = (i20 - aAnYcst2.ivfTYNl) / (iELbhX59K != 1 ? iELbhX59K - 1 : 1.0f);
                    f10 = i20 - paddingRight;
                } else if (i24 == 4) {
                    int iELbhX59K2 = aAnYcst2.eLbhX59K();
                    float f15 = iELbhX59K2 != 0 ? (i20 - aAnYcst2.ivfTYNl) / iELbhX59K2 : 0.0f;
                    float f16 = f15 / 2.0f;
                    measuredWidth = paddingLeft + f16;
                    float f17 = (i20 - paddingRight) - f16;
                    f11 = f15;
                    f10 = f17;
                } else {
                    if (i24 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.gmzPK);
                    }
                    int iELbhX59K3 = aAnYcst2.eLbhX59K();
                    f11 = iELbhX59K3 != 0 ? (i20 - aAnYcst2.ivfTYNl) / (iELbhX59K3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f11;
                    f10 = (i20 - paddingRight) - f11;
                }
                fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < aAnYcst2.oZ7qYn) {
                    i15 = aAnYcst2.yxejkub + i14;
                    viewJAM6dcNA = jAM6dcNA(i15);
                    char c11 = c10;
                    if (viewJAM6dcNA != null) {
                        z11 = z12;
                        if (viewJAM6dcNA.getVisibility() == 8) {
                            z11 = z11;
                        } else {
                            LayoutParams layoutParams = (LayoutParams) viewJAM6dcNA.getLayoutParams();
                            f12 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                            f13 = f10 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                            if (rtsRj(i15, i14)) {
                                int i27 = this.ca3iT;
                                float f18 = i27;
                                f12 += f18;
                                f13 -= f18;
                                i18 = i27;
                            } else {
                                i18 = 0;
                            }
                            f14 = f13;
                            if (i14 == aAnYcst2.oZ7qYn - 1 || (this.i2VlO & 4) <= 0) {
                                i19 = 0;
                            } else {
                                i19 = this.ca3iT;
                            }
                            if (this.vo5p9AUA == i25) {
                                if (z10) {
                                    i17 = i25;
                                    view = viewJAM6dcNA;
                                    this.cOkM2.sVizei(view, aAnYcst2, Math.round(f14) - viewJAM6dcNA.getMeasuredWidth(), i23 - viewJAM6dcNA.getMeasuredHeight(), Math.round(f14), i23);
                                } else {
                                    i17 = i25;
                                    view = viewJAM6dcNA;
                                    this.cOkM2.sVizei(view, aAnYcst2, Math.round(f12), i23 - view.getMeasuredHeight(), Math.round(f12) + view.getMeasuredWidth(), i23);
                                }
                                i16 = i23;
                            } else {
                                i17 = i25;
                                i14 = i14;
                                i16 = i23;
                                view = viewJAM6dcNA;
                                z11 = z11;
                                if (z10) {
                                    this.cOkM2.sVizei(view, aAnYcst2, Math.round(f14) - view.getMeasuredWidth(), paddingTop, Math.round(f14), paddingTop + view.getMeasuredHeight());
                                } else {
                                    int i28 = paddingTop;
                                    this.cOkM2.sVizei(view, aAnYcst2, Math.round(f12), i28, view.getMeasuredWidth() + Math.round(f12), i28 + view.getMeasuredHeight());
                                    paddingTop = i28;
                                }
                            }
                            measuredWidth = f12 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                            float measuredWidth2 = f14 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                            if (z10) {
                                aAnYcst = aAnYcst2;
                                aAnYcst.zDWsfFRp(view, i19, 0, i18, 0);
                            } else {
                                aAnYcst = aAnYcst2;
                                aAnYcst.zDWsfFRp(view, i18, 0, i19, 0);
                            }
                            aAnYcst2 = aAnYcst;
                            f10 = measuredWidth2;
                        }
                        i14++;
                        c10 = c11;
                        z12 = z11;
                        i25 = i17;
                        i23 = i16;
                    } else {
                        z11 = z12;
                    }
                    i17 = i25;
                    i14 = i14;
                    i16 = i23;
                    i14++;
                    c10 = c11;
                    z12 = z11;
                    i25 = i17;
                    i23 = i16;
                }
                int i29 = aAnYcst2.dUI84;
                paddingTop += i29;
                paddingBottom = i23 - i29;
            } else {
                int i30 = aAnYcst2.ivfTYNl;
                f10 = i30 - paddingLeft;
                measuredWidth = (i20 - i30) + paddingRight;
            }
            f11 = 0.0f;
            fMax = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < aAnYcst2.oZ7qYn) {
                i15 = aAnYcst2.yxejkub + i14;
                viewJAM6dcNA = jAM6dcNA(i15);
                char c12 = c10;
                if (viewJAM6dcNA != null) {
                    z11 = z12;
                    if (viewJAM6dcNA.getVisibility() == 8) {
                        z11 = z11;
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) viewJAM6dcNA.getLayoutParams();
                        f12 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                        f13 = f10 - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        if (rtsRj(i15, i14)) {
                            int i210 = this.ca3iT;
                            float f19 = i210;
                            f12 += f19;
                            f13 -= f19;
                            i18 = i210;
                        } else {
                            i18 = 0;
                        }
                        f14 = f13;
                        if (i14 == aAnYcst2.oZ7qYn - 1) {
                            i19 = 0;
                        } else {
                            i19 = 0;
                        }
                        if (this.vo5p9AUA == i25) {
                            if (z10) {
                                i17 = i25;
                                view = viewJAM6dcNA;
                                this.cOkM2.sVizei(view, aAnYcst2, Math.round(f14) - viewJAM6dcNA.getMeasuredWidth(), i23 - viewJAM6dcNA.getMeasuredHeight(), Math.round(f14), i23);
                            } else {
                                i17 = i25;
                                view = viewJAM6dcNA;
                                this.cOkM2.sVizei(view, aAnYcst2, Math.round(f12), i23 - view.getMeasuredHeight(), Math.round(f12) + view.getMeasuredWidth(), i23);
                            }
                            i16 = i23;
                        } else {
                            i17 = i25;
                            i14 = i14;
                            i16 = i23;
                            view = viewJAM6dcNA;
                            z11 = z11;
                            if (z10) {
                                this.cOkM2.sVizei(view, aAnYcst2, Math.round(f14) - view.getMeasuredWidth(), paddingTop, Math.round(f14), paddingTop + view.getMeasuredHeight());
                            } else {
                                int i211 = paddingTop;
                                this.cOkM2.sVizei(view, aAnYcst2, Math.round(f12), i211, view.getMeasuredWidth() + Math.round(f12), i211 + view.getMeasuredHeight());
                                paddingTop = i211;
                            }
                        }
                        measuredWidth = f12 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        float measuredWidth3 = f14 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin);
                        if (z10) {
                            aAnYcst = aAnYcst2;
                            aAnYcst.zDWsfFRp(view, i19, 0, i18, 0);
                        } else {
                            aAnYcst = aAnYcst2;
                            aAnYcst.zDWsfFRp(view, i18, 0, i19, 0);
                        }
                        aAnYcst2 = aAnYcst;
                        f10 = measuredWidth3;
                    }
                    i14++;
                    c10 = c12;
                    z12 = z11;
                    i25 = i17;
                    i23 = i16;
                } else {
                    z11 = z12;
                }
                i17 = i25;
                i14 = i14;
                i16 = i23;
                i14++;
                c10 = c12;
                z12 = z11;
                i25 = i17;
                i23 = i16;
            }
            int i212 = aAnYcst2.dUI84;
            paddingTop += i212;
            paddingBottom = i23 - i212;
        }
    }

    public final void c1pvtY(int i10, int i11) {
        this.sRtu3PUY.clear();
        this.ytgMq.eszJ2B0a();
        this.cOkM2.eLbhX59K(this.ytgMq, i10, i11);
        this.sRtu3PUY = this.ytgMq.eszJ2B0a;
        this.cOkM2.mTWLV(i10, i11);
        if (this.zYD7SXW6 == 3) {
            for (AAnYcst aAnYcst : this.sRtu3PUY) {
                int iMax = Integer.MIN_VALUE;
                for (int i12 = 0; i12 < aAnYcst.oZ7qYn; i12++) {
                    View viewJAM6dcNA = jAM6dcNA(aAnYcst.yxejkub + i12);
                    if (viewJAM6dcNA != null && viewJAM6dcNA.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewJAM6dcNA.getLayoutParams();
                        iMax = this.vo5p9AUA != 2 ? Math.max(iMax, viewJAM6dcNA.getMeasuredHeight() + Math.max(aAnYcst.q1ORKN - viewJAM6dcNA.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewJAM6dcNA.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((aAnYcst.q1ORKN - viewJAM6dcNA.getMeasuredHeight()) + viewJAM6dcNA.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                aAnYcst.dUI84 = iMax;
            }
        }
        this.cOkM2.yxejkub(i10, i11, getPaddingTop() + getPaddingBottom());
        this.cOkM2.jNLC3lHE();
        mK94T(this.njNibPNp, i10, i11, this.ytgMq.aXYSYCVY);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.MY3jR
    public View dUI84(int i10) {
        return jAM6dcNA(i10);
    }

    public final void eImdmIyv(int i10, int i11) {
        this.sRtu3PUY.clear();
        this.ytgMq.eszJ2B0a();
        this.cOkM2.osx7Pl0E(this.ytgMq, i10, i11);
        this.sRtu3PUY = this.ytgMq.eszJ2B0a;
        this.cOkM2.mTWLV(i10, i11);
        this.cOkM2.yxejkub(i10, i11, getPaddingLeft() + getPaddingRight());
        this.cOkM2.jNLC3lHE();
        mK94T(this.njNibPNp, i10, i11, this.ytgMq.aXYSYCVY);
    }

    @Override // com.google.android.flexbox.MY3jR
    public View eLbhX59K(int i10) {
        return getChildAt(i10);
    }

    public final void eTQUrp() {
        if (this.vskcqLTQ == null && this.pz7TsV == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    public final boolean eszJ2B0a(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (((AAnYcst) this.sRtu3PUY.get(i11)).eLbhX59K() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getAlignContent() {
        return this.xINpNt2d;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getAlignItems() {
        return this.zYD7SXW6;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.vskcqLTQ;
    }

    public Drawable getDividerDrawableVertical() {
        return this.pz7TsV;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getFlexDirection() {
        return this.njNibPNp;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<AAnYcst> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.sRtu3PUY.size());
        for (AAnYcst aAnYcst : this.sRtu3PUY) {
            if (aAnYcst.eLbhX59K() != 0) {
                arrayList.add(aAnYcst);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.MY3jR
    public List<AAnYcst> getFlexLinesInternal() {
        return this.sRtu3PUY;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getFlexWrap() {
        return this.vo5p9AUA;
    }

    public int getJustifyContent() {
        return this.gmzPK;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getLargestMainSize() {
        Iterator it2 = this.sRtu3PUY.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it2.hasNext()) {
            iMax = Math.max(iMax, ((AAnYcst) it2.next()).ivfTYNl);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getMaxLine() {
        return this.fdmP9GD;
    }

    public int getShowDividerHorizontal() {
        return this.dNE3s;
    }

    public int getShowDividerVertical() {
        return this.i2VlO;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getSumOfCrossSize() {
        int size = this.sRtu3PUY.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AAnYcst aAnYcst = (AAnYcst) this.sRtu3PUY.get(i11);
            if (oyaOvpOs(i11)) {
                i10 += uYRSwDm() ? this.zigsCJW : this.ca3iT;
            }
            if (n84TFkA9(i11)) {
                i10 += uYRSwDm() ? this.zigsCJW : this.ca3iT;
            }
            i10 += aAnYcst.dUI84;
        }
        return i10;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int ivfTYNl(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    public View jAM6dcNA(int i10) {
        if (i10 < 0) {
            return null;
        }
        int[] iArr = this.bBHqyf;
        if (i10 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i10]);
    }

    public final void mK94T(int i10, int i11, int i12, int i13) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (i10 == 0 || i10 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i10);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i11, i13);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i13 = View.combineMeasuredStates(i13, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i12, i13);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i13 = View.combineMeasuredStates(i13, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    public final void mTWLV(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.pz7TsV;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, this.ca3iT + i10, i12 + i11);
        this.pz7TsV.draw(canvas);
    }

    public final boolean n84TFkA9(int i10) {
        if (i10 >= 0 && i10 < this.sRtu3PUY.size()) {
            for (int i11 = i10 + 1; i11 < this.sRtu3PUY.size(); i11++) {
                if (((AAnYcst) this.sRtu3PUY.get(i11)).eLbhX59K() > 0) {
                    return false;
                }
            }
            if (uYRSwDm()) {
                return (this.dNE3s & 4) != 0;
            }
            if ((this.i2VlO & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int oZ7qYn(View view, int i10, int i11) {
        int i12;
        int i13;
        if (uYRSwDm()) {
            i12 = rtsRj(i10, i11) ? this.ca3iT : 0;
            if ((this.i2VlO & 4) <= 0) {
                return i12;
            }
            i13 = this.ca3iT;
        } else {
            i12 = rtsRj(i10, i11) ? this.zigsCJW : 0;
            if ((this.dNE3s & 4) <= 0) {
                return i12;
            }
            i13 = this.zigsCJW;
        }
        return i12 + i13;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.pz7TsV == null && this.vskcqLTQ == null) {
            return;
        }
        if (this.dNE3s == 0 && this.i2VlO == 0) {
            return;
        }
        int iMK94T = B7egvu.mK94T(this);
        int i10 = this.njNibPNp;
        if (i10 == 0) {
            rjljd6i(canvas, iMK94T == 1, this.vo5p9AUA == 2);
            return;
        }
        if (i10 == 1) {
            rjljd6i(canvas, iMK94T != 1, this.vo5p9AUA == 2);
            return;
        }
        if (i10 == 2) {
            boolean z10 = iMK94T == 1;
            if (this.vo5p9AUA == 2) {
                z10 = !z10;
            }
            qLLw0g(canvas, z10, false);
            return;
        }
        if (i10 != 3) {
            return;
        }
        boolean z11 = iMK94T == 1;
        if (this.vo5p9AUA == 2) {
            z11 = !z11;
        }
        qLLw0g(canvas, z11, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        int iMK94T = B7egvu.mK94T(this);
        int i14 = this.njNibPNp;
        if (i14 == 0) {
            bsO5Vo(iMK94T == 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 1) {
            bsO5Vo(iMK94T != 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 2) {
            z11 = iMK94T == 1;
            if (this.vo5p9AUA == 2) {
                z11 = !z11;
            }
            sMxPLer(z11, false, i10, i11, i12, i13);
            return;
        }
        if (i14 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.njNibPNp);
        }
        z11 = iMK94T == 1;
        if (this.vo5p9AUA == 2) {
            z11 = !z11;
        }
        sMxPLer(z11, true, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.xnFvJEz == null) {
            this.xnFvJEz = new SparseIntArray(getChildCount());
        }
        if (this.cOkM2.aNB31q(this.xnFvJEz)) {
            this.bBHqyf = this.cOkM2.uTIfLNK0(this.xnFvJEz);
        }
        int i12 = this.njNibPNp;
        if (i12 == 0 || i12 == 1) {
            c1pvtY(i10, i11);
            return;
        }
        if (i12 == 2 || i12 == 3) {
            eImdmIyv(i10, i11);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.njNibPNp);
    }

    @Override // com.google.android.flexbox.MY3jR
    public int osx7Pl0E(View view) {
        return 0;
    }

    public final boolean oyaOvpOs(int i10) {
        if (i10 >= 0 && i10 < this.sRtu3PUY.size()) {
            if (eszJ2B0a(i10)) {
                if (uYRSwDm()) {
                    return (this.dNE3s & 1) != 0;
                }
                return (this.i2VlO & 1) != 0;
            }
            if (uYRSwDm()) {
                return (this.dNE3s & 2) != 0;
            }
            if ((this.i2VlO & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.flexbox.MY3jR
    public void q1ORKN(AAnYcst aAnYcst) {
        if (uYRSwDm()) {
            if ((this.i2VlO & 4) > 0) {
                int i10 = aAnYcst.ivfTYNl;
                int i11 = this.ca3iT;
                aAnYcst.ivfTYNl = i10 + i11;
                aAnYcst.osx7Pl0E += i11;
                return;
            }
            return;
        }
        if ((this.dNE3s & 4) > 0) {
            int i12 = aAnYcst.ivfTYNl;
            int i13 = this.zigsCJW;
            aAnYcst.ivfTYNl = i12 + i13;
            aAnYcst.osx7Pl0E += i13;
        }
    }

    public final void qLLw0g(Canvas canvas, boolean z10, boolean z11) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.sRtu3PUY.size();
        for (int i10 = 0; i10 < size; i10++) {
            AAnYcst aAnYcst = (AAnYcst) this.sRtu3PUY.get(i10);
            for (int i11 = 0; i11 < aAnYcst.oZ7qYn; i11++) {
                int i12 = aAnYcst.yxejkub + i11;
                View viewJAM6dcNA = jAM6dcNA(i12);
                if (viewJAM6dcNA != null && viewJAM6dcNA.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewJAM6dcNA.getLayoutParams();
                    if (rtsRj(i12, i11)) {
                        yxejkub(canvas, aAnYcst.eszJ2B0a, z11 ? viewJAM6dcNA.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewJAM6dcNA.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.zigsCJW, aAnYcst.dUI84);
                    }
                    if (i11 == aAnYcst.oZ7qYn - 1 && (this.dNE3s & 4) > 0) {
                        yxejkub(canvas, aAnYcst.eszJ2B0a, z11 ? (viewJAM6dcNA.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.zigsCJW : viewJAM6dcNA.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, aAnYcst.dUI84);
                    }
                }
            }
            if (oyaOvpOs(i10)) {
                mTWLV(canvas, z10 ? aAnYcst.eLbhX59K : aAnYcst.eszJ2B0a - this.ca3iT, paddingTop, iMax);
            }
            if (n84TFkA9(i10) && (this.i2VlO & 4) > 0) {
                mTWLV(canvas, z10 ? aAnYcst.eszJ2B0a - this.ca3iT : aAnYcst.eLbhX59K, paddingTop, iMax);
            }
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public final void rjljd6i(Canvas canvas, boolean z10, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.sRtu3PUY.size();
        for (int i10 = 0; i10 < size; i10++) {
            AAnYcst aAnYcst = (AAnYcst) this.sRtu3PUY.get(i10);
            for (int i11 = 0; i11 < aAnYcst.oZ7qYn; i11++) {
                int i12 = aAnYcst.yxejkub + i11;
                View viewJAM6dcNA = jAM6dcNA(i12);
                if (viewJAM6dcNA != null && viewJAM6dcNA.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewJAM6dcNA.getLayoutParams();
                    if (rtsRj(i12, i11)) {
                        mTWLV(canvas, z10 ? viewJAM6dcNA.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewJAM6dcNA.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.ca3iT, aAnYcst.aXYSYCVY, aAnYcst.dUI84);
                    }
                    if (i11 == aAnYcst.oZ7qYn - 1 && (this.i2VlO & 4) > 0) {
                        mTWLV(canvas, z10 ? (viewJAM6dcNA.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.ca3iT : viewJAM6dcNA.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, aAnYcst.aXYSYCVY, aAnYcst.dUI84);
                    }
                }
            }
            if (oyaOvpOs(i10)) {
                yxejkub(canvas, paddingLeft, z11 ? aAnYcst.zDWsfFRp : aAnYcst.aXYSYCVY - this.zigsCJW, iMax);
            }
            if (n84TFkA9(i10) && (this.dNE3s & 4) > 0) {
                yxejkub(canvas, paddingLeft, z11 ? aAnYcst.aXYSYCVY - this.zigsCJW : aAnYcst.zDWsfFRp, iMax);
            }
        }
    }

    public final boolean rtsRj(int i10, int i11) {
        if (zDWsfFRp(i10, i11)) {
            if (uYRSwDm()) {
                return (this.i2VlO & 1) != 0;
            }
            return (this.dNE3s & 1) != 0;
        }
        if (uYRSwDm()) {
            return (this.i2VlO & 2) != 0;
        }
        return (this.dNE3s & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:58:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x016c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0174  */
    /* JADX WARN: Code duplicated, block: B:65:0x0190  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01df  */
    public final void sMxPLer(boolean z10, boolean z11, int i10, int i11, int i12, int i13) {
        float measuredHeight;
        float f10;
        float f11;
        float fMax;
        int i14;
        int i15;
        int i16;
        View viewJAM6dcNA;
        char c10;
        int i17;
        int i18;
        float f12;
        float f13;
        int i19;
        float f14;
        int i20;
        AAnYcst aAnYcst;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i21 = i13 - i11;
        int i22 = (i12 - i10) - paddingRight;
        int size = this.sRtu3PUY.size();
        for (int i23 = 0; i23 < size; i23++) {
            AAnYcst aAnYcst2 = (AAnYcst) this.sRtu3PUY.get(i23);
            if (oyaOvpOs(i23)) {
                int i24 = this.ca3iT;
                paddingLeft += i24;
                i22 -= i24;
            }
            int i25 = i22;
            int i26 = this.gmzPK;
            char c11 = 4;
            int i27 = 1;
            if (i26 == 0) {
                measuredHeight = paddingTop;
                f10 = i21 - paddingBottom;
            } else if (i26 != 1) {
                if (i26 == 2) {
                    int i28 = aAnYcst2.ivfTYNl;
                    measuredHeight = paddingTop + ((i21 - i28) / 2.0f);
                    f10 = (i21 - paddingBottom) - ((i21 - i28) / 2.0f);
                } else if (i26 == 3) {
                    measuredHeight = paddingTop;
                    int iELbhX59K = aAnYcst2.eLbhX59K();
                    f11 = (i21 - aAnYcst2.ivfTYNl) / (iELbhX59K != 1 ? iELbhX59K - 1 : 1.0f);
                    f10 = i21 - paddingBottom;
                } else if (i26 == 4) {
                    int iELbhX59K2 = aAnYcst2.eLbhX59K();
                    f11 = iELbhX59K2 != 0 ? (i21 - aAnYcst2.ivfTYNl) / iELbhX59K2 : 0.0f;
                    float f15 = f11 / 2.0f;
                    measuredHeight = paddingTop + f15;
                    f10 = (i21 - paddingBottom) - f15;
                } else {
                    if (i26 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.gmzPK);
                    }
                    int iELbhX59K3 = aAnYcst2.eLbhX59K();
                    f11 = iELbhX59K3 != 0 ? (i21 - aAnYcst2.ivfTYNl) / (iELbhX59K3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f11;
                    f10 = (i21 - paddingBottom) - f11;
                }
                fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < aAnYcst2.oZ7qYn) {
                    i15 = aAnYcst2.yxejkub + i14;
                    i16 = i27;
                    viewJAM6dcNA = jAM6dcNA(i15);
                    if (viewJAM6dcNA != null) {
                        c10 = c11;
                        if (viewJAM6dcNA.getVisibility() == 8) {
                            LayoutParams layoutParams = (LayoutParams) viewJAM6dcNA.getLayoutParams();
                            f12 = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                            f13 = f10 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (rtsRj(i15, i14)) {
                                i19 = this.zigsCJW;
                                float f16 = i19;
                                f12 += f16;
                                f13 -= f16;
                            } else {
                                i19 = 0;
                            }
                            f14 = f13;
                            if (i14 == aAnYcst2.oZ7qYn - i16 || (this.dNE3s & 4) <= 0) {
                                i20 = 0;
                            } else {
                                i20 = this.zigsCJW;
                            }
                            if (z10) {
                                if (z11) {
                                    i18 = i14;
                                    this.cOkM2.m7KrVcu(viewJAM6dcNA, aAnYcst2, true, i25 - viewJAM6dcNA.getMeasuredWidth(), Math.round(f14) - viewJAM6dcNA.getMeasuredHeight(), i25, Math.round(f14));
                                } else {
                                    i18 = i14;
                                    this.cOkM2.m7KrVcu(viewJAM6dcNA, aAnYcst2, true, i25 - viewJAM6dcNA.getMeasuredWidth(), Math.round(f12), i25, Math.round(f12) + viewJAM6dcNA.getMeasuredHeight());
                                }
                                i17 = i25;
                            } else {
                                i18 = i14;
                                i16 = i16;
                                i17 = i25;
                                if (z11) {
                                    this.cOkM2.m7KrVcu(viewJAM6dcNA, aAnYcst2, false, paddingLeft, Math.round(f14) - viewJAM6dcNA.getMeasuredHeight(), paddingLeft + viewJAM6dcNA.getMeasuredWidth(), Math.round(f14));
                                } else {
                                    int i29 = paddingLeft;
                                    this.cOkM2.m7KrVcu(viewJAM6dcNA, aAnYcst2, false, i29, Math.round(f12), i29 + viewJAM6dcNA.getMeasuredWidth(), Math.round(f12) + viewJAM6dcNA.getMeasuredHeight());
                                    paddingLeft = i29;
                                }
                            }
                            measuredHeight = f12 + viewJAM6dcNA.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            float measuredHeight2 = f14 - ((viewJAM6dcNA.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                            if (z11) {
                                aAnYcst = aAnYcst2;
                                aAnYcst.zDWsfFRp(viewJAM6dcNA, 0, i20, 0, i19);
                            } else {
                                aAnYcst = aAnYcst2;
                                aAnYcst.zDWsfFRp(viewJAM6dcNA, 0, i19, 0, i20);
                            }
                            aAnYcst2 = aAnYcst;
                            f10 = measuredHeight2;
                        }
                        i14 = i18 + 1;
                        c11 = c10;
                        i27 = i16;
                        i25 = i17;
                    } else {
                        c10 = c11;
                    }
                    i18 = i14;
                    i16 = i16;
                    i17 = i25;
                    i14 = i18 + 1;
                    c11 = c10;
                    i27 = i16;
                    i25 = i17;
                }
                int i30 = aAnYcst2.dUI84;
                paddingLeft += i30;
                i22 = i25 - i30;
            } else {
                int i31 = aAnYcst2.ivfTYNl;
                f10 = i31 - paddingTop;
                measuredHeight = (i21 - i31) + paddingBottom;
            }
            f11 = 0.0f;
            fMax = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < aAnYcst2.oZ7qYn) {
                i15 = aAnYcst2.yxejkub + i14;
                i16 = i27;
                viewJAM6dcNA = jAM6dcNA(i15);
                if (viewJAM6dcNA != null) {
                    c10 = c11;
                    if (viewJAM6dcNA.getVisibility() == 8) {
                        LayoutParams layoutParams2 = (LayoutParams) viewJAM6dcNA.getLayoutParams();
                        f12 = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        f13 = f10 - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        if (rtsRj(i15, i14)) {
                            i19 = this.zigsCJW;
                            float f17 = i19;
                            f12 += f17;
                            f13 -= f17;
                        } else {
                            i19 = 0;
                        }
                        f14 = f13;
                        if (i14 == aAnYcst2.oZ7qYn - i16) {
                            i20 = 0;
                        } else {
                            i20 = 0;
                        }
                        if (z10) {
                            if (z11) {
                                i18 = i14;
                                this.cOkM2.m7KrVcu(viewJAM6dcNA, aAnYcst2, true, i25 - viewJAM6dcNA.getMeasuredWidth(), Math.round(f14) - viewJAM6dcNA.getMeasuredHeight(), i25, Math.round(f14));
                            } else {
                                i18 = i14;
                                this.cOkM2.m7KrVcu(viewJAM6dcNA, aAnYcst2, true, i25 - viewJAM6dcNA.getMeasuredWidth(), Math.round(f12), i25, Math.round(f12) + viewJAM6dcNA.getMeasuredHeight());
                            }
                            i17 = i25;
                        } else {
                            i18 = i14;
                            i16 = i16;
                            i17 = i25;
                            if (z11) {
                                this.cOkM2.m7KrVcu(viewJAM6dcNA, aAnYcst2, false, paddingLeft, Math.round(f14) - viewJAM6dcNA.getMeasuredHeight(), paddingLeft + viewJAM6dcNA.getMeasuredWidth(), Math.round(f14));
                            } else {
                                int i210 = paddingLeft;
                                this.cOkM2.m7KrVcu(viewJAM6dcNA, aAnYcst2, false, i210, Math.round(f12), i210 + viewJAM6dcNA.getMeasuredWidth(), Math.round(f12) + viewJAM6dcNA.getMeasuredHeight());
                                paddingLeft = i210;
                            }
                        }
                        measuredHeight = f12 + viewJAM6dcNA.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        float measuredHeight3 = f14 - ((viewJAM6dcNA.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin);
                        if (z11) {
                            aAnYcst = aAnYcst2;
                            aAnYcst.zDWsfFRp(viewJAM6dcNA, 0, i20, 0, i19);
                        } else {
                            aAnYcst = aAnYcst2;
                            aAnYcst.zDWsfFRp(viewJAM6dcNA, 0, i19, 0, i20);
                        }
                        aAnYcst2 = aAnYcst;
                        f10 = measuredHeight3;
                    }
                    i14 = i18 + 1;
                    c11 = c10;
                    i27 = i16;
                    i25 = i17;
                } else {
                    c10 = c11;
                }
                i18 = i14;
                i16 = i16;
                i17 = i25;
                i14 = i18 + 1;
                c11 = c10;
                i27 = i16;
                i25 = i17;
            }
            int i32 = aAnYcst2.dUI84;
            paddingLeft += i32;
            i22 = i25 - i32;
        }
    }

    public void setAlignContent(int i10) {
        if (this.xINpNt2d != i10) {
            this.xINpNt2d = i10;
            requestLayout();
        }
    }

    public void setAlignItems(int i10) {
        if (this.zYD7SXW6 != i10) {
            this.zYD7SXW6 = i10;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.vskcqLTQ) {
            return;
        }
        this.vskcqLTQ = drawable;
        if (drawable != null) {
            this.zigsCJW = drawable.getIntrinsicHeight();
        } else {
            this.zigsCJW = 0;
        }
        eTQUrp();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.pz7TsV) {
            return;
        }
        this.pz7TsV = drawable;
        if (drawable != null) {
            this.ca3iT = drawable.getIntrinsicWidth();
        } else {
            this.ca3iT = 0;
        }
        eTQUrp();
        requestLayout();
    }

    public void setFlexDirection(int i10) {
        if (this.njNibPNp != i10) {
            this.njNibPNp = i10;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.MY3jR
    public void setFlexLines(List<AAnYcst> list) {
        this.sRtu3PUY = list;
    }

    public void setFlexWrap(int i10) {
        if (this.vo5p9AUA != i10) {
            this.vo5p9AUA = i10;
            requestLayout();
        }
    }

    public void setJustifyContent(int i10) {
        if (this.gmzPK != i10) {
            this.gmzPK = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.fdmP9GD != i10) {
            this.fdmP9GD = i10;
            requestLayout();
        }
    }

    public void setShowDivider(int i10) {
        setShowDividerVertical(i10);
        setShowDividerHorizontal(i10);
    }

    public void setShowDividerHorizontal(int i10) {
        if (i10 != this.dNE3s) {
            this.dNE3s = i10;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i10) {
        if (i10 != this.i2VlO) {
            this.i2VlO = i10;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.MY3jR
    public boolean uYRSwDm() {
        int i10 = this.njNibPNp;
        return i10 == 0 || i10 == 1;
    }

    public final void yxejkub(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.vskcqLTQ;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, i12 + i10, this.zigsCJW + i11);
        this.vskcqLTQ.draw(canvas);
    }

    public final boolean zDWsfFRp(int i10, int i11) {
        for (int i12 = 1; i12 <= i11; i12++) {
            View viewJAM6dcNA = jAM6dcNA(i10 - i12);
            if (viewJAM6dcNA != null && viewJAM6dcNA.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int zPJpxWz(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.fdmP9GD = -1;
        this.cOkM2 = new RFQ3AA8(this);
        this.sRtu3PUY = new ArrayList();
        this.ytgMq = new RFQ3AA8.AAnYcst();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LNd998w.FlexboxLayout, i10, 0);
        this.njNibPNp = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_flexDirection, 0);
        this.vo5p9AUA = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_flexWrap, 0);
        this.gmzPK = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_justifyContent, 0);
        this.zYD7SXW6 = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_alignItems, 0);
        this.xINpNt2d = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_alignContent, 0);
        this.fdmP9GD = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(LNd998w.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(LNd998w.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(LNd998w.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i11 = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_showDivider, 0);
        if (i11 != 0) {
            this.i2VlO = i11;
            this.dNE3s = i11;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_showDividerVertical, 0);
        if (i12 != 0) {
            this.i2VlO = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_showDividerHorizontal, 0);
        if (i13 != 0) {
            this.dNE3s = i13;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new MY3jR();
        public int dNE3s;
        public int fdmP9GD;
        public float gmzPK;
        public boolean i2VlO;
        public int njNibPNp;
        public int pz7TsV;
        public float vo5p9AUA;
        public int vskcqLTQ;
        public float xINpNt2d;
        public int zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i10) {
                return new LayoutParams[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.njNibPNp = 1;
            this.vo5p9AUA = 0.0f;
            this.gmzPK = 1.0f;
            this.zYD7SXW6 = -1;
            this.xINpNt2d = -1.0f;
            this.fdmP9GD = -1;
            this.vskcqLTQ = -1;
            this.pz7TsV = 16777215;
            this.dNE3s = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LNd998w.FlexboxLayout_Layout);
            this.njNibPNp = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_Layout_layout_order, 1);
            this.vo5p9AUA = typedArrayObtainStyledAttributes.getFloat(LNd998w.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.gmzPK = typedArrayObtainStyledAttributes.getFloat(LNd998w.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.zYD7SXW6 = typedArrayObtainStyledAttributes.getInt(LNd998w.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.xINpNt2d = typedArrayObtainStyledAttributes.getFraction(LNd998w.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.fdmP9GD = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.FlexboxLayout_Layout_layout_minWidth, -1);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.FlexboxLayout_Layout_layout_minHeight, -1);
            this.pz7TsV = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.dNE3s = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.i2VlO = typedArrayObtainStyledAttributes.getBoolean(LNd998w.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.FlexItem
        public int dQccS3() {
            return this.pz7TsV;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int dSqtT() {
            return this.zYD7SXW6;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int e6rmnLZn() {
            return this.dNE3s;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int gbFHS2() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.njNibPNp;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean lRish() {
            return this.i2VlO;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int ouycaSm() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float owktvLvb() {
            return this.gmzPK;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int tV9jQB5() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int wZvYQ() {
            return this.fdmP9GD;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.njNibPNp);
            parcel.writeFloat(this.vo5p9AUA);
            parcel.writeFloat(this.gmzPK);
            parcel.writeInt(this.zYD7SXW6);
            parcel.writeFloat(this.xINpNt2d);
            parcel.writeInt(this.fdmP9GD);
            parcel.writeInt(this.vskcqLTQ);
            parcel.writeInt(this.pz7TsV);
            parcel.writeInt(this.dNE3s);
            parcel.writeByte(this.i2VlO ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        public float xaBTL6e() {
            return this.xINpNt2d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int xh7Miikf() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int yFlnvGrD() {
            return this.vskcqLTQ;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float zY0gbzI() {
            return this.vo5p9AUA;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void znIff(int i10) {
            this.vskcqLTQ = i10;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void zqwV0(int i10) {
            this.fdmP9GD = i10;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.njNibPNp = 1;
            this.vo5p9AUA = 0.0f;
            this.gmzPK = 1.0f;
            this.zYD7SXW6 = -1;
            this.xINpNt2d = -1.0f;
            this.fdmP9GD = -1;
            this.vskcqLTQ = -1;
            this.pz7TsV = 16777215;
            this.dNE3s = 16777215;
            this.njNibPNp = layoutParams.njNibPNp;
            this.vo5p9AUA = layoutParams.vo5p9AUA;
            this.gmzPK = layoutParams.gmzPK;
            this.zYD7SXW6 = layoutParams.zYD7SXW6;
            this.xINpNt2d = layoutParams.xINpNt2d;
            this.fdmP9GD = layoutParams.fdmP9GD;
            this.vskcqLTQ = layoutParams.vskcqLTQ;
            this.pz7TsV = layoutParams.pz7TsV;
            this.dNE3s = layoutParams.dNE3s;
            this.i2VlO = layoutParams.i2VlO;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.njNibPNp = 1;
            this.vo5p9AUA = 0.0f;
            this.gmzPK = 1.0f;
            this.zYD7SXW6 = -1;
            this.xINpNt2d = -1.0f;
            this.fdmP9GD = -1;
            this.vskcqLTQ = -1;
            this.pz7TsV = 16777215;
            this.dNE3s = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.njNibPNp = 1;
            this.vo5p9AUA = 0.0f;
            this.gmzPK = 1.0f;
            this.zYD7SXW6 = -1;
            this.xINpNt2d = -1.0f;
            this.fdmP9GD = -1;
            this.vskcqLTQ = -1;
            this.pz7TsV = 16777215;
            this.dNE3s = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.njNibPNp = 1;
            this.vo5p9AUA = 0.0f;
            this.gmzPK = 1.0f;
            this.zYD7SXW6 = -1;
            this.xINpNt2d = -1.0f;
            this.fdmP9GD = -1;
            this.vskcqLTQ = -1;
            this.pz7TsV = 16777215;
            this.dNE3s = 16777215;
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readFloat();
            this.gmzPK = parcel.readFloat();
            this.zYD7SXW6 = parcel.readInt();
            this.xINpNt2d = parcel.readFloat();
            this.fdmP9GD = parcel.readInt();
            this.vskcqLTQ = parcel.readInt();
            this.pz7TsV = parcel.readInt();
            this.dNE3s = parcel.readInt();
            this.i2VlO = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // com.google.android.flexbox.MY3jR
    public void uTIfLNK0(int i10, View view) {
    }
}
