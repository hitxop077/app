package net.one97.paytm.nativesdk.instruments.common;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.android.volley.Request;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsBottomsheet;
import net.one97.paytm.nativesdk.paymethods.views.fragments.InstrumentsSheet;
import net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\u0011\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096\u0001R\u0011\u0010\u0003\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0011\u001a\u00020\u0010X\u0096\u000f¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/OnBottomSheetChangeListenerImpl;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "listener", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;)V", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "onNetworkUnavailable", "", "request", "Lcom/android/volley/Request;", "", "onChangeBottomSheet", "updateHelper", "context", "Landroidx/appcompat/app/AppCompatActivity;", "mContext", "getMContext", "()Landroidx/appcompat/app/AppCompatActivity;", "setMContext", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBottomSheetChangeListenerImpl implements OnBottomSheetChangeListener, BaseActivityListener {
    private static final String TAG = "OnBottomSheetChangeListenerImpl";
    private final BaseActivityListener listener;
    public static final int $stable = 8;

    public OnBottomSheetChangeListenerImpl(BaseActivityListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final BaseActivityListener getListener() {
        return this.listener;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public AppCompatActivity getMContext() {
        return this.listener.getMContext();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener
    public void onChangeBottomSheet() {
        Fragment instrumentsBottomsheet;
        String str;
        if (getMContext() instanceof InstrumentActivity) {
            AppCompatActivity mContext = getMContext();
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.InstrumentActivity");
            ((InstrumentActivity) mContext).removeAllCallbacks();
        }
        FragmentManager supportFragmentManager = getMContext().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.iQPti(InstrumentsSheet.TAG) == null) {
            getMContext().getWindow().clearFlags(RedirectTrail.MAX_SERIALIZED_LEN);
            if (DirectPaymentBL.getInstance().isPGOverlayFlow()) {
                instrumentsBottomsheet = PGOverlay.INSTANCE.getInstance();
                str = PGOverlay.TAG;
            } else {
                instrumentsBottomsheet = new InstrumentsBottomsheet();
                str = InstrumentsBottomsheet.TAG;
            }
            try {
                if (!supportFragmentManager.ixFdeR() && !supportFragmentManager.tV9jQB5()) {
                    supportFragmentManager.k3b39g5();
                }
            } catch (Exception e10) {
                LogUtility.printStackTrace(str, e10);
            }
            try {
                supportFragmentManager.rtsRj().eLbhX59K(R.id.fragment_container, instrumentsBottomsheet, str).yxejkub().wtGiK9b(instrumentsBottomsheet).qLLw0g();
            } catch (Exception e11) {
                LogUtility.printStackTrace(str, e11);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NetworkUnavailable
    public void onNetworkUnavailable(Request<Object> request) {
        DialogUtility.showTwoButtonDialogNew(getMContext(), getMContext().getString(R.string.pg_alert), getMContext().getString(R.string.pg_internet_not_available), SFMiYa.RETRY, "Exit", new SetOnAlertButtonListeners() { // from class: net.one97.paytm.nativesdk.instruments.common.OnBottomSheetChangeListenerImpl.onNetworkUnavailable.1
            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onNegativeClicked() {
                if (PaytmSDK.getCallbackListener() != null) {
                    PaytmSDK.getCallbackListener().networkError();
                }
                aedbszp.MY3jR.aXYSYCVY(OnBottomSheetChangeListenerImpl.this.getMContext()).zDWsfFRp(new Intent("kill"));
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onPositiveClicked() {
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public void setMContext(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.listener.setMContext(appCompatActivity);
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public void updateHelper(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener.updateHelper(context);
    }
}
