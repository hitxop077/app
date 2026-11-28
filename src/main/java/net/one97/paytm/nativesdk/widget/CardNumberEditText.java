package net.one97.paytm.nativesdk.widget;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CardNumberEditText extends TextInputEditText implements TextWatcher {
    private final int[] DEFAULT_SPACE_INDICES;
    private final int cardDigitThreshold;

    public CardNumberEditText(Context context) {
        super(context);
        this.DEFAULT_SPACE_INDICES = new int[]{4, 8, 12, 16};
        this.cardDigitThreshold = 19;
        init();
    }

    private void addSpans(Editable editable, int[] iArr) {
        int length = editable.length();
        for (int i10 : iArr) {
            if (i10 <= length) {
                editable.setSpan(new SpaceSpan(), i10 - 1, i10, 33);
            }
        }
    }

    private void init() {
        setInputType(2);
        addTextChangedListener(this);
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(19)});
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        for (Object obj : editable.getSpans(0, editable.length(), SpaceSpan.class)) {
            editable.removeSpan(obj);
        }
        addSpans(editable, this.DEFAULT_SPACE_INDICES);
    }

    public void setThreshhold(int i10) {
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
    }

    public CardNumberEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.DEFAULT_SPACE_INDICES = new int[]{4, 8, 12, 16};
        this.cardDigitThreshold = 19;
        init();
    }

    public CardNumberEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.DEFAULT_SPACE_INDICES = new int[]{4, 8, 12, 16};
        this.cardDigitThreshold = 19;
        init();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
