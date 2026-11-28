package com.paytmbank.walletnew.utilitycommon;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.FileProvider;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.walletnew.AZpXlk8;
import com.paytmbank.walletnew.InternationalUserConfig;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.SwmaT;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsResponse;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;
import p497q7.JmXmcSi;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class d {
    public static final d eszJ2B0a = new d();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/paytmbank/walletnew/utilitycommon/d$a", "Lcom/google/gson/reflect/TypeToken;", "Lcom/paytmbank/walletnew/PURLX;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends TypeToken<InternationalUserConfig> {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/paytmbank/walletnew/utilitycommon/d$b", "Lcom/google/gson/reflect/TypeToken;", "Lcom/paytmbank/walletnew/PURLX;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends TypeToken<InternationalUserConfig> {
    }

    public static final boolean bsO5Vo() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static final void dUI84(final Activity activity, String msg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            final JmXmcSi jmXmcSi = new JmXmcSi(activity);
            jmXmcSi.eszJ2B0a();
            jmXmcSi.zDWsfFRp(msg);
            jmXmcSi.setCancelable(false);
            jmXmcSi.eLbhX59K(-3, activity.getString(KOcix7AQ.am_international_ok), new View.OnClickListener() { // from class: o9.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.rjljd6i(jmXmcSi, activity, view);
                }
            });
            jmXmcSi.show();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static final InternationalUserConfig ivfTYNl(Context context) {
        String name;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return (InternationalUserConfig) new Gson().fromJson(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_INTERNATIONAL_USER_CONFIG, AddMoneyConstants.AM_INTERNATIONAL_USER_CONFIG), new b().getType());
        } catch (Exception e10) {
            new MY3jR();
            Method enclosingMethod = MY3jR.class.getEnclosingMethod();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(AddMoneyGTMConstants.AM_INTERNATIONAL_USER_CONFIG, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "InternationUserConfigData catch block message: " + e10.getMessage(), "");
            return null;
        }
    }

    public static final Uri jAM6dcNA(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return bsO5Vo() ? eszJ2B0a.uYRSwDm(context, bitmap) : eszJ2B0a.eLbhX59K(context, bitmap);
    }

    public static final void rjljd6i(JmXmcSi jmXmcSi, Activity activity, View view) {
        jmXmcSi.dismiss();
        activity.finish();
    }

    public static final String[] uTIfLNK0(String kycListStr) {
        Intrinsics.checkNotNullParameter(kycListStr, "kycListStr");
        try {
            if (TextUtils.isEmpty(kycListStr)) {
                return null;
            }
            return (String[]) new Gson().fromJson(kycListStr, String[].class);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final InternationalUserConfig zDWsfFRp() {
        return (InternationalUserConfig) new Gson().fromJson(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_INTERNATIONAL_USER_CONFIG, AddMoneyConstants.AM_INTERNATIONAL_USER_CONFIG), new a().getType());
    }

    public final Intent aXYSYCVY(SwmaT subscribeAutoAdd, Activity activity) {
        Intrinsics.checkNotNullParameter(subscribeAutoAdd, "subscribeAutoAdd");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intentForAJRRechargePaymentActivity = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntentForAJRRechargePaymentActivity(activity);
        intentForAJRRechargePaymentActivity.putExtra(ScanNPayPaymentsConstants.PAYMENT_MODE, 2);
        intentForAJRRechargePaymentActivity.putExtra(SFMiYa.ENABLE_PAYTM_INVOKE, true);
        intentForAJRRechargePaymentActivity.putExtra(SFMiYa.ENABLE_PAYTM_TRANSPARENT_INVOKE, false);
        intentForAJRRechargePaymentActivity.putExtra("price", subscribeAutoAdd.a().e().a());
        intentForAJRRechargePaymentActivity.putExtra("nativeSdkEnabled", true);
        intentForAJRRechargePaymentActivity.putExtra("orderid", subscribeAutoAdd.a().b());
        intentForAJRRechargePaymentActivity.putExtra("txnToken", subscribeAutoAdd.a().d());
        intentForAJRRechargePaymentActivity.putExtra("mid", subscribeAutoAdd.a().a());
        intentForAJRRechargePaymentActivity.putExtra("isOffusAppInvokeFlow", true);
        intentForAJRRechargePaymentActivity.putExtra("vertical_name", SFMiYa.INTENT_EXTRA_IS_FROM_AUTO_ADD_MONEY);
        return intentForAJRRechargePaymentActivity;
    }

    public final Uri eLbhX59K(Context context, Bitmap bitmap) throws IOException {
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(KOcix7AQ.title) + System.currentTimeMillis() + ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
        fileOutputStream.close();
        return FileProvider.oZ7qYn(context, AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationId() + ".provider", file);
    }

    public final int eszJ2B0a(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return context.getResources().getIdentifier(key, "string", context.getPackageName());
    }

    public final List mTWLV(String kycListStr) {
        Intrinsics.checkNotNullParameter(kycListStr, "kycListStr");
        try {
            if (TextUtils.isEmpty(kycListStr)) {
                return new ArrayList();
            }
            Object objFromJson = new Gson().fromJson(kycListStr, (Class<Object>) String[].class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return ArraysKt.asList((Object[]) objFromJson);
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public final boolean n84TFkA9(String str) {
        try {
            return AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntfromGTM("amWalletCardRolloutPercentage", 100) > Integer.parseInt(str) % 100;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final void oZ7qYn(String str, Activity activity) {
        if (activity == null || str == null) {
            return;
        }
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().checkDeepLinking(activity, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    public final String osx7Pl0E(String str, Context context) {
        InputStream inputStreamOpen;
        BufferedReader bufferedReader;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (context != null) {
            try {
                AssetManager assets = context.getAssets();
                if (assets == null || (inputStreamOpen = assets.open(str)) == null) {
                    bufferedReader = null;
                } else {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                return "";
            }
        } else {
            bufferedReader = null;
        }
        try {
            Intrinsics.checkNotNull(bufferedReader);
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            return text;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(bufferedReader, th2);
                throw th3;
            }
        }
    }

    public final void oyaOvpOs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AZpXlk8.eszJ2B0a.rjljd6i(context.getApplicationContext(), "amWalletCardBottomSheetShowTime", System.currentTimeMillis(), false);
    }

    public final boolean q1ORKN(JSONObject jo2) {
        Intrinsics.checkNotNullParameter(jo2, "jo");
        return ArraysKt.contains(new String[]{"TXN_SUCCESS", "PENDING", "TXN_FAILURE"}, jo2.optString("STATUS", ""));
    }

    public final boolean qLLw0g(List kycEligibleStateList, String kycStatus) {
        Intrinsics.checkNotNullParameter(kycEligibleStateList, "kycEligibleStateList");
        Intrinsics.checkNotNullParameter(kycStatus, "kycStatus");
        if ((kycEligibleStateList instanceof Collection) && kycEligibleStateList.isEmpty()) {
            return false;
        }
        Iterator it2 = kycEligibleStateList.iterator();
        while (it2.hasNext()) {
            if (StringsKt.equals((String) it2.next(), kycStatus, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean rJCQt16(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (companion.getAddMoneyListener().getBooleanfromGTM("amWalletCardBottomSheetEnabled", false)) {
            long jELbhX59K = AZpXlk8.eszJ2B0a.eLbhX59K(context.getApplicationContext(), "amWalletCardBottomSheetShowTime", 0L, false);
            if (jELbhX59K == 0) {
                return true;
            }
            if ((System.currentTimeMillis() - jELbhX59K) / ((long) 86400000) > companion.getAddMoneyListener().getIntfromGTM("amWalletCardBottomSheetGapInDays", 1)) {
                return true;
            }
        }
        return false;
    }

    public final String rtsRj() {
        return AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_UPGRADE_KYC_PAGE_DEEPLINK, "paytmmp://kyc_module?featuretype=common_mini&open_screen=upgrade_wallet&source=wallet");
    }

    public final boolean sMxPLer(String str) {
        if (str != null) {
            return Pattern.compile("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$").matcher(str).matches();
        }
        return false;
    }

    public final Uri uYRSwDm(Context context, Bitmap bitmap) throws IOException {
        String str = context.getString(KOcix7AQ.title) + System.currentTimeMillis() + ".png";
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/png");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        contentValues.put("is_pending", (Integer) 1);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        OutputStream outputStreamOpenOutputStream = uriInsert != null ? contentResolver.openOutputStream(uriInsert) : null;
        if (outputStreamOpenOutputStream != null) {
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, outputStreamOpenOutputStream);
                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, th2);
                    throw th3;
                }
            }
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.flush();
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.close();
        }
        contentValues.clear();
        contentValues.put("is_pending", (Integer) 0);
        if (uriInsert != null) {
            contentResolver.update(uriInsert, contentValues, null, null);
        }
        return uriInsert;
    }

    public final String yxejkub() {
        CJRUserDetailsResponse.Response response;
        CJRUserDetailsResponse cJRUserDetailsResponseFetchUserDetailsFromCache = CJRFetchUserDetailsManager.fetchUserDetailsFromCache();
        if (cJRUserDetailsResponseFetchUserDetailsFromCache == null || (response = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse()) == null) {
            return null;
        }
        return response.getKycStatus();
    }

    public final boolean zPJpxWz(String kycStatus, String custId) {
        Intrinsics.checkNotNullParameter(kycStatus, "kycStatus");
        Intrinsics.checkNotNullParameter(custId, "custId");
        if (kycStatus.length() == 0) {
            return false;
        }
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        return companion.getAddMoneyListener().getBooleanValueFromGTM("amWalletCardEnabledV2", true) && StringsKt.indexOf$default((CharSequence) companion.getAddMoneyListener().getStringfromGTM("amWalletCardAllowedKycStates", "PAYTM_ADHAAR_OTP_KYC,PAYTM_PRIME_WALLET"), kycStatus, 0, false, 6, (Object) null) > -1 && n84TFkA9(custId);
    }
}
