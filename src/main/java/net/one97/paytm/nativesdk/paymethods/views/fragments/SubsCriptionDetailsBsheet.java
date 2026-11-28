package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DateFormatUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView;
import net.one97.paytm.nativesdk.databinding.BsSubscriptionDetailsBinding;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\b\u0010 \u001a\u00020\u0011H\u0002J\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/SubsCriptionDetailsBsheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "imgCancelSubSheet", "Landroid/widget/ImageView;", "listener", "Lnet/one97/paytm/nativesdk/paymethods/views/fragments/SubsCriptionDetailsBsheet$SubscriptionDetailsListener;", "upiPush", "", SDKConstants.UPI_LITE_VPA_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "payButtonText", "", "binding", "Lnet/one97/paytm/nativesdk/databinding/BsSubscriptionDetailsBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "setBottomSheetHeight", "getLayoutId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initView", "setHeadingText", "setValues", "setCallbackListener", "SubscriptionDetailsListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubsCriptionDetailsBsheet extends BaseBottomSheetDialogFragment {
    public static final int $stable = 8;
    private BsSubscriptionDetailsBinding binding;
    private ImageView imgCancelSubSheet;
    private SubscriptionDetailsListener listener;
    private String payButtonText;
    private boolean upiPush;
    private VpaBankAccountDetail vpaDetail;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/SubsCriptionDetailsBsheet$SubscriptionDetailsListener;", "", "onSubscriptionDetailsProceedClicked", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SubscriptionDetailsListener {
        void onSubscriptionDetailsProceedClicked();
    }

    private final void setBottomSheetHeight() {
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding = this.binding;
        if (bsSubscriptionDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsSubscriptionDetailsBinding = null;
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(bsSubscriptionDetailsBinding.clSubsDetailSheet);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
    }

    private final void setHeadingText() {
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding = this.binding;
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding2 = null;
        if (bsSubscriptionDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsSubscriptionDetailsBinding = null;
        }
        bsSubscriptionDetailsBinding.tvSubsFrequencyTitle.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_FREQUENCY, getString(R.string.pg_subs_frequency_title)));
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding3 = this.binding;
        if (bsSubscriptionDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsSubscriptionDetailsBinding3 = null;
        }
        bsSubscriptionDetailsBinding3.tvSubsValidityTitle.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_VALIDITY, getString(R.string.pg_subs_validity)));
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding4 = this.binding;
        if (bsSubscriptionDetailsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsSubscriptionDetailsBinding4 = null;
        }
        bsSubscriptionDetailsBinding4.tvNextPaymentTitle.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_NEXT_PAYMENT, getString(R.string.pg_subscription_next_payment_due_date)));
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding5 = this.binding;
        if (bsSubscriptionDetailsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsSubscriptionDetailsBinding5 = null;
        }
        bsSubscriptionDetailsBinding5.tvBsTitle.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_SUBS_DETAILS, getString(R.string.pg_subscription_details)));
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding6 = this.binding;
        if (bsSubscriptionDetailsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsSubscriptionDetailsBinding6 = null;
        }
        bsSubscriptionDetailsBinding6.tvTxnAmountTitle.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_AMOUNT_TO_BE_PAID_NOW, getString(R.string.pg_subs_amount_to_be_paid_text)));
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding7 = this.binding;
        if (bsSubscriptionDetailsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bsSubscriptionDetailsBinding2 = bsSubscriptionDetailsBinding7;
        }
        bsSubscriptionDetailsBinding2.tvActualAmountVary.setText(getString(R.string.pg_subs_actual_amount_may_vary_text));
    }

    private final void setValues() {
        String frequencyKey;
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null) {
            dismiss();
            return;
        }
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null) {
            dismiss();
            return;
        }
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo() != null) {
            if (DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails() == null) {
                dismiss();
                return;
            }
            String ultimateBenificiaryName = DirectPaymentBL.getInstance().getUltimateBenificiaryName();
            BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding = null;
            if (ultimateBenificiaryName == null || ultimateBenificiaryName.length() == 0) {
                String merchantName = MerchantBL.getMerchantInstance().getMerchantName();
                if (merchantName != null && merchantName.length() != 0) {
                    String merchantName2 = MerchantBL.getMerchantInstance().getMerchantName();
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding2 = this.binding;
                    if (bsSubscriptionDetailsBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding2 = null;
                    }
                    bsSubscriptionDetailsBinding2.tvSubsHeading.setText(merchantName2);
                }
            } else {
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding3 = this.binding;
                if (bsSubscriptionDetailsBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding3 = null;
                }
                bsSubscriptionDetailsBinding3.tvSubsHeading.setText(DirectPaymentBL.getInstance().getUltimateBenificiaryName());
            }
            if (MerchantBL.getMerchantInstance().isZeroSubscriptionFlow && DirectPaymentBL.getInstance().getPaytmBaseView() != null && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof SavedBankMandateView)) {
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding4 = this.binding;
                if (bsSubscriptionDetailsBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding4 = null;
                }
                bsSubscriptionDetailsBinding4.tvTxnAmountValue.setText(getString(R.string.pg_native_mandate_max_amount, "0"));
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding5 = this.binding;
                if (bsSubscriptionDetailsBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding5 = null;
                }
                bsSubscriptionDetailsBinding5.tvTxnAmountValue.setContentDescription(getString(R.string.pg_rupees_amount, "0"));
            } else if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount())) {
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding6 = this.binding;
                if (bsSubscriptionDetailsBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding6 = null;
                }
                bsSubscriptionDetailsBinding6.tvTxnAmountValue.setText(getString(R.string.pg_native_mandate_max_amount, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getAmount())));
            }
            BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding7 = this.binding;
            if (bsSubscriptionDetailsBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bsSubscriptionDetailsBinding7 = null;
            }
            TextView textView = bsSubscriptionDetailsBinding7.tvTxnAmountValue;
            int i10 = R.string.pg_rupees_amount;
            textView.setContentDescription(getString(i10, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getAmount())));
            String frequencyValue = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyValue();
            if (frequencyValue != null && frequencyValue.length() != 0 && (frequencyKey = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyKey()) != null && frequencyKey.length() != 0) {
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding8 = this.binding;
                if (bsSubscriptionDetailsBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding8 = null;
                }
                bsSubscriptionDetailsBinding8.tvFrequencyValue.setText(SDKUtils.capitalize(frequencyKey));
            }
            String frequencyValue2 = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyValue();
            if (frequencyValue2 != null && frequencyValue2.length() != 0) {
                String frequencyValue3 = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyValue();
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding9 = this.binding;
                if (bsSubscriptionDetailsBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding9 = null;
                }
                bsSubscriptionDetailsBinding9.tvRenewalAmountTitle.setText(SDKUtility.setRecurringBillAmountText(SDKConstants.KEY_RECURRING_BILL_AMOUNT, getString(R.string.pg_subs_recurring_bill_amount_text)));
                if (Intrinsics.areEqual(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getSubsType(), SDKConstants.PG_SUBS_TYPE_VARIABLE)) {
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding10 = this.binding;
                    if (bsSubscriptionDetailsBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding10 = null;
                    }
                    bsSubscriptionDetailsBinding10.tvActualAmountVary.setVisibility(0);
                    if (this.upiPush) {
                        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding11 = this.binding;
                        if (bsSubscriptionDetailsBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            bsSubscriptionDetailsBinding11 = null;
                        }
                        bsSubscriptionDetailsBinding11.tvActualAmountVary.setText(getString(R.string.pg_subs_upi_actual_amount_vary_text));
                    }
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding12 = this.binding;
                    if (bsSubscriptionDetailsBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding12 = null;
                    }
                    TextView textView2 = bsSubscriptionDetailsBinding12.tvRenewalAmountValue;
                    int i11 = R.string.pg_native_upto_amount;
                    textView2.setText(getString(i11, frequencyValue3));
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding13 = this.binding;
                    if (bsSubscriptionDetailsBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding13 = null;
                    }
                    TextView textView3 = bsSubscriptionDetailsBinding13.tvRenewalAmountValue;
                    String string = getString(i11, frequencyValue3);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = getString(R.string.pg_rupee_symbol);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = getString(R.string.pg_rupees);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    textView3.setContentDescription(StringsKt.replace$default(string, string2, string3, false, 4, (Object) null));
                } else {
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding14 = this.binding;
                    if (bsSubscriptionDetailsBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding14 = null;
                    }
                    bsSubscriptionDetailsBinding14.tvRenewalAmountValue.setText(getString(R.string.pg_native_mandate_max_amount, frequencyValue3));
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding15 = this.binding;
                    if (bsSubscriptionDetailsBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding15 = null;
                    }
                    bsSubscriptionDetailsBinding15.tvRenewalAmountValue.setContentDescription(getString(i10, frequencyValue3));
                    if (this.upiPush) {
                        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding16 = this.binding;
                        if (bsSubscriptionDetailsBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            bsSubscriptionDetailsBinding16 = null;
                        }
                        bsSubscriptionDetailsBinding16.tvActualAmountVary.setVisibility(8);
                        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding17 = this.binding;
                        if (bsSubscriptionDetailsBinding17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            bsSubscriptionDetailsBinding17 = null;
                        }
                        bsSubscriptionDetailsBinding17.tvRenewalAmountTitle.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_RECURRING_BILL_AMOUNT, getString(R.string.pg_subs_recurring_bill_amount_text_fixed)));
                    }
                }
            }
            if (TextUtils.isEmpty(SDKUtils.getSubsNextPaymentDate())) {
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding18 = this.binding;
                if (bsSubscriptionDetailsBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding18 = null;
                }
                bsSubscriptionDetailsBinding18.tvNextPaymentTitle.setVisibility(8);
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding19 = this.binding;
                if (bsSubscriptionDetailsBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding19 = null;
                }
                bsSubscriptionDetailsBinding19.tvNextPaymentValue.setVisibility(8);
            } else {
                String subsNextPaymentDate = SDKUtils.getSubsNextPaymentDate();
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding20 = this.binding;
                if (bsSubscriptionDetailsBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding20 = null;
                }
                bsSubscriptionDetailsBinding20.tvNextPaymentValue.setText(DateFormatUtils.formatSubscriptionNextPaymentDate(subsNextPaymentDate));
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding21 = this.binding;
                if (bsSubscriptionDetailsBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding21 = null;
                }
                bsSubscriptionDetailsBinding21.tvNextPaymentTitle.setVisibility(0);
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding22 = this.binding;
                if (bsSubscriptionDetailsBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding22 = null;
                }
                bsSubscriptionDetailsBinding22.tvNextPaymentValue.setVisibility(0);
            }
            if (!TextUtils.isEmpty(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getStartDate()) && !TextUtils.isEmpty(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getEndDate())) {
                String startDate = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getStartDate();
                Intrinsics.checkNotNullExpressionValue(startDate, "getStartDate(...)");
                String dateIntoDateMonthYear = DateFormatUtils.formatDateIntoDateMonthYear(startDate);
                String endDate = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getEndDate();
                Intrinsics.checkNotNullExpressionValue(endDate, "getEndDate(...)");
                String dateIntoDateMonthYear2 = DateFormatUtils.formatDateIntoDateMonthYear(endDate);
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding23 = this.binding;
                if (bsSubscriptionDetailsBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding23 = null;
                }
                bsSubscriptionDetailsBinding23.tvSubsValidityValue.setText(dateIntoDateMonthYear + " - " + dateIntoDateMonthYear2);
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding24 = this.binding;
                if (bsSubscriptionDetailsBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding24 = null;
                }
                TextView textView4 = bsSubscriptionDetailsBinding24.tvSubsValidityValue;
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding25 = this.binding;
                if (bsSubscriptionDetailsBinding25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding25 = null;
                }
                String string4 = bsSubscriptionDetailsBinding25.tvSubsValidityValue.getText().toString();
                String string5 = getString(R.string.pg_to);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                textView4.setContentDescription(StringsKt.replace$default(string4, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, string5, false, 4, (Object) null));
            }
            if (this.upiPush) {
                BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding26 = this.binding;
                if (bsSubscriptionDetailsBinding26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    bsSubscriptionDetailsBinding26 = null;
                }
                bsSubscriptionDetailsBinding26.subsUpiPushGroup.setVisibility(0);
                if (this.vpaDetail != null) {
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding27 = this.binding;
                    if (bsSubscriptionDetailsBinding27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding27 = null;
                    }
                    TextView textView5 = bsSubscriptionDetailsBinding27.tvBankNameAcNum;
                    VpaBankAccountDetail vpaBankAccountDetail = this.vpaDetail;
                    Intrinsics.checkNotNull(vpaBankAccountDetail);
                    String bank = vpaBankAccountDetail.getBank();
                    VpaBankAccountDetail vpaBankAccountDetail2 = this.vpaDetail;
                    Intrinsics.checkNotNull(vpaBankAccountDetail2);
                    textView5.setText(bank + " " + SDKUtility.getMaskedNumber(vpaBankAccountDetail2.getMaskedAccountNumber()));
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding28 = this.binding;
                    if (bsSubscriptionDetailsBinding28 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding28 = null;
                    }
                    TextView textView6 = bsSubscriptionDetailsBinding28.tvBankAcType;
                    VpaBankAccountDetail vpaBankAccountDetail3 = this.vpaDetail;
                    Intrinsics.checkNotNull(vpaBankAccountDetail3);
                    textView6.setText(vpaBankAccountDetail3.getAccountType());
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding29 = this.binding;
                    if (bsSubscriptionDetailsBinding29 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        bsSubscriptionDetailsBinding29 = null;
                    }
                    TextView textView7 = bsSubscriptionDetailsBinding29.tvBankIfscCode;
                    FragmentActivity activity = getActivity();
                    Intrinsics.checkNotNull(activity);
                    String string6 = activity.getString(R.string.pg_ifsc_code_text);
                    VpaBankAccountDetail vpaBankAccountDetail4 = this.vpaDetail;
                    Intrinsics.checkNotNull(vpaBankAccountDetail4);
                    textView7.setText(string6 + ": " + vpaBankAccountDetail4.getIfsc());
                    VpaBankAccountDetail vpaBankAccountDetail5 = this.vpaDetail;
                    Intrinsics.checkNotNull(vpaBankAccountDetail5);
                    if (StringsKt.equals$default(vpaBankAccountDetail5.getAccountType(), SDKConstants.SAVINGS, false, 2, null)) {
                        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding30 = this.binding;
                        if (bsSubscriptionDetailsBinding30 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            bsSubscriptionDetailsBinding30 = null;
                        }
                        TextView textView8 = bsSubscriptionDetailsBinding30.tvBankAcType;
                        FragmentActivity activity2 = getActivity();
                        Intrinsics.checkNotNull(activity2);
                        textView8.setText(activity2.getString(R.string.pg_savings_ac_text));
                    } else {
                        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding31 = this.binding;
                        if (bsSubscriptionDetailsBinding31 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            bsSubscriptionDetailsBinding31 = null;
                        }
                        TextView textView9 = bsSubscriptionDetailsBinding31.tvBankAcType;
                        VpaBankAccountDetail vpaBankAccountDetail6 = this.vpaDetail;
                        Intrinsics.checkNotNull(vpaBankAccountDetail6);
                        textView9.setText(vpaBankAccountDetail6.getAccountType());
                    }
                    VpaBankAccountDetail vpaBankAccountDetail7 = this.vpaDetail;
                    Intrinsics.checkNotNull(vpaBankAccountDetail7);
                    if (vpaBankAccountDetail7.getBankLogoUrl() != null) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        FragmentActivity fragmentActivityRequireActivity = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(fragmentActivityRequireActivity);
                        VpaBankAccountDetail vpaBankAccountDetail8 = this.vpaDetail;
                        Intrinsics.checkNotNull(vpaBankAccountDetail8);
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, vpaBankAccountDetail8.getBankLogoUrl(), null, 2, null);
                        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding32 = this.binding;
                        if (bsSubscriptionDetailsBinding32 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            bsSubscriptionDetailsBinding32 = null;
                        }
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, bsSubscriptionDetailsBinding32.ivBankSubLogo, null, 2, null);
                    }
                    String str = this.payButtonText;
                    if (str != null && str.length() != 0) {
                        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding33 = this.binding;
                        if (bsSubscriptionDetailsBinding33 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            bsSubscriptionDetailsBinding33 = null;
                        }
                        bsSubscriptionDetailsBinding33.btnPaySubsDetails.setText(this.payButtonText);
                    }
                    BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding34 = this.binding;
                    if (bsSubscriptionDetailsBinding34 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        bsSubscriptionDetailsBinding = bsSubscriptionDetailsBinding34;
                    }
                    bsSubscriptionDetailsBinding.lnrPaySubsDetails.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.BgOcqi
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SubsCriptionDetailsBsheet.setValues$lambda$1(this.njNibPNp, view);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setValues$lambda$1(SubsCriptionDetailsBsheet subsCriptionDetailsBsheet, View view) {
        if (subsCriptionDetailsBsheet.listener != null) {
            subsCriptionDetailsBsheet.dismissAllowingStateLoss();
            SubscriptionDetailsListener subscriptionDetailsListener = subsCriptionDetailsBsheet.listener;
            Intrinsics.checkNotNull(subscriptionDetailsListener);
            subscriptionDetailsListener.onSubscriptionDetailsProceedClicked();
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.bs_subscription_details;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        setHeadingText();
        setValues();
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBinding = this.binding;
        if (bsSubscriptionDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsSubscriptionDetailsBinding = null;
        }
        bsSubscriptionDetailsBinding.imgCancel.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.CWlPQz9u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        Boolean boolValueOf = savedInstanceState != null ? Boolean.valueOf(savedInstanceState.getBoolean(SDKConstants.UPI_PUSH)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        this.upiPush = boolValueOf.booleanValue();
        this.payButtonText = savedInstanceState != null ? savedInstanceState.getString("PAY_BUTTON_TEXT") : null;
        this.vpaDetail = (VpaBankAccountDetail) (savedInstanceState != null ? savedInstanceState.getSerializable("VPA_DETAIL") : null);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BsSubscriptionDetailsBinding bsSubscriptionDetailsBindingInflate = BsSubscriptionDetailsBinding.inflate(inflater);
        this.binding = bsSubscriptionDetailsBindingInflate;
        if (bsSubscriptionDetailsBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bsSubscriptionDetailsBindingInflate = null;
        }
        setMView(bsSubscriptionDetailsBindingInflate.getRoot());
        return getMView();
    }

    public final void setCallbackListener(SubscriptionDetailsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
