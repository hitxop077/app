package Co;

import Hj.AXWzg4r;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Zj.GU39Hcg;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.checkbalance.UPICheckBalanceHelper;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.common.util.Bv3FS;
import net.one97.paytm.upi.databinding.QChIE25g;
import net.one97.paytm.upi.onboarding.profile.view.UpiSetMPINActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\n\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u0083\u0001\u0084\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b&\u0010'J-\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020,2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\t2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J)\u0010;\u001a\u00020\t2\u0006\u00106\u001a\u0002052\u0006\u00109\u001a\u0002052\b\u0010\u000f\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b;\u0010<J)\u0010>\u001a\u00020\t2\u0006\u00106\u001a\u0002052\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010=\u001a\u00020\u0013¢\u0006\u0004\b>\u0010?J\u001d\u0010B\u001a\u00020\t2\u0006\u0010@\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u0013¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\tH\u0016¢\u0006\u0004\bD\u0010\u0006J\u000f\u0010E\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u0010\u0006J\u0017\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ+\u0010N\u001a\u00020\t2\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010L\u001a\u0004\u0018\u00010J2\u0006\u0010M\u001a\u00020JH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u000eH\u0016¢\u0006\u0004\bQ\u0010\u001aJ\u001f\u0010S\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010R\u001a\u000205H\u0016¢\u0006\u0004\bS\u0010TJ\u0019\u0010U\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bU\u0010\u001aR\u0014\u0010X\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Z\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\bY\u0010WR\u0014\u0010\\\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u0010WR\u0014\u0010^\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\b]\u0010WR\u0014\u0010`\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\b_\u0010WR\u0014\u0010b\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\ba\u0010WR\u0014\u0010d\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\bc\u0010WR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010l\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010s\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010z\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0085\u0001"}, d2 = {"LCo/LNd998w;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceListener;", "LCo/N1vNRFSd$MY3jR;", "<init>", "()V", "Lnet/one97/paytm/upi/databinding/QChIE25g;", "binding", "", "zECWbFJ", "(Lnet/one97/paytm/upi/databinding/QChIE25g;)V", "awwDYus", "", "LMj/AXWzg4r;", "data", "bPMWP", "(Ljava/util/List;Lnet/one97/paytm/upi/databinding/QChIE25g;)V", "ncaY0ovd", "", "tGEOvI2", "()Z", "kizXFy", "nZA6mbkU", "upiSinglePspBankAccount", "oBgel", "(LMj/AXWzg4r;)V", "showWithoutReEnter", "eYV4OT", "(Z)V", "eKMa02P", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "", CJRWalletConstants.REQUEST_CODE, "xdu68", "(I)V", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "cameFromBottomSheet", "cHqesYC", "(ILMj/AXWzg4r;Z)V", "upiPluginBankAccount", "cameFromError", "yhZm6", "(LMj/AXWzg4r;Z)V", "onRequestStart", "onRequestEnd", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;", "errorUPI", "onError", "(Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;)V", "", "totalBalance", PayUtility.AVAILABLE_BALANCE, CJRConstants.PASS_ACCT_TYPE, "onFetchBalanceSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "bank", "t6vEnjR", "position", "lRish", "(LMj/AXWzg4r;I)V", "jbJcSKo", "njNibPNp", "I", "START_DEVICE_REGISTRATION_REQ_CODE", "vo5p9AUA", "CHECK_BALANCE_REQ_CODE", "gmzPK", "CHECK_BAL_DEVICE_BINDING_REQ_CODE", "zYD7SXW6", "SET_UPI_PIN_REQ_CODE", "xINpNt2d", "REQUEST_CODE_ADD_BANK", "fdmP9GD", "REQUEST_CODE_RESET_MPIN", "vskcqLTQ", "REQUEST_CODE_SELECT_BANK_ACCOUNT", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "pz7TsV", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "viewModel", "LCo/N1vNRFSd;", "dNE3s", "LCo/N1vNRFSd;", "vpaListAdapter", "Lnet/one97/paytm/pluginupi/checkbalance/UPICheckBalanceHelper;", "i2VlO", "Lnet/one97/paytm/pluginupi/checkbalance/UPICheckBalanceHelper;", "helper", "zigsCJW", "LMj/AXWzg4r;", "selectedBankAccount", "LCo/LNd998w$AAnYcst;", "ca3iT", "LCo/LNd998w$AAnYcst;", "accountClickListener", "bBHqyf", "Z", "isIPOTxn", "", "xnFvJEz", SFMiYa.DEBIT_BANK, "amount", "cOkM2", "Ljava/lang/String;", "requestType", "sRtu3PUY", "MY3jR", "AAnYcst", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w extends p562sd.W7Cnq5 implements View.OnClickListener, UPICheckBalanceWrapper.UPICheckBalanceListener, Co.N1vNRFSd.MY3jR {

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean isIPOTxn;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String requestType;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AAnYcst accountClickListener;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Co.N1vNRFSd vpaListAdapter;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public UPICheckBalanceHelper helper;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int START_DEVICE_REGISTRATION_REQ_CODE;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public MandateConfirmationViewModel viewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public double amount;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public UpiSinglePspBankAccount selectedBankAccount;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int CHECK_BALANCE_REQ_CODE = 1;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int CHECK_BAL_DEVICE_BINDING_REQ_CODE = 2;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int SET_UPI_PIN_REQ_CODE = 3;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final int REQUEST_CODE_ADD_BANK = 4;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final int REQUEST_CODE_RESET_MPIN = 1221;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final int REQUEST_CODE_SELECT_BANK_ACCOUNT = 1222;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void r1Qlf(UpiSinglePspBankAccount upiSinglePspBankAccount);
    }

    /* JADX INFO: renamed from: Co.LNd998w$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w eszJ2B0a(String account, String type, boolean z10, double d10) {
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(type, "type");
            LNd998w lNd998w = new LNd998w();
            Bundle bundle = new Bundle();
            bundle.putString(SFMiYa.WISH_LIST_SOURCE_ACCOUNT, account);
            bundle.putString(Ac.RFQ3AA8.GTM_KEY_TYPE, type);
            bundle.putBoolean("isIPOTxn", z10);
            bundle.putDouble("amount", d10);
            lNd998w.setArguments(bundle);
            return lNd998w;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ho.MY3jR.AAnYcst.values().length];
            try {
                iArr[Ho.MY3jR.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ho.MY3jR.AAnYcst.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ho.MY3jR.AAnYcst.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[UpiSinglePspBankAccount.MY3jR.values().length];
            try {
                iArr2[UpiSinglePspBankAccount.MY3jR.UPI.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
        }
    }

    private final void eYV4OT(boolean showWithoutReEnter) {
        if (isAdded()) {
            Bv3FS.Companion companion = Bv3FS.INSTANCE;
            C0024LNd998w c0024LNd998w = new C0024LNd998w();
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            companion.eszJ2B0a(c0024LNd998w, childFragmentManager, showWithoutReEnter);
        }
    }

    private final void nZA6mbkU() {
        if (p497q7.LNd998w.dhljW(getContext())) {
            UpiPluginBankLAPActivity.Companion.osx7Pl0E(UpiPluginBankLAPActivity.INSTANCE, this, this.REQUEST_CODE_SELECT_BANK_ACCOUNT, null, null, null, false, null, false, false, false, null, 2044, null);
        } else {
            ZTkvew3.supclA(getActivity());
        }
    }

    public static final void sxFvHXY(LNd998w lNd998w, QChIE25g qChIE25g, Ho.MY3jR mY3jR) {
        Co.N1vNRFSd n1vNRFSd;
        Co.N1vNRFSd n1vNRFSd2 = null;
        Ho.MY3jR.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        boolean z10 = true;
        if ((aAnYcstELbhX59K == null ? -1 : RFQ3AA8.eszJ2B0a[aAnYcstELbhX59K.ordinal()]) == 1 && (n1vNRFSd = lNd998w.vpaListAdapter) != null) {
            if (n1vNRFSd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
                n1vNRFSd = null;
            }
            n1vNRFSd.c1pvtY(UpiGTMLoader.pv6OM().csdTuPIG());
            n1vNRFSd.nyeBEo(UpiGTMLoader.pv6OM().hob1ko());
            Co.N1vNRFSd n1vNRFSd3 = lNd998w.vpaListAdapter;
            if (n1vNRFSd3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
                n1vNRFSd3 = null;
            }
            n1vNRFSd3.eImdmIyv(lNd998w.isIPOTxn);
            Co.N1vNRFSd n1vNRFSd4 = lNd998w.vpaListAdapter;
            if (n1vNRFSd4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
                n1vNRFSd4 = null;
            }
            n1vNRFSd4.n84TFkA9(lNd998w.amount);
            Co.N1vNRFSd n1vNRFSd5 = lNd998w.vpaListAdapter;
            if (n1vNRFSd5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
                n1vNRFSd5 = null;
            }
            n1vNRFSd5.mK94T(StringsKt.equals(lNd998w.requestType, "ONETIME", true) || StringsKt.equals(lNd998w.requestType, "OTM", true));
            Co.N1vNRFSd n1vNRFSd6 = lNd998w.vpaListAdapter;
            if (n1vNRFSd6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
            } else {
                n1vNRFSd2 = n1vNRFSd6;
            }
            n1vNRFSd2.fk0tr((List) mY3jR.eszJ2B0a());
            Collection collection = (Collection) mY3jR.eszJ2B0a();
            if (collection != null && !collection.isEmpty()) {
                z10 = false;
            }
            if (z10) {
                return;
            }
            lNd998w.bPMWP((List) mY3jR.eszJ2B0a(), qChIE25g);
        }
    }

    private final boolean tGEOvI2() {
        return ZTkvew3.gOqrBax(getContext());
    }

    public static /* synthetic */ void y2LsG(LNd998w lNd998w, int i10, UpiSinglePspBankAccount upiSinglePspBankAccount, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        lNd998w.cHqesYC(i10, upiSinglePspBankAccount, z10);
    }

    public static final void zQo6G(LNd998w lNd998w, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(net.one97.paytm.upi.Bv3FS.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            frameLayout.setBackgroundColor(lNd998w.getResources().getColor(HicDZW.transparent));
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setHideable(true);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    public final void awwDYus(final QChIE25g binding) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            MandateConfirmationViewModel mandateConfirmationViewModel = (MandateConfirmationViewModel) new KpPYc30(this, new net.one97.paytm.upi.transaction.mandate.utils.W7Cnq5(application)).eszJ2B0a(MandateConfirmationViewModel.class);
            this.viewModel = mandateConfirmationViewModel;
            MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
            if (mandateConfirmationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mandateConfirmationViewModel = null;
            }
            mandateConfirmationViewModel.rOicYIrx(activity, null, null);
            MandateConfirmationViewModel mandateConfirmationViewModel3 = this.viewModel;
            if (mandateConfirmationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mandateConfirmationViewModel2 = mandateConfirmationViewModel3;
            }
            mandateConfirmationViewModel2.lRish().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: Co.AAnYcst
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    LNd998w.sxFvHXY(this.njNibPNp, binding, (Ho.MY3jR) obj);
                }
            });
        }
    }

    public final void bPMWP(List data, QChIE25g binding) {
        String vpa;
        UpiBankPspDetail pspLinkedAccount;
        MandateConfirmationViewModel mandateConfirmationViewModel = this.viewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel2 = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateConfirmationViewModel = null;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccountEGN7m5 = mandateConfirmationViewModel.eGN7m5();
        String strDUI84 = ZKBAd.dUI84(upiSinglePspBankAccountEGN7m5 != null ? upiSinglePspBankAccountEGN7m5.getName() : null);
        binding.zigsCJW.setText(strDUI84);
        TextView textView = binding.xnFvJEz;
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.viewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mandateConfirmationViewModel2 = mandateConfirmationViewModel3;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccountEGN7m6 = mandateConfirmationViewModel2.eGN7m5();
        if (upiSinglePspBankAccountEGN7m6 == null || (pspLinkedAccount = upiSinglePspBankAccountEGN7m6.getPspLinkedAccount()) == null || (vpa = pspLinkedAccount.getVpa()) == null) {
            vpa = "";
        }
        textView.setText(vpa);
        binding.vskcqLTQ.setText(ZTkvew3.egsKh(strDUI84));
    }

    public final void cHqesYC(int requestCode, UpiSinglePspBankAccount upiSinglePspBankAccount, boolean cameFromBottomSheet) {
        Intent intent = new Intent(getActivity(), (Class<?>) UpiSetMPINActivity.class);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(upiSinglePspBankAccount);
        arrayList.add(upiSinglePspBankAccount);
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        String vpa = pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null;
        Intrinsics.checkNotNull(vpa);
        intent.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, new ItX6BnZf.MY3jR(null, vpa).dUI84(arrayList).eszJ2B0a());
        intent.putExtra("came_from_incorrect_mpin_dialog", cameFromBottomSheet);
        startActivityForResult(intent, requestCode);
    }

    public final void eKMa02P() {
        if (isResumed()) {
            dismiss();
        }
    }

    @Override // Co.N1vNRFSd.MY3jR
    public void jbJcSKo(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        if (isResumed()) {
            if (p497q7.LNd998w.dhljW(getContext())) {
                y2LsG(this, this.SET_UPI_PIN_REQ_CODE, upiSinglePspBankAccount, false, 4, null);
            } else {
                ZTkvew3.supclA(getActivity());
            }
        }
    }

    public final void kizXFy() {
        UjGBKKw ujGBKKwRtsRj = GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (ujGBKKwRtsRj.nyeBEo(contextRequireContext)) {
            return;
        }
        UpiPluginBankLAPActivity.Companion companion = UpiPluginBankLAPActivity.INSTANCE;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
        companion.aXYSYCVY((PaytmActivity) activity, SDKConstants.REQUEST_CODE_UPI_ONBOARDING, null, "", "", "", false, "", false, false, false, "");
    }

    @Override // Co.N1vNRFSd.MY3jR
    public void lRish(UpiSinglePspBankAccount upiSinglePspBankAccount, int position) {
        Intrinsics.checkNotNullParameter(upiSinglePspBankAccount, "upiSinglePspBankAccount");
        this.selectedBankAccount = upiSinglePspBankAccount;
        if (isResumed()) {
            if (!p497q7.LNd998w.dhljW(getContext())) {
                ZTkvew3.supclA(getActivity());
                return;
            }
            if (RFQ3AA8.aXYSYCVY[upiSinglePspBankAccount.getPaymentMode().ordinal()] == 1) {
                oBgel(upiSinglePspBankAccount);
            }
        }
    }

    public final void ncaY0ovd() {
        if (!GU39Hcg.ivfTYNl.eszJ2B0a().f4bPf(requireContext())) {
            kizXFy();
        } else if (tGEOvI2()) {
            nZA6mbkU();
        } else {
            xdu68(this.START_DEVICE_REGISTRATION_REQ_CODE);
        }
    }

    public final void oBgel(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        LNd998w lNd998w;
        if (this.helper == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            lNd998w = this;
            lNd998w.helper = new UPICheckBalanceHelper.MY3jR(contextRequireContext, lNd998w, "mandate_account_bottom_sheet", null, 8, null).eLbhX59K(Integer.valueOf(lNd998w.CHECK_BAL_DEVICE_BINDING_REQ_CODE)).osx7Pl0E(this).oZ7qYn(LNd998w.class.getName()).rjljd6i(LNd998w.class.getName()).eszJ2B0a();
        } else {
            lNd998w = this;
        }
        UPICheckBalanceHelper uPICheckBalanceHelper = lNd998w.helper;
        Intrinsics.checkNotNull(uPICheckBalanceHelper);
        String derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId();
        Intrinsics.checkNotNull(derivedAccRefId);
        uPICheckBalanceHelper.nyeBEo(derivedAccRefId);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        FragmentActivity activity;
        String vpa;
        UpiBankPspDetail pspLinkedAccount;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            if (requestCode == this.CHECK_BALANCE_REQ_CODE) {
                Toast.makeText(getActivity(), Gyx10a.upi_check_balance_error, 1).show();
                return;
            }
            return;
        }
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (requestCode != this.REQUEST_CODE_SELECT_BANK_ACCOUNT) {
            if ((requestCode == this.REQUEST_CODE_ADD_BANK || requestCode == this.SET_UPI_PIN_REQ_CODE || requestCode == this.REQUEST_CODE_RESET_MPIN) && (activity = getActivity()) != null) {
                MandateConfirmationViewModel mandateConfirmationViewModel2 = this.viewModel;
                if (mandateConfirmationViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    mandateConfirmationViewModel2 = null;
                }
                mandateConfirmationViewModel2.rOicYIrx(activity, null, null);
                return;
            }
            return;
        }
        Serializable serializableExtra = data != null ? data.getSerializableExtra("account_provider") : null;
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializableExtra;
        SingleBankLinkingActivity.Companion companion = SingleBankLinkingActivity.INSTANCE;
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.viewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mandateConfirmationViewModel = mandateConfirmationViewModel3;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccountEGN7m5 = mandateConfirmationViewModel.eGN7m5();
        if (upiSinglePspBankAccountEGN7m5 == null || (pspLinkedAccount = upiSinglePspBankAccountEGN7m5.getPspLinkedAccount()) == null || (vpa = pspLinkedAccount.getVpa()) == null) {
            vpa = "";
        }
        SingleBankLinkingActivity.Companion.q1ORKN(companion, this, c1889MY3jR, vpa, this.REQUEST_CODE_ADD_BANK, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof AAnYcst) {
            this.accountClickListener = (AAnYcst) context;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = net.one97.paytm.upi.Bv3FS.addBankAccount;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            ncaY0ovd();
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Co.RFQ3AA8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                LNd998w.zQo6G(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.upi.SFMiYa.recurring_accounts_bottomsheet_fragment, container, false);
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
        Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
        if (isResumed()) {
            if (errorUPI == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN) {
                eYV4OT(false);
            } else if (errorUPI == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES) {
                eYV4OT(true);
            } else {
                ZTkvew3.m7KrVcu(getActivity(), errorUPI);
            }
        }
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onFetchBalanceSuccess(String totalBalance, String availableBalance, String accountType) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        if (isResumed()) {
            String string = (AXWzg4r.eszJ2B0a(accountType) == AXWzg4r.MY3jR.UOD || AXWzg4r.eszJ2B0a(accountType) == AXWzg4r.MY3jR.SOD) ? getString(Gyx10a.upi_balance_credit_limit, VVpVRy.ceTXybVl(totalBalance), VVpVRy.ceTXybVl(availableBalance)) : getString(Gyx10a.upi_new_balance, VVpVRy.ceTXybVl(availableBalance));
            Co.N1vNRFSd n1vNRFSd = this.vpaListAdapter;
            if (n1vNRFSd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
                n1vNRFSd = null;
            }
            n1vNRFSd.bsO5Vo(string);
        }
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onRequestEnd() {
        Co.N1vNRFSd n1vNRFSd = this.vpaListAdapter;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
            n1vNRFSd = null;
        }
        n1vNRFSd.jAM6dcNA();
    }

    @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onRequestStart() {
        Co.N1vNRFSd n1vNRFSd = this.vpaListAdapter;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
            n1vNRFSd = null;
        }
        n1vNRFSd.wtGiK9b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        QChIE25g qChIE25gEszJ2B0a = QChIE25g.eszJ2B0a(view);
        Intrinsics.checkNotNullExpressionValue(qChIE25gEszJ2B0a, "bind(...)");
        String string = requireArguments().getString(Ac.RFQ3AA8.GTM_KEY_TYPE);
        Intrinsics.checkNotNull(string);
        Co.N1vNRFSd n1vNRFSd = new Co.N1vNRFSd(string);
        this.vpaListAdapter = n1vNRFSd;
        String string2 = requireArguments().getString(SFMiYa.WISH_LIST_SOURCE_ACCOUNT);
        Intrinsics.checkNotNull(string2);
        n1vNRFSd.oyaOvpOs(string2);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isIPOTxn = arguments.getBoolean("isIPOTxn", false);
            this.amount = arguments.getDouble("amount", 0.0d);
            this.requestType = arguments.getString(Ac.RFQ3AA8.GTM_KEY_TYPE, "");
        }
        zECWbFJ(qChIE25gEszJ2B0a);
        awwDYus(qChIE25gEszJ2B0a);
    }

    @Override // Co.N1vNRFSd.MY3jR
    public void t6vEnjR(UpiSinglePspBankAccount bank) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        AAnYcst aAnYcst = this.accountClickListener;
        if (aAnYcst != null) {
            aAnYcst.r1Qlf(bank);
        }
        eKMa02P();
    }

    public final void xdu68(int requestCode) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new N1vNRFSd(), true, true, "add_bank", "mandate_account_bottom_sheet", "", "", null, null, null, 1792, null);
        }
    }

    public final void yhZm6(UpiSinglePspBankAccount upiPluginBankAccount, boolean cameFromError) {
        Intrinsics.checkNotNullParameter(upiPluginBankAccount, "upiPluginBankAccount");
        Intent intent = new Intent(getActivity(), (Class<?>) UpiSetMPINActivity.class);
        List listListOf = CollectionsKt.listOf(upiPluginBankAccount);
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.selectedBankAccount;
        if (upiSinglePspBankAccount == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedBankAccount");
            upiSinglePspBankAccount = null;
        }
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        String vpa = pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null;
        Intrinsics.checkNotNull(vpa);
        intent.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, new ItX6BnZf.MY3jR(null, vpa).dUI84(listListOf).eszJ2B0a());
        intent.putExtra("came_from_incorrect_mpin_dialog", cameFromError);
        startActivityForResult(intent, this.REQUEST_CODE_RESET_MPIN);
    }

    public final void zECWbFJ(QChIE25g binding) {
        RecyclerView recyclerView = binding.gmzPK;
        Co.N1vNRFSd n1vNRFSd = this.vpaListAdapter;
        Co.N1vNRFSd n1vNRFSd2 = null;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
            n1vNRFSd = null;
        }
        recyclerView.setAdapter(n1vNRFSd);
        Co.N1vNRFSd n1vNRFSd3 = this.vpaListAdapter;
        if (n1vNRFSd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpaListAdapter");
        } else {
            n1vNRFSd2 = n1vNRFSd3;
        }
        n1vNRFSd2.eTQUrp(this);
        binding.xINpNt2d.setOnClickListener(this);
        binding.fdmP9GD.zYD7SXW6.setCompoundDrawablesRelativeWithIntrinsicBounds(Lx1jI.upi_ic_security_shield, 0, 0, 0);
    }

    /* JADX INFO: renamed from: Co.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0024LNd998w implements Bv3FS.AAnYcst {
        public C0024LNd998w() {
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void aXYSYCVY() {
            LNd998w lNd998w = LNd998w.this;
            UpiSinglePspBankAccount upiSinglePspBankAccount = lNd998w.selectedBankAccount;
            if (upiSinglePspBankAccount == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedBankAccount");
                upiSinglePspBankAccount = null;
            }
            lNd998w.yhZm6(upiSinglePspBankAccount, true);
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eLbhX59K() {
            LNd998w lNd998w = LNd998w.this;
            UpiSinglePspBankAccount upiSinglePspBankAccount = lNd998w.selectedBankAccount;
            if (upiSinglePspBankAccount == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedBankAccount");
                upiSinglePspBankAccount = null;
            }
            lNd998w.oBgel(upiSinglePspBankAccount);
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eszJ2B0a() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Zj.RFQ3AA8 {
        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
        }
    }
}
