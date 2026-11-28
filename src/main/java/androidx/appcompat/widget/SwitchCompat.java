package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.view.B7egvu;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SwitchCompat extends CompoundButton {
    public static final Property qIFPdAS = new MY3jR(Float.class, "thumbPos");
    public static final int[] rIHX3 = {R.attr.state_checked};
    public float aunfN;
    public int bBHqyf;
    public int c7YX1WU9;
    public CharSequence cOkM2;
    public int ca3iT;
    public boolean dNE3s;
    public AAnYcst dUMDR3;
    public int egwiL;
    public Drawable fdmP9GD;
    public boolean gWHlGdCk;
    public PorterDuff.Mode gmzPK;
    public float gzG2nSGx;
    public int hPPIn;
    public boolean i2VlO;
    public ColorStateList iAc5tE;
    public final VI3TfJlk iKLSkMU1;
    public int jac3rpKK;
    public Layout jjhZYMmG;
    public int kEFka3;
    public TransformationMethod kTQyJgB;
    public CharSequence lw3QOa;
    public VelocityTracker lxTJQA;
    public final TextPaint mmRtg;
    public int nhkrxQ;
    public Drawable njNibPNp;
    public HicDZW pl7gz;
    public PorterDuff.Mode pz7TsV;
    public boolean qLTwSRg;
    public ObjectAnimator qfNLGfG;
    public int rNBr2J6;
    public CharSequence sRtu3PUY;
    public int tEbMphw;
    public int tsE7SX;
    public float unpHX;
    public final Rect utI2b6;
    public ColorStateList vo5p9AUA;
    public ColorStateList vskcqLTQ;
    public int vzUOf;
    public Layout xDFeab8G;
    public boolean xINpNt2d;
    public boolean xnFvJEz;
    public CharSequence ytgMq;
    public boolean zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends androidx.emoji2.text.RFQ3AA8.XbU7b {
        public final Reference eszJ2B0a;

        public AAnYcst(SwitchCompat switchCompat) {
            this.eszJ2B0a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.RFQ3AA8.XbU7b
        public void aXYSYCVY() {
            SwitchCompat switchCompat = (SwitchCompat) this.eszJ2B0a.get();
            if (switchCompat != null) {
                switchCompat.zPJpxWz();
            }
        }

        @Override // androidx.emoji2.text.RFQ3AA8.XbU7b
        public void eszJ2B0a(Throwable th2) {
            SwitchCompat switchCompat = (SwitchCompat) this.eszJ2B0a.get();
            if (switchCompat != null) {
                switchCompat.zPJpxWz();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Property {
        public MY3jR(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.unpHX);
        }
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private HicDZW getEmojiTextViewHelper() {
        if (this.pl7gz == null) {
            this.pl7gz = new HicDZW(this);
        }
        return this.pl7gz;
    }

    private boolean getTargetCheckedState() {
        return this.unpHX > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((AL02fFI.aXYSYCVY(this) ? 1.0f - this.unpHX : this.unpHX) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.fdmP9GD;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.utI2b6;
        drawable.getPadding(rect);
        Drawable drawable2 = this.njNibPNp;
        Rect rectZDWsfFRp = drawable2 != null ? RkdvoZ.zDWsfFRp(drawable2) : RkdvoZ.eLbhX59K;
        return ((((this.jac3rpKK - this.hPPIn) - rect.left) - rect.right) - rectZDWsfFRp.left) - rectZDWsfFRp.right;
    }

    public static float osx7Pl0E(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.ytgMq = charSequence;
        this.lw3QOa = dUI84(charSequence);
        this.xDFeab8G = null;
        if (this.qLTwSRg) {
            uYRSwDm();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.cOkM2 = charSequence;
        this.sRtu3PUY = dUI84(charSequence);
        this.jjhZYMmG = null;
        if (this.qLTwSRg) {
            uYRSwDm();
        }
    }

    public final void aXYSYCVY() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            if (this.zYD7SXW6 || this.xINpNt2d) {
                Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
                this.njNibPNp = drawableMutate;
                if (this.zYD7SXW6) {
                    kvnq9ju.MY3jR.yxejkub(drawableMutate, this.vo5p9AUA);
                }
                if (this.xINpNt2d) {
                    kvnq9ju.MY3jR.mTWLV(this.njNibPNp, this.gmzPK);
                }
                if (this.njNibPNp.isStateful()) {
                    this.njNibPNp.setState(getDrawableState());
                }
            }
        }
    }

    public final CharSequence dUI84(CharSequence charSequence) {
        TransformationMethod transformationMethodOsx7Pl0E = getEmojiTextViewHelper().osx7Pl0E(this.kTQyJgB);
        return transformationMethodOsx7Pl0E != null ? transformationMethodOsx7Pl0E.getTransformation(charSequence, this) : charSequence;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        int i11;
        Rect rect = this.utI2b6;
        int i12 = this.tEbMphw;
        int i13 = this.vzUOf;
        int i14 = this.tsE7SX;
        int i15 = this.rNBr2J6;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.njNibPNp;
        Rect rectZDWsfFRp = drawable != null ? RkdvoZ.zDWsfFRp(drawable) : RkdvoZ.eLbhX59K;
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectZDWsfFRp != null) {
                int i17 = rectZDWsfFRp.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectZDWsfFRp.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectZDWsfFRp.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectZDWsfFRp.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.fdmP9GD.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.fdmP9GD.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.njNibPNp;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.hPPIn + rect.right;
            this.njNibPNp.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                kvnq9ju.MY3jR.q1ORKN(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.qLLw0g(drawable, f10, f11);
        }
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null) {
            kvnq9ju.MY3jR.qLLw0g(drawable2, f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.njNibPNp;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public final void eLbhX59K() {
        Drawable drawable = this.fdmP9GD;
        if (drawable != null) {
            if (this.dNE3s || this.i2VlO) {
                Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
                this.fdmP9GD = drawableMutate;
                if (this.dNE3s) {
                    kvnq9ju.MY3jR.yxejkub(drawableMutate, this.vskcqLTQ);
                }
                if (this.i2VlO) {
                    kvnq9ju.MY3jR.mTWLV(this.fdmP9GD, this.pz7TsV);
                }
                if (this.fdmP9GD.isStateful()) {
                    this.fdmP9GD.setState(getDrawableState());
                }
            }
        }
    }

    public final void eszJ2B0a(boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) qIFPdAS, z10 ? 1.0f : 0.0f);
        this.qfNLGfG = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.qfNLGfG.setAutoCancel(true);
        this.qfNLGfG.start();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!AL02fFI.aXYSYCVY(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.jac3rpKK;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.bBHqyf : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (AL02fFI.aXYSYCVY(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.jac3rpKK;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.bBHqyf : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.Lx1jI.jAM6dcNA(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.qLTwSRg;
    }

    public boolean getSplitTrack() {
        return this.xnFvJEz;
    }

    public int getSwitchMinWidth() {
        return this.ca3iT;
    }

    public int getSwitchPadding() {
        return this.bBHqyf;
    }

    public CharSequence getTextOff() {
        return this.ytgMq;
    }

    public CharSequence getTextOn() {
        return this.cOkM2;
    }

    public Drawable getThumbDrawable() {
        return this.njNibPNp;
    }

    public final float getThumbPosition() {
        return this.unpHX;
    }

    public int getThumbTextPadding() {
        return this.zigsCJW;
    }

    public ColorStateList getThumbTintList() {
        return this.vo5p9AUA;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.gmzPK;
    }

    public Drawable getTrackDrawable() {
        return this.fdmP9GD;
    }

    public ColorStateList getTrackTintList() {
        return this.vskcqLTQ;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.pz7TsV;
    }

    public final void ivfTYNl(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.qfNLGfG;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.qfNLGfG.end();
        this.qfNLGfG = null;
    }

    public final boolean oZ7qYn(float f10, float f11) {
        if (this.njNibPNp == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.njNibPNp.getPadding(this.utI2b6);
        int i10 = this.vzUOf;
        int i11 = this.nhkrxQ;
        int i12 = i10 - i11;
        int i13 = (this.tEbMphw + thumbOffset) - i11;
        int i14 = this.hPPIn + i13;
        Rect rect = this.utI2b6;
        return f10 > ((float) i13) && f10 < ((float) (((i14 + rect.left) + rect.right) + i11)) && f11 > ((float) i12) && f11 < ((float) (this.rNBr2J6 + i11));
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, rIHX3);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.utI2b6;
        Drawable drawable = this.fdmP9GD;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.vzUOf;
        int i11 = this.rNBr2J6;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.njNibPNp;
        if (drawable != null) {
            if (!this.xnFvJEz || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectZDWsfFRp = RkdvoZ.zDWsfFRp(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectZDWsfFRp.left;
                rect.right -= rectZDWsfFRp.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.jjhZYMmG : this.xDFeab8G;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.iAc5tE;
            if (colorStateList != null) {
                this.mmRtg.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.mmRtg.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i12 + i13) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.cOkM2 : this.ytgMq;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(' ');
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int i14;
        int paddingTop;
        int height;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.njNibPNp != null) {
            Rect rect = this.utI2b6;
            Drawable drawable = this.fdmP9GD;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectZDWsfFRp = RkdvoZ.zDWsfFRp(this.njNibPNp);
            iMax = Math.max(0, rectZDWsfFRp.left - rect.left);
            iMax2 = Math.max(0, rectZDWsfFRp.right - rect.right);
        } else {
            iMax = 0;
        }
        if (AL02fFI.aXYSYCVY(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.jac3rpKK + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.jac3rpKK) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i14 = this.egwiL;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.egwiL;
            }
            this.tEbMphw = paddingLeft;
            this.vzUOf = paddingTop;
            this.rNBr2J6 = height;
            this.tsE7SX = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i14 = this.egwiL;
        paddingTop = paddingTop2 - (i14 / 2);
        height = i14 + paddingTop;
        this.tEbMphw = paddingLeft;
        this.vzUOf = paddingTop;
        this.rNBr2J6 = height;
        this.tsE7SX = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.qLTwSRg) {
            if (this.jjhZYMmG == null) {
                this.jjhZYMmG = rjljd6i(this.sRtu3PUY);
            }
            if (this.xDFeab8G == null) {
                this.xDFeab8G = rjljd6i(this.lw3QOa);
            }
        }
        Rect rect = this.utI2b6;
        Drawable drawable = this.njNibPNp;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.njNibPNp.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.njNibPNp.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.hPPIn = Math.max(this.qLTwSRg ? Math.max(this.jjhZYMmG.getWidth(), this.xDFeab8G.getWidth()) + (this.zigsCJW * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.fdmP9GD.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.njNibPNp;
        if (drawable3 != null) {
            Rect rectZDWsfFRp = RkdvoZ.zDWsfFRp(drawable3);
            iMax = Math.max(iMax, rectZDWsfFRp.left);
            iMax2 = Math.max(iMax2, rectZDWsfFRp.right);
        }
        int iMax3 = this.gWHlGdCk ? Math.max(this.ca3iT, (this.hPPIn * 2) + iMax + iMax2) : this.ca3iT;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.jac3rpKK = iMax3;
        this.egwiL = iMax4;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.cOkM2 : this.ytgMq;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        this.lxTJQA.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (isEnabled() && oZ7qYn(x10, y10)) {
                this.kEFka3 = 1;
                this.gzG2nSGx = x10;
                this.aunfN = y10;
            }
        } else if (actionMasked == 1) {
            if (this.kEFka3 == 2) {
                yxejkub(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.kEFka3 = 0;
            this.lxTJQA.clear();
        } else if (actionMasked == 2) {
            int i10 = this.kEFka3;
            if (i10 == 1) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x11 - this.gzG2nSGx) > this.nhkrxQ || Math.abs(y11 - this.aunfN) > this.nhkrxQ) {
                    this.kEFka3 = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.gzG2nSGx = x11;
                    this.aunfN = y11;
                    return true;
                }
            } else if (i10 == 2) {
                float x12 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f11 = x12 - this.gzG2nSGx;
                if (thumbScrollRange != 0) {
                    f10 = f11 / thumbScrollRange;
                } else {
                    f10 = f11 > 0.0f ? 1.0f : -1.0f;
                }
                if (AL02fFI.aXYSYCVY(this)) {
                    f10 = -f10;
                }
                float fOsx7Pl0E = osx7Pl0E(this.unpHX + f10, 0.0f, 1.0f);
                if (fOsx7Pl0E != this.unpHX) {
                    this.gzG2nSGx = x12;
                    setThumbPosition(fOsx7Pl0E);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.kEFka3 == 2) {
                yxejkub(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.kEFka3 = 0;
            this.lxTJQA.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void q1ORKN() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.cOkM2;
            if (string == null) {
                string = getResources().getString(phbrmr.GU39Hcg.abc_capital_on);
            }
            B7egvu.o2Yc6s8(this, string);
        }
    }

    public final void qLLw0g() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.ytgMq;
            if (string == null) {
                string = getResources().getString(phbrmr.GU39Hcg.abc_capital_off);
            }
            B7egvu.o2Yc6s8(this, string);
        }
    }

    public final Layout rjljd6i(CharSequence charSequence) {
        TextPaint textPaint = this.mmRtg;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().zDWsfFRp(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            q1ORKN();
        } else {
            qLLw0g();
        }
        if (getWindowToken() != null && isLaidOut()) {
            eszJ2B0a(zIsChecked);
        } else {
            zDWsfFRp();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.Lx1jI.rtsRj(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().ivfTYNl(z10);
        setTextOnInternal(this.cOkM2);
        setTextOffInternal(this.ytgMq);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z10) {
        this.gWHlGdCk = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().eszJ2B0a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.qLTwSRg != z10) {
            this.qLTwSRg = z10;
            requestLayout();
            if (z10) {
                uYRSwDm();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.xnFvJEz = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.ca3iT = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.bBHqyf = i10;
        requestLayout();
    }

    public void setSwitchTextAppearance(Context context, int i10) {
        UvR31Td uvR31TdOyaOvpOs = UvR31Td.oyaOvpOs(context, i10, phbrmr.JQAVH.TextAppearance);
        ColorStateList colorStateListELbhX59K = uvR31TdOyaOvpOs.eLbhX59K(phbrmr.JQAVH.TextAppearance_android_textColor);
        if (colorStateListELbhX59K != null) {
            this.iAc5tE = colorStateListELbhX59K;
        } else {
            this.iAc5tE = getTextColors();
        }
        int iOsx7Pl0E = uvR31TdOyaOvpOs.osx7Pl0E(phbrmr.JQAVH.TextAppearance_android_textSize, 0);
        if (iOsx7Pl0E != 0) {
            float f10 = iOsx7Pl0E;
            if (f10 != this.mmRtg.getTextSize()) {
                this.mmRtg.setTextSize(f10);
                requestLayout();
            }
        }
        uTIfLNK0(uvR31TdOyaOvpOs.qLLw0g(phbrmr.JQAVH.TextAppearance_android_typeface, -1), uvR31TdOyaOvpOs.qLLw0g(phbrmr.JQAVH.TextAppearance_android_textStyle, -1));
        if (uvR31TdOyaOvpOs.eszJ2B0a(phbrmr.JQAVH.TextAppearance_textAllCaps, false)) {
            this.kTQyJgB = new q0tmyt.MY3jR(getContext());
        } else {
            this.kTQyJgB = null;
        }
        setTextOnInternal(this.cOkM2);
        setTextOffInternal(this.ytgMq);
        uvR31TdOyaOvpOs.c1pvtY();
    }

    public void setSwitchTypeface(Typeface typeface, int i10) {
        if (i10 <= 0) {
            this.mmRtg.setFakeBoldText(false);
            this.mmRtg.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i10;
            this.mmRtg.setFakeBoldText((i11 & 1) != 0);
            this.mmRtg.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        qLLw0g();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            q1ORKN();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.njNibPNp;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.njNibPNp = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f10) {
        this.unpHX = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.zigsCJW = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.vo5p9AUA = colorStateList;
        this.zYD7SXW6 = true;
        aXYSYCVY();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.gmzPK = mode;
        this.xINpNt2d = true;
        aXYSYCVY();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.fdmP9GD;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.fdmP9GD = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.vskcqLTQ = colorStateList;
        this.dNE3s = true;
        eLbhX59K();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.pz7TsV = mode;
        this.i2VlO = true;
        eLbhX59K();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    public final void uTIfLNK0(int i10, int i11) {
        Typeface typeface;
        if (i10 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i10 != 2) {
            typeface = i10 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        setSwitchTypeface(typeface, i11);
    }

    public final void uYRSwDm() {
        if (this.dUMDR3 == null && this.pl7gz.aXYSYCVY() && androidx.emoji2.text.RFQ3AA8.qLLw0g()) {
            androidx.emoji2.text.RFQ3AA8 rfq3aa8ELbhX59K = androidx.emoji2.text.RFQ3AA8.eLbhX59K();
            int iDUI84 = rfq3aa8ELbhX59K.dUI84();
            if (iDUI84 == 3 || iDUI84 == 0) {
                AAnYcst aAnYcst = new AAnYcst(this);
                this.dUMDR3 = aAnYcst;
                rfq3aa8ELbhX59K.bsO5Vo(aAnYcst);
            }
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.njNibPNp || drawable == this.fdmP9GD;
    }

    public final void yxejkub(MotionEvent motionEvent) {
        this.kEFka3 = 0;
        boolean targetCheckedState = true;
        boolean z10 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z10) {
            this.lxTJQA.computeCurrentVelocity(1000);
            float xVelocity = this.lxTJQA.getXVelocity();
            if (Math.abs(xVelocity) <= this.c7YX1WU9) {
                targetCheckedState = getTargetCheckedState();
            } else if (!AL02fFI.aXYSYCVY(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        ivfTYNl(motionEvent);
    }

    public final void zDWsfFRp() {
        ObjectAnimator objectAnimator = this.qfNLGfG;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public void zPJpxWz() {
        setTextOnInternal(this.cOkM2);
        setTextOffInternal(this.ytgMq);
        requestLayout();
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vo5p9AUA = null;
        this.gmzPK = null;
        this.zYD7SXW6 = false;
        this.xINpNt2d = false;
        this.vskcqLTQ = null;
        this.pz7TsV = null;
        this.dNE3s = false;
        this.i2VlO = false;
        this.lxTJQA = VelocityTracker.obtain();
        this.gWHlGdCk = true;
        this.utI2b6 = new Rect();
        RNKsLmd.eszJ2B0a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.mmRtg = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = phbrmr.JQAVH.SwitchCompat;
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, iArr, i10, 0);
        B7egvu.ajI4U(this, context, iArr, attributeSet, uvR31TdBsO5Vo.jAM6dcNA(), i10, 0);
        Drawable drawableDUI84 = uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.SwitchCompat_android_thumb);
        this.njNibPNp = drawableDUI84;
        if (drawableDUI84 != null) {
            drawableDUI84.setCallback(this);
        }
        Drawable drawableDUI85 = uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.SwitchCompat_track);
        this.fdmP9GD = drawableDUI85;
        if (drawableDUI85 != null) {
            drawableDUI85.setCallback(this);
        }
        setTextOnInternal(uvR31TdBsO5Vo.mTWLV(phbrmr.JQAVH.SwitchCompat_android_textOn));
        setTextOffInternal(uvR31TdBsO5Vo.mTWLV(phbrmr.JQAVH.SwitchCompat_android_textOff));
        this.qLTwSRg = uvR31TdBsO5Vo.eszJ2B0a(phbrmr.JQAVH.SwitchCompat_showText, true);
        this.zigsCJW = uvR31TdBsO5Vo.osx7Pl0E(phbrmr.JQAVH.SwitchCompat_thumbTextPadding, 0);
        this.ca3iT = uvR31TdBsO5Vo.osx7Pl0E(phbrmr.JQAVH.SwitchCompat_switchMinWidth, 0);
        this.bBHqyf = uvR31TdBsO5Vo.osx7Pl0E(phbrmr.JQAVH.SwitchCompat_switchPadding, 0);
        this.xnFvJEz = uvR31TdBsO5Vo.eszJ2B0a(phbrmr.JQAVH.SwitchCompat_splitTrack, false);
        ColorStateList colorStateListELbhX59K = uvR31TdBsO5Vo.eLbhX59K(phbrmr.JQAVH.SwitchCompat_thumbTint);
        if (colorStateListELbhX59K != null) {
            this.vo5p9AUA = colorStateListELbhX59K;
            this.zYD7SXW6 = true;
        }
        PorterDuff.Mode modeIvfTYNl = RkdvoZ.ivfTYNl(uvR31TdBsO5Vo.qLLw0g(phbrmr.JQAVH.SwitchCompat_thumbTintMode, -1), null);
        if (this.gmzPK != modeIvfTYNl) {
            this.gmzPK = modeIvfTYNl;
            this.xINpNt2d = true;
        }
        if (this.zYD7SXW6 || this.xINpNt2d) {
            aXYSYCVY();
        }
        ColorStateList colorStateListELbhX59K2 = uvR31TdBsO5Vo.eLbhX59K(phbrmr.JQAVH.SwitchCompat_trackTint);
        if (colorStateListELbhX59K2 != null) {
            this.vskcqLTQ = colorStateListELbhX59K2;
            this.dNE3s = true;
        }
        PorterDuff.Mode modeIvfTYNl2 = RkdvoZ.ivfTYNl(uvR31TdBsO5Vo.qLLw0g(phbrmr.JQAVH.SwitchCompat_trackTintMode, -1), null);
        if (this.pz7TsV != modeIvfTYNl2) {
            this.pz7TsV = modeIvfTYNl2;
            this.i2VlO = true;
        }
        if (this.dNE3s || this.i2VlO) {
            eLbhX59K();
        }
        int iUYRSwDm = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.SwitchCompat_switchTextAppearance, 0);
        if (iUYRSwDm != 0) {
            setSwitchTextAppearance(context, iUYRSwDm);
        }
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.iKLSkMU1 = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        uvR31TdBsO5Vo.c1pvtY();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.nhkrxQ = viewConfiguration.getScaledTouchSlop();
        this.c7YX1WU9 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().eLbhX59K(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.mmRtg.getTypeface() == null || this.mmRtg.getTypeface().equals(typeface)) && (this.mmRtg.getTypeface() != null || typeface == null)) {
            return;
        }
        this.mmRtg.setTypeface(typeface);
        requestLayout();
        invalidate();
    }
}
