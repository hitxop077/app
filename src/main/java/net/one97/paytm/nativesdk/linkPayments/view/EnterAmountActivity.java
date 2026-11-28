package net.one97.paytm.nativesdk.linkPayments.view;

import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners;
import net.one97.paytm.nativesdk.common.theme.PgWebProgressTheme;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.databinding.EnterAmountViewBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.linkPayments.models.GenerateTxnTokenResponse;
import net.one97.paytm.nativesdk.linkPayments.models.LinkInfoResponse;
import net.one97.paytm.nativesdk.linkPayments.viewmodel.EnterAmountViewModel;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentsToolbar;
import net.one97.paytm.nativesdk.trace.NativeSdkLoadTimeTrace;
import net.one97.paytm.nativesdk.transactionsummary.ViewModelFactory;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020\u0017H\u0002J\u0012\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010%\u001a\u00020\u001cH\u0016J\b\u0010&\u001a\u00020 H\u0016J\b\u0010'\u001a\u00020\u0017H\u0014J\b\u0010(\u001a\u00020\u0017H\u0016J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020 H\u0002J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020 H\u0002J\u0018\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/view/EnterAmountActivity;", "Lnet/one97/paytm/nativesdk/common/view/activity/BaseActivity;", "<init>", "()V", "mInstrumentToolbar", "Lnet/one97/paytm/nativesdk/paymethods/widgets/CustomInstrumentsToolbar;", "getMInstrumentToolbar$nativesdk_release", "()Lnet/one97/paytm/nativesdk/paymethods/widgets/CustomInstrumentsToolbar;", "setMInstrumentToolbar$nativesdk_release", "(Lnet/one97/paytm/nativesdk/paymethods/widgets/CustomInstrumentsToolbar;)V", "linkInfoResponse", "Lnet/one97/paytm/nativesdk/linkPayments/models/LinkInfoResponse;", "generateTxnTokenResponse", "Lnet/one97/paytm/nativesdk/linkPayments/models/GenerateTxnTokenResponse;", "vModel", "Lnet/one97/paytm/nativesdk/linkPayments/viewmodel/EnterAmountViewModel;", "MIN_LIMIT", "", "MAX_LIMIT", "", "binding", "Lnet/one97/paytm/nativesdk/databinding/EnterAmountViewBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "showWarningAlertForUnknownMerchant", "warningMsg", "", "registerObserver", "okClicked", "isFromLinkInfo", "", "openInstrumentView", "init", "saveActivityFromFinish", "activityName", "getChildClassName", "shouldKillActivity", "onDestroy", "onBackPressed", "showLoaderDialog", "isFromButton", "hideLoaderDialog", "showErrorDialog", "errorMsg", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnterAmountActivity extends BaseActivity {
    public static final int $stable = 8;
    private EnterAmountViewBinding binding;
    private GenerateTxnTokenResponse generateTxnTokenResponse;
    private LinkInfoResponse linkInfoResponse;
    public CustomInstrumentsToolbar mInstrumentToolbar;
    private EnterAmountViewModel vModel;
    private final double MIN_LIMIT = 0.99d;
    private final int MAX_LIMIT = 100000000;

    private final void hideLoaderDialog(boolean isFromButton) {
        EnterAmountViewBinding enterAmountViewBinding = null;
        if (!isFromButton) {
            EnterAmountViewBinding enterAmountViewBinding2 = this.binding;
            if (enterAmountViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                enterAmountViewBinding = enterAmountViewBinding2;
            }
            enterAmountViewBinding.dialogWebProgressEnterAmount.getRoot().setVisibility(8);
            return;
        }
        ((LottieAnimationView) findViewById(R.id.ltv_loading1)).setVisibility(8);
        EnterAmountViewBinding enterAmountViewBinding3 = this.binding;
        if (enterAmountViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            enterAmountViewBinding = enterAmountViewBinding3;
        }
        enterAmountViewBinding.proceedText.setVisibility(0);
    }

    private final void init() {
        EnterAmountViewBinding enterAmountViewBinding = this.binding;
        EnterAmountViewBinding enterAmountViewBinding2 = null;
        if (enterAmountViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding = null;
        }
        enterAmountViewBinding.loaderContainer.setVisibility(8);
        EnterAmountViewBinding enterAmountViewBinding3 = this.binding;
        if (enterAmountViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding3 = null;
        }
        enterAmountViewBinding3.mainLayout.setVisibility(0);
        setMInstrumentToolbar$nativesdk_release((CustomInstrumentsToolbar) findViewById(R.id.main_toolbar));
        getMInstrumentToolbar$nativesdk_release().setViewsForEnterAmountScreen();
        getMInstrumentToolbar$nativesdk_release().setToolbarValues(false);
        getMInstrumentToolbar$nativesdk_release().setBackOnClickListener(new Function0() { // from class: net.one97.paytm.nativesdk.linkPayments.view.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterAmountActivity.init$lambda$4(this.njNibPNp);
            }
        });
        EnterAmountViewBinding enterAmountViewBinding4 = this.binding;
        if (enterAmountViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding4 = null;
        }
        enterAmountViewBinding4.amtValue.setFilters(new InputFilter[]{new DigitsInputFilter(9, 2)});
        EnterAmountViewBinding enterAmountViewBinding5 = this.binding;
        if (enterAmountViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            enterAmountViewBinding2 = enterAmountViewBinding5;
        }
        enterAmountViewBinding2.buttonContainer.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.linkPayments.view.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnterAmountActivity.init$lambda$5(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$4(EnterAmountActivity enterAmountActivity) {
        enterAmountActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$5(EnterAmountActivity enterAmountActivity, View view) {
        EnterAmountViewBinding enterAmountViewBinding = enterAmountActivity.binding;
        EnterAmountViewBinding enterAmountViewBinding2 = null;
        if (enterAmountViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding = null;
        }
        if (TextUtils.isEmpty(enterAmountViewBinding.amtValue.getText())) {
            Toast.makeText(enterAmountActivity, enterAmountActivity.getString(R.string.pg_enter_valid_amount), 0).show();
            return;
        }
        EnterAmountViewBinding enterAmountViewBinding3 = enterAmountActivity.binding;
        if (enterAmountViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding3 = null;
        }
        double d10 = Double.parseDouble(enterAmountViewBinding3.amtValue.getText().toString());
        if (d10 <= enterAmountActivity.MIN_LIMIT || d10 >= enterAmountActivity.MAX_LIMIT) {
            EnterAmountViewBinding enterAmountViewBinding4 = enterAmountActivity.binding;
            if (enterAmountViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                enterAmountViewBinding2 = enterAmountViewBinding4;
            }
            TextView amtError = enterAmountViewBinding2.amtError;
            Intrinsics.checkNotNullExpressionValue(amtError, "amtError");
            ExtensionsKt.visible(amtError);
            return;
        }
        EnterAmountViewBinding enterAmountViewBinding5 = enterAmountActivity.binding;
        if (enterAmountViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding5 = null;
        }
        TextView amtError2 = enterAmountViewBinding5.amtError;
        Intrinsics.checkNotNullExpressionValue(amtError2, "amtError");
        ExtensionsKt.gone(amtError2);
        MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
        EnterAmountViewBinding enterAmountViewBinding6 = enterAmountActivity.binding;
        if (enterAmountViewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding6 = null;
        }
        merchantInstance.setAmount(Double.valueOf(AmountFormatUtils.parseDouble(enterAmountViewBinding6.amtValue.getText().toString())));
        enterAmountActivity.showLoaderDialog(true);
        EnterAmountViewModel enterAmountViewModel = enterAmountActivity.vModel;
        if (enterAmountViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vModel");
            enterAmountViewModel = null;
        }
        enterAmountViewModel.generateTxnToken();
        EnterAmountViewBinding enterAmountViewBinding7 = enterAmountActivity.binding;
        if (enterAmountViewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            enterAmountViewBinding2 = enterAmountViewBinding7;
        }
        enterAmountViewBinding2.proceedText.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void okClicked(boolean isFromLinkInfo) {
        if (!isFromLinkInfo || PaytmSDK.getCallbackListener() == null) {
            return;
        }
        Intent intent = new Intent("kill");
        intent.setPackage(getPackageName());
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        aedbszp.MY3jR.aXYSYCVY(getApplicationContext()).zDWsfFRp(intent);
        PaytmSDKCallbackListener callbackListener = PaytmSDK.getCallbackListener();
        LinkInfoResponse linkInfoResponse = this.linkInfoResponse;
        callbackListener.onTransactionCancel(linkInfoResponse != null ? linkInfoResponse.errorMessage : null);
    }

    private final void openInstrumentView() {
        NativeSdkLoadTimeTrace.INSTANCE.nativeSdkLoadInit();
        Intent intent = new Intent(this, (Class<?>) InstrumentActivity.class);
        intent.putExtra(SDKConstants.KEY_INSTRUMENT_PRIMARY_INFO, "Paytm Wallet");
        intent.putExtra(SDKConstants.KEY_INSTRUMENT_SECONDARY_INFO, "Balance Rs 1200");
        LinkInfoResponse linkInfoResponse = this.linkInfoResponse;
        if ((linkInfoResponse != null ? linkInfoResponse.warningMessage : null) != null) {
            intent.putExtra("warning_msg", linkInfoResponse != null ? linkInfoResponse.warningMessage : null);
        }
        intent.putExtra(SDKConstants.MERCHANT_LOGO, MerchantBL.getMerchantInstance().getMerchantLogoUrl());
        intent.putExtra("start_time", System.currentTimeMillis());
        startActivity(intent);
        finish();
    }

    private final void registerObserver() {
        EnterAmountViewModel enterAmountViewModel = this.vModel;
        EnterAmountViewModel enterAmountViewModel2 = null;
        if (enterAmountViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vModel");
            enterAmountViewModel = null;
        }
        AfGFIA linkInfoResponse = enterAmountViewModel.getLinkInfoResponse();
        if (linkInfoResponse != null) {
            linkInfoResponse.observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.linkPayments.view.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    EnterAmountActivity.registerObserver$lambda$0(this.njNibPNp, (LinkInfoResponse) obj);
                }
            });
        }
        EnterAmountViewModel enterAmountViewModel3 = this.vModel;
        if (enterAmountViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vModel");
            enterAmountViewModel3 = null;
        }
        AfGFIA generateTxnTokenResponse = enterAmountViewModel3.getGenerateTxnTokenResponse();
        if (generateTxnTokenResponse != null) {
            generateTxnTokenResponse.observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.linkPayments.view.AAnYcst
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    EnterAmountActivity.registerObserver$lambda$1(this.njNibPNp, (GenerateTxnTokenResponse) obj);
                }
            });
        }
        EnterAmountViewModel enterAmountViewModel4 = this.vModel;
        if (enterAmountViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vModel");
        } else {
            enterAmountViewModel2 = enterAmountViewModel4;
        }
        enterAmountViewModel2.callGetInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$0(EnterAmountActivity enterAmountActivity, LinkInfoResponse linkInfoResponse) {
        enterAmountActivity.linkInfoResponse = linkInfoResponse;
        enterAmountActivity.hideLoaderDialog(false);
        if (linkInfoResponse == null || TextUtils.isEmpty(linkInfoResponse.mid)) {
            if (linkInfoResponse == null || TextUtils.isEmpty(linkInfoResponse.errorMessage)) {
                String string = enterAmountActivity.getString(R.string.pg_blank_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                enterAmountActivity.showErrorDialog(string, true);
                return;
            } else {
                String errorMessage = linkInfoResponse.errorMessage;
                Intrinsics.checkNotNullExpressionValue(errorMessage, "errorMessage");
                enterAmountActivity.showErrorDialog(errorMessage, true);
                return;
            }
        }
        MerchantBL.getMerchantInstance().setMid(linkInfoResponse.mid);
        MerchantBL.getMerchantInstance().setMerchantName(linkInfoResponse.merchantName);
        MerchantBL.getMerchantInstance().setMerchantLogoUrl(linkInfoResponse.imageData);
        MerchantBL.getMerchantInstance().setLinkDescription(linkInfoResponse.linkDescription);
        if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getToken()) && !TextUtils.isEmpty(MerchantBL.getMerchantInstance().getOrderId())) {
            enterAmountActivity.openInstrumentView();
            return;
        }
        LinkInfoResponse linkInfoResponse2 = enterAmountActivity.linkInfoResponse;
        if (TextUtils.isEmpty(linkInfoResponse2 != null ? linkInfoResponse2.txnToken : null)) {
            enterAmountActivity.init();
            return;
        }
        MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
        LinkInfoResponse linkInfoResponse3 = enterAmountActivity.linkInfoResponse;
        merchantInstance.setTxnToken(linkInfoResponse3 != null ? linkInfoResponse3.txnToken : null);
        MerchantBL merchantInstance2 = MerchantBL.getMerchantInstance();
        LinkInfoResponse linkInfoResponse4 = enterAmountActivity.linkInfoResponse;
        merchantInstance2.setAmount(Double.valueOf(AmountFormatUtils.parseDouble(linkInfoResponse4 != null ? Double.valueOf(linkInfoResponse4.amount).toString() : null)));
        MerchantBL.getMerchantInstance().setOrderId(linkInfoResponse.orderId);
        enterAmountActivity.openInstrumentView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$1(EnterAmountActivity enterAmountActivity, GenerateTxnTokenResponse generateTxnTokenResponse) {
        GenerateTxnTokenResponse.Body body;
        GenerateTxnTokenResponse.ResultInfo resultInfo;
        GenerateTxnTokenResponse.Body body2;
        enterAmountActivity.generateTxnTokenResponse = generateTxnTokenResponse;
        enterAmountActivity.hideLoaderDialog(true);
        GenerateTxnTokenResponse generateTxnTokenResponse2 = enterAmountActivity.generateTxnTokenResponse;
        EnterAmountViewBinding enterAmountViewBinding = null;
        if (generateTxnTokenResponse2 != null) {
            if ((generateTxnTokenResponse2 != null ? generateTxnTokenResponse2.body : null) != null) {
                if (((generateTxnTokenResponse2 == null || (body2 = generateTxnTokenResponse2.body) == null) ? null : body2.resultInfo) != null) {
                    if (Intrinsics.areEqual((generateTxnTokenResponse2 == null || (body = generateTxnTokenResponse2.body) == null || (resultInfo = body.resultInfo) == null) ? null : resultInfo.resultStatus, "SUCCESS")) {
                        MerchantBL.getMerchantInstance().setTxnToken(generateTxnTokenResponse.body.txnToken);
                        MerchantBL.getMerchantInstance().setOrderId(generateTxnTokenResponse.body.orderId);
                        enterAmountActivity.openInstrumentView();
                        return;
                    }
                }
            }
        }
        EnterAmountViewBinding enterAmountViewBinding2 = enterAmountActivity.binding;
        if (enterAmountViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            enterAmountViewBinding = enterAmountViewBinding2;
        }
        enterAmountViewBinding.proceedText.setVisibility(0);
        if (TextUtils.isEmpty(generateTxnTokenResponse.body.resultInfo.resultStatus) || Intrinsics.areEqual(generateTxnTokenResponse.body.resultInfo.resultStatus, "SUCCESS")) {
            return;
        }
        String resultMessage = generateTxnTokenResponse.body.resultInfo.resultMessage;
        Intrinsics.checkNotNullExpressionValue(resultMessage, "resultMessage");
        enterAmountActivity.showErrorDialog(resultMessage, false);
    }

    private final void showErrorDialog(String errorMsg, final boolean isFromLinkInfo) {
        DialogUtility.showDialog(this, errorMsg, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.linkPayments.view.N1vNRFSd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.njNibPNp.okClicked(isFromLinkInfo);
            }
        });
    }

    private final void showLoaderDialog(boolean isFromButton) {
        LottieAnimationView lottieAnimationView;
        if (isFromButton) {
            View viewFindViewById = findViewById(R.id.ltv_loading1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            lottieAnimationView = (LottieAnimationView) viewFindViewById;
        } else {
            View viewFindViewById2 = findViewById(R.id.ltv_loading);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            lottieAnimationView = (LottieAnimationView) viewFindViewById2;
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("Payments-Loader.json");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
        if (isFromButton) {
            return;
        }
        EnterAmountViewBinding enterAmountViewBinding = this.binding;
        EnterAmountViewBinding enterAmountViewBinding2 = null;
        if (enterAmountViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding = null;
        }
        PgWebProgressTheme.apply(enterAmountViewBinding.dialogWebProgressEnterAmount.getRoot());
        EnterAmountViewBinding enterAmountViewBinding3 = this.binding;
        if (enterAmountViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            enterAmountViewBinding2 = enterAmountViewBinding3;
        }
        enterAmountViewBinding2.dialogWebProgressEnterAmount.getRoot().setVisibility(0);
    }

    private final void showWarningAlertForUnknownMerchant(String warningMsg) {
        LinkBasedPaymentWarningBottomSheet linkBasedPaymentWarningBottomSheet = new LinkBasedPaymentWarningBottomSheet();
        linkBasedPaymentWarningBottomSheet.setCancelable(false);
        Bundle bundle = new Bundle();
        bundle.putString("warning_msg", warningMsg);
        linkBasedPaymentWarningBottomSheet.setArguments(bundle);
        linkBasedPaymentWarningBottomSheet.show(getSupportFragmentManager(), "warning_alert");
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public String getChildClassName() {
        String localClassName = getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return localClassName;
    }

    public final CustomInstrumentsToolbar getMInstrumentToolbar$nativesdk_release() {
        CustomInstrumentsToolbar customInstrumentsToolbar = this.mInstrumentToolbar;
        if (customInstrumentsToolbar != null) {
            return customInstrumentsToolbar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mInstrumentToolbar");
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        PayUtility.sendBackButtonClickedEvent(false, SDKConstants.GA_ENTER_AMOUNT_SCREEN);
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("back_button_clicked", ""));
        }
        DialogUtility.showTwoButtonDialogNew(this, getString(R.string.pg_native_back_press_title), null, getString(R.string.pg_native_yes), getString(R.string.pg_native_no), new SetOnAlertButtonListeners() { // from class: net.one97.paytm.nativesdk.linkPayments.view.EnterAmountActivity.onBackPressed.1
            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onNegativeClicked() {
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, InstrumentActivity.class.getSimpleName() + SDKConstants.HE_BACK_PRESSED_CANCEL, SDKConstants.EventType.LocalLog);
                PayUtility.sendCancelPaymentEvent(SDKConstants.GA_BEFORE_PAY_CLICKED, SDKConstants.GA_NO);
                if (PaymentModeUtils.isNetBankingTransactionProcessing()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_BACK_CLICKED_CANCELLED, DirectPaymentBL.getInstance().getBankName()));
                }
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onPositiveClicked() {
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, InstrumentActivity.class.getSimpleName() + SDKConstants.HE_BACK_PRESSED_OK, SDKConstants.EventType.LocalLog);
                PayUtility.sendCancelPaymentEvent(SDKConstants.GA_BEFORE_PAY_CLICKED, SDKConstants.GA_YES);
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_CANCEL_TRANSACTION_CLICKED, SDKConstants.GA_YES));
                }
                if (PaymentModeUtils.isNetBankingTransactionProcessing()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_REDIRECTION, SDKConstants.GA_NB_REDIRECTION_BACK_CLICKED_CONFIRMED, DirectPaymentBL.getInstance().getBankName()));
                }
                SDKUtility.onTransactionDialogDismiss(EnterAmountActivity.this.getBaseContext());
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EnterAmountViewBinding enterAmountViewBindingInflate = EnterAmountViewBinding.inflate(getLayoutInflater());
        this.binding = enterAmountViewBindingInflate;
        EnterAmountViewBinding enterAmountViewBinding = null;
        if (enterAmountViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBindingInflate = null;
        }
        setContentView(enterAmountViewBindingInflate.getRoot());
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        this.vModel = (EnterAmountViewModel) new KpPYc30(this, new ViewModelFactory(application, NativeSDKRepository.INSTANCE.getInstance())).eszJ2B0a(EnterAmountViewModel.class);
        EnterAmountViewBinding enterAmountViewBinding2 = this.binding;
        if (enterAmountViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            enterAmountViewBinding2 = null;
        }
        enterAmountViewBinding2.loaderContainer.setVisibility(0);
        EnterAmountViewBinding enterAmountViewBinding3 = this.binding;
        if (enterAmountViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            enterAmountViewBinding = enterAmountViewBinding3;
        }
        enterAmountViewBinding.mainLayout.setVisibility(8);
        showLoaderDialog(false);
        registerObserver();
        NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent(NativeSdkLoadTimeTrace.ENTER_ACTIVITY_CREATED, System.currentTimeMillis() - getIntent().getLongExtra("start_time", 0L));
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void saveActivityFromFinish(String activityName) {
        if (StringsKt.equals(getChildClassName(), activityName, true)) {
            finish();
        }
    }

    public final void setMInstrumentToolbar$nativesdk_release(CustomInstrumentsToolbar customInstrumentsToolbar) {
        Intrinsics.checkNotNullParameter(customInstrumentsToolbar, "<set-?>");
        this.mInstrumentToolbar = customInstrumentsToolbar;
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    /* JADX INFO: renamed from: shouldKillActivity */
    public boolean getShouldKillActivity() {
        return true;
    }
}
