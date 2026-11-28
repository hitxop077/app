package net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.Gyx10a;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.IMpOqqn;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.Jg4Z0Io9;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import p497q7.LNd998w;
import p688wj.GU39Hcg;
import p688wj.HicDZW;
import p688wj.O5Z56VT6;
import p688wj.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010\u0004J\r\u0010 \u001a\u00020\u001b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b$\u0010\u001eJ\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004R\u0018\u0010'\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(R\u0016\u00101\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u0016\u00103\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010(R\u0018\u00105\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010,R\u0018\u0010#\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010(¨\u00069"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/activity/SingleBankLinkingActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/Jg4Z0Io9$MY3jR;", "<init>", "()V", "", "ldrPnFf5", "gmzPK", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "accountProvider", "sRtu3PUY", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "", "mVpa", "vo5p9AUA", "(Ljava/lang/String;)V", "njNibPNp", "lxTJQA", "()Ljava/lang/String;", "nimiGA", "flowName", "ytgMq", "supclA", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "mAccountProvider", "Ljava/lang/String;", "ifsc", "", "zYD7SXW6", "Ljava/lang/Boolean;", "initiateCompleteFlow", "xINpNt2d", "deeplinkSourceParams", "fdmP9GD", "preferredPsp", "vskcqLTQ", "pspToDeb", "pz7TsV", "isUserRestrictedForOB", "dNE3s", "i2VlO", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SingleBankLinkingActivity extends PaytmActivity implements Jg4Z0Io9.MY3jR {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String flowName;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String ifsc;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR mAccountProvider;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Boolean isUserRestrictedForOB;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String mVpa;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String deeplinkSourceParams;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Boolean initiateCompleteFlow;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zigsCJW = 8;
    public static final int ca3iT = 1001;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String preferredPsp = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String pspToDeb = "";

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void q1ORKN(Companion companion, Fragment fragment, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, String str2, int i11, Object obj) {
            if ((i11 & 16) != 0) {
                str2 = "NA";
            }
            companion.oZ7qYn(fragment, c1889MY3jR, str, i10, str2);
        }

        public static /* synthetic */ void qLLw0g(Companion companion, Fragment fragment, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, Boolean bool, String str2, String str3, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                str2 = "NA";
            }
            companion.dUI84(fragment, c1889MY3jR, str, i10, bool, str2, (i11 & 64) != 0 ? "bank_linking_via_lap" : str3);
        }

        public static /* synthetic */ void rjljd6i(Companion companion, Activity activity, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, Boolean bool, String str2, String str3, String str4, boolean z10, String str5, int i11, Object obj) {
            companion.zDWsfFRp(activity, c1889MY3jR, str, i10, bool, (i11 & 32) != 0 ? "NA" : str2, (i11 & 64) != 0 ? "bank_linking_via_lap" : str3, (i11 & 128) != 0 ? "" : str4, (i11 & 256) != 0 ? false : z10, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str5);
        }

        public static /* synthetic */ void zPJpxWz(Companion companion, Activity activity, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, String str2, int i11, Object obj) {
            if ((i11 & 16) != 0) {
                str2 = "NA";
            }
            companion.ivfTYNl(activity, c1889MY3jR, str, i10, str2);
        }

        public final void aXYSYCVY(Context context, String str, String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) SingleBankLinkingActivity.class);
            intent.putExtra("ifsc_code", str);
            intent.putExtra("upi_plugin_extra_preferred_psp", str2);
            context.startActivity(intent);
        }

        public final void dUI84(Fragment fragment, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, Boolean bool, String str2, String str3) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intent intent = new Intent(fragment.getContext(), (Class<?>) SingleBankLinkingActivity.class);
            intent.putExtra("extra_screenName", str2);
            intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str3);
            intent.putExtra("account_provider", c1889MY3jR);
            intent.putExtra("vpa", str);
            intent.putExtra("upi_bank_linking_source", str2);
            intent.putExtra("initiateCompleteFlow", bool);
            fragment.startActivityForResult(intent, i10);
        }

        public final void eLbhX59K(Activity activity, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, Boolean bool, String str2, String str3) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            rjljd6i(this, activity, c1889MY3jR, str, i10, bool, str2, str3, null, false, null, 896, null);
        }

        public final int eszJ2B0a() {
            return SingleBankLinkingActivity.ca3iT;
        }

        public final void ivfTYNl(Activity activity, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, String str2) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            rjljd6i(this, activity, c1889MY3jR, str, i10, Boolean.FALSE, str2, null, null, false, null, 960, null);
        }

        public final void oZ7qYn(Fragment fragment, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, String str2) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            qLLw0g(this, fragment, c1889MY3jR, str, i10, Boolean.FALSE, str2, null, 64, null);
        }

        public final void osx7Pl0E(Fragment fragment, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            q1ORKN(this, fragment, c1889MY3jR, str, i10, null, 16, null);
        }

        public final void zDWsfFRp(Activity activity, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, Boolean bool, String str2, String str3, String preferredPsp, boolean z10, String pspToDeb) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(preferredPsp, "preferredPsp");
            Intrinsics.checkNotNullParameter(pspToDeb, "pspToDeb");
            Intent intent = new Intent(activity, (Class<?>) SingleBankLinkingActivity.class);
            intent.putExtra("extra_screenName", str2);
            intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str3);
            intent.putExtra("account_provider", c1889MY3jR);
            intent.putExtra("vpa", str);
            intent.putExtra("upi_bank_linking_source", str2);
            intent.putExtra("initiateCompleteFlow", bool);
            intent.putExtra("upi_plugin_extra_preferred_psp", preferredPsp);
            intent.putExtra("upi_plugin_extra_psp_to_deb", pspToDeb);
            intent.putExtra("upi_plugin_extra_is_User_Restricted_For_OB", z10);
            activity.startActivityForResult(intent, i10);
        }

        public Companion() {
        }
    }

    public static final void fdmP9GD(Activity activity, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, Boolean bool, String str2, String str3) {
        INSTANCE.eLbhX59K(activity, c1889MY3jR, str, i10, bool, str2, str3);
    }

    private final void gmzPK() {
        View viewFindViewById = findViewById(N1vNRFSd.toolbar);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) viewFindViewById;
        setSupportActionBar(toolbar);
        View viewFindViewById2 = toolbar.findViewById(N1vNRFSd.tv_toolbar_title);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        toolbar.findViewById(N1vNRFSd.iv_paytm_logo).setVisibility(0);
        ((TextView) viewFindViewById2).setText("");
        toolbar.findViewById(N1vNRFSd.iv_back_arrow).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SingleBankLinkingActivity.xINpNt2d(this.njNibPNp, view);
            }
        });
    }

    public static final void i2VlO(Fragment fragment, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10) {
        INSTANCE.osx7Pl0E(fragment, c1889MY3jR, str, i10);
    }

    private final void ldrPnFf5() {
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        this.deeplinkSourceParams = upiUtilsKT.htsFy(getIntent(), "extra_screenName", "bank_linking_error_screen");
        String strHtsFy = upiUtilsKT.htsFy(getIntent(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "bank_linking_via_lap");
        this.flowName = strHtsFy;
        O0DWnU.eszJ2B0a("UPI_Deb", "SingleBankLinkingActivity#[screenName= " + this.deeplinkSourceParams + ", flowName=" + strHtsFy + "]");
    }

    public static final void xINpNt2d(SingleBankLinkingActivity singleBankLinkingActivity, View view) {
        singleBankLinkingActivity.finish();
    }

    public static final void xnFvJEz(Fragment fragment, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, int i10, String str2) {
        INSTANCE.oZ7qYn(fragment, c1889MY3jR, str, i10, str2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        ContextWrapper contextWrapperIvfTYNl;
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(newBase);
        }
        if (mY3jR.osx7Pl0E() != null) {
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
            Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
            contextWrapperIvfTYNl = rfq3aa8Osx7Pl0E.ivfTYNl(newBase);
        } else {
            contextWrapperIvfTYNl = null;
        }
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    public final String lxTJQA() {
        String str = this.deeplinkSourceParams;
        return str == null ? "" : str;
    }

    public final String nimiGA() {
        String str = this.flowName;
        return str == null ? "bank_linking_via_lap" : str;
    }

    public final void njNibPNp() {
        View viewFindViewById = findViewById(N1vNRFSd.toolbar);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        ((Toolbar) viewFindViewById).setVisibility(8);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != ca3iT) {
            if (requestCode == 101) {
                if (resultCode != -1) {
                    finish();
                    return;
                } else {
                    if (data == null) {
                        return;
                    }
                    sRtu3PUY((net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) data.getSerializableExtra("account_provider"));
                    return;
                }
            }
            return;
        }
        if (resultCode != -1) {
            finish();
            return;
        }
        if (data == null) {
            return;
        }
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) data.getSerializableExtra("account_provider");
        Gyx10a gyx10a = (Gyx10a) getSupportFragmentManager().iQPti(Gyx10a.class.getSimpleName());
        if (gyx10a != null) {
            gyx10a.wfoNLtWI(c1889MY3jR);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Boolean boolE13FQ6 = LNd998w.e13FQ6();
        Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
        Uc.AAnYcst.zPJpxWz(this, boolE13FQ6.booleanValue(), true);
        VVpVRy.hOK23P5(this);
        super.onCreate(savedInstanceState);
        setContentView(XbU7b.activity_upi_plugin_container_toolbar);
        gmzPK();
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("ifsc_code");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.ifsc = stringExtra;
            this.mAccountProvider = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) getIntent().getSerializableExtra("account_provider");
            this.mVpa = getIntent().getStringExtra("vpa");
            this.initiateCompleteFlow = Boolean.valueOf(getIntent().getBooleanExtra("initiateCompleteFlow", false));
            String stringExtra2 = getIntent().getStringExtra("upi_plugin_extra_preferred_psp");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.preferredPsp = stringExtra2;
            String stringExtra3 = getIntent().getStringExtra("upi_plugin_extra_psp_to_deb");
            this.pspToDeb = stringExtra3 != null ? stringExtra3 : "";
            this.isUserRestrictedForOB = Boolean.valueOf(getIntent().getBooleanExtra("upi_plugin_extra_is_User_Restricted_For_OB", false));
            this.deeplinkSourceParams = getIntent().getStringExtra("upi_bank_linking_source");
        }
        ldrPnFf5();
        String str = this.ifsc;
        if (str == null || str == null || str.length() <= 0) {
            if (((Gyx10a) getSupportFragmentManager().iQPti(Gyx10a.class.getSimpleName())) == null) {
                net.one97.paytm.pluginupi.common.utils.Gyx10a.zDWsfFRp(getSupportFragmentManager(), Gyx10a.INSTANCE.eszJ2B0a(this.mAccountProvider, this.mVpa, Rj.AAnYcst.ADD_BANK, this.initiateCompleteFlow, this.preferredPsp, this.isUserRestrictedForOB, this.pspToDeb), N1vNRFSd.fragment_container);
            }
        } else if (((IMpOqqn) getSupportFragmentManager().iQPti(IMpOqqn.class.getSimpleName())) == null) {
            IMpOqqn.Companion mY3jR = IMpOqqn.INSTANCE;
            String str2 = this.ifsc;
            Intrinsics.checkNotNull(str2);
            net.one97.paytm.pluginupi.common.utils.Gyx10a.zDWsfFRp(getSupportFragmentManager(), mY3jR.eszJ2B0a(str2), N1vNRFSd.fragment_container);
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        HicDZW hicDZW = HicDZW.LOCAL;
        GU39Hcg gU39Hcg = GU39Hcg.ScreenRendered;
        SFMiYa sFMiYa = SFMiYa.BANK_LINKING;
        o5z56vt6.eLbhX59K(this, hicDZW, gU39Hcg, sFMiYa + "#SingleBankLinkingActivity", p688wj.N1vNRFSd.SUCCESS, new p688wj.VVpVRy(sFMiYa, "SingleBankLinkingActivity#onCreate"), null);
    }

    public final void sRtu3PUY(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider) {
        if (((Gyx10a) getSupportFragmentManager().iQPti(Gyx10a.class.getSimpleName())) == null) {
            net.one97.paytm.pluginupi.common.utils.Gyx10a.jNLC3lHE(getSupportFragmentManager(), Gyx10a.Companion.aXYSYCVY(Gyx10a.INSTANCE, accountProvider, this.mVpa, Rj.AAnYcst.ADD_BANK, this.initiateCompleteFlow, null, null, this.pspToDeb, 48, null), N1vNRFSd.fragment_container);
        }
    }

    @Override // net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.Jg4Z0Io9.MY3jR
    public void supclA() {
        finish();
    }

    public final void vo5p9AUA(String mVpa) {
        this.mVpa = mVpa;
    }

    public final void ytgMq(String flowName) {
        this.flowName = flowName;
    }
}
