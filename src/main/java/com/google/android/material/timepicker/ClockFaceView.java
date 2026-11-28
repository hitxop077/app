package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import g13xi.Bv3FS;
import g13xi.HicDZW;
import g13xi.N1vNRFSd;
import g13xi.VVpVRy;
import g13xi.W7Cnq5;
import java.util.Arrays;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.AAnYcst {
    public final int bBHqyf;
    public final int cOkM2;
    public final int ca3iT;
    public final androidx.core.view.MY3jR dNE3s;
    public final RectF fdmP9GD;
    public final int[] i2VlO;
    public final ColorStateList lw3QOa;
    public final SparseArray pz7TsV;
    public String[] sRtu3PUY;
    public final Rect vskcqLTQ;
    public final Rect xINpNt2d;
    public final int xnFvJEz;
    public float ytgMq;
    public final ClockHandView zYD7SXW6;
    public final float[] zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.core.view.MY3jR {
        public AAnYcst() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            int iIntValue = ((Integer) view.getTag(W7Cnq5.material_value_index)).intValue();
            if (iIntValue > 0) {
                lksRT6.fJF5ikJ((View) ClockFaceView.this.pz7TsV.get(iIntValue - 1));
            }
            lksRT6.sgCXktTD(LksRT6.W7Cnq5.osx7Pl0E(0, 1, iIntValue, 1, false, view.isSelected()));
            lksRT6.u4hrVG5i(true);
            lksRT6.aXYSYCVY(LksRT6.MY3jR.rjljd6i);
        }

        @Override // androidx.core.view.MY3jR
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.performAccessibilityAction(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.xINpNt2d);
            float fCenterX = ClockFaceView.this.xINpNt2d.centerX();
            float fCenterY = ClockFaceView.this.xINpNt2d.centerY();
            ClockFaceView.this.zYD7SXW6.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.zYD7SXW6.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnPreDrawListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.uYRSwDm(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.zYD7SXW6.rjljd6i()) - ClockFaceView.this.ca3iT);
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.materialClockStyle);
    }

    public static float eImdmIyv(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    public final void bsO5Vo() {
        RectF rectFIvfTYNl = this.zYD7SXW6.ivfTYNl();
        TextView textViewC1pvtY = c1pvtY(rectFIvfTYNl);
        for (int i10 = 0; i10 < this.pz7TsV.size(); i10++) {
            TextView textView = (TextView) this.pz7TsV.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewC1pvtY);
                textView.getPaint().setShader(sMxPLer(rectFIvfTYNl, textView));
                textView.invalidate();
            }
        }
    }

    public final TextView c1pvtY(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.pz7TsV.size(); i10++) {
            TextView textView2 = (TextView) this.pz7TsV.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.xINpNt2d);
                this.fdmP9GD.set(this.xINpNt2d);
                this.fdmP9GD.union(rectF);
                float fWidth = this.fdmP9GD.width() * this.fdmP9GD.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AAnYcst
    public void eLbhX59K(float f10, boolean z10) {
        if (Math.abs(this.ytgMq - f10) > 0.001f) {
            this.ytgMq = f10;
            bsO5Vo();
        }
    }

    public final void eTQUrp(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.pz7TsV.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.sRtu3PUY.length, size); i11++) {
            TextView textView = (TextView) this.pz7TsV.get(i11);
            if (i11 >= this.sRtu3PUY.length) {
                removeView(textView);
                this.pz7TsV.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(HicDZW.material_clockface_textview, (ViewGroup) this, false);
                    this.pz7TsV.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.sRtu3PUY[i11]);
                textView.setTag(W7Cnq5.material_value_index, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(W7Cnq5.material_clock_level, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                B7egvu.iQPti(textView, this.dNE3s);
                textView.setTextColor(this.lw3QOa);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.sRtu3PUY[i11]));
                }
            }
        }
        this.zYD7SXW6.mTWLV(z10);
    }

    public void mK94T(String[] strArr, int i10) {
        this.sRtu3PUY = strArr;
        eTQUrp(i10);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void mTWLV() {
        super.mTWLV();
        for (int i10 = 0; i10 < this.pz7TsV.size(); i10++) {
            ((TextView) this.pz7TsV.get(i10)).setVisibility(0);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        LksRT6.iqeJCB(accessibilityNodeInfo).aB0u11(LksRT6.XbU7b.zDWsfFRp(1, this.sRtu3PUY.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        bsO5Vo();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iEImdmIyv = (int) (this.cOkM2 / eImdmIyv(this.bBHqyf / displayMetrics.heightPixels, this.xnFvJEz / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iEImdmIyv, 1073741824);
        setMeasuredDimension(iEImdmIyv, iEImdmIyv);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public final RadialGradient sMxPLer(RectF rectF, TextView textView) {
        textView.getHitRect(this.xINpNt2d);
        this.fdmP9GD.set(this.xINpNt2d);
        textView.getLineBounds(0, this.vskcqLTQ);
        RectF rectF2 = this.fdmP9GD;
        Rect rect = this.vskcqLTQ;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.fdmP9GD)) {
            return new RadialGradient(rectF.centerX() - this.fdmP9GD.left, rectF.centerY() - this.fdmP9GD.top, rectF.width() * 0.5f, this.i2VlO, this.zigsCJW, Shader.TileMode.CLAMP);
        }
        return null;
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void uYRSwDm(int i10) {
        if (i10 != uTIfLNK0()) {
            super.uYRSwDm(i10);
            this.zYD7SXW6.q1ORKN(uTIfLNK0());
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.xINpNt2d = new Rect();
        this.fdmP9GD = new RectF();
        this.vskcqLTQ = new Rect();
        this.pz7TsV = new SparseArray();
        this.zigsCJW = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.ClockFaceView, i10, Bv3FS.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListEszJ2B0a = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, VVpVRy.ClockFaceView_clockNumberTextColor);
        this.lw3QOa = colorStateListEszJ2B0a;
        LayoutInflater.from(context).inflate(HicDZW.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(W7Cnq5.material_clock_hand);
        this.zYD7SXW6 = clockHandView;
        this.ca3iT = resources.getDimensionPixelSize(N1vNRFSd.material_clock_hand_padding);
        int colorForState = colorStateListEszJ2B0a.getColorForState(new int[]{R.attr.state_selected}, colorStateListEszJ2B0a.getDefaultColor());
        this.i2VlO = new int[]{colorForState, colorForState, colorStateListEszJ2B0a.getDefaultColor()};
        clockHandView.aXYSYCVY(this);
        int defaultColor = epklhjf.MY3jR.eszJ2B0a(context, g13xi.LNd998w.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListEszJ2B0a2 = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, VVpVRy.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListEszJ2B0a2 != null ? colorStateListEszJ2B0a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new MY3jR());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.dNE3s = new AAnYcst();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        mK94T(strArr, 0);
        this.bBHqyf = resources.getDimensionPixelSize(N1vNRFSd.material_time_picker_minimum_screen_height);
        this.xnFvJEz = resources.getDimensionPixelSize(N1vNRFSd.material_time_picker_minimum_screen_width);
        this.cOkM2 = resources.getDimensionPixelSize(N1vNRFSd.material_clock_size);
    }
}
