package com.paytmbank.paymentsBank.activity;

import G8.C7hy1o;
import G8.FOuNY;
import G8.Gyx10a;
import G8.HUwff;
import G8.PNhZ1c;
import G8.QLaNltKD;
import G8.UjGBKKw;
import G8.YcaGN;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResult;
import bvyou.JQAVH;
import by9d0b1.AAnYcst;
import com.paytmbank.bankCommon.activity.PBWebViewActivity;
import com.paytmbank.payments.activity.AJRSetPasscode;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.HicDZW;
import com.paytmbank.paymentsBank.activity.BankFlowActivity;
import com.paytmbank.paymentsBank.listeners.IPaymentsBankListener;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import fc6oya3h.RFQ3AA8;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.PhoenixManager;
import p497q7.IJQvNt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u001b\u0010\u0014\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0019\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u001b\u0010(\u001a\u00020\u00052\n\u0010'\u001a\u00060%j\u0002`&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u0004J\u0019\u0010/\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010-H\u0014¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0014¢\u0006\u0004\b5\u0010\u0004J)\u0010:\u001a\u00020\u00052\u0006\u00106\u001a\u00020 2\u0006\u00107\u001a\u00020 2\b\u00109\u001a\u0004\u0018\u000108H\u0014¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\u00052\b\u0010=\u001a\u0004\u0018\u00010<H\u0014¢\u0006\u0004\b>\u0010?R*\u0010'\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010)R\u001c\u0010F\u001a\b\u0012\u0004\u0012\u0002080D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u0016\u0010I\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/paytmbank/paymentsBank/activity/BankFlowActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytmbank/paymentsBank/pblibalias/BankBaseActivity;", "<init>", "()V", "", "c", "e", "g", "fdmP9GD", "s", "u", "sRtu3PUY", "j", "", "vo5p9AUA", "()Z", "d", "", PaymentBankConstants.PB_ACCOUNT_STATUS, "b", "(Ljava/lang/String;)V", "ytgMq", SFMiYa.CHANNELS_MERCHANT_TYPE, "featureType", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "o", "i", "xINpNt2d", "l", "xnFvJEz", "k", "", "extraDefaultFrame", "isaStatus", "(ILjava/lang/String;)V", "h", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/paymentsBank/pblibalias/BankDeepLinkData;", "deepLinkData", "njNibPNp", "(Lnet/one97/paytm/deeplink/DeepLinkData;)V", "n", "i2VlO", "f", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/paytmbank/paymentsBank/utils/DeeplinkManager$DeeplinkData;", KYCConstants.EXTRA_DEEPLINK_DATA, "ldrPnFf5", "(Lcom/paytmbank/paymentsBank/utils/DeeplinkManager$DeeplinkData;)V", "onStop", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Lnet/one97/paytm/deeplink/DeepLinkData;", "getDeepLinkData", "()Lnet/one97/paytm/deeplink/DeepLinkData;", "setDeepLinkData", "Lby9d0b1/AAnYcst;", "Lby9d0b1/AAnYcst;", "resultLauncher", "gmzPK", "Z", "isH5Launched", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankFlowActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isH5Launched;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public DeepLinkData deepLinkData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AAnYcst resultLauncher = registerForActivityResult(new JQAVH(), new by9d0b1.MY3jR() { // from class: H8.MY3jR
        @Override // by9d0b1.MY3jR
        public final void eszJ2B0a(Object obj) {
            BankFlowActivity.kbvYIwF(this.eszJ2B0a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PNhZ1c.MY3jR {
        public MY3jR() {
        }

        @Override // G8.PNhZ1c.MY3jR
        public void a() {
            BankFlowActivity.this.e();
        }

        @Override // G8.PNhZ1c.MY3jR
        public void b() {
            BankFlowActivity.this.startActivity(new Intent(BankFlowActivity.this, (Class<?>) RootedDeviceActivity.class));
            BankFlowActivity.this.finish();
        }

        @Override // G8.PNhZ1c.MY3jR
        public void c() {
            BankFlowActivity.this.g();
        }
    }

    public static final void kbvYIwF(BankFlowActivity bankFlowActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() != -1) {
            bankFlowActivity.finish();
            return;
        }
        Intent data = result.getData();
        if (data == null || !data.getBooleanExtra(PaymentBankConstants.PB_NEW_ACCOUNT_FLOW, false)) {
            bankFlowActivity.b();
        } else {
            bankFlowActivity.a(data.getIntExtra(PaymentBankConstants.PB_PAGE, 0), data.getStringExtra(PaymentBankConstants.PB_ACCOUNT_STATUS));
        }
    }

    public static /* synthetic */ void nimiGA(BankFlowActivity bankFlowActivity, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        bankFlowActivity.b(str);
    }

    public final void a(String featureType) {
        if (StringsKt.equals(featureType, "manage_debit", true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_BLOCK_PDC_PERMANENTLY, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FD_PREOJECTION, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FD_INTEREST_CERT, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_TDS_CERTIFICATE, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FORM_15, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FD_BREAK, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FD_INTEREST_TABLE, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FD_BENEFITS, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FD_PASSBOOK, true) || StringsKt.equals(featureType, "fixed_deposit", true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_CREATE_FD, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_WITHDRAW_CASH_NEARBY, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_DC_PAYMENT_SETTINGS, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_ADD_MONEY_PPBL, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_DBT, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_CHANGE_ATM_PIN, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_REQUEST_AGAIN_ATM, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_CB_MENU, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_AUTOMATIC_PAYMENTS, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_CREATE_CIF, true) || StringsKt.equals(featureType, "track_atm_order", true) || StringsKt.equals(featureType, "request_atm", true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FGT_ATM_PIN, true) || StringsKt.equals(featureType, "manage_debit", true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_SAVING_ACCOUNT_PASSBOOK, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_NACH_MANDATE, true) || StringsKt.equals(featureType, PaymentBankConstants.FEATURE_ALTER_NOMINEE, true) || StringsKt.equals(featureType, "bank_landing", true) || StringsKt.equals(featureType, PaymentBankConstants.SAVING_ACC, true) || StringsKt.equals(featureType, PaymentBankConstants.SAVING_ACC_INFO, true)) {
            i();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.BANK_BASE, true)) {
            k();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.ACTION_SET_PASSCODE, true)) {
            xnFvJEz();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.ACTION_ENTER_PASSCODE, true)) {
            l();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.FEATURE_FGT_PSCD_CLICKED, true)) {
            xINpNt2d();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.ACTION_CHANGE_PASSCODE, true)) {
            d();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.FEATURE_BNK_CHANGE_PASSCODE, true)) {
            d();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.FEATURE_BANK_ACC_OPENED, true)) {
            h();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.FEATURE_ADD_PAN, true)) {
            i2VlO();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.FEATURE_ADD_AADHAR, true)) {
            f();
            return;
        }
        if (StringsKt.equals(featureType, PaymentBankConstants.FEATURE_UPGRADE_KYC, true)) {
            n();
            finish();
            return;
        }
        if (StringsKt.equals(featureType, "activate_pdc", true)) {
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            if (!hicDZW.qLLw0g()) {
                i();
                return;
            }
            Bundle bundle = new Bundle();
            String qrCodeId = PDCSingletonHolder.getInstance().getQrCodeId();
            bundle.putString("goToScreen", PDCSingletonHolder.getInstance().getGotoScreen());
            bundle.putString("pdc_qrcode_id", qrCodeId);
            hicDZW.eLbhX59K(this, bundle);
            PDCSingletonHolder.getInstance().setGotoScreen(null);
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        if (PaymentsBankHelper.isNullInstance()) {
            super.attachBaseContext(newBase);
        } else {
            super.attachBaseContext(PaymentsBankHelper.getImplListener().getBaseContext(newBase));
        }
        ssvz6b3.MY3jR.eszJ2B0a(this);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b() {
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData != null) {
            Intrinsics.checkNotNull(deepLinkData);
            if (deepLinkData.getMFeatureType() != null) {
                DeepLinkData deepLinkData2 = this.deepLinkData;
                Intrinsics.checkNotNull(deepLinkData2);
                if (StringsKt.equals(deepLinkData2.getMFeatureType(), PaymentBankConstants.BANK_BASE, true)) {
                    nimiGA(this, null, 1, null);
                }
                DeepLinkData deepLinkData3 = this.deepLinkData;
                Intrinsics.checkNotNull(deepLinkData3);
                if (StringsKt.equals(deepLinkData3.getMFeatureType(), PaymentBankConstants.FEATURE_BANK_ACC_REQUESTED, true)) {
                    DeepLinkData deepLinkData4 = this.deepLinkData;
                    Intrinsics.checkNotNull(deepLinkData4);
                    njNibPNp(deepLinkData4);
                } else {
                    DeepLinkData deepLinkData5 = this.deepLinkData;
                    Intrinsics.checkNotNull(deepLinkData5);
                    if (StringsKt.equals(deepLinkData5.getMFeatureType(), "redeem_fd", true)) {
                        i();
                    } else {
                        DeepLinkData deepLinkData6 = this.deepLinkData;
                        Intrinsics.checkNotNull(deepLinkData6);
                        if (StringsKt.equals(deepLinkData6.getMFeatureType(), PaymentBankConstants.FEATURE_FD_BREAK, true)) {
                            i();
                        } else {
                            DeepLinkData deepLinkData7 = this.deepLinkData;
                            Intrinsics.checkNotNull(deepLinkData7);
                            if (StringsKt.equals(PaymentBankConstants.FEATURE_ACTIVATE_DORMANT_ACCOUNT, deepLinkData7.getMFeatureType(), true)) {
                                i();
                            } else {
                                DeepLinkData deepLinkData8 = this.deepLinkData;
                                Intrinsics.checkNotNull(deepLinkData8);
                                String mFeatureType = deepLinkData8.getMFeatureType();
                                Intrinsics.checkNotNull(mFeatureType, "null cannot be cast to non-null type kotlin.String");
                                a(mFeatureType);
                            }
                        }
                    }
                }
            }
        }
        String action = getIntent().getAction();
        Intent intent = getIntent();
        if (intent == null || TextUtils.isEmpty(action)) {
            return;
        }
        if (intent.getBooleanExtra("isResetBankLogin", false)) {
            ytgMq();
        }
        if (action != null) {
            switch (action.hashCode()) {
                case -1715484902:
                    if (action.equals(PaymentBankConstants.ACTION_FORGOT_PASSCODE)) {
                        HicDZW.eszJ2B0a.zPJpxWz(this, new Bundle(), PaymentBankConstants.DEFAULT_FLOW_TYPE_FORGOT_PASSCODE);
                        finish();
                        break;
                    }
                    break;
                case -959322835:
                    if (action.equals(PaymentBankConstants.ACTION_CHANGE_PASSCODE)) {
                        d();
                        break;
                    }
                    break;
                case 307452710:
                    if (action.equals(PaymentBankConstants.ACTION_FD_CREATE_NEW_TASK)) {
                        m();
                        finish();
                        break;
                    }
                    break;
                case 842327227:
                    if (action.equals(PaymentBankConstants.ACTION_SET_PASSCODE)) {
                        intent.setClass(this, AJRSetPasscode.class);
                        intent.setFlags(33554432);
                        startActivity(intent);
                        finish();
                        break;
                    }
                    break;
                case 1450922160:
                    if (action.equals(PaymentBankConstants.ACTION_PASSCODE_ACTIVITY)) {
                        intent.setClass(this, PBEnteringFlowPasscodeActivity.class);
                        intent.setFlags(33554432);
                        intent.putExtra("isLocationPermissionReq", true);
                        startActivity(intent);
                        finish();
                        break;
                    }
                    break;
                case 1979203079:
                    if (action.equals("slfd_from_passbook")) {
                        HicDZW hicDZW = HicDZW.eszJ2B0a;
                        if (hicDZW.uTIfLNK0()) {
                            Bundle bundle = new Bundle();
                            bundle.putString("action", action);
                            if (!C7hy1o.eszJ2B0a) {
                                bundle.putString("isFDLaunchedFromPassbook", "true");
                            }
                            bundle.putString("source", "passbook");
                            hicDZW.zDWsfFRp(this, bundle, "home");
                        }
                        finish();
                        break;
                    }
                    break;
            }
        }
    }

    public final void c() {
        PNhZ1c.eszJ2B0a.osx7Pl0E(this, new MY3jR());
    }

    public final void d() {
        Bundle bundle = new Bundle();
        Uri.Builder builderBuildUpon = Uri.parse(FOuNY.uYRSwDm()).buildUpon();
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        Intrinsics.checkNotNull(builderBuildUpon);
        hicDZW.uYRSwDm(this, bundle, hicDZW.aXYSYCVY(builderBuildUpon, DeeplinkManager.deeplinkSchemaName() + "common_bank?featuretype=without_pass&open_screen=change-passcode", ""));
        finish();
    }

    public final void e() {
        Intent intent = new Intent(this, (Class<?>) RootedDeviceActivity.class);
        intent.putExtra("screenFor", 1);
        startActivity(intent);
        finish();
    }

    public final void f() {
        try {
            IPaymentsBankListener implListener = PaymentsBankHelper.getImplListener();
            DeeplinkManager deeplinkManager = DeeplinkManager.INSTANCE;
            implListener.checkDeepLinking(this, deeplinkManager.getAddAadhaarDeeplink(deeplinkManager.getBankLandingPage(), "bank", false));
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
        }
    }

    public final void fdmP9GD() {
        Bundle bundle = new Bundle();
        PDCSingletonHolder pDCSingletonHolder = PDCSingletonHolder.getInstance();
        if (pDCSingletonHolder.getDeeplink() != null) {
            Uri.Builder builderBuildUpon = Uri.parse(FOuNY.uYRSwDm()).buildUpon();
            if (!IJQvNt.aXYSYCVY(pDCSingletonHolder.getQrCodeId())) {
                String qrCodeId = pDCSingletonHolder.getQrCodeId();
                bundle.putString("pdc_qrcode_id", qrCodeId);
                builderBuildUpon.appendQueryParameter("pdc_qrcode_id", qrCodeId);
            }
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            Intrinsics.checkNotNull(builderBuildUpon);
            hicDZW.uYRSwDm(this, bundle, hicDZW.aXYSYCVY(builderBuildUpon, pDCSingletonHolder.getDeeplink(), ""));
        }
        finish();
    }

    public final void g() {
        if (getIntent() != null && getIntent().hasExtra("EXTRA_DEEP_LINK_DATA")) {
            this.deepLinkData = (DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA");
        }
        Intent intent = getIntent();
        if (intent != null) {
            intent.getAction();
        }
        if (this.deepLinkData != null && PDCSingletonHolder.getInstance().isResetBankLogin()) {
            ytgMq();
        }
        if (getIntent() != null && !TextUtils.isEmpty(getIntent().getAction()) && StringsKt.equals$default(getIntent().getAction(), PaymentBankConstants.ACTION_OPEN_PASSCODE_SCREEN, false, 2, null)) {
            sRtu3PUY();
            return;
        }
        if (getIntent() != null && !TextUtils.isEmpty(getIntent().getAction()) && StringsKt.equals$default(getIntent().getAction(), PaymentBankConstants.ACTION_OPEN_PASSCODE_SCREEN_CONSENT_PPB, false, 2, null)) {
            sRtu3PUY();
            return;
        }
        if (getIntent() != null && !TextUtils.isEmpty(getIntent().getAction()) && StringsKt.equals$default(getIntent().getAction(), PaymentBankConstants.ACTION_TWO_FA_FLOW_PHASE_TWO, false, 2, null)) {
            u();
            return;
        }
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData != null) {
            Intrinsics.checkNotNull(deepLinkData);
            if (deepLinkData.getMFeatureType() != null) {
                DeepLinkData deepLinkData2 = this.deepLinkData;
                Intrinsics.checkNotNull(deepLinkData2);
                if (StringsKt.equals(deepLinkData2.getMFeatureType(), PaymentBankConstants.FEATURE_PREPAID_CARD, true)) {
                    s();
                    return;
                }
            }
        }
        DeepLinkData deepLinkData3 = this.deepLinkData;
        if (deepLinkData3 != null) {
            Intrinsics.checkNotNull(deepLinkData3);
            if (deepLinkData3.getMFeatureType() != null) {
                DeepLinkData deepLinkData4 = this.deepLinkData;
                Intrinsics.checkNotNull(deepLinkData4);
                if (StringsKt.equals(deepLinkData4.getMFeatureType(), PaymentBankConstants.FEATURE_WITHOUT_PASS, true)) {
                    fdmP9GD();
                    return;
                }
            }
        }
        DeepLinkData deepLinkData5 = this.deepLinkData;
        if (deepLinkData5 != null) {
            Intrinsics.checkNotNull(deepLinkData5);
            if (deepLinkData5.getMFeatureType() != null) {
                DeepLinkData deepLinkData6 = this.deepLinkData;
                Intrinsics.checkNotNull(deepLinkData6);
                if (StringsKt.equals(deepLinkData6.getMFeatureType(), PaymentBankConstants.FEATURE_OUTWARD_REMITTANCE, true)) {
                    o();
                    return;
                }
            }
        }
        if (vo5p9AUA()) {
            return;
        }
        j();
    }

    public final void h() {
        nimiGA(this, null, 1, null);
    }

    public final void i() {
        Intent intent = new Intent(this, (Class<?>) BankTabActivity.class);
        intent.putExtra("resultant fragment type", "bank");
        boolean z10 = false;
        if (getIntent() != null ? getIntent().getBooleanExtra(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE, false) : false) {
            PhoenixManager phoenixManager = PhoenixManager.INSTANCE;
            if (phoenixManager.getLastOpenedAppUniqueId() != null && Intrinsics.areEqual(phoenixManager.getLastOpenedAppUniqueId(), HicDZW.eszJ2B0a.eszJ2B0a())) {
                z10 = true;
            }
        }
        intent.putExtra(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE, z10);
        startActivity(intent);
        finish();
    }

    public final void i2VlO() {
        try {
            IPaymentsBankListener implListener = PaymentsBankHelper.getImplListener();
            DeeplinkManager deeplinkManager = DeeplinkManager.INSTANCE;
            implListener.checkDeepLinking(this, deeplinkManager.getAddPanDeeplink(deeplinkManager.getBankLandingPage(), "bank", false));
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
        }
    }

    public final void j() {
        this.resultLauncher.aXYSYCVY(new Intent(this, (Class<?>) BankStatusCheckingActivity.class));
    }

    public final void k() {
        nimiGA(this, null, 1, null);
    }

    public final void l() {
        finish();
    }

    public final void ldrPnFf5(DeeplinkManager.DeeplinkData deeplinkData) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        if (TextUtils.isEmpty(deeplinkData.getActionType()) || TextUtils.isEmpty(deeplinkData.getAction())) {
            return;
        }
        String actionType = deeplinkData.getActionType();
        if (actionType != null) {
            lowerCase = actionType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "webpage")) {
            PBWebViewActivity.INSTANCE.launchWebPage(this, deeplinkData.getAction(), getString(YcaGN.paytm_payments_bank));
        } else if (Intrinsics.areEqual(lowerCase, "h5")) {
            HicDZW.eszJ2B0a.uYRSwDm(this, new Bundle(), deeplinkData.getAction());
        }
    }

    public final void m() {
        int i10;
        if (PDCSingletonHolder.getInstance().getH5CallBack() instanceof HUwff) {
            if (getIntent().hasExtra("status")) {
                Bundle extras = getIntent().getExtras();
                Intrinsics.checkNotNull(extras);
                i10 = extras.getInt("status");
            } else {
                i10 = 3;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("status", i10);
            PDCSingletonHolder.getInstance().getH5CallBack().eszJ2B0a(bundle);
        }
    }

    public final void n() {
        try {
            PaymentsBankHelper.getImplListener().checkDeepLinking(this, DeeplinkManager.INSTANCE.getUpgradeKycDeeplink(DeeplinkManager.deeplinkSchemaName() + "payment_bank?open_screen=bank_kyc_status_screen", "bank", false, false));
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
        }
    }

    public final void njNibPNp(DeepLinkData deepLinkData) {
        nimiGA(this, null, 1, null);
    }

    public final void o() {
        Bundle bundle = new Bundle();
        PDCSingletonHolder pDCSingletonHolder = PDCSingletonHolder.getInstance();
        if (pDCSingletonHolder.getDeeplink() != null) {
            Uri.Builder builderBuildUpon = Uri.parse(FOuNY.oZ7qYn()).buildUpon();
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            Intrinsics.checkNotNull(builderBuildUpon);
            HicDZW.oZ7qYn(hicDZW, this, bundle, hicDZW.aXYSYCVY(builderBuildUpon, pDCSingletonHolder.getDeeplink(), ""), null, Boolean.FALSE, false, null, 104, null);
        }
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1234) {
            if (resultCode == -1) {
                setResult(-1, data);
            }
            finish();
        } else {
            if (requestCode != 9856) {
                return;
            }
            if (resultCode == -1) {
                setResult(-1, data);
            }
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(QLaNltKD.activity_bank_flow);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        PBUtils.INSTANCE.setEventsOnly("screen_opened: 1st time: " + (!PNhZ1c.eszJ2B0a.rJCQt16()), "BankFlowActivity");
        c();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            if (!this.isH5Launched || isDestroyed() || isFinishing()) {
                return;
            }
            finish();
        } catch (Exception unused) {
        }
    }

    public final void s() {
        Bundle bundle = new Bundle();
        PDCSingletonHolder pDCSingletonHolder = PDCSingletonHolder.getInstance();
        if (pDCSingletonHolder.getDeeplink() != null) {
            Uri.Builder builderBuildUpon = Uri.parse(FOuNY.zPJpxWz()).buildUpon();
            if (!IJQvNt.aXYSYCVY(pDCSingletonHolder.getQrCodeId())) {
                String qrCodeId = pDCSingletonHolder.getQrCodeId();
                bundle.putString("pdc_qrcode_id", qrCodeId);
                builderBuildUpon.appendQueryParameter("pdc_qrcode_id", qrCodeId);
            }
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            Intrinsics.checkNotNull(builderBuildUpon);
            hicDZW.uYRSwDm(this, bundle, hicDZW.aXYSYCVY(builderBuildUpon, pDCSingletonHolder.getDeeplink(), ""));
        }
        finish();
    }

    public final void sRtu3PUY() {
        Intent intent = new Intent();
        intent.setClass(this, PBWalletPassBookBridgeActivity.class);
        intent.setFlags(33554432);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        startActivity(intent);
        finish();
    }

    public final void u() {
        new com.paytmbank.paymentsBank.twofa.MY3jR(this, "bank_auth_cred_v2").i();
    }

    public final boolean vo5p9AUA() {
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData == null) {
            return false;
        }
        Intrinsics.checkNotNull(deepLinkData);
        if (TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
            return false;
        }
        DeeplinkManager deeplinkManager = DeeplinkManager.INSTANCE;
        DeepLinkData deepLinkData2 = this.deepLinkData;
        Intrinsics.checkNotNull(deepLinkData2);
        String mDeepLinkUrl = deepLinkData2.getMDeepLinkUrl();
        Intrinsics.checkNotNull(mDeepLinkUrl);
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("bank_bypass_deeplink");
        if (stringFromGTM == null) {
            stringFromGTM = "";
        }
        DeeplinkManager.DeeplinkData deeplinkDataIsDeeplinkValid = deeplinkManager.isDeeplinkValid(mDeepLinkUrl, stringFromGTM);
        if (deeplinkDataIsDeeplinkValid == null) {
            return false;
        }
        ldrPnFf5(deeplinkDataIsDeeplinkValid);
        finish();
        return true;
    }

    public final void xINpNt2d() {
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        if (hicDZW.rJCQt16()) {
            hicDZW.zPJpxWz(this, new Bundle(), PaymentBankConstants.DEFAULT_FLOW_TYPE_FORGOT_PASSCODE);
            finish();
        }
    }

    public final void xnFvJEz() {
        startActivity(new Intent(this, (Class<?>) AJRSetPasscode.class));
        finish();
    }

    public final void ytgMq() {
        PDCSingletonHolder.getInstance().setResetBankLogin(false);
        C7hy1o.eszJ2B0a = false;
    }

    public final void b(String accountStatus) {
        PaymentsBankHelper.getImplListener().checkDeepLinking(this, FOuNY.eTQUrp() ? FOuNY.zDWsfFRp(accountStatus) : FOuNY.aXYSYCVY(accountStatus));
        finish();
    }

    public final void a(int extraDefaultFrame, String isaStatus) {
        b(isaStatus);
    }
}
