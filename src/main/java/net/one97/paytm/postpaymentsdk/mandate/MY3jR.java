package net.one97.paytm.postpaymentsdk.mandate;

import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static String aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(FragmentActivity fragmentActivity, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        if (fragmentActivity.getSupportFragmentManager().iQPti("MinimalisticBottomSheetDialogFragment") != null) {
            return;
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        o5z56vt6.loadBottomSheetFragment(postPaymentTransactionUIDataModel, "MinimalisticBottomSheetDialogFragment", o5z56vt6.getDateFromMiliSeconds(Long.valueOf(o5z56vt6.lLajV96G(postPaymentTransactionUIDataModel.getTimeStamp())), "dd MMM, hh:mm a"), fragmentActivity.getSupportFragmentManager(), false);
    }

    public final void eszJ2B0a(FragmentActivity activity, PostPaymentTransactionUIDataModel model, AAnYcst aAnYcst) {
        TxnMeta txnMeta;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        PostPaymentSDKUITheme uiTheme = null;
        if (ppsListener != null) {
            ppsListener.setPPSTerminalDataModel(model.isTerminalState() ? model : null);
        }
        if (model.getTxnStatus() == TransactionStatus.FAILURE) {
            ArrayList<TxnMeta> txnMeta2 = model.getTxnMeta();
            if (txnMeta2 != null && (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) != null) {
                uiTheme = txnMeta.getUiTheme();
            }
            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                aXYSYCVY(activity, model);
            }
        }
        if (aAnYcst == null || !aAnYcst.zPJpxWz() || model.getTxnStatus() != TransactionStatus.SUCCESS || Intrinsics.areEqual(model.getTxnId(), aXYSYCVY)) {
            return;
        }
        aXYSYCVY = model.getTxnId();
        IMandatePostPaymentHost mandateHost = PostPaymentAppCommunicator.getMandateHost();
        if (mandateHost != null) {
            IMandatePostPaymentHost.MY3jR.eszJ2B0a(mandateHost, true, "SUCCESS", null, null, 12, null);
        }
    }
}
