package net.one97.paytm.oauth.utils;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.AppLockIntermediateActivity;
import net.one97.paytm.oauth.activity.TransparentAppLockActivity;
import net.one97.paytm.oauth.fragment.AppLockBottomSheetFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static long aXYSYCVY = -1;
    public static final kotlinx.coroutines.QChIE25g eLbhX59K = new RFQ3AA8(kotlinx.coroutines.QChIE25g.mK94T);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.utility.pds.eventflux.GU39Hcg.values().length];
            try {
                iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_FORCE_CLOSE_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_DISCARD_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_REQUEST_REJECTED_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class LNd998w implements MY3jR {
        @Override // net.one97.paytm.oauth.utils.HicDZW.MY3jR
        public void eszJ2B0a(boolean z10) {
            OAuthPreferenceHelper.eszJ2B0a.yiLiUsMh(true);
        }

        @Override // net.one97.paytm.oauth.utils.HicDZW.MY3jR
        public void onConsentUpdateFailure(boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
            OAuthPreferenceHelper.eszJ2B0a.yiLiUsMh(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public interface MY3jR {
        void eszJ2B0a(boolean z10);

        void onConsentUpdateFailure(boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public RFQ3AA8(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getLocalizedMessage();
        }
    }

    public static final Unit aNB31q(Function1 function1, com.paytm.utility.pds.eventflux.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function1.invoke(it2);
        return Unit.INSTANCE;
    }

    public static final Unit bsO5Vo(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(boolean z10, int i10, boolean z11, String str, boolean z12, AppLockBottomSheetFragment.MY3jR mY3jR, AppCompatActivity appCompatActivity) {
        if (z10) {
            OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
            oAuthPreferenceHelper.hOK23P5(0);
            oAuthPreferenceHelper.iQPti(oAuthPreferenceHelper.n84TFkA9() + 1);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", i10);
        if (z11) {
            bundle.putString("dialog_source_nth_app_launch_or_login", "app_launch");
        }
        bundle.putString("previous_screen", str);
        bundle.putBoolean("is_security_shield_dialog_not_skippable", z12);
        AppLockBottomSheetFragment appLockBottomSheetFragmentEszJ2B0a = AppLockBottomSheetFragment.Companion.eszJ2B0a(bundle);
        appLockBottomSheetFragmentEszJ2B0a.setDialogListener(mY3jR);
        appLockBottomSheetFragmentEszJ2B0a.setCancelable(false);
        if (appCompatActivity.getSupportFragmentManager().tV9jQB5()) {
            return Unit.INSTANCE;
        }
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = appCompatActivity.getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.ivfTYNl(appLockBottomSheetFragmentEszJ2B0a, AppLockBottomSheetFragment.class.getName());
        uvR31TdRtsRj.qLLw0g();
        appCompatActivity.getSupportFragmentManager().qCP0O();
        OAuthPreferenceHelper.eszJ2B0a.rCZ0V(false);
        return Unit.INSTANCE;
    }

    public static final void f4bPf(Activity activity) {
        Toast.makeText(OauthModule.uTIfLNK0().getApplicationContext(), activity != null ? activity.getString(p261ig.NUIvmoc.txt_skip_app_lock_toast) : null, 0).show();
    }

    public static /* synthetic */ void fk0tr(HicDZW hicDZW, Activity activity, int i10, String str, String str2, boolean z10, String str3, String str4, String str5, Boolean bool, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        if ((i11 & 32) != 0) {
            str3 = null;
        }
        if ((i11 & 64) != 0) {
            str4 = null;
        }
        if ((i11 & 128) != 0) {
            str5 = null;
        }
        if ((i11 & 256) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            function1 = null;
        }
        hicDZW.gA0EO(activity, i10, str, str2, z10, str3, str4, str5, bool, function1);
    }

    public static /* synthetic */ void gOqrBax(HicDZW hicDZW, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        hicDZW.yiLiUsMh(z10, z11, z12);
    }

    public static final Unit jdF33N(AppCompatActivity appCompatActivity, com.paytm.utility.pds.eventflux.HicDZW pdsResultModel) {
        Intrinsics.checkNotNullParameter(pdsResultModel, "pdsResultModel");
        eszJ2B0a.egsKh(appCompatActivity, pdsResultModel);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void n84TFkA9(HicDZW hicDZW, AppCompatActivity appCompatActivity, int i10, String str, boolean z10, boolean z11, boolean z12, AppLockBottomSheetFragment.MY3jR mY3jR, boolean z13, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "";
        }
        hicDZW.oyaOvpOs(appCompatActivity, i10, str, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? false : z11, (i11 & 32) != 0 ? false : z12, (i11 & 64) != 0 ? null : mY3jR, (i11 & 128) != 0 ? false : z13);
    }

    public static /* synthetic */ void rtsRj(HicDZW hicDZW, Activity activity, int i10, String str, boolean z10, boolean z11, String str2, boolean z12, String str3, Boolean bool, String str4, Boolean bool2, String str5, Boolean bool3, String str6, int i11, Object obj) {
        hicDZW.jAM6dcNA(activity, (i11 & 2) != 0 ? 1 : i10, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? false : z11, (i11 & 32) != 0 ? "" : str2, (i11 & 64) == 0 ? z12 : false, (i11 & 128) == 0 ? str3 : "", (i11 & 256) != 0 ? Boolean.FALSE : bool, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str4, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bool2, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str5, (i11 & 4096) != 0 ? Boolean.FALSE : bool3, (i11 & 8192) != 0 ? null : str6);
    }

    public static final Unit sMxPLer(AppCompatActivity appCompatActivity, com.paytm.utility.pds.eventflux.HicDZW pdsResultModel) {
        Intrinsics.checkNotNullParameter(pdsResultModel, "pdsResultModel");
        eszJ2B0a.egsKh(appCompatActivity, pdsResultModel);
        return Unit.INSTANCE;
    }

    public static final Unit wtGiK9b(AppCompatActivity appCompatActivity, String str, boolean z10, boolean z11) {
        eszJ2B0a.ceTXybVl(appCompatActivity, str, z10, z11);
        return Unit.INSTANCE;
    }

    public static final Unit ydGaB1bU(Function0 function0, com.paytm.utility.pds.eventflux.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void bzHsCEa(Activity activity, int i10, String str, String str2, Boolean bool, String str3) {
        if (activity != null) {
            if (OAuthPreferenceHelper.eszJ2B0a.ceTXybVl()) {
                HicDZW hicDZW = eszJ2B0a;
                if (hicDZW.mK94T(activity)) {
                    rtsRj(hicDZW, activity, i10, "confirm", false, false, null, false, str, null, null, null, str2, bool, str3, 1912, null);
                    return;
                }
            }
            HicDZW hicDZW2 = eszJ2B0a;
            if (hicDZW2.mK94T(activity)) {
                rtsRj(hicDZW2, activity, i10, "activate", false, false, null, false, str, null, null, null, str2, bool, str3, 1912, null);
            } else {
                rtsRj(hicDZW2, activity, i10, CJRConstants.KEY_ACTION_SET, false, false, null, false, str, null, null, null, str2, bool, str3, 1912, null);
            }
        }
    }

    public final void ceTXybVl(AppCompatActivity appCompatActivity, String str, boolean z10, boolean z11) {
        if (!eImdmIyv(appCompatActivity.getSupportFragmentManager())) {
            OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
            oAuthPreferenceHelper.zlPyDfl(0);
            oAuthPreferenceHelper.iQPti(oAuthPreferenceHelper.n84TFkA9() + 1);
            Bundle bundle = new Bundle();
            bundle.putString("previous_screen", str);
            bundle.putBoolean("is_new_signup", z10);
            if (z11) {
                bundle.putString("dialog_source_nth_app_launch_or_login", "app_login");
            }
            bundle.putBoolean("is_security_shield_dialog_not_skippable", !p261ig.LNd998w.bsO5Vo().fk0tr());
            AppLockBottomSheetFragment appLockBottomSheetFragmentEszJ2B0a = AppLockBottomSheetFragment.Companion.eszJ2B0a(bundle);
            appLockBottomSheetFragmentEszJ2B0a.setCancelable(false);
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = appCompatActivity.getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(appLockBottomSheetFragmentEszJ2B0a, AppLockBottomSheetFragment.class.getName());
            uvR31TdRtsRj.qLLw0g();
            appCompatActivity.getSupportFragmentManager().qCP0O();
        }
        OAuthPreferenceHelper oAuthPreferenceHelper2 = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper2.bzHsCEa(true);
        oAuthPreferenceHelper2.rCZ0V(false);
        oAuthPreferenceHelper2.kOOHmYh(System.currentTimeMillis());
        oAuthPreferenceHelper2.baBvqf(System.currentTimeMillis());
    }

    public final void d3penA(final Activity activity, int i10, long j10, boolean z10, boolean z11) {
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper.jNLC3lHE(i10 + 1);
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), activity, "login_signup", "app_lock_skipped", CollectionsKt.arrayListOf("appLockSkippedCount: " + oAuthPreferenceHelper.ivfTYNl(), "Time difference: " + (j10 - oAuthPreferenceHelper.zPJpxWz()), "skipAppLockInSeconds: " + p261ig.LNd998w.bsO5Vo().sgCXktTD(), "isFromAppLaunch: " + z10, "isInvokedForThirdPartyAppLaunch: " + z11), null, "/app_lock", "oauth", null, 128, null);
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("/app_lock", "/app_lock", "appLockSkippedTextCountGTM: " + p261ig.LNd998w.bsO5Vo().pv6OM() + " currentCount: " + i10 + ", Time difference: " + (j10 - oAuthPreferenceHelper.zPJpxWz()) + ", isInvokedForThirdPartyAppLaunch: " + z11 + ", isFromAppLaunch: " + z10, "", "app_lock_skipped", 0, (String) null, 96, (DefaultConstructorMarker) null));
        if (i10 >= p261ig.LNd998w.bsO5Vo().pv6OM() || activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.oauth.utils.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                HicDZW.f4bPf(activity);
            }
        });
    }

    public final boolean eImdmIyv(FragmentManager fragmentManager) {
        return (fragmentManager != null ? fragmentManager.iQPti(AppLockBottomSheetFragment.class.getName()) : null) != null;
    }

    public final boolean eTQUrp() {
        return !OAuthUtils.nyeBEo(OauthModule.uTIfLNK0().getApplicationContext(), p261ig.LNd998w.bsO5Vo().aXYSYCVY());
    }

    public final void egsKh(AppCompatActivity appCompatActivity, com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
        Objects.toString(hicDZW);
        int i10 = AAnYcst.eszJ2B0a[hicDZW.eLbhX59K().ordinal()];
        if (i10 == 1) {
            Fragment fragmentIQPti = appCompatActivity.getSupportFragmentManager().iQPti(AppLockBottomSheetFragment.class.getName());
            if (fragmentIQPti != null) {
                ((AppLockBottomSheetFragment) fragmentIQPti).dismiss();
                return;
            }
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            String simpleName = Reflection.getOrCreateKotlinClass(appCompatActivity.getClass()).getSimpleName();
            String str = simpleName == null ? "" : simpleName;
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("PopupDispatcher", str, "", AppLockBottomSheetFragment.class.getSimpleName() + " received POPUP_REQUEST_REJECTED_EVENT", (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
            return;
        }
        OAuthPreferenceHelper.eszJ2B0a.rCZ0V(true);
        String simpleName2 = Reflection.getOrCreateKotlinClass(appCompatActivity.getClass()).getSimpleName();
        String str2 = simpleName2 == null ? "" : simpleName2;
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("PopupDispatcher", str2, "Winner Popup Id : " + hicDZW.ivfTYNl() + ", loser id : " + hicDZW.zDWsfFRp(), AppLockBottomSheetFragment.class.getSimpleName() + " received POPUP_DISCARD_EVENT", (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0058  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    public final void fIz14cTt(AppCompatActivity activity, String str, boolean z10) {
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (eImdmIyv(activity.getSupportFragmentManager())) {
            return;
        }
        if (!z10 && OAuthUtils.fk0tr()) {
            OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
            oAuthPreferenceHelper.hOK23P5(oAuthPreferenceHelper.eLbhX59K() + 1);
        }
        if (mK94T(OauthModule.uTIfLNK0().getApplicationContext())) {
            OAuthPreferenceHelper oAuthPreferenceHelper2 = OAuthPreferenceHelper.eszJ2B0a;
            if (oAuthPreferenceHelper2.ceTXybVl()) {
                if (!mK94T(OauthModule.uTIfLNK0().getApplicationContext()) || System.currentTimeMillis() - OAuthPreferenceHelper.eszJ2B0a.uYRSwDm() <= ((long) (p261ig.LNd998w.bsO5Vo().sgXstV() * p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY)) * 1000) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            } else if (System.currentTimeMillis() - oAuthPreferenceHelper2.uYRSwDm() > ((long) (p261ig.LNd998w.bsO5Vo().ydGaB1bU() * p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY)) * 1000) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            if (mK94T(OauthModule.uTIfLNK0().getApplicationContext())) {
            }
            z11 = false;
        }
        if (z10 || p261ig.LNd998w.bsO5Vo().ceTXybVl() <= 0) {
            z12 = false;
        } else {
            OAuthPreferenceHelper oAuthPreferenceHelper3 = OAuthPreferenceHelper.eszJ2B0a;
            if (oAuthPreferenceHelper3.n84TFkA9() >= p261ig.LNd998w.bsO5Vo().f4bPf() || oAuthPreferenceHelper3.eLbhX59K() <= 0 || oAuthPreferenceHelper3.eLbhX59K() % p261ig.LNd998w.bsO5Vo().ceTXybVl() != 0) {
                z12 = false;
            } else {
                z12 = true;
            }
        }
        if (z11 || z12) {
            n84TFkA9(this, activity, 0, str, !p261ig.LNd998w.bsO5Vo().gA0EO(), true, z12, null, false, 192, null);
            OAuthPreferenceHelper.eszJ2B0a.baBvqf(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x0164 A[Catch: Exception -> 0x0186, TRY_ENTER, TryCatch #1 {Exception -> 0x0186, blocks: (B:63:0x0164, B:67:0x016c, B:71:0x0189), top: B:93:0x0162, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:66:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0189 A[Catch: Exception -> 0x0186, TRY_LEAVE, TryCatch #1 {Exception -> 0x0186, blocks: (B:63:0x0164, B:67:0x016c, B:71:0x0189), top: B:93:0x0162, outer: #0 }] */
    public final void gA0EO(Activity activity, int i10, String str, String str2, boolean z10, String str3, String str4, String str5, Boolean bool, Function1 function1) {
        String str6;
        String str7;
        Activity activity2;
        boolean z11;
        String str8;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object systemService = activity.getSystemService("keyguard");
        Intent intentCreateConfirmDeviceCredentialIntent = null;
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        String string = TextUtils.isEmpty(str) ? activity.getString(p261ig.NUIvmoc.lbl_unlock_paytm) : str;
        if (keyguardManager != null) {
            try {
                intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(string, activity.getString(p261ig.NUIvmoc.lbl_confirm_screen_lock));
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                return;
            }
        }
        Intent intent = intentCreateConfirmDeviceCredentialIntent;
        int i11 = i10 > 0 ? i10 : 2001;
        try {
            if (!z10) {
                str6 = string;
                str7 = "";
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), activity, "device_lock", "verify_app_lock_asked", CollectionsKt.arrayListOf(str2 == null ? str7 : str2, str7, OAuthPreferenceHelper.eszJ2B0a.ceTXybVl() ? "app_lock_enabled" : "app_lock_disabled", str5 == null ? str7 : str5), null, "/verify_device_lock", "oauth", null, 128, null);
                } else {
                    activity2 = activity;
                    p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), activity2, "verify_app_lock", "verify_app_lock_asked", CollectionsKt.arrayListOf(str2 == null ? str7 : str2, str3 == null ? str7 : str3, str4 == null ? str7 : str4), null, "/verify_app_lock", "oauth", null, 128, null);
                    if (p261ig.LNd998w.bsO5Vo().yxejkub()) {
                        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("verify_app_lock", "/verify_app_lock", "APP_LAUNCH", "", "verify_app_lock_asked", 0, (String) null, 96, (DefaultConstructorMarker) null));
                    }
                }
                boolean zRxiMtKDl = p261ig.LNd998w.bsO5Vo().rxiMtKDl();
                if (Build.VERSION.SDK_INT >= 28 || !zRxiMtKDl || function1 == null) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    activity2.startActivityForResult(intent, i11);
                    return;
                }
                if (str6 == null) {
                    str8 = str7;
                } else {
                    str8 = str6;
                }
                String string2 = activity2.getString(p261ig.NUIvmoc.lbl_confirm_screen_lock);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                p772zg.MY3jR mY3jR = new p772zg.MY3jR(str8, string2, i11);
                p772zg.N1vNRFSd n1vNRFSd = new p772zg.N1vNRFSd();
                Intrinsics.checkNotNull(function1);
                n1vNRFSd.eszJ2B0a(activity2, mY3jR, function1);
                return;
            }
            str6 = string;
            str7 = "";
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), activity, "verify_app_lock", "verify_app_lock_asked", CollectionsKt.arrayListOf("launch", "", "", str2 == null ? "" : str2), null, "/verify_app_lock", "oauth", null, 128, null);
            if (p261ig.LNd998w.bsO5Vo().yxejkub()) {
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("verify_app_lock", "/verify_app_lock", "isInvokedForThirdPartyAppLaunch", "", "verify_app_lock_asked", 0, (String) null, 96, (DefaultConstructorMarker) null));
            }
            if (z11) {
                activity2.startActivityForResult(intent, i11);
                return;
            }
            if (str6 == null) {
                str8 = str7;
            } else {
                str8 = str6;
            }
            String string3 = activity2.getString(p261ig.NUIvmoc.lbl_confirm_screen_lock);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            p772zg.MY3jR mY3jR2 = new p772zg.MY3jR(str8, string3, i11);
            p772zg.N1vNRFSd n1vNRFSd2 = new p772zg.N1vNRFSd();
            Intrinsics.checkNotNull(function1);
            n1vNRFSd2.eszJ2B0a(activity2, mY3jR2, function1);
            return;
        } catch (Exception e11) {
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            String str9 = str2 == null ? str7 : str2;
            String str10 = OAuthPreferenceHelper.eszJ2B0a.ceTXybVl() ? "app_lock_enabled" : "app_lock_disabled";
            String str11 = str5 == null ? str7 : str5;
            String message = e11.getMessage();
            if (message == null) {
                message = str7;
            }
            p261ig.N1vNRFSd.aXYSYCVY(n1vNRFSdUTIfLNK0, activity2, "device_lock", "device_lock_screen_loaded", CollectionsKt.arrayListOf(str9, str7, str10, str11, message), null, "/verify_device_lock", "oauth", null, 128, null);
            if (e11.getMessage() == null) {
                e11.toString();
                return;
            }
            return;
        }
        activity2 = activity;
        boolean zRxiMtKDl2 = p261ig.LNd998w.bsO5Vo().rxiMtKDl();
        if (Build.VERSION.SDK_INT >= 28) {
            z11 = false;
        } else {
            z11 = false;
        }
    }

    public final void hOK23P5(AppCompatActivity appCompatActivity, String str) {
        if (mK94T(appCompatActivity) && OAuthPreferenceHelper.eszJ2B0a.ceTXybVl()) {
            rtsRj(this, appCompatActivity, 0, "confirm", false, false, "launch", false, str, null, null, null, null, null, null, 16216, null);
        } else {
            OAuthPreferenceHelper.eszJ2B0a.gOqrBax(false);
            sVizei(-1L);
        }
    }

    public final void jAM6dcNA(Activity activity, int i10, String str, boolean z10, boolean z11, String str2, boolean z12, String str3, Boolean bool, String str4, Boolean bool2, String str5, Boolean bool3, String str6) {
        String str7;
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) (z12 ? TransparentAppLockActivity.class : AppLockIntermediateActivity.class));
            AppLockIntermediateActivity.Companion mY3jR = AppLockIntermediateActivity.INSTANCE;
            intent.putExtra(mY3jR.aXYSYCVY(), str);
            intent.putExtra("request_code", i10);
            intent.putExtra(mY3jR.osx7Pl0E(), z10);
            intent.putExtra(mY3jR.ivfTYNl(), z11);
            intent.putExtra(mY3jR.zPJpxWz(), str2);
            intent.putExtra(mY3jR.dUI84(), z12);
            intent.putExtra(mY3jR.qLLw0g(), str3);
            intent.putExtra(mY3jR.eszJ2B0a(), str6);
            intent.putExtra(mY3jR.oZ7qYn(), bool);
            intent.putExtra(mY3jR.eLbhX59K(), str4);
            intent.putExtra(mY3jR.q1ORKN(), str5);
            intent.putExtra(mY3jR.rjljd6i(), bool3);
            if (bool2 != null) {
                str7 = bool2.booleanValue() ? "skippable" : "mandatory";
            } else {
                str7 = null;
            }
            intent.putExtra(mY3jR.zDWsfFRp(), str7);
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            try {
                activity.startActivityForResult(intent, i10);
            } catch (Throwable th2) {
                Ac.HicDZW.zDWsfFRp(th2);
            }
            activity.overridePendingTransition(0, 0);
        }
    }

    public final boolean m7KrVcu(Activity activity, boolean z10, boolean z11) {
        boolean zAB0u11;
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        int iIvfTYNl = oAuthPreferenceHelper.ivfTYNl();
        if (z10) {
            zAB0u11 = p261ig.LNd998w.bsO5Vo().u4hrVG5i();
        } else {
            zAB0u11 = z11 ? p261ig.LNd998w.bsO5Vo().aB0u11() : true;
        }
        long jIvfTYNl = p497q7.ZQB7k.eszJ2B0a.ivfTYNl();
        if (p261ig.LNd998w.bsO5Vo().sgCXktTD() <= 0 || jIvfTYNl - oAuthPreferenceHelper.zPJpxWz() > p261ig.LNd998w.bsO5Vo().sgCXktTD() * 1000 || !zAB0u11 || !oAuthPreferenceHelper.ceTXybVl() || !p497q7.Lx1jI.ywA25jds(activity)) {
            return false;
        }
        d3penA(activity, iIvfTYNl, jIvfTYNl, z11, z10);
        return true;
    }

    public final boolean mK94T(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        if (keyguardManager != null) {
            return keyguardManager.isDeviceSecure();
        }
        return false;
    }

    public final void mTWLV(Activity activity, int i10, String str, boolean z10, boolean z11, String str2, boolean z12, String str3) {
        rtsRj(this, activity, i10, str, z10, z11, str2, z12, str3, null, null, null, null, null, null, 16128, null);
    }

    public final DeviceUnlockReceiver myMyVU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUnlockReceiver deviceUnlockReceiver = new DeviceUnlockReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (Build.VERSION.SDK_INT >= 26) {
            fc6oya3h.RFQ3AA8.yxejkub(context, deviceUnlockReceiver, intentFilter, null, null, 2);
            return deviceUnlockReceiver;
        }
        context.registerReceiver(deviceUnlockReceiver, intentFilter, null, null);
        return deviceUnlockReceiver;
    }

    public final void nyeBEo(final AppCompatActivity appCompatActivity, final boolean z10, final String str) {
        String str2;
        if (appCompatActivity != null && eTQUrp() && OAuthUtils.fk0tr()) {
            long jRCZ0V = ((long) (p261ig.LNd998w.bsO5Vo().rCZ0V() * p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY)) * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
            final boolean z11 = false;
            boolean z12 = jCurrentTimeMillis - oAuthPreferenceHelper.osx7Pl0E() > jRCZ0V;
            p261ig.LNd998w lNd998wBsO5Vo = p261ig.LNd998w.bsO5Vo();
            if (z10 ? lNd998wBsO5Vo.pCNha() : lNd998wBsO5Vo.eS7gMnr()) {
                if (p261ig.LNd998w.bsO5Vo().d3penA() > 0 && oAuthPreferenceHelper.n84TFkA9() < p261ig.LNd998w.bsO5Vo().f4bPf() && oAuthPreferenceHelper.yxejkub() > 0 && oAuthPreferenceHelper.yxejkub() % p261ig.LNd998w.bsO5Vo().d3penA() == 0) {
                    z11 = true;
                }
                if ((mK94T(appCompatActivity) && oAuthPreferenceHelper.ceTXybVl()) || (oAuthPreferenceHelper.d3penA() && !z12 && !z11)) {
                    if (p261ig.LNd998w.bsO5Vo().owktvLvb()) {
                        hOK23P5(appCompatActivity, appCompatActivity.getString(p261ig.NUIvmoc.lbl_unlock_paytm));
                        return;
                    }
                    return;
                }
                if (z10) {
                    str2 = "new_sign_up";
                } else if (oAuthPreferenceHelper.d3penA()) {
                    str2 = z12 ? "90_days" : "default";
                } else {
                    str2 = "first_time";
                }
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("onboarding", "/app_lock", str2, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                sgXstV(appCompatActivity, new Function0() { // from class: net.one97.paytm.oauth.utils.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HicDZW.wtGiK9b(appCompatActivity, str, z10, z11);
                    }
                }, new Function1() { // from class: net.one97.paytm.oauth.utils.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.jdF33N(appCompatActivity, (com.paytm.utility.pds.eventflux.HicDZW) obj);
                    }
                });
            }
        }
    }

    public final void oyaOvpOs(final AppCompatActivity activity, final int i10, final String str, final boolean z10, final boolean z11, final boolean z12, final AppLockBottomSheetFragment.MY3jR mY3jR, boolean z13) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (eImdmIyv(activity.getSupportFragmentManager())) {
            return;
        }
        if ((eTQUrp() || z13) && OAuthUtils.fk0tr()) {
            final Function0 function0 = new Function0() { // from class: net.one97.paytm.oauth.utils.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HicDZW.c1pvtY(z11, i10, z12, str, z10, mY3jR, activity);
                }
            };
            if (z11) {
                sgXstV(activity, new Function0() { // from class: net.one97.paytm.oauth.utils.W7Cnq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HicDZW.bsO5Vo(function0);
                    }
                }, new Function1() { // from class: net.one97.paytm.oauth.utils.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.sMxPLer(activity, (com.paytm.utility.pds.eventflux.HicDZW) obj);
                    }
                });
            } else {
                function0.invoke();
            }
        }
    }

    public final void q1ORKN() {
        gOqrBax(this, false, true, false, 4, null);
        OAuthPreferenceHelper.eszJ2B0a.gOqrBax(false);
        sVizei(-1L);
    }

    public final void qLLw0g(Activity activity) {
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.rtsRj(null, null, null, null, null, 31, null);
        if (activity != null) {
            activity.finishAffinity();
        }
    }

    public final void rJCQt16(Activity activity, int i10, String str, boolean z10, boolean z11, String str2, boolean z12, String str3, Boolean bool, String str4, Boolean bool2, String str5, Boolean bool3) {
        rtsRj(this, activity, i10, str, z10, z11, str2, z12, str3, bool, str4, bool2, str5, bool3, null, 8192, null);
    }

    public final Intent rjljd6i() {
        if (Build.VERSION.SDK_INT < 30 || !p261ig.LNd998w.bsO5Vo().rxiMtKDl()) {
            return new Intent("android.app.action.SET_NEW_PASSWORD");
        }
        Intent intent = new Intent("android.settings.BIOMETRIC_ENROLL");
        intent.putExtra("android.provider.extra.BIOMETRIC_AUTHENTICATORS_ALLOWED", 33023);
        return intent;
    }

    public final boolean rrOpSI(AppCompatActivity appCompatActivity) {
        if (appCompatActivity == null || !OAuthUtils.fk0tr() || !p261ig.LNd998w.bsO5Vo().hFmLjv() || !OAuthPreferenceHelper.eszJ2B0a.ceTXybVl() || !p261ig.LNd998w.bsO5Vo().dSqtT()) {
            return false;
        }
        if (mK94T(OauthModule.uTIfLNK0().getApplicationContext())) {
            rtsRj(this, appCompatActivity, 2001, "confirm", false, true, "launch", false, null, null, null, null, null, null, null, 16320, null);
            return true;
        }
        q1ORKN();
        return false;
    }

    public final void sVizei(long j10) {
        aXYSYCVY = j10;
    }

    public final void sgXstV(AppCompatActivity appCompatActivity, final Function0 function0, final Function1 function1) {
        M7.U080F.MY3jR mY3jRUYRSwDm = new M7.U080F.MY3jR().uYRSwDm(CJRCommonNetworkCall.VerticalId.AUTH);
        String simpleName = Reflection.getOrCreateKotlinClass(appCompatActivity.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        mY3jRUYRSwDm.q1ORKN(simpleName).oZ7qYn(M7.JQAVH.AJRMainActivity).rjljd6i(appCompatActivity).qLLw0g(M7.LNd998w.AUTH_SECURITY_SHIELD).dUI84(new Function1() { // from class: net.one97.paytm.oauth.utils.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.ydGaB1bU(function0, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).osx7Pl0E(new Function1() { // from class: net.one97.paytm.oauth.utils.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.aNB31q(function1, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).zDWsfFRp();
    }

    public final long uTIfLNK0() {
        return aXYSYCVY;
    }

    public final void uYRSwDm(Activity activity) {
        String str;
        String str2;
        String str3;
        String string = "";
        if (activity != null) {
            HicDZW hicDZW = eszJ2B0a;
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (hicDZW.mK94T(applicationContext)) {
                OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
                if (!oAuthPreferenceHelper.ceTXybVl()) {
                    string = activity.getString(p261ig.NUIvmoc.lock_app);
                    str3 = "activate";
                } else if (oAuthPreferenceHelper.sgXstV()) {
                    hicDZW.qLLw0g(activity);
                    return;
                } else {
                    string = activity.getString(p261ig.NUIvmoc.lock_app);
                    str3 = "confirm";
                }
            } else {
                str3 = CJRConstants.KEY_ACTION_SET;
            }
            str = str3;
            str2 = string;
        } else {
            str = "";
            str2 = str;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        rtsRj(this, activity, 0, str, true, false, null, true, str2, null, null, null, null, null, null, 16178, null);
    }

    public final void yiLiUsMh(boolean z10, boolean z11, boolean z12) {
        if (OAuthUtils.fk0tr() && z11) {
            HashMap map = new HashMap();
            map.put("ocl.user.consent.is_security_shield_enabled", Boolean.valueOf(z10));
            OauthModule.uTIfLNK0().updateConsentInUPS(map, new LNd998w(), z12);
        }
    }

    public final void yxejkub() {
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper.zlPyDfl(oAuthPreferenceHelper.yxejkub() + 1);
    }

    public final void z3luKc(Activity activity, int i10, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intentRjljd6i = rjljd6i();
        int i11 = i10 > 0 ? i10 : 2003;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), activity, "set_device_lock", "set_device_lock_asked", CollectionsKt.arrayListOf("", "", "app_lock_disabled", str == null ? "" : str), null, "/set_device_lock", "oauth", null, 128, null);
        }
        PackageManager packageManager = activity.getPackageManager();
        if (packageManager == null || intentRjljd6i.resolveActivity(packageManager) == null) {
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), activity, "set_device_lock", "settings_page_loaded", CollectionsKt.arrayListOf("", "", "app_lock_disabled", str == null ? "" : str, "No Intent available to handle action"), null, "/set_device_lock", "oauth", null, 128, null);
        } else {
            activity.startActivityForResult(intentRjljd6i, i11);
        }
    }

    public final void zPJpxWz(FragmentManager fragmentManager, boolean z10) {
        if (eImdmIyv(fragmentManager)) {
            return;
        }
        gOqrBax(this, z10, !OAuthPreferenceHelper.eszJ2B0a.zDWsfFRp(), false, 4, null);
    }
}
