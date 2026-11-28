package net.one97.paytm.common.widgets;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.paytm.utility.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFloatingLabel extends FrameLayout {
    public int bBHqyf;
    public int cOkM2;
    public int ca3iT;
    public int dNE3s;
    public String fdmP9GD;
    public RFQ3AA8 gmzPK;
    public int i2VlO;
    public EditText njNibPNp;
    public boolean pz7TsV;
    public boolean sRtu3PUY;
    public RoboTextView vo5p9AUA;
    public boolean vskcqLTQ;
    public Bundle xINpNt2d;
    public int xnFvJEz;
    public boolean zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RFQ3AA8 {
        @Override // net.one97.paytm.common.widgets.CJRFloatingLabel.RFQ3AA8
        public void aXYSYCVY(View view) {
            eLbhX59K(view, true);
        }

        public final void eLbhX59K(View view, boolean z10) {
            float height = view.getHeight() / 2;
            float f10 = z10 ? height : 0.0f;
            if (z10) {
                height = 0.0f;
            }
            view.setY(f10);
            view.animate().alpha(z10 ? 1.0f : 0.0f).y(height);
        }

        @Override // net.one97.paytm.common.widgets.CJRFloatingLabel.RFQ3AA8
        public void eszJ2B0a(View view) {
            eLbhX59K(view, false);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnFocusChangeListener {
        public final /* synthetic */ Context njNibPNp;

        public MY3jR(Context context) {
            this.njNibPNp = context;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (view.getId() != NUIvmoc.fl_edit_text || z10) {
                return;
            }
            ((InputMethodManager) this.njNibPNp.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CJRFloatingLabel.zDWsfFRp(CJRFloatingLabel.this);
            String string = (editable == null || TextUtils.isEmpty(editable.toString().trim())) ? null : editable.toString();
            if (string == null) {
                if (CJRFloatingLabel.this.zYD7SXW6) {
                    CJRFloatingLabel.this.gmzPK.eszJ2B0a(CJRFloatingLabel.this.vo5p9AUA);
                    CJRFloatingLabel.this.zYD7SXW6 = false;
                }
            } else if (!CJRFloatingLabel.this.zYD7SXW6) {
                CJRFloatingLabel.this.zYD7SXW6 = true;
                CJRFloatingLabel.this.gmzPK.aXYSYCVY(CJRFloatingLabel.this.vo5p9AUA);
            }
            CJRFloatingLabel.this.setHintTextWithPrefix(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CJRFloatingLabel.zDWsfFRp(CJRFloatingLabel.this);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CJRFloatingLabel.zDWsfFRp(CJRFloatingLabel.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(View view);

        void eszJ2B0a(View view);
    }

    public CJRFloatingLabel(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintTextWithPrefix(String str) {
        String str2 = this.fdmP9GD;
        if (str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (str == null || TextUtils.isEmpty(str.trim())) {
            this.njNibPNp.setHint(this.fdmP9GD);
        } else {
            this.vo5p9AUA.setText(this.fdmP9GD);
        }
    }

    public static /* bridge */ /* synthetic */ LNd998w zDWsfFRp(CJRFloatingLabel cJRFloatingLabel) {
        cJRFloatingLabel.getClass();
        return null;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (this.pz7TsV) {
            throw new UnsupportedOperationException("ChildViews not Supported");
        }
        super.addView(view);
    }

    public final void dUI84(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        CharSequence text;
        CharSequence text2;
        int i11;
        int i12;
        int i13;
        int iELbhX59K;
        boolean z10;
        int i14 = NUIvmoc.fl_edit_text;
        int i15 = NUIvmoc.fl_label_view;
        if (attributeSet == null) {
            i13 = AXWzg4r.lyt_floating_label;
            iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, U080F.color_909090);
            resourceId2 = i15;
            i11 = 0;
            i12 = 0;
            text = null;
            text2 = null;
            resourceId = i14;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.CJRFloatingLabel, i10, 0);
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(Jg4Z0Io9.CJRFloatingLabel_android_layout, AXWzg4r.lyt_floating_label);
            resourceId = typedArrayObtainStyledAttributes.getResourceId(Jg4Z0Io9.CJRFloatingLabel_editTextId, i14);
            resourceId2 = typedArrayObtainStyledAttributes.getResourceId(Jg4Z0Io9.CJRFloatingLabel_labelId, i15);
            text = typedArrayObtainStyledAttributes.getText(Jg4Z0Io9.CJRFloatingLabel_android_text);
            text2 = typedArrayObtainStyledAttributes.getText(Jg4Z0Io9.CJRFloatingLabel_android_hint);
            int color = typedArrayObtainStyledAttributes.getColor(Jg4Z0Io9.CJRFloatingLabel_textHintColor, fc6oya3h.RFQ3AA8.eLbhX59K(context, U080F.color_909090));
            typedArrayObtainStyledAttributes.getColor(Jg4Z0Io9.CJRFloatingLabel_floatLabelColor, 0);
            i11 = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.CJRFloatingLabel_android_imeOptions, 0);
            i12 = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.CJRFloatingLabel_android_inputType, 1);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(Jg4Z0Io9.CJRFloatingLabel_isHintPrefixRequired, false);
            this.dNE3s = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.CJRFloatingLabel_android_maxLength, -1);
            this.i2VlO = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.CJRFloatingLabel_android_maxEms, -1);
            this.zigsCJW = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.CJRFloatingLabel_android_minWidth, -1);
            this.ca3iT = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.CJRFloatingLabel_android_minHeight, -1);
            this.bBHqyf = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.CJRFloatingLabel_android_maxWidth, -1);
            this.xnFvJEz = typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.CJRFloatingLabel_android_maxHeight, -1);
            this.cOkM2 = typedArrayObtainStyledAttributes.getColor(Jg4Z0Io9.CJRFloatingLabel_android_background, fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent));
            this.sRtu3PUY = typedArrayObtainStyledAttributes.getBoolean(Jg4Z0Io9.CJRFloatingLabel_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
            i13 = resourceId3;
            iELbhX59K = color;
        }
        View.inflate(context, i13, this);
        EditText editText = (EditText) findViewById(resourceId);
        this.njNibPNp = editText;
        if (editText == null) {
            this.njNibPNp = (EditText) findViewById(i14);
        }
        EditText editText2 = this.njNibPNp;
        if (editText2 == null) {
            throw new RuntimeException("Your layout must have an EditText whose ID is @id/edit_text");
        }
        if (resourceId != i14) {
            editText2.setId(resourceId);
        }
        this.njNibPNp.setHint(text2);
        this.njNibPNp.setText(text);
        this.njNibPNp.setEnabled(this.sRtu3PUY);
        int i16 = this.cOkM2;
        if (i16 != -1) {
            this.njNibPNp.setBackgroundColor(i16);
        }
        this.njNibPNp.setHintTextColor(iELbhX59K);
        if (i11 != 0) {
            this.njNibPNp.setImeOptions(i11);
        }
        if (i12 != 0) {
            this.njNibPNp.setInputType(i12);
        }
        int i17 = this.dNE3s;
        if (i17 != -1) {
            setMaxLength(i17);
        }
        int i18 = this.i2VlO;
        if (i18 != -1) {
            setMaxEms(i18);
        }
        int i19 = this.zigsCJW;
        if (i19 != -1) {
            this.njNibPNp.setMinWidth(i19);
        }
        int i20 = this.ca3iT;
        if (i20 != -1) {
            this.njNibPNp.setMinHeight(i20);
        }
        int i21 = this.bBHqyf;
        if (i21 != -1) {
            this.njNibPNp.setMaxWidth(i21);
        }
        int i22 = this.xnFvJEz;
        if (i22 != -1) {
            this.njNibPNp.setMaxHeight(i22);
        }
        RoboTextView roboTextView = (RoboTextView) findViewById(resourceId2);
        this.vo5p9AUA = roboTextView;
        if (roboTextView == null) {
            this.vo5p9AUA = (RoboTextView) findViewById(i15);
        }
        RoboTextView roboTextView2 = this.vo5p9AUA;
        if (roboTextView2 == null) {
            throw new RuntimeException("Your layout must have a TextView whose ID is @id/float_label");
        }
        if (resourceId2 != i15) {
            roboTextView2.setId(resourceId2);
        }
        this.vo5p9AUA.setText(this.njNibPNp.getHint());
        this.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, U080F.color_adadad));
        this.njNibPNp.addTextChangedListener(new N1vNRFSd());
        if (this.njNibPNp.getText().length() == 0) {
            this.vo5p9AUA.setAlpha(0.0f);
            this.zYD7SXW6 = false;
            z10 = true;
        } else {
            this.vo5p9AUA.setVisibility(0);
            z10 = true;
            this.zYD7SXW6 = true;
        }
        this.pz7TsV = z10;
        this.njNibPNp.setOnFocusChangeListener(new MY3jR(context));
    }

    public EditText getEditText() {
        return this.njNibPNp;
    }

    public TextView getFloatingLabel() {
        return this.vo5p9AUA;
    }

    public CharSequence getText() {
        EditText editText = this.njNibPNp;
        return (editText == null || TextUtils.isEmpty(editText.getText())) ? "" : this.njNibPNp.getText();
    }

    public final void oZ7qYn(View view, int i10, int i11, int i12, int i13) {
        int i14;
        if (view.getVisibility() != 8) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i15 = i11 + layoutParams.topMargin;
            int i16 = layoutParams.gravity;
            if (i16 == -1) {
                i16 = 8388659;
            }
            int absoluteGravity = Gravity.getAbsoluteGravity(i16, getLayoutDirection()) & 7;
            if (absoluteGravity != 1) {
                i14 = absoluteGravity != 8388613 ? i10 + layoutParams.leftMargin : (i12 - measuredWidth) - layoutParams.rightMargin;
            } else {
                i14 = ((i10 + (((i12 - i10) - measuredWidth) / 2)) + layoutParams.leftMargin) - layoutParams.rightMargin;
            }
            view.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i12 - i10) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = (i13 - i11) - getPaddingBottom();
        oZ7qYn(this.vo5p9AUA, paddingLeft, paddingTop, paddingRight, paddingBottom);
        oZ7qYn(this.njNibPNp, paddingLeft, paddingTop + this.vo5p9AUA.getMeasuredHeight(), paddingRight, paddingBottom);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        Bundle bundle = this.xINpNt2d;
        if (bundle != null) {
            this.njNibPNp.onRestoreInstanceState(bundle.getParcelable("saveStateEditText"));
            this.vo5p9AUA.onRestoreInstanceState(this.xINpNt2d.getParcelable("saveStateLabel"));
            if (this.xINpNt2d.getBoolean("saveStateFocus", false)) {
                this.njNibPNp.requestFocus();
            }
            this.xINpNt2d = null;
        }
        measureChild(this.njNibPNp, i10, i11);
        measureChild(this.vo5p9AUA, i10, i11);
        setMeasuredDimension(zPJpxWz(i10), rjljd6i(i11));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            if (bundle.getBoolean("saveStateTag", false)) {
                this.xINpNt2d = bundle;
                super.onRestoreInstanceState(bundle.getParcelable("saveStateParent"));
                return;
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("saveStateEditText", this.njNibPNp.onSaveInstanceState());
        bundle.putParcelable("saveStateLabel", this.vo5p9AUA.onSaveInstanceState());
        bundle.putBoolean("saveStateFocus", this.njNibPNp.isFocused());
        bundle.putBoolean("saveStateTag", true);
        bundle.putParcelable("saveStateParent", parcelableOnSaveInstanceState);
        return bundle;
    }

    public final int rjljd6i(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int iMax = Math.max(this.njNibPNp.getMeasuredHeight() + this.vo5p9AUA.getMeasuredHeight() + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight());
        return mode == Integer.MIN_VALUE ? Math.min(iMax, size) : iMax;
    }

    public void setEdiTextFocusable(boolean z10) {
        this.njNibPNp.setFocusable(z10);
    }

    public void setEdittextEditable(boolean z10) {
        this.njNibPNp.setFocusable(z10);
        this.njNibPNp.setClickable(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.njNibPNp.setEnabled(z10);
    }

    public void setHintPrefix(boolean z10) {
        this.vskcqLTQ = z10;
    }

    public void setHintText(int i10) {
        String string = getContext().getString(i10);
        this.fdmP9GD = string;
        setHintText(string);
    }

    public void setMaxEms(int i10) {
        this.njNibPNp.setMaxEms(i10);
    }

    public void setMaxLength(int i10) {
        this.njNibPNp.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
    }

    public void setText(int i10) {
        this.njNibPNp.setText(i10);
    }

    public final int zPJpxWz(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int iMax = Math.max(Math.max(this.njNibPNp.getMeasuredWidth(), this.vo5p9AUA.getMeasuredWidth()), getSuggestedMinimumWidth()) + getPaddingLeft() + getPaddingRight();
        return mode == Integer.MIN_VALUE ? Math.min(iMax, size) : iMax;
    }

    public CJRFloatingLabel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setText(char[] cArr, int i10, int i11) {
        this.njNibPNp.setText(cArr, i10, i11);
    }

    public CJRFloatingLabel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.gmzPK = new AAnYcst();
        this.fdmP9GD = null;
        this.vskcqLTQ = false;
        this.pz7TsV = false;
        this.dNE3s = -1;
        this.i2VlO = -1;
        this.zigsCJW = -1;
        this.ca3iT = -1;
        this.bBHqyf = -1;
        this.xnFvJEz = -1;
        this.cOkM2 = -1;
        this.sRtu3PUY = true;
        dUI84(context, attributeSet, i10);
    }

    public void setHintText(String str) {
        this.fdmP9GD = str;
        setHintTextWithPrefix("");
    }

    public void setText(int i10, TextView.BufferType bufferType) {
        this.njNibPNp.setText(i10, bufferType);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        if (!this.pz7TsV) {
            super.addView(view, i10);
            return;
        }
        throw new UnsupportedOperationException("ChildViews not Supported");
    }

    public void setText(CharSequence charSequence) {
        this.njNibPNp.setText(charSequence);
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.njNibPNp.setText(charSequence, bufferType);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!this.pz7TsV) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new UnsupportedOperationException("ChildViews not Supported");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, int i11) {
        if (!this.pz7TsV) {
            super.addView(view, i10, i11);
            return;
        }
        throw new UnsupportedOperationException("ChildViews not Supported");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (!this.pz7TsV) {
            super.addView(view, layoutParams);
            return;
        }
        throw new UnsupportedOperationException("ChildViews not Supported");
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
    }
}
