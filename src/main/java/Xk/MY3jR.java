package Xk;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.mandate.IMandatePostPaymentHost;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.view.fragments.PNhZ1c;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final Function0 aXYSYCVY;
    public final Function0 eLbhX59K;
    public final FragmentActivity eszJ2B0a;
    public final Function0 ivfTYNl;
    public final PostPaymentEventSharedViewModel zDWsfFRp;
    public static final C0235MY3jR osx7Pl0E = new C0235MY3jR(null);
    public static final int dUI84 = 8;
    public static final Set oZ7qYn = SetsKt.setOf((Object[]) new String[]{"CHECK_BALANCE", BankPPSCTAAction.REENTER_PIN_CTA_ACTION, BankPPSCTAAction.RESET_MPIN_CTA_ACTION});

    /* JADX INFO: renamed from: Xk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0235MY3jR {
        public /* synthetic */ C0235MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0235MY3jR() {
        }
    }

    public MY3jR(FragmentActivity activity, Function0 sessionContext, Function0 currentModel, PostPaymentEventSharedViewModel eventViewModel, Function0 onDoneOrBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
        Intrinsics.checkNotNullParameter(currentModel, "currentModel");
        Intrinsics.checkNotNullParameter(eventViewModel, "eventViewModel");
        Intrinsics.checkNotNullParameter(onDoneOrBack, "onDoneOrBack");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = sessionContext;
        this.eLbhX59K = currentModel;
        this.zDWsfFRp = eventViewModel;
        this.ivfTYNl = onDoneOrBack;
    }

    public final void aXYSYCVY() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = (PostPaymentTransactionUIDataModel) this.eLbhX59K.invoke();
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.FAILURE) {
            this.eszJ2B0a.finish();
        }
    }

    public final void eLbhX59K() {
        Fragment fragmentIQPti = this.eszJ2B0a.getSupportFragmentManager().iQPti("MinimalisticBottomSheetDialogFragment");
        if (fragmentIQPti instanceof net.one97.paytm.postpaymentsdk.view.fragments.XbU7b) {
            ((net.one97.paytm.postpaymentsdk.view.fragments.XbU7b) fragmentIQPti).dismissAllowingStateLoss();
        }
    }

    public final void eszJ2B0a() {
        if (this.eszJ2B0a.getSupportFragmentManager().iQPti("ThreeDotBSDialogFragment") instanceof PNhZ1c) {
            this.zDWsfFRp.showBottomActionMenuSheet(false);
        }
    }

    public final void zDWsfFRp(CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        String deeplink = cta.getDeeplink();
        String string = deeplink != null ? StringsKt.trim((CharSequence) deeplink).toString() : null;
        if (string == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        if (O5Z56VT6.eszJ2B0a.n40GqHTQ(string)) {
            IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
            if (ppsListener != null) {
                ppsListener.checkDeepLinking(this.eszJ2B0a, string);
            }
            aXYSYCVY();
            return;
        }
        if (!oZ7qYn.contains(string)) {
            eLbhX59K();
        }
        if (!Intrinsics.areEqual(string, "CHECK_BALANCE")) {
            if (Intrinsics.areEqual(string, BankPPSCTAAction.DONE_CTA_ACTION)) {
                this.ivfTYNl.invoke();
                return;
            }
            return;
        }
        IMandatePostPaymentHost mandateHost = PostPaymentAppCommunicator.getMandateHost();
        net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst = (net.one97.paytm.postpaymentsdk.mandate.AAnYcst) this.aXYSYCVY.invoke();
        String strEszJ2B0a = aAnYcst != null ? aAnYcst.eszJ2B0a() : null;
        if (mandateHost != null) {
            mandateHost.fetchAccountBalance(this.eszJ2B0a, strEszJ2B0a, this.zDWsfFRp);
        } else {
            this.zDWsfFRp.changeBalanceState(Zk.LNd998w.AAnYcst.aXYSYCVY);
        }
    }
}
