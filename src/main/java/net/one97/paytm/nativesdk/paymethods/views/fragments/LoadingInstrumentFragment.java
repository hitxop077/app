package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.databinding.NativeInstrumentLoadingSheetBinding;
import net.one97.paytm.nativesdk.paymethods.listeners.FetchMerchantConfigListener;
import net.one97.paytm.nativesdk.paymethods.listeners.FetchPayInstrumentsListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/LoadingInstrumentFragment;", "Lsd/HicDZW;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/FetchPayInstrumentsListener;", "<init>", "()V", "Lnet/one97/paytm/nativesdk/paymethods/viewmodel/LoadingInstrumentSheetViewModel;", "getLoadingInstrumentSheetViewModel", "()Lnet/one97/paytm/nativesdk/paymethods/viewmodel/LoadingInstrumentSheetViewModel;", "Lcom/airbnb/lottie/LottieAnimationView;", SFConstants.VIEW, "", "setAnimation", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "payMethodResponse", "onResponseReceived", "(Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;)V", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "mBottomSheetChangeListener", "setBottomSheetChangeListener", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;)V", "Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentLoadingSheetBinding;", "mLoadingInstrumentBinding", "Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentLoadingSheetBinding;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "mFetchPayMethodsProgress", "Lcom/airbnb/lottie/LottieAnimationView;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadingInstrumentFragment extends p562sd.HicDZW implements FetchPayInstrumentsListener {
    public static final int $stable = 8;
    private OnBottomSheetChangeListener mBottomSheetChangeListener;
    private LottieAnimationView mFetchPayMethodsProgress;
    private NativeInstrumentLoadingSheetBinding mLoadingInstrumentBinding;

    private final LoadingInstrumentSheetViewModel getLoadingInstrumentSheetViewModel() {
        return DirectPaymentBL.getInstance().isFetchPayCallRequired() ? new LoadingInstrumentSheetViewModel(getActivity(), this) : new LoadingInstrumentSheetViewModel(getActivity(), new FetchMerchantConfigListener() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.LoadingInstrumentFragment.getLoadingInstrumentSheetViewModel.1
            @Override // net.one97.paytm.nativesdk.paymethods.listeners.FetchMerchantConfigListener
            public void onResponseReceived() {
                NativeInstrumentLoadingSheetBinding nativeInstrumentLoadingSheetBinding = LoadingInstrumentFragment.this.mLoadingInstrumentBinding;
                Intrinsics.checkNotNull(nativeInstrumentLoadingSheetBinding);
                nativeInstrumentLoadingSheetBinding.dotProgressBar.setVisibility(8);
                OnBottomSheetChangeListener onBottomSheetChangeListener = LoadingInstrumentFragment.this.mBottomSheetChangeListener;
                Intrinsics.checkNotNull(onBottomSheetChangeListener);
                onBottomSheetChangeListener.onChangeBottomSheet();
            }
        });
    }

    private final void setAnimation(LottieAnimationView view) {
        LottieAnimationView lottieAnimationView = this.mFetchPayMethodsProgress;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setVisibility(0);
        LottieAnimationView lottieAnimationView2 = this.mFetchPayMethodsProgress;
        Intrinsics.checkNotNull(lottieAnimationView2);
        lottieAnimationView2.setAnimation("Payments-Loader.json");
        LottieAnimationView lottieAnimationView3 = this.mFetchPayMethodsProgress;
        Intrinsics.checkNotNull(lottieAnimationView3);
        lottieAnimationView3.loop(true);
        LottieAnimationView lottieAnimationView4 = this.mFetchPayMethodsProgress;
        Intrinsics.checkNotNull(lottieAnimationView4);
        lottieAnimationView4.playAnimation();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        NativeInstrumentLoadingSheetBinding nativeInstrumentLoadingSheetBinding = (NativeInstrumentLoadingSheetBinding) androidx.databinding.W7Cnq5.oZ7qYn(getLayoutInflater(), R.layout.native_instrument_loading_sheet, null, false);
        this.mLoadingInstrumentBinding = nativeInstrumentLoadingSheetBinding;
        Intrinsics.checkNotNull(nativeInstrumentLoadingSheetBinding);
        View root = nativeInstrumentLoadingSheetBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NativeInstrumentLoadingSheetBinding nativeInstrumentLoadingSheetBinding2 = this.mLoadingInstrumentBinding;
        Intrinsics.checkNotNull(nativeInstrumentLoadingSheetBinding2);
        nativeInstrumentLoadingSheetBinding2.setSelectedInstrumentSheetViewModel(getLoadingInstrumentSheetViewModel());
        NativeInstrumentLoadingSheetBinding nativeInstrumentLoadingSheetBinding3 = this.mLoadingInstrumentBinding;
        Intrinsics.checkNotNull(nativeInstrumentLoadingSheetBinding3);
        LottieAnimationView lottieAnimationView = nativeInstrumentLoadingSheetBinding3.dotProgressBar;
        this.mFetchPayMethodsProgress = lottieAnimationView;
        setAnimation(lottieAnimationView);
        NativeInstrumentLoadingSheetBinding nativeInstrumentLoadingSheetBinding4 = this.mLoadingInstrumentBinding;
        Intrinsics.checkNotNull(nativeInstrumentLoadingSheetBinding4);
        RelativeLayout rlLoading = nativeInstrumentLoadingSheetBinding4.rlLoading;
        Intrinsics.checkNotNullExpressionValue(rlLoading, "rlLoading");
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            activity.getWindow().setSoftInputMode(3);
        }
        return root;
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.FetchPayInstrumentsListener
    public void onResponseReceived(CJPayMethodResponse payMethodResponse) {
        LottieAnimationView lottieAnimationView;
        if (payMethodResponse == null || payMethodResponse.getBody() == null || payMethodResponse.getBody().getResultInfo() == null || payMethodResponse.getBody().getResultInfo().getResultStatus() == null || StringsKt.equals(payMethodResponse.getBody().getResultInfo().getResultStatus(), "F", true) || payMethodResponse.getBody().getMerchantPayOption() == null || payMethodResponse.getBody().getMerchantPayOption().getPaymentModes() == null || payMethodResponse.getBody().getMerchantPayOption().getPaymentModes().size() <= 0) {
            Intent intent = new Intent("kill");
            intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
            Context context = getContext();
            if (context != null) {
                aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).zDWsfFRp(intent);
            }
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().onTransactionCancel("Failed to initiate Paytm SDK. Please check transaction JSON.");
                return;
            }
            return;
        }
        DirectPaymentBL.getInstance().setResponse(payMethodResponse);
        NativeInstrumentLoadingSheetBinding nativeInstrumentLoadingSheetBinding = this.mLoadingInstrumentBinding;
        if (nativeInstrumentLoadingSheetBinding != null && (lottieAnimationView = nativeInstrumentLoadingSheetBinding.dotProgressBar) != null) {
            lottieAnimationView.setVisibility(8);
        }
        OnBottomSheetChangeListener onBottomSheetChangeListener = this.mBottomSheetChangeListener;
        if (onBottomSheetChangeListener != null) {
            onBottomSheetChangeListener.onChangeBottomSheet();
        }
    }

    public final void setBottomSheetChangeListener(OnBottomSheetChangeListener mBottomSheetChangeListener) {
        Intrinsics.checkNotNullParameter(mBottomSheetChangeListener, "mBottomSheetChangeListener");
        this.mBottomSheetChangeListener = mBottomSheetChangeListener;
    }
}
