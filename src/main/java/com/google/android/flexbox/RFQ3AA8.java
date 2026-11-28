package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.view.XR9Xco;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 {
    public boolean[] aXYSYCVY;
    public int[] eLbhX59K;
    public final com.google.android.flexbox.MY3jR eszJ2B0a;
    public long[] ivfTYNl;
    public long[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public int aXYSYCVY;
        public List eszJ2B0a;

        public void eszJ2B0a() {
            this.eszJ2B0a = null;
            this.aXYSYCVY = 0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.flexbox.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0845RFQ3AA8 implements Comparable {
        public int njNibPNp;
        public int vo5p9AUA;

        public C0845RFQ3AA8() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0845RFQ3AA8 c0845rfq3aa8) {
            int i10 = this.vo5p9AUA;
            int i11 = c0845rfq3aa8.vo5p9AUA;
            return i10 != i11 ? i10 - i11 : this.njNibPNp - c0845rfq3aa8.njNibPNp;
        }

        public String toString() {
            return "Order{order=" + this.vo5p9AUA + ", index=" + this.njNibPNp + '}';
        }
    }

    public RFQ3AA8(com.google.android.flexbox.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public boolean aNB31q(SparseIntArray sparseIntArray) {
        int flexItemCount = this.eszJ2B0a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i10 = 0; i10 < flexItemCount; i10++) {
            View viewELbhX59K = this.eszJ2B0a.eLbhX59K(i10);
            if (viewELbhX59K != null && ((FlexItem) viewELbhX59K.getLayoutParams()).getOrder() != sparseIntArray.get(i10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void aXYSYCVY(AAnYcst aAnYcst, int i10, int i11, int i12, int i13, int i14, List list) {
        int i15;
        int i16;
        int i17;
        int i18;
        int iZPJpxWz;
        int i19;
        int i20;
        com.google.android.flexbox.AAnYcst aAnYcst2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26 = i10;
        boolean zUYRSwDm = this.eszJ2B0a.uYRSwDm();
        int mode = View.MeasureSpec.getMode(i26);
        int size = View.MeasureSpec.getSize(i26);
        List arrayList = list == null ? new ArrayList() : list;
        aAnYcst.eszJ2B0a = arrayList;
        boolean z10 = i14 == -1;
        int iF4bPf = f4bPf(zUYRSwDm);
        int iCeTXybVl = ceTXybVl(zUYRSwDm);
        int iD3penA = d3penA(zUYRSwDm);
        int iEgsKh = egsKh(zUYRSwDm);
        com.google.android.flexbox.AAnYcst aAnYcst3 = new com.google.android.flexbox.AAnYcst();
        int i27 = i13;
        aAnYcst3.yxejkub = i27;
        int i28 = iF4bPf + iCeTXybVl;
        aAnYcst3.ivfTYNl = i28;
        int flexItemCount = this.eszJ2B0a.getFlexItemCount();
        boolean z11 = z10;
        com.google.android.flexbox.AAnYcst aAnYcst4 = aAnYcst3;
        int i29 = Integer.MIN_VALUE;
        int i30 = 0;
        int iCombineMeasuredStates = 0;
        int i31 = 0;
        while (i27 < flexItemCount) {
            View viewDUI84 = this.eszJ2B0a.dUI84(i27);
            if (viewDUI84 == null) {
                if (ydGaB1bU(i27, flexItemCount, aAnYcst4)) {
                    eszJ2B0a(arrayList, aAnYcst4, i27, i30);
                }
                i16 = i28;
            } else {
                i16 = i28;
                if (viewDUI84.getVisibility() == 8) {
                    aAnYcst4.rjljd6i++;
                    aAnYcst4.oZ7qYn++;
                    if (ydGaB1bU(i27, flexItemCount, aAnYcst4)) {
                        eszJ2B0a(arrayList, aAnYcst4, i27, i30);
                    }
                } else {
                    if (viewDUI84 instanceof CompoundButton) {
                        bsO5Vo((CompoundButton) viewDUI84);
                    }
                    FlexItem flexItem = (FlexItem) viewDUI84.getLayoutParams();
                    int i32 = flexItemCount;
                    if (flexItem.dSqtT() == 4) {
                        aAnYcst4.uYRSwDm.add(Integer.valueOf(i27));
                    }
                    int iZ3luKc = z3luKc(flexItem, zUYRSwDm);
                    if (flexItem.xaBTL6e() != -1.0f && mode == 1073741824) {
                        iZ3luKc = Math.round(size * flexItem.xaBTL6e());
                    }
                    if (zUYRSwDm) {
                        iZPJpxWz = this.eszJ2B0a.zPJpxWz(i26, i16 + gA0EO(flexItem, true) + wtGiK9b(flexItem, true), iZ3luKc);
                        i17 = i30;
                        int iIvfTYNl = this.eszJ2B0a.ivfTYNl(i11, iD3penA + iEgsKh + jdF33N(flexItem, true) + nyeBEo(flexItem, true) + i30, fk0tr(flexItem, true));
                        viewDUI84.measure(iZPJpxWz, iIvfTYNl);
                        wZvYQ(i27, iZPJpxWz, iIvfTYNl, viewDUI84);
                        i18 = 0;
                    } else {
                        i17 = i30;
                        i18 = 0;
                        int iZPJpxWz2 = this.eszJ2B0a.zPJpxWz(i11, iD3penA + iEgsKh + jdF33N(flexItem, false) + nyeBEo(flexItem, false) + i17, fk0tr(flexItem, false));
                        int iIvfTYNl2 = this.eszJ2B0a.ivfTYNl(i26, i16 + gA0EO(flexItem, false) + wtGiK9b(flexItem, false), iZ3luKc);
                        viewDUI84.measure(iZPJpxWz2, iIvfTYNl2);
                        wZvYQ(i27, iZPJpxWz2, iIvfTYNl2, viewDUI84);
                        iZPJpxWz = iIvfTYNl2;
                    }
                    this.eszJ2B0a.uTIfLNK0(i27, viewDUI84);
                    rjljd6i(viewDUI84, i27);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewDUI84.getMeasuredState());
                    int i33 = i18;
                    i19 = i27;
                    int i34 = iZPJpxWz;
                    com.google.android.flexbox.AAnYcst aAnYcst5 = aAnYcst4;
                    int i35 = i31;
                    i20 = i17;
                    size = size;
                    if (fIz14cTt(viewDUI84, mode, size, aAnYcst4.ivfTYNl, sgXstV(viewDUI84, zUYRSwDm) + gA0EO(flexItem, zUYRSwDm) + wtGiK9b(flexItem, zUYRSwDm), flexItem, i19, i35, arrayList.size())) {
                        if (aAnYcst5.eLbhX59K() > 0) {
                            eszJ2B0a(arrayList, aAnYcst5, i19 > 0 ? i19 - 1 : i33, i20);
                            i25 = i20 + aAnYcst5.dUI84;
                        } else {
                            i25 = i20;
                        }
                        if (zUYRSwDm) {
                            if (flexItem.getHeight() == -1) {
                                com.google.android.flexbox.MY3jR mY3jR = this.eszJ2B0a;
                                viewDUI84.measure(i34, mY3jR.ivfTYNl(i11, mY3jR.getPaddingTop() + this.eszJ2B0a.getPaddingBottom() + flexItem.gbFHS2() + flexItem.tV9jQB5() + i25, flexItem.getHeight()));
                                rjljd6i(viewDUI84, i19);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            com.google.android.flexbox.MY3jR mY3jR2 = this.eszJ2B0a;
                            viewDUI84.measure(mY3jR2.zPJpxWz(i11, mY3jR2.getPaddingLeft() + this.eszJ2B0a.getPaddingRight() + flexItem.ouycaSm() + flexItem.xh7Miikf() + i25, flexItem.getWidth()), i34);
                            rjljd6i(viewDUI84, i19);
                        }
                        com.google.android.flexbox.AAnYcst aAnYcst6 = new com.google.android.flexbox.AAnYcst();
                        aAnYcst6.oZ7qYn = 1;
                        i21 = i16;
                        aAnYcst6.ivfTYNl = i21;
                        aAnYcst6.yxejkub = i19;
                        i20 = i25;
                        i23 = Integer.MIN_VALUE;
                        aAnYcst2 = aAnYcst6;
                        i22 = i33;
                    } else {
                        aAnYcst2 = aAnYcst5;
                        i21 = i16;
                        aAnYcst2.oZ7qYn++;
                        i22 = i35 + 1;
                        i23 = i29;
                    }
                    aAnYcst2.rJCQt16 = (aAnYcst2.rJCQt16 ? 1 : 0) | (flexItem.zY0gbzI() != 0.0f ? 1 : i33);
                    aAnYcst2.jAM6dcNA = (aAnYcst2.jAM6dcNA ? 1 : 0) | (flexItem.owktvLvb() != 0.0f ? 1 : i33);
                    int[] iArr = this.eLbhX59K;
                    if (iArr != null) {
                        iArr[i19] = arrayList.size();
                    }
                    aAnYcst2.ivfTYNl += sgXstV(viewDUI84, zUYRSwDm) + gA0EO(flexItem, zUYRSwDm) + wtGiK9b(flexItem, zUYRSwDm);
                    aAnYcst2.zPJpxWz += flexItem.zY0gbzI();
                    aAnYcst2.qLLw0g += flexItem.owktvLvb();
                    this.eszJ2B0a.aXYSYCVY(viewDUI84, i19, i22, aAnYcst2);
                    int iMax = Math.max(i23, myMyVU(viewDUI84, zUYRSwDm) + jdF33N(flexItem, zUYRSwDm) + nyeBEo(flexItem, zUYRSwDm) + this.eszJ2B0a.osx7Pl0E(viewDUI84));
                    aAnYcst2.dUI84 = Math.max(aAnYcst2.dUI84, iMax);
                    if (zUYRSwDm) {
                        if (this.eszJ2B0a.getFlexWrap() != 2) {
                            aAnYcst2.q1ORKN = Math.max(aAnYcst2.q1ORKN, viewDUI84.getBaseline() + flexItem.gbFHS2());
                        } else {
                            aAnYcst2.q1ORKN = Math.max(aAnYcst2.q1ORKN, (viewDUI84.getMeasuredHeight() - viewDUI84.getBaseline()) + flexItem.tV9jQB5());
                        }
                    }
                    i24 = i32;
                    if (ydGaB1bU(i19, i24, aAnYcst2)) {
                        eszJ2B0a(arrayList, aAnYcst2, i19, i20);
                        i20 += aAnYcst2.dUI84;
                    }
                    if (i14 != -1 && arrayList.size() > 0) {
                        if (((com.google.android.flexbox.AAnYcst) arrayList.get(arrayList.size() - 1)).mTWLV >= i14 && i19 >= i14 && !z11) {
                            i20 = -aAnYcst2.eszJ2B0a();
                            z11 = true;
                        }
                    }
                    if (i20 > i12 && z11) {
                        i15 = iCombineMeasuredStates;
                        aAnYcst.aXYSYCVY = i15;
                    } else {
                        i31 = i22;
                        i29 = iMax;
                    }
                }
                flexItemCount = i24;
                i27 = i19 + 1;
                i28 = i21;
                aAnYcst4 = aAnYcst2;
                i30 = i20;
                mode = mode;
                i26 = i10;
            }
            i19 = i27;
            mode = mode;
            i24 = flexItemCount;
            i20 = i30;
            i21 = i16;
            aAnYcst2 = aAnYcst4;
            flexItemCount = i24;
            i27 = i19 + 1;
            i28 = i21;
            aAnYcst4 = aAnYcst2;
            i30 = i20;
            mode = mode;
            i26 = i10;
        }
        i15 = iCombineMeasuredStates;
        aAnYcst.aXYSYCVY = i15;
    }

    public final void bsO5Vo(CompoundButton compoundButton) {
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int iWZvYQ = flexItem.wZvYQ();
        int iYFlnvGrD = flexItem.yFlnvGrD();
        Drawable drawableEszJ2B0a = androidx.core.widget.RFQ3AA8.eszJ2B0a(compoundButton);
        int minimumWidth = drawableEszJ2B0a == null ? 0 : drawableEszJ2B0a.getMinimumWidth();
        int minimumHeight = drawableEszJ2B0a != null ? drawableEszJ2B0a.getMinimumHeight() : 0;
        if (iWZvYQ == -1) {
            iWZvYQ = minimumWidth;
        }
        flexItem.zqwV0(iWZvYQ);
        if (iYFlnvGrD == -1) {
            iYFlnvGrD = minimumHeight;
        }
        flexItem.znIff(iYFlnvGrD);
    }

    public final void bzHsCEa(View view, int i10, int i11) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i10 - flexItem.gbFHS2()) - flexItem.tV9jQB5()) - this.eszJ2B0a.osx7Pl0E(view), flexItem.yFlnvGrD()), flexItem.e6rmnLZn());
        long[] jArr = this.ivfTYNl;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? eImdmIyv(jArr[i11]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        wZvYQ(i11, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.eszJ2B0a.uTIfLNK0(i11, view);
    }

    public int c1pvtY(long j10) {
        return (int) (j10 >> 32);
    }

    public final int ceTXybVl(boolean z10) {
        return z10 ? this.eszJ2B0a.getPaddingEnd() : this.eszJ2B0a.getPaddingBottom();
    }

    public final int d3penA(boolean z10) {
        return z10 ? this.eszJ2B0a.getPaddingTop() : this.eszJ2B0a.getPaddingStart();
    }

    public void dUI84(AAnYcst aAnYcst, int i10, int i11, int i12, int i13, List list) {
        aXYSYCVY(aAnYcst, i11, i10, i12, i13, -1, list);
    }

    public int eImdmIyv(long j10) {
        return (int) j10;
    }

    public void eLbhX59K(AAnYcst aAnYcst, int i10, int i11) {
        aXYSYCVY(aAnYcst, i10, i11, IntCompanionObject.MAX_VALUE, 0, -1, null);
    }

    public final int eTQUrp(int i10, FlexItem flexItem, int i11) {
        com.google.android.flexbox.MY3jR mY3jR = this.eszJ2B0a;
        int iZPJpxWz = mY3jR.zPJpxWz(i10, mY3jR.getPaddingLeft() + this.eszJ2B0a.getPaddingRight() + flexItem.ouycaSm() + flexItem.xh7Miikf() + i11, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iZPJpxWz);
        if (size > flexItem.dQccS3()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.dQccS3(), View.MeasureSpec.getMode(iZPJpxWz));
        }
        return size < flexItem.wZvYQ() ? View.MeasureSpec.makeMeasureSpec(flexItem.wZvYQ(), View.MeasureSpec.getMode(iZPJpxWz)) : iZPJpxWz;
    }

    public final int egsKh(boolean z10) {
        return z10 ? this.eszJ2B0a.getPaddingBottom() : this.eszJ2B0a.getPaddingEnd();
    }

    public final void eszJ2B0a(List list, com.google.android.flexbox.AAnYcst aAnYcst, int i10, int i11) {
        aAnYcst.uTIfLNK0 = i11;
        this.eszJ2B0a.q1ORKN(aAnYcst);
        aAnYcst.mTWLV = i10;
        list.add(aAnYcst);
    }

    public final int f4bPf(boolean z10) {
        return z10 ? this.eszJ2B0a.getPaddingStart() : this.eszJ2B0a.getPaddingTop();
    }

    public final boolean fIz14cTt(View view, int i10, int i11, int i12, int i13, FlexItem flexItem, int i14, int i15, int i16) {
        if (this.eszJ2B0a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.lRish()) {
            return true;
        }
        if (i10 == 0) {
            return false;
        }
        int maxLine = this.eszJ2B0a.getMaxLine();
        if (maxLine != -1 && maxLine <= i16 + 1) {
            return false;
        }
        int iOZ7qYn = this.eszJ2B0a.oZ7qYn(view, i14, i15);
        if (iOZ7qYn > 0) {
            i13 += iOZ7qYn;
        }
        return i11 < i12 + i13;
    }

    public final int fk0tr(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.getHeight() : flexItem.getWidth();
    }

    public final int gA0EO(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.ouycaSm() : flexItem.gbFHS2();
    }

    public final void gOqrBax(View view, int i10, int i11) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i10 - flexItem.ouycaSm()) - flexItem.xh7Miikf()) - this.eszJ2B0a.osx7Pl0E(view), flexItem.wZvYQ()), flexItem.dQccS3());
        long[] jArr = this.ivfTYNl;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? c1pvtY(jArr[i11]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        wZvYQ(i11, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.eszJ2B0a.uTIfLNK0(i11, view);
    }

    public final void hOK23P5(int i10, int i11, com.google.android.flexbox.AAnYcst aAnYcst, int i12, int i13, boolean z10) {
        float f10;
        float f11;
        int iMax;
        int iWZvYQ;
        int i14 = aAnYcst.ivfTYNl;
        float f12 = aAnYcst.qLLw0g;
        float f13 = 0.0f;
        if (f12 <= 0.0f || i12 > i14) {
            return;
        }
        float f14 = (i14 - i12) / f12;
        aAnYcst.ivfTYNl = i13 + aAnYcst.osx7Pl0E;
        if (!z10) {
            aAnYcst.dUI84 = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z11 = false;
        int i16 = 0;
        float f15 = 0.0f;
        while (i15 < aAnYcst.oZ7qYn) {
            int i17 = aAnYcst.yxejkub + i15;
            View viewDUI84 = this.eszJ2B0a.dUI84(i17);
            if (viewDUI84 == null || viewDUI84.getVisibility() == 8) {
                f10 = f13;
                f11 = f14;
            } else {
                FlexItem flexItem = (FlexItem) viewDUI84.getLayoutParams();
                int flexDirection = this.eszJ2B0a.getFlexDirection();
                f10 = f13;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewDUI84.getMeasuredWidth();
                    long[] jArr = this.ivfTYNl;
                    if (jArr != null) {
                        measuredWidth = eImdmIyv(jArr[i17]);
                    }
                    int measuredHeight = viewDUI84.getMeasuredHeight();
                    long[] jArr2 = this.ivfTYNl;
                    f11 = f14;
                    if (jArr2 != null) {
                        measuredHeight = c1pvtY(jArr2[i17]);
                    }
                    if (!this.aXYSYCVY[i17] && flexItem.owktvLvb() > f10) {
                        float fOwktvLvb = measuredWidth - (f11 * flexItem.owktvLvb());
                        if (i15 == aAnYcst.oZ7qYn - 1) {
                            fOwktvLvb += f15;
                            f15 = f10;
                        }
                        int iRound = Math.round(fOwktvLvb);
                        if (iRound < flexItem.wZvYQ()) {
                            iWZvYQ = flexItem.wZvYQ();
                            this.aXYSYCVY[i17] = true;
                            aAnYcst.qLLw0g -= flexItem.owktvLvb();
                            z11 = true;
                        } else {
                            f15 += fOwktvLvb - iRound;
                            double d10 = f15;
                            if (d10 > 1.0d) {
                                iWZvYQ = iRound + 1;
                                f15 -= 1.0f;
                            } else if (d10 < -1.0d) {
                                iWZvYQ = iRound - 1;
                                f15 += 1.0f;
                            } else {
                                iWZvYQ = iRound;
                            }
                        }
                        int iMK94T = mK94T(i11, flexItem, aAnYcst.uTIfLNK0);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iWZvYQ, 1073741824);
                        viewDUI84.measure(iMakeMeasureSpec, iMK94T);
                        int measuredWidth2 = viewDUI84.getMeasuredWidth();
                        int measuredHeight2 = viewDUI84.getMeasuredHeight();
                        wZvYQ(i17, iMakeMeasureSpec, iMK94T, viewDUI84);
                        this.eszJ2B0a.uTIfLNK0(i17, viewDUI84);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i16, measuredHeight + flexItem.gbFHS2() + flexItem.tV9jQB5() + this.eszJ2B0a.osx7Pl0E(viewDUI84));
                    aAnYcst.ivfTYNl += measuredWidth + flexItem.ouycaSm() + flexItem.xh7Miikf();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewDUI84.getMeasuredHeight();
                    long[] jArr3 = this.ivfTYNl;
                    if (jArr3 != null) {
                        measuredHeight3 = c1pvtY(jArr3[i17]);
                    }
                    int measuredWidth3 = viewDUI84.getMeasuredWidth();
                    long[] jArr4 = this.ivfTYNl;
                    if (jArr4 != null) {
                        measuredWidth3 = eImdmIyv(jArr4[i17]);
                    }
                    if (!this.aXYSYCVY[i17] && flexItem.owktvLvb() > f10) {
                        float fOwktvLvb2 = measuredHeight3 - (flexItem.owktvLvb() * f14);
                        if (i15 == aAnYcst.oZ7qYn - 1) {
                            fOwktvLvb2 += f15;
                            f15 = f10;
                        }
                        int iRound2 = Math.round(fOwktvLvb2);
                        if (iRound2 < flexItem.yFlnvGrD()) {
                            iRound2 = flexItem.yFlnvGrD();
                            this.aXYSYCVY[i17] = true;
                            aAnYcst.qLLw0g -= flexItem.owktvLvb();
                            z11 = true;
                        } else {
                            f15 += fOwktvLvb2 - iRound2;
                            double d11 = f15;
                            if (d11 > 1.0d) {
                                iRound2++;
                                f15 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                iRound2--;
                                f15 += 1.0f;
                            }
                        }
                        int iETQUrp = eTQUrp(i10, flexItem, aAnYcst.uTIfLNK0);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewDUI84.measure(iETQUrp, iMakeMeasureSpec2);
                        int measuredWidth4 = viewDUI84.getMeasuredWidth();
                        int measuredHeight4 = viewDUI84.getMeasuredHeight();
                        wZvYQ(i17, iETQUrp, iMakeMeasureSpec2, viewDUI84);
                        this.eszJ2B0a.uTIfLNK0(i17, viewDUI84);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i16, measuredWidth3 + flexItem.ouycaSm() + flexItem.xh7Miikf() + this.eszJ2B0a.osx7Pl0E(viewDUI84));
                    aAnYcst.ivfTYNl += measuredHeight3 + flexItem.gbFHS2() + flexItem.tV9jQB5();
                    f11 = f14;
                }
                aAnYcst.dUI84 = Math.max(aAnYcst.dUI84, iMax);
                i16 = iMax;
            }
            i15++;
            f14 = f11;
            f13 = f10;
        }
        if (!z11 || i14 == aAnYcst.ivfTYNl) {
            return;
        }
        hOK23P5(i10, i11, aAnYcst, i12, i13, true);
    }

    public void ivfTYNl(AAnYcst aAnYcst, int i10, int i11, int i12, int i13, List list) {
        aXYSYCVY(aAnYcst, i10, i11, i12, 0, i13, list);
    }

    public final void jAM6dcNA(int i10) {
        boolean[] zArr = this.aXYSYCVY;
        if (zArr == null) {
            this.aXYSYCVY = new boolean[Math.max(i10, 10)];
        } else if (zArr.length < i10) {
            this.aXYSYCVY = new boolean[Math.max(zArr.length * 2, i10)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public void jNLC3lHE() {
        kOOHmYh(0);
    }

    public final int jdF33N(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.gbFHS2() : flexItem.ouycaSm();
    }

    public void kOOHmYh(int i10) {
        View viewDUI84;
        if (i10 >= this.eszJ2B0a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.eszJ2B0a.getFlexDirection();
        if (this.eszJ2B0a.getAlignItems() != 4) {
            for (com.google.android.flexbox.AAnYcst aAnYcst : this.eszJ2B0a.getFlexLinesInternal()) {
                for (Integer num : aAnYcst.uYRSwDm) {
                    View viewDUI85 = this.eszJ2B0a.dUI84(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        bzHsCEa(viewDUI85, aAnYcst.dUI84, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        gOqrBax(viewDUI85, aAnYcst.dUI84, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.eLbhX59K;
        List flexLinesInternal = this.eszJ2B0a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i11 = iArr != null ? iArr[i10] : 0; i11 < size; i11++) {
            com.google.android.flexbox.AAnYcst aAnYcst2 = (com.google.android.flexbox.AAnYcst) flexLinesInternal.get(i11);
            int i12 = aAnYcst2.oZ7qYn;
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = aAnYcst2.yxejkub + i13;
                if (i13 < this.eszJ2B0a.getFlexItemCount() && (viewDUI84 = this.eszJ2B0a.dUI84(i14)) != null && viewDUI84.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewDUI84.getLayoutParams();
                    if (flexItem.dSqtT() == -1 || flexItem.dSqtT() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            bzHsCEa(viewDUI84, aAnYcst2.dUI84, i14);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            gOqrBax(viewDUI84, aAnYcst2.dUI84, i14);
                        }
                    }
                }
            }
        }
    }

    public void m7KrVcu(View view, com.google.android.flexbox.AAnYcst aAnYcst, boolean z10, int i10, int i11, int i12, int i13) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.eszJ2B0a.getAlignItems();
        if (flexItem.dSqtT() != -1) {
            alignItems = flexItem.dSqtT();
        }
        int i14 = aAnYcst.dUI84;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z10) {
                    view.layout((i10 - i14) + view.getMeasuredWidth() + flexItem.ouycaSm(), i11, (i12 - i14) + view.getMeasuredWidth() + flexItem.ouycaSm(), i13);
                    return;
                } else {
                    view.layout(((i10 + i14) - view.getMeasuredWidth()) - flexItem.xh7Miikf(), i11, ((i12 + i14) - view.getMeasuredWidth()) - flexItem.xh7Miikf(), i13);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i14 - view.getMeasuredWidth()) + XR9Xco.aXYSYCVY(marginLayoutParams)) - XR9Xco.eszJ2B0a(marginLayoutParams)) / 2;
                if (z10) {
                    view.layout(i10 - measuredWidth, i11, i12 - measuredWidth, i13);
                    return;
                } else {
                    view.layout(i10 + measuredWidth, i11, i12 + measuredWidth, i13);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z10) {
            view.layout(i10 - flexItem.xh7Miikf(), i11, i12 - flexItem.xh7Miikf(), i13);
        } else {
            view.layout(i10 + flexItem.ouycaSm(), i11, i12 + flexItem.ouycaSm(), i13);
        }
    }

    public final int mK94T(int i10, FlexItem flexItem, int i11) {
        com.google.android.flexbox.MY3jR mY3jR = this.eszJ2B0a;
        int iIvfTYNl = mY3jR.ivfTYNl(i10, mY3jR.getPaddingTop() + this.eszJ2B0a.getPaddingBottom() + flexItem.gbFHS2() + flexItem.tV9jQB5() + i11, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iIvfTYNl);
        if (size > flexItem.e6rmnLZn()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.e6rmnLZn(), View.MeasureSpec.getMode(iIvfTYNl));
        }
        return size < flexItem.yFlnvGrD() ? View.MeasureSpec.makeMeasureSpec(flexItem.yFlnvGrD(), View.MeasureSpec.getMode(iIvfTYNl)) : iIvfTYNl;
    }

    public void mTWLV(int i10, int i11) {
        rJCQt16(i10, i11, 0);
    }

    public final int myMyVU(View view, boolean z10) {
        return z10 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    public void n84TFkA9(int i10) {
        long[] jArr = this.ivfTYNl;
        if (jArr == null) {
            this.ivfTYNl = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.ivfTYNl = Arrays.copyOf(this.ivfTYNl, Math.max(jArr.length * 2, i10));
        }
    }

    public final int nyeBEo(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.tV9jQB5() : flexItem.xh7Miikf();
    }

    public void oZ7qYn(AAnYcst aAnYcst, int i10, int i11, int i12, int i13, List list) {
        aXYSYCVY(aAnYcst, i11, i10, i12, 0, i13, list);
    }

    public void osx7Pl0E(AAnYcst aAnYcst, int i10, int i11) {
        aXYSYCVY(aAnYcst, i11, i10, IntCompanionObject.MAX_VALUE, 0, -1, null);
    }

    public void oyaOvpOs(int i10) {
        long[] jArr = this.zDWsfFRp;
        if (jArr == null) {
            this.zDWsfFRp = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.zDWsfFRp = Arrays.copyOf(this.zDWsfFRp, Math.max(jArr.length * 2, i10));
        }
    }

    public final List q1ORKN(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            FlexItem flexItem = (FlexItem) this.eszJ2B0a.eLbhX59K(i11).getLayoutParams();
            C0845RFQ3AA8 c0845rfq3aa8 = new C0845RFQ3AA8();
            c0845rfq3aa8.vo5p9AUA = flexItem.getOrder();
            c0845rfq3aa8.njNibPNp = i11;
            arrayList.add(c0845rfq3aa8);
        }
        return arrayList;
    }

    public final List qLLw0g(List list, int i10, int i11) {
        int i12 = (i10 - i11) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.AAnYcst aAnYcst = new com.google.android.flexbox.AAnYcst();
        aAnYcst.dUI84 = i12;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            if (i13 == 0) {
                arrayList.add(aAnYcst);
            }
            arrayList.add((com.google.android.flexbox.AAnYcst) list.get(i13));
            if (i13 == list.size() - 1) {
                arrayList.add(aAnYcst);
            }
        }
        return arrayList;
    }

    public void rJCQt16(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i13;
        int i14;
        jAM6dcNA(this.eszJ2B0a.getFlexItemCount());
        if (i12 >= this.eszJ2B0a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.eszJ2B0a.getFlexDirection();
        int flexDirection2 = this.eszJ2B0a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = this.eszJ2B0a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.eszJ2B0a.getPaddingLeft();
            paddingRight = this.eszJ2B0a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode2 != 1073741824) {
                size = this.eszJ2B0a.getLargestMainSize();
            }
            paddingLeft = this.eszJ2B0a.getPaddingTop();
            paddingRight = this.eszJ2B0a.getPaddingBottom();
        }
        int i15 = paddingLeft + paddingRight;
        int i16 = size;
        int[] iArr = this.eLbhX59K;
        int i17 = iArr != null ? iArr[i12] : 0;
        List flexLinesInternal = this.eszJ2B0a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i17 < size2) {
            com.google.android.flexbox.AAnYcst aAnYcst = (com.google.android.flexbox.AAnYcst) flexLinesInternal.get(i17);
            int i18 = aAnYcst.ivfTYNl;
            if (i18 >= i16 || !aAnYcst.rJCQt16) {
                i13 = i10;
                i14 = i11;
                if (i18 > i16 && aAnYcst.jAM6dcNA) {
                    hOK23P5(i13, i14, aAnYcst, i16, i15, false);
                }
            } else {
                i13 = i10;
                i14 = i11;
                sMxPLer(i13, i14, aAnYcst, i16, i15, false);
            }
            i17++;
            i10 = i13;
            i11 = i14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public final void rjljd6i(View view, int i10) {
        boolean z10;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z11 = true;
        if (measuredWidth >= flexItem.wZvYQ()) {
            if (measuredWidth > flexItem.dQccS3()) {
                measuredWidth = flexItem.dQccS3();
            } else {
                z10 = false;
            }
            if (measuredHeight < flexItem.yFlnvGrD()) {
                measuredHeight = flexItem.yFlnvGrD();
            } else if (measuredHeight > flexItem.e6rmnLZn()) {
                measuredHeight = flexItem.e6rmnLZn();
            } else {
                z11 = z10;
            }
            if (z11) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                wZvYQ(i10, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.eszJ2B0a.uTIfLNK0(i10, view);
            }
        }
        measuredWidth = flexItem.wZvYQ();
        z10 = true;
        if (measuredHeight < flexItem.yFlnvGrD()) {
            measuredHeight = flexItem.yFlnvGrD();
        } else if (measuredHeight > flexItem.e6rmnLZn()) {
            measuredHeight = flexItem.e6rmnLZn();
        } else {
            z11 = z10;
        }
        if (z11) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            wZvYQ(i10, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.eszJ2B0a.uTIfLNK0(i10, view);
        }
    }

    public long rrOpSI(int i10, int i11) {
        return (((long) i10) & 4294967295L) | (((long) i11) << 32);
    }

    public void rtsRj(int i10) {
        int[] iArr = this.eLbhX59K;
        if (iArr == null) {
            this.eLbhX59K = new int[Math.max(i10, 10)];
        } else if (iArr.length < i10) {
            this.eLbhX59K = Arrays.copyOf(this.eLbhX59K, Math.max(iArr.length * 2, i10));
        }
    }

    public final void sMxPLer(int i10, int i11, com.google.android.flexbox.AAnYcst aAnYcst, int i12, int i13, boolean z10) {
        int i14;
        float f10;
        float f11;
        int iMax;
        double d10;
        double d11;
        float f12 = aAnYcst.zPJpxWz;
        float f13 = 0.0f;
        if (f12 <= 0.0f || i12 < (i14 = aAnYcst.ivfTYNl)) {
            return;
        }
        float f14 = (i12 - i14) / f12;
        aAnYcst.ivfTYNl = i13 + aAnYcst.osx7Pl0E;
        if (!z10) {
            aAnYcst.dUI84 = Integer.MIN_VALUE;
        }
        int i15 = 0;
        boolean z11 = false;
        int i16 = 0;
        float f15 = 0.0f;
        while (i15 < aAnYcst.oZ7qYn) {
            int i17 = aAnYcst.yxejkub + i15;
            View viewDUI84 = this.eszJ2B0a.dUI84(i17);
            if (viewDUI84 == null || viewDUI84.getVisibility() == 8) {
                f10 = f13;
                f11 = f14;
                z11 = z11;
            } else {
                FlexItem flexItem = (FlexItem) viewDUI84.getLayoutParams();
                int flexDirection = this.eszJ2B0a.getFlexDirection();
                f10 = f13;
                if (flexDirection == 0 || flexDirection == 1) {
                    f11 = f14;
                    boolean z12 = z11;
                    int measuredWidth = viewDUI84.getMeasuredWidth();
                    long[] jArr = this.ivfTYNl;
                    if (jArr != null) {
                        measuredWidth = eImdmIyv(jArr[i17]);
                    }
                    int measuredHeight = viewDUI84.getMeasuredHeight();
                    long[] jArr2 = this.ivfTYNl;
                    if (jArr2 != null) {
                        measuredHeight = c1pvtY(jArr2[i17]);
                    }
                    if (this.aXYSYCVY[i17] || flexItem.zY0gbzI() <= f10) {
                        z11 = z12;
                    } else {
                        float fZY0gbzI = measuredWidth + (flexItem.zY0gbzI() * f11);
                        if (i15 == aAnYcst.oZ7qYn - 1) {
                            fZY0gbzI += f15;
                            f15 = f10;
                        }
                        int iRound = Math.round(fZY0gbzI);
                        if (iRound > flexItem.dQccS3()) {
                            iRound = flexItem.dQccS3();
                            this.aXYSYCVY[i17] = true;
                            aAnYcst.zPJpxWz -= flexItem.zY0gbzI();
                            z11 = true;
                        } else {
                            f15 += fZY0gbzI - iRound;
                            double d12 = f15;
                            if (d12 > 1.0d) {
                                iRound++;
                                d10 = d12 - 1.0d;
                            } else {
                                if (d12 < -1.0d) {
                                    iRound--;
                                    d10 = d12 + 1.0d;
                                }
                                z11 = z12;
                            }
                            f15 = (float) d10;
                            z11 = z12;
                        }
                        int iMK94T = mK94T(i11, flexItem, aAnYcst.uTIfLNK0);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewDUI84.measure(iMakeMeasureSpec, iMK94T);
                        int measuredWidth2 = viewDUI84.getMeasuredWidth();
                        int measuredHeight2 = viewDUI84.getMeasuredHeight();
                        wZvYQ(i17, iMakeMeasureSpec, iMK94T, viewDUI84);
                        this.eszJ2B0a.uTIfLNK0(i17, viewDUI84);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i16, measuredHeight + flexItem.gbFHS2() + flexItem.tV9jQB5() + this.eszJ2B0a.osx7Pl0E(viewDUI84));
                    aAnYcst.ivfTYNl += measuredWidth + flexItem.ouycaSm() + flexItem.xh7Miikf();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewDUI84.getMeasuredHeight();
                    long[] jArr3 = this.ivfTYNl;
                    if (jArr3 != null) {
                        measuredHeight3 = c1pvtY(jArr3[i17]);
                    }
                    int measuredWidth3 = viewDUI84.getMeasuredWidth();
                    long[] jArr4 = this.ivfTYNl;
                    f11 = f14;
                    boolean z13 = z11;
                    if (jArr4 != null) {
                        measuredWidth3 = eImdmIyv(jArr4[i17]);
                    }
                    if (this.aXYSYCVY[i17] || flexItem.zY0gbzI() <= f10) {
                        z11 = z13;
                    } else {
                        float fZY0gbzI2 = measuredHeight3 + (flexItem.zY0gbzI() * f11);
                        if (i15 == aAnYcst.oZ7qYn - 1) {
                            fZY0gbzI2 += f15;
                            f15 = f10;
                        }
                        int iRound2 = Math.round(fZY0gbzI2);
                        if (iRound2 > flexItem.e6rmnLZn()) {
                            iRound2 = flexItem.e6rmnLZn();
                            this.aXYSYCVY[i17] = true;
                            aAnYcst.zPJpxWz -= flexItem.zY0gbzI();
                            z11 = true;
                        } else {
                            f15 += fZY0gbzI2 - iRound2;
                            double d13 = f15;
                            if (d13 > 1.0d) {
                                iRound2++;
                                d11 = d13 - 1.0d;
                            } else {
                                if (d13 < -1.0d) {
                                    iRound2--;
                                    d11 = d13 + 1.0d;
                                }
                                z11 = z13;
                            }
                            f15 = (float) d11;
                            z11 = z13;
                        }
                        int iETQUrp = eTQUrp(i10, flexItem, aAnYcst.uTIfLNK0);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewDUI84.measure(iETQUrp, iMakeMeasureSpec2);
                        int measuredWidth4 = viewDUI84.getMeasuredWidth();
                        int measuredHeight4 = viewDUI84.getMeasuredHeight();
                        wZvYQ(i17, iETQUrp, iMakeMeasureSpec2, viewDUI84);
                        this.eszJ2B0a.uTIfLNK0(i17, viewDUI84);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i16, measuredWidth3 + flexItem.ouycaSm() + flexItem.xh7Miikf() + this.eszJ2B0a.osx7Pl0E(viewDUI84));
                    aAnYcst.ivfTYNl += measuredHeight3 + flexItem.gbFHS2() + flexItem.tV9jQB5();
                }
                aAnYcst.dUI84 = Math.max(aAnYcst.dUI84, iMax);
                i16 = iMax;
            }
            i15++;
            f14 = f11;
            f13 = f10;
        }
        if (!z11 || i14 == aAnYcst.ivfTYNl) {
            return;
        }
        sMxPLer(i10, i11, aAnYcst, i12, i13, true);
    }

    public void sVizei(View view, com.google.android.flexbox.AAnYcst aAnYcst, int i10, int i11, int i12, int i13) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.eszJ2B0a.getAlignItems();
        if (flexItem.dSqtT() != -1) {
            alignItems = flexItem.dSqtT();
        }
        int i14 = aAnYcst.dUI84;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.eszJ2B0a.getFlexWrap() == 2) {
                    view.layout(i10, (i11 - i14) + view.getMeasuredHeight() + flexItem.gbFHS2(), i12, (i13 - i14) + view.getMeasuredHeight() + flexItem.gbFHS2());
                    return;
                } else {
                    int i15 = i11 + i14;
                    view.layout(i10, (i15 - view.getMeasuredHeight()) - flexItem.tV9jQB5(), i12, i15 - flexItem.tV9jQB5());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i14 - view.getMeasuredHeight()) + flexItem.gbFHS2()) - flexItem.tV9jQB5()) / 2;
                if (this.eszJ2B0a.getFlexWrap() != 2) {
                    int i16 = i11 + measuredHeight;
                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                    return;
                } else {
                    int i17 = i11 - measuredHeight;
                    view.layout(i10, i17, i12, view.getMeasuredHeight() + i17);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.eszJ2B0a.getFlexWrap() != 2) {
                    int iMax = Math.max(aAnYcst.q1ORKN - view.getBaseline(), flexItem.gbFHS2());
                    view.layout(i10, i11 + iMax, i12, i13 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((aAnYcst.q1ORKN - view.getMeasuredHeight()) + view.getBaseline(), flexItem.tV9jQB5());
                    view.layout(i10, i11 - iMax2, i12, i13 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.eszJ2B0a.getFlexWrap() != 2) {
            view.layout(i10, i11 + flexItem.gbFHS2(), i12, i13 + flexItem.gbFHS2());
        } else {
            view.layout(i10, i11 - flexItem.tV9jQB5(), i12, i13 - flexItem.tV9jQB5());
        }
    }

    public final int sgXstV(View view, boolean z10) {
        return z10 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    public int[] uTIfLNK0(SparseIntArray sparseIntArray) {
        int flexItemCount = this.eszJ2B0a.getFlexItemCount();
        return yiLiUsMh(flexItemCount, q1ORKN(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] uYRSwDm(View view, int i10, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.eszJ2B0a.getFlexItemCount();
        List listQ1ORKN = q1ORKN(flexItemCount);
        C0845RFQ3AA8 c0845rfq3aa8 = new C0845RFQ3AA8();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            c0845rfq3aa8.vo5p9AUA = 1;
        } else {
            c0845rfq3aa8.vo5p9AUA = ((FlexItem) layoutParams).getOrder();
        }
        if (i10 == -1 || i10 == flexItemCount || i10 >= this.eszJ2B0a.getFlexItemCount()) {
            c0845rfq3aa8.njNibPNp = flexItemCount;
        } else {
            c0845rfq3aa8.njNibPNp = i10;
            while (i10 < flexItemCount) {
                ((C0845RFQ3AA8) listQ1ORKN.get(i10)).njNibPNp++;
                i10++;
            }
        }
        listQ1ORKN.add(c0845rfq3aa8);
        return yiLiUsMh(flexItemCount + 1, listQ1ORKN, sparseIntArray);
    }

    public final void wZvYQ(int i10, int i11, int i12, View view) {
        long[] jArr = this.zDWsfFRp;
        if (jArr != null) {
            jArr[i10] = rrOpSI(i11, i12);
        }
        long[] jArr2 = this.ivfTYNl;
        if (jArr2 != null) {
            jArr2[i10] = rrOpSI(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final int wtGiK9b(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.xh7Miikf() : flexItem.tV9jQB5();
    }

    public final boolean ydGaB1bU(int i10, int i11, com.google.android.flexbox.AAnYcst aAnYcst) {
        return i10 == i11 - 1 && aAnYcst.eLbhX59K() != 0;
    }

    public final int[] yiLiUsMh(int i10, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        Iterator it2 = list.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            C0845RFQ3AA8 c0845rfq3aa8 = (C0845RFQ3AA8) it2.next();
            int i12 = c0845rfq3aa8.njNibPNp;
            iArr[i11] = i12;
            sparseIntArray.append(i12, c0845rfq3aa8.vo5p9AUA);
            i11++;
        }
        return iArr;
    }

    public void yxejkub(int i10, int i11, int i12) {
        int mode;
        int size;
        int flexDirection = this.eszJ2B0a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
        }
        List<com.google.android.flexbox.AAnYcst> flexLinesInternal = this.eszJ2B0a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.eszJ2B0a.getSumOfCrossSize() + i12;
            int i13 = 0;
            if (flexLinesInternal.size() == 1) {
                ((com.google.android.flexbox.AAnYcst) flexLinesInternal.get(0)).dUI84 = size - i12;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.eszJ2B0a.getAlignContent();
                if (alignContent == 1) {
                    int i14 = size - sumOfCrossSize;
                    com.google.android.flexbox.AAnYcst aAnYcst = new com.google.android.flexbox.AAnYcst();
                    aAnYcst.dUI84 = i14;
                    flexLinesInternal.add(0, aAnYcst);
                    return;
                }
                if (alignContent == 2) {
                    this.eszJ2B0a.setFlexLines(qLLw0g(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f10 = 0.0f;
                    while (i13 < size4) {
                        arrayList.add((com.google.android.flexbox.AAnYcst) flexLinesInternal.get(i13));
                        if (i13 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.AAnYcst aAnYcst2 = new com.google.android.flexbox.AAnYcst();
                            if (i13 == flexLinesInternal.size() - 2) {
                                aAnYcst2.dUI84 = Math.round(f10 + size3);
                                f10 = 0.0f;
                            } else {
                                aAnYcst2.dUI84 = Math.round(size3);
                            }
                            int i15 = aAnYcst2.dUI84;
                            f10 += size3 - i15;
                            if (f10 > 1.0f) {
                                aAnYcst2.dUI84 = i15 + 1;
                                f10 -= 1.0f;
                            } else if (f10 < -1.0f) {
                                aAnYcst2.dUI84 = i15 - 1;
                                f10 += 1.0f;
                            }
                            arrayList.add(aAnYcst2);
                        }
                        i13++;
                    }
                    this.eszJ2B0a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.eszJ2B0a.setFlexLines(qLLw0g(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.AAnYcst aAnYcst3 = new com.google.android.flexbox.AAnYcst();
                    aAnYcst3.dUI84 = size5;
                    for (com.google.android.flexbox.AAnYcst aAnYcst4 : flexLinesInternal) {
                        arrayList2.add(aAnYcst3);
                        arrayList2.add(aAnYcst4);
                        arrayList2.add(aAnYcst3);
                    }
                    this.eszJ2B0a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i13 < size7) {
                        com.google.android.flexbox.AAnYcst aAnYcst5 = (com.google.android.flexbox.AAnYcst) flexLinesInternal.get(i13);
                        float f12 = aAnYcst5.dUI84 + size6;
                        if (i13 == flexLinesInternal.size() - 1) {
                            f12 += f11;
                            f11 = 0.0f;
                        }
                        int iRound = Math.round(f12);
                        f11 += f12 - iRound;
                        if (f11 > 1.0f) {
                            iRound++;
                            f11 -= 1.0f;
                        } else if (f11 < -1.0f) {
                            iRound--;
                            f11 += 1.0f;
                        }
                        aAnYcst5.dUI84 = iRound;
                        i13++;
                    }
                }
            }
        }
    }

    public final int z3luKc(FlexItem flexItem, boolean z10) {
        return z10 ? flexItem.getWidth() : flexItem.getHeight();
    }

    public void zDWsfFRp(AAnYcst aAnYcst, int i10, int i11, int i12, int i13, List list) {
        aXYSYCVY(aAnYcst, i10, i11, i12, i13, -1, list);
    }

    public void zPJpxWz(List list, int i10) {
        int i11 = this.eLbhX59K[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        if (list.size() > i11) {
            list.subList(i11, list.size()).clear();
        }
        int[] iArr = this.eLbhX59K;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.zDWsfFRp;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i10, length2, 0L);
        }
    }
}
