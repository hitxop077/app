package net.one97.paytm.pluginupi.accountlinking.multibank;

import Hj.NUIvmoc;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;
import net.one97.paytm.eventflux.model.OBEventModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.multibank.SignUpAddBankActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.eventflux.GU39Hcg;
import net.one97.paytm.pluginupi.onboarding.view.UpiPluginMblCongratsActivity;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import p497q7.Lx1jI;
import p497q7.U080F;
import p689wk.VVpVRy;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Use Benefit screen Deeplink & eventflux mechanism to listen result")
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J#\u0010\u000f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001c\u0010\u0003J)\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u001d¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0004¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0004H\u0014¢\u0006\u0004\b,\u0010\u0003J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020-¢\u0006\u0004\b0\u0010/J\r\u00101\u001a\u00020-¢\u0006\u0004\b1\u0010/R\u0014\u00103\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u00104\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u00105\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u00102R\u0014\u00107\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00102R\u0014\u00108\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u00102R\u0016\u0010$\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00109R\"\u0010>\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00102\u001a\u0004\b;\u0010<\"\u0004\b=\u0010*R\u0016\u0010@\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u0016\u0010B\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00109R\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010DR\u0016\u0010G\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00102R\u0016\u0010I\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00109¨\u0006L"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/multibank/SignUpAddBankActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "vo5p9AUA", "nhkrxQ", "njNibPNp", "nimiGA", "kbvYIwF", "sRtu3PUY", "ldrPnFf5", "", "result", "featureType", "ytgMq", "(Ljava/lang/String;Ljava/lang/String;)V", "gmzPK", "qLTwSRg", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "preferedPsp", "jac3rpKK", "(Ljava/lang/String;)V", "onBackPressed", "status", "unpHX", "(I)V", "xnFvJEz", "onDestroy", "", "xINpNt2d", "()Z", "i2VlO", "fdmP9GD", "I", "REQUEST_CODE_CREATE_PROFILE", "REQUEST_CODE_SELECT_BANK_ACCOUNT", "REQUEST_CODE_ADD_BANK", "zYD7SXW6", "REQUEST_CODE_RESET_MPIN", "REQUEST_CODE_SELECT_DEFAULT_BANK_ACCOUNT", "Ljava/lang/String;", "vskcqLTQ", "getSource", "()I", "setSource", "source", "pz7TsV", "sourceInDeeplink", "dNE3s", "featureTypeInDeeplink", "Lik/RFQ3AA8;", "Lik/RFQ3AA8;", "eventFluxSubscriber", "zigsCJW", "bankLinkType", "ca3iT", "flowName", "bBHqyf", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignUpAddBankActivity extends PaytmActivity {
    public static final int xnFvJEz = 8;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public p265ik.RFQ3AA8 eventFluxSubscriber;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int REQUEST_CODE_CREATE_PROFILE = 1000;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int REQUEST_CODE_SELECT_BANK_ACCOUNT = 1001;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int REQUEST_CODE_ADD_BANK = 1002;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int REQUEST_CODE_RESET_MPIN = 10;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final int REQUEST_CODE_SELECT_DEFAULT_BANK_ACCOUNT = 1010;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String preferedPsp = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int source = -1;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String sourceInDeeplink = "NA";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String featureTypeInDeeplink = "";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int bankLinkType = Rj.MY3jR.MULTI_BANK.getType();

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String flowName = "";

    public static final void c7YX1WU9(SignUpAddBankActivity signUpAddBankActivity, H5MapperUpiEventModel h5MapperUpiEventModel) {
        SignUpAddBankActivity signUpAddBankActivity2;
        if (h5MapperUpiEventModel != null) {
            signUpAddBankActivity2 = signUpAddBankActivity;
            Qq2TyU2J.aXYSYCVY(signUpAddBankActivity2, "mapper_in_bank_linking_flow", "h5_closed", h5MapperUpiEventModel.getIsSeeded() ? "user_seeded_yes" : "user_seeded_no", "", "", "", "TPAP_UPI");
        } else {
            signUpAddBankActivity2 = signUpAddBankActivity;
        }
        O0DWnU.eszJ2B0a("UPI_MAPPER", "onH5ToMapperEventReceive:: isAuthFlow " + signUpAddBankActivity2.xINpNt2d());
        if (signUpAddBankActivity2.xINpNt2d()) {
            signUpAddBankActivity2.unpHX(0);
        } else {
            signUpAddBankActivity2.setResult(-1);
            signUpAddBankActivity2.finish();
        }
    }

    private final void gmzPK() {
        GU39Hcg.njNibPNp.uTIfLNK0();
    }

    private final void ldrPnFf5() {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().gA0EO();
    }

    private final void vo5p9AUA() {
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        this.sourceInDeeplink = upiUtilsKT.htsFy(getIntent(), "extra_screenName", "mbl_screen");
        String strHtsFy = upiUtilsKT.htsFy(getIntent(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "multi_bank_linking");
        this.flowName = strHtsFy;
        O0DWnU.eszJ2B0a("UPI_Deb", "SignUpAddBankActivity#[screenName= " + this.sourceInDeeplink + ", flowName=" + strHtsFy + " ]");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(newBase);
            return;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        ContextWrapper contextWrapperIvfTYNl = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.ivfTYNl(newBase) : null;
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    public final boolean fdmP9GD() {
        if (!xINpNt2d()) {
            Bundle extras = getIntent().getExtras();
            if (extras != null ? extras.getBoolean("upi_plugin_show_congratulations_state", false) : false) {
                return true;
            }
        }
        return false;
    }

    public final boolean i2VlO() {
        if (!xINpNt2d()) {
            Bundle extras = getIntent().getExtras();
            if (extras != null ? extras.getBoolean("upi_plugin_multi_bank_internal_flow", false) : false) {
                return true;
            }
        }
        return false;
    }

    public final void jac3rpKK(String preferedPsp) {
        Intrinsics.checkNotNullParameter(preferedPsp, "preferedPsp");
        this.preferedPsp = preferedPsp;
        Intent intent = new Intent(this, (Class<?>) UpiPluginBankLAPActivity.class);
        intent.putExtra("vpa", preferedPsp);
        intent.putExtra("source", this.source);
        intent.putExtra("source_value", this.sourceInDeeplink);
        intent.putExtra("feature_type", "linkBank");
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("isDeviceBinded")) {
            Bundle extras2 = getIntent().getExtras();
            intent.putExtra("isDeviceBinded", extras2 != null ? Boolean.valueOf(extras2.getBoolean("isDeviceBinded")) : null);
        }
        intent.putExtra("upi_plugin_multi_bank_internal_flow", i2VlO());
        intent.putExtra("upi_plugin_show_congratulations_state", fdmP9GD());
        intent.putExtra("extra_screenName", this.sourceInDeeplink);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, this.flowName);
        UpiPluginBankLAPActivity.Companion.ivfTYNl(UpiPluginBankLAPActivity.INSTANCE, this, this.REQUEST_CODE_SELECT_BANK_ACCOUNT, intent, this.sourceInDeeplink, null, null, false, null, false, false, false, null, 4080, null);
    }

    public final void kbvYIwF() {
        if (!Lx1jI.mtvoSHYx(getApplicationContext())) {
            unpHX(2);
            return;
        }
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        int i10 = N1vNRFSd.container;
        net.one97.paytm.pluginupi.accountlinking.multibank.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.pluginupi.accountlinking.multibank.AAnYcst.INSTANCE.eszJ2B0a();
        aAnYcstEszJ2B0a.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        uvR31TdRtsRj.aXYSYCVY(i10, aAnYcstEszJ2B0a).zPJpxWz();
    }

    public final void nhkrxQ() {
        if (UpiGTMLoader.pv6OM().bBHqyf() && this.eventFluxSubscriber == null) {
            p265ik.RFQ3AA8 rfq3aa8EszJ2B0a = p265ik.RFQ3AA8.zYD7SXW6.eszJ2B0a(new p296jk.AAnYcst() { // from class: mj.GU39Hcg
                @Override // p296jk.AAnYcst
                public final void eszJ2B0a(H5MapperUpiEventModel h5MapperUpiEventModel) {
                    SignUpAddBankActivity.c7YX1WU9(this.eszJ2B0a, h5MapperUpiEventModel);
                }
            });
            this.eventFluxSubscriber = rfq3aa8EszJ2B0a;
            if (rfq3aa8EszJ2B0a != null) {
                rfq3aa8EszJ2B0a.dUI84();
            }
        }
    }

    public final void nimiGA() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), U080F.LAUNCH).bsO5Vo("upi_plugin_landing_refferer_deeplink", "", false);
        if (TextUtils.isEmpty(strBsO5Vo)) {
            return;
        }
        String queryParameter = Uri.parse(strBsO5Vo).getQueryParameter("referralCode");
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        VVpVRy.egsKh(getApplicationContext()).eImdmIyv(new AAnYcst(), "", "", queryParameter);
    }

    public final void njNibPNp() {
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString("action_value") : null;
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            if (extras2.containsKey("source") && extras2.containsKey("action_value")) {
                if (string != null) {
                    string.length();
                }
                this.sourceInDeeplink.length();
                Qq2TyU2J.aXYSYCVY(this, SDKConstants.GA_UPI_ONBOARDING, "NA", "NA", "", "", "", "TPAP_UPI");
                return;
            }
            if (extras2.containsKey("source")) {
                this.sourceInDeeplink.length();
                Qq2TyU2J.aXYSYCVY(this, SDKConstants.GA_UPI_ONBOARDING, "benefitspage_deeplink", "NA", "", "", "", "TPAP_UPI");
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        Bundle extras4;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.REQUEST_CODE_CREATE_PROFILE) {
            if (resultCode == -1) {
                sRtu3PUY();
                return;
            } else {
                unpHX(3);
                return;
            }
        }
        if (requestCode != this.REQUEST_CODE_SELECT_BANK_ACCOUNT) {
            if (requestCode != this.REQUEST_CODE_ADD_BANK) {
                if (requestCode == this.REQUEST_CODE_SELECT_DEFAULT_BANK_ACCOUNT) {
                    unpHX(0);
                    return;
                }
                return;
            } else {
                if (resultCode != -1 || data == null) {
                    Qq2TyU2J.aXYSYCVY(this, "bhim_upi", "bank_account_linked_failed_onboarding", "", "", "", "/bhim-upi/signup/singlelinkaccount", "paytm");
                    unpHX(3);
                    return;
                }
                Qq2TyU2J.aXYSYCVY(this, "bhim_upi", "bank_account_linked_success_onboarding", "true", "", "", "/bhim-upi/signup/singlelinkaccount", "paytm");
                if (data.getSerializableExtra("bank_account_list") != null) {
                    xnFvJEz();
                    return;
                } else {
                    unpHX(1);
                    return;
                }
            }
        }
        if (resultCode != -1) {
            Qq2TyU2J.aXYSYCVY(this, "bhim_upi", "single_link_bank_account_back_arrow", "", "", "", "/bhim-upi/signup/singlelinkaccount", "paytm");
            if (data == null || (extras = data.getExtras()) == null || !extras.containsKey("status")) {
                unpHX(3);
                return;
            }
            Bundle extras5 = data.getExtras();
            if (extras5 != null) {
                unpHX(extras5.getInt("status", 3));
                return;
            }
            return;
        }
        if (data != null && (extras3 = data.getExtras()) != null && extras3.containsKey("bankAdded") && (extras4 = data.getExtras()) != null && extras4.getBoolean("bankAdded", false)) {
            xnFvJEz();
            return;
        }
        if (data == null || (extras2 = data.getExtras()) == null || !extras2.containsKey("account_provider") || !(data.getSerializableExtra("account_provider") instanceof net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR)) {
            unpHX(1);
            return;
        }
        Qq2TyU2J.aXYSYCVY(this, "bhim_upi", "select_individual_account_proceed", "", "", "", "/bhim-upi/signup/singlelinkaccount", "paytm");
        Serializable serializableExtra = data.getSerializableExtra("account_provider");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
        SingleBankLinkingActivity.Companion.rjljd6i(SingleBankLinkingActivity.INSTANCE, this, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializableExtra, this.preferedPsp, this.REQUEST_CODE_ADD_BANK, Boolean.FALSE, this.sourceInDeeplink, "", null, false, null, 896, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        List<Fragment> listOG3PNj = supportFragmentManager.oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        if (!listOG3PNj.isEmpty()) {
            for (Fragment fragment : listOG3PNj) {
                if (fragment instanceof net.one97.paytm.pluginupi.accountlinking.multibank.AAnYcst) {
                    ((net.one97.paytm.pluginupi.accountlinking.multibank.AAnYcst) fragment).onBackPressed();
                    return;
                }
            }
        }
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String strValueOf;
        String string;
        super.onCreate(savedInstanceState);
        Uc.AAnYcst.oZ7qYn(this, Uc.MY3jR.PAYTM_LIGHT_TRANSLUCENT);
        setContentView(XbU7b.activity_upi_plugin_signup_add_bank);
        if (Gyx10a.aNB31q(this)) {
            unpHX(1);
        }
        Gyx10a.eszJ2B0a.pXVfQS(fc6oya3h.RFQ3AA8.eLbhX59K(this, p363lp.AAnYcst.white), this);
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("source")) {
            Bundle extras2 = getIntent().getExtras();
            if (extras2 == null || (string = extras2.getString("source")) == null) {
                string = "NA";
            }
            this.sourceInDeeplink = string;
            if (StringsKt.equals(string, "auth", true)) {
                this.source = NUIvmoc.RFQ3AA8.AUTH_UPI_ONBOARDING.getValue();
            }
        }
        vo5p9AUA();
        njNibPNp();
        nimiGA();
        Bundle extras3 = getIntent().getExtras();
        if (extras3 == null || !extras3.containsKey("featureType")) {
            kbvYIwF();
        } else {
            Bundle extras4 = getIntent().getExtras();
            if (StringsKt.equals(String.valueOf(extras4 != null ? extras4.getString("featureType") : null), "linkBank", true)) {
                Bundle extras5 = getIntent().getExtras();
                this.featureTypeInDeeplink = String.valueOf(extras5 != null ? extras5.getString("featureType") : null);
                Qq2TyU2J.aXYSYCVY(this, SDKConstants.GA_UPI_ONBOARDING, "onboarding_lap_deeplink", this.sourceInDeeplink, "", "", "", "TPAP_UPI");
                this.bankLinkType = Rj.MY3jR.SINGLE_BANK.getType();
                Bundle extras6 = getIntent().getExtras();
                if (extras6 == null || !extras6.containsKey("vpa")) {
                    strValueOf = "";
                } else {
                    Bundle extras7 = getIntent().getExtras();
                    strValueOf = String.valueOf(extras7 != null ? extras7.getString("vpa") : null);
                }
                jac3rpKK(strValueOf);
            } else {
                kbvYIwF();
            }
        }
        nhkrxQ();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        p265ik.RFQ3AA8 rfq3aa8 = this.eventFluxSubscriber;
        if (rfq3aa8 != null) {
            if (rfq3aa8 != null) {
                rfq3aa8.eLbhX59K();
            }
            this.eventFluxSubscriber = null;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        O0DWnU.eszJ2B0a("UPI_MAPPER", "SignUpAddBank Stop!!");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        O0DWnU.eszJ2B0a("UPI_MAPPER", "SignUpAddBank Stop!!");
    }

    public final void qLTwSRg() {
        GU39Hcg gU39Hcg = GU39Hcg.njNibPNp;
        String strLRish = UpiGTMLoader.pv6OM().lRish();
        Intrinsics.checkNotNullExpressionValue(strLRish, "getRefreshTAG(...)");
        gU39Hcg.eLbhX59K(gU39Hcg.eszJ2B0a(strLRish));
    }

    public final void sRtu3PUY() {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti("UPI_OB");
        if (fragmentIQPti != null && (fragmentIQPti instanceof MY3jR)) {
            ((MY3jR) fragmentIQPti).dismissAllowingStateLoss();
            fragmentIQPti = null;
        }
        if (fragmentIQPti == null) {
            MY3jR.INSTANCE.eszJ2B0a().show(getSupportFragmentManager(), "UPI_OB");
        }
    }

    public final void unpHX(int status) {
        String str;
        Bundle extras = getIntent().getExtras();
        String strValueOf = String.valueOf(extras != null ? extras.getString("featureType") : null);
        Intent intent = new Intent();
        if (status == 0) {
            str = "success";
        } else if (status == 1) {
            str = "failure";
        } else if (status != 2) {
            str = status != 3 ? null : "back";
        } else {
            str = "skip";
        }
        intent.putExtra("result", str);
        intent.putExtra("featureType", strValueOf);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        mY3jR.aXYSYCVY(application, null).uTIfLNK0(new RFQ3AA8(), "", "");
        O0DWnU.eszJ2B0a("UPI", "returnToAuthFlow::flux event initiated with result = " + str);
        gmzPK();
        ytgMq(str, strValueOf);
        qLTwSRg();
        ldrPnFf5();
        setResult(-1, intent);
        finish();
    }

    public final boolean xINpNt2d() {
        return this.source == NUIvmoc.RFQ3AA8.AUTH_UPI_ONBOARDING.getValue();
    }

    public final void xnFvJEz() {
        Intent intent = new Intent(this, (Class<?>) UpiPluginMblCongratsActivity.class);
        intent.putExtra("source", NUIvmoc.RFQ3AA8.AUTH_UPI_ONBOARDING.getValue());
        intent.putExtra("source_value", this.sourceInDeeplink);
        intent.putExtra("key_upi_bank_link_type", this.bankLinkType);
        intent.putExtra("extra_screenName", this.sourceInDeeplink);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, this.flowName);
        startActivityForResult(intent, this.REQUEST_CODE_SELECT_DEFAULT_BANK_ACCOUNT);
    }

    public final void ytgMq(String result, String featureType) {
        GU39Hcg.njNibPNp.rjljd6i(EventType.UPI_ONBOARDING, new OBEventModel(result, featureType));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            Context applicationContext = SignUpAddBankActivity.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Gyx10a.oZ7qYn(applicationContext);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        }
    }
}
