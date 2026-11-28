package net.one97.paytm.nativesdk.instruments.emi.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.WebViewActivity;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.LayoutEmiProceedButtonBinding;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0014J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\rJ\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\rJ\b\u0010\u001e\u001a\u00020\rH\u0002J\b\u0010\u001f\u001a\u00020\rH\u0002J\u0016\u0010 \u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\"H\u0002J\b\u0010#\u001a\u00020$H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/view/EmiProceedButton;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/LayoutEmiProceedButtonBinding;", "onFinishInflate", "", "setText", "text", "", "getText", "setPayableAmount", "amount", "", "startLoading", "stopLoading", "disableButton", "enableButton", "setEmiProceedOnClickListener", "onClickListener", "Landroid/view/View$OnClickListener;", "showTnc", "hideTnc", "setTermsAndConditions", "setDefaultTnC", "showTermsAndConditions", "termsAndConditions", "", "getTnCSpannableString", "Landroid/text/SpannableString;", "mOnClickTnCSpannable", "Landroid/text/style/ClickableSpan;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiProceedButton extends FrameLayout {
    private static final String TAG = "EmiProceedButton";
    private final ClickableSpan mOnClickTnCSpannable;
    private final LayoutEmiProceedButtonBinding viewBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmiProceedButton(Context context, AttributeSet attr) {
        this(context, attr, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    private final SpannableString getTnCSpannableString() {
        SpannableString spannableString = new SpannableString(" Terms and Conditions ");
        spannableString.setSpan(this.mOnClickTnCSpannable, 0, 22, 33);
        return spannableString;
    }

    private final void setDefaultTnC() {
        String string = getContext().getString(R.string.pg_new_emi_tnc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{"\n"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listSplit$default);
        showTermsAndConditions(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEmiProceedOnClickListener$lambda$0(View.OnClickListener onClickListener, EmiProceedButton emiProceedButton, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        onClickListener.onClick(emiProceedButton.viewBinding.btnProceedWithSelectedPlan);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEmiProceedOnClickListener$lambda$1(EmiProceedButton emiProceedButton, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        emiProceedButton.viewBinding.buttonContainer.performClick();
        return Unit.INSTANCE;
    }

    private final void setTermsAndConditions() {
        if (DirectPaymentBL.getInstance() == null || DirectPaymentBL.getInstance().getGtmStringValues() == null || !DirectPaymentBL.getInstance().getGtmStringValues().containsKey(SDKConstants.KEY_GTM_EMI_TNC_INFO)) {
            setDefaultTnC();
            return;
        }
        String str = (String) DirectPaymentBL.getInstance().getGtmStringValues().get(SDKConstants.KEY_GTM_EMI_TNC_INFO);
        if (TextUtils.isEmpty(str)) {
            setDefaultTnC();
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(jSONArray.getString(i10));
            }
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            showTermsAndConditions(arrayList2);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            setDefaultTnC();
        }
    }

    private final void showTermsAndConditions(List<String> termsAndConditions) {
        CharSequence charSequenceTrim;
        if (termsAndConditions.isEmpty()) {
            return;
        }
        CharSequence charSequence = "";
        int i10 = 0;
        CharSequence charSequenceConcat = "";
        for (String str : termsAndConditions) {
            int i11 = i10 + 1;
            charSequenceConcat = i10 == 0 ? TextUtils.concat(charSequenceConcat, str, getTnCSpannableString()) : TextUtils.concat(charSequenceConcat, str);
            i10 = i11;
        }
        TextView textView = this.viewBinding.tvTnC;
        if (charSequenceConcat != null && (charSequenceTrim = StringsKt.trim(charSequenceConcat)) != null) {
            charSequence = charSequenceTrim;
        }
        textView.setText(charSequence);
        this.viewBinding.tvTnC.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void disableButton() {
        this.viewBinding.buttonContainer.setBackgroundResource(R.drawable.nativesdk_button_disabled);
        Drawable[] compoundDrawables = this.viewBinding.btnProceedWithSelectedPlan.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        if (compoundDrawables[0] != null) {
            this.viewBinding.btnProceedWithSelectedPlan.setCompoundDrawablesWithIntrinsicBounds(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.ic_security_paytm_grey), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.viewBinding.btnProceedWithSelectedPlan.setEnabled(false);
        this.viewBinding.btnProceedWithSelectedPlan.setClickable(false);
        this.viewBinding.buttonContainer.setEnabled(false);
        this.viewBinding.buttonContainer.setClickable(false);
    }

    public final void enableButton() {
        this.viewBinding.btnProceedWithSelectedPlan.setVisibility(0);
        this.viewBinding.buttonContainer.setBackgroundResource(R.drawable.nativesdk_button_click);
        Drawable[] compoundDrawables = this.viewBinding.btnProceedWithSelectedPlan.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        if (compoundDrawables[0] != null) {
            this.viewBinding.btnProceedWithSelectedPlan.setCompoundDrawablesWithIntrinsicBounds(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.ic_security_paytm), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.viewBinding.buttonContainer.setAlpha(1.0f);
        this.viewBinding.btnProceedWithSelectedPlan.setEnabled(true);
        this.viewBinding.btnProceedWithSelectedPlan.setClickable(true);
        this.viewBinding.buttonContainer.setEnabled(true);
        this.viewBinding.buttonContainer.setClickable(true);
    }

    public final String getText() {
        return this.viewBinding.btnProceedWithSelectedPlan.getText().toString();
    }

    public final void hideTnc() {
        LinearLayout tncLayout = this.viewBinding.tncLayout;
        Intrinsics.checkNotNullExpressionValue(tncLayout, "tncLayout");
        ExtensionsKt.gone(tncLayout);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        showTnc();
    }

    public final void setEmiProceedOnClickListener(final View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        ConstraintLayout buttonContainer = this.viewBinding.buttonContainer;
        Intrinsics.checkNotNullExpressionValue(buttonContainer, "buttonContainer");
        ExtensionsKt.setSafeOnClickListener(buttonContainer, new Function1() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmiProceedButton.setEmiProceedOnClickListener$lambda$0(onClickListener, this, (View) obj);
            }
        });
        Button btnProceedWithSelectedPlan = this.viewBinding.btnProceedWithSelectedPlan;
        Intrinsics.checkNotNullExpressionValue(btnProceedWithSelectedPlan, "btnProceedWithSelectedPlan");
        ExtensionsKt.setSafeOnClickListener(btnProceedWithSelectedPlan, new Function1() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmiProceedButton.setEmiProceedOnClickListener$lambda$1(this.njNibPNp, (View) obj);
            }
        });
    }

    public final void setPayableAmount(double amount) {
        String string = getContext().getString(R.string.pg_amount_pay, AmountFormatUtils.priceWithDecimal(amount));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.viewBinding.btnProceedWithSelectedPlan.setText(AmountFormatUtils.createSmallDecimalSpannable(string));
        this.viewBinding.btnProceedWithSelectedPlan.setCompoundDrawablesWithIntrinsicBounds(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.ic_security_paytm), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.viewBinding.btnProceedWithSelectedPlan.setText(text);
        this.viewBinding.btnProceedWithSelectedPlan.setCompoundDrawables(null, null, null, null);
    }

    public final void showTnc() {
        LinearLayout tncLayout = this.viewBinding.tncLayout;
        Intrinsics.checkNotNullExpressionValue(tncLayout, "tncLayout");
        ExtensionsKt.visible(tncLayout);
        setTermsAndConditions();
    }

    public final void startLoading() {
        disableButton();
        Button btnProceedWithSelectedPlan = this.viewBinding.btnProceedWithSelectedPlan;
        Intrinsics.checkNotNullExpressionValue(btnProceedWithSelectedPlan, "btnProceedWithSelectedPlan");
        ExtensionsKt.invisible(btnProceedWithSelectedPlan);
        this.viewBinding.emiProceedLoading.setVisibility(0);
        LottieAnimationView emiProceedLoading = this.viewBinding.emiProceedLoading;
        Intrinsics.checkNotNullExpressionValue(emiProceedLoading, "emiProceedLoading");
        ExtensionsKt.startAnimation(emiProceedLoading);
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(getContext());
        Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(...)");
        ExtensionsKt.sendDisableUiInteractionBroadcast(mY3jRAXYSYCVY);
    }

    public final void stopLoading() {
        this.viewBinding.emiProceedLoading.setVisibility(8);
        Button btnProceedWithSelectedPlan = this.viewBinding.btnProceedWithSelectedPlan;
        Intrinsics.checkNotNullExpressionValue(btnProceedWithSelectedPlan, "btnProceedWithSelectedPlan");
        ExtensionsKt.visible(btnProceedWithSelectedPlan);
        LottieAnimationView emiProceedLoading = this.viewBinding.emiProceedLoading;
        Intrinsics.checkNotNullExpressionValue(emiProceedLoading, "emiProceedLoading");
        ExtensionsKt.stopAnimation(emiProceedLoading);
        enableButton();
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(getContext());
        Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(...)");
        ExtensionsKt.sendEnableUiInteractionBroadcast(mY3jRAXYSYCVY);
    }

    public /* synthetic */ EmiProceedButton(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmiProceedButton(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.viewBinding = (LayoutEmiProceedButtonBinding) androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(context), R.layout.layout_emi_proceed_button, this, true);
        this.mOnClickTnCSpannable = new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiProceedButton$mOnClickTnCSpannable$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (this.this$0.getContext() != null) {
                    Intent intent = new Intent(this.this$0.getContext(), (Class<?>) WebViewActivity.class);
                    intent.putExtra(Constants.WEB_URL, Constants.TNC_URL);
                    this.this$0.getContext().startActivity(intent);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                Intrinsics.checkNotNullParameter(ds2, "ds");
                super.updateDrawState(ds2);
                ds2.setUnderlineText(false);
                Context context2 = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ds2.setColor(SafeColors.color(context2, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            }
        };
    }
}
