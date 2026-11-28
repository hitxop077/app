package net.one97.paytm.passbook.hideunhidetxn.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.base.BaseActivity;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042 \b\u0002\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0006j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u00072\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0003R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR)\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lnet/one97/paytm/passbook/hideunhidetxn/ui/AuthScreen;", "Lnet/one97/paytm/passbook/base/BaseActivity;", "<init>", "()V", "", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "screen", "", "xDFeab8G", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isComingFromSettingScreen", "ytgMq", "(Z)V", "isBiometricAvailable", "tEbMphw", "dUMDR3", "iKLSkMU1", "utI2b6", "Lkh/MY3jR;", "njNibPNp", "Lkotlin/Lazy;", "unpHX", "()Lkh/MY3jR;", "binding", "", "vo5p9AUA", "jac3rpKK", "()Ljava/util/Map;", "deeplinkQuery", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "gmzPK", "Lby9d0b1/AAnYcst;", "enrollBiometricLauncher", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthScreen extends BaseActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthScreen.sRtu3PUY(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy deeplinkQuery = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthScreen.nhkrxQ(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst enrollBiometricLauncher = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.RFQ3AA8
        @Override // by9d0b1.MY3jR
        public final void eszJ2B0a(Object obj) {
            AuthScreen.c7YX1WU9(this.eszJ2B0a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.biometric.N1vNRFSd.MY3jR {
        public MY3jR() {
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationError(int i10, CharSequence errString) {
            Intrinsics.checkNotNullParameter(errString, "errString");
            super.onAuthenticationError(i10, errString);
            AuthScreen.this.unpHX().gmzPK.setText(AuthScreen.this.getString(net.one97.paytm.passbook.Gyx10a.pb_verify));
            LottieAnimationView loaderVerifyButton = AuthScreen.this.unpHX().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(loaderVerifyButton, "loaderVerifyButton");
            UvR31Td.eLbhX59K(loaderVerifyButton, false);
            AuthScreen.qfNLGfG(AuthScreen.this, "hidden_payments_verify_clicked", CollectionsKt.arrayListOf("failed"), null, 4, null);
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            AuthScreen.this.unpHX().gmzPK.setText(AuthScreen.this.getString(net.one97.paytm.passbook.Gyx10a.pb_verify));
            LottieAnimationView loaderVerifyButton = AuthScreen.this.unpHX().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(loaderVerifyButton, "loaderVerifyButton");
            UvR31Td.eLbhX59K(loaderVerifyButton, false);
            AuthScreen.qfNLGfG(AuthScreen.this, "hidden_payments_verify_clicked", CollectionsKt.arrayListOf("failed"), null, 4, null);
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationSucceeded(androidx.biometric.N1vNRFSd.AAnYcst result) {
            Intrinsics.checkNotNullParameter(result, "result");
            AuthScreen.this.unpHX().gmzPK.setText("");
            LottieAnimationView loaderVerifyButton = AuthScreen.this.unpHX().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(loaderVerifyButton, "loaderVerifyButton");
            UvR31Td.eLbhX59K(loaderVerifyButton, true);
            RNKsLmd.eszJ2B0a.jQ1un5PA(true);
            Toast.makeText(AuthScreen.this.getApplicationContext(), AuthScreen.this.getString(net.one97.paytm.passbook.Gyx10a.pb_authentication_succeeded), 0).show();
            AuthScreen.this.utI2b6();
            AuthScreen.qfNLGfG(AuthScreen.this, "hidden_payments_verify_clicked", result.eszJ2B0a() == 1 ? CollectionsKt.arrayListOf("success", "DEVICE_CREDENTIAL") : CollectionsKt.arrayListOf("success", "BIOMETRIC"), null, 4, null);
            super.onAuthenticationSucceeded(result);
        }
    }

    public static final void c7YX1WU9(AuthScreen authScreen, ActivityResult it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() != -1) {
            authScreen.ytgMq(true);
        } else {
            vzUOf(authScreen, false, 1, null);
            qfNLGfG(authScreen, "hidden_payments_verify_setup_clicked", CollectionsKt.arrayListOf("success"), null, 4, null);
        }
    }

    public static final void gWHlGdCk(AuthScreen authScreen, View view) {
        qfNLGfG(authScreen, "hidden_payments_verify_setup_clicked", CollectionsKt.arrayListOf("setup_later"), null, 4, null);
        authScreen.finish();
    }

    public static final void jjhZYMmG(AuthScreen authScreen, View view) {
        authScreen.finish();
    }

    public static final Map nhkrxQ(AuthScreen authScreen) {
        String stringExtra;
        Intent intent = authScreen.getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("deeplinkQuery")) == null) {
            stringExtra = "";
        }
        if ((stringExtra.length() > 0 ? stringExtra : null) != null) {
            return RNKsLmd.eszJ2B0a.sgCXktTD(stringExtra);
        }
        return null;
    }

    public static /* synthetic */ void qLTwSRg(AuthScreen authScreen, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        authScreen.ytgMq(z10);
    }

    public static /* synthetic */ void qfNLGfG(AuthScreen authScreen, String str, ArrayList arrayList, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        if ((i10 & 4) != 0) {
            str2 = "/uth_search_filter/hidden_payments";
        }
        authScreen.xDFeab8G(str, arrayList, str2);
    }

    public static final void rNBr2J6(AuthScreen authScreen, View view) {
        authScreen.dUMDR3();
    }

    public static final p324kh.MY3jR sRtu3PUY(AuthScreen authScreen) {
        p324kh.MY3jR mY3jRELbhX59K = p324kh.MY3jR.eLbhX59K(authScreen.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "inflate(...)");
        return mY3jRELbhX59K;
    }

    public static final void tsE7SX(AuthScreen authScreen, View view) {
        authScreen.iKLSkMU1();
    }

    public static /* synthetic */ void vzUOf(AuthScreen authScreen, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        authScreen.tEbMphw(z10);
    }

    private final void xDFeab8G(String action, ArrayList labels, String screen) {
        CuakH3s9.eszJ2B0a.eszJ2B0a(this, "uth_passbook", action, labels, null, screen, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void dUMDR3() {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                this.enrollBiometricLauncher.aXYSYCVY(new Intent("android.settings.SECURITY_SETTINGS"));
                return;
            }
            Intent intent = new Intent("android.settings.BIOMETRIC_ENROLL");
            intent.putExtra("android.provider.extra.BIOMETRIC_AUTHENTICATORS_ALLOWED", 33023);
            if (intent.resolveActivity(getPackageManager()) != null) {
                this.enrollBiometricLauncher.aXYSYCVY(intent);
            } else {
                this.enrollBiometricLauncher.aXYSYCVY(new Intent("android.settings.SECURITY_SETTINGS"));
            }
        } catch (Exception unused) {
            this.enrollBiometricLauncher.aXYSYCVY(new Intent("android.settings.SECURITY_SETTINGS"));
        }
    }

    public final void iKLSkMU1() {
        androidx.biometric.N1vNRFSd.LNd998w lNd998wEszJ2B0a = new androidx.biometric.N1vNRFSd.LNd998w.MY3jR().dUI84(getString(net.one97.paytm.passbook.Gyx10a.pb_unlock_hidden_transactions)).osx7Pl0E(getString(net.one97.paytm.passbook.Gyx10a.pb_to_auth_msg)).aXYSYCVY(33023).eLbhX59K(false).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(lNd998wEszJ2B0a, "build(...)");
        new androidx.biometric.N1vNRFSd(this, fc6oya3h.RFQ3AA8.rjljd6i(this), new MY3jR()).aXYSYCVY(lNd998wEszJ2B0a);
    }

    public final Map jac3rpKK() {
        return (Map) this.deeplinkQuery.getValue();
    }

    @Override // net.one97.paytm.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(unpHX().getRoot());
        qLTwSRg(this, false, 1, null);
        unpHX().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthScreen.gWHlGdCk(this.njNibPNp, view);
            }
        });
        unpHX().xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthScreen.jjhZYMmG(this.njNibPNp, view);
            }
        });
        RNKsLmd.eszJ2B0a.rE2D9ww(this, GTMLoader.eszJ2B0a.ksKCnVS(), (LinearLayoutCompat) findViewById(net.one97.paytm.passbook.U080F.uth_footer), (AppCompatImageView) findViewById(net.one97.paytm.passbook.U080F.iv_uth_footer));
    }

    public final void tEbMphw(boolean isBiometricAvailable) {
        String str;
        String str2;
        if (RNKsLmd.eszJ2B0a.sxIF4R1()) {
            iKLSkMU1();
        }
        String str3 = "";
        if (isBiometricAvailable) {
            unpHX().pz7TsV.setText(getString(net.one97.paytm.passbook.Gyx10a.pb_auth_msg));
            unpHX().gmzPK.setText(getString(net.one97.paytm.passbook.Gyx10a.pb_verify));
            unpHX().vo5p9AUA.setVisibility(8);
            unpHX().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AuthScreen.tsE7SX(this.njNibPNp, view);
                }
            });
            Map mapJac3rpKK = jac3rpKK();
            if (mapJac3rpKK != null && (str2 = (String) mapJac3rpKK.get("source")) != null) {
                str3 = str2;
            }
            xDFeab8G("hidden_payments_verification_page_opened", CollectionsKt.arrayListOf("verify", str3), "/uth_passbook_myaccounts");
            return;
        }
        unpHX().pz7TsV.setText(getString(net.one97.paytm.passbook.Gyx10a.pb_setup_msg));
        unpHX().gmzPK.setText(getString(net.one97.paytm.passbook.Gyx10a.pb_setup_now));
        unpHX().vo5p9AUA.setVisibility(0);
        unpHX().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthScreen.rNBr2J6(this.njNibPNp, view);
            }
        });
        Map mapJac3rpKK2 = jac3rpKK();
        if (mapJac3rpKK2 != null && (str = (String) mapJac3rpKK2.get("source")) != null) {
            str3 = str;
        }
        xDFeab8G("hidden_payments_verification_page_opened", CollectionsKt.arrayListOf("setup verification", str3), "/uth_passbook_myaccounts");
    }

    public final p324kh.MY3jR unpHX() {
        return (p324kh.MY3jR) this.binding.getValue();
    }

    public final void utI2b6() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("deeplinkQuery")) == null) {
            stringExtra = "";
        }
        Intent intent2 = new Intent();
        intent2.setClass(this, HiddenTxnHistory.class);
        intent2.putExtra("deeplinkQuery", stringExtra);
        intent2.setFlags(335544320);
        startActivity(intent2);
        finish();
    }

    public final void ytgMq(boolean isComingFromSettingScreen) {
        try {
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getBuildType();
            if (!StringsKt.equals(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getBuildType(), "release", true) && GTMLoader.eszJ2B0a.iQPti()) {
                RNKsLmd.eszJ2B0a.jQ1un5PA(true);
                utI2b6();
                return;
            }
        } catch (Exception e10) {
            Ac.HicDZW.aXYSYCVY(6, "AuthScreen", "Bypass Auth Flow : " + e10.getMessage());
        }
        androidx.biometric.LNd998w lNd998wOZ7qYn = androidx.biometric.LNd998w.oZ7qYn(this);
        Intrinsics.checkNotNullExpressionValue(lNd998wOZ7qYn, "from(...)");
        int iAXYSYCVY = lNd998wOZ7qYn.aXYSYCVY(33023);
        if (iAXYSYCVY != -2 && iAXYSYCVY != -1) {
            if (iAXYSYCVY == 0) {
                vzUOf(this, false, 1, null);
                if (isComingFromSettingScreen) {
                    qfNLGfG(this, "hidden_payments_verify_setup_clicked", CollectionsKt.arrayListOf("success"), null, 4, null);
                    return;
                }
                return;
            }
            if (iAXYSYCVY != 1 && iAXYSYCVY != 11 && iAXYSYCVY != 12 && iAXYSYCVY != 15) {
                return;
            }
        }
        tEbMphw(false);
        if (isComingFromSettingScreen) {
            qfNLGfG(this, "hidden_payments_verify_setup_clicked", CollectionsKt.arrayListOf("failed"), null, 4, null);
        }
    }
}
