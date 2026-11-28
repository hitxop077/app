package net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0001|B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ(\u0010\u0018\u001a\u00020\u00052\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\u0002\b\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J-\u0010.\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\b2\b\u0010-\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b.\u0010/J-\u00101\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\b2\b\u0010-\u001a\u0004\u0018\u00010\b2\b\u00100\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b1\u0010/J#\u00103\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010\b2\b\u00102\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b5\u0010\u000fJ#\u00106\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\b2\b\u0010-\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b6\u00104J\u0019\u00107\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b7\u0010\u000fJ\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004J7\u0010=\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u00010\b2\b\u0010:\u001a\u0004\u0018\u00010\b2\b\u0010;\u001a\u0004\u0018\u00010\f2\b\u0010<\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0005H\u0016¢\u0006\u0004\b?\u0010\u0004J5\u0010C\u001a\u00020\u00052\b\u0010@\u001a\u0004\u0018\u00010\b2\b\u0010A\u001a\u0004\u0018\u00010\b2\b\u0010B\u001a\u0004\u0018\u00010\b2\u0006\u0010:\u001a\u00020\bH\u0016¢\u0006\u0004\bC\u0010DJ5\u0010E\u001a\u00020\u00052\b\u0010@\u001a\u0004\u0018\u00010\b2\b\u0010A\u001a\u0004\u0018\u00010\b2\b\u0010B\u001a\u0004\u0018\u00010\b2\u0006\u0010:\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010DJ\u0019\u0010F\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bF\u0010\u000bJ#\u0010H\u001a\u00020\u00052\b\u0010@\u001a\u0004\u0018\u00010\b2\b\u0010G\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bH\u00104J\u000f\u0010I\u001a\u00020\bH\u0016¢\u0006\u0004\bI\u0010JJ\u0019\u0010M\u001a\u00020\u00052\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ#\u0010Q\u001a\u00020\u00052\b\u0010O\u001a\u0004\u0018\u00010\b2\b\u0010P\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bQ\u00104J\u0019\u0010R\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bR\u0010\u000bJ\u000f\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ)\u0010Z\u001a\u00020\u00052\u0006\u0010V\u001a\u00020S2\u0006\u0010W\u001a\u00020S2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010aR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010r\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010v\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010qR\u0016\u0010x\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010aR\u0016\u0010z\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010a¨\u0006}"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/W7Cnq5;", "Lsd/W7Cnq5;", "Lsj/AAnYcst;", "<init>", "()V", "", "kizXFy", "bPMWP", "", SDKConstants.ICON_URL, "eKMa02P", "(Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "awwDYus", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "dismissBottomSheet", "eYV4OT", "errorCode", "sxFvHXY", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/ExtensionFunctionType;", "operation", "yhZm6", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lsj/MY3jR;", "bankLinkingViewModel", "y2LsG", "(Lsj/MY3jR;)V", Constants.EVENTS_BANK_NAME, "mob", "jU0WYe", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "responseCode", "jbLylZb7", "responseMsg", "roOlr", "(Ljava/lang/String;Ljava/lang/String;)V", "kTQyJgB", "i79wcYC", "s7zrvy2V", "nZssKt", "response", "message", "finalUpiDetails", "mAccountProviderName", "qIFPdAS", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;Ljava/lang/String;)V", "gTWZq6s", "respCode", "accountProvider", "autoBankLinkingIfsc", "e0iijGfH", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "adXMZ", "bxY7oY", "respMessage", "bJqVw", "lxTJQA", "()Ljava/lang/String;", "Llk/MY3jR;", "commonMapperData", "kEFka3", "(Llk/MY3jR;)V", "resCode", "resMsg", "lyNDS", "ovlLw", "", "getTheme", "()I", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/MY3jR;", "njNibPNp", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/MY3jR;", "viewmodel", "vo5p9AUA", "Ljava/lang/String;", "mVpa", "gmzPK", "preferredPsp", "zYD7SXW6", "pspToDeb", "Lmp/RFQ3AA8;", "xINpNt2d", "Lmp/RFQ3AA8;", "mViewBinding", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "fdmP9GD", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "mSelectedBank", "", "vskcqLTQ", "Z", "sendBankLinkingStatusPulse", "pz7TsV", "autoBankLinking", "dNE3s", "isUserRestrictedForOB", "i2VlO", "screenName", "zigsCJW", "flowName", "ca3iT", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class W7Cnq5 extends p562sd.W7Cnq5 implements p568sj.AAnYcst {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isUserRestrictedForOB;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR mSelectedBank;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR viewmodel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean autoBankLinking;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String mVpa;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean sendBankLinkingStatusPulse;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p394mp.RFQ3AA8 mViewBinding;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int bBHqyf = 8;
    public static final String xnFvJEz = "BankVpaBottomSheetFragment";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String preferredPsp = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String pspToDeb = "";

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String flowName = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Zj.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            FragmentActivity activity = W7Cnq5.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR mY3jR = W7Cnq5.this.viewmodel;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.W7Cnq5$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return W7Cnq5.xnFvJEz;
        }

        public Companion() {
        }
    }

    public static final Unit cHqesYC(W7Cnq5 w7Cnq5, String str, String str2, String str3, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        p053bk.MY3jR mY3jRD3penA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().d3penA();
        if (mY3jRD3penA != null) {
            mY3jRD3penA.eszJ2B0a();
        }
        if (UpiGTMLoader.pv6OM().ziEMq() && w7Cnq5.sendBankLinkingStatusPulse) {
            w7Cnq5.sxFvHXY(str == null ? "" : str);
        }
        if (w7Cnq5.getActivity() instanceof UpiPluginBankLAPActivity) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = checkIfFragmentAttached.getString(p363lp.GU39Hcg.we_could_not_find_any_account);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str4 = String.format(string, Arrays.copyOf(new Object[]{str2, str3}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            w7Cnq5.dismissBottomSheet();
            FragmentActivity activity = w7Cnq5.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity");
            UpiPluginBankLAPActivity.c7YX1WU9((UpiPluginBankLAPActivity) activity, w7Cnq5.mSelectedBank, str4, str, false, false, 24, null);
        } else {
            w7Cnq5.dismissBottomSheet();
        }
        return Unit.INSTANCE;
    }

    private final void dismissBottomSheet() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue() && isAdded() && isVisible()) {
                dismissAllowingStateLoss();
            }
        }
    }

    public static final void k5jtefQd(W7Cnq5 w7Cnq5) {
        w7Cnq5.dismissBottomSheet();
        FragmentActivity activity = w7Cnq5.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity");
        UpiPluginBankLAPActivity.c7YX1WU9((UpiPluginBankLAPActivity) activity, w7Cnq5.mSelectedBank, "", "", false, w7Cnq5.isUserRestrictedForOB, 8, null);
    }

    public static final Unit nZA6mbkU(W7Cnq5 w7Cnq5, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR mY3jR = w7Cnq5.viewmodel;
        if (mY3jR != null) {
            mY3jR.oZ7qYn();
        }
        w7Cnq5.awwDYus(itX6BnZf);
        return Unit.INSTANCE;
    }

    public static final Unit ncaY0ovd(W7Cnq5 w7Cnq5, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        p053bk.MY3jR mY3jRD3penA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().d3penA();
        if (mY3jRD3penA != null) {
            mY3jRD3penA.aXYSYCVY();
        }
        net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eLbhX59K(net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a, true, false, 2, null);
        Qq2TyU2J.eszJ2B0a(w7Cnq5.getActivity(), "paytm_money_transfer", Ac.RFQ3AA8.MONEY_TRANSFER_EVENT_ACTION_ADD_NEW_CLICKED, "true", "", "", "TPAP_UPI");
        w7Cnq5.eYV4OT(itX6BnZf);
        w7Cnq5.dismissBottomSheet();
        if (w7Cnq5.getActivity() instanceof UpiPluginBankLAPActivity) {
            O0DWnU.eszJ2B0a("UPI_MAPPER", "Starting congratulation flow");
            FragmentActivity activity = w7Cnq5.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity");
            ((UpiPluginBankLAPActivity) activity).qLTwSRg();
        } else {
            Toast.makeText(w7Cnq5.requireContext(), checkIfFragmentAttached.getString(p363lp.GU39Hcg.upi_some_went_wrong), 0).show();
        }
        return Unit.INSTANCE;
    }

    public static final Unit rVUZ0kT(final W7Cnq5 w7Cnq5, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        if (w7Cnq5.getActivity() instanceof UpiPluginBankLAPActivity) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.k5jtefQd(this.njNibPNp);
                }
            }, 100L);
        }
        return Unit.INSTANCE;
    }

    public static final Unit xdu68(W7Cnq5 w7Cnq5, String str, Context checkIfFragmentAttached) {
        Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
        p053bk.MY3jR mY3jRD3penA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().d3penA();
        if (mY3jRD3penA != null) {
            mY3jRD3penA.eszJ2B0a();
        }
        Qq2TyU2J.aXYSYCVY(w7Cnq5.getContext(), "upi_onb_v1", "list_account_response_failure", str, "", "", "/upi_onb_device_binding_process", "TPAP_UPI");
        if (UpiGTMLoader.pv6OM().ziEMq() && w7Cnq5.sendBankLinkingStatusPulse) {
            w7Cnq5.sxFvHXY(str == null ? "" : str);
        }
        if (w7Cnq5.getActivity() instanceof UpiPluginBankLAPActivity) {
            String string = checkIfFragmentAttached.getString(p363lp.GU39Hcg.upi_unable_to_get_bank_accounts);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (Intrinsics.areEqual("1006", str)) {
                net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.d3penA();
            }
            w7Cnq5.dismissBottomSheet();
            FragmentActivity activity = w7Cnq5.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity");
            UpiPluginBankLAPActivity.c7YX1WU9((UpiPluginBankLAPActivity) activity, w7Cnq5.mSelectedBank, string, str, false, false, 24, null);
        } else {
            Toast.makeText(w7Cnq5.requireContext(), checkIfFragmentAttached.getString(p363lp.GU39Hcg.upi_unable_to_get_bank_accounts), 0).show();
        }
        return Unit.INSTANCE;
    }

    @Override // p568sj.AAnYcst
    public void adXMZ(String respCode, String accountProvider, String autoBankLinkingIfsc, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.autoBankLinking = true;
        if (getActivity() instanceof UpiPluginBankLAPActivity) {
            p053bk.MY3jR mY3jRD3penA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().d3penA();
            if (mY3jRD3penA != null) {
                mY3jRD3penA.eszJ2B0a();
            }
            dismissBottomSheet();
            if (UpiGTMLoader.pv6OM().ziEMq() && this.sendBankLinkingStatusPulse) {
                sxFvHXY(respCode == null ? "" : respCode);
            }
            String string = getString(p363lp.GU39Hcg.upi_bank_auto_linking_title, accountProvider);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity");
            UpiPluginBankLAPActivity.c7YX1WU9((UpiPluginBankLAPActivity) activity, this.mSelectedBank, string, respCode, this.autoBankLinking, false, 16, null);
        }
    }

    public final void awwDYus(net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails) {
        String strSubstring;
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider;
        String str;
        int i10 = 0;
        String str2 = "";
        if (userUpiDetails == null || (accountProvider = userUpiDetails.getAccountProvider()) == null || (str = accountProvider.ifsc) == null) {
            strSubstring = "";
        } else {
            strSubstring = str.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        if (userUpiDetails != null && userUpiDetails.getBankAccountList() != null) {
            int size = userUpiDetails.getBankAccountList().size();
            if (size > 0) {
                UpiBankPspDetail pspLinkedAccount = userUpiDetails.getBankAccountList().get(0).getPspLinkedAccount();
                str2 = (pspLinkedAccount == null || !pspLinkedAccount.isMpinSet()) ? "no" : "yes";
            }
            i10 = size;
        }
        Qq2TyU2J.aXYSYCVY(getContext(), "upi_onb_v1", "list_account_response_success", "ifsc_" + ((Object) strSubstring) + ";accounts_" + i10, "mbeba_" + str2, "", "/upi_onb_device_binding_process", "paytm");
    }

    public final void bPMWP() {
        yhZm6(new Function1() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.rVUZ0kT(this.njNibPNp, (Context) obj);
            }
        });
    }

    @Override // p568sj.AAnYcst
    public void e0iijGfH(String respCode, String accountProvider, String autoBankLinkingIfsc, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.autoBankLinking = false;
        if (getActivity() instanceof UpiPluginBankLAPActivity) {
            p053bk.MY3jR mY3jRD3penA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().d3penA();
            if (mY3jRD3penA != null) {
                mY3jRD3penA.eszJ2B0a();
            }
            dismissBottomSheet();
            if (UpiGTMLoader.pv6OM().ziEMq() && this.sendBankLinkingStatusPulse) {
                sxFvHXY(respCode == null ? "" : respCode);
            }
            String string = getString(p363lp.GU39Hcg.upi_bank_auto_linking_title, accountProvider);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity");
            UpiPluginBankLAPActivity.c7YX1WU9((UpiPluginBankLAPActivity) activity, this.mSelectedBank, string, respCode, false, false, 24, null);
        }
    }

    public final void eKMa02P(String iconUrl) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            p394mp.RFQ3AA8 rfq3aa8 = this.mViewBinding;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
                rfq3aa8 = null;
            }
            ImageView ivBankIcon = rfq3aa8.gmzPK.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(ivBankIcon, "ivBankIcon");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(activity).bJd1xA("TPAP_UPI", "/upi_onb_device_binding_process"), iconUrl, null, 2, null);
            int i10 = p363lp.LNd998w.ic_mt_default_bank;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), ivBankIcon, null, 2, null);
        }
    }

    public final void eYV4OT(net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails) {
        String str;
        String str2;
        List<UpiSinglePspBankAccount> bankAccountList;
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        UpiBankPspDetail pspLinkedAccount;
        if (UpiGTMLoader.pv6OM().ziEMq() && this.sendBankLinkingStatusPulse) {
            List<UpiSinglePspBankAccount> bankAccountList2 = userUpiDetails != null ? userUpiDetails.getBankAccountList() : null;
            boolean zIsMpinSet = (bankAccountList2 == null || bankAccountList2.isEmpty() || userUpiDetails == null || (bankAccountList = userUpiDetails.getBankAccountList()) == null || (upiSinglePspBankAccount = bankAccountList.get(0)) == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null) ? false : pspLinkedAccount.isMpinSet();
            this.sendBankLinkingStatusPulse = false;
            Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
            String str3 = mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no";
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.mSelectedBank;
            if (c1889MY3jR == null) {
                str = "";
            } else if (c1889MY3jR.isFromSMSIfscMatched) {
                str = "bank_type_selected_popular_from_sms";
            } else if (c1889MY3jR.isTopBank) {
                str = "bank_type_selected_popular_from_static_list";
            } else {
                str = ((Boolean) Dk.AAnYcst.eszJ2B0a.eLbhX59K().getValue()).booleanValue() ? "bank_type_selected_others_via_search" : "bank_type_selected_others_via_scroll";
            }
            String str4 = zIsMpinSet ? "mpin_set_yes" : "mpin_set_no";
            ArrayList arrayList = new ArrayList();
            arrayList.add(mY3jR.zPJpxWz());
            arrayList.add(str3);
            arrayList.add(str);
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.mSelectedBank;
            if (c1889MY3jR2 == null || (str2 = c1889MY3jR2.accountProvider) == null) {
                str2 = "";
            }
            arrayList.add(str2);
            arrayList.add("bank_linking_status_success");
            arrayList.add("");
            arrayList.add(str4);
            Qq2TyU2J.ivfTYNl(getContext(), "upi_bank_linking_new", "bank_linking_status", arrayList, "", "", "TPAP_UPI");
        }
    }

    @Override // p568sj.AAnYcst
    public void gTWZq6s() {
        FragmentActivity activity = getActivity();
        PaytmActivity paytmActivity = activity instanceof PaytmActivity ? (PaytmActivity) activity : null;
        if (paytmActivity != null) {
            Zj.LNd998w.zDWsfFRp(paytmActivity, new AAnYcst(), false, true, this.flowName, this.screenName, "bankLAP", "bankLAP", this.pspToDeb, null, null, 1536, null);
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return p363lp.HicDZW.RoundBottomSheetDialogTheme;
    }

    @Override // p568sj.AAnYcst
    public void jU0WYe(String bankName, String mob, String iconUrl) {
        if (iconUrl != null) {
            eKMa02P(iconUrl);
        }
        if (getActivity() != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (bankName == null) {
                bankName = "";
            }
            net.one97.paytm.pluginupi.common.utils.Gyx10a.htsFy(fragmentActivityRequireActivity, bankName);
        }
    }

    @Override // p568sj.AAnYcst
    public void jbLylZb7(final String bankName, final String mob, final String responseCode) {
        yhZm6(new Function1() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.cHqesYC(this.njNibPNp, responseCode, bankName, mob, (Context) obj);
            }
        });
    }

    @Override // p568sj.AAnYcst
    public void kTQyJgB(final net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails) {
        yhZm6(new Function1() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.nZA6mbkU(this.njNibPNp, userUpiDetails, (Context) obj);
            }
        });
    }

    public final void kizXFy() {
        if (getArguments() == null) {
            this.screenName = "bank_linking_error_screen";
            this.flowName = "bank_linking_via_lap";
            return;
        }
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        this.screenName = upiUtilsKT.oqgjooY(getArguments(), "extra_screenName", "bank_linking_error_screen");
        String strOqgjooY = upiUtilsKT.oqgjooY(getArguments(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "bank_linking_via_lap");
        this.flowName = strOqgjooY;
        O0DWnU.eszJ2B0a("UPI_Deb", "BankVpaBottomSheetFragment#[screenName= " + this.screenName + ", flowName=" + strOqgjooY + " ]");
    }

    @Override // p568sj.AAnYcst
    public String lxTJQA() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String strLxTJQA = activity instanceof UpiPluginBankLAPActivity ? ((UpiPluginBankLAPActivity) activity).lxTJQA() : "NA";
            if (strLxTJQA != null) {
                return strLxTJQA;
            }
        }
        return "NA";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 400 && resultCode == -1) {
            net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR mY3jR = this.viewmodel;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E();
                return;
            }
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        String string2;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.mSelectedBank = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) (arguments != null ? arguments.getSerializable("account_provider") : null);
        Bundle arguments2 = getArguments();
        this.mVpa = arguments2 != null ? arguments2.getString("vpa") : null;
        Bundle arguments3 = getArguments();
        String str = "";
        if (arguments3 == null || (string = arguments3.getString("upi_plugin_extra_preferred_psp")) == null) {
            string = "";
        }
        this.preferredPsp = string;
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string2 = arguments4.getString("upi_plugin_extra_psp_to_deb")) != null) {
            str = string2;
        }
        this.pspToDeb = str;
        Bundle arguments5 = getArguments();
        this.isUserRestrictedForOB = arguments5 != null ? arguments5.getBoolean("upi_plugin_extra_is_User_Restricted_For_OB") : false;
        Bundle arguments6 = getArguments();
        this.sendBankLinkingStatusPulse = arguments6 != null ? arguments6.getBoolean("sendBankLinkingStatusPulse") : false;
        if (getActivity() != null) {
            p326kj.MY3jR.C1497MY3jR c1497MY3jR = p326kj.MY3jR.eLbhX59K;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            p326kj.MY3jR mY3jREszJ2B0a = c1497MY3jR.eszJ2B0a(contextRequireContext);
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(mY3jR, contextRequireContext2, null, 2, null);
            p420nk.MY3jR.C2134MY3jR c2134MY3jR = p420nk.MY3jR.eLbhX59K;
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            p420nk.MY3jR mY3jREszJ2B0a2 = c2134MY3jR.eszJ2B0a(contextRequireContext3);
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.mSelectedBank;
            String str2 = this.mVpa;
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.viewmodel = new net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR(mY3jREszJ2B0a, n1vNRFSdELbhX59K, mY3jREszJ2B0a2, this, c1889MY3jR, str2, gyx10a.eImdmIyv(fragmentActivityRequireActivity), Rj.AAnYcst.ADD_BANK);
        }
        net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR mY3jR2 = this.viewmodel;
        if (mY3jR2 != null) {
            mY3jR2.ydGaB1bU(this.preferredPsp);
        }
        kizXFy();
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v2_onb", "screen_open", "", "", "", "/half_screen_bank_linking_single", "TPAP_UPI");
        try {
            p688wj.O5Z56VT6 o5z56vt6 = p688wj.O5Z56VT6.eszJ2B0a;
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
            p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ScreenRendered;
            p688wj.SFMiYa sFMiYa = p688wj.SFMiYa.BANK_LINKING;
            p688wj.O5Z56VT6.zDWsfFRp(o5z56vt6, contextRequireContext4, hicDZW, gU39Hcg, sFMiYa.getScreenName() + "#BankVpaBottomSheetFragment", p688wj.N1vNRFSd.SUCCESS, new p688wj.U080F(sFMiYa, "BankVpaBottomSheetFragment"), null, 64, null);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(p363lp.XbU7b.bottom_sheet_upi_plugin_single_bank_linking, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        p394mp.RFQ3AA8 rfq3aa8EszJ2B0a = p394mp.RFQ3AA8.eszJ2B0a(view);
        this.mViewBinding = rfq3aa8EszJ2B0a;
        if (!this.isUserRestrictedForOB) {
            if (rfq3aa8EszJ2B0a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
                rfq3aa8EszJ2B0a = null;
            }
            AppCompatTextView appCompatTextView = rfq3aa8EszJ2B0a.vo5p9AUA;
            int i10 = p363lp.GU39Hcg.verifying_uour_bank_account;
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.mSelectedBank;
            appCompatTextView.setText(getString(i10, c1889MY3jR != null ? c1889MY3jR.accountProvider : null));
            net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR mY3jR = this.viewmodel;
            if (mY3jR != null) {
                mY3jR.start();
                return;
            }
            return;
        }
        if (rfq3aa8EszJ2B0a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewBinding");
            rfq3aa8EszJ2B0a = null;
        }
        AppCompatTextView appCompatTextView2 = rfq3aa8EszJ2B0a.vo5p9AUA;
        int i11 = p363lp.GU39Hcg.verifying_uour_bank_account;
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.mSelectedBank;
        appCompatTextView2.setText(getString(i11, c1889MY3jR2 != null ? c1889MY3jR2.accountProvider : null));
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR3 = this.mSelectedBank;
        String str = c1889MY3jR3 != null ? c1889MY3jR3.accountProvider : null;
        net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        String strEImdmIyv = gyx10a.eImdmIyv(fragmentActivityRequireActivity);
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR4 = this.mSelectedBank;
        jU0WYe(str, strEImdmIyv, c1889MY3jR4 != null ? c1889MY3jR4.bankLogoUrl : null);
        bPMWP();
    }

    @Override // p568sj.AAnYcst
    public void ovlLw(String bankName) {
        if (isAdded()) {
            dismissBottomSheet();
            if (getActivity() == null || !(getActivity() instanceof UpiPluginBankLAPActivity)) {
                return;
            }
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.aXYSYCVY(false, true);
            String string = getString(p363lp.GU39Hcg.bank_acc_already_linked, bankName);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Toast.makeText(getContext(), string, 0).show();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    @Override // p568sj.AAnYcst
    public void qIFPdAS(String response, String message, net.one97.paytm.pluginupi.common.model.ItX6BnZf finalUpiDetails, String mAccountProviderName) {
        String string;
        O0DWnU.eszJ2B0a("UPI_LAP", "BankVPABottomSheet.onAddBankAccountError -> response = " + response + ", responseMsg = " + message);
        p053bk.MY3jR mY3jRD3penA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().d3penA();
        if (mY3jRD3penA != null) {
            mY3jRD3penA.eszJ2B0a();
        }
        if (getActivity() == null || !isAdded()) {
            return;
        }
        Qq2TyU2J.aXYSYCVY(getContext(), "upi_onb_v1", "add_account_response_failure", response, "", "", "/upi_onb_device_binding_process", "TPAP_UPI");
        Qq2TyU2J.eszJ2B0a(getActivity(), "paytm_money_transfer", Ac.RFQ3AA8.MONEY_TRANSFER_EVENT_ACTION_ADD_NEW_CLICKED, SDKConstants.FALSE, "", "", "TPAP_UPI");
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "bank_account_linked_failure", "", response, "", "/add_new_bank_account_list", "TPAP_UPI");
        if (UpiGTMLoader.pv6OM().ziEMq() && this.sendBankLinkingStatusPulse) {
            sxFvHXY(response == null ? "" : response);
        }
        if (!Intrinsics.areEqual("96", response) || finalUpiDetails == null) {
            string = getString(p363lp.GU39Hcg.upi_unable_to_add_bank);
            Intrinsics.checkNotNull(string);
        } else {
            UpiSinglePspBankAccount selectedBankAccount = finalUpiDetails.getSelectedBankAccount();
            if (selectedBankAccount != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = getString(p363lp.GU39Hcg.upi_bank_account_already_linked);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
                String maskedAccountNumber = selectedBankAccount.getMaskedAccountNumber();
                string = String.format(string2, Arrays.copyOf(new Object[]{mAccountProviderName, gyx10a.rrOpSI(maskedAccountNumber != null ? maskedAccountNumber : "")}, 2));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                string = getString(p363lp.GU39Hcg.upi_bank_account_already_linked_new);
                Intrinsics.checkNotNull(string);
            }
        }
        String str = string;
        if (!(getActivity() instanceof UpiPluginBankLAPActivity)) {
            Toast.makeText(requireContext(), getString(p363lp.GU39Hcg.upi_unable_to_add_bank), 0).show();
            return;
        }
        dismissBottomSheet();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity");
        UpiPluginBankLAPActivity.c7YX1WU9((UpiPluginBankLAPActivity) activity, this.mSelectedBank, str, response, false, false, 24, null);
    }

    @Override // p568sj.AAnYcst
    public void roOlr(final String responseCode, String responseMsg) {
        O0DWnU.eszJ2B0a("UPI_LAP", "BankVPABottomSheet.setFetchingBankAccountError -> responseCode = " + responseCode + ", responseMsg = " + responseMsg);
        yhZm6(new Function1() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.xdu68(this.njNibPNp, responseCode, (Context) obj);
            }
        });
    }

    @Override // p568sj.AAnYcst
    public void s7zrvy2V(final net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails) {
        O0DWnU.eszJ2B0a("UPI_MAPPER", "BankVpaBottomSheetFrag.finishBankAddSuccess");
        yhZm6(new Function1() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.ncaY0ovd(this.njNibPNp, userUpiDetails, (Context) obj);
            }
        });
    }

    public final void sxFvHXY(String errorCode) {
        String str;
        String str2;
        this.sendBankLinkingStatusPulse = false;
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        String str3 = mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no";
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.mSelectedBank;
        if (c1889MY3jR == null) {
            str = "";
        } else if (c1889MY3jR.isFromSMSIfscMatched) {
            str = "bank_type_selected_popular_from_sms";
        } else if (c1889MY3jR.isTopBank) {
            str = "bank_type_selected_popular_from_static_list";
        } else {
            str = ((Boolean) Dk.AAnYcst.eszJ2B0a.eLbhX59K().getValue()).booleanValue() ? "bank_type_selected_others_via_search" : "bank_type_selected_others_via_scroll";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(mY3jR.zPJpxWz());
        arrayList.add(str3);
        arrayList.add(str);
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.mSelectedBank;
        if (c1889MY3jR2 == null || (str2 = c1889MY3jR2.accountProvider) == null) {
            str2 = "";
        }
        arrayList.add(str2);
        arrayList.add("bank_linking_status_failed");
        arrayList.add(errorCode);
        arrayList.add("");
        Qq2TyU2J.ivfTYNl(getContext(), "upi_bank_linking_new", "bank_linking_status", arrayList, "", "", "TPAP_UPI");
    }

    public final void yhZm6(Function1 operation) {
        if (!isAdded() || getContext() == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        operation.invoke(contextRequireContext);
    }

    @Override // p568sj.AAnYcst
    public void nZssKt() {
    }

    @Override // p568sj.AAnYcst
    public void bxY7oY(String mAccountProviderName) {
    }

    @Override // p568sj.AAnYcst
    public void kEFka3(p358lk.MY3jR commonMapperData) {
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: y2LsG, reason: merged with bridge method [inline-methods] */
    public void setPresenter(p568sj.MY3jR bankLinkingViewModel) {
    }

    @Override // p568sj.AAnYcst
    public void bJqVw(String respCode, String respMessage) {
    }

    @Override // p568sj.AAnYcst
    public void i79wcYC(String bankName, String mob) {
    }

    @Override // p568sj.AAnYcst
    public void lyNDS(String resCode, String resMsg) {
    }
}
