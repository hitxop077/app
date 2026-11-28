package net.one97.paytm.nativesdk.instruments.common;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import fc6oya3h.XbU7b;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet;
import net.one97.paytm.nativesdk.transcation.PayFragment;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J$\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\u0011\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096\u0001R\u0011\u0010\u0003\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0018\u001a\u00020\u0017X\u0096\u000f¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/PayFragmentInteractorImpl;", "Lnet/one97/paytm/nativesdk/common/listeners/PayFragmentInteractor;", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "listener", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;)V", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "addPageVisibleGAEvent", "", "addPayFragment", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "backToCashierPage", "fragment", "Landroidx/fragment/app/Fragment;", "errorMsg", "", "showErrorDialog", "", "onWebPageFinish", "updateHelper", "context", "Landroidx/appcompat/app/AppCompatActivity;", "mContext", "getMContext", "()Landroidx/appcompat/app/AppCompatActivity;", "setMContext", "(Landroidx/appcompat/app/AppCompatActivity;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayFragmentInteractorImpl implements PayFragmentInteractor, BaseActivityListener {
    public static final int $stable = 8;
    private final BaseActivityListener listener;

    public PayFragmentInteractorImpl(BaseActivityListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPayFragment(Bundle bundle) {
        PayFragment payFragment = new PayFragment();
        payFragment.setArguments(bundle);
        UvR31Td uvR31TdRtsRj = getMContext().getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.eLbhX59K(R.id.fragment_container, payFragment, PayFragment.class.getSimpleName());
        uvR31TdRtsRj.qLLw0g();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void backToCashierPage(Fragment fragment, String errorMsg, boolean showErrorDialog) {
        onWebPageFinish();
        UvR31Td uvR31TdRtsRj = getMContext().getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        Intrinsics.checkNotNull(fragment);
        uvR31TdRtsRj.rtsRj(fragment);
        uvR31TdRtsRj.qLLw0g();
        if (showErrorDialog) {
            if (DirectPaymentBL.getInstance().getPaytmBaseView() != null) {
                DirectPaymentBL.getInstance().getPaytmBaseView().refreshLayout();
                PaytmBaseView paytmBaseView = DirectPaymentBL.getInstance().getPaytmBaseView();
                if (paytmBaseView instanceof UpiCollectViewNew) {
                    PaytmBaseView paytmBaseView2 = DirectPaymentBL.getInstance().getPaytmBaseView();
                    Intrinsics.checkNotNull(paytmBaseView2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew");
                    ((UpiCollectViewNew) paytmBaseView2).registerProceedButton();
                } else if (paytmBaseView instanceof NetBankingView) {
                    PaytmBaseView paytmBaseView3 = DirectPaymentBL.getInstance().getPaytmBaseView();
                    Intrinsics.checkNotNull(paytmBaseView3, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView");
                    ((NetBankingView) paytmBaseView3).registerProceedButton();
                }
            }
            DialogUtility.showDialog(getMContext(), errorMsg, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.common.N1vNRFSd
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    PayFragmentInteractorImpl.backToCashierPage$lambda$0(dialogInterface, i10);
                }
            });
        }
    }

    public final BaseActivityListener getListener() {
        return this.listener;
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.BaseActivityListener
    public AppCompatActivity getMContext() {
        return this.listener.getMContext();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void onWebPageFinish() {
        if (getMContext() instanceof ActivityInteractor) {
            XbU7b mContext = getMContext();
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.listeners.ActivityInteractor");
            ((ActivityInteractor) mContext).enableUiInteraction();
        }
        Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
        while (it2.hasNext()) {
            Fragment fragmentIQPti = getMContext().getSupportFragmentManager().iQPti(it2.next());
            if (fragmentIQPti instanceof BaseInstrumentSheet) {
                ((BaseInstrumentSheet) fragmentIQPti).onWebViewFinished();
            }
        }
        ViewKeyboardUtils.dismissLoadingSheet(getMContext());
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

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPageVisibleGAEvent() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void backToCashierPage$lambda$0(DialogInterface dialogInterface, int i10) {
    }
}
