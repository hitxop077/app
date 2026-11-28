package net.one97.paytm.oauth.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadSystemException;
import android.os.Parcelable;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.CJRAppUtility;
import com.paytm.notification.models.MethodQueueObject;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfig;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OAuthMainActivity;
import net.one97.paytm.oauth.fragment.IvrBottomFragment;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p475pg.ApiErrorResModel;
import p475pg.Country;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class OAuthUtils {
    public static InputFilter aXYSYCVY = new InputFilter() { // from class: net.one97.paytm.oauth.utils.Kuh1mAB7
        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            return OAuthUtils.aXYSYCVY(charSequence, i10, i11, spanned, i12, i13);
        }
    };
    public static AlertDialog eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.utils.OAuthUtils$7, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    class AnonymousClass7 extends TypeToken<ArrayList<Country>> {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public final /* synthetic */ W7Cnq5 gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;

        public AAnYcst(Context context, XbU7b xbU7b, W7Cnq5 w7Cnq5) {
            this.njNibPNp = context;
            this.vo5p9AUA = xbU7b;
            this.gmzPK = w7Cnq5;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            OAuthUtils.q1ORKN(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public enum GU39Hcg {
        SESSION_TIME_OUT,
        SET_PASSWORD,
        DEFAULT
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements OnFailureListener {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;

        public LNd998w(Activity activity, String str, String str2) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("phone_number_hint", "/login_signup", "PI_retrieved_failed", exc.getMessage() != null ? exc.getMessage() : "", "", 200, CJRCommonNetworkCall.VerticalId.AUTH + "_" + CJRCommonNetworkCall.VerticalId.f809H5));
            OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this.eszJ2B0a, this.aXYSYCVY, "google_hint_popup_loading_failed", new ArrayList(), null, this.eLbhX59K, "oauth", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class MY3jR implements DialogInterface.OnClickListener {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;

        public MY3jR(Context context, XbU7b xbU7b) {
            this.njNibPNp = context;
            this.vo5p9AUA = xbU7b;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            OAuthUtils.qLLw0g(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements OnSuccessListener {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;
        public final /* synthetic */ Fragment zDWsfFRp;

        public N1vNRFSd(Activity activity, String str, String str2, Fragment fragment) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = fragment;
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(PendingIntent pendingIntent) {
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            StringBuilder sb2 = new StringBuilder();
            CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.AUTH;
            sb2.append(verticalId);
            sb2.append("_");
            CJRCommonNetworkCall.VerticalId verticalId2 = CJRCommonNetworkCall.VerticalId.f809H5;
            sb2.append(verticalId2);
            n1vNRFSdUTIfLNK0.logHawEyeEvent(new p475pg.Gyx10a("phone_number_hint", "/login_signup", "PI_retrieved", "", "", 200, sb2.toString()));
            OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this.eszJ2B0a, this.aXYSYCVY, "mobile_number_list_popup_loaded", new ArrayList(), null, this.eLbhX59K, "oauth", null);
            if (pendingIntent != null) {
                try {
                    if (pendingIntent.getIntentSender() != null) {
                        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("phone_number_hint", "/login_signup", "PI_Launched", "", "", 200, verticalId + "_" + verticalId2));
                        Fragment fragment = this.zDWsfFRp;
                        if (fragment != null) {
                            fragment.startIntentSenderForResult(pendingIntent.getIntentSender(), 1094, null, 0, 0, 0, null);
                            return;
                        } else {
                            this.eszJ2B0a.startIntentSenderForResult(pendingIntent.getIntentSender(), 1094, null, 0, 0, 0);
                            return;
                        }
                    }
                } catch (Exception e10) {
                    OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("phone_number_hint", "/login_signup", "PI_launch_failed", e10.getMessage() != null ? e10.getMessage() : "", "", 200, CJRCommonNetworkCall.VerticalId.AUTH + "_" + CJRCommonNetworkCall.VerticalId.f809H5));
                    return;
                }
            }
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("phone_number_hint", "/login_signup", "PI_launch_failed", "", "", 200, verticalId + "_" + verticalId2));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class RFQ3AA8 implements DialogInterface.OnCancelListener {
        public final /* synthetic */ W7Cnq5 njNibPNp;

        public RFQ3AA8(W7Cnq5 w7Cnq5) {
            this.njNibPNp = w7Cnq5;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.njNibPNp.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        void eszJ2B0a();
    }

    public static void aNB31q(final AppCompatActivity appCompatActivity) {
        new M7.U080F.MY3jR().oZ7qYn(M7.JQAVH.AJRMainActivity).rjljd6i(appCompatActivity).qLLw0g(M7.LNd998w.AUTH_SIGNUP_REMINDER).q1ORKN(appCompatActivity.getClass().getSimpleName()).uYRSwDm(CJRCommonNetworkCall.VerticalId.AUTH).dUI84(new Function1() { // from class: net.one97.paytm.oauth.utils.BgOcqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OAuthUtils.eLbhX59K(appCompatActivity, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).osx7Pl0E(new Function1() { // from class: net.one97.paytm.oauth.utils.FsJiNjAN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OAuthUtils.ivfTYNl(appCompatActivity, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).zDWsfFRp();
    }

    public static /* synthetic */ CharSequence aXYSYCVY(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (charSequence == null || !charSequence.toString().equals(" ")) {
            return null;
        }
        return "";
    }

    public static void akPTh9t(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    public static void bsO5Vo(Activity activity) {
        InputMethodManager inputMethodManager;
        if (activity == null || activity.isFinishing() || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null || activity.getCurrentFocus() == null || activity.getCurrentFocus().getWindowToken() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 0);
    }

    public static void bzHsCEa(FragmentManager fragmentManager, View.OnClickListener onClickListener) {
        net.one97.paytm.oauth.fragment.IMpOqqn iMpOqqnEszJ2B0a = net.one97.paytm.oauth.fragment.IMpOqqn.INSTANCE.eszJ2B0a(onClickListener);
        iMpOqqnEszJ2B0a.setCancelable(false);
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(iMpOqqnEszJ2B0a, net.one97.paytm.oauth.fragment.IMpOqqn.class.getName());
        uvR31TdRtsRj.qLLw0g();
    }

    public static boolean c1pvtY(Context context) {
        return (context == null || Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 0) ? false : true;
    }

    public static boolean ceTXybVl(String str, String str2) {
        return str.equals(str2);
    }

    public static ArrayList d3penA(ArrayList arrayList, String str, String str2, boolean z10) {
        if (str.equals("login_signup") || str.equals("session_expiry") || str.equals("deb_service") || str.equals("session_expiry_prompt")) {
            for (int size = arrayList.size(); size < 5; size++) {
                arrayList.add("");
            }
            if (arrayList.size() == 5) {
                arrayList.add(5, str2);
            } else if (((String) arrayList.get(5)).isEmpty()) {
                arrayList.set(5, str2);
            } else if (!((String) arrayList.get(5)).contains(str2)) {
                arrayList.add(5, str2);
            }
            boolean z11 = nyeBEo(OauthModule.uTIfLNK0().getApplicationContext(), p261ig.LNd998w.bsO5Vo().tV9jQB5()) || nyeBEo(OauthModule.uTIfLNK0().getApplicationContext(), p261ig.LNd998w.bsO5Vo().eszJ2B0a()) || nyeBEo(OauthModule.uTIfLNK0().getApplicationContext(), p261ig.LNd998w.bsO5Vo().wtGiK9b());
            if (str.equals("login_signup") && z11) {
                String str3 = z10 ? CJRCommonNetworkCall.VerticalId.OAUTH + "_" + CJRCommonNetworkCall.VerticalId.f809H5 : "oauth";
                if (((String) arrayList.get(4)).isEmpty()) {
                    arrayList.set(4, str3);
                } else {
                    arrayList.set(4, ((String) arrayList.get(4)) + "/" + str3);
                }
            }
        }
        for (int i10 = 6; i10 < arrayList.size(); i10++) {
            StringBuilder sb2 = new StringBuilder((String) arrayList.get(5));
            if (((String) arrayList.get(i10)).isEmpty()) {
                sb2.append("");
            } else {
                sb2.append("/");
            }
            sb2.append((String) arrayList.get(i10));
            arrayList.set(i10, "");
            arrayList.set(5, sb2.toString());
        }
        return arrayList;
    }

    public static /* synthetic */ void dUI84(Activity activity, Fragment fragment) {
        if (activity instanceof OAuthMainActivity) {
            Intent intent = new Intent(activity, (Class<?>) OAuthMainActivity.class);
            intent.addFlags(536870912);
            intent.putExtra("login", true);
            intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "/ip_blacklist_pop_up");
            activity.startActivity(intent);
            return;
        }
        if (fragment instanceof androidx.fragment.app.VVpVRy) {
            ((androidx.fragment.app.VVpVRy) fragment).dismissAllowingStateLoss();
        }
        if (fk0tr()) {
            OauthModule.uTIfLNK0().onLogout(activity, false, null);
        }
        if (eImdmIyv(activity)) {
            activity.finish();
        }
        OauthModule.uTIfLNK0().openHomePage(activity, false, "/ip_blacklist_pop_up", true, new Bundle());
    }

    public static boolean eImdmIyv(Activity activity) {
        try {
            String str = AJRAuthActivity.pnM8H;
            return AJRAuthActivity.class.isInstance(activity);
        } catch (ClassNotFoundException e10) {
            e10.getMessage();
            return false;
        }
    }

    public static /* synthetic */ Unit eLbhX59K(AppCompatActivity appCompatActivity, com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
        f4bPf(appCompatActivity.getSupportFragmentManager());
        return null;
    }

    public static boolean eTQUrp() {
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        return SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT.equalsIgnoreCase(oAuthPreferenceHelper.mTWLV()) || "device_binding_otp".equalsIgnoreCase(oAuthPreferenceHelper.mTWLV()) || "device_binding_intervene".equalsIgnoreCase(oAuthPreferenceHelper.mTWLV());
    }

    public static boolean egsKh(String str) {
        return !TextUtils.isEmpty(str) && str.length() >= 5;
    }

    public static /* synthetic */ void eszJ2B0a(DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        eszJ2B0a = null;
    }

    public static void f4bPf(FragmentManager fragmentManager) {
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(net.one97.paytm.oauth.fragment.EY5bX.INSTANCE.eszJ2B0a(), net.one97.paytm.oauth.fragment.EY5bX.class.getName());
        uvR31TdRtsRj.qLLw0g();
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper.zgyCN88q(System.currentTimeMillis());
        oAuthPreferenceHelper.pGHyP(oAuthPreferenceHelper.sMxPLer() + 1);
    }

    public static void fIz14cTt(Activity activity, Fragment fragment, Boolean bool) {
        String str;
        String str2;
        GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequestEszJ2B0a = GetPhoneNumberHintIntentRequest.qLLw0g().eszJ2B0a();
        if (bool.booleanValue()) {
            str = "login_signup";
            str2 = "/login_signup";
        } else {
            str = "session_expiry";
            str2 = "/session_expiry";
        }
        yhxg440f.MY3jR.eszJ2B0a(activity).zPJpxWz(getPhoneNumberHintIntentRequestEszJ2B0a).oZ7qYn(new N1vNRFSd(activity, str, str2, fragment)).ivfTYNl(new LNd998w(activity, str, str2));
    }

    public static boolean fk0tr() {
        return p497q7.Lx1jI.ywA25jds(OauthModule.uTIfLNK0().getApplicationContext());
    }

    public static Boolean gA0EO() {
        return Boolean.valueOf(!nyeBEo(OauthModule.uTIfLNK0().getApplicationContext(), p261ig.LNd998w.bsO5Vo().supclA()));
    }

    public static void gOqrBax(Context context, String str, String str2, final DialogInterface.OnClickListener onClickListener, final DialogInterface.OnCancelListener onCancelListener) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        AlertDialog alertDialog = eszJ2B0a;
        if (alertDialog != null && alertDialog.isShowing() && eszJ2B0a.getWindow().isActive()) {
            eszJ2B0a.dismiss();
            eszJ2B0a = null;
        }
        if (context != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(str);
            builder.setMessage(str2);
            builder.setCancelable(false);
            builder.setNegativeButton(context.getString(p261ig.NUIvmoc.dismiss), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.utils.YcaGN
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    OAuthUtils.osx7Pl0E(onCancelListener, dialogInterface, i10);
                }
            });
            builder.setPositiveButton(context.getString(p261ig.NUIvmoc.network_try_again), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.utils.CWlPQz9u
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    OAuthUtils.zDWsfFRp(onClickListener, dialogInterface, i10);
                }
            });
            eszJ2B0a = builder.create();
            if (context instanceof Activity) {
                Activity activity2 = (Activity) context;
                if (activity2.isFinishing() || activity2.isDestroyed()) {
                    return;
                }
                try {
                    eszJ2B0a.show();
                } catch (NullPointerException e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
        }
    }

    public static void hOK23P5(EditText editText) {
        try {
            editText.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) OauthModule.uTIfLNK0().getApplicationContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 1);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static /* synthetic */ Unit ivfTYNl(AppCompatActivity appCompatActivity, com.paytm.utility.pds.eventflux.HicDZW hicDZW) {
        TPlO3.eszJ2B0a.eszJ2B0a(hicDZW, appCompatActivity.getSupportFragmentManager(), appCompatActivity.getClass().getSimpleName(), net.one97.paytm.oauth.fragment.EY5bX.class.getSimpleName());
        return null;
    }

    public static String jAM6dcNA(Context context) {
        String strRJCQt16 = rJCQt16(yxejkub(), context);
        return TextUtils.isEmpty(strRJCQt16) ? net.one97.paytm.oauth.utils.helper.JQAVH.eszJ2B0a.oZ7qYn(context) : strRJCQt16;
    }

    public static void jNLC3lHE(LottieAnimationView lottieAnimationView) {
        wZvYQ(lottieAnimationView);
    }

    public static boolean jdF33N(final Activity activity, final Fragment fragment, NetworkCustomError networkCustomError) {
        if (networkCustomError == null || networkCustomError.getNetworkResponse() == null || networkCustomError.getNetworkResponse().statusCode != 403 || !"AkamaiGHost".equals(networkCustomError.getNetworkResponse().headers.get("Server"))) {
            return false;
        }
        p497q7.AXWzg4r.rjljd6i(new q7.AXWzg4r.VVpVRy() { // from class: net.one97.paytm.oauth.utils.ZQB7k
            @Override // q7.AXWzg4r.VVpVRy
            public final void onOkClick() {
                OAuthUtils.dUI84(activity, fragment);
            }
        });
        p497q7.Lx1jI.iu8f9oI(activity, "", activity.getString(p261ig.NUIvmoc.msg_ip_blocked));
        return true;
    }

    public static void kOOHmYh(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader-white.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public static void m7KrVcu(Activity activity, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(str).setMessage(str2).setPositiveButton(str3, onClickListener).setNegativeButton(str4, onClickListener2).setOnDismissListener(onDismissListener);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.show();
    }

    public static boolean mK94T(Activity activity) {
        try {
            Long l10 = AJRMainActivity.zmu1x;
            return AJRMainActivity.class.isInstance(activity);
        } catch (ClassNotFoundException e10) {
            e10.getMessage();
            return false;
        }
    }

    public static Bundle mTWLV(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("bizFlow", str);
        bundle.putString("deep_link_name", str2);
        return bundle;
    }

    public static void myMyVU(Context context, String str) {
        try {
            ArrayList arrayList = new ArrayList();
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", "", null));
            PackageManager packageManager = context.getPackageManager();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            if (listQueryIntentActivities.isEmpty()) {
                Toast.makeText(context, context.getString(p261ig.NUIvmoc.lbl_email_app_not_installed), 0).show();
                return;
            }
            Iterator<ResolveInfo> it2 = listQueryIntentActivities.iterator();
            while (it2.hasNext()) {
                try {
                    arrayList.add(packageManager.getLaunchIntentForPackage(it2.next().activityInfo.packageName));
                } catch (NullPointerException e10) {
                    e10.getMessage();
                }
            }
            Collections.reverse(arrayList);
            if (arrayList.size() == 1) {
                if (arrayList.get(0) != null) {
                    context.startActivity((Intent) arrayList.get(0));
                }
            } else {
                try {
                    Intent intentCreateChooser = Intent.createChooser((Intent) arrayList.remove(0), str);
                    intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
                    context.startActivity(intentCreateChooser);
                } catch (NullPointerException unused) {
                    Toast.makeText(context, context.getString(p261ig.NUIvmoc.lbl_email_app_not_installed), 0).show();
                }
            }
        } catch (Exception e11) {
            if (e11 instanceof DeadSystemException) {
                e11.getMessage();
            } else if (e11 instanceof ActivityNotFoundException) {
                Toast.makeText(context, context.getString(p261ig.NUIvmoc.lbl_email_app_not_installed), 0).show();
            }
        }
    }

    public static String n84TFkA9(String str) {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str) && str.length() > 5) {
            String strSubstring = str.substring(0, 5);
            String strSubstring2 = str.substring(5);
            sb2.append(strSubstring);
            sb2.append(" ");
            sb2.append(strSubstring2);
        }
        return sb2.toString();
    }

    public static boolean nyeBEo(Context context, String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                String[] strArrSplit = p497q7.Lx1jI.aNB31q(context).trim().split("\\.");
                String[] strArrSplit2 = str.trim().split("\\.");
                int i10 = 0;
                while (i10 < 3) {
                    int i11 = i10 < strArrSplit.length ? Integer.parseInt(strArrSplit[i10]) : 0;
                    int i12 = i10 < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i10]) : 0;
                    if (i11 != i12) {
                        return i11 > i12;
                    }
                    i10++;
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static /* synthetic */ void oZ7qYn(DialogInterface.OnClickListener onClickListener, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        onClickListener.onClick(dialogInterface, i10);
        eszJ2B0a = null;
    }

    public static /* synthetic */ void osx7Pl0E(DialogInterface.OnCancelListener onCancelListener, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        onCancelListener.onCancel(dialogInterface);
        eszJ2B0a = null;
    }

    public static String oyaOvpOs(int i10, Intent intent) {
        if (intent != null) {
            intent.hasExtra("deeplink");
            intent.getBooleanExtra("authError", false);
            intent.hasExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME);
            if (intent.hasExtra("deeplink")) {
                return "DEEPLINK";
            }
            if (intent.getBooleanExtra("authError", false)) {
                return "RT_EXPIRY";
            }
            if (i10 == 233 && intent.hasExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME)) {
                return MethodQueueObject.LOGOUT;
            }
        }
        if (i10 == -1) {
            return "LOGOUT_ALL_DEVICES";
        }
        if (i10 == 111) {
            return "HAMBURGER_MENU_CLICK";
        }
        if (i10 != 233) {
            return i10 != 567 ? p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY : "H5_BRIDGE_CALL";
        }
        return "APP_LAUNCH";
    }

    public static void q1ORKN(Context context, XbU7b xbU7b, W7Cnq5 w7Cnq5) {
        if (CJRAppUtility.isNetworkAvailable(context)) {
            xbU7b.eszJ2B0a();
        } else {
            gOqrBax(context, context.getString(p261ig.NUIvmoc.no_connection), context.getString(p261ig.NUIvmoc.no_internet), new AAnYcst(context, xbU7b, w7Cnq5), new RFQ3AA8(w7Cnq5));
        }
    }

    public static void qLLw0g(Context context, XbU7b xbU7b) {
        if (CJRAppUtility.isNetworkAvailable(context)) {
            xbU7b.eszJ2B0a();
        } else {
            yiLiUsMh(context, context.getString(p261ig.NUIvmoc.no_connection), context.getString(p261ig.NUIvmoc.no_internet), new MY3jR(context, xbU7b));
        }
    }

    public static String rJCQt16(List list, Context context) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String iccId = ((SubscriptionInfo) list.get(i10)).getIccId();
            if (!TextUtils.isEmpty(iccId)) {
                sb2.append(iccId);
                if (i10 < list.size() - 1) {
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    public static ArrayList rjljd6i(ArrayList arrayList, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Context context) {
        if (i10 == -1) {
            arrayList.add(context.getString(p261ig.NUIvmoc.no_connection));
            arrayList.add(CJRConstants.APP);
            return arrayList;
        }
        ApiErrorResModel apiErrorResModelQLLw0g = UjGBKKw.qLLw0g(new p475pg.U080F(i10, iJRPaytmDataModel, networkCustomError));
        if (apiErrorResModelQLLw0g != null) {
            arrayList.add(apiErrorResModelQLLw0g.getResponseMessage());
            arrayList.add("api");
            arrayList.add(apiErrorResModelQLLw0g.getResponseCode());
        }
        return arrayList;
    }

    public static void rrOpSI(FragmentManager fragmentManager, String str) {
        IvrBottomFragment ivrBottomFragmentEszJ2B0a = IvrBottomFragment.INSTANCE.eszJ2B0a(str);
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        uvR31TdRtsRj.ivfTYNl(ivrBottomFragmentEszJ2B0a, IvrBottomFragment.class.getName());
        uvR31TdRtsRj.qLLw0g();
    }

    public static List rtsRj() {
        String strQLLw0g = p261ig.LNd998w.bsO5Vo().qLLw0g();
        ArrayList arrayList = new ArrayList(Arrays.asList(strQLLw0g.substring(1, strQLLw0g.length() - 1).trim().split(",")));
        String.valueOf(arrayList.size());
        return arrayList;
    }

    public static void sMxPLer(Fragment fragment) {
        if (fragment == null || fragment.getActivity() == null || fragment.getView().getRootView() == null) {
            return;
        }
        ((InputMethodManager) fragment.getActivity().getSystemService("input_method")).hideSoftInputFromWindow(fragment.getView().getRootView().getWindowToken(), 0);
    }

    public static void sVizei(Activity activity, Fragment fragment, boolean z10) {
        HintRequest.MY3jR mY3jR = new HintRequest.MY3jR();
        if (z10) {
            mY3jR.eLbhX59K(true);
        } else {
            mY3jR.aXYSYCVY(true);
        }
        PendingIntent pendingIntentZ3luKc = y43rtgh.MY3jR.eszJ2B0a(activity).z3luKc(mY3jR.eszJ2B0a());
        if (pendingIntentZ3luKc == null || pendingIntentZ3luKc.getIntentSender() == null) {
            return;
        }
        try {
            if (fragment != null) {
                fragment.startIntentSenderForResult(pendingIntentZ3luKc.getIntentSender(), 1094, null, 0, 0, 0, null);
            } else {
                activity.startIntentSenderForResult(pendingIntentZ3luKc.getIntentSender(), 1094, null, 0, 0, 0);
            }
        } catch (ActivityNotFoundException e10) {
            e10.getMessage();
        } catch (IntentSender.SendIntentException e11) {
            e11.getMessage();
        }
    }

    public static void sgXstV(Context context) {
        if (context == null) {
            return;
        }
        com.airbnb.lottie.AXWzg4r.yxejkub(context.getApplicationContext(), "Payments-Loader.json", "Payments-Loader");
    }

    public static void uTIfLNK0(AppCompatActivity appCompatActivity) {
        String strIQPti = p497q7.Lx1jI.iQPti(OauthModule.uTIfLNK0().getApplicationContext());
        if (TextUtils.isEmpty(strIQPti)) {
            strIQPti = p497q7.Lx1jI.jQ1un5PA(OauthModule.uTIfLNK0().getApplicationContext());
        }
        if (fk0tr() || !TextUtils.isEmpty(strIQPti)) {
            return;
        }
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        if (oAuthPreferenceHelper.c1pvtY() == -1) {
            oAuthPreferenceHelper.zgyCN88q(System.currentTimeMillis());
            oAuthPreferenceHelper.pGHyP(0);
        } else {
            if (TextUtils.isEmpty(p261ig.LNd998w.bsO5Vo().ax4dV())) {
                return;
            }
            String[] strArrSplit = p261ig.LNd998w.bsO5Vo().ax4dV().split(",");
            int iSMxPLer = oAuthPreferenceHelper.sMxPLer();
            if (iSMxPLer >= strArrSplit.length) {
                iSMxPLer = strArrSplit.length - 1;
            }
            if (System.currentTimeMillis() - oAuthPreferenceHelper.c1pvtY() > ((long) Integer.parseInt(strArrSplit[iSMxPLer])) * BonusExtensionDefaults.MILLIS_PER_DAY) {
                aNB31q(appCompatActivity);
            }
        }
    }

    public static void uYRSwDm(Activity activity, String str) {
        if (TextUtils.isEmpty(str)) {
            str = activity.getString(p261ig.NUIvmoc.some_went_wrong);
        }
        p416ng.AAnYcst.rjljd6i(activity, str, null);
    }

    public static void wZvYQ(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public static boolean wtGiK9b(Context context) {
        return !OauthModule.q1ORKN().mTWLV() && nyeBEo(context, p261ig.LNd998w.bsO5Vo().uYRSwDm());
    }

    public static void ydGaB1bU(Activity activity, Fragment fragment) {
        HintRequest.MY3jR mY3jR = new HintRequest.MY3jR();
        mY3jR.aXYSYCVY(true);
        PendingIntent pendingIntentZ3luKc = y43rtgh.MY3jR.eszJ2B0a(activity).z3luKc(mY3jR.eszJ2B0a());
        if (pendingIntentZ3luKc == null || pendingIntentZ3luKc.getIntentSender() == null) {
            return;
        }
        try {
            if (fragment != null) {
                fragment.startIntentSenderForResult(pendingIntentZ3luKc.getIntentSender(), 1095, null, 0, 0, 0, null);
            } else {
                activity.startIntentSenderForResult(pendingIntentZ3luKc.getIntentSender(), 1095, null, 0, 0, 0);
            }
        } catch (ActivityNotFoundException e10) {
            e10.getMessage();
        } catch (IntentSender.SendIntentException e11) {
            e11.getMessage();
        }
    }

    public static void yiLiUsMh(Context context, String str, String str2, final DialogInterface.OnClickListener onClickListener) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        AlertDialog alertDialog = eszJ2B0a;
        if (alertDialog != null && alertDialog.isShowing() && eszJ2B0a.getWindow().isActive()) {
            eszJ2B0a.dismiss();
            eszJ2B0a = null;
        }
        if (context != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(str);
            builder.setMessage(str2);
            builder.setCancelable(false);
            builder.setNegativeButton(context.getString(p261ig.NUIvmoc.dismiss), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.utils.ECK8f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    OAuthUtils.eszJ2B0a(dialogInterface, i10);
                }
            });
            builder.setPositiveButton(context.getString(p261ig.NUIvmoc.network_try_again), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.utils.ZTkvew3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    OAuthUtils.oZ7qYn(onClickListener, dialogInterface, i10);
                }
            });
            eszJ2B0a = builder.create();
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            eszJ2B0a.show();
        }
    }

    public static List yxejkub() {
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        List<SubscriptionInfo> arrayList = new ArrayList<>();
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(applicationContext, "android.permission.READ_PHONE_STATE") != 0) {
            return arrayList;
        }
        try {
            arrayList = ((SubscriptionManager) applicationContext.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList();
        } catch (SecurityException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public static boolean z3luKc(String str) {
        if (OauthModule.q1ORKN().oyaOvpOs()) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^([6,7,8,9]{1}+[0-9]{9})$").matcher(str).find();
    }

    public static /* synthetic */ void zDWsfFRp(DialogInterface.OnClickListener onClickListener, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        onClickListener.onClick(dialogInterface, i10);
        eszJ2B0a = null;
    }

    public static void zPJpxWz(Context context, String str, String str2) {
        HashMap mapDUI84 = OAuthPreferenceHelper.eszJ2B0a.dUI84();
        ArrayList arrayList = new ArrayList();
        String str3 = "";
        String strValueOf = mapDUI84.containsKey("campaign") ? String.valueOf(mapDUI84.get("campaign")) : "";
        String strValueOf2 = mapDUI84.containsKey("shortlink") ? String.valueOf(mapDUI84.get("shortlink")) : "";
        String strValueOf3 = mapDUI84.containsKey("referral_unique_link") ? String.valueOf(mapDUI84.get("referral_unique_link")) : "";
        if (mapDUI84.containsKey("is_first_launch")) {
            str3 = ((Boolean) mapDUI84.get("is_first_launch")).booleanValue() ? DataProviderConfig.RENDER_MODE_DEFERRED : "non deferred";
        }
        arrayList.add(strValueOf);
        arrayList.add(strValueOf2);
        arrayList.add(strValueOf3);
        arrayList.add("not_log_in");
        arrayList.add(str3);
        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(context, "ReferralAppsFlyer", str, arrayList, null, str2, "oauth", null);
    }
}
