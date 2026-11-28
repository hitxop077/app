package net.one97.paytm.nativesdk.upiaddnpay;

import Kc.AAnYcst;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.ConvertToAddNPayOfferDetails;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.UpiAddNPayConsentLayoutBinding;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PostPaidTCBottomSheet;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001(B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u000e\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u001cJ\u0006\u0010%\u001a\u00020\u001cJ\u000e\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/upiaddnpay/AddnPayConsentView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/UpiAddNPayConsentLayoutBinding;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "mKnowMoreClickListener", "Lnet/one97/paytm/nativesdk/upiaddnpay/AddnPayConsentView$KnowMoreClickListener;", "getMKnowMoreClickListener", "()Lnet/one97/paytm/nativesdk/upiaddnpay/AddnPayConsentView$KnowMoreClickListener;", "setMKnowMoreClickListener", "(Lnet/one97/paytm/nativesdk/upiaddnpay/AddnPayConsentView$KnowMoreClickListener;)V", "onFinishInflate", "", "checkConsentCheckBox", "check", "", "setConsentText", "consentText", "", "onKnowMoreClicked", SFMiYa.CST_WIDGET, "Landroid/view/View;", "enableDisableView", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "isConsentCheckBoxChecked", "setKnowMoreClickListener", "knowMoreClickListener", "KnowMoreClickListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddnPayConsentView extends FrameLayout {
    public static final int $stable = 8;
    private FragmentManager fragmentManager;
    private KnowMoreClickListener mKnowMoreClickListener;
    private UpiAddNPayConsentLayoutBinding viewBinding;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/upiaddnpay/AddnPayConsentView$KnowMoreClickListener;", "", "onKnowMoreClicked", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface KnowMoreClickListener {
        void onKnowMoreClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddnPayConsentView(Context context, AttributeSet attr) {
        this(context, attr, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinishInflate$lambda$0(View view) {
        if (view instanceof CompoundButton) {
            boolean zIsChecked = ((CompoundButton) view).isChecked();
            if (SDKUtility.isAppInvokeFlow()) {
                if (zIsChecked) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.GA_U2W_CHECKBOX, "checked", DirectPaymentBL.getInstance().getCustomerId()));
                } else {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.GA_U2W_CHECKBOX, "unchecked", DirectPaymentBL.getInstance().getCustomerId()));
                }
            }
        }
    }

    public final void checkConsentCheckBox(boolean check) {
        this.viewBinding.upiAddnPayConsentCheckBox.setChecked(check);
    }

    public final void enableDisableView(boolean enabled) {
        if (enabled) {
            setAlpha(1.0f);
            setEnabled(true);
            setClickable(true);
            this.viewBinding.upiAddnPayConsentCheckBox.setClickable(true);
            this.viewBinding.upiAddnPayConsentCheckBox.setEnabled(true);
            return;
        }
        setAlpha(0.4f);
        setEnabled(false);
        setClickable(false);
        this.viewBinding.upiAddnPayConsentCheckBox.setClickable(false);
        this.viewBinding.upiAddnPayConsentCheckBox.setEnabled(false);
    }

    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    public final KnowMoreClickListener getMKnowMoreClickListener() {
        return this.mKnowMoreClickListener;
    }

    public final boolean isConsentCheckBoxChecked() {
        if (getVisibility() == 0) {
            return this.viewBinding.upiAddnPayConsentCheckBox.isChecked();
        }
        return false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        String string = getContext().getString(R.string.pg_upi_add_n_pay_consent_string_new, getContext().getString(R.string.pg_configured_balance_display_name));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setConsentText(string);
        this.viewBinding.upiAddnPayConsentCheckBox.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.upiaddnpay.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddnPayConsentView.onFinishInflate$lambda$0(view);
            }
        });
    }

    public final void onKnowMoreClicked(View widget) {
        Body body;
        ConvertToAddNPayOfferDetails convertToAddNPayOfferDetails;
        List<PaymentOffer.Offer> offerDetails;
        KnowMoreClickListener knowMoreClickListener;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (SDKUtility.isAppInvokeFlow() && (knowMoreClickListener = this.mKnowMoreClickListener) != null) {
            knowMoreClickListener.onKnowMoreClicked();
        }
        widget.cancelPendingInputEvents();
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null) {
            try {
                CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (convertToAddNPayOfferDetails = body.getConvertToAddNPayOfferDetails()) == null || (offerDetails = convertToAddNPayOfferDetails.getOfferDetails()) == null) {
                    return;
                }
                if (!offerDetails.isEmpty()) {
                    PaymentOffer.Offer offer = offerDetails.get(0);
                    PostPaidTCBottomSheet postPaidTCBottomSheet = PostPaidTCBottomSheet.getInstance(offer.getTermsUrl(), offer.getTermsTitle(), true);
                    Intrinsics.checkNotNullExpressionValue(postPaidTCBottomSheet, "getInstance(...)");
                    postPaidTCBottomSheet.show(fragmentManager, (String) null);
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_TNC_LOADED, offer.getTermsUrl()));
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Exception e10) {
                LogUtility.e(AddnPayConsentView.class.getSimpleName(), e10.getLocalizedMessage());
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final void setConsentText(String consentText) {
        if (consentText != null) {
            try {
                String string = getContext().getString(R.string.pg_auto_debit_know_more);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SpannableString spannableString = new SpannableString(string);
                spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.upiaddnpay.AddnPayConsentView$setConsentText$1$spannableString$1$1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        this.this$0.onKnowMoreClicked(widget);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint ds2) {
                        Intrinsics.checkNotNullParameter(ds2, "ds");
                        super.updateDrawState(ds2);
                        ds2.setUnderlineText(false);
                        Context context = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ds2.setColor(SafeColors.color(context, AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
                    }
                }, 0, string.length(), 33);
                this.viewBinding.upiAddnPayConsentCheckBox.setText(TextUtils.concat(consentText, " ", spannableString));
                this.viewBinding.upiAddnPayConsentCheckBox.setMovementMethod(LinkMovementMethod.getInstance());
            } catch (Exception unused) {
                this.viewBinding.upiAddnPayConsentCheckBox.setText(consentText);
            }
        }
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    public final void setKnowMoreClickListener(KnowMoreClickListener knowMoreClickListener) {
        Intrinsics.checkNotNullParameter(knowMoreClickListener, "knowMoreClickListener");
        this.mKnowMoreClickListener = knowMoreClickListener;
    }

    public final void setMKnowMoreClickListener(KnowMoreClickListener knowMoreClickListener) {
        this.mKnowMoreClickListener = knowMoreClickListener;
    }

    public /* synthetic */ AddnPayConsentView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddnPayConsentView(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.viewBinding = (UpiAddNPayConsentLayoutBinding) W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.upi_add_n_pay_consent_layout, this, true);
    }
}
