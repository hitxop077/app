package com.paytmbank.paymentsBank.activity;

import G8.BgOcqi;
import G8.Db8eU7XV;
import G8.EY5bX;
import G8.FOuNY;
import G8.FsJiNjAN;
import G8.Gyx10a;
import G8.I1KGSb0S;
import G8.O0DWnU;
import G8.PGzD6265;
import G8.QLaNltKD;
import G8.UjGBKKw;
import G8.YcaGN;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import androidx.activity.ZKBAd;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.GU39Hcg;
import com.paytmbank.paymentsBank.U080F;
import com.paytmbank.paymentsBank.activity.BankTabActivity;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.paymentsBank.v;
import com.paytmbank.paymentsBank.w;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\tH\u0014¢\u0006\u0004\b \u0010\u0005J\u0019\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\t2\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0005J\u0019\u0010,\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*H\u0014¢\u0006\u0004\b,\u0010-J)\u00103\u001a\u00020\t2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\b\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0014¢\u0006\u0004\b5\u0010\u0005R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010C\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010\u001aR\u0016\u0010E\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010DR\u0016\u0010G\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\"\u0010N\u001a\u00020H8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010DR\u0016\u0010V\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010DR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Lcom/paytmbank/paymentsBank/activity/BankTabActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytmbank/paymentsBank/pblibalias/BankBaseActivity;", "LG8/I1KGSb0S;", "<init>", "()V", "Landroid/net/ConnectivityManager$NetworkCallback;", "qLTwSRg", "()Landroid/net/ConnectivityManager$NetworkCallback;", "", "d", "jac3rpKK", "k", "", "unpHX", "()Z", "xINpNt2d", "j", "o", "tEbMphw", "n", SFMiYa.CHANNELS_MERCHANT_TYPE, "e", "", "msg", "b", "(Ljava/lang/String;)V", "Landroid/content/DialogInterface;", "dialog", "kbvYIwF", "(Landroid/content/DialogInterface;)V", "onStart", "onStop", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "isFromCache", "showGrantLocView", "ivfTYNl", "(ZZ)V", "c", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "Lcom/paytmbank/paymentsBank/v;", "njNibPNp", "Lcom/paytmbank/paymentsBank/v;", "ytgMq", "()Lcom/paytmbank/paymentsBank/v;", "gmzPK", "(Lcom/paytmbank/paymentsBank/v;)V", "bankTabPassCodeViewModel", "vo5p9AUA", "Ljava/lang/String;", "nhkrxQ", "()Ljava/lang/String;", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "currentLanguage", "Z", "isTbJCheckEnable", "zYD7SXW6", "isKeyBrdAlertShown", "LG8/Db8eU7XV;", "LG8/Db8eU7XV;", "c7YX1WU9", "()LG8/Db8eU7XV;", "z4RQA", "(LG8/Db8eU7XV;)V", "locationUtils", "Landroidx/fragment/app/Fragment;", "fdmP9GD", "Landroidx/fragment/app/Fragment;", "loaderFragment", "vskcqLTQ", "isReceiverRegistered", "pz7TsV", "isOpenWifiEnabled", "Landroid/net/ConnectivityManager;", "dNE3s", "Landroid/net/ConnectivityManager;", "connectivityManager", "i2VlO", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankTabActivity extends PaytmActivity implements I1KGSb0S {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Fragment loaderFragment;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isTbJCheckEnable;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ConnectivityManager.NetworkCallback networkCallback;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public v bankTabPassCodeViewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isOpenWifiEnabled;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String currentLanguage;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isReceiverRegistered;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Db8eU7XV locationUtils;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isKeyBrdAlertShown;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd {
        public AAnYcst() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            BankTabActivity.this.m();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ConnectivityManager.NetworkCallback {
        public MY3jR() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            BankTabActivity.this.d();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements FsJiNjAN {
        public RFQ3AA8() {
        }

        @Override // G8.FsJiNjAN
        public void a(boolean z10) {
            if (!z10 || BankTabActivity.this.isKeyBrdAlertShown) {
                return;
            }
            BankTabActivity.this.isKeyBrdAlertShown = true;
            BgOcqi.eszJ2B0a.osx7Pl0E(BankTabActivity.this, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: H8.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                BankTabActivity.sRtu3PUY(this.njNibPNp);
            }
        }, 100L);
    }

    public static final void fdmP9GD(BankTabActivity bankTabActivity, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNull(dialogInterface);
        bankTabActivity.kbvYIwF(dialogInterface);
    }

    private final void j() {
        getOnBackPressedDispatcher().rjljd6i(this, new AAnYcst());
    }

    private final void jac3rpKK() {
        ytgMq().hdY4U1I().observe(this, new RNKsLmd() { // from class: H8.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                BankTabActivity.njNibPNp(this.njNibPNp, (U080F) obj);
            }
        });
    }

    private final void k() {
        if (this.loaderFragment != null) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Fragment fragment = this.loaderFragment;
            Intrinsics.checkNotNull(fragment);
            uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
        }
    }

    public static final void ldrPnFf5(BankTabActivity bankTabActivity, DialogInterface dialogInterface, int i10) {
        bankTabActivity.ytgMq().mdZSo("BankTabActivity");
        Intrinsics.checkNotNull(dialogInterface);
        bankTabActivity.kbvYIwF(dialogInterface);
    }

    public static final void njNibPNp(BankTabActivity bankTabActivity, U080F u080f) {
        if (u080f != null) {
            Objects.toString(u080f.eLbhX59K());
            if (u080f.eLbhX59K() == G8.U080F.SUCCESS) {
                Object objEszJ2B0a = u080f.eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.bankCommon.data.bankscope.mode.tokengeneration.ValidateTokenApiResponse");
                PGzD6265 pGzD6265 = (PGzD6265) objEszJ2B0a;
                Integer responseCode = pGzD6265.getResponseCode();
                if (responseCode != null && responseCode.intValue() == 200) {
                    bankTabActivity.finish();
                    return;
                }
                String message = pGzD6265.getMessage();
                if (message == null) {
                    message = bankTabActivity.getString(YcaGN.some_went_wrong);
                    Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                }
                Lx1jI.iu8f9oI(bankTabActivity, bankTabActivity.getString(YcaGN.error), message);
                return;
            }
            if (u080f.eLbhX59K() == G8.U080F.ERROR) {
                String string = bankTabActivity.getString(YcaGN.some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if ((u080f.aXYSYCVY() instanceof PBNetworkCustomError) && u080f.aXYSYCVY() != null) {
                    Throwable thAXYSYCVY = u080f.aXYSYCVY();
                    Intrinsics.checkNotNull(thAXYSYCVY, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                    if (((PBNetworkCustomError) thAXYSYCVY).getAlertMessage() != null) {
                        Throwable thAXYSYCVY2 = u080f.aXYSYCVY();
                        Intrinsics.checkNotNull(thAXYSYCVY2, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                        string = ((PBNetworkCustomError) thAXYSYCVY2).getAlertMessage();
                        Intrinsics.checkNotNull(string);
                    }
                }
                Lx1jI.iu8f9oI(bankTabActivity, bankTabActivity.getString(YcaGN.error), string);
            }
        }
    }

    public static final void sRtu3PUY(BankTabActivity bankTabActivity) {
        if (bankTabActivity.isFinishing() || bankTabActivity.isDestroyed() || !PBUtils.INSTANCE.isOpenWifi(false)) {
            return;
        }
        BgOcqi.eszJ2B0a.rjljd6i(false);
    }

    private final boolean unpHX() {
        return (fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_FINE_LOCATION") == 0 && fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
    }

    private final boolean xINpNt2d() {
        return fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentLanguage = str;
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

    @Override // G8.I1KGSb0S
    public void b() {
        k();
        n();
    }

    @Override // G8.I1KGSb0S
    public void c() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int i10 = O0DWnU.container;
        Fragment fragmentYRhi0ouT = supportFragmentManager.yRhi0ouT(i10);
        if (fragmentYRhi0ouT != null) {
            boolean z10 = fragmentYRhi0ouT instanceof EY5bX;
        }
        this.loaderFragment = new EY5bX();
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        Fragment fragment = this.loaderFragment;
        Intrinsics.checkNotNull(fragment);
        uvR31TdRtsRj.oyaOvpOs(i10, fragment).qLLw0g();
    }

    public final Db8eU7XV c7YX1WU9() {
        Db8eU7XV db8eU7XV = this.locationUtils;
        if (db8eU7XV != null) {
            return db8eU7XV;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationUtils");
        return null;
    }

    public final void e() {
        PDCSingletonHolder pDCSingletonHolder = PDCSingletonHolder.getInstance();
        pDCSingletonHolder.setGotoScreen(null);
        pDCSingletonHolder.setDeeplink(null);
    }

    public final void gmzPK(v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "<set-?>");
        this.bankTabPassCodeViewModel = vVar;
    }

    @Override // G8.I1KGSb0S
    public void ivfTYNl(boolean isFromCache, boolean showGrantLocView) {
        k();
        String strH50zL1N = Lx1jI.h50zL1N(this);
        String strSxIF4R1 = Lx1jI.sxIF4R1(this);
        if (!(TextUtils.isEmpty(strH50zL1N) && TextUtils.isEmpty(strSxIF4R1)) && ((isFromCache || !unpHX()) && !showGrantLocView)) {
            n();
        } else {
            getSupportFragmentManager().rtsRj().n84TFkA9(O0DWnU.container, G8.RNKsLmd.INSTANCE.eszJ2B0a(), Db8eU7XV.sRtu3PUY.eszJ2B0a()).qLLw0g();
        }
    }

    public final void kbvYIwF(DialogInterface dialog) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        dialog.dismiss();
    }

    public final void m() {
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(O0DWnU.container);
        if (fragmentYRhi0ouT == null || !(fragmentYRhi0ouT instanceof w)) {
            if (fragmentYRhi0ouT == null || !(fragmentYRhi0ouT instanceof G8.RNKsLmd)) {
                b("on_backpressed");
                return;
            }
            PBUtils.INSTANCE.setEvents("location_back_clicked", "GrantPermissionFragment");
            e();
            finish();
            return;
        }
        View view = ((w) fragmentYRhi0ouT).getView();
        ScrollView scrollView = view != null ? (ScrollView) view.findViewById(O0DWnU.fragment_enter_passcode_lyt) : null;
        if (scrollView == null || scrollView.getVisibility() != 0) {
            b("tab_passcode");
            return;
        }
        PBUtils.INSTANCE.setEvents("passcode_login_back_clicked", "BankTabPasscodeFragment");
        e();
        finish();
    }

    public final void n() {
        w wVar = new w();
        Bundle bundle = new Bundle();
        bundle.putInt(PaymentBankConstants.REDIRECT_TO, 100);
        bundle.putBoolean(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE, getIntent().getBooleanExtra(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE, false));
        bundle.putBoolean(PaymentBankConstants.EXTRA_IS_PPB_LOGIN_FLOW, true);
        wVar.setArguments(bundle);
        getSupportFragmentManager().rtsRj().oyaOvpOs(O0DWnU.container, wVar).qLLw0g();
    }

    public final String nhkrxQ() {
        String str = this.currentLanguage;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentLanguage");
        return null;
    }

    public final void o() {
        try {
            if (this.isOpenWifiEnabled) {
                ConnectivityManager connectivityManager = this.connectivityManager;
                if (connectivityManager != null) {
                    connectivityManager.registerDefaultNetworkCallback(qLTwSRg());
                }
                this.isReceiverRegistered = true;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1) {
            if (requestCode == 112 && resultCode == -1) {
                String strELbhX59K = p497q7.BgOcqi.eLbhX59K(PaymentsBankHelper.getImplListener().getApplicationContext());
                Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getLanguage(...)");
                String strNhkrxQ = nhkrxQ();
                if (strNhkrxQ == null || strNhkrxQ.length() == 0 || !(strELbhX59K.length() == 0 || StringsKt.equals(strELbhX59K, nhkrxQ(), true))) {
                    Intent intent = new Intent(this, PaymentsBankHelper.getImplListener().getMainActivityClass());
                    intent.setFlags(268468224);
                    startActivity(intent);
                    finish();
                    return;
                }
                return;
            }
            return;
        }
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(Db8eU7XV.sRtu3PUY.eszJ2B0a());
        G8.RNKsLmd rNKsLmd = fragmentIQPti instanceof G8.RNKsLmd ? (G8.RNKsLmd) fragmentIQPti : null;
        if (rNKsLmd != null) {
            Db8eU7XV db8eU7XVK1LND7E1 = rNKsLmd.k1LND7E1();
            if (db8eU7XVK1LND7E1 != null) {
                db8eU7XVK1LND7E1.zDWsfFRp(requestCode, resultCode, data);
                return;
            }
            return;
        }
        c7YX1WU9().zDWsfFRp(requestCode, resultCode, data);
        this.loaderFragment = new EY5bX();
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        int i10 = O0DWnU.container;
        Fragment fragment = this.loaderFragment;
        Intrinsics.checkNotNull(fragment);
        uvR31TdRtsRj.oyaOvpOs(i10, fragment).qLLw0g();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        PBUtils.INSTANCE.checkAndDisableScreenRecording(this);
        super.onCreate(savedInstanceState);
        j();
        setContentView(QLaNltKD.activity_bank_tab_acticity);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        if (!xINpNt2d()) {
            BankSharedPrefs.INSTANCE.setLocationCount(this, 1);
        }
        this.isTbJCheckEnable = FOuNY.c1pvtY();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        z4RQA(new Db8eU7XV(this, Boolean.TRUE));
        this.isOpenWifiEnabled = FOuNY.bsO5Vo();
        Object systemService = getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        if (xINpNt2d() && this.locationUtils != null && Db8eU7XV.sRtu3PUY.zDWsfFRp(this)) {
            c7YX1WU9().sMxPLer();
        } else {
            ivfTYNl(false, true);
        }
        GU39Hcg.MY3jR mY3jR = GU39Hcg.eLbhX59K;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        gmzPK((v) new KpPYc30(this, mY3jR.aXYSYCVY(application)).eszJ2B0a(v.class));
        jac3rpKK();
        a(p497q7.BgOcqi.eLbhX59K(PaymentsBankHelper.getImplListener().getApplicationContext()));
        BgOcqi bgOcqi = BgOcqi.eszJ2B0a;
        if (bgOcqi.zPJpxWz()) {
            bgOcqi.oZ7qYn(this, new RFQ3AA8());
        }
        if (this.isTbJCheckEnable) {
            findViewById(O0DWnU.container).setFilterTouchesWhenObscured(true);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        tEbMphw();
        if (this.loaderFragment != null) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Fragment fragment = this.loaderFragment;
            Intrinsics.checkNotNull(fragment);
            uvR31TdRtsRj.rtsRj(fragment).qLLw0g();
        }
        super.onDestroy();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        o();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        tEbMphw();
        super.onStop();
    }

    public final ConnectivityManager.NetworkCallback qLTwSRg() {
        MY3jR mY3jR = new MY3jR();
        this.networkCallback = mY3jR;
        Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type android.net.ConnectivityManager.NetworkCallback");
        return mY3jR;
    }

    public final void tEbMphw() {
        ConnectivityManager connectivityManager;
        try {
            if (this.isReceiverRegistered) {
                this.isReceiverRegistered = false;
                ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
                if (networkCallback == null || (connectivityManager = this.connectivityManager) == null) {
                    return;
                }
                connectivityManager.unregisterNetworkCallback(networkCallback);
            }
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
        }
    }

    public final v ytgMq() {
        v vVar = this.bankTabPassCodeViewModel;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bankTabPassCodeViewModel");
        return null;
    }

    public final void z4RQA(Db8eU7XV db8eU7XV) {
        Intrinsics.checkNotNullParameter(db8eU7XV, "<set-?>");
        this.locationUtils = db8eU7XV;
    }

    public final void b(String msg) {
        String simpleName = Reflection.getOrCreateKotlinClass(BankTabActivity.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        PBUtils.INSTANCE.setEventsOnly("native_logout_called from" + msg, simpleName);
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        String string = getString(YcaGN.pb_are_sure_logout_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mY3jR.osx7Pl0E(string);
        mY3jR.aXYSYCVY(true);
        mY3jR.setPositiveButton(YcaGN.pb_home_logout_from_bank_btn_txt, new DialogInterface.OnClickListener() { // from class: H8.LNd998w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                BankTabActivity.ldrPnFf5(this.njNibPNp, dialogInterface, i10);
            }
        });
        mY3jR.setNegativeButton(YcaGN.pb_home_cancel_from_bank_btn_txt, new DialogInterface.OnClickListener() { // from class: H8.N1vNRFSd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                BankTabActivity.fdmP9GD(this.njNibPNp, dialogInterface, i10);
            }
        });
        if (isFinishing() || isDestroyed()) {
            return;
        }
        mY3jR.uYRSwDm();
    }
}
