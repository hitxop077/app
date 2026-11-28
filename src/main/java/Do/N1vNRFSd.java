package Do;

import Io.MandateItem;
import Ro.Gyx10a;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.databinding.VI3TfJlk;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.databinding.GMtmhHQ;
import net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H&¢\u0006\u0004\b\u001c\u0010\u0006J\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u0006J\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u0006J!\u0010&\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u0006J\u0015\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J+\u00104\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010#2\b\u00102\u001a\u0004\u0018\u00010#2\u0006\u00103\u001a\u00020#H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010\u0006J\u000f\u00109\u001a\u000208H&¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020#H&¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020#H&¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020#H&¢\u0006\u0004\b>\u0010<J=\u0010E\u001a\u00020\u00072\u0006\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#2\u0006\u0010C\u001a\u00020#2\u0006\u0010D\u001a\u00020#¢\u0006\u0004\bE\u0010FJE\u0010G\u001a\u00020\u00072\u0006\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020#2\u0006\u0010C\u001a\u00020#2\u0006\u0010D\u001a\u00020#2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u001f¢\u0006\u0004\bJ\u0010KR\u001d\u0010O\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010\u0014R\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010I\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u001d\u0010X\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010M\u001a\u0004\bW\u0010\u001b¨\u0006Y"}, d2 = {"LDo/N1vNRFSd;", "Landroidx/fragment/app/Fragment;", "LQo/RFQ3AA8;", "LWo/LNd998w;", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceListener;", "<init>", "()V", "", "awwDYus", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroidx/databinding/VI3TfJlk;", "kizXFy", "()Landroidx/databinding/VI3TfJlk;", "mEx3H", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lso/RFQ3AA8;", "dxmdhl6", "()Lso/RFQ3AA8;", "initViews", "yhZm6", "ncaY0ovd", "Lnet/one97/paytm/upi/transaction/mandate/ipo/viewmodel/PaymentsBaseViewModel;", "fNlKEW8", "()Lnet/one97/paytm/upi/transaction/mandate/ipo/viewmodel/PaymentsBaseViewModel;", "eYV4OT", "", "screenName", "flowName", "k1LND7E1", "(Ljava/lang/String;Ljava/lang/String;)V", "cHqesYC", "", "message", "xdu68", "(I)V", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;", "errorUPI", "onError", "(Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;)V", "totalBalance", PayUtility.AVAILABLE_BALANCE, CJRConstants.PASS_ACCT_TYPE, "onFetchBalanceSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onRequestEnd", "onRequestStart", "", "zECWbFJ", "()Z", "oBgel", "()Ljava/lang/String;", "zQo6G", "wPmIc", "action", "eventLabel", "eventLabel2", "eventLabel3", "eventLabel4", "eventValue", "eKMa02P", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "nZA6mbkU", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "viewModelPayments", "sxFvHXY", "(Lnet/one97/paytm/upi/transaction/mandate/ipo/viewmodel/PaymentsBaseViewModel;)V", "njNibPNp", "Lkotlin/Lazy;", "oXxpXY", "viewBinding", "LRo/Gyx10a;", "vo5p9AUA", "LRo/Gyx10a;", "knowMoreBottomSheetDialog", "gmzPK", "Lnet/one97/paytm/upi/transaction/mandate/ipo/viewmodel/PaymentsBaseViewModel;", "zYD7SXW6", "lF33E", "mandateInvokeSource", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class N1vNRFSd extends Fragment implements Qo.RFQ3AA8, Wo.LNd998w, UPICheckBalanceWrapper.UPICheckBalanceListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PaymentsBaseViewModel viewModelPayments;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Gyx10a knowMoreBottomSheetDialog;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy viewBinding = LazyKt.lazy(new Function0() { // from class: Do.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.y2LsG(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy mandateInvokeSource = LazyKt.lazy(new Function0() { // from class: Do.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.tGEOvI2(this.njNibPNp);
        }
    });

    private final VI3TfJlk oXxpXY() {
        return (VI3TfJlk) this.viewBinding.getValue();
    }

    public static final p573so.RFQ3AA8 tGEOvI2(N1vNRFSd n1vNRFSd) {
        Intent intent;
        FragmentActivity activity = n1vNRFSd.getActivity();
        Serializable serializableExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getSerializableExtra(Reflection.getOrCreateKotlinClass(p573so.RFQ3AA8.class).getSimpleName());
        if (serializableExtra instanceof p573so.RFQ3AA8) {
            return (p573so.RFQ3AA8) serializableExtra;
        }
        return null;
    }

    public static final VI3TfJlk y2LsG(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd.kizXFy();
    }

    @Override // Wo.LNd998w
    public void aB0u11(MandateItem mandateItem) {
        Wo.LNd998w.MY3jR.eszJ2B0a(this, mandateItem);
    }

    public final void awwDYus() {
        p573so.RFQ3AA8 rfq3aa8Dxmdhl6 = dxmdhl6();
        if (rfq3aa8Dxmdhl6 instanceof so.RFQ3AA8.AAnYcst) {
            if (zECWbFJ()) {
                nZA6mbkU("Ipo_bid_requests_clicked", "", "", "", "", "", "/homepage_pop_up");
                return;
            } else {
                nZA6mbkU("AutomaticMandate_bid_requests_clicked", "", "", "", "", "", "/homepage_pop_up");
                return;
            }
        }
        if (rfq3aa8Dxmdhl6 instanceof p573so.RFQ3AA8.C2247RFQ3AA8) {
            if (zECWbFJ()) {
                nZA6mbkU("Ipo_bid_requests_clicked", "", "", "", "", "", "/mt_homepage");
                return;
            } else {
                nZA6mbkU("AutomaticMandate_bid_requests_clicked", "", "", "", "", "", "/mt_homepage");
                return;
            }
        }
        if (rfq3aa8Dxmdhl6 instanceof so.RFQ3AA8.LNd998w) {
            if (zECWbFJ()) {
                nZA6mbkU("Ipo_bid_requests_clicked", "", "", "", "", "", "/mt_upi_settings_page");
                return;
            } else {
                nZA6mbkU("AutomaticMandate_bid_requests_clicked", "", "", "", "", "", "/mt_upi_settings_page");
                return;
            }
        }
        if (rfq3aa8Dxmdhl6 instanceof so.RFQ3AA8.MY3jR) {
            if (zECWbFJ()) {
                nZA6mbkU("Ipo_bid_requests_clicked", "", "", "", "", "", "/mt_ipo_bid_requests_page");
            } else {
                nZA6mbkU("AutomaticMandate_bid_requests_clicked", "", "", "", "", "", "/mt_mandate_bid_requests_page");
            }
        }
    }

    @Override // Qo.RFQ3AA8
    public void c7h0nDNJ(MandateItem mandateItem) {
        Qo.RFQ3AA8.MY3jR.eLbhX59K(this, mandateItem);
    }

    public final void cHqesYC() {
        net.one97.paytm.upi.onboarding.helper.MY3jR.C2048MY3jR c2048MY3jR = net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c2048MY3jR.osx7Pl0E(fragmentActivityRequireActivity);
    }

    @Override // Qo.RFQ3AA8
    public void cVesuPTl() {
        Qo.RFQ3AA8.MY3jR.aXYSYCVY(this);
    }

    public final p573so.RFQ3AA8 dxmdhl6() {
        return lF33E();
    }

    public final void eKMa02P(String action, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventValue) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        Intrinsics.checkNotNullParameter(eventLabel3, "eventLabel3");
        Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        if (zECWbFJ()) {
            nZA6mbkU(action, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventValue, oBgel());
        } else {
            nZA6mbkU(action, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventValue, zQo6G());
        }
    }

    public final void eYV4OT() {
        if (getActivity() != null) {
            ZTkvew3.supclA(getActivity());
        }
    }

    public final PaymentsBaseViewModel fNlKEW8() {
        PaymentsBaseViewModel paymentsBaseViewModel = this.viewModelPayments;
        if (paymentsBaseViewModel == null) {
            return null;
        }
        if (paymentsBaseViewModel != null) {
            return paymentsBaseViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelPayments");
        return null;
    }

    @Override // Qo.RFQ3AA8
    public void hLnhOuCL() {
        Qo.RFQ3AA8.MY3jR.osx7Pl0E(this);
    }

    public abstract void initViews();

    public final void k1LND7E1(String screenName, String flowName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new MY3jR(), true, true, flowName, screenName, "", "", null, null, null, 1792, null);
        }
    }

    public abstract VI3TfJlk kizXFy();

    public final p573so.RFQ3AA8 lF33E() {
        return (p573so.RFQ3AA8) this.mandateInvokeSource.getValue();
    }

    public final VI3TfJlk mEx3H() {
        return oXxpXY();
    }

    public final void nZA6mbkU(String action, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventValue, String screenName) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        Intrinsics.checkNotNullParameter(eventLabel3, "eventLabel3");
        Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (zECWbFJ()) {
            Qq2TyU2J.zDWsfFRp(requireContext(), wPmIc(), action, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventValue, screenName, "TPAP_UPI");
        } else {
            Qq2TyU2J.zDWsfFRp(requireContext(), wPmIc(), action, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventValue, screenName, "TPAP_UPI");
        }
    }

    public final void ncaY0ovd() {
        if (this.knowMoreBottomSheetDialog == null) {
            this.knowMoreBottomSheetDialog = Gyx10a.INSTANCE.aXYSYCVY();
        }
        Gyx10a gyx10a = this.knowMoreBottomSheetDialog;
        Gyx10a gyx10a2 = null;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("knowMoreBottomSheetDialog");
            gyx10a = null;
        }
        if (gyx10a.isVisible()) {
            return;
        }
        Gyx10a gyx10a3 = this.knowMoreBottomSheetDialog;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("knowMoreBottomSheetDialog");
        } else {
            gyx10a2 = gyx10a3;
        }
        gyx10a2.show(getChildFragmentManager(), Gyx10a.class.getSimpleName());
    }

    public abstract String oBgel();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        VI3TfJlk vI3TfJlkOXxpXY = oXxpXY();
        if (vI3TfJlkOXxpXY != null && (root = vI3TfJlkOXxpXY.getRoot()) != null) {
            return root;
        }
        FrameLayout root2 = GMtmhHQ.eLbhX59K(inflater).getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
        Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onFetchBalanceSuccess(String totalBalance, String availableBalance, String accountType) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews();
        awwDYus();
    }

    @Override // Qo.RFQ3AA8
    public void pJRO5(SFMiYa sFMiYa) {
        Qo.RFQ3AA8.MY3jR.dUI84(this, sFMiYa);
    }

    public final void sxFvHXY(PaymentsBaseViewModel viewModelPayments) {
        Intrinsics.checkNotNullParameter(viewModelPayments, "viewModelPayments");
        this.viewModelPayments = viewModelPayments;
    }

    @Override // Qo.RFQ3AA8
    public void t6NhO2(MandateItem mandateItem) {
        Qo.RFQ3AA8.MY3jR.eszJ2B0a(this, mandateItem);
    }

    @Override // Qo.RFQ3AA8
    public void tF6en9aP() {
        Qo.RFQ3AA8.MY3jR.zDWsfFRp(this);
    }

    public abstract String wPmIc();

    @Override // Qo.RFQ3AA8
    public void x1WJE9FH(MandateItem mandateItem) {
        Qo.RFQ3AA8.MY3jR.ivfTYNl(this, mandateItem);
    }

    public final void xdu68(int message) {
        try {
            Toast.makeText(getContext(), getString(message), 0).show();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final void yhZm6() {
        if (this.knowMoreBottomSheetDialog == null) {
            this.knowMoreBottomSheetDialog = Gyx10a.INSTANCE.eszJ2B0a();
        }
        Gyx10a gyx10a = this.knowMoreBottomSheetDialog;
        Gyx10a gyx10a2 = null;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("knowMoreBottomSheetDialog");
            gyx10a = null;
        }
        if (gyx10a.isVisible()) {
            return;
        }
        Gyx10a gyx10a3 = this.knowMoreBottomSheetDialog;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("knowMoreBottomSheetDialog");
        } else {
            gyx10a2 = gyx10a3;
        }
        gyx10a2.show(getChildFragmentManager(), Gyx10a.class.getSimpleName());
    }

    public abstract boolean zECWbFJ();

    public abstract String zQo6G();

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onRequestEnd() {
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onRequestStart() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Zj.RFQ3AA8 {
        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
        }
    }
}
