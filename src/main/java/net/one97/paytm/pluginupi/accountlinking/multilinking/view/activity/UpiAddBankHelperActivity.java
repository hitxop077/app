package net.one97.paytm.pluginupi.accountlinking.multilinking.view.activity;

import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiVpaDetails;
import android.app.Dialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.multibank.SignUpAddBankActivity;
import net.one97.paytm.pluginupi.accountlinking.multilinking.view.activity.UpiAddBankHelperActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import p023ak.MY3jR;
import p363lp.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010\u001aJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u001aJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001aR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010%R\u0016\u00101\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010%R\u001d\u00107\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u001e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010:R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010:R\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010:¨\u0006F"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/multilinking/view/activity/UpiAddBankHelperActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "unpHX", "rIHX3", "showProgressBar", "hideProgressBar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "jac3rpKK", "nhkrxQ", "Lnet/one97/paytm/pluginupi/helper/model/BankLinkingMetaData;", "bankLinkingMetaData", "iKLSkMU1", "(Lnet/one97/paytm/pluginupi/helper/model/BankLinkingMetaData;)V", "", "toBankTransferLAP", "qfNLGfG", "(Lnet/one97/paytm/pluginupi/helper/model/BankLinkingMetaData;Z)V", "jjhZYMmG", "qLTwSRg", "dUMDR3", "ytgMq", "", "njNibPNp", "Ljava/lang/String;", "virtualAddress", "vo5p9AUA", "I", "bankSelectionType", "Landroid/app/Dialog;", "gmzPK", "Landroid/app/Dialog;", "mProgressDialog", "zYD7SXW6", "screenName", "xINpNt2d", "flowName", "LZj/GU39Hcg;", "fdmP9GD", "Lkotlin/Lazy;", "c7YX1WU9", "()LZj/GU39Hcg;", "upiPluginOnboardingHelperInstance", "Lby9d0b1/AAnYcst;", "vskcqLTQ", "Lby9d0b1/AAnYcst;", "resultForLAPCompleteFlow", "pz7TsV", "resultForRegistrationWithBank", "dNE3s", "resultForActivation", "i2VlO", "resultForOnlyActivation", "zigsCJW", "resultForMultiBankFlow", "ca3iT", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiAddBankHelperActivity extends PaytmActivity {
    public static int xnFvJEz;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public by9d0b1.AAnYcst resultForActivation;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Dialog mProgressDialog;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public by9d0b1.AAnYcst resultForOnlyActivation;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String virtualAddress;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public by9d0b1.AAnYcst resultForRegistrationWithBank;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public by9d0b1.AAnYcst resultForLAPCompleteFlow;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public by9d0b1.AAnYcst resultForMultiBankFlow;
    public static final int bBHqyf = 8;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int bankSelectionType = -1;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String flowName = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy upiPluginOnboardingHelperInstance = LazyKt.lazy(new Function0() { // from class: rj.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiAddBankHelperActivity.rVVCuD();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ BankLinkingMetaData aXYSYCVY;

        public AAnYcst(BankLinkingMetaData bankLinkingMetaData) {
            this.aXYSYCVY = bankLinkingMetaData;
        }

        /* JADX WARN: Code duplicated, block: B:43:0x012e  */
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            String name;
            String name2;
            UpiProfileDetail upiProfileDetail;
            UpiProfileDetail upiProfileDetail2;
            UpiAddBankHelperActivity.this.hideProgressBar();
            if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                O0DWnU.eszJ2B0a("UPI_OB", "UpiAddBankHelperActivity -> Profile call");
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                if (StringsKt.equals("SUCCESS", upiMultiPspProfileResponse.getStatus(), true) && StringsKt.equals(upiMultiPspProfileResponse.getRespCode(), "0", true) && upiMultiPspProfileResponse.getUpiRespDetails() != null) {
                    UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                    ArrayList<UpiVpaDetails> upiVpaDetails = null;
                    if (((upiRespDetails == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getUpiVpaDetails()) != null) {
                        UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                        if (upiRespDetails2 != null && (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) != null) {
                            upiVpaDetails = upiProfileDetail.getUpiVpaDetails();
                        }
                        Intrinsics.checkNotNull(upiVpaDetails);
                        Iterator<UpiVpaDetails> it2 = upiVpaDetails.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (true) {
                            if (!it2.hasNext()) {
                                name = "";
                                break;
                            }
                            UpiVpaDetails next = it2.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            UpiVpaDetails upiVpaDetails2 = next;
                            if (Intrinsics.areEqual(upiVpaDetails2.isPrimary(), Boolean.TRUE) && (name2 = upiVpaDetails2.getName()) != null && name2.length() != 0) {
                                name = upiVpaDetails2.getName();
                                Intrinsics.checkNotNull(name);
                                break;
                            }
                        }
                        O0DWnU.eszJ2B0a("UPI_OB", "UpiAddBankHelperActivity -> VPA fetched : " + ((Object) name));
                        if (name.length() == 0 || UpiAddBankHelperActivity.this.resultForLAPCompleteFlow == null) {
                            UpiAddBankHelperActivity.this.setResult(0);
                            UpiAddBankHelperActivity.this.finish();
                        } else {
                            by9d0b1.AAnYcst aAnYcst = UpiAddBankHelperActivity.this.resultForLAPCompleteFlow;
                            if (aAnYcst != null) {
                                Intent intent = new Intent(UpiAddBankHelperActivity.this, (Class<?>) UpiPluginBankLAPActivity.class);
                                BankLinkingMetaData bankLinkingMetaData = this.aXYSYCVY;
                                UpiAddBankHelperActivity upiAddBankHelperActivity = UpiAddBankHelperActivity.this;
                                intent.putExtra("upi_bank_linking_source", bankLinkingMetaData.getInvocationSource());
                                intent.putExtra("lapPageTitle", bankLinkingMetaData.getLapHeader());
                                intent.putExtra("lapPageSubTitle", bankLinkingMetaData.getLapSubHeader());
                                intent.putExtra("initiateCompleteFlow", true);
                                intent.putExtra("lapPrimaryVPA", name);
                                intent.putExtra("IS_SLIDER_LAP", bankLinkingMetaData.getIsSliderLap());
                                intent.putExtra("extra_screenName", upiAddBankHelperActivity.screenName);
                                intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, upiAddBankHelperActivity.flowName);
                                intent.setFlags(537001984);
                                aAnYcst.aXYSYCVY(intent);
                            }
                        }
                    } else {
                        Toast.makeText(UpiAddBankHelperActivity.this, GU39Hcg.some_went_wrong, 1).show();
                        UpiAddBankHelperActivity.this.setResult(0);
                        UpiAddBankHelperActivity.this.finish();
                    }
                } else {
                    Toast.makeText(UpiAddBankHelperActivity.this, GU39Hcg.some_went_wrong, 1).show();
                    UpiAddBankHelperActivity.this.setResult(0);
                    UpiAddBankHelperActivity.this.finish();
                }
            }
            O0DWnU.eszJ2B0a("UPI_OB", "Profile fallback[Wait for profile fetch]");
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            UpiAddBankHelperActivity.this.hideProgressBar();
            Toast.makeText(UpiAddBankHelperActivity.this, GU39Hcg.some_went_wrong, 1).show();
            UpiAddBankHelperActivity.this.setResult(0);
            UpiAddBankHelperActivity.this.finish();
        }
    }

    public static final void gWHlGdCk(UpiAddBankHelperActivity upiAddBankHelperActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        O0DWnU.eszJ2B0a("UPI_OB", "[resultForMultiBankFlow : " + result + "]");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            Intent data = result.getData();
            String stringExtra = data != null ? data.getStringExtra("result") : null;
            if (stringExtra == null || !Intrinsics.areEqual(stringExtra, "success")) {
                upiAddBankHelperActivity.setResult(0, result.getData());
            } else {
                upiAddBankHelperActivity.setResult(-1, result.getData());
            }
        } else {
            upiAddBankHelperActivity.setResult(0, result.getData());
        }
        upiAddBankHelperActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideProgressBar() {
        Dialog dialog;
        try {
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 == null || dialog2 == null || !dialog2.isShowing() || (dialog = this.mProgressDialog) == null) {
                return;
            }
            dialog.dismiss();
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("UPI_OB", e10.getMessage());
        }
    }

    private final void rIHX3() {
        UpiPluginBankLAPActivity.Companion.ivfTYNl(UpiPluginBankLAPActivity.INSTANCE, this, 101, null, this.screenName, null, null, false, null, false, false, false, this.flowName, 2036, null);
    }

    public static final void rNBr2J6(UpiAddBankHelperActivity upiAddBankHelperActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        O0DWnU.eszJ2B0a("UPI_OB", "[resultForOnlyActivation : " + result + "]");
        upiAddBankHelperActivity.setResult(result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), result.getData());
        upiAddBankHelperActivity.finish();
    }

    public static final Zj.GU39Hcg rVVCuD() {
        return Zj.GU39Hcg.ivfTYNl.eszJ2B0a();
    }

    private final void showProgressBar() {
        Dialog dialog;
        try {
            if (this.mProgressDialog == null) {
                this.mProgressDialog = Gyx10a.eszJ2B0a.wtGiK9b(this);
            }
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 == null || dialog2 == null || dialog2.isShowing() || (dialog = this.mProgressDialog) == null) {
                return;
            }
            dialog.show();
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("UPI_OB", e10.getMessage());
        }
    }

    public static final void tEbMphw(UpiAddBankHelperActivity upiAddBankHelperActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        O0DWnU.eszJ2B0a("UPI_OB", "[resultForLAPCompleteFlow : " + result + "]");
        upiAddBankHelperActivity.setResult(result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), result.getData());
        upiAddBankHelperActivity.finish();
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == 0) {
            upiAddBankHelperActivity.overridePendingTransition(0, 0);
        }
    }

    public static final void tsE7SX(UpiAddBankHelperActivity upiAddBankHelperActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        O0DWnU.eszJ2B0a("UPI_OB", "[resultForActivation : " + result + "]");
        upiAddBankHelperActivity.setResult(result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), result.getData());
        upiAddBankHelperActivity.finish();
    }

    private final void unpHX() {
        String string;
        String string2;
        String str = "";
        if (getIntent() != null && getIntent().hasExtra("extra_screenName")) {
            Bundle extras = getIntent().getExtras();
            if (extras == null || (string2 = extras.getString("extra_screenName", "")) == null) {
                string2 = "";
            }
            this.screenName = string2;
        }
        if (getIntent() != null && getIntent().hasExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY)) {
            Bundle extras2 = getIntent().getExtras();
            if (extras2 != null && (string = extras2.getString(SDKConstants.UPI_SCREEN_NAME_PG_KEY, "")) != null) {
                str = string;
            }
            this.flowName = str;
        }
        O0DWnU.eszJ2B0a("UPI_Deb", "UpiAddBankHelperActivity#[screenName= " + this.screenName + ", flowName=" + this.flowName + " ]");
    }

    public static final void vzUOf(UpiAddBankHelperActivity upiAddBankHelperActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        O0DWnU.eszJ2B0a("UPI_OB", "[resultForRegistrationWithBank : " + result + "]");
        upiAddBankHelperActivity.setResult(result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), result.getData());
        upiAddBankHelperActivity.finish();
    }

    public static final Unit xDFeab8G(UpiAddBankHelperActivity upiAddBankHelperActivity, BankLinkingMetaData bankLinkingMetaData, MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        O0DWnU.eszJ2B0a("UPI_OB", "UpiAddBankHelperActivity -> [launchForMultiBankFlow]  status: " + it2);
        p023ak.AAnYcst aAnYcstOZ7qYn = it2.oZ7qYn();
        if ((aAnYcstOZ7qYn instanceof ak.AAnYcst.MY3jR) || (aAnYcstOZ7qYn instanceof p023ak.AAnYcst.C0276AAnYcst)) {
            by9d0b1.AAnYcst aAnYcst = upiAddBankHelperActivity.resultForMultiBankFlow;
            if (aAnYcst == null) {
                upiAddBankHelperActivity.setResult(0);
                upiAddBankHelperActivity.finish();
            } else if (aAnYcst != null) {
                Intent intent = new Intent(upiAddBankHelperActivity, (Class<?>) SignUpAddBankActivity.class);
                intent.putExtra("upi_plugin_multi_bank_internal_flow", bankLinkingMetaData.getIsMultiBankFlow());
                intent.putExtra("upi_plugin_show_congratulations_state", bankLinkingMetaData.getWillShowCongratulation());
                intent.putExtra("source", bankLinkingMetaData.getInvocationSource());
                intent.putExtra("lapPageTitle", bankLinkingMetaData.getLapHeader());
                intent.putExtra("lapPageSubTitle", bankLinkingMetaData.getLapSubHeader());
                intent.putExtra("extra_screenName", upiAddBankHelperActivity.screenName);
                intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, upiAddBankHelperActivity.flowName);
                intent.setFlags(537001984);
                aAnYcst.aXYSYCVY(intent);
            }
        } else {
            upiAddBankHelperActivity.qfNLGfG(bankLinkingMetaData, false);
        }
        return Unit.INSTANCE;
    }

    public final Zj.GU39Hcg c7YX1WU9() {
        return (Zj.GU39Hcg) this.upiPluginOnboardingHelperInstance.getValue();
    }

    public final void dUMDR3(final BankLinkingMetaData bankLinkingMetaData) {
        Zj.GU39Hcg gU39HcgC7YX1WU9 = c7YX1WU9();
        if (gU39HcgC7YX1WU9 != null) {
            Zj.GU39Hcg.q1ORKN(gU39HcgC7YX1WU9, this, null, new Function1() { // from class: rj.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiAddBankHelperActivity.utI2b6(this.njNibPNp, bankLinkingMetaData, (MY3jR) obj);
                }
            }, false, 10, null);
        }
    }

    public final void iKLSkMU1(BankLinkingMetaData bankLinkingMetaData) {
        xnFvJEz = 100;
        if (bankLinkingMetaData.getIsMultiBankFlow()) {
            jjhZYMmG(bankLinkingMetaData);
        } else {
            qfNLGfG(bankLinkingMetaData, getIntent().getBooleanExtra("is_bank_transfer_flow", false));
        }
    }

    public final void jac3rpKK() {
        this.resultForLAPCompleteFlow = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: rj.LNd998w
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                UpiAddBankHelperActivity.tEbMphw(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        this.resultForRegistrationWithBank = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: rj.N1vNRFSd
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                UpiAddBankHelperActivity.vzUOf(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        this.resultForActivation = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: rj.XbU7b
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                UpiAddBankHelperActivity.tsE7SX(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        this.resultForOnlyActivation = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: rj.W7Cnq5
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                UpiAddBankHelperActivity.rNBr2J6(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        this.resultForMultiBankFlow = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: rj.GU39Hcg
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                UpiAddBankHelperActivity.gWHlGdCk(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
    }

    public final void jjhZYMmG(final BankLinkingMetaData bankLinkingMetaData) {
        boolean zSgXstV = Gyx10a.eszJ2B0a.sgXstV(this);
        O0DWnU.eszJ2B0a("UPI_OB", "UpiAddBankHelperActivity -> [launchForMultiBankFlow] " + zSgXstV);
        if (!zSgXstV) {
            qfNLGfG(bankLinkingMetaData, false);
            return;
        }
        Zj.GU39Hcg gU39HcgC7YX1WU9 = c7YX1WU9();
        if (gU39HcgC7YX1WU9 != null) {
            Zj.GU39Hcg.q1ORKN(gU39HcgC7YX1WU9, this, null, new Function1() { // from class: rj.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiAddBankHelperActivity.xDFeab8G(this.njNibPNp, bankLinkingMetaData, (MY3jR) obj);
                }
            }, false, 10, null);
        }
    }

    public final void nhkrxQ() {
        this.resultForLAPCompleteFlow = null;
        this.resultForRegistrationWithBank = null;
        this.resultForActivation = null;
        this.resultForOnlyActivation = null;
        this.resultForMultiBankFlow = null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String str;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101) {
            if (resultCode != -1) {
                finish();
                return;
            }
            Serializable serializableExtra = data != null ? data.getSerializableExtra("account_provider") : null;
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializableExtra;
            SingleBankLinkingActivity.Companion companion = SingleBankLinkingActivity.INSTANCE;
            String str2 = this.virtualAddress;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("virtualAddress");
                str = null;
            } else {
                str = str2;
            }
            SingleBankLinkingActivity.Companion.zPJpxWz(companion, this, c1889MY3jR, str, 102, null, 16, null);
            return;
        }
        if (requestCode != 102) {
            return;
        }
        if (resultCode == -1) {
            int i10 = xnFvJEz;
            if (i10 == 0) {
                Intent intentZDWsfFRp = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().zDWsfFRp(this);
                if (intentZDWsfFRp != null) {
                    startActivity(intentZDWsfFRp);
                }
            } else if (i10 != 1213) {
                setResult(-1);
            } else {
                Intent intentZDWsfFRp2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().zDWsfFRp(this);
                if (intentZDWsfFRp2 != null) {
                    intentZDWsfFRp2.setFlags(100663296);
                    startActivity(intentZDWsfFRp2);
                }
            }
        }
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        jac3rpKK();
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        unpHX();
        String stringExtra = getIntent().getStringExtra("vpa");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.virtualAddress = stringExtra;
        xnFvJEz = getIntent().getIntExtra("self_destroy", 0);
        this.bankSelectionType = getIntent().getIntExtra("bank_selection_type", -1);
        Bundle extras = getIntent().getExtras();
        if (extras == null || !extras.containsKey("upi_plugin_bank_linking_data")) {
            rIHX3();
            return;
        }
        BankLinkingMetaData bankLinkingMetaData = (BankLinkingMetaData) getIntent().getParcelableExtra("upi_plugin_bank_linking_data");
        O0DWnU.eszJ2B0a("UPI_OB", "UpiAddBankHelperActivity -> Bank_Linking: " + bankLinkingMetaData);
        if (bankLinkingMetaData != null) {
            iKLSkMU1(bankLinkingMetaData);
        } else {
            rIHX3();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        nhkrxQ();
        super.onDestroy();
        Zj.GU39Hcg gU39HcgC7YX1WU9 = c7YX1WU9();
        if (gU39HcgC7YX1WU9 != null) {
            gU39HcgC7YX1WU9.oZ7qYn();
        }
    }

    public final void qLTwSRg(BankLinkingMetaData bankLinkingMetaData) {
        String str = this.virtualAddress;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("virtualAddress");
            str = null;
        }
        O0DWnU.eszJ2B0a("UPI_OB", "UpiAddBankHelperActivity -> [addBankWithCompleteFlow] vpa: " + str);
        String str3 = this.virtualAddress;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("virtualAddress");
            str3 = null;
        }
        if (str3.length() <= 0) {
            ytgMq(bankLinkingMetaData);
            return;
        }
        by9d0b1.AAnYcst aAnYcst = this.resultForLAPCompleteFlow;
        if (aAnYcst == null) {
            setResult(0);
            finish();
            return;
        }
        if (aAnYcst != null) {
            Intent intent = new Intent(this, (Class<?>) UpiPluginBankLAPActivity.class);
            intent.putExtra("upi_bank_linking_source", bankLinkingMetaData.getInvocationSource());
            intent.putExtra("lapPageTitle", bankLinkingMetaData.getLapHeader());
            intent.putExtra("lapPageSubTitle", bankLinkingMetaData.getLapSubHeader());
            intent.putExtra("initiateCompleteFlow", true);
            String str4 = this.virtualAddress;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("virtualAddress");
            } else {
                str2 = str4;
            }
            intent.putExtra("lapPrimaryVPA", str2);
            intent.putExtra("IS_SLIDER_LAP", bankLinkingMetaData.getIsSliderLap());
            intent.putExtra("extra_screenName", this.screenName);
            intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, this.flowName);
            intent.setFlags(537001984);
            aAnYcst.aXYSYCVY(intent);
        }
    }

    public final void qfNLGfG(BankLinkingMetaData bankLinkingMetaData, boolean toBankTransferLAP) {
        int i10 = this.bankSelectionType;
        if (i10 != 204) {
            if (i10 != 205) {
                UpiPluginBankLAPActivity.Companion.ivfTYNl(UpiPluginBankLAPActivity.INSTANCE, this, 101, null, null, null, null, false, null, false, false, false, null, 4092, null);
                return;
            } else {
                dUMDR3(bankLinkingMetaData);
                return;
            }
        }
        Intent intent = new Intent(this, (Class<?>) UpiPluginBankLAPActivity.class);
        intent.putExtra("upi_bank_linking_source", bankLinkingMetaData.getInvocationSource());
        intent.putExtra("lapPageTitle", bankLinkingMetaData.getLapHeader());
        intent.putExtra("lapPageSubTitle", bankLinkingMetaData.getLapSubHeader());
        intent.putExtra("is_bank_transfer_flow", toBankTransferLAP);
        intent.putExtra("IS_SLIDER_LAP", bankLinkingMetaData.getIsSliderLap());
        intent.putExtra("extra_screenName", this.screenName);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, this.flowName);
        intent.setFlags(33554432);
        startActivity(intent);
        finish();
    }

    public final void ytgMq(BankLinkingMetaData bankLinkingMetaData) {
        showProgressBar();
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, this, null, 2, null).oZ7qYn(new AAnYcst(bankLinkingMetaData), "", "");
    }

    public static final Unit utI2b6(UpiAddBankHelperActivity upiAddBankHelperActivity, BankLinkingMetaData bankLinkingMetaData, MY3jR currentStatus) {
        Intrinsics.checkNotNullParameter(currentStatus, "currentStatus");
        O0DWnU.eszJ2B0a("UPI_OB", "UpiAddBankHelperActivity -> [redirectInBankLinking] status: " + currentStatus);
        p023ak.AAnYcst aAnYcstOZ7qYn = currentStatus.oZ7qYn();
        if ((aAnYcstOZ7qYn instanceof ak.AAnYcst.MY3jR) || (aAnYcstOZ7qYn instanceof ak.AAnYcst.RFQ3AA8)) {
            upiAddBankHelperActivity.qLTwSRg(bankLinkingMetaData);
        } else {
            Intent intent = new Intent(upiAddBankHelperActivity, (Class<?>) UpiPluginBankLAPActivity.class);
            intent.putExtra("source", bankLinkingMetaData.getInvocationSource());
            String str = upiAddBankHelperActivity.virtualAddress;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("virtualAddress");
                str = null;
            }
            intent.putExtra("vpa", str);
            intent.putExtra("upi_bank_linking_source", "UPIOnboardingCongratulation");
            intent.putExtra("lapPageTitle", upiAddBankHelperActivity.getResources().getResourceName(GU39Hcg.upi_congratulations_lap_heading));
            intent.putExtra("lapPageSubTitle", upiAddBankHelperActivity.getResources().getResourceName(GU39Hcg.upi_congratulations_lap_subheading));
            intent.putExtra("extra_screenName", "UPIOnboardingCongratulation");
            intent.putExtra(DxFIWmn.zYyanxNvrl, "bank_linking_via_lap");
            by9d0b1.AAnYcst aAnYcst = upiAddBankHelperActivity.resultForRegistrationWithBank;
            if (aAnYcst != null) {
                aAnYcst.aXYSYCVY(intent);
            }
        }
        return Unit.INSTANCE;
    }
}
