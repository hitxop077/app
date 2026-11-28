package com.paytm.android.chat.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.card.MaterialCardView;
import com.paytm.android.chat.IMpOqqn;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.RkdvoZ;
import com.paytm.android.chat.utils.CustomAmountTextInputEditText;
import com.paytm.android.chat.utils.O5Z56VT6;
import com.paytm.android.chat.view.AmountInputLayout;
import com.paytm.utility.RoboTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ#\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u001f2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*R\"\u00100\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\"R\"\u00104\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u0010\"R?\u0010>\u001a\u001f\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\f\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010E\u001a\u00020\t2\u0006\u0010?\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010\u0014R*\u0010I\u001a\u00020\t2\u0006\u0010?\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010A\u001a\u0004\bG\u0010C\"\u0004\bH\u0010\u0014R*\u0010M\u001a\u00020\t2\u0006\u0010?\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010A\u001a\u0004\bK\u0010C\"\u0004\bL\u0010\u0014R\u0017\u0010S\u001a\u00020N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010Y\u001a\u00020T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR*\u0010]\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010,\u001a\u0004\b[\u0010.\"\u0004\b\\\u0010\"R*\u0010a\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010,\u001a\u0004\b_\u0010.\"\u0004\b`\u0010\"¨\u0006b"}, d2 = {"Lcom/paytm/android/chat/view/AmountInputLayout;", "Lcom/google/android/material/card/MaterialCardView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "yxejkub", "(Landroid/util/AttributeSet;I)V", "rJCQt16", "()V", "oyaOvpOs", "errorColor", "setError", "(I)V", "jAM6dcNA", "", "text", "setAmount", "(Ljava/lang/String;)V", "", "uTIfLNK0", "()Ljava/lang/Double;", "uYRSwDm", "()Ljava/lang/String;", "", "allow", "setAllowOnlyZero", "(Z)V", "", "size", "setTextSize", "(F)V", "Landroid/view/MotionEvent;", GAUtil.EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "lw3QOa", "Z", "getSelectAllOnFocus", "()Z", "setSelectAllOnFocus", "selectAllOnFocus", "qLTwSRg", "getPlaceCursorAtLastPosition", "setPlaceCursorAtLastPosition", "placeCursorAtLastPosition", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "kEFka3", "Lkotlin/jvm/functions/Function1;", "getTextChangeListener", "()Lkotlin/jvm/functions/Function1;", "setTextChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "textChangeListener", "value", "nhkrxQ", "I", "getTextColor", "()I", "setTextColor", "textColor", "gzG2nSGx", "getTextHintColor", "setTextHintColor", "textHintColor", "aunfN", "getBackgroundStrokeColor", "setBackgroundStrokeColor", "backgroundStrokeColor", "Lcom/paytm/utility/RoboTextView;", "lxTJQA", "Lcom/paytm/utility/RoboTextView;", "getTvRupee", "()Lcom/paytm/utility/RoboTextView;", "tvRupee", "Lcom/paytm/android/chat/utils/CustomAmountTextInputEditText;", "c7YX1WU9", "Lcom/paytm/android/chat/utils/CustomAmountTextInputEditText;", "getEtAmount", "()Lcom/paytm/android/chat/utils/CustomAmountTextInputEditText;", "etAmount", "unpHX", "getSetStroke", "setSetStroke", "setStroke", "jac3rpKK", "getTouchEnable", "setTouchEnable", "touchEnable", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmountInputLayout extends MaterialCardView {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public int backgroundStrokeColor;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final CustomAmountTextInputEditText etAmount;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public int textHintColor;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean touchEnable;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Function1 textChangeListener;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean selectAllOnFocus;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final RoboTextView tvRupee;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean placeCursorAtLastPosition;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean setStroke;

    public AmountInputLayout(Context context) {
        super(new ContextThemeWrapper(context, RkdvoZ.Theme_MaterialComponents_Light));
        this.placeCursorAtLastPosition = true;
        this.textChangeListener = new Function1() { // from class: m3.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AmountInputLayout.rtsRj((String) obj);
            }
        };
        this.textColor = NUIvmoc.chat_color_101010;
        this.textHintColor = NUIvmoc.chat_color_8A101010;
        this.backgroundStrokeColor = NUIvmoc.chat_color_21101010;
        this.touchEnable = true;
        View viewInflate = View.inflate(getContext(), Jg4Z0Io9.chat_inputbox_rupee_symbol, this);
        setBackground(null);
        setElevation(0.0f);
        View viewFindViewById = viewInflate.findViewById(JmXmcSi.tvRupeeSymbol);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvRupee = (RoboTextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(JmXmcSi.etAmount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        CustomAmountTextInputEditText customAmountTextInputEditText = (CustomAmountTextInputEditText) viewFindViewById2;
        this.etAmount = customAmountTextInputEditText;
        setContentPadding(15, 0, 15, 0);
        customAmountTextInputEditText.addTextChangedListener(new MY3jR());
        rJCQt16();
    }

    public static /* synthetic */ void mTWLV(AmountInputLayout amountInputLayout, AttributeSet attributeSet, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        amountInputLayout.yxejkub(attributeSet, i10);
    }

    private final void rJCQt16() {
        if (this.setStroke) {
            setStrokeWidth(1);
            setStrokeColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), this.backgroundStrokeColor));
            setRadius(O5Z56VT6.aXYSYCVY(36.0f));
        }
        oyaOvpOs();
    }

    public static final Unit rtsRj(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public final int getBackgroundStrokeColor() {
        return this.backgroundStrokeColor;
    }

    public final CustomAmountTextInputEditText getEtAmount() {
        return this.etAmount;
    }

    public final boolean getPlaceCursorAtLastPosition() {
        return this.placeCursorAtLastPosition;
    }

    public final boolean getSelectAllOnFocus() {
        return this.selectAllOnFocus;
    }

    public final boolean getSetStroke() {
        return this.setStroke;
    }

    public final Function1<String, Unit> getTextChangeListener() {
        return this.textChangeListener;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final int getTextHintColor() {
        return this.textHintColor;
    }

    public final boolean getTouchEnable() {
        return this.touchEnable;
    }

    public final RoboTextView getTvRupee() {
        return this.tvRupee;
    }

    public final void jAM6dcNA() {
        setTextColor(NUIvmoc.chat_color_101010);
        setTextHintColor(NUIvmoc.chat_color_8A101010);
        setBackgroundStrokeColor(NUIvmoc.chat_color_21101010);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.touchEnable) {
            return true;
        }
        Integer numValueOf = event != null ? Integer.valueOf(event.getActionMasked()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            this.etAmount.requestFocus();
            if (this.placeCursorAtLastPosition) {
                CustomAmountTextInputEditText customAmountTextInputEditText = this.etAmount;
                Editable text = customAmountTextInputEditText.getText();
                customAmountTextInputEditText.setSelection(text != null ? text.length() : 0);
            }
            p403n3.MY3jR.aXYSYCVY(this.etAmount);
        }
        return true;
    }

    public final void oyaOvpOs() {
        if (this.etAmount.length() == 0) {
            this.tvRupee.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), this.textHintColor));
        } else {
            this.tvRupee.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), this.textColor));
        }
    }

    public final void setAllowOnlyZero(boolean allow) {
        this.etAmount.i2VlO = allow;
    }

    public final void setAmount(String text) {
        CustomAmountTextInputEditText customAmountTextInputEditText = this.etAmount;
        customAmountTextInputEditText.setText(customAmountTextInputEditText.oZ7qYn(text));
    }

    public final void setBackgroundStrokeColor(int i10) {
        this.backgroundStrokeColor = i10;
        if (this.setStroke) {
            setStrokeColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), this.backgroundStrokeColor));
        }
    }

    public final void setError(int errorColor) {
        setTextColor(errorColor);
        setTextHintColor(errorColor);
        setBackgroundStrokeColor(errorColor);
    }

    public final void setPlaceCursorAtLastPosition(boolean z10) {
        this.placeCursorAtLastPosition = z10;
    }

    public final void setSelectAllOnFocus(boolean z10) {
        this.selectAllOnFocus = z10;
    }

    public final void setSetStroke(boolean z10) {
        this.setStroke = z10;
        rJCQt16();
    }

    public final void setTextChangeListener(Function1<? super String, Unit> function1) {
        this.textChangeListener = function1;
    }

    public final void setTextColor(int i10) {
        this.textColor = i10;
        this.tvRupee.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i10));
        this.etAmount.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i10));
    }

    public final void setTextHintColor(int i10) {
        this.textHintColor = i10;
        this.etAmount.setHintTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i10));
    }

    public final void setTextSize(float size) {
        this.tvRupee.setTextSize(size);
        this.etAmount.setTextSize(size);
    }

    public final void setTouchEnable(boolean z10) {
        this.touchEnable = z10;
        this.etAmount.setFocusable(z10);
        this.etAmount.setFocusableInTouchMode(this.touchEnable);
    }

    public final Double uTIfLNK0() {
        return this.etAmount.getAmount();
    }

    public final String uYRSwDm() {
        Double amount = this.etAmount.getAmount();
        if (amount != null) {
            return amount.toString();
        }
        return null;
    }

    public final void yxejkub(AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, IMpOqqn.AmountInputLayout, defStyleAttr, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.placeCursorAtLastPosition = typedArrayObtainStyledAttributes.getBoolean(IMpOqqn.AmountInputLayout_placeCursorAtLastPosition, true);
            this.selectAllOnFocus = typedArrayObtainStyledAttributes.getBoolean(IMpOqqn.AmountInputLayout_selectAllOnFocus, false);
            typedArrayObtainStyledAttributes.recycle();
            this.etAmount.setSelectAllOnFocus(this.selectAllOnFocus);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public AmountInputLayout(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, RkdvoZ.Theme_MaterialComponents_Light), attributeSet);
        this.placeCursorAtLastPosition = true;
        this.textChangeListener = new Function1() { // from class: m3.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AmountInputLayout.rtsRj((String) obj);
            }
        };
        this.textColor = NUIvmoc.chat_color_101010;
        this.textHintColor = NUIvmoc.chat_color_8A101010;
        this.backgroundStrokeColor = NUIvmoc.chat_color_21101010;
        this.touchEnable = true;
        View viewInflate = View.inflate(getContext(), Jg4Z0Io9.chat_inputbox_rupee_symbol, this);
        setBackground(null);
        setElevation(0.0f);
        View viewFindViewById = viewInflate.findViewById(JmXmcSi.tvRupeeSymbol);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvRupee = (RoboTextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(JmXmcSi.etAmount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        CustomAmountTextInputEditText customAmountTextInputEditText = (CustomAmountTextInputEditText) viewFindViewById2;
        this.etAmount = customAmountTextInputEditText;
        setContentPadding(15, 0, 15, 0);
        customAmountTextInputEditText.addTextChangedListener(new AAnYcst());
        rJCQt16();
        mTWLV(this, attributeSet, 0, 2, null);
    }

    public AmountInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(new ContextThemeWrapper(context, RkdvoZ.Theme_MaterialComponents_Light), attributeSet, i10);
        this.placeCursorAtLastPosition = true;
        this.textChangeListener = new Function1() { // from class: m3.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AmountInputLayout.rtsRj((String) obj);
            }
        };
        this.textColor = NUIvmoc.chat_color_101010;
        this.textHintColor = NUIvmoc.chat_color_8A101010;
        this.backgroundStrokeColor = NUIvmoc.chat_color_21101010;
        this.touchEnable = true;
        View viewInflate = View.inflate(getContext(), Jg4Z0Io9.chat_inputbox_rupee_symbol, this);
        setBackground(null);
        setElevation(0.0f);
        View viewFindViewById = viewInflate.findViewById(JmXmcSi.tvRupeeSymbol);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvRupee = (RoboTextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(JmXmcSi.etAmount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        CustomAmountTextInputEditText customAmountTextInputEditText = (CustomAmountTextInputEditText) viewFindViewById2;
        this.etAmount = customAmountTextInputEditText;
        setContentPadding(15, 0, 15, 0);
        customAmountTextInputEditText.addTextChangedListener(new RFQ3AA8());
        rJCQt16();
        yxejkub(attributeSet, i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            AmountInputLayout.this.jAM6dcNA();
            AmountInputLayout.this.oyaOvpOs();
            Function1<String, Unit> textChangeListener = AmountInputLayout.this.getTextChangeListener();
            if (textChangeListener != null) {
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                textChangeListener.invoke(string);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            AmountInputLayout.this.jAM6dcNA();
            AmountInputLayout.this.oyaOvpOs();
            Function1<String, Unit> textChangeListener = AmountInputLayout.this.getTextChangeListener();
            if (textChangeListener != null) {
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                textChangeListener.invoke(string);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            AmountInputLayout.this.jAM6dcNA();
            AmountInputLayout.this.oyaOvpOs();
            Function1<String, Unit> textChangeListener = AmountInputLayout.this.getTextChangeListener();
            if (textChangeListener != null) {
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                textChangeListener.invoke(string);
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
