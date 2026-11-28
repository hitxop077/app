package net.one97.paytm.nativesdk.transcation.view;

import Kc.AAnYcst;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.fragment.CustomBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.databinding.LytPaymentStatusSheetBinding;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.transcation.listners.TranscationStatusListner;
import net.one97.paytm.nativesdk.transcation.viewmodel.TranscationStatusViewmodel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class TranscationStatusSheet extends CustomBottomSheetDialogFragment implements TranscationStatusListner {
    private static final String TAG = "TranscationStatusSheet";
    private LytPaymentStatusSheetBinding lytPaymentStatusSheetBinding;
    private OnBottomSheetChangeListener mBottomSheetChangeListener;
    private Context mContext;
    private LottieAnimationView mFetchPayMethodsProgress;
    private TranscationStatusViewmodel transcationStatusViewmodel;

    private void setAnimation(LottieAnimationView lottieAnimationView) {
        this.mFetchPayMethodsProgress.setVisibility(0);
        this.mFetchPayMethodsProgress.setAnimation("Payments-Loader.json");
        this.mFetchPayMethodsProgress.loop(true);
        this.mFetchPayMethodsProgress.playAnimation();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.lytPaymentStatusSheetBinding = (LytPaymentStatusSheetBinding) W7Cnq5.oZ7qYn(getLayoutInflater(), R.layout.lyt_payment_status_sheet, null, false);
        TranscationStatusViewmodel transcationStatusViewmodel = new TranscationStatusViewmodel(this.mContext, DirectPaymentBL.getInstance().getTranscationStatusResponse(), this);
        this.transcationStatusViewmodel = transcationStatusViewmodel;
        this.lytPaymentStatusSheetBinding.setTranscationViewModel(transcationStatusViewmodel);
        LottieAnimationView lottieAnimationView = this.lytPaymentStatusSheetBinding.dotProgressBar;
        this.mFetchPayMethodsProgress = lottieAnimationView;
        setAnimation(lottieAnimationView);
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.paytm.nativesdk.transcation.view.TranscationStatusSheet.1
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                if (i10 != 4 || DeviceInfoUtils.isPaytmApp(TranscationStatusSheet.this.mContext)) {
                    return true;
                }
                TranscationStatusSheet.this.getActivity().finish();
                return false;
            }
        });
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.transcation.view.TranscationStatusSheet.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TranscationStatusSheet.this.dismiss();
                } catch (Exception e10) {
                    LogUtility.printStackTrace(TranscationStatusSheet.TAG, e10);
                }
            }
        }, 4000L);
        return this.lytPaymentStatusSheetBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.RESPONSE, DirectPaymentBL.getInstance().getTranscationStatusResponse());
        if (PaytmSDK.getCallbackListener() != null) {
            if (SDKUtility.isLinkPostScreenFlow(bundle)) {
                SDKUtility.openLinkPostPaymentActivity(getActivity(), bundle);
            } else {
                PaytmSDK.getCallbackListener().onTransactionResponse(bundle);
            }
        }
        if (getContext() == null) {
            return;
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        aedbszp.MY3jR.aXYSYCVY(getContext().getApplicationContext()).zDWsfFRp(intent);
    }

    @Override // net.one97.paytm.nativesdk.transcation.listners.TranscationStatusListner
    public void onTranscationStatus(int i10) {
        if (i10 == TranscationStatus.TXN_FAILURE.getStatus()) {
            this.lytPaymentStatusSheetBinding.iconTranscationStatus.setImageDrawable(getResources().getDrawable(R.drawable.ic_dismiss));
            this.lytPaymentStatusSheetBinding.iconTranscationStatus.setColorFilter(SafeColors.color(getContext(), AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
        } else {
            if (i10 == TranscationStatus.PENDING.getStatus()) {
                this.lytPaymentStatusSheetBinding.iconTranscationStatus.setImageDrawable(getResources().getDrawable(R.drawable.pending_themed));
                return;
            }
            if (i10 == TranscationStatus.TXN_SUCCESS.getStatus()) {
                this.lytPaymentStatusSheetBinding.iconTranscationStatus.setImageDrawable(getResources().getDrawable(R.drawable.success_themed));
            } else if (i10 == TranscationStatus.UNKNOWN.getStatus()) {
                this.lytPaymentStatusSheetBinding.iconTranscationStatus.setImageDrawable(getResources().getDrawable(R.drawable.ic_dismiss));
                this.lytPaymentStatusSheetBinding.iconTranscationStatus.setColorFilter(SafeColors.color(getContext(), AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
            }
        }
    }

    public void setBottomSheetChangeListener(OnBottomSheetChangeListener onBottomSheetChangeListener) {
        this.mBottomSheetChangeListener = onBottomSheetChangeListener;
    }
}
