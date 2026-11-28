package com.paytmbank.walletnew.paymentslimit.utility;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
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
import com.paytmbank.walletnew.MsY3Fb1M;
import com.paytmbank.walletnew.QtOdFx9;
import com.paytmbank.walletnew.VxC6IxVA;
import ku.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class OTPEntryView extends ViewGroup {
    public String bBHqyf;
    public View.OnFocusChangeListener cOkM2;
    public int ca3iT;
    public int dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public int i2VlO;
    public int njNibPNp;
    public int pz7TsV;
    public boolean sRtu3PUY;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public int xINpNt2d;
    public EditText xnFvJEz;
    public int zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnFocusChangeListener {
        public MY3jR() {
        }

        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            OTPEntryView oTPEntryView;
            boolean z11;
            int length = OTPEntryView.this.xnFvJEz.getText().length();
            int i10 = 0;
            while (true) {
                oTPEntryView = OTPEntryView.this;
                if (i10 >= oTPEntryView.njNibPNp) {
                    break;
                }
                View childAt = oTPEntryView.getChildAt(i10);
                if (z10) {
                    OTPEntryView oTPEntryView2 = OTPEntryView.this;
                    int i11 = oTPEntryView2.i2VlO;
                    z11 = true;
                    if (i11 != 1) {
                        if (i11 != 2) {
                            z11 = false;
                        } else if (i10 != length) {
                            int i12 = oTPEntryView2.njNibPNp;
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
            oTPEntryView.xnFvJEz.setSelection(length);
            OTPEntryView oTPEntryView3 = OTPEntryView.this;
            View.OnFocusChangeListener onFocusChangeListener = oTPEntryView3.cOkM2;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(oTPEntryView3, z10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class c extends AppCompatTextView {
        public Paint njNibPNp;

        public c(OTPEntryView oTPEntryView, Context context) {
            this(oTPEntryView, context, null);
        }

        @Override // android.widget.TextView, android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (isSelected() || !OTPEntryView.this.sRtu3PUY) {
                canvas.drawRect(0.0f, getHeight() - OTPEntryView.this.zigsCJW, getWidth(), getHeight(), this.njNibPNp);
            }
        }

        public c(OTPEntryView oTPEntryView, Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public c(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            Paint paint = new Paint();
            this.njNibPNp = paint;
            paint.setStyle(Paint.Style.FILL);
            this.njNibPNp.setColor(OTPEntryView.this.ca3iT);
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

    public OTPEntryView(Context context) {
        this(context, null);
    }

    public final void eszJ2B0a() {
        for (int i10 = 0; i10 < this.njNibPNp; i10++) {
            c cVar = new c(this, getContext());
            cVar.setWidth(this.gmzPK);
            cVar.setHeight(this.zYD7SXW6);
            cVar.setBackgroundResource(this.xINpNt2d);
            cVar.setTextColor(this.pz7TsV);
            cVar.setTextSize(0, this.vskcqLTQ);
            cVar.setGravity(17);
            cVar.setElevation(this.dNE3s);
            if (i10 == 0) {
                cVar.setBackgroundResource(VxC6IxVA.wallet_payment_limit_blue_et_bg);
            } else {
                cVar.setBackgroundResource(VxC6IxVA.wallet_payment_limit_grey_et_bg);
            }
            addView(cVar);
        }
        EditText editText = new EditText(getContext());
        this.xnFvJEz = editText;
        editText.setBackgroundColor(getResources().getColor(R.color.transparent));
        this.xnFvJEz.setTextColor(getResources().getColor(R.color.transparent));
        this.xnFvJEz.setCursorVisible(false);
        this.xnFvJEz.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.njNibPNp)});
        this.xnFvJEz.setInputType(this.vo5p9AUA);
        this.xnFvJEz.setImeOptions(268435456);
        this.xnFvJEz.setOnFocusChangeListener(new MY3jR());
        this.xnFvJEz.addTextChangedListener(new AAnYcst());
        addView(this.xnFvJEz);
    }

    public int getAccentColor() {
        return this.ca3iT;
    }

    public boolean getAccentRequiresFocus() {
        return this.sRtu3PUY;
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
        return null;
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
        this.xnFvJEz.setText(eVar.njNibPNp);
        this.xnFvJEz.setSelection(eVar.njNibPNp.length());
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

    public void setMask(String str) {
        this.bBHqyf = str;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.cOkM2 = onFocusChangeListener;
    }

    public void setText(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = this.njNibPNp;
        if (length > i10) {
            charSequence = charSequence.subSequence(0, i10);
        }
        this.xnFvJEz.setText(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public OTPEntryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OTPEntryView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.bBHqyf = XbU7b.ANY_MARKER;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, MsY3Fb1M.WalletOTPEntryView);
        this.njNibPNp = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletOTPEntryView_pbnumDigitsWallet, 6);
        this.vo5p9AUA = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletOTPEntryView_pbpinInputTypeWallet, 2);
        this.i2VlO = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletOTPEntryView_walletpbaccentTypeWallet, 0);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.gmzPK = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletOTPEntryView_pbdigitWidthWallet, (int) TypedValue.applyDimension(1, 50.0f, displayMetrics));
        this.zYD7SXW6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletOTPEntryView_pbdigitHeightWallet, (int) TypedValue.applyDimension(1, 50.0f, displayMetrics));
        this.fdmP9GD = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletOTPEntryView_pbdigitSpacingWallet, (int) TypedValue.applyDimension(1, 20.0f, displayMetrics));
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletOTPEntryView_pbdigitTextSizeWallet, (int) TypedValue.applyDimension(2, 15.0f, displayMetrics));
        this.zigsCJW = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletOTPEntryView_pbaccentWidthWallet, (int) TypedValue.applyDimension(1, 3.0f, displayMetrics));
        this.dNE3s = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletOTPEntryView_pbdigitElevationWallet, 0);
        Resources.Theme theme = getContext().getTheme();
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr.windowBackground, typedValue, true);
        this.xINpNt2d = typedArrayObtainStyledAttributes.getResourceId(MsY3Fb1M.WalletOTPEntryView_pbdigitBackgroundWallet, typedValue.resourceId);
        TypedValue typedValue2 = new TypedValue();
        theme.resolveAttribute(R.attr.textColorPrimary, typedValue2, true);
        this.pz7TsV = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.WalletOTPEntryView_pbdigitTextColorWallet, typedValue2.resourceId > 0 ? getResources().getColor(typedValue2.resourceId) : typedValue2.data);
        TypedValue typedValue3 = new TypedValue();
        theme.resolveAttribute(QtOdFx9.colorAccent, typedValue3, true);
        this.ca3iT = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.WalletOTPEntryView_pbpinAccentColorWallet, typedValue3.resourceId > 0 ? getResources().getColor(typedValue3.resourceId) : typedValue3.data);
        String string = typedArrayObtainStyledAttributes.getString(MsY3Fb1M.WalletOTPEntryView_pbmaskWallet);
        if (string != null) {
            this.bBHqyf = string;
        }
        this.sRtu3PUY = typedArrayObtainStyledAttributes.getBoolean(MsY3Fb1M.WalletOTPEntryView_pbaccentRequiresFocusWallet, true);
        typedArrayObtainStyledAttributes.recycle();
        eszJ2B0a();
    }

    public void setOnPinEnteredListener(RFQ3AA8 rfq3aa8) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0095  */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int length = editable.length();
            for (int i10 = 0; i10 < OTPEntryView.this.njNibPNp; i10++) {
                if (editable.length() > i10) {
                    String str = OTPEntryView.this.bBHqyf;
                    ((TextView) OTPEntryView.this.getChildAt(i10)).setText((str == null || str.length() == 0) ? String.valueOf(editable.charAt(i10)) : OTPEntryView.this.bBHqyf);
                    ((c) OTPEntryView.this.getChildAt(i10)).setBackgroundResource(VxC6IxVA.wallet_payment_limit_grey_et_bg);
                    OTPEntryView.this.getClass();
                } else {
                    ((TextView) OTPEntryView.this.getChildAt(i10)).setText("");
                    c cVar = (c) OTPEntryView.this.getChildAt(i10);
                    if (i10 == editable.length()) {
                        cVar.setBackgroundResource(VxC6IxVA.wallet_payment_limit_blue_et_bg);
                    } else {
                        cVar.setBackgroundResource(VxC6IxVA.wallet_payment_limit_grey_et_bg);
                    }
                }
                if (OTPEntryView.this.xnFvJEz.hasFocus()) {
                    View childAt = OTPEntryView.this.getChildAt(i10);
                    OTPEntryView oTPEntryView = OTPEntryView.this;
                    int i11 = oTPEntryView.i2VlO;
                    boolean z10 = true;
                    if (i11 != 1) {
                        if (i11 != 2) {
                            z10 = false;
                        } else if (i10 != length) {
                            int i12 = oTPEntryView.njNibPNp;
                            if (i10 != i12 - 1 || length != i12) {
                                z10 = false;
                            }
                        }
                    }
                    childAt.setSelected(z10);
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
