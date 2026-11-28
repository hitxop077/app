package net.one97.paytm.oauth.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class OAuthPreferenceHelper {
    public static final OAuthPreferenceHelper eszJ2B0a = new OAuthPreferenceHelper();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1, StringsKt.class, "lowercase", "lowercase(Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            String lowerCase = p10.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
    }

    public final void aB0u11(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b(p497q7.SFMiYa.COUNTRY_CODE, value, false);
    }

    public final boolean aNB31q() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).qLLw0g("oauth_tnc_consent_not_updated", false, true);
    }

    public final void aXYSYCVY() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("oauth_cst_phone_number", "", false);
        sVizei();
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext());
        aAnYcstAXYSYCVY.nyeBEo("oauth_sign_up_reminder", -1L, true);
        aAnYcstAXYSYCVY.eTQUrp("location_deny_count", 0, true);
        aAnYcstAXYSYCVY.eTQUrp("oauth_sign_up_gtm_index", 0, true);
        aAnYcstAXYSYCVY.wtGiK9b("oauth_password_strength", "", true);
        aAnYcstAXYSYCVY.eImdmIyv("password_violation", false, true);
        aAnYcstAXYSYCVY.wtGiK9b("oauth_login_method", p497q7.SFMiYa.SIMPLE_LOGIN, true);
        if (wtGiK9b() == -1) {
            aAnYcstAXYSYCVY.eTQUrp("oauth_subscription_id", 0, true);
        }
    }

    public final void ajI4U(String str) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("oauth_paytm_refresh_token", str, false);
    }

    public final void akPTh9t(long j10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).nyeBEo("oauth_device_unlock_timestamp", j10, false);
    }

    public final void asrpyB(int i10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eTQUrp("oauth_sim_changed_daily_count", i10, true);
    }

    public final void ax4dV(boolean z10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eImdmIyv("sim_change_remove_event_fired", z10, true);
    }

    public final void baBvqf(long j10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).nyeBEo("oauth_launch_set_lock_timestamp", j10, false);
    }

    public final boolean bsO5Vo() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("oauth_show_security_shield_on_next_launch", false, false);
    }

    public final void bzHsCEa(boolean z10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("oauth_app_lock_pop_up_shown", z10, false);
    }

    public final long c1pvtY() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).rtsRj("oauth_sign_up_reminder", -1L, true);
    }

    public final void cNOKsX(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).wtGiK9b("oauth_sim_numbers", value, true);
    }

    public final boolean ceTXybVl() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, false, false);
    }

    public final void cn2fu(boolean z10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv(p497q7.SFMiYa.KEY_IS_PASSWORD_SET, z10, false);
    }

    public final boolean d3penA() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("oauth_app_lock_pop_up_shown", false, false);
    }

    public final HashMap dUI84() {
        String strFIz14cTt = fIz14cTt();
        if (strFIz14cTt == null || strFIz14cTt.length() == 0) {
            return new HashMap();
        }
        Type type = new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.oauth.utils.OAuthPreferenceHelper$getAppsFlyerMapData$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Object objFromJson = new Gson().fromJson(strFIz14cTt.toString(), type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HashMap) objFromJson;
    }

    public final void dhljW(boolean z10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eImdmIyv("oauth_tnc_consent_not_updated", z10, true);
    }

    public final void e13FQ6(String str) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).wtGiK9b("oauth_paytm_access_token", str, false);
    }

    public final int eImdmIyv() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).rJCQt16("oauth_sim_changed_daily_count", 1, true);
    }

    public final int eLbhX59K() {
        String strAXYSYCVY;
        Date time = Calendar.getInstance().getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        String strBsO5Vo = mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("main_app_launch_count", "", false);
        Q5YIo q5YIo = (Q5YIo) new Gson().fromJson(strBsO5Vo != null ? strBsO5Vo : "", Q5YIo.class);
        if (q5YIo != null && (strAXYSYCVY = q5YIo.aXYSYCVY()) != null && strAXYSYCVY.equals(simpleDateFormat.format(time))) {
            Object objEszJ2B0a = q5YIo.eszJ2B0a();
            if (objEszJ2B0a instanceof Double) {
                return (int) ((Number) objEszJ2B0a).doubleValue();
            }
            if (objEszJ2B0a instanceof Integer) {
                return ((Number) objEszJ2B0a).intValue();
            }
        }
        return 0;
    }

    public final long eTQUrp() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).rtsRj("oauth_sim_changed_reminder", -1L, true);
    }

    public final boolean egsKh() {
        String strFIz14cTt = fIz14cTt();
        return !(strFIz14cTt == null || strFIz14cTt.length() == 0);
    }

    public final void eszJ2B0a() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        C6.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH);
        aAnYcstELbhX59K.wtGiK9b("oauth_wallet_refresh_token", "", false);
        aAnYcstELbhX59K.wtGiK9b("oauth_paytm_refresh_token", "", false);
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext());
        aAnYcstAXYSYCVY.nyeBEo("oauth_paytm_token_expiry", 0L, true);
        aAnYcstAXYSYCVY.wtGiK9b("oauth_paytm_access_token", p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, false);
    }

    public final boolean f4bPf() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g(p497q7.SFMiYa.KEY_IS_PASSWORD_SET, false, false);
    }

    public final String fIz14cTt() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return C6.AAnYcst.sMxPLer(mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH), "appsflyer_map_data", "", false, 4, null);
    }

    public final String fk0tr() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("wallet_sso_token=", "", true);
    }

    public final String gA0EO() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("oauth_wallet_refresh_token", "", false);
    }

    public final void gOqrBax(boolean z10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, z10, false);
    }

    public final void gbFHS2(String str) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).wtGiK9b("oauth_operator_name", str, true);
    }

    public final void hOK23P5(int i10) {
        String json = new Gson().toJson(new Q5YIo(Integer.valueOf(i10), new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Calendar.getInstance().getTime())));
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("main_app_launch_count", json, false);
    }

    public final void htsFy(boolean z10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eImdmIyv("isSettingsLockAppAccessed", z10, true);
    }

    public final void iQPti(int i10) {
        String json = new Gson().toJson(new Q5YIo(Integer.valueOf(i10), new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Calendar.getInstance().getTime())));
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("app_lock_dialog_shown_count_with_date", json, false);
    }

    public final int ivfTYNl() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).rJCQt16("oauth_app_lock_skip_count", 0, false);
    }

    public final String jAM6dcNA() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).bsO5Vo("oauth_password_strength", "", true);
    }

    public final void jNLC3lHE(int i10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eTQUrp("oauth_app_lock_skip_count", i10, false);
    }

    public final String jdF33N() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("country_iso_code", "", false);
    }

    public final void k1RnCK1W(int i10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eTQUrp("oauth_sim_changed_index", i10, true);
    }

    public final void kOOHmYh(long j10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).nyeBEo("oauth_set_app_lock_timestamp", j10, false);
    }

    public final void m7KrVcu(CJRUserInfoV2 userInfoV2, Context context) {
        Intrinsics.checkNotNullParameter(userInfoV2, "userInfoV2");
        if (userInfoV2.getNetworkResponse().data == null) {
            return;
        }
        byte[] data = userInfoV2.getNetworkResponse().data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        try {
            JSONObject jSONObject = new JSONObject(new String(data, Charsets.UTF_8));
            jSONObject.toString();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = jSONObject.getJSONObject("userAttributeInfo");
            Iterator<String> itKeys = jSONObject3.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject3.getString(next);
                Intrinsics.checkNotNull(next);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = next.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                jSONObject2.put(lowerCase, string);
            }
            jSONObject2.toString();
            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
            mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b(p497q7.SFMiYa.USER_ATTRIBUTE_INFO, jSONObject2.toString(), false);
        } catch (JSONException e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        }
    }

    public final int mK94T() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).rJCQt16("oauth_sim_changed_index", 0, true);
    }

    public final String mTWLV() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        C6.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH);
        String strBsO5Vo = aAnYcstELbhX59K.bsO5Vo("oauth_login_method", "", false);
        if (strBsO5Vo != null && strBsO5Vo.length() != 0) {
            return strBsO5Vo;
        }
        try {
            String strBsO5Vo2 = mY3jR.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).bsO5Vo("oauth_login_method", "", true);
            if (strBsO5Vo2 != null && strBsO5Vo2.length() != 0) {
                aAnYcstELbhX59K.wtGiK9b("oauth_login_method", strBsO5Vo2, false);
                return strBsO5Vo2;
            }
            return p497q7.SFMiYa.SIMPLE_LOGIN;
        } catch (IllegalAccessError e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT;
        }
    }

    public final boolean myMyVU() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).qLLw0g("password_violation", false, true);
    }

    public final int n84TFkA9() {
        String strAXYSYCVY;
        Date time = Calendar.getInstance().getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        String strBsO5Vo = mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("app_lock_dialog_shown_count_with_date", "", false);
        Q5YIo q5YIo = (Q5YIo) new Gson().fromJson(strBsO5Vo != null ? strBsO5Vo : "", Q5YIo.class);
        if (q5YIo != null && (strAXYSYCVY = q5YIo.aXYSYCVY()) != null && strAXYSYCVY.equals(simpleDateFormat.format(time))) {
            Object objEszJ2B0a = q5YIo.eszJ2B0a();
            if (objEszJ2B0a instanceof Double) {
                return (int) ((Number) objEszJ2B0a).doubleValue();
            }
            if (objEszJ2B0a instanceof Integer) {
                return ((Number) objEszJ2B0a).intValue();
            }
        }
        return 0;
    }

    public final String nyeBEo() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).bsO5Vo("oauth_sim_numbers", "", true);
    }

    public final void oFBLnx7(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("oauth_login_method", value, false);
    }

    public final String oZ7qYn() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("oauth_cst_phone_number", "", false);
    }

    public final void oqgjooY(boolean z10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eImdmIyv("oauth_is_new_sign_up", z10, true);
    }

    public final long osx7Pl0E() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).rtsRj("oauth_set_app_lock_timestamp", 0L, false);
    }

    public final String oyaOvpOs() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("oauth_paytm_refresh_token", "", false);
    }

    public final void pGHyP(int i10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eTQUrp("oauth_sign_up_gtm_index", i10, true);
    }

    public final void pIeOLUO0(long j10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).nyeBEo("oauth_sim_changed_reminder", j10, true);
    }

    public final void pXVfQS(boolean z10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv(p497q7.SFMiYa.IS_USER_SESSION_EXPIRED, z10, false);
    }

    public final void pv6OM(String str) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("oauth_wallet_refresh_token", str, false);
    }

    public final String q1ORKN() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).bsO5Vo(p497q7.SFMiYa.ACQUISITION_MEDIUM, "", true);
    }

    public final void qCP0O(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).wtGiK9b("oauth_password_strength", value, true);
    }

    public final String qLLw0g() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).bsO5Vo(p497q7.SFMiYa.ACQUISITION_CAMPAIGN, "", true);
    }

    public final void rCZ0V(boolean z10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("oauth_show_security_shield_on_next_launch", z10, false);
    }

    public final String rJCQt16() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("oauth_psp_ids_mapping", "", false);
    }

    public final String rjljd6i() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("oauth_deb_device_id", "", false);
    }

    public final void rrOpSI(List list, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (list == null) {
            return;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(list, ",", null, null, 0, null, MY3jR.INSTANCE, 30, null);
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b(p497q7.SFMiYa.USER_TYPES_INFO, strJoinToString$default, false);
    }

    public final String rtsRj() {
        String strBsO5Vo = QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).bsO5Vo("oauth_paytm_access_token", "", false);
        if (StringsKt.equals$default(strBsO5Vo, "", false, 2, null)) {
            return null;
        }
        return strBsO5Vo;
    }

    public final int sMxPLer() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).rJCQt16("oauth_sign_up_gtm_index", 0, true);
    }

    public final void sVizei() {
        C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext());
        aAnYcstAXYSYCVY.nyeBEo("oauth_sim_changed_reminder", -1L, true);
        aAnYcstAXYSYCVY.eTQUrp("oauth_sim_changed_daily_count", 1, true);
        aAnYcstAXYSYCVY.eTQUrp("oauth_sim_changed_index", 0, true);
        aAnYcstAXYSYCVY.eImdmIyv("sim_change_remove_event_fired", false, true);
    }

    public final void sgCXktTD(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("country_iso_code", value, false);
    }

    public final boolean sgXstV() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).qLLw0g("isSettingsLockAppAccessed", false, true);
    }

    public final void supclA(String pspInfo) {
        Intrinsics.checkNotNullParameter(pspInfo, "pspInfo");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("oauth_psp_ids_mapping", pspInfo, false);
    }

    public final void u4hrVG5i(int i10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).eTQUrp("oauth_subscription_id", i10, true);
    }

    public final String uTIfLNK0() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).bsO5Vo(p497q7.SFMiYa.ACQUISITION_SOURCE, "", true);
    }

    public final long uYRSwDm() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).rtsRj("oauth_launch_set_lock_timestamp", 0L, false);
    }

    public final void wZvYQ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("oauth_deb_device_id", value, false);
    }

    public final int wtGiK9b() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).rJCQt16("oauth_subscription_id", 0, true);
    }

    public final void yRhi0ouT(long j10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).nyeBEo("oauth_paytm_token_expiry", j10, true);
    }

    public final boolean ydGaB1bU() {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).qLLw0g("sim_change_remove_event_fired", false, true);
    }

    public final void yiLiUsMh(boolean z10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("is_app_lock_consent_updated_in_ups", z10, false);
    }

    public final int yxejkub() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).rJCQt16("login_count", 0, false);
    }

    public final long z3luKc() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).rtsRj("wallet_token_expire=", 0L, true);
    }

    public final boolean zDWsfFRp() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("is_app_lock_consent_updated_in_ups", false, false);
    }

    public final long zPJpxWz() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        return mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).rtsRj("oauth_device_unlock_timestamp", 0L, false);
    }

    public final void zgyCN88q(long j10) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(OauthModule.uTIfLNK0().getApplicationContext()).nyeBEo("oauth_sign_up_reminder", j10, true);
    }

    public final void zlPyDfl(int i10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eTQUrp("login_count", i10, false);
    }
}
