package com.paytmbank.bankCommon.utils;

import G8.CWlPQz9u;
import G8.QChIE25g;
import G8.UjGBKKw;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import ku.XbU7b;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PinEntryView extends ViewGroup {
    public String bBHqyf;
    public View.OnFocusChangeListener cOkM2;
    public int ca3iT;
    public int dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public int i2VlO;
    public int njNibPNp;
    public int pz7TsV;
    public RFQ3AA8 sRtu3PUY;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public int xINpNt2d;
    public EditText xnFvJEz;
    public boolean ytgMq;
    public int zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnFocusChangeListener {
        public MY3jR() {
        }

        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            PinEntryView pinEntryView;
            boolean z11;
            int length = PinEntryView.this.xnFvJEz.getText().length();
            int i10 = 0;
            while (true) {
                pinEntryView = PinEntryView.this;
                if (i10 >= pinEntryView.njNibPNp) {
                    break;
                }
                View childAt = pinEntryView.getChildAt(i10);
                if (z10) {
                    PinEntryView pinEntryView2 = PinEntryView.this;
                    int i11 = pinEntryView2.i2VlO;
                    z11 = true;
                    if (i11 != 1) {
                        if (i11 != 2) {
                            z11 = false;
                        } else if (i10 != length) {
                            int i12 = pinEntryView2.njNibPNp;
                            if (i10 != i12 - 1 || length != i12) {
                                z11 = false;
                            }
                        }
                    }
                } else {
                    z11 = false;
                }
                childAt.setSelected(z11);
                i10++;
            }
            pinEntryView.xnFvJEz.setSelection(length);
            PinEntryView pinEntryView3 = PinEntryView.this;
            View.OnFocusChangeListener onFocusChangeListener = pinEntryView3.cOkM2;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(pinEntryView3, z10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void a(String str);

        void c(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class c extends AppCompatTextView {
        public boolean njNibPNp;
        public Paint vo5p9AUA;

        public c(PinEntryView pinEntryView, Context context, boolean z10) {
            this(pinEntryView, context, null, z10);
        }

        public void dUI84(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // android.widget.TextView, android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (this.njNibPNp) {
                float width = getWidth() / 2;
                canvas.drawLine(width, 50.0f, width, getHeight() - 50, this.vo5p9AUA);
            }
        }

        public c(PinEntryView pinEntryView, Context context, AttributeSet attributeSet, boolean z10) {
            this(context, attributeSet, 0, z10);
        }

        public c(Context context, AttributeSet attributeSet, int i10, boolean z10) {
            super(context, attributeSet, i10);
            this.njNibPNp = z10;
            Paint paint = new Paint();
            this.vo5p9AUA = paint;
            paint.setStyle(Paint.Style.FILL);
            this.vo5p9AUA.setStrokeWidth(5.0f);
            this.vo5p9AUA.setColor(getResources().getColor(UjGBKKw.paytm_blue));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new MY3jR();
        public String njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.njNibPNp);
        }

        public e(Parcel parcel) {
            super(parcel);
            this.njNibPNp = parcel.readString();
        }
    }

    public PinEntryView(Context context) {
        this(context, null);
    }

    public void aXYSYCVY() {
        this.xnFvJEz.setText("");
    }

    public final void eszJ2B0a() {
        int i10 = 0;
        while (i10 < this.njNibPNp) {
            c cVar = new c(this, getContext(), i10 == 0);
            cVar.setWidth(this.gmzPK);
            cVar.setHeight(this.zYD7SXW6);
            cVar.setBackgroundResource(this.xINpNt2d);
            cVar.setTextColor(this.pz7TsV);
            cVar.setTextSize(0, this.vskcqLTQ);
            cVar.setGravity(17);
            cVar.setElevation(this.dNE3s);
            addView(cVar);
            i10++;
        }
        EditText editText = new EditText(getContext());
        this.xnFvJEz = editText;
        editText.setImportantForAccessibility(2);
        this.xnFvJEz.setBackgroundColor(getResources().getColor(R.color.transparent));
        this.xnFvJEz.setTextColor(getResources().getColor(R.color.transparent));
        this.xnFvJEz.setCursorVisible(false);
        this.xnFvJEz.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.njNibPNp)});
        this.xnFvJEz.setInputType(this.vo5p9AUA);
        this.xnFvJEz.setImeOptions(268435456);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(8);
        }
        this.xnFvJEz.setOnFocusChangeListener(new MY3jR());
        this.xnFvJEz.addTextChangedListener(new AAnYcst());
        addView(this.xnFvJEz);
    }

    public int getAccentColor() {
        return this.ca3iT;
    }

    public boolean getAccentRequiresFocus() {
        return this.ytgMq;
    }

    public int getAccentType() {
        return this.i2VlO;
    }

    public int getAccentWidth() {
        return this.zigsCJW;
    }

    public int getDigitBackground() {
        return this.xINpNt2d;
    }

    public int getDigitElevation() {
        return this.dNE3s;
    }

    public int getDigitHeight() {
        return this.zYD7SXW6;
    }

    public int getDigitSpacing() {
        return this.fdmP9GD;
    }

    public int getDigitTextColor() {
        return this.pz7TsV;
    }

    public int getDigitTextSize() {
        return this.vskcqLTQ;
    }

    public int getDigitWidth() {
        return this.gmzPK;
    }

    public int getDigits() {
        return this.njNibPNp;
    }

    public EditText getEditText() {
        return this.xnFvJEz;
    }

    public int getInputType() {
        return this.vo5p9AUA;
    }

    public String getMask() {
        return this.bBHqyf;
    }

    @Override // android.view.View
    public View.OnFocusChangeListener getOnFocusChangeListener() {
        return this.cOkM2;
    }

    public RFQ3AA8 getOnPinEnteredListener() {
        return this.sRtu3PUY;
    }

    public Editable getText() {
        return this.xnFvJEz.getText();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = 0;
        while (true) {
            int i15 = this.njNibPNp;
            if (i14 >= i15) {
                getChildAt(i15).layout(0, 0, 1, getMeasuredHeight());
                return;
            }
            View childAt = getChildAt(i14);
            int i16 = (this.gmzPK * i14) + (i14 > 0 ? this.fdmP9GD * i14 : 0);
            childAt.layout(getPaddingLeft() + i16 + this.dNE3s, getPaddingTop() + (this.dNE3s / 2), i16 + getPaddingLeft() + this.dNE3s + this.gmzPK, getPaddingTop() + (this.dNE3s / 2) + this.zYD7SXW6);
            i14++;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12 = this.gmzPK;
        int i13 = this.njNibPNp;
        int i14 = (i12 * i13) + (this.fdmP9GD * (i13 - 1));
        setMeasuredDimension(getPaddingLeft() + i14 + getPaddingRight() + (this.dNE3s * 2), this.zYD7SXW6 + getPaddingTop() + getPaddingBottom() + (this.dNE3s * 2));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            getChildAt(i15).measure(i14, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        try {
            this.xnFvJEz.setText(eVar.njNibPNp);
            this.xnFvJEz.setSelection(eVar.njNibPNp.length());
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        eVar.njNibPNp = this.xnFvJEz.getText().toString();
        return eVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        this.xnFvJEz.requestFocus();
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.xnFvJEz, 0);
        return true;
    }

    public void setDigitBackground(int i10) {
        this.xINpNt2d = i10;
        for (int i11 = 0; i11 < this.njNibPNp; i11++) {
            ((c) getChildAt(i11)).setBackgroundResource(i10);
        }
    }

    public void setDigitCurserInitialState(String str) {
        c cVar;
        for (int i10 = 0; i10 < this.njNibPNp && (cVar = (c) getChildAt(i10)) != null; i10++) {
            cVar.setText(str);
            if (i10 == 0) {
                cVar.dUI84(true);
            } else {
                cVar.dUI84(false);
            }
            cVar.invalidate();
        }
    }

    public void setDigits(int i10) {
        this.njNibPNp = i10;
        removeAllViews();
        if (i10 > 6) {
            int iQTUhfZ = Lx1jI.qTUhfZ((Activity) getContext());
            int dimension = (int) getContext().getResources().getDimension(QChIE25g.dimen_20dp);
            int iBsO5Vo = Lx1jI.bsO5Vo((int) getContext().getResources().getDimension(QChIE25g.pin_view_text_width));
            int i11 = (((iQTUhfZ - dimension) - dimension) - ((i10 - 1) * this.fdmP9GD)) / i10;
            if (iBsO5Vo > i11) {
                iBsO5Vo = i11;
            }
            this.gmzPK = iBsO5Vo;
            this.vskcqLTQ = Lx1jI.bsO5Vo((int) getContext().getResources().getDimension(QChIE25g.pin_view_text_size));
        }
        eszJ2B0a();
    }

    public void setMask(String str) {
        this.bBHqyf = str;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.cOkM2 = onFocusChangeListener;
    }

    public void setOnPinEnteredListener(RFQ3AA8 rfq3aa8) {
        this.sRtu3PUY = rfq3aa8;
    }

    public void setText(CharSequence charSequence) {
        try {
            int length = charSequence.length();
            int i10 = this.njNibPNp;
            if (length > i10) {
                charSequence = charSequence.subSequence(0, i10);
            }
            this.xnFvJEz.setText(charSequence);
            if (charSequence.length() > 0) {
                this.xnFvJEz.setSelection(charSequence.length());
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public PinEntryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PinEntryView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.bBHqyf = XbU7b.ANY_MARKER;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, CWlPQz9u.PinEntryView);
        this.njNibPNp = typedArrayObtainStyledAttributes.getInt(CWlPQz9u.PinEntryView_numDigits, 4);
        this.vo5p9AUA = typedArrayObtainStyledAttributes.getInt(CWlPQz9u.PinEntryView_pinInputType, 2);
        this.i2VlO = typedArrayObtainStyledAttributes.getInt(CWlPQz9u.PinEntryView_accentType, 0);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.gmzPK = typedArrayObtainStyledAttributes.getDimensionPixelSize(CWlPQz9u.PinEntryView_digitWidth, (int) TypedValue.applyDimension(1, 50.0f, displayMetrics));
        this.zYD7SXW6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(CWlPQz9u.PinEntryView_digitHeight, (int) TypedValue.applyDimension(1, 50.0f, displayMetrics));
        this.fdmP9GD = typedArrayObtainStyledAttributes.getDimensionPixelSize(CWlPQz9u.PinEntryView_digitSpacing, (int) TypedValue.applyDimension(1, 20.0f, displayMetrics));
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(CWlPQz9u.PinEntryView_digitTextSize, (int) TypedValue.applyDimension(2, 15.0f, displayMetrics));
        this.zigsCJW = typedArrayObtainStyledAttributes.getDimensionPixelSize(CWlPQz9u.PinEntryView_accentWidth, (int) TypedValue.applyDimension(1, 3.0f, displayMetrics));
        this.dNE3s = typedArrayObtainStyledAttributes.getDimensionPixelSize(CWlPQz9u.PinEntryView_digitElevation, 0);
        Resources.Theme theme = getContext().getTheme();
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr.windowBackground, typedValue, true);
        this.xINpNt2d = typedArrayObtainStyledAttributes.getResourceId(CWlPQz9u.PinEntryView_digitBackground, typedValue.resourceId);
        TypedValue typedValue2 = new TypedValue();
        theme.resolveAttribute(R.attr.textColorPrimary, typedValue2, true);
        this.pz7TsV = typedArrayObtainStyledAttributes.getColor(CWlPQz9u.PinEntryView_digitTextColor, typedValue2.resourceId > 0 ? getResources().getColor(typedValue2.resourceId) : typedValue2.data);
        TypedValue typedValue3 = new TypedValue();
        theme.resolveAttribute(R.attr.colorAccent, typedValue3, true);
        this.ca3iT = typedArrayObtainStyledAttributes.getColor(CWlPQz9u.PinEntryView_pinAccentColor, typedValue3.resourceId > 0 ? getResources().getColor(typedValue3.resourceId) : typedValue3.data);
        String string = typedArrayObtainStyledAttributes.getString(CWlPQz9u.PinEntryView_mask);
        if (string != null) {
            this.bBHqyf = string;
        }
        this.ytgMq = typedArrayObtainStyledAttributes.getBoolean(CWlPQz9u.PinEntryView_accentRequiresFocus, true);
        typedArrayObtainStyledAttributes.recycle();
        eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        /* JADX WARN: Code duplicated, block: B:32:0x009c  */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PinEntryView pinEntryView;
            int i10;
            RFQ3AA8 rfq3aa8;
            int length = editable.length();
            int i11 = 0;
            while (true) {
                pinEntryView = PinEntryView.this;
                i10 = pinEntryView.njNibPNp;
                if (i11 >= i10) {
                    break;
                }
                boolean z10 = true;
                if (editable.length() > i11) {
                    String str = PinEntryView.this.bBHqyf;
                    String strValueOf = (str == null || str.length() == 0) ? String.valueOf(editable.charAt(i11)) : PinEntryView.this.bBHqyf;
                    ((TextView) PinEntryView.this.getChildAt(i11)).setText(strValueOf);
                    c cVar = (c) PinEntryView.this.getChildAt(i11);
                    cVar.dUI84(false);
                    cVar.invalidate();
                    RFQ3AA8 rfq3aa9 = PinEntryView.this.sRtu3PUY;
                    if (rfq3aa9 != null) {
                        rfq3aa9.a(strValueOf);
                    }
                } else {
                    ((TextView) PinEntryView.this.getChildAt(i11)).setText("");
                    c cVar2 = (c) PinEntryView.this.getChildAt(i11);
                    if (i11 == editable.length()) {
                        cVar2.dUI84(true);
                        cVar2.invalidate();
                    } else {
                        cVar2.dUI84(false);
                        cVar2.invalidate();
                    }
                }
                if (PinEntryView.this.xnFvJEz.hasFocus()) {
                    View childAt = PinEntryView.this.getChildAt(i11);
                    PinEntryView pinEntryView2 = PinEntryView.this;
                    int i12 = pinEntryView2.i2VlO;
                    if (i12 != 1) {
                        if (i12 != 2) {
                            z10 = false;
                        } else if (i11 != length) {
                            int i13 = pinEntryView2.njNibPNp;
                            if (i11 != i13 - 1 || length != i13) {
                                z10 = false;
                            }
                        }
                    }
                    childAt.setSelected(z10);
                }
                i11++;
            }
            if (length != i10 || (rfq3aa8 = pinEntryView.sRtu3PUY) == null) {
                return;
            }
            rfq3aa8.c(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
