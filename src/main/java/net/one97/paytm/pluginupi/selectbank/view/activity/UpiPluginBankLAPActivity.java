package net.one97.paytm.pluginupi.selectbank.view.activity;

import Hj.NUIvmoc;
import Uc.AAnYcst;
import Xj.RFQ3AA8;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.UpiPluginNoBankAccountFoundActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.W7Cnq5;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.selectbank.data.models.MY3jR;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.pluginupi.selectbank.view.fragment.JQAVH;
import net.one97.paytm.pluginupi.selectbank.view.fragment.LksRT6;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Use LAP Deeplink & eventflux mechanism to listen result")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J)\u0010'\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\u0003J?\u0010-\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010*\u001a\u0004\u0018\u00010\u00132\b\u0010+\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010,\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\u0003R\u0018\u00101\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00100R\"\u00106\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00102\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00102R\u0016\u0010<\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00102R\u0018\u0010?\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010>R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00108R\u0016\u0010B\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00102R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00102R\u0016\u0010E\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00108¨\u0006H"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/view/activity/UpiPluginBankLAPActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "ldrPnFf5", "", "fromOthersClick", "vo5p9AUA", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "finish", "", "lxTJQA", "()Ljava/lang/String;", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "accountProvider", "isUserRestrictedForOB", "njNibPNp", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;Z)V", "preferredPsp", "pspToDeb", "xINpNt2d", "(Ljava/lang/String;Ljava/lang/String;)V", "sendPulse", "fdmP9GD", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;ZZ)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "qLTwSRg", "errorMessage", "errorCode", "autoLinking", "nhkrxQ", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;Ljava/lang/String;Ljava/lang/String;ZZ)V", "onBackPressed", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "selectedAccountProvider", "Ljava/lang/String;", "getPrimaryVpa", "setPrimaryVpa", "(Ljava/lang/String;)V", "primaryVpa", "gmzPK", "Z", "initiateCompleteFlow", "zYD7SXW6", "deeplinkSourceParams", "flowName", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/W7Cnq5;", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/W7Cnq5;", "singleBankLinkingBottomSheetFragment", "vskcqLTQ", "pz7TsV", "preferredPSP", "dNE3s", "i2VlO", "isBankTransferFlow", "zigsCJW", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginBankLAPActivity extends PaytmActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public W7Cnq5 singleBankLinkingBottomSheetFragment;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isBankTransferFlow;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MY3jR.C1889MY3jR selectedAccountProvider;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isUserRestrictedForOB;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ca3iT = 8;
    public static int bBHqyf = 1124;
    public static int xnFvJEz = 1130;
    public static int cOkM2 = 1132;
    public static final int sRtu3PUY = 1002;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String primaryVpa = "";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean initiateCompleteFlow = true;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String deeplinkSourceParams = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String flowName = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String preferredPSP = "";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String pspToDeb = "";

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void ivfTYNl(Companion companion, Activity activity, int i10, Intent intent, String str, String str2, String str3, boolean z10, String str4, boolean z11, boolean z12, boolean z13, String str5, int i11, Object obj) {
            companion.aXYSYCVY(activity, i10, (i11 & 4) != 0 ? null : intent, (i11 & 8) != 0 ? "NA" : str, (i11 & 16) != 0 ? "" : str2, (i11 & 32) != 0 ? "" : str3, (i11 & 64) != 0 ? false : z10, (i11 & 128) != 0 ? "" : str4, (i11 & 256) != 0 ? false : z11, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z12, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z13, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "" : str5);
        }

        public static /* synthetic */ void osx7Pl0E(Companion companion, Fragment fragment, int i10, String str, String str2, String str3, boolean z10, String str4, boolean z11, boolean z12, boolean z13, String str5, int i11, Object obj) {
            companion.zDWsfFRp(fragment, i10, (i11 & 4) != 0 ? "NA" : str, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? false : z10, (i11 & 64) != 0 ? "" : str4, (i11 & 128) != 0 ? false : z11, (i11 & 256) != 0 ? false : z12, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? true : z13, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str5);
        }

        public final void aXYSYCVY(Activity context, int i10, Intent intent, String source, String pageTitle, String pageSubtitle, boolean z10, String primaryVpa, boolean z11, boolean z12, boolean z13, String flowName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
            Intrinsics.checkNotNullParameter(pageSubtitle, "pageSubtitle");
            Intrinsics.checkNotNullParameter(primaryVpa, "primaryVpa");
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            if (intent == null) {
                intent = new Intent(context, (Class<?>) UpiPluginBankLAPActivity.class);
                intent.setFlags(537001984);
            }
            if (!intent.hasExtra("extra_screenName")) {
                intent.putExtra("extra_screenName", source);
            }
            if (!intent.hasExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY)) {
                intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, flowName);
            }
            intent.putExtra("upi_bank_linking_source", source);
            intent.putExtra("lapPageTitle", pageTitle);
            intent.putExtra("lapPageSubTitle", pageSubtitle);
            intent.putExtra("initiateCompleteFlow", z10);
            intent.putExtra("lapPrimaryVPA", primaryVpa);
            intent.putExtra("IS_SLIDER_LAP", z11);
            intent.putExtra("LAP_ENABLE_IFSC_SEARCH", z12);
            intent.putExtra("LAP_SHOW_BANK_SECTION_HEADERS", z13);
            intent.setClass(context, UpiPluginBankLAPActivity.class);
            context.startActivityForResult(intent, i10);
        }

        public final void dUI84(Fragment fragment, int i10, boolean z10, boolean z11, String source, String pageTitle, String pageSubtitle, boolean z12, String primaryVpa, boolean z13, boolean z14, boolean z15, boolean z16, String flowName) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
            Intrinsics.checkNotNullParameter(pageSubtitle, "pageSubtitle");
            Intrinsics.checkNotNullParameter(primaryVpa, "primaryVpa");
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intent intent = new Intent(fragment.getActivity(), (Class<?>) UpiPluginBankLAPActivity.class);
            intent.putExtra("extra_screenName", source);
            intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, flowName);
            intent.putExtra("showIfscCodeCta", z10);
            intent.putExtra("lapPageTitle", pageTitle);
            intent.putExtra("lapPageSubTitle", pageSubtitle);
            intent.putExtra("initiateCompleteFlow", z12);
            intent.putExtra("lapPrimaryVPA", primaryVpa);
            intent.putExtra("is_bank_transfer_flow", z11);
            if (UpiGTMLoader.pv6OM().rJZoEBN() && z13) {
                intent.putExtra(SFMiYa.EXTRA_UPI_SHOW_DO_IT_LATER, true);
            }
            intent.putExtra("IS_SLIDER_LAP", z14);
            intent.putExtra("LAP_ENABLE_IFSC_SEARCH", z15);
            intent.putExtra("LAP_SHOW_BANK_SECTION_HEADERS", z16);
            fragment.startActivityForResult(intent, i10);
        }

        public final void eLbhX59K(Fragment fragment, int i10) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            osx7Pl0E(this, fragment, i10, null, null, null, false, null, false, false, false, null, 2044, null);
        }

        public final void eszJ2B0a(Activity context, int i10) {
            Intrinsics.checkNotNullParameter(context, "context");
            ivfTYNl(this, context, i10, null, null, null, null, false, null, false, false, false, null, 4092, null);
        }

        public final void zDWsfFRp(Fragment fragment, int i10, String source, String pageTitle, String pageSubtitle, boolean z10, String primaryVpa, boolean z11, boolean z12, boolean z13, String flowName) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
            Intrinsics.checkNotNullParameter(pageSubtitle, "pageSubtitle");
            Intrinsics.checkNotNullParameter(primaryVpa, "primaryVpa");
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intent intent = new Intent(fragment.getActivity(), (Class<?>) UpiPluginBankLAPActivity.class);
            intent.putExtra("extra_screenName", source);
            intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, flowName);
            intent.putExtra("lapPageTitle", pageTitle);
            intent.putExtra("lapPageSubTitle", pageSubtitle);
            intent.putExtra("initiateCompleteFlow", z10);
            intent.putExtra("lapPrimaryVPA", primaryVpa);
            intent.putExtra("IS_SLIDER_LAP", z11);
            intent.putExtra("LAP_ENABLE_IFSC_SEARCH", z12);
            intent.putExtra("LAP_SHOW_BANK_SECTION_HEADERS", z13);
            fragment.startActivityForResult(intent, i10);
        }

        public Companion() {
        }
    }

    public static /* synthetic */ void c7YX1WU9(UpiPluginBankLAPActivity upiPluginBankLAPActivity, MY3jR.C1889MY3jR c1889MY3jR, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        upiPluginBankLAPActivity.nhkrxQ(c1889MY3jR, str, str2, z10, z11);
    }

    public static /* synthetic */ void gmzPK(UpiPluginBankLAPActivity upiPluginBankLAPActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        upiPluginBankLAPActivity.vo5p9AUA(z10);
    }

    public static /* synthetic */ void i2VlO(UpiPluginBankLAPActivity upiPluginBankLAPActivity, MY3jR.C1889MY3jR c1889MY3jR, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        upiPluginBankLAPActivity.fdmP9GD(c1889MY3jR, z10, z11);
    }

    private final void ldrPnFf5() {
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        this.deeplinkSourceParams = upiUtilsKT.htsFy(getIntent(), "extra_screenName", "bank_linking");
        String strHtsFy = upiUtilsKT.htsFy(getIntent(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "add_bank");
        this.flowName = strHtsFy;
        O0DWnU.eszJ2B0a("UPI_Deb", "UpiPluginBankLAPActivity#[screenName= " + this.deeplinkSourceParams + ", flowName=" + strHtsFy + " ]");
    }

    public static final void nimiGA(UpiPluginBankLAPActivity upiPluginBankLAPActivity) {
        super.finish();
    }

    public static final void sRtu3PUY(Activity activity, int i10) {
        INSTANCE.eszJ2B0a(activity, i10);
    }

    public static final void xnFvJEz(Fragment fragment) {
        ((W7Cnq5) fragment).dismissAllowingStateLoss();
    }

    public static final void ytgMq(Fragment fragment, int i10) {
        INSTANCE.eLbhX59K(fragment, i10);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(newBase);
        }
        RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        ContextWrapper contextWrapperIvfTYNl = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.ivfTYNl(newBase) : null;
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else if (mY3jR.osx7Pl0E() != null) {
            super.attachBaseContext(newBase);
        }
    }

    public final void fdmP9GD(MY3jR.C1889MY3jR accountProvider, boolean sendPulse, boolean isUserRestrictedForOB) {
        W7Cnq5 w7Cnq5;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.isUserRestrictedForOB = isUserRestrictedForOB;
        final Fragment fragmentIQPti = getSupportFragmentManager().iQPti(W7Cnq5.ca3iT.eszJ2B0a());
        if (fragmentIQPti != null && (w7Cnq5 = this.singleBankLinkingBottomSheetFragment) != null && w7Cnq5.isAdded()) {
            O0DWnU.eszJ2B0a("UPI", "BankVpaBottomSheetFragment:: dialog exist, dismiss it.");
            if (fragmentIQPti instanceof W7Cnq5) {
                try {
                    runOnUiThread(new Runnable() { // from class: Fk.AAnYcst
                        @Override // java.lang.Runnable
                        public final void run() {
                            UpiPluginBankLAPActivity.xnFvJEz(fragmentIQPti);
                        }
                    });
                } catch (Exception e10) {
                    O0DWnU.aXYSYCVY("UPI", "Exception is " + e10.getMessage());
                }
                this.singleBankLinkingBottomSheetFragment = null;
            }
        }
        if (this.singleBankLinkingBottomSheetFragment == null) {
            this.singleBankLinkingBottomSheetFragment = new W7Cnq5();
        }
        O0DWnU.eszJ2B0a("UPI", "BankVpaBottomSheetFragment:: Load dialog");
        try {
            W7Cnq5 w7Cnq6 = this.singleBankLinkingBottomSheetFragment;
            if (w7Cnq6 != null) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("account_provider", accountProvider);
                bundle.putSerializable("vpa", getIntent().getStringExtra("vpa"));
                bundle.putInt("source", getIntent().getIntExtra("source", -1));
                bundle.putBoolean("sendBankLinkingStatusPulse", sendPulse);
                bundle.putString("extra_screenName", this.deeplinkSourceParams);
                bundle.putString(SDKConstants.UPI_SCREEN_NAME_PG_KEY, this.flowName);
                bundle.putString("upi_plugin_extra_preferred_psp", this.preferredPSP);
                bundle.putString("upi_plugin_extra_psp_to_deb", this.pspToDeb);
                bundle.putBoolean("upi_plugin_extra_is_User_Restricted_For_OB", isUserRestrictedForOB);
                w7Cnq6.setArguments(bundle);
                w7Cnq6.setCancelable(false);
                w7Cnq6.show(getSupportFragmentManager().rtsRj(), W7Cnq5.ca3iT.eszJ2B0a());
                getSupportFragmentManager().qCP0O();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void finish() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: Fk.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                UpiPluginBankLAPActivity.nimiGA(this.njNibPNp);
            }
        }, 350L);
    }

    public final String lxTJQA() {
        String str = this.deeplinkSourceParams;
        return str.length() == 0 ? "NA" : str;
    }

    public final void nhkrxQ(MY3jR.C1889MY3jR accountProvider, String errorMessage, String errorCode, boolean autoLinking, boolean isUserRestrictedForOB) {
        this.flowName = "bank_linking_via_error_screen";
        Intent intent = new Intent(this, (Class<?>) UpiPluginNoBankAccountFoundActivity.class);
        intent.putExtra("account_provider", accountProvider);
        intent.putExtra("source", getIntent().getIntExtra("source", -1));
        intent.putExtra("EXTRA_ERROR_MESSAGE", errorMessage);
        intent.putExtra("upi_plugin_extra_is_User_Restricted_For_OB", isUserRestrictedForOB);
        intent.putExtra("EXTRA_ERROR_CODE", errorCode);
        if (autoLinking) {
            intent.putExtra("AUTO_BANK_LINKING", autoLinking);
        }
        startActivityForResult(intent, 1110);
    }

    public final void njNibPNp(MY3jR.C1889MY3jR accountProvider, boolean isUserRestrictedForOB) {
        Intrinsics.checkNotNullParameter(accountProvider, "accountProvider");
        this.isUserRestrictedForOB = isUserRestrictedForOB;
        SingleBankLinkingActivity.INSTANCE.zDWsfFRp(this, accountProvider, this.primaryVpa, cOkM2, Boolean.valueOf(this.initiateCompleteFlow), this.deeplinkSourceParams, this.flowName, this.preferredPSP, isUserRestrictedForOB, this.pspToDeb);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1110) {
            if (resultCode == 1111) {
                vo5p9AUA(true);
                return;
            }
            if (resultCode == 1112) {
                Intrinsics.checkNotNull(data);
                i2VlO(this, (MY3jR.C1889MY3jR) data.getSerializableExtra("account_provider"), false, this.isUserRestrictedForOB, 2, null);
                return;
            } else {
                if (resultCode != 1113) {
                    return;
                }
                setResult(1113);
                finish();
                return;
            }
        }
        if (requestCode == bBHqyf) {
            if (resultCode == -1) {
                qLTwSRg();
                return;
            } else {
                finish();
                return;
            }
        }
        if (requestCode == xnFvJEz) {
            if (resultCode != -1 || this.selectedAccountProvider == null) {
                finish();
                return;
            } else {
                Dk.MY3jR.eszJ2B0a.mTWLV(true);
                i2VlO(this, this.selectedAccountProvider, false, false, 6, null);
                return;
            }
        }
        if (requestCode != cOkM2) {
            if (requestCode == sRtu3PUY && resultCode == -1) {
                qLTwSRg();
                return;
            }
            return;
        }
        if (resultCode == -1) {
            setResult(-1, getIntent());
            finish();
        } else {
            if (resultCode != 1111) {
                return;
            }
            vo5p9AUA(true);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().cNOKsX() > 0) {
            getSupportFragmentManager().fJF5ikJ();
        } else {
            super.onBackPressed();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String string;
        AAnYcst.zPJpxWz(this, LNd998w.e13FQ6().booleanValue() && !(NUIvmoc.RFQ3AA8.AUTH_UPI_ONBOARDING.getValue() == getIntent().getIntExtra("source", -1)), true);
        VVpVRy.hOK23P5(this);
        super.onCreate(savedInstanceState);
        Dk.AAnYcst.eszJ2B0a.osx7Pl0E("");
        if (getIntent() != null && getIntent().hasExtra("upi_bank_linking_source")) {
            Bundle extras = getIntent().getExtras();
            String str = "NA";
            if (extras != null && (string = extras.getString("upi_bank_linking_source", "NA")) != null) {
                str = string;
            }
            this.deeplinkSourceParams = str;
        }
        ldrPnFf5();
        Bundle extras2 = getIntent().getExtras();
        this.isBankTransferFlow = extras2 != null && extras2.getBoolean("is_bank_transfer_flow", false);
        gmzPK(this, false, 1, null);
    }

    public final void qLTwSRg() {
        Intent intent = new Intent();
        intent.putExtra("bankAdded", true);
        setResult(-1, intent);
        finish();
    }

    public final void vo5p9AUA(boolean fromOthersClick) {
        this.initiateCompleteFlow = getIntent().getBooleanExtra("initiateCompleteFlow", true);
        String stringExtra = getIntent().getStringExtra("lapPrimaryVPA");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.primaryVpa = stringExtra;
        if (fromOthersClick) {
            this.flowName = "bank_linking_via_error_screen";
            getIntent().putExtra("upi_bank_linking_source", "other_banks_CTA_on_error_screen");
        }
        if (getIntent() != null && getIntent().hasExtra("IS_SLIDER_LAP") && getIntent().getBooleanExtra("IS_SLIDER_LAP", false)) {
            JQAVH jqavh = new JQAVH();
            jqavh.setArguments(getIntent().getExtras());
            jqavh.showNow(getSupportFragmentManager(), JQAVH.class.getName());
        } else {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            LksRT6 lksRT6EszJ2B0a = LksRT6.INSTANCE.eszJ2B0a();
            lksRT6EszJ2B0a.setArguments(getIntent().getExtras());
            Unit unit = Unit.INSTANCE;
            uvR31TdRtsRj.oyaOvpOs(R.id.content, lksRT6EszJ2B0a).zPJpxWz();
        }
    }

    public final void xINpNt2d(String preferredPsp, String pspToDeb) {
        Intrinsics.checkNotNullParameter(preferredPsp, "preferredPsp");
        Intrinsics.checkNotNullParameter(pspToDeb, "pspToDeb");
        this.preferredPSP = preferredPsp;
        this.pspToDeb = pspToDeb;
    }
}
