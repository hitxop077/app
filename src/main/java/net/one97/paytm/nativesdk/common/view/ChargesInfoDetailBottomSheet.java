package net.one97.paytm.nativesdk.common.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.model.UPISubPayModeConvFee;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.databinding.ChargesInfoDetailViewBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u000eH\u0002J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/ChargesInfoDetailBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "isConvenienceEnable", "", "cfAmount", "", "pfAmount", "binding", "Lnet/one97/paytm/nativesdk/databinding/ChargesInfoDetailViewBinding;", "getLayoutId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initView", "setConvenienceFeeInfo", "setPlatformFeeInfo", "setUPIIntentAdditionalFeeMightApplied", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChargesInfoDetailBottomSheet extends BaseBottomSheetDialogFragment {
    public static final String CONVENIENCE_FEE = "convenience_fee";
    public static final String CONVENIENCE_FEE_AMOUNT = "convenience_fee_amount";
    public static final String PLATFORM_FEE_AMOUNT = "platform_fee_amount";
    public static final String TAG = "ChargesInfoDetailBottomSheet";
    private ChargesInfoDetailViewBinding binding;
    private boolean isConvenienceEnable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private String cfAmount = "";
    private String pfAmount = "";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/ChargesInfoDetailBottomSheet$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "CONVENIENCE_FEE", "CONVENIENCE_FEE_AMOUNT", "PLATFORM_FEE_AMOUNT", "getInstance", "Lnet/one97/paytm/nativesdk/common/view/ChargesInfoDetailBottomSheet;", "isConvenienceEnable", "", "cf", "pf", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ChargesInfoDetailBottomSheet getInstance(boolean isConvenienceEnable, String cf2, String pf2) {
            Intrinsics.checkNotNullParameter(cf2, "cf");
            Intrinsics.checkNotNullParameter(pf2, "pf");
            Bundle bundle = new Bundle();
            bundle.putBoolean(ChargesInfoDetailBottomSheet.CONVENIENCE_FEE, isConvenienceEnable);
            bundle.putString(ChargesInfoDetailBottomSheet.CONVENIENCE_FEE_AMOUNT, cf2);
            bundle.putString(ChargesInfoDetailBottomSheet.PLATFORM_FEE_AMOUNT, pf2);
            ChargesInfoDetailBottomSheet chargesInfoDetailBottomSheet = new ChargesInfoDetailBottomSheet();
            chargesInfoDetailBottomSheet.setArguments(bundle);
            return chargesInfoDetailBottomSheet;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final ChargesInfoDetailBottomSheet getInstance(boolean z10, String str, String str2) {
        return INSTANCE.getInstance(z10, str, str2);
    }

    private final void setConvenienceFeeInfo() {
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding = null;
        if (!this.isConvenienceEnable) {
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding2 = this.binding;
            if (chargesInfoDetailViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding2 = null;
            }
            TextView tvConvenienceFeeTitle = chargesInfoDetailViewBinding2.tvConvenienceFeeTitle;
            Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeTitle, "tvConvenienceFeeTitle");
            ExtensionsKt.gone(tvConvenienceFeeTitle);
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding3 = this.binding;
            if (chargesInfoDetailViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding3 = null;
            }
            TextView tvConvenienceFeeInfo = chargesInfoDetailViewBinding3.tvConvenienceFeeInfo;
            Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeInfo, "tvConvenienceFeeInfo");
            ExtensionsKt.gone(tvConvenienceFeeInfo);
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding4 = this.binding;
            if (chargesInfoDetailViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                chargesInfoDetailViewBinding = chargesInfoDetailViewBinding4;
            }
            TextView tvConvenienceFeeAmount = chargesInfoDetailViewBinding.tvConvenienceFeeAmount;
            Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeAmount, "tvConvenienceFeeAmount");
            ExtensionsKt.gone(tvConvenienceFeeAmount);
            return;
        }
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding5 = this.binding;
        if (chargesInfoDetailViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding5 = null;
        }
        TextView textView = chargesInfoDetailViewBinding5.tvConvenienceFeeTitle;
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(VerticalFeeUtility.getConvenienceFeeLabel$default(verticalFeeUtility, contextRequireContext, null, 2, null));
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding6 = this.binding;
        if (chargesInfoDetailViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding6 = null;
        }
        TextView textView2 = chargesInfoDetailViewBinding6.tvConvenienceFeeInfo;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        textView2.setText(verticalFeeUtility.getConvenienceFeeInfo(contextRequireContext2));
        if (StringsKt.contains$default((CharSequence) this.cfAmount, (CharSequence) "₹", false, 2, (Object) null)) {
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding7 = this.binding;
            if (chargesInfoDetailViewBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding7 = null;
            }
            chargesInfoDetailViewBinding7.tvConvenienceFeeAmount.setText(this.cfAmount);
        } else {
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding8 = this.binding;
            if (chargesInfoDetailViewBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding8 = null;
            }
            TextView textView3 = chargesInfoDetailViewBinding8.tvConvenienceFeeAmount;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = requireContext().getString(R.string.pg_amount);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.cfAmount}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setText(str);
        }
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding9 = this.binding;
        if (chargesInfoDetailViewBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding9 = null;
        }
        TextView tvConvenienceFeeTitle2 = chargesInfoDetailViewBinding9.tvConvenienceFeeTitle;
        Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeTitle2, "tvConvenienceFeeTitle");
        ExtensionsKt.visible(tvConvenienceFeeTitle2);
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding10 = this.binding;
        if (chargesInfoDetailViewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding10 = null;
        }
        TextView tvConvenienceFeeInfo2 = chargesInfoDetailViewBinding10.tvConvenienceFeeInfo;
        Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeInfo2, "tvConvenienceFeeInfo");
        ExtensionsKt.visible(tvConvenienceFeeInfo2);
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding11 = this.binding;
        if (chargesInfoDetailViewBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            chargesInfoDetailViewBinding = chargesInfoDetailViewBinding11;
        }
        TextView tvConvenienceFeeAmount2 = chargesInfoDetailViewBinding.tvConvenienceFeeAmount;
        Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeAmount2, "tvConvenienceFeeAmount");
        ExtensionsKt.visible(tvConvenienceFeeAmount2);
    }

    private final void setPlatformFeeInfo() {
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding = null;
        if (!verticalFeeUtility.isPlatformFeeApplicable()) {
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding2 = this.binding;
            if (chargesInfoDetailViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding2 = null;
            }
            TextView tvPlatformFeeTitle = chargesInfoDetailViewBinding2.tvPlatformFeeTitle;
            Intrinsics.checkNotNullExpressionValue(tvPlatformFeeTitle, "tvPlatformFeeTitle");
            ExtensionsKt.gone(tvPlatformFeeTitle);
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding3 = this.binding;
            if (chargesInfoDetailViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding3 = null;
            }
            TextView tvPlatformFeeInfo = chargesInfoDetailViewBinding3.tvPlatformFeeInfo;
            Intrinsics.checkNotNullExpressionValue(tvPlatformFeeInfo, "tvPlatformFeeInfo");
            ExtensionsKt.gone(tvPlatformFeeInfo);
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding4 = this.binding;
            if (chargesInfoDetailViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                chargesInfoDetailViewBinding = chargesInfoDetailViewBinding4;
            }
            TextView tvPlatformFeeAmount = chargesInfoDetailViewBinding.tvPlatformFeeAmount;
            Intrinsics.checkNotNullExpressionValue(tvPlatformFeeAmount, "tvPlatformFeeAmount");
            ExtensionsKt.gone(tvPlatformFeeAmount);
            return;
        }
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding5 = this.binding;
        if (chargesInfoDetailViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding5 = null;
        }
        TextView textView = chargesInfoDetailViewBinding5.tvPlatformFeeTitle;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(verticalFeeUtility.getPlatformFeeLabel(contextRequireContext));
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding6 = this.binding;
        if (chargesInfoDetailViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding6 = null;
        }
        TextView textView2 = chargesInfoDetailViewBinding6.tvPlatformFeeInfo;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        textView2.setText(verticalFeeUtility.getPlatformFeeInfo(contextRequireContext2));
        if (StringsKt.contains$default((CharSequence) this.pfAmount, (CharSequence) "₹", false, 2, (Object) null)) {
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding7 = this.binding;
            if (chargesInfoDetailViewBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding7 = null;
            }
            chargesInfoDetailViewBinding7.tvPlatformFeeAmount.setText(this.pfAmount);
        } else {
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding8 = this.binding;
            if (chargesInfoDetailViewBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding8 = null;
            }
            TextView textView3 = chargesInfoDetailViewBinding8.tvPlatformFeeAmount;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = requireContext().getString(R.string.pg_amount);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.pfAmount}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setText(str);
        }
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding9 = this.binding;
        if (chargesInfoDetailViewBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding9 = null;
        }
        TextView tvPlatformFeeTitle2 = chargesInfoDetailViewBinding9.tvPlatformFeeTitle;
        Intrinsics.checkNotNullExpressionValue(tvPlatformFeeTitle2, "tvPlatformFeeTitle");
        ExtensionsKt.visible(tvPlatformFeeTitle2);
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding10 = this.binding;
        if (chargesInfoDetailViewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding10 = null;
        }
        TextView tvPlatformFeeInfo2 = chargesInfoDetailViewBinding10.tvPlatformFeeInfo;
        Intrinsics.checkNotNullExpressionValue(tvPlatformFeeInfo2, "tvPlatformFeeInfo");
        ExtensionsKt.visible(tvPlatformFeeInfo2);
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding11 = this.binding;
        if (chargesInfoDetailViewBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            chargesInfoDetailViewBinding = chargesInfoDetailViewBinding11;
        }
        TextView tvPlatformFeeAmount2 = chargesInfoDetailViewBinding.tvPlatformFeeAmount;
        Intrinsics.checkNotNullExpressionValue(tvPlatformFeeAmount2, "tvPlatformFeeAmount");
        ExtensionsKt.visible(tvPlatformFeeAmount2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0232  */
    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x0116  */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:71:0x0198  */
    /* JADX WARN: Code duplicated, block: B:73:0x019c  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:96:0x021e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0222  */
    private final void setUPIIntentAdditionalFeeMightApplied() {
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding;
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding2;
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding3;
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding4;
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding5;
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding6;
        VerticalFeeDisplayModel verticalFeeDisplayModel = MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel();
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding7 = null;
        UPISubPayModeConvFee upiSubPayModeConvFee = verticalFeeDisplayModel != null ? verticalFeeDisplayModel.getUpiSubPayModeConvFee() : null;
        if (upiSubPayModeConvFee != null ? Intrinsics.areEqual(Boolean.TRUE, upiSubPayModeConvFee.isUpiSubModeFeeEnable()) : false) {
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding8 = this.binding;
            if (chargesInfoDetailViewBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding8 = null;
            }
            TextView textView = chargesInfoDetailViewBinding8.tvConvenienceFeeTitle;
            VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(VerticalFeeUtility.getConvenienceFeeLabel$default(verticalFeeUtility, contextRequireContext, null, 2, null));
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding9 = this.binding;
            if (chargesInfoDetailViewBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding9 = null;
            }
            TextView textView2 = chargesInfoDetailViewBinding9.tvConvenienceFeeInfo;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setText(verticalFeeUtility.getConvenienceFeeInfo(contextRequireContext2));
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding10 = this.binding;
            if (chargesInfoDetailViewBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding10 = null;
            }
            TextView textView3 = chargesInfoDetailViewBinding10.tvCfUPIonAccAmt;
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            textView3.setText(PaymentCalcUtils.getFormattedPlusGSTAmount(contextRequireContext3, upiSubPayModeConvFee.getUpiSavingAccFee()));
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding11 = this.binding;
            if (chargesInfoDetailViewBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding11 = null;
            }
            TextView tvCfUPIonAccTtl = chargesInfoDetailViewBinding11.tvCfUPIonAccTtl;
            Intrinsics.checkNotNullExpressionValue(tvCfUPIonAccTtl, "tvCfUPIonAccTtl");
            ExtensionsKt.visible(tvCfUPIonAccTtl);
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding12 = this.binding;
            if (chargesInfoDetailViewBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding12 = null;
            }
            TextView tvCfUPIonAccTtl2 = chargesInfoDetailViewBinding12.tvCfUPIonAccTtl2;
            Intrinsics.checkNotNullExpressionValue(tvCfUPIonAccTtl2, "tvCfUPIonAccTtl2");
            ExtensionsKt.visible(tvCfUPIonAccTtl2);
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding13 = this.binding;
            if (chargesInfoDetailViewBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding13 = null;
            }
            TextView tvCfUPIonAccAmt = chargesInfoDetailViewBinding13.tvCfUPIonAccAmt;
            Intrinsics.checkNotNullExpressionValue(tvCfUPIonAccAmt, "tvCfUPIonAccAmt");
            ExtensionsKt.visible(tvCfUPIonAccAmt);
            if (ExtensionsKt.isNotNullNotBlank(upiSubPayModeConvFee.getConvenienceUPICCFee())) {
                String convenienceUPICCFee = upiSubPayModeConvFee.getConvenienceUPICCFee();
                Double dValueOf = convenienceUPICCFee != null ? Double.valueOf(Double.parseDouble(convenienceUPICCFee)) : null;
                Intrinsics.checkNotNull(dValueOf);
                if (dValueOf.doubleValue() > 0.0d) {
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding14 = this.binding;
                    if (chargesInfoDetailViewBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding14 = null;
                    }
                    TextView tvCfUPIonCCTtlAmt = chargesInfoDetailViewBinding14.tvCfUPIonCCTtlAmt;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonCCTtlAmt, "tvCfUPIonCCTtlAmt");
                    ExtensionsKt.visible(tvCfUPIonCCTtlAmt);
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding15 = this.binding;
                    if (chargesInfoDetailViewBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding15 = null;
                    }
                    TextView tvCfUPIonCCTtl = chargesInfoDetailViewBinding15.tvCfUPIonCCTtl;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonCCTtl, "tvCfUPIonCCTtl");
                    ExtensionsKt.visible(tvCfUPIonCCTtl);
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding16 = this.binding;
                    if (chargesInfoDetailViewBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding16 = null;
                    }
                    TextView textView4 = chargesInfoDetailViewBinding16.tvCfUPIonCCTtlAmt;
                    Context contextRequireContext4 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    textView4.setText(PaymentCalcUtils.getFormattedPlusGSTAmount(contextRequireContext4, upiSubPayModeConvFee.getConvenienceUPICCFee()));
                } else {
                    chargesInfoDetailViewBinding = this.binding;
                    if (chargesInfoDetailViewBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding = null;
                    }
                    TextView tvCfUPIonCCTtlAmt2 = chargesInfoDetailViewBinding.tvCfUPIonCCTtlAmt;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonCCTtlAmt2, "tvCfUPIonCCTtlAmt");
                    ExtensionsKt.gone(tvCfUPIonCCTtlAmt2);
                    chargesInfoDetailViewBinding2 = this.binding;
                    if (chargesInfoDetailViewBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding2 = null;
                    }
                    TextView tvCfUPIonCCTtl2 = chargesInfoDetailViewBinding2.tvCfUPIonCCTtl;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonCCTtl2, "tvCfUPIonCCTtl");
                    ExtensionsKt.gone(tvCfUPIonCCTtl2);
                }
            } else {
                chargesInfoDetailViewBinding = this.binding;
                if (chargesInfoDetailViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    chargesInfoDetailViewBinding = null;
                }
                TextView tvCfUPIonCCTtlAmt3 = chargesInfoDetailViewBinding.tvCfUPIonCCTtlAmt;
                Intrinsics.checkNotNullExpressionValue(tvCfUPIonCCTtlAmt3, "tvCfUPIonCCTtlAmt");
                ExtensionsKt.gone(tvCfUPIonCCTtlAmt3);
                chargesInfoDetailViewBinding2 = this.binding;
                if (chargesInfoDetailViewBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    chargesInfoDetailViewBinding2 = null;
                }
                TextView tvCfUPIonCCTtl3 = chargesInfoDetailViewBinding2.tvCfUPIonCCTtl;
                Intrinsics.checkNotNullExpressionValue(tvCfUPIonCCTtl3, "tvCfUPIonCCTtl");
                ExtensionsKt.gone(tvCfUPIonCCTtl3);
            }
            if (ExtensionsKt.isNotNullNotBlank(upiSubPayModeConvFee.getConvenienceUPICreditLineFee())) {
                String convenienceUPICreditLineFee = upiSubPayModeConvFee.getConvenienceUPICreditLineFee();
                Double dValueOf2 = convenienceUPICreditLineFee != null ? Double.valueOf(Double.parseDouble(convenienceUPICreditLineFee)) : null;
                Intrinsics.checkNotNull(dValueOf2);
                if (dValueOf2.doubleValue() > 0.0d) {
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding17 = this.binding;
                    if (chargesInfoDetailViewBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding17 = null;
                    }
                    TextView tvCfUPIonCreditLineAmt = chargesInfoDetailViewBinding17.tvCfUPIonCreditLineAmt;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonCreditLineAmt, "tvCfUPIonCreditLineAmt");
                    ExtensionsKt.visible(tvCfUPIonCreditLineAmt);
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding18 = this.binding;
                    if (chargesInfoDetailViewBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding18 = null;
                    }
                    TextView tvCfUPIonCreditLineTtl = chargesInfoDetailViewBinding18.tvCfUPIonCreditLineTtl;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonCreditLineTtl, "tvCfUPIonCreditLineTtl");
                    ExtensionsKt.visible(tvCfUPIonCreditLineTtl);
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding19 = this.binding;
                    if (chargesInfoDetailViewBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding19 = null;
                    }
                    TextView textView5 = chargesInfoDetailViewBinding19.tvCfUPIonCreditLineAmt;
                    Context contextRequireContext5 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                    textView5.setText(PaymentCalcUtils.getFormattedPlusGSTAmount(contextRequireContext5, upiSubPayModeConvFee.getConvenienceUPICreditLineFee()));
                } else {
                    chargesInfoDetailViewBinding3 = this.binding;
                    if (chargesInfoDetailViewBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding3 = null;
                    }
                    TextView tvCfUPIonCreditLineAmt2 = chargesInfoDetailViewBinding3.tvCfUPIonCreditLineAmt;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonCreditLineAmt2, "tvCfUPIonCreditLineAmt");
                    ExtensionsKt.gone(tvCfUPIonCreditLineAmt2);
                    chargesInfoDetailViewBinding4 = this.binding;
                    if (chargesInfoDetailViewBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding4 = null;
                    }
                    TextView tvCfUPIonCreditLineTtl2 = chargesInfoDetailViewBinding4.tvCfUPIonCreditLineTtl;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonCreditLineTtl2, "tvCfUPIonCreditLineTtl");
                    ExtensionsKt.gone(tvCfUPIonCreditLineTtl2);
                }
            } else {
                chargesInfoDetailViewBinding3 = this.binding;
                if (chargesInfoDetailViewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    chargesInfoDetailViewBinding3 = null;
                }
                TextView tvCfUPIonCreditLineAmt3 = chargesInfoDetailViewBinding3.tvCfUPIonCreditLineAmt;
                Intrinsics.checkNotNullExpressionValue(tvCfUPIonCreditLineAmt3, "tvCfUPIonCreditLineAmt");
                ExtensionsKt.gone(tvCfUPIonCreditLineAmt3);
                chargesInfoDetailViewBinding4 = this.binding;
                if (chargesInfoDetailViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    chargesInfoDetailViewBinding4 = null;
                }
                TextView tvCfUPIonCreditLineTtl3 = chargesInfoDetailViewBinding4.tvCfUPIonCreditLineTtl;
                Intrinsics.checkNotNullExpressionValue(tvCfUPIonCreditLineTtl3, "tvCfUPIonCreditLineTtl");
                ExtensionsKt.gone(tvCfUPIonCreditLineTtl3);
            }
            if (ExtensionsKt.isNotNullNotBlank(upiSubPayModeConvFee.getConvenienceUPIPPIFee())) {
                String convenienceUPIPPIFee = upiSubPayModeConvFee.getConvenienceUPIPPIFee();
                Double dValueOf3 = convenienceUPIPPIFee != null ? Double.valueOf(Double.parseDouble(convenienceUPIPPIFee)) : null;
                Intrinsics.checkNotNull(dValueOf3);
                if (dValueOf3.doubleValue() > 0.0d) {
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding20 = this.binding;
                    if (chargesInfoDetailViewBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding20 = null;
                    }
                    TextView tvCfUPIonPPIAmt = chargesInfoDetailViewBinding20.tvCfUPIonPPIAmt;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonPPIAmt, "tvCfUPIonPPIAmt");
                    ExtensionsKt.visible(tvCfUPIonPPIAmt);
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding21 = this.binding;
                    if (chargesInfoDetailViewBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding21 = null;
                    }
                    TextView tvCfOnUPIPPITtl = chargesInfoDetailViewBinding21.tvCfOnUPIPPITtl;
                    Intrinsics.checkNotNullExpressionValue(tvCfOnUPIPPITtl, "tvCfOnUPIPPITtl");
                    ExtensionsKt.visible(tvCfOnUPIPPITtl);
                    ChargesInfoDetailViewBinding chargesInfoDetailViewBinding22 = this.binding;
                    if (chargesInfoDetailViewBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding22 = null;
                    }
                    TextView textView6 = chargesInfoDetailViewBinding22.tvCfUPIonPPIAmt;
                    Context contextRequireContext6 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                    textView6.setText(PaymentCalcUtils.getFormattedPlusGSTAmount(contextRequireContext6, upiSubPayModeConvFee.getConvenienceUPIPPIFee()));
                } else {
                    chargesInfoDetailViewBinding5 = this.binding;
                    if (chargesInfoDetailViewBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding5 = null;
                    }
                    TextView tvCfUPIonPPIAmt2 = chargesInfoDetailViewBinding5.tvCfUPIonPPIAmt;
                    Intrinsics.checkNotNullExpressionValue(tvCfUPIonPPIAmt2, "tvCfUPIonPPIAmt");
                    ExtensionsKt.gone(tvCfUPIonPPIAmt2);
                    chargesInfoDetailViewBinding6 = this.binding;
                    if (chargesInfoDetailViewBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        chargesInfoDetailViewBinding6 = null;
                    }
                    TextView tvCfOnUPIPPITtl2 = chargesInfoDetailViewBinding6.tvCfOnUPIPPITtl;
                    Intrinsics.checkNotNullExpressionValue(tvCfOnUPIPPITtl2, "tvCfOnUPIPPITtl");
                    ExtensionsKt.gone(tvCfOnUPIPPITtl2);
                }
            } else {
                chargesInfoDetailViewBinding5 = this.binding;
                if (chargesInfoDetailViewBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    chargesInfoDetailViewBinding5 = null;
                }
                TextView tvCfUPIonPPIAmt3 = chargesInfoDetailViewBinding5.tvCfUPIonPPIAmt;
                Intrinsics.checkNotNullExpressionValue(tvCfUPIonPPIAmt3, "tvCfUPIonPPIAmt");
                ExtensionsKt.gone(tvCfUPIonPPIAmt3);
                chargesInfoDetailViewBinding6 = this.binding;
                if (chargesInfoDetailViewBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    chargesInfoDetailViewBinding6 = null;
                }
                TextView tvCfOnUPIPPITtl3 = chargesInfoDetailViewBinding6.tvCfOnUPIPPITtl;
                Intrinsics.checkNotNullExpressionValue(tvCfOnUPIPPITtl3, "tvCfOnUPIPPITtl");
                ExtensionsKt.gone(tvCfOnUPIPPITtl3);
            }
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding23 = this.binding;
            if (chargesInfoDetailViewBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding23 = null;
            }
            TextView tvConvenienceFeeTitle = chargesInfoDetailViewBinding23.tvConvenienceFeeTitle;
            Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeTitle, "tvConvenienceFeeTitle");
            ExtensionsKt.visible(tvConvenienceFeeTitle);
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding24 = this.binding;
            if (chargesInfoDetailViewBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                chargesInfoDetailViewBinding7 = chargesInfoDetailViewBinding24;
            }
            TextView tvConvenienceFeeInfo = chargesInfoDetailViewBinding7.tvConvenienceFeeInfo;
            Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeInfo, "tvConvenienceFeeInfo");
            ExtensionsKt.visible(tvConvenienceFeeInfo);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.charges_info_detail_view;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding;
        setPlatformFeeInfo();
        setConvenienceFeeInfo();
        setUPIIntentAdditionalFeeMightApplied();
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding2 = this.binding;
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding3 = null;
        if (chargesInfoDetailViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding2 = null;
        }
        TextView tvConvenienceFeeTitle = chargesInfoDetailViewBinding2.tvConvenienceFeeTitle;
        Intrinsics.checkNotNullExpressionValue(tvConvenienceFeeTitle, "tvConvenienceFeeTitle");
        if (tvConvenienceFeeTitle.getVisibility() != 0) {
            chargesInfoDetailViewBinding = this.binding;
            if (chargesInfoDetailViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding = null;
            }
            View separatorLine = chargesInfoDetailViewBinding.separatorLine;
            Intrinsics.checkNotNullExpressionValue(separatorLine, "separatorLine");
            ExtensionsKt.gone(separatorLine);
        } else {
            ChargesInfoDetailViewBinding chargesInfoDetailViewBinding4 = this.binding;
            if (chargesInfoDetailViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                chargesInfoDetailViewBinding4 = null;
            }
            TextView tvPlatformFeeTitle = chargesInfoDetailViewBinding4.tvPlatformFeeTitle;
            Intrinsics.checkNotNullExpressionValue(tvPlatformFeeTitle, "tvPlatformFeeTitle");
            if (tvPlatformFeeTitle.getVisibility() == 0) {
                ChargesInfoDetailViewBinding chargesInfoDetailViewBinding5 = this.binding;
                if (chargesInfoDetailViewBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    chargesInfoDetailViewBinding5 = null;
                }
                View separatorLine2 = chargesInfoDetailViewBinding5.separatorLine;
                Intrinsics.checkNotNullExpressionValue(separatorLine2, "separatorLine");
                ExtensionsKt.visible(separatorLine2);
            } else {
                chargesInfoDetailViewBinding = this.binding;
                if (chargesInfoDetailViewBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    chargesInfoDetailViewBinding = null;
                }
                View separatorLine3 = chargesInfoDetailViewBinding.separatorLine;
                Intrinsics.checkNotNullExpressionValue(separatorLine3, "separatorLine");
                ExtensionsKt.gone(separatorLine3);
            }
        }
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding6 = this.binding;
        if (chargesInfoDetailViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBinding6 = null;
        }
        chargesInfoDetailViewBinding6.tvTitle.setText(getString(R.string.pg_fees_applied_label));
        ChargesInfoDetailViewBinding chargesInfoDetailViewBinding7 = this.binding;
        if (chargesInfoDetailViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            chargesInfoDetailViewBinding3 = chargesInfoDetailViewBinding7;
        }
        chargesInfoDetailViewBinding3.close.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.view.UvR31Td
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        String string2;
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        this.isConvenienceEnable = savedInstanceState != null ? savedInstanceState.getBoolean(CONVENIENCE_FEE, false) : false;
        String str = "";
        if (savedInstanceState == null || (string = savedInstanceState.getString(CONVENIENCE_FEE_AMOUNT, "")) == null) {
            string = "";
        }
        this.cfAmount = string;
        if (savedInstanceState != null && (string2 = savedInstanceState.getString(PLATFORM_FEE_AMOUNT, "")) != null) {
            str = string2;
        }
        this.pfAmount = str;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ChargesInfoDetailViewBinding chargesInfoDetailViewBindingInflate = ChargesInfoDetailViewBinding.inflate(inflater);
        this.binding = chargesInfoDetailViewBindingInflate;
        if (chargesInfoDetailViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            chargesInfoDetailViewBindingInflate = null;
        }
        setMView(chargesInfoDetailViewBindingInflate.getRoot());
        return getMView();
    }
}
