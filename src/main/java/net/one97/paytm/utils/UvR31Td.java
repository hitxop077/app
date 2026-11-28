package net.one97.paytm.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.ErrorUtils;
import java.util.HashMap;
import net.one97.paytm.common.entity.CJRContingency;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.CJRSelectCityModel;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class UvR31Td {
    public static long aXYSYCVY = 0;
    public static long eLbhX59K = 1000;
    public static p136ed.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class AAnYcst implements q7.AXWzg4r.U080F {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ NetworkCustomError eszJ2B0a;

        public AAnYcst(NetworkCustomError networkCustomError, Context context, String str) {
            this.eszJ2B0a = networkCustomError;
            this.aXYSYCVY = context;
            this.eLbhX59K = str;
        }

        @Override // q7.AXWzg4r.U080F
        public void onDialogDismissed() {
            p497q7.Lx1jI.mVyDwN(this.eszJ2B0a.getUrl(), this.eszJ2B0a.getMessage(), this.aXYSYCVY, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(Context context, String str, String str2) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (TextUtils.isEmpty(networkCustomError.getMessage()) || !networkCustomError.getMessage().equalsIgnoreCase("503")) {
                return;
            }
            String string = this.njNibPNp.getResources().getString(p497q7.Db8eU7XV.contingency_503_message);
            p497q7.Lx1jI.iu8f9oI(this.njNibPNp, this.njNibPNp.getResources().getString(p497q7.Db8eU7XV.contingency_503_title), string);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            CJRContingency cJRContingency;
            if (!(iJRPaytmDataModel instanceof CJRContingency) || (cJRContingency = (CJRContingency) iJRPaytmDataModel) == null) {
                return;
            }
            if (!cJRContingency.getStatus()) {
                p497q7.Lx1jI.iu8f9oI(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
                return;
            }
            UvR31Td.eszJ2B0a = p136ed.XbU7b.eLbhX59K();
            Intent intent = new Intent(this.njNibPNp, (Class<?>) UvR31Td.eszJ2B0a.getActivityMap().get(p136ed.MY3jR.EnumC1348MY3jR.WebViewActivity));
            intent.putExtra("url", cJRContingency.getUrl());
            intent.putExtra("title", cJRContingency.getMessage());
            intent.putExtra("From", "Contingency");
            intent.putExtra(p497q7.SFMiYa.MAINTENANCE, false);
            intent.putExtra(p497q7.SFMiYa.MAINTAINANCE_ERROR_503, true);
            intent.putExtra("Close", cJRContingency.getClose());
            intent.putExtra("alert_title", this.vo5p9AUA);
            intent.putExtra("alert_message", this.gmzPK);
            intent.addFlags(67108864);
            intent.addFlags(268435456);
            this.njNibPNp.startActivity(intent);
            ((Activity) this.njNibPNp).finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ CJRCommonNetworkCall vo5p9AUA;

        public RFQ3AA8(Context context, CJRCommonNetworkCall cJRCommonNetworkCall) {
            this.njNibPNp = context;
            this.vo5p9AUA = cJRCommonNetworkCall;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            if (!p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
                UvR31Td.bsO5Vo(this.vo5p9AUA, this.njNibPNp);
                return;
            }
            CJRCommonNetworkCall cJRCommonNetworkCall = this.vo5p9AUA;
            if (cJRCommonNetworkCall != null) {
                cJRCommonNetworkCall.performNetworkRequest();
            }
        }
    }

    public static /* synthetic */ void aXYSYCVY(boolean z10, Fragment fragment, Intent intent, int i10) {
        if (z10) {
            fragment.startActivityForResult(intent, i10);
        } else {
            fragment.startActivity(intent);
        }
    }

    public static void bsO5Vo(CJRCommonNetworkCall cJRCommonNetworkCall, Context context) {
        sMxPLer(cJRCommonNetworkCall, context, null);
    }

    public static void c1pvtY(Context context, Exception exc, String str) {
        if (context == null || exc == null) {
            return;
        }
        NetworkCustomError networkCustomError = (NetworkCustomError) exc;
        String string = context.getString(p497q7.Db8eU7XV.error_dialog_title);
        String string2 = context.getString(p497q7.Db8eU7XV.error_dialog_message);
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(context);
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str2 = "/" + strZDWsfFRp;
            if (string2.contains(str2)) {
                string2 = string2.replace(str2, "");
            }
        }
        String strELbhX59K = p497q7.VVpVRy.eLbhX59K(context);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (string2.contains(str3)) {
                string2 = string2.replace(str3, "");
            }
        }
        p497q7.AXWzg4r.oyaOvpOs(context, string, string2, new AAnYcst(networkCustomError, context, str));
    }

    public static boolean dUI84(CJRRechargeCart cJRRechargeCart, Context context, String str) {
        for (CJRCartProduct cJRCartProduct : cJRRechargeCart.getCart().getCartItems()) {
            if (cJRCartProduct.getError() != null) {
                String errorCode = cJRCartProduct.getErrorCode();
                if (!TextUtils.isEmpty(errorCode) && ("CT_CP_4001".equalsIgnoreCase(errorCode) || "CT_CP_4010".equalsIgnoreCase(errorCode))) {
                    p497q7.Lx1jI.iu8f9oI(context, context.getResources().getString(p497q7.Db8eU7XV.title_msg_for_deals), context.getResources().getString(p497q7.Db8eU7XV.error_msg_for_deals));
                    return true;
                }
                String errorTitle = cJRCartProduct.getErrorTitle();
                if (errorTitle == null || errorTitle.trim().length() <= 0) {
                    p497q7.Lx1jI.iu8f9oI(context, str, cJRCartProduct.getError());
                } else {
                    p497q7.Lx1jI.iu8f9oI(context, errorTitle, cJRCartProduct.getError());
                }
                return true;
            }
        }
        if (cJRRechargeCart.getCart().getError() == null) {
            return false;
        }
        if (cJRRechargeCart.getCart() != null) {
            String errorTitle2 = cJRRechargeCart.getCart().getErrorTitle();
            if (errorTitle2 != null && errorTitle2.trim().length() > 0) {
                str = errorTitle2;
            }
            p497q7.Lx1jI.iu8f9oI(context, str, cJRRechargeCart.getCart().getError());
        } else {
            p497q7.Lx1jI.iu8f9oI(context, context.getResources().getString(p497q7.Db8eU7XV.network_error_heading), context.getResources().getString(p497q7.Db8eU7XV.network_error_message));
        }
        return true;
    }

    public static void eImdmIyv(Activity activity, Fragment fragment, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        if (activity == null || activity.isFinishing() || !(exc instanceof NetworkCustomError)) {
            return;
        }
        String string = TextUtils.isEmpty(null) ? activity.getResources().getString(p497q7.Db8eU7XV.message_401_410) : null;
        if (TextUtils.isEmpty(null)) {
            activity.getResources().getString(p497q7.Db8eU7XV.title_401_410);
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str2 = "/" + strZDWsfFRp;
            if (!TextUtils.isEmpty(string) && string.contains(str2)) {
                string = string.replace(str2, "");
            }
        }
        String strELbhX59K = p497q7.VVpVRy.eLbhX59K(activity);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (!TextUtils.isEmpty(string) && string.contains(str3)) {
                string.replace(str3, "");
            }
        }
        String strZDWsfFRp2 = p497q7.VVpVRy.zDWsfFRp(activity);
        LzHtV.eLbhX59K().ivfTYNl(activity);
        eszJ2B0a = p136ed.XbU7b.eLbhX59K();
        Intent intent = new Intent(activity, (Class<?>) eszJ2B0a.getActivityMap().get(p136ed.MY3jR.EnumC1348MY3jR.AuthActivity));
        if (p497q7.AliKj1I.eszJ2B0a()) {
            intent.setFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        }
        intent.putExtra("authError", true);
        intent.putExtra(p497q7.SFMiYa.EXTRA_PREV_TOKEN, strZDWsfFRp2);
        intent.putExtra(p497q7.SFMiYa.EXTRA_FINISH_CURRENT, z10);
        if (str != null) {
            intent.putExtra("resultant activity", str);
            intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
        }
        if (bundle != null) {
            intent.putExtra("resultant activity_bundle", bundle);
        }
        intent.putExtra("VERTICAL_NAME", activity.getClass().getCanonicalName());
        intent.addFlags(536870912);
        gA0EO(activity, intent, z11, 3);
    }

    public static void eTQUrp(Activity activity, String str, Bundle bundle, Exception exc) {
        nyeBEo(activity, str, bundle, exc, true);
    }

    public static /* synthetic */ void eszJ2B0a(boolean z10, Activity activity, Intent intent, int i10) {
        if (z10) {
            activity.startActivityForResult(intent, i10);
        } else {
            activity.startActivity(intent);
        }
    }

    public static void gA0EO(final Activity activity, final Intent intent, final boolean z10, final int i10) {
        if (SystemClock.elapsedRealtime() - aXYSYCVY <= eLbhX59K) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.utils.QChIE25g
                @Override // java.lang.Runnable
                public final void run() {
                    UvR31Td.eszJ2B0a(z10, activity, intent, i10);
                }
            });
        } else if (z10) {
            activity.startActivityForResult(intent, i10);
        } else {
            activity.startActivity(intent);
        }
        aXYSYCVY = SystemClock.elapsedRealtime();
    }

    public static boolean ivfTYNl(Context context, Exception exc) {
        if (context == null || exc == null) {
            return true;
        }
        NetworkCustomError networkCustomError = (NetworkCustomError) exc;
        String message = networkCustomError.getMessage();
        if ("parsing_error".equalsIgnoreCase(message)) {
            return false;
        }
        String alertTitle = networkCustomError.getAlertTitle();
        String alertMessage = networkCustomError.getAlertMessage();
        if (TextUtils.isEmpty(alertTitle) || TextUtils.isEmpty(alertMessage)) {
            CJRError displayError = ErrorUtils.getDisplayError(message, context);
            alertTitle = displayError.getTitle();
            alertMessage = displayError.getMessage() + "(" + networkCustomError.getUrl() + " | HTTP " + networkCustomError.getMessage() + ")";
        }
        if (message == null || !message.equalsIgnoreCase(String.valueOf(503))) {
            p497q7.Lx1jI.iu8f9oI(context, alertTitle, alertMessage);
            return true;
        }
        mTWLV(context, alertMessage, alertTitle);
        return true;
    }

    public static String jAM6dcNA(Context context, String str, String str2) {
        return oZ7qYn(context, str, str2, null);
    }

    public static void jdF33N(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11, int i10) {
        if (activity == null || activity.isFinishing() || !(exc instanceof NetworkCustomError)) {
            return;
        }
        String string = TextUtils.isEmpty(null) ? activity.getResources().getString(p497q7.Db8eU7XV.message_401_410) : null;
        if (TextUtils.isEmpty(null)) {
            activity.getResources().getString(p497q7.Db8eU7XV.title_401_410);
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str2 = "/" + strZDWsfFRp;
            if (!TextUtils.isEmpty(string) && string.contains(str2)) {
                string = string.replace(str2, "");
            }
        }
        String strELbhX59K = p497q7.VVpVRy.eLbhX59K(activity);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (!TextUtils.isEmpty(string) && string.contains(str3)) {
                string.replace(str3, "");
            }
        }
        String strZDWsfFRp2 = p497q7.VVpVRy.zDWsfFRp(activity);
        LzHtV.eLbhX59K().ivfTYNl(activity);
        eszJ2B0a = p136ed.XbU7b.eLbhX59K();
        Intent intent = new Intent(activity, (Class<?>) eszJ2B0a.getActivityMap().get(p136ed.MY3jR.EnumC1348MY3jR.AuthActivity));
        if (p497q7.AliKj1I.eszJ2B0a()) {
            intent.setFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        }
        intent.putExtra("authError", true);
        intent.putExtra(p497q7.SFMiYa.EXTRA_PREV_TOKEN, strZDWsfFRp2);
        intent.putExtra(p497q7.SFMiYa.EXTRA_FINISH_CURRENT, z10);
        if (str != null) {
            intent.putExtra("resultant activity", str);
            intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
        }
        if (bundle != null) {
            intent.putExtra("resultant activity_bundle", bundle);
        }
        intent.putExtra("VERTICAL_NAME", activity.getClass().getCanonicalName());
        intent.addFlags(536870912);
        gA0EO(activity, intent, z11, i10);
    }

    public static void mK94T(Activity activity, Fragment fragment, String str, Bundle bundle, Exception exc, boolean z10, boolean z11, int i10) {
        if (activity == null || activity.isFinishing() || !(exc instanceof NetworkCustomError)) {
            return;
        }
        String string = TextUtils.isEmpty(null) ? activity.getResources().getString(p497q7.Db8eU7XV.message_401_410) : null;
        if (TextUtils.isEmpty(null)) {
            activity.getResources().getString(p497q7.Db8eU7XV.title_401_410);
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str2 = "/" + strZDWsfFRp;
            if (!TextUtils.isEmpty(string) && string.contains(str2)) {
                string = string.replace(str2, "");
            }
        }
        String strELbhX59K = p497q7.VVpVRy.eLbhX59K(activity);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (!TextUtils.isEmpty(string) && string.contains(str3)) {
                string.replace(str3, "");
            }
        }
        String strZDWsfFRp2 = p497q7.VVpVRy.zDWsfFRp(activity);
        LzHtV.eLbhX59K().ivfTYNl(activity);
        eszJ2B0a = p136ed.XbU7b.eLbhX59K();
        Intent intent = new Intent(activity, (Class<?>) eszJ2B0a.getActivityMap().get(p136ed.MY3jR.EnumC1348MY3jR.AuthActivity));
        if (p497q7.AliKj1I.eszJ2B0a()) {
            intent.setFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        }
        intent.putExtra("authError", true);
        intent.putExtra(p497q7.SFMiYa.EXTRA_PREV_TOKEN, strZDWsfFRp2);
        intent.putExtra(p497q7.SFMiYa.EXTRA_FINISH_CURRENT, z10);
        if (str != null) {
            intent.putExtra("resultant activity", str);
            intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
        }
        if (bundle != null) {
            intent.putExtra("resultant activity_bundle", bundle);
        }
        intent.putExtra("VERTICAL_NAME", activity.getClass().getCanonicalName());
        intent.addFlags(536870912);
        gA0EO(activity, intent, z11, i10);
    }

    public static void mTWLV(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        String strDUI84 = p136ed.W7Cnq5.dUI84();
        if (strDUI84 == null) {
            p497q7.Lx1jI.iu8f9oI(context, str2, str);
            return;
        }
        String strELbhX59K = p497q7.Lx1jI.eLbhX59K(context, strDUI84);
        String strELbhX59K2 = p497q7.VVpVRy.eLbhX59K(context);
        if (!TextUtils.isEmpty(strELbhX59K2)) {
            strELbhX59K = strELbhX59K + "&cart_id=" + strELbhX59K2;
        }
        new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(strELbhX59K).setPath(null).setRequestHeaders(p497q7.Lx1jI.osx7Pl0E(new HashMap(), context)).setRequestQueryParamsMap(null).setRequestBody(null).setModel(new CJRContingency()).setPaytmCommonApiListener(new MY3jR(context, str2, str)).setDisplayErrorDialogContent(null).build().performNetworkRequest();
    }

    public static void n84TFkA9(String str, Context context, PaytmCommonApiListener paytmCommonApiListener) {
        String str2 = str + "-IN";
        p136ed.W7Cnq5.aXYSYCVY();
        new HashMap().put("session_token", p497q7.VVpVRy.zDWsfFRp(context));
        try {
            new JSONObject().put("language", str2);
        } catch (JSONException e10) {
            e10.getMessage();
        } catch (Exception e11) {
            e11.getMessage();
        }
    }

    public static void nyeBEo(Activity activity, String str, Bundle bundle, Exception exc, boolean z10) {
        wtGiK9b(activity, str, bundle, exc, z10, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00de A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x010a A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0112 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x011a A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0121 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x012a A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0133 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x013a A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015a A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0175 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0180  */
    /* JADX WARN: Code duplicated, block: B:76:0x0184 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0141, B:70:0x015a, B:71:0x0162, B:73:0x0175, B:76:0x0184, B:77:0x018b), top: B:86:0x00c2 }] */
    public static String oZ7qYn(Context context, String str, String str2, CJRSelectCityModel cJRSelectCityModel) {
        String strH50zL1N;
        String strSxIF4R1;
        String str3;
        String str4;
        String str5;
        long j10;
        String str6;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String strMdZSo;
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        if (cJRSelectCityModel == null || TextUtils.isEmpty(cJRSelectCityModel.getLatitude()) || TextUtils.isEmpty(cJRSelectCityModel.getLongitude())) {
            strH50zL1N = p497q7.Lx1jI.h50zL1N(context);
            strSxIF4R1 = p497q7.Lx1jI.sxIF4R1(context);
        } else {
            strH50zL1N = cJRSelectCityModel.getLatitude();
            strSxIF4R1 = cJRSelectCityModel.getLongitude();
        }
        String str7 = strSxIF4R1;
        String str8 = strH50zL1N;
        String str9 = Build.MANUFACTURER;
        String str10 = Build.MODEL;
        String str11 = Build.VERSION.RELEASE;
        String strNCkWf = p497q7.Lx1jI.nCkWf(context);
        String str12 = Build.DEVICE;
        String property = System.getProperty("http.agent");
        String strGbFHS2 = p497q7.Lx1jI.gbFHS2(context);
        String strCeTXybVl = p497q7.Lx1jI.ceTXybVl(context);
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String strR5PETn = p497q7.Lx1jI.r5PETn(context);
        try {
            str3 = strGbFHS2;
            try {
                str4 = strNCkWf;
                try {
                    str5 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException e10) {
                    e = e10;
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e.getMessage();
                    }
                    str5 = null;
                }
            } catch (PackageManager.NameNotFoundException e11) {
                e = e11;
                str4 = strNCkWf;
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e.getMessage();
                }
                str5 = null;
                if (p497q7.Lx1jI.ywA25jds(context)) {
                    strMdZSo = p497q7.Lx1jI.mdZSo(context);
                    if (TextUtils.isEmpty(strMdZSo)) {
                        j10 = 0;
                    } else {
                        j10 = 0;
                    }
                } else {
                    j10 = 0;
                }
                str6 = str5;
                jSONObject3.put("user_id", j10);
                if (strCeTXybVl != null) {
                    jSONObject3.put("ga_id", strCeTXybVl);
                }
                jSONObject3.put("experiment_id", p497q7.SFMiYa.EXPERIMENT_ID);
                if (str8 != null) {
                    jSONObject5.put(SDKConstants.LATITUDE, str8);
                }
                if (str7 != null) {
                    jSONObject5.put("long", str7);
                }
                if (property != null) {
                    jSONObject6.put("ua", property);
                }
                if (strR5PETn != null) {
                    jSONObject6.put(ContactsConstant.IP, strR5PETn);
                }
                jSONObject6.put("ip_v6", "");
                if (str9 != null) {
                    jSONObject6.put(p497q7.SFMiYa.INSURANCE_MAKE, str9);
                }
                if (str10 != null) {
                    jSONObject6.put("model_1", str10);
                }
                if (str11 != null) {
                    jSONObject6.put("osv", str11);
                }
                if (str12 != null) {
                    jSONObject6.put("hwv", str12);
                }
                if (str4 != null) {
                    jSONObject6.put("connection_type", str4);
                }
                if (str3 != null) {
                    jSONObject6.put("carrier", str3);
                }
                if (strCeTXybVl != null) {
                    jSONObject6.put("aaid", strCeTXybVl);
                }
                if (string != null) {
                    jSONObject6.put("browser_uuid", string);
                }
                jSONObject6.put("device_type", "PHONE");
                jSONObject6.put("os", SDKConstants.OS_TYPE);
                jSONObject4.put(PaytmDbTables$ContactLogColumns.USER, jSONObject3);
                if (str6 != null) {
                    jSONObject4.put("version", str6);
                }
                jSONObject4.put(TransactionDetailsV2Fragment.GOOGLE_GEO, jSONObject5);
                jSONObject4.put(p497q7.SFMiYa.COUNTLY_KEY_DEVICE, jSONObject6);
                jSONObject4.put("channel", SDKConstants.APP);
                if (str != null) {
                    jSONObject2 = jSONObject8;
                    jSONObject2.put("prev_page", str);
                } else {
                    jSONObject2 = jSONObject8;
                }
                if (str2 != null) {
                    jSONObject2.put("current_page", str2);
                }
                jSONObject2.put("referer_ui_element", "");
                jSONObject = jSONObject7;
                try {
                    jSONObject.put("context", jSONObject4);
                    jSONObject.put("tracking", jSONObject2);
                } catch (Exception e12) {
                    e = e12;
                    e.getMessage();
                }
                return jSONObject.toString();
            }
        } catch (PackageManager.NameNotFoundException e13) {
            e = e13;
            str3 = strGbFHS2;
        }
        if (p497q7.Lx1jI.ywA25jds(context)) {
            strMdZSo = p497q7.Lx1jI.mdZSo(context);
            if (TextUtils.isEmpty(strMdZSo) || !TextUtils.isDigitsOnly(strMdZSo)) {
                j10 = 0;
            } else {
                try {
                    j10 = Long.parseLong(strMdZSo);
                } catch (NumberFormatException unused) {
                    j10 = 0;
                }
            }
        } else {
            j10 = 0;
        }
        str6 = str5;
        try {
            jSONObject3.put("user_id", j10);
            if (strCeTXybVl != null) {
                jSONObject3.put("ga_id", strCeTXybVl);
            }
            jSONObject3.put("experiment_id", p497q7.SFMiYa.EXPERIMENT_ID);
            if (str8 != null) {
                jSONObject5.put(SDKConstants.LATITUDE, str8);
            }
            if (str7 != null) {
                jSONObject5.put("long", str7);
            }
            if (property != null) {
                jSONObject6.put("ua", property);
            }
            if (strR5PETn != null) {
                jSONObject6.put(ContactsConstant.IP, strR5PETn);
            }
            jSONObject6.put("ip_v6", "");
            if (str9 != null) {
                jSONObject6.put(p497q7.SFMiYa.INSURANCE_MAKE, str9);
            }
            if (str10 != null) {
                jSONObject6.put("model_1", str10);
            }
            if (str11 != null) {
                jSONObject6.put("osv", str11);
            }
            if (str12 != null) {
                jSONObject6.put("hwv", str12);
            }
            if (str4 != null) {
                jSONObject6.put("connection_type", str4);
            }
            if (str3 != null) {
                jSONObject6.put("carrier", str3);
            }
            if (strCeTXybVl != null) {
                jSONObject6.put("aaid", strCeTXybVl);
            }
            if (string != null) {
                jSONObject6.put("browser_uuid", string);
            }
            jSONObject6.put("device_type", "PHONE");
            jSONObject6.put("os", SDKConstants.OS_TYPE);
            jSONObject4.put(PaytmDbTables$ContactLogColumns.USER, jSONObject3);
            if (str6 != null) {
                jSONObject4.put("version", str6);
            }
            jSONObject4.put(TransactionDetailsV2Fragment.GOOGLE_GEO, jSONObject5);
            jSONObject4.put(p497q7.SFMiYa.COUNTLY_KEY_DEVICE, jSONObject6);
            jSONObject4.put("channel", SDKConstants.APP);
            if (str != null) {
                jSONObject2 = jSONObject8;
                jSONObject2.put("prev_page", str);
            } else {
                jSONObject2 = jSONObject8;
            }
            if (str2 != null) {
                jSONObject2.put("current_page", str2);
            }
            jSONObject2.put("referer_ui_element", "");
            jSONObject = jSONObject7;
            jSONObject.put("context", jSONObject4);
            jSONObject.put("tracking", jSONObject2);
        } catch (Exception e14) {
            e = e14;
            jSONObject = jSONObject7;
        }
        return jSONObject.toString();
    }

    public static boolean osx7Pl0E(CJRRechargeCart cJRRechargeCart, Context context) {
        return dUI84(cJRRechargeCart, context, context.getResources().getString(p497q7.Db8eU7XV.unable_to_proceed));
    }

    public static void oyaOvpOs(String str, String str2) {
        try {
            Ac.HicDZW.ivfTYNl(str, str2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static CJRError q1ORKN(Context context, Exception exc) {
        NetworkCustomError networkCustomError = (NetworkCustomError) exc;
        String message = networkCustomError.getMessage();
        if ("parsing_error".equalsIgnoreCase(message)) {
            return null;
        }
        CJRError cJRError = new CJRError();
        cJRError.setTitle(networkCustomError.getAlertTitle());
        cJRError.setMessage(networkCustomError.getAlertMessage());
        if (TextUtils.isEmpty(cJRError.getTitle()) || TextUtils.isEmpty(cJRError.getMessage())) {
            cJRError = ErrorUtils.getDisplayError(message, context);
            cJRError.setMessage(cJRError.getMessage() + "(" + networkCustomError.getUrl() + " | HTTP " + networkCustomError.getMessage() + ")");
        }
        if (!String.valueOf(503).equalsIgnoreCase(message)) {
            return cJRError;
        }
        mTWLV(context, cJRError.getMessage(), cJRError.getTitle());
        return null;
    }

    public static CJRError qLLw0g(Context context, String str) {
        if (context == null) {
            return null;
        }
        String string = context.getResources().getString(p497q7.Db8eU7XV.message_error_data_display);
        if (!TextUtils.isEmpty(str)) {
            string = string + "(" + str + ")";
        }
        String string2 = context.getResources().getString(p497q7.Db8eU7XV.error_data_display);
        CJRError cJRError = new CJRError();
        cJRError.setTitle(string2);
        cJRError.setMessage(string);
        return cJRError;
    }

    public static void rJCQt16(String str, String str2, Throwable th2) {
        if (p497q7.AliKj1I.eszJ2B0a()) {
            return;
        }
        rjljd6i(str, str2);
        try {
            Ac.HicDZW.zDWsfFRp(th2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void rjljd6i(String str, String str2) {
        try {
            Ac.HicDZW.eLbhX59K(str + " - " + str2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static boolean rtsRj(Context context, Exception exc, String str) {
        String string;
        String string2;
        if (exc instanceof NetworkCustomError) {
            NetworkCustomError networkCustomError = (NetworkCustomError) exc;
            String message = networkCustomError.getMessage();
            if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(p497q7.SFMiYa.FAILURE_ERROR)) {
                if (networkCustomError.getAlertTitle() == null || networkCustomError.getAlertMessage() == null) {
                    return false;
                }
                p497q7.Lx1jI.iu8f9oI(context, networkCustomError.getAlertTitle(), networkCustomError.getAlertMessage());
                return true;
            }
            if ((!TextUtils.isEmpty(String.valueOf(networkCustomError.getStatusCode())) && networkCustomError.getStatusCode() == 499) || networkCustomError.getStatusCode() == 502 || networkCustomError.getStatusCode() == 503 || networkCustomError.getStatusCode() == 504) {
                string2 = networkCustomError.getAlertMessage();
                string = networkCustomError.getAlertTitle();
            } else {
                string = null;
                string2 = null;
            }
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                if (networkCustomError.getStatusCode() == 499) {
                    string2 = context.getResources().getString(p497q7.Db8eU7XV.message_499);
                    string = context.getResources().getString(p497q7.Db8eU7XV.title_499);
                } else if (networkCustomError.getStatusCode() == 502) {
                    string2 = context.getResources().getString(p497q7.Db8eU7XV.message_502);
                    string = context.getResources().getString(p497q7.Db8eU7XV.title_502);
                } else if (networkCustomError.getStatusCode() == 503) {
                    string2 = context.getResources().getString(p497q7.Db8eU7XV.message_503);
                    string = context.getResources().getString(p497q7.Db8eU7XV.title_503);
                } else if (networkCustomError.getStatusCode() == 504) {
                    string2 = context.getResources().getString(p497q7.Db8eU7XV.message_504);
                    string = context.getResources().getString(p497q7.Db8eU7XV.title_504);
                }
            }
            if (!TextUtils.isEmpty(string2)) {
                if (networkCustomError.getStatusCode() == 503) {
                    mTWLV(context, string2, string);
                    return true;
                }
                c1pvtY(context, networkCustomError, str);
                return true;
            }
        }
        return false;
    }

    public static void sMxPLer(CJRCommonNetworkCall cJRCommonNetworkCall, Context context, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getResources().getString(p497q7.Db8eU7XV.no_connection));
        builder.setMessage(context.getResources().getString(p497q7.Db8eU7XV.no_internet));
        builder.setPositiveButton(context.getResources().getString(p497q7.Db8eU7XV.network_retry_yes), new RFQ3AA8(context, cJRCommonNetworkCall));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        builder.show();
    }

    public static void uTIfLNK0(Activity activity, Exception exc, String str, Bundle bundle, boolean z10) {
        if (activity == null || activity.isFinishing() || exc == null || !(exc instanceof NetworkCustomError)) {
            return;
        }
        NetworkCustomError networkCustomError = (NetworkCustomError) exc;
        if ((networkCustomError.getMessage() != null && (networkCustomError.getMessage().equalsIgnoreCase("401") || networkCustomError.getMessage().equalsIgnoreCase("410"))) || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 403) {
            eTQUrp(activity, str, bundle, networkCustomError);
            return;
        }
        String fullUrl = networkCustomError.getFullUrl();
        if (TextUtils.isEmpty(fullUrl)) {
            return;
        }
        if (fullUrl.contains(p136ed.W7Cnq5.eLbhX59K() + "")) {
            rtsRj(activity, networkCustomError, p497q7.SFMiYa.AUTH_ERROR_MAIL);
            return;
        }
        if (!fullUrl.contains(p136ed.W7Cnq5.ivfTYNl() + "")) {
            if (!fullUrl.contains(p136ed.W7Cnq5.zDWsfFRp() + "")) {
                if (fullUrl.contains(p136ed.W7Cnq5.osx7Pl0E() + "")) {
                    rtsRj(activity, networkCustomError, p497q7.SFMiYa.WALLET_ERROR_MAIL);
                    return;
                }
                return;
            }
        }
        rtsRj(activity, networkCustomError, "error.kyc@paytm.com");
    }

    public static void uYRSwDm(Activity activity, Fragment fragment, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        if (activity == null || activity.isFinishing() || !(exc instanceof NetworkCustomError)) {
            return;
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        LzHtV.eLbhX59K().ivfTYNl(activity);
        eszJ2B0a = p136ed.XbU7b.eLbhX59K();
        Intent intent = new Intent(fragment.getContext(), (Class<?>) eszJ2B0a.getActivityMap().get(p136ed.MY3jR.EnumC1348MY3jR.AuthActivity));
        if (p497q7.AliKj1I.eszJ2B0a()) {
            intent.setFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        }
        intent.putExtra("authError", true);
        intent.putExtra(p497q7.SFMiYa.EXTRA_PREV_TOKEN, strZDWsfFRp);
        intent.putExtra(p497q7.SFMiYa.EXTRA_FINISH_CURRENT, z10);
        if (str != null) {
            intent.putExtra("resultant activity", str);
            intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
        }
        if (bundle != null) {
            intent.putExtra("resultant activity_bundle", bundle);
        }
        intent.putExtra("VERTICAL_NAME", activity.getClass().getCanonicalName());
        intent.addFlags(536870912);
        yxejkub(fragment, intent, z11, 3);
    }

    public static void wtGiK9b(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        String string = TextUtils.isEmpty(null) ? activity.getResources().getString(p497q7.Db8eU7XV.message_401_410) : null;
        if (TextUtils.isEmpty(null)) {
            activity.getResources().getString(p497q7.Db8eU7XV.title_401_410);
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str2 = "/" + strZDWsfFRp;
            if (!TextUtils.isEmpty(string) && string.contains(str2)) {
                string = string.replace(str2, "");
            }
        }
        String strELbhX59K = p497q7.VVpVRy.eLbhX59K(activity);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (!TextUtils.isEmpty(string) && string.contains(str3)) {
                string.replace(str3, "");
            }
        }
        String strZDWsfFRp2 = p497q7.VVpVRy.zDWsfFRp(activity);
        LzHtV.eLbhX59K().ivfTYNl(activity);
        eszJ2B0a = p136ed.XbU7b.eLbhX59K();
        Intent intent = new Intent(activity, (Class<?>) eszJ2B0a.getActivityMap().get(p136ed.MY3jR.EnumC1348MY3jR.AuthActivity));
        if (p497q7.AliKj1I.eszJ2B0a()) {
            intent.setFlags(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        }
        intent.putExtra("authError", true);
        intent.putExtra(p497q7.SFMiYa.EXTRA_PREV_TOKEN, strZDWsfFRp2);
        intent.putExtra(p497q7.SFMiYa.EXTRA_FINISH_CURRENT, z10);
        if (str != null) {
            intent.putExtra("resultant activity", str);
            intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
        }
        if (bundle != null) {
            intent.putExtra("resultant activity_bundle", bundle);
        }
        intent.putExtra("VERTICAL_NAME", activity.getClass().getCanonicalName());
        intent.addFlags(536870912);
        gA0EO(activity, intent, z11, 3);
    }

    public static void yxejkub(final Fragment fragment, final Intent intent, final boolean z10, final int i10) {
        if (SystemClock.elapsedRealtime() - aXYSYCVY <= eLbhX59K) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.utils.UjGBKKw
                @Override // java.lang.Runnable
                public final void run() {
                    UvR31Td.aXYSYCVY(z10, fragment, intent, i10);
                }
            });
        } else if (z10) {
            fragment.startActivityForResult(intent, i10);
        } else {
            fragment.startActivity(intent);
        }
        aXYSYCVY = SystemClock.elapsedRealtime();
    }

    public static String zPJpxWz(CJRHomePageItem cJRHomePageItem) {
        if (TextUtils.isEmpty(cJRHomePageItem.getGACategory())) {
            return cJRHomePageItem.getName();
        }
        return cJRHomePageItem.getGACategory() + "/" + cJRHomePageItem.getName();
    }
}
