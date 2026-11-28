package net.one97.paytm.nativesdk.orflow.promo.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J;\u0010\u001e\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0005J!\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b$\u0010%R\"\u0010&\u001a\u00028\u00008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/BaseBankOfferFragment;", "Landroidx/lifecycle/Q5YIo;", "T", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "", "startInstrumentActivity", "getViewModel", "()Landroidx/lifecycle/Q5YIo;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "payUsingOtherPayModes", "hideOtherPayModeLoading", "showOtherPayModeLoading", "onWebViewFinish", "bioAuthCred", "mPin", SDKConstants.SEQUENCE_NUMBER, "deviceId", "Landroid/content/Context;", "context", "makeUpiPushPayment", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "cancelOrder", "", "pinSet", p524r4.HicDZW.KEY_ACC_REF_ID, "updateUpiPinState", "(ZLjava/lang/String;)V", "mViewModel", "Landroidx/lifecycle/Q5YIo;", "getMViewModel", "setMViewModel", "(Landroidx/lifecycle/Q5YIo;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseBankOfferFragment<T extends Q5YIo> extends BaseBottomSheetDialogFragment {
    public static final int $stable = 8;
    public T mViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final void startInstrumentActivity() {
        Intent intent = new Intent(getActivity(), (Class<?>) InstrumentActivity.class);
        intent.putExtra(SDKConstants.KEY_INSTRUMENT_PRIMARY_INFO, "Paytm Wallet");
        intent.putExtra(SDKConstants.KEY_INSTRUMENT_SECONDARY_INFO, "Balance Rs 1200");
        intent.putExtra(SDKConstants.MERCHANT_LOGO, 0);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivity(intent);
        }
    }

    public final void cancelOrder() {
        NativeSDKRepository.notifyServerAboutCloseOrder$default(NativeSDKRepository.INSTANCE.getInstance(), null, null, 3, null);
    }

    public final T getMViewModel() {
        T t10 = this.mViewModel;
        if (t10 != null) {
            return t10;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    public abstract T getViewModel();

    public void makeUpiPushPayment(String bioAuthCred, String mPin, String seqNo, String deviceId, Context context) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setMViewModel(getViewModel());
    }

    public final void payUsingOtherPayModes() {
        if (!NetworkUrlUtils.isNetworkAvailable(getContext())) {
            Toast.makeText(getContext(), getString(R.string.pg_no_internet), 0).show();
            return;
        }
        showOtherPayModeLoading();
        disableUiInteraction();
        if (DirectPaymentBL.getInstance().getRequestClient() == null) {
            return;
        }
        DirectPaymentBL.getInstance().getRequestClient().onOtherPayModeSelected(MerchantBL.getMerchantInstance().getOrderId() != null, new PaytmSDKRequestClient.OtherPayOptionsListener(this) { // from class: net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment.payUsingOtherPayModes.1
            final /* synthetic */ BaseBankOfferFragment<T> this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0047  */
            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OtherPayOptionsListener
            public void onError(PaytmSDKRequestClient.ApiResponseError error) {
                String string;
                if (error != null && error.isShouldClosePG()) {
                    this.this$0.dismiss();
                    this.this$0.cancelOrder();
                    OrFlowCallbackListener orFlowCallbackListener = DirectPaymentBL.getInstance().getOrFlowCallbackListener();
                    if (orFlowCallbackListener != null) {
                        orFlowCallbackListener.finishActivity();
                        return;
                    }
                    return;
                }
                if (this.this$0.getContext() == null) {
                    return;
                }
                Context context = this.this$0.getContext();
                if (error == null || (string = error.getErrorMsg()) == null) {
                    string = this.this$0.getString(R.string.pg_something_went_wrong);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    if (string.length() == 0) {
                        string = null;
                    }
                    if (string == null) {
                        string = this.this$0.getString(R.string.pg_something_went_wrong);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
                Toast.makeText(context, string, 0).show();
                this.this$0.hideOtherPayModeLoading();
                this.this$0.enableUiInteraction();
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OtherPayOptionsListener
            public void setFetchPayOptionsResponse(CJPayMethodResponse response, double updatedAmount) {
                Body body;
                if (this.this$0.getContext() == null) {
                    return;
                }
                GroupedMerchantPayOption merchantPayOption = (response == null || (body = response.getBody()) == null) ? null : body.getMerchantPayOption();
                if (merchantPayOption == null || ((merchantPayOption.getPaymentModes() == null || merchantPayOption.getPaymentModes().isEmpty()) && (merchantPayOption.getSavedInstruments() == null || merchantPayOption.getSavedInstruments().isEmpty()))) {
                    this.this$0.hideOtherPayModeLoading();
                    this.this$0.enableUiInteraction();
                    Toast.makeText(this.this$0.getContext(), this.this$0.getString(R.string.pg_something_went_wrong), 0).show();
                } else {
                    MerchantBL.getMerchantInstance().setAmount(Double.valueOf(updatedAmount));
                    Utility.INSTANCE.updateTxnAmountPaymentIntent();
                    MerchantBL.getMerchantInstance().setOrderId(null);
                    MerchantBL.getMerchantInstance().setTxnToken(null);
                    PaytmSDK.setResponse(response, null);
                    this.this$0.startInstrumentActivity();
                }
            }
        });
    }

    public final void setMViewModel(T t10) {
        Intrinsics.checkNotNullParameter(t10, "<set-?>");
        this.mViewModel = t10;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        UvR31Td uvR31TdRtsRj = manager.rtsRj();
        if (uvR31TdRtsRj != null) {
            uvR31TdRtsRj.ivfTYNl(this, tag);
        }
        if (uvR31TdRtsRj != null) {
            uvR31TdRtsRj.qLLw0g();
        }
    }

    public void hideOtherPayModeLoading() {
    }

    public void onWebViewFinish() {
    }

    public void showOtherPayModeLoading() {
    }

    public void updateUpiPinState(boolean pinSet, String accRefId) {
    }
}
