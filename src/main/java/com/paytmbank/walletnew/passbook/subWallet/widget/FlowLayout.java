package com.paytmbank.walletnew.passbook.subWallet.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ToggleButton;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.MsY3Fb1M;
import com.paytmbank.walletnew.TmoYce;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.passbook.customview.ToggleStatusButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class FlowLayout extends ViewGroup {
    public List bBHqyf;
    public List cOkM2;
    public List ca3iT;
    public int dNE3s;
    public float fdmP9GD;
    public int gmzPK;
    public int i2VlO;
    public ViewTreeObserver.OnGlobalLayoutListener lw3QOa;
    public boolean njNibPNp;
    public int pz7TsV;
    public TmoYce.MY3jR qLTwSRg;
    public List sRtu3PUY;
    public int vo5p9AUA;
    public boolean vskcqLTQ;
    public float xINpNt2d;
    public List xnFvJEz;
    public boolean ytgMq;
    public int zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int size = FlowLayout.this.cOkM2.size() - 1;
            boolean z10 = false;
            int i10 = 0;
            while (size > 1) {
                int iIntValue = ((Integer) FlowLayout.this.cOkM2.get(size)).intValue();
                for (int i11 = 0; i11 < iIntValue; i11++) {
                    FlowLayout flowLayout = FlowLayout.this;
                    flowLayout.removeViewAt(flowLayout.getChildCount() - 1);
                    i10++;
                }
                size--;
                z10 = true;
            }
            if (z10) {
                FlowLayout flowLayout2 = FlowLayout.this;
                flowLayout2.removeViewAt(flowLayout2.getChildCount() - 1);
                FlowLayout.this.zDWsfFRp(i10 + 1);
            }
            FlowLayout.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    public FlowLayout(Context context) {
        this(context, null);
    }

    public final int aXYSYCVY(int i10, int i11, int i12, int i13) {
        if (this.vo5p9AUA == -65536 || i13 >= this.xnFvJEz.size() || i13 >= this.cOkM2.size() || ((Integer) this.cOkM2.get(i13)).intValue() <= 0) {
            return 0;
        }
        if (i10 == 1) {
            return ((i11 - i12) - ((Integer) this.xnFvJEz.get(i13)).intValue()) / 2;
        }
        if (i10 != 5) {
            return 0;
        }
        return (i11 - i12) - ((Integer) this.xnFvJEz.get(i13)).intValue();
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        if (view instanceof ToggleStatusButton) {
            view.setOnClickListener(new View.OnClickListener() { // from class: i9.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.njNibPNp.osx7Pl0E(view2);
                }
            });
        }
    }

    public void dUI84(List list) {
        this.sRtu3PUY = list;
        setMaxRows(2);
        for (int i10 = 0; i10 < list.size(); i10++) {
            addView((View) list.get(i10));
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.lw3QOa);
    }

    public void eLbhX59K() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ToggleStatusButton) {
                ((ToggleStatusButton) childAt).setChecked(false);
            }
        }
    }

    public final float eszJ2B0a(float f10) {
        return TypedValue.applyDimension(1, f10, getResources().getDisplayMetrics());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public int getChildSpacing() {
        return this.vo5p9AUA;
    }

    public int getChildSpacingForLastRow() {
        return this.zYD7SXW6;
    }

    public int getMaxRows() {
        return this.pz7TsV;
    }

    public int getMinChildSpacing() {
        return this.gmzPK;
    }

    public float getRowSpacing() {
        return this.xINpNt2d;
    }

    public int getRowsCount() {
        return this.cOkM2.size();
    }

    public int getSelectedViewIndex() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if ((childAt instanceof ToggleStatusButton) && ((ToggleStatusButton) childAt).getToggleBtn().isChecked()) {
                return i10;
            }
        }
        return -1;
    }

    public final /* synthetic */ void ivfTYNl(int i10, View view) {
        removeView(view);
        int childCount = getChildCount();
        for (int i11 = childCount; i11 < this.sRtu3PUY.size() && i11 < childCount + 4; i11++) {
            if (((View) this.sRtu3PUY.get(i11)).getParent() == null) {
                addView((View) this.sRtu3PUY.get(i11));
            }
        }
        int i12 = i10 - 4;
        if (i12 > 0) {
            zDWsfFRp(i12);
        }
        setMaxRows(IntCompanionObject.MAX_VALUE);
    }

    public void oZ7qYn(boolean z10) {
        this.ytgMq = z10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    /* JADX WARN: Code duplicated, block: B:43:0x0148  */
    /* JADX WARN: Code duplicated, block: B:44:0x014f  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int iAXYSYCVY;
        int i17;
        int size;
        int i18;
        int i19;
        int iIntValue;
        float fFloatValue;
        int i20;
        int i21;
        int i22;
        int width;
        int i23;
        int i24;
        int i25;
        int i26;
        float f10;
        float f11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int width2 = this.vskcqLTQ ? getWidth() - paddingRight : paddingLeft;
        int i27 = this.dNE3s;
        int i28 = i27 & 112;
        int i29 = i27 & 7;
        if (i28 != 16) {
            if (i28 == 80) {
                i14 = (((i13 - i11) - paddingTop) - paddingBottom) - this.zigsCJW;
            }
            i15 = paddingLeft + paddingRight;
            i16 = i12 - i10;
            iAXYSYCVY = width2 + aXYSYCVY(i29, i16, i15, 0);
            i17 = this.i2VlO & 112;
            size = this.cOkM2.size();
            i18 = 0;
            i19 = 0;
            while (i18 < size) {
                iIntValue = ((Integer) this.cOkM2.get(i18)).intValue();
                int iIntValue2 = ((Integer) this.bBHqyf.get(i18)).intValue();
                fFloatValue = ((Float) this.ca3iT.get(i18)).floatValue();
                i20 = 0;
                while (true) {
                    i21 = paddingLeft;
                    if (i20 >= iIntValue || i19 >= getChildCount()) {
                        break;
                    }
                    int i30 = i19 + 1;
                    View childAt = getChildAt(i19);
                    int i31 = paddingRight;
                    if (childAt.getVisibility() == 8) {
                        f10 = fFloatValue;
                        i18 = i18;
                    } else {
                        int i32 = i20 + 1;
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            int i33 = marginLayoutParams.leftMargin;
                            int i34 = marginLayoutParams.rightMargin;
                            int i35 = marginLayoutParams.topMargin;
                            int i36 = marginLayoutParams.bottomMargin;
                            i25 = i33;
                            i23 = i36;
                            i26 = i34;
                            i24 = i35;
                        } else {
                            i23 = 0;
                            i24 = 0;
                            i25 = 0;
                            i26 = 0;
                        }
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i37 = paddingTop + i24;
                        f10 = fFloatValue;
                        if (i17 == 80) {
                            i37 = ((paddingTop + iIntValue2) - i23) - measuredHeight;
                        } else if (i17 == 16) {
                            i37 += (((iIntValue2 - i24) - i23) - measuredHeight) / 2;
                        }
                        int i38 = i37;
                        int i39 = i38 + measuredHeight;
                        if (this.vskcqLTQ) {
                            int i40 = iAXYSYCVY - i26;
                            childAt.layout(i40 - measuredWidth, i38, i40, i39);
                            f11 = iAXYSYCVY - (((measuredWidth + f10) + i25) + i26);
                        } else {
                            int i41 = iAXYSYCVY + i25;
                            childAt.layout(i41, i38, i41 + measuredWidth, i39);
                            f11 = iAXYSYCVY + measuredWidth + f10 + i25 + i26;
                        }
                        i20 = i32;
                        iAXYSYCVY = (int) f11;
                    }
                    i19 = i30;
                    i17 = i17;
                    size = size;
                    paddingLeft = i21;
                    paddingRight = i31;
                    i18 = i18;
                    fFloatValue = f10;
                }
                i22 = paddingRight;
                int i42 = i17;
                int i43 = size;
                int i44 = i18;
                if (this.vskcqLTQ) {
                    width = getWidth() - i22;
                } else {
                    width = i21;
                }
                i18 = i44 + 1;
                iAXYSYCVY = width + aXYSYCVY(i29, i16, i15, i18);
                paddingTop = (int) (paddingTop + iIntValue2 + this.fdmP9GD);
                i17 = i42;
                size = i43;
                paddingLeft = i21;
                paddingRight = i22;
            }
        }
        i14 = ((((i13 - i11) - paddingTop) - paddingBottom) - this.zigsCJW) / 2;
        paddingTop += i14;
        i15 = paddingLeft + paddingRight;
        i16 = i12 - i10;
        iAXYSYCVY = width2 + aXYSYCVY(i29, i16, i15, 0);
        i17 = this.i2VlO & 112;
        size = this.cOkM2.size();
        i18 = 0;
        i19 = 0;
        while (i18 < size) {
            iIntValue = ((Integer) this.cOkM2.get(i18)).intValue();
            int iIntValue3 = ((Integer) this.bBHqyf.get(i18)).intValue();
            fFloatValue = ((Float) this.ca3iT.get(i18)).floatValue();
            i20 = 0;
            while (true) {
                i21 = paddingLeft;
                if (i20 >= iIntValue) {
                    break;
                }
                break;
                break;
                i19 = i30;
                i17 = i17;
                size = size;
                paddingLeft = i21;
                paddingRight = i31;
                i18 = i18;
                fFloatValue = f10;
            }
            i22 = paddingRight;
            int i45 = i17;
            int i46 = size;
            int i47 = i18;
            if (this.vskcqLTQ) {
                width = getWidth() - i22;
            } else {
                width = i21;
            }
            i18 = i47 + 1;
            iAXYSYCVY = width + aXYSYCVY(i29, i16, i15, i18);
            paddingTop = (int) (paddingTop + iIntValue3 + this.fdmP9GD);
            i17 = i45;
            size = i46;
            paddingLeft = i21;
            paddingRight = i22;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int paddingLeft;
        int i12;
        int i13;
        int i14;
        int i15;
        int measuredWidth;
        FlowLayout flowLayout = this;
        super.onMeasure(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        flowLayout.ca3iT.clear();
        flowLayout.bBHqyf.clear();
        flowLayout.xnFvJEz.clear();
        flowLayout.cOkM2.clear();
        int childCount = flowLayout.getChildCount();
        int paddingLeft2 = (size - flowLayout.getPaddingLeft()) - flowLayout.getPaddingRight();
        boolean z10 = mode != 0 && flowLayout.njNibPNp;
        int i16 = flowLayout.vo5p9AUA;
        if (i16 == -65536 && mode == 0) {
            i16 = 0;
        }
        float f10 = i16 == -65536 ? flowLayout.gmzPK : i16;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int iMax = 0;
        int i21 = 0;
        int iMax2 = 0;
        while (i17 < childCount) {
            int i22 = i16;
            View childAt = flowLayout.getChildAt(i17);
            if (childAt.getVisibility() == 8) {
                flowLayout = this;
                f10 = f10;
                mode2 = mode2;
                childCount = childCount;
                z10 = z10;
                i22 = i22;
                i12 = i17;
                measuredWidth = i18;
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    i12 = i17;
                    i13 = i21;
                    flowLayout = this;
                    flowLayout.measureChildWithMargins(childAt, i10, 0, i11, i13);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i14 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    i15 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    flowLayout = this;
                    i12 = i17;
                    i13 = i21;
                    flowLayout.measureChild(childAt, i10, i11);
                    i14 = 0;
                    i15 = 0;
                }
                measuredWidth = childAt.getMeasuredWidth() + i14;
                int measuredHeight = childAt.getMeasuredHeight() + i15;
                if (z10 == 0 || i20 + measuredWidth <= paddingLeft2) {
                    i20 = (int) (i20 + measuredWidth + f10);
                    measuredWidth += i18;
                    iMax2 = Math.max(iMax2, measuredHeight);
                    i21 = i13;
                    i19++;
                } else {
                    flowLayout.ca3iT.add(Float.valueOf(flowLayout.rjljd6i(i22, paddingLeft2, i18, i19)));
                    flowLayout.cOkM2.add(Integer.valueOf(i19));
                    flowLayout.bBHqyf.add(Integer.valueOf(iMax2));
                    int i23 = (int) f10;
                    flowLayout.xnFvJEz.add(Integer.valueOf(i20 - i23));
                    i21 = flowLayout.ca3iT.size() <= flowLayout.pz7TsV ? i13 + iMax2 : i13;
                    iMax = Math.max(iMax, i20);
                    i20 = measuredWidth + i23;
                    iMax2 = measuredHeight;
                    i19 = 1;
                }
            }
            i18 = measuredWidth;
            f10 = f10;
            z10 = z10;
            mode2 = mode2;
            i17 = i12 + 1;
            i16 = i22;
            childCount = childCount;
        }
        int i24 = i16;
        float f11 = f10;
        int i25 = i18;
        int i26 = mode2;
        int i27 = i19;
        int i28 = i21;
        int i29 = flowLayout.zYD7SXW6;
        if (i29 == -65537) {
            if (flowLayout.ca3iT.size() >= 1) {
                List list = flowLayout.ca3iT;
                list.add((Float) list.get(list.size() - 1));
            } else {
                flowLayout.ca3iT.add(Float.valueOf(flowLayout.rjljd6i(i24, paddingLeft2, i25, i27)));
            }
        } else if (i29 != -65538) {
            flowLayout.ca3iT.add(Float.valueOf(flowLayout.rjljd6i(i29, paddingLeft2, i25, i27)));
        } else {
            flowLayout.ca3iT.add(Float.valueOf(flowLayout.rjljd6i(i24, paddingLeft2, i25, i27)));
        }
        flowLayout.cOkM2.add(Integer.valueOf(i27));
        flowLayout.bBHqyf.add(Integer.valueOf(iMax2));
        flowLayout.xnFvJEz.add(Integer.valueOf(i20 - ((int) f11)));
        int i30 = flowLayout.ca3iT.size() <= flowLayout.pz7TsV ? i28 + iMax2 : i28;
        int iMax3 = Math.max(iMax, i20);
        if (i24 == -65536) {
            paddingLeft = size;
        } else {
            paddingLeft = mode == 0 ? iMax3 + flowLayout.getPaddingLeft() + flowLayout.getPaddingRight() : Math.min(iMax3 + flowLayout.getPaddingLeft() + flowLayout.getPaddingRight(), size);
        }
        int paddingTop = i30 + flowLayout.getPaddingTop() + flowLayout.getPaddingBottom();
        int iMin = Math.min(flowLayout.ca3iT.size(), flowLayout.pz7TsV);
        float f12 = flowLayout.xINpNt2d;
        if (f12 == -65536.0f && i26 == 0) {
            f12 = 0.0f;
        }
        if (f12 == -65536.0f) {
            if (iMin > 1) {
                flowLayout.fdmP9GD = (size2 - paddingTop) / (iMin - 1);
            } else {
                flowLayout.fdmP9GD = 0.0f;
            }
            paddingTop = size2;
        } else {
            flowLayout.fdmP9GD = f12;
            if (iMin > 1) {
                paddingTop = (int) (paddingTop + (f12 * (iMin - 1)));
                if (i26 != 0) {
                    paddingTop = Math.min(paddingTop, size2);
                }
            }
        }
        flowLayout.zigsCJW = paddingTop;
        if (mode != 1073741824) {
            size = paddingLeft;
        }
        if (i26 != 1073741824) {
            size2 = paddingTop;
        }
        flowLayout.setMeasuredDimension(size, size2);
    }

    public final /* synthetic */ void osx7Pl0E(View view) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ToggleStatusButton) {
                ((ToggleStatusButton) childAt).setChecked(false);
            }
        }
        if (view instanceof ToggleStatusButton) {
            ToggleStatusButton toggleStatusButton = (ToggleStatusButton) view;
            toggleStatusButton.setChecked(true);
            TmoYce.MY3jR mY3jR = this.qLTwSRg;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(indexOfChild(view), toggleStatusButton);
            }
        }
    }

    public final float rjljd6i(int i10, int i11, int i12, int i13) {
        if (i10 != -65536) {
            return i10;
        }
        if (i13 > 1) {
            return (i11 - i12) / (i13 - 1);
        }
        return 0.0f;
    }

    public void setChildSpacing(int i10) {
        this.vo5p9AUA = i10;
        requestLayout();
    }

    public void setChildSpacingForLastRow(int i10) {
        this.zYD7SXW6 = i10;
        requestLayout();
    }

    public void setFlow(boolean z10) {
        this.njNibPNp = z10;
        requestLayout();
    }

    public void setGravity(int i10) {
        if (this.dNE3s != i10) {
            this.dNE3s = i10;
            requestLayout();
        }
    }

    public void setMaxRows(int i10) {
        this.pz7TsV = i10;
        requestLayout();
    }

    public void setMinChildSpacing(int i10) {
        this.gmzPK = i10;
        requestLayout();
    }

    public void setOnSelectListener(TmoYce.MY3jR mY3jR) {
        this.qLTwSRg = mY3jR;
    }

    public void setRowSpacing(float f10) {
        this.xINpNt2d = f10;
        requestLayout();
    }

    public void setRowVerticalGravity(int i10) {
        if (this.i2VlO != i10) {
            this.i2VlO = i10;
            requestLayout();
        }
    }

    public void setRtl(boolean z10) {
        this.vskcqLTQ = z10;
        requestLayout();
    }

    public final void zDWsfFRp(final int i10) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(UpCEL.wallet_pass_search_toggle_button, (ViewGroup) this, false);
        ToggleButton toggleButton = (ToggleButton) viewInflate.findViewById(IN53Wicu.tb_pb_search);
        String str = "+ " + Math.min(i10, 4);
        toggleButton.setText(str);
        toggleButton.setTextOn(str);
        toggleButton.setTextOff(str);
        toggleButton.setTextColor(getResources().getColor(GOEop.paytm_blue));
        super.addView(viewInflate);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: i9.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.ivfTYNl(i10, view);
            }
        });
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = true;
        this.vo5p9AUA = 0;
        this.gmzPK = 0;
        this.zYD7SXW6 = -65538;
        this.xINpNt2d = 0.0f;
        this.fdmP9GD = 0.0f;
        this.vskcqLTQ = false;
        this.pz7TsV = IntCompanionObject.MAX_VALUE;
        this.dNE3s = -1;
        this.i2VlO = -65536;
        this.ca3iT = new ArrayList();
        this.bBHqyf = new ArrayList();
        this.xnFvJEz = new ArrayList();
        this.cOkM2 = new ArrayList();
        this.lw3QOa = new MY3jR();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, MsY3Fb1M.WalletFlowLayoutPassbook, 0, 0);
        try {
            this.njNibPNp = typedArrayObtainStyledAttributes.getBoolean(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpFlow, true);
            try {
                this.vo5p9AUA = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpChildSpacing, 0);
            } catch (NumberFormatException unused) {
                this.vo5p9AUA = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpChildSpacing, (int) eszJ2B0a(0.0f));
            }
            try {
                this.gmzPK = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpMinChildSpacing, 0);
            } catch (NumberFormatException unused2) {
                this.gmzPK = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpMinChildSpacing, (int) eszJ2B0a(0.0f));
            }
            try {
                this.zYD7SXW6 = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpChildSpacingForLastRow, -65538);
            } catch (NumberFormatException unused3) {
                this.zYD7SXW6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpChildSpacingForLastRow, (int) eszJ2B0a(0.0f));
            }
            try {
                this.xINpNt2d = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpRowSpacing, 0);
            } catch (NumberFormatException unused4) {
                this.xINpNt2d = typedArrayObtainStyledAttributes.getDimension(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpRowSpacing, eszJ2B0a(0.0f));
            }
            this.pz7TsV = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpMaxRows, IntCompanionObject.MAX_VALUE);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpRtl, false);
            this.dNE3s = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletFlowLayoutPassbook_android_gravity, -1);
            this.i2VlO = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletFlowLayoutPassbook_walletflpRowVerticalGravity, -65536);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }
}
