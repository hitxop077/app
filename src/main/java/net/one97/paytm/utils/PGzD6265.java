package net.one97.paytm.utils;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.appsflyer.AppsFlyerLib;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.ErrorUtils;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.CJRSelectCityModel;
import net.one97.paytm.common.entity.CJRUserDefaultInfo;
import net.one97.paytm.common.entity.CJRUserInfo;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.RiskAnalysis.Contact;
import net.one97.paytm.common.entity.recharge.CJRBillDetails;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.wallet.MinKycDetails;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Fragment;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.main.AppProtecttInteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PGzD6265 {
    public static String aXYSYCVY = "body";
    public static String eLbhX59K = "prime";
    public static String eszJ2B0a = "head";
    public static ArrayList ivfTYNl = new ArrayList();
    public static String zDWsfFRp = " | HTTP ";

    public static void aNB31q(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10) {
        fIz14cTt(activity, str, bundle, networkCustomError, z10, false);
    }

    public static boolean bsO5Vo(Context context) {
        if (context != null) {
            return CPitRVD.eszJ2B0a(context).qLLw0g(p497q7.SFMiYa.KEY_IS_PASSWORD_SET, false, false);
        }
        return true;
    }

    public static void c1pvtY(Activity activity, View view) {
        if (view.isSelected()) {
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof p321ke.MY3jR) {
            p321ke.MY3jR mY3jR = (p321ke.MY3jR) tag;
            Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(activity);
            intentELbhX59K.addFlags(67108864);
            intentELbhX59K.addFlags(268435456);
            intentELbhX59K.setFlags(536870912);
            intentELbhX59K.putExtra(p497q7.SFMiYa.CLEAR_MOBILE_DATA, true);
            if (TextUtils.isEmpty(mY3jR.getUrlType())) {
                intentELbhX59K.putExtra("resultant fragment type", p497q7.SFMiYa.URL_TYPE_MAIN);
            } else {
                intentELbhX59K.putExtra("resultant fragment type", mY3jR.getUrlType());
            }
            intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, true);
            activity.startActivity(intentELbhX59K);
            activity.finish();
        }
    }

    public static void ceTXybVl(Context context, boolean z10) {
        if (context != null) {
            CPitRVD.aXYSYCVY(context.getApplicationContext()).eImdmIyv(p497q7.SFMiYa.IS_PRIME_FLAG, z10, true);
        }
    }

    public static void d3penA(Context context, boolean z10) {
        if (context != null) {
            CPitRVD.eszJ2B0a(context.getApplicationContext()).eImdmIyv(p497q7.SFMiYa.IS_REMOTE_APPS_ENABLED, z10, false);
        }
    }

    public static boolean dUI84(CJRRechargeCart cJRRechargeCart, Context context, String str) {
        for (CJRCartProduct cJRCartProduct : cJRRechargeCart.getCart().getCartItems()) {
            if (cJRCartProduct.getError() != null) {
                String errorCode = cJRCartProduct.getErrorCode();
                if (!TextUtils.isEmpty(errorCode) && ("CT_CP_4001".equalsIgnoreCase(errorCode) || "CT_CP_4010".equalsIgnoreCase(errorCode))) {
                    p497q7.Lx1jI.iu8f9oI(context, context.getResources().getString(R.string.title_msg_for_deals), context.getResources().getString(R.string.error_msg_for_deals));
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
            p497q7.Lx1jI.iu8f9oI(context, context.getResources().getString(R.string.network_error_heading), context.getResources().getString(R.string.network_error_message));
        }
        return true;
    }

    public static void eImdmIyv(String str, String str2, Throwable th2) {
        if (p497q7.AliKj1I.eszJ2B0a()) {
            return;
        }
        zPJpxWz(str, str2);
        try {
            Ac.HicDZW.zDWsfFRp(th2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static boolean eLbhX59K(Context context) {
        if (context != null) {
            return CPitRVD.aXYSYCVY(context.getApplicationContext()).qLLw0g(p497q7.SFMiYa.IS_PRIME_FLAG, false, true);
        }
        return false;
    }

    public static String eTQUrp(CJRFrequentOrder cJRFrequentOrder, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            if ("postpaid".equalsIgnoreCase(cJRFrequentOrder.getPayType())) {
                jSONObject.put(p497q7.SFMiYa.PAYTYPE_KEY_INSURANCE, "postpaid");
            } else if ("prepaid".equalsIgnoreCase(cJRFrequentOrder.getPayType())) {
                jSONObject.put(p497q7.SFMiYa.PAYTYPE_KEY_INSURANCE, "prepaid");
                CJRBillDetails cjrBillDetails = cJRFrequentOrder.getCjrBillDetails();
                if (cjrBillDetails != null && !TextUtils.isEmpty(cjrBillDetails.getPlan())) {
                    jSONObject.put("plan", cjrBillDetails.getPlan());
                }
            }
            jSONObject.put("recharge_number", cJRFrequentOrder.getRechargeNumber());
            String operator = !TextUtils.isEmpty(cJRFrequentOrder.getOperator()) ? cJRFrequentOrder.getOperator() : cJRFrequentOrder.getOperatorLabel();
            if (!TextUtils.isEmpty(operator)) {
                jSONObject.put("operator", operator);
            }
            jSONObject.put("product_id", cJRFrequentOrder.getProductID());
            jSONObject.put("amount", str);
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.getMessage();
            return null;
        }
    }

    public static void egsKh(Context context, boolean z10) {
        if (context != null) {
            CPitRVD.aXYSYCVY(context.getApplicationContext()).eImdmIyv("is_paytm_post_paid_user", z10, true);
        }
    }

    public static void f4bPf(Context context, LinearLayout linearLayout) {
        rtsRj(linearLayout);
    }

    public static void fIz14cTt(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11) {
        UvR31Td.wtGiK9b(activity, str, bundle, networkCustomError, z10, z11);
    }

    public static void fk0tr(CJRUserInfoV2 cJRUserInfoV2, Context context) {
        String str;
        boolean z10;
        String str2;
        boolean z11;
        boolean z12;
        String str3;
        boolean z13;
        boolean z14;
        boolean z15;
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper.m7KrVcu(cJRUserInfoV2, context);
        CJRUserDefaultInfo userDefaultInfo = cJRUserInfoV2.getUserDefaultInfo();
        if (userDefaultInfo == null) {
            return;
        }
        MinKycDetails minKycDetails = cJRUserInfoV2.getmMinKycDetails();
        if (minKycDetails != null) {
            aAnYcstAXYSYCVY.eImdmIyv(p497q7.SFMiYa.USERINFO_MIN_KYC, minKycDetails.getmIsMinKyc(), true);
            if (TextUtils.isEmpty(minKycDetails.getmKycState())) {
                aAnYcstAXYSYCVY.wtGiK9b("kyc_state", null, true);
            } else {
                aAnYcstAXYSYCVY.wtGiK9b("kyc_state", minKycDetails.getmKycState(), true);
            }
        }
        String firstName = userDefaultInfo.getFirstName();
        String lastName = userDefaultInfo.getLastName();
        String email = userDefaultInfo.getEmail();
        String phone = userDefaultInfo.getPhone();
        String countryCode = userDefaultInfo.getCountryCode();
        if (TextUtils.isEmpty(firstName)) {
            str = null;
        } else if (TextUtils.isEmpty(lastName)) {
            str = firstName;
        } else {
            str = firstName + " " + lastName;
        }
        if (countryCode != null && countryCode.trim().length() > 0) {
            oAuthPreferenceHelper.aB0u11(countryCode);
        }
        String strWsnPLH = p497q7.Lx1jI.wsnPLH(context);
        if (strWsnPLH == null || strWsnPLH.isEmpty()) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("country_code_not_found", "country_code_not_found", "country code value : " + strWsnPLH, "country_code_null_or_empty", "country_code_not_found", 200, CJRCommonNetworkCall.VerticalId.AUTH.name()));
        }
        String userId = cJRUserInfoV2.getUserId();
        String dob = userDefaultInfo.getDob();
        String userPicture = userDefaultInfo.getUserPicture();
        String gender = userDefaultInfo.getGender();
        String displayName = userDefaultInfo.getDisplayName();
        String encUserId = cJRUserInfoV2.getEncUserId();
        String externalUserId = cJRUserInfoV2.getExternalUserId();
        if (cJRUserInfoV2.getDeviceBindingInfo() != null) {
            net.one97.paytm.oauth.utils.helper.AAnYcst.eszJ2B0a.zDWsfFRp(cJRUserInfoV2.getDeviceBindingInfo());
        }
        ArrayList<String> userTypes = cJRUserInfoV2.getUserTypes();
        oAuthPreferenceHelper.rrOpSI(userTypes, context);
        if (userId == null || userId.trim().length() <= 0) {
            aAnYcstAXYSYCVY.wtGiK9b("userId", null, false);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b("userId", userId, false);
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.CUSTOMER_ID_SMS, userId, true);
            AppsFlyerLib.getInstance().setCustomerUserId(userId);
        }
        if (cJRUserInfoV2.getUserSocialInfoList() == null || cJRUserInfoV2.getUserSocialInfoList().size() <= 0) {
            p497q7.LNd998w.rCZ0V("PVN", "saving user image url as null ");
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_USER_IMAGE, null, true);
        } else {
            String picture = cJRUserInfoV2.getUserSocialInfoList().get(0).getSocialSiteInfo().getPicture();
            p497q7.LNd998w.rCZ0V("PVN", "saving user image url :: " + picture);
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_USER_IMAGE, picture, true);
        }
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(context);
        if (!aAnYcstEszJ2B0a.qLLw0g(p497q7.SFMiYa.KEY_IS_PASSWORD_SET, false, false) && cJRUserInfoV2.isPasswordSet()) {
            aAnYcstEszJ2B0a.eImdmIyv(p497q7.SFMiYa.KEY_IS_PASSWORD_SET, cJRUserInfoV2.isPasswordSet(), false);
        }
        if (encUserId != null && encUserId.trim().length() > 0) {
            aAnYcstEszJ2B0a.wtGiK9b(p497q7.SFMiYa.KEY_ENC_USER_ID, encUserId, false);
        }
        if (externalUserId != null && externalUserId.trim().length() > 0) {
            aAnYcstEszJ2B0a.wtGiK9b(p497q7.SFMiYa.KEY_EXT_USER_ID, externalUserId, false);
        }
        if (firstName == null || firstName.trim().length() <= 0) {
            z10 = true;
            str2 = null;
            aAnYcstAXYSYCVY.wtGiK9b("first name", null, true);
        } else {
            z10 = true;
            aAnYcstAXYSYCVY.wtGiK9b("first name", firstName, true);
            str2 = null;
        }
        if (lastName == null || lastName.trim().length() <= 0) {
            aAnYcstAXYSYCVY.wtGiK9b("last name", str2, z10);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b("last name", lastName, z10);
        }
        if (email == null || email.trim().length() <= 0) {
            z11 = false;
            aAnYcstAXYSYCVY.wtGiK9b("email", str2, false);
        } else {
            z11 = false;
            aAnYcstAXYSYCVY.wtGiK9b("email", email, false);
        }
        if (phone == null || phone.trim().length() <= 0) {
            z12 = true;
            str3 = null;
            aAnYcstAXYSYCVY.wtGiK9b("mobile", null, z11);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b("mobile", phone, z11);
            z12 = true;
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_MOBILE_FOR_ROAMING, phone, true);
            str3 = null;
        }
        if (str == null || str.trim().length() <= 0) {
            aAnYcstAXYSYCVY.wtGiK9b("userName", str3, z12);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b("userName", str, z12);
        }
        if (dob == null || dob.trim().length() <= 0) {
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_DOB, str3, z12);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_DOB, dob, z12);
        }
        if (gender == null || gender.trim().length() <= 0) {
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_GENDER, str3, z12);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_GENDER, gender, z12);
        }
        if (userPicture == null || userPicture.trim().length() <= 0) {
            z13 = false;
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_PROFILE_IMAGE, str3, false);
        } else {
            z13 = false;
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_PROFILE_IMAGE, userPicture, false);
        }
        if (displayName == 0 || displayName.trim().length() <= 0) {
            aAnYcstAXYSYCVY.wtGiK9b("display_name", str3, z13);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b("display_name", displayName, z13);
        }
        if (userTypes != 0) {
            z14 = true;
            aAnYcstAXYSYCVY.wtGiK9b("userType", p497q7.SFMiYa.NO_MERCHANT, true);
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_USER_TYPE_MERCHANT, p497q7.SFMiYa.NO_MERCHANT, true);
            int i10 = 0;
            while (i10 < userTypes.size()) {
                ArrayList<String> arrayList = userTypes;
                String str4 = arrayList.get(i10);
                if (!TextUtils.isEmpty(str4) && str4.equalsIgnoreCase(p497q7.SFMiYa.SD_MERCHANT)) {
                    aAnYcstAXYSYCVY.wtGiK9b("userType", str4, z14);
                } else if (!TextUtils.isEmpty(str4) && str4.equalsIgnoreCase("merchant")) {
                    aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_USER_TYPE_MERCHANT, str4, z14);
                    aAnYcstAXYSYCVY.eImdmIyv(p497q7.SFMiYa.IS_MERCHANT_USER, z14, z14);
                } else if (!TextUtils.isEmpty(str4) && str4.equalsIgnoreCase(p497q7.SFMiYa.PAYTM_RESELLER_USER)) {
                    aAnYcstAXYSYCVY.eImdmIyv(p497q7.SFMiYa.IS_RESELLER_USER, z14, z14);
                } else if (!TextUtils.isEmpty(str4) && str4.equalsIgnoreCase(p497q7.SFMiYa.LOYALTY_USER)) {
                    aAnYcstAXYSYCVY.eImdmIyv(p497q7.SFMiYa.SP_IS_LOYALTY_USER, z14, z14);
                    if (cJRUserInfoV2.getUserAttributeInfo() == null || cJRUserInfoV2.getUserAttributeInfo().getLoyaltyTier() == null || cJRUserInfoV2.getUserAttributeInfo().getLoyaltyTier().isEmpty()) {
                        z14 = true;
                    } else {
                        z14 = true;
                        aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.SP_LOYALTY_USER_TIER, cJRUserInfoV2.getUserAttributeInfo().getLoyaltyTier(), true);
                    }
                }
                i10++;
                userTypes = arrayList;
            }
        } else {
            z14 = true;
            aAnYcstAXYSYCVY.wtGiK9b("userType", p497q7.SFMiYa.NO_MERCHANT, true);
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_USER_TYPE_MERCHANT, p497q7.SFMiYa.NO_MERCHANT, true);
        }
        aAnYcstEszJ2B0a.eImdmIyv(p497q7.SFMiYa.KEY_IS_PRIME, userDefaultInfo.isKyc(), false);
        aAnYcstAXYSYCVY.eTQUrp(p497q7.SFMiYa.KEY_IS_VERIFIED_MOBILE, userDefaultInfo.isPhoneVerificationStatus() ? 1 : 0, z14);
        aAnYcstAXYSYCVY.eImdmIyv(p497q7.SFMiYa.PREF_KEY_FETCHING_USER_INFO, false, z14);
        aAnYcstAXYSYCVY.eTQUrp(p497q7.SFMiYa.KEY_IS_VERIFIED_EMAIL, userDefaultInfo.isEmailVerificationStatus() ? 1 : 0, z14);
        boolean z16 = cJRUserInfoV2.getUserAttributeInfo() != null && cJRUserInfoV2.getUserAttributeInfo().getGoldAccountFlag();
        if (cJRUserInfoV2.getUserAttributeInfo() != null) {
            aAnYcstAXYSYCVY.wtGiK9b(CJRConstants.PASS_KEY_POSTPAID_STATUS, cJRUserInfoV2.getUserAttributeInfo().getPostpaidStatus(), true);
        }
        if (cJRUserInfoV2.getUserAttributeInfo() == null || TextUtils.isEmpty(cJRUserInfoV2.getUserAttributeInfo().getMerchantId())) {
            z15 = true;
        } else {
            z15 = true;
            aAnYcstAXYSYCVY.wtGiK9b("merchant_id", cJRUserInfoV2.getUserAttributeInfo().getMerchantId(), true);
        }
        aAnYcstAXYSYCVY.eImdmIyv("isGoldUser", z16, z15);
        aAnYcstAXYSYCVY.eImdmIyv("isCreditCard", cJRUserInfoV2.getUserAttributeInfo() == null ? false : cJRUserInfoV2.getUserAttributeInfo().getCreditCardFlag(), z15);
        p497q7.LNd998w.rCZ0V(Item.KEY_TAG, "userid:" + userId);
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent(p497q7.SFMiYa.BROADCAST_ACTION_UPDATE_FLYOUT));
        if (!p497q7.AliKj1I.eszJ2B0a()) {
            try {
                if (GTMLoader.pGHyP().e6rmnLZn() || GTMLoader.pGHyP().nMgzJAb()) {
                    p066c2.MY3jR.oZ7qYn(p497q7.Lx1jI.mdZSo(context));
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            try {
                if (GTMLoader.pGHyP().lfkSI() || GTMLoader.pGHyP().nuVNgEgU()) {
                    com.paytm.notification.GU39Hcg.aXYSYCVY.yiLiUsMh(p497q7.Lx1jI.mdZSo(context));
                }
            } catch (Exception e11) {
                e11.getMessage();
            }
            try {
                W4.XbU7b.eLbhX59K().oZ7qYn(new p220h5.MY3jR.C1392MY3jR().c1pvtY(p497q7.LNd998w.gOqrBax(context)).eImdmIyv(p497q7.LNd998w.yxejkub(context)).bsO5Vo(p480pl.MY3jR.eLbhX59K()).rJCQt16("paytm").wtGiK9b(GTMLoader.pGHyP().bzHsCEa()).sMxPLer("androidapp").mK94T(GTMLoader.pGHyP().yiLiUsMh()).jdF33N(GTMLoader.pGHyP().hLnhOuCL()).n84TFkA9(GTMLoader.pGHyP().hOK23P5()).rtsRj(GTMLoader.pGHyP().mO2eijT("errorSdkBankUrl")).oyaOvpOs(GTMLoader.pGHyP().rJCQt16()).mTWLV(GTMLoader.pGHyP().mK94T("enableHEBankUpload", true)).nyeBEo(p497q7.Lx1jI.iqeJCB()).yxejkub());
            } catch (Exception e12) {
                e12.getMessage();
            }
            if (externalUserId != null) {
                try {
                    if (externalUserId.trim().length() > 0) {
                        AppProtecttInteractor.INSTANCE.updateCustRefIdAPI(externalUserId);
                    }
                } catch (Exception e13) {
                    e13.getMessage();
                }
            }
        }
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        if (TextUtils.isEmpty(strGOqrBax)) {
            strGOqrBax = "NA";
        }
        Ac.HicDZW.osx7Pl0E(strGOqrBax);
        O0DWnU.sMxPLer(context);
    }

    public static void gA0EO(CJRUserInfo cJRUserInfo, Context context) {
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        boolean z13;
        boolean z14;
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(context.getApplicationContext());
        String firstName = cJRUserInfo.getFirstName();
        String lastName = cJRUserInfo.getLastName();
        String email = cJRUserInfo.getEmail();
        String mobile = cJRUserInfo.getMobile();
        String userName = cJRUserInfo.getUserName();
        String id2 = cJRUserInfo.getId();
        String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo("userId", "", false);
        if (strBsO5Vo.equals("")) {
            strBsO5Vo = null;
        }
        String dob = cJRUserInfo.getDOB();
        String displayName = cJRUserInfo.getDisplayName();
        String userPicture = cJRUserInfo.getUserPicture();
        String gender = cJRUserInfo.getGender();
        String isUserPrime = cJRUserInfo.getIsUserPrime();
        if (id2 == null || id2.trim().length() <= 0) {
            aAnYcstAXYSYCVY.wtGiK9b("userId", null, false);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b("userId", cJRUserInfo.getId(), false);
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.CUSTOMER_ID_SMS, cJRUserInfo.getId(), true);
        }
        if (cJRUserInfo.getUserSocialInfoList() == null || cJRUserInfo.getUserSocialInfoList().size() <= 0) {
            p497q7.LNd998w.rCZ0V("PVN", "saving user image url as null ");
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_USER_IMAGE, null, true);
        } else {
            p497q7.LNd998w.rCZ0V("PVN", "saving user image url :: " + cJRUserInfo.getUserSocialInfoList().get(0).getImageUrl());
            aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_USER_IMAGE, cJRUserInfo.getUserSocialInfoList().get(0).getImageUrl(), true);
        }
        boolean z15 = (id2 == null || id2.equalsIgnoreCase(strBsO5Vo)) ? false : true;
        if (!(context instanceof AJRMainActivity) || z15) {
            if (firstName == 0 || firstName.trim().length() <= 0) {
                z10 = true;
                aAnYcstAXYSYCVY.wtGiK9b("first name", null, true);
            } else {
                z10 = true;
                aAnYcstAXYSYCVY.wtGiK9b("first name", cJRUserInfo.getFirstName(), true);
            }
            if (lastName == 0 || lastName.trim().length() <= 0) {
                aAnYcstAXYSYCVY.wtGiK9b("last name", null, z10);
            } else {
                aAnYcstAXYSYCVY.wtGiK9b("last name", cJRUserInfo.getLastName(), z10);
            }
            if (email == 0 || email.trim().length() <= 0) {
                z11 = false;
                aAnYcstAXYSYCVY.wtGiK9b("email", null, false);
            } else {
                z11 = false;
                aAnYcstAXYSYCVY.wtGiK9b("email", cJRUserInfo.getEmail(), false);
            }
            if (mobile == null || mobile.trim().length() <= 0) {
                aAnYcstAXYSYCVY.wtGiK9b("mobile", null, z11);
            } else {
                aAnYcstAXYSYCVY.wtGiK9b("mobile", cJRUserInfo.getMobile(), z11);
                aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_MOBILE_FOR_ROAMING, cJRUserInfo.getMobile(), true);
            }
            if (userName == null || userName.trim().length() <= 0) {
                z12 = true;
                aAnYcstAXYSYCVY.wtGiK9b("userName", null, true);
            } else {
                z12 = true;
                aAnYcstAXYSYCVY.wtGiK9b("userName", cJRUserInfo.getUserName(), true);
            }
            if (dob == null || dob.trim().length() <= 0) {
                str = null;
                aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_DOB, null, z12);
            } else {
                aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_DOB, cJRUserInfo.getDOB(), z12);
                str = null;
            }
            if (displayName == null || displayName.trim().length() <= 0) {
                aAnYcstAXYSYCVY.wtGiK9b("display_name", str, false);
            } else {
                aAnYcstAXYSYCVY.wtGiK9b("display_name", displayName, false);
            }
            if (gender == null || gender.trim().length() <= 0) {
                aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_GENDER, null, true);
            } else {
                aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_GENDER, cJRUserInfo.getGender(), true);
            }
            if (userPicture == null || userPicture.trim().length() <= 0) {
                z13 = false;
                aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_PROFILE_IMAGE, null, false);
            } else {
                z13 = false;
                aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.KEY_PROFILE_IMAGE, cJRUserInfo.getUserPicture(), false);
            }
            if (isUserPrime.trim().length() <= 0 || !isUserPrime.equalsIgnoreCase("prime")) {
                z14 = true;
                aAnYcstEszJ2B0a.eImdmIyv(p497q7.SFMiYa.KEY_IS_PRIME, z13, z13);
            } else {
                z14 = true;
                aAnYcstEszJ2B0a.eImdmIyv(p497q7.SFMiYa.KEY_IS_PRIME, true, z13);
            }
            aAnYcstAXYSYCVY.eTQUrp(p497q7.SFMiYa.KEY_IS_VERIFIED_MOBILE, cJRUserInfo.getIsVerifiedMobile(), z14);
            aAnYcstAXYSYCVY.eImdmIyv(p497q7.SFMiYa.PREF_KEY_FETCHING_USER_INFO, z13, z14);
            aAnYcstAXYSYCVY.eTQUrp(p497q7.SFMiYa.KEY_IS_VERIFIED_EMAIL, cJRUserInfo.getIsVerifiedEmail(), z14);
        }
        p497q7.LNd998w.rCZ0V(Item.KEY_TAG, "userid:" + id2);
    }

    public static void ivfTYNl(Context context) {
        Wl27nX2.eszJ2B0a(context);
    }

    public static void jAM6dcNA(Activity activity, NetworkCustomError networkCustomError, String str, Bundle bundle, boolean z10) {
        if (activity == null || activity.isFinishing() || networkCustomError == null) {
            return;
        }
        if (networkCustomError.getMessage() != null && (networkCustomError.getMessage().equalsIgnoreCase("406") || networkCustomError.getMessage().equalsIgnoreCase("401") || networkCustomError.getMessage().equalsIgnoreCase("410") || networkCustomError.getMessage().equalsIgnoreCase("403"))) {
            ydGaB1bU(activity, str, bundle, networkCustomError);
            return;
        }
        String fullUrl = networkCustomError.getFullUrl();
        if (TextUtils.isEmpty(fullUrl)) {
            return;
        }
        if (fullUrl.contains(GTMLoader.pGHyP().rtsRj() + "")) {
            wtGiK9b(activity, networkCustomError, p497q7.SFMiYa.AUTH_ERROR_MAIL);
            return;
        }
        if (!fullUrl.contains(GTMLoader.pGHyP().n84TFkA9() + "")) {
            if (!fullUrl.contains(GTMLoader.pGHyP().oyaOvpOs() + "")) {
                if (fullUrl.contains(GTMLoader.pGHyP().bsO5Vo() + "")) {
                    wtGiK9b(activity, networkCustomError, p497q7.SFMiYa.WALLET_ERROR_MAIL);
                    return;
                }
                return;
            }
        }
        wtGiK9b(activity, networkCustomError, "error.kyc@paytm.com");
    }

    public static String jdF33N(CJRItem cJRItem) {
        String url;
        int iLastIndexOf;
        if (cJRItem == null) {
            return "";
        }
        try {
            if (TextUtils.isEmpty(cJRItem.getURL()) || (iLastIndexOf = (url = cJRItem.getURL()).lastIndexOf("/")) == -1) {
                return "";
            }
            int i10 = iLastIndexOf + 1;
            int iIndexOf = url.indexOf("?", i10);
            if (iIndexOf == -1) {
                iIndexOf = url.length();
            }
            return url.substring(i10, iIndexOf);
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public static void m7KrVcu(Context context, boolean z10) {
        Bundle bundle = new Bundle();
        if (z10) {
            bundle.putBoolean(p497q7.SFMiYa.IS_FROM_UPI, true);
        }
        if (GTMLoader.pGHyP().ytuWpJ()) {
            net.one97.paytm.deeplink.AAnYcst.zDWsfFRp(context, bundle);
        } else {
            net.one97.paytm.deeplink.AAnYcst.zDWsfFRp(context, bundle);
        }
    }

    public static String mK94T(Context context, String str, String str2) {
        return rjljd6i(context, str, str2, null);
    }

    public static boolean mTWLV(Context context) {
        if (context != null) {
            return CPitRVD.eszJ2B0a(context.getApplicationContext()).qLLw0g(p497q7.SFMiYa.IS_REMOTE_APPS_ENABLED, false, false);
        }
        return false;
    }

    public static void myMyVU(final Context context, final NetworkCustomError networkCustomError, final String str) {
        if (context == null || networkCustomError == null) {
            return;
        }
        String string = context.getString(R.string.error_dialog_title);
        String string2 = context.getString(R.string.error_dialog_message);
        String strOZ7qYn = O0DWnU.oZ7qYn(context);
        if (!TextUtils.isEmpty(strOZ7qYn)) {
            String str2 = "/" + strOZ7qYn;
            if (string2.contains(str2)) {
                string2 = string2.replace(str2, "");
            }
        }
        String strELbhX59K = O0DWnU.eLbhX59K(context);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (string2.contains(str3)) {
                string2 = string2.replace(str3, "");
            }
        }
        DrXCNOo9.eLbhX59K(context, string, string2, new DrXCNOo9.RFQ3AA8() { // from class: net.one97.paytm.utils.IMpOqqn
            @Override // net.one97.paytm.utils.DrXCNOo9.RFQ3AA8
            public final void onDialogDismissed() {
                NetworkCustomError networkCustomError2 = networkCustomError;
                p497q7.Lx1jI.mVyDwN(networkCustomError2.getUrl(), networkCustomError2.getMessage(), context, str);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:? A[SYNTHETIC] */
    public static Contact n84TFkA9(Context context, String str) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_last_updated_timestamp", "data1"}, "data1 LIKE '%' || ?", new String[]{str}, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst() || cursorQuery.getCount() <= 0) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return new Contact(str, false, "0");
                }
                Contact contact = new Contact(str, true, String.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("contact_last_updated_timestamp"))));
                cursorQuery.close();
                return contact;
            } catch (Exception unused) {
                Contact contact2 = new Contact(str, false, "0");
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return contact2;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
        if (cursorQuery != null) {
            throw th2;
        }
        cursorQuery.close();
        throw th2;
    }

    public static boolean nyeBEo(Context context, NetworkCustomError networkCustomError, String str) {
        String string;
        String alertTitle;
        String message = networkCustomError.getMessage();
        if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(p497q7.SFMiYa.FAILURE_ERROR)) {
            if (networkCustomError.getAlertTitle() == null || networkCustomError.getAlertMessage() == null) {
                return false;
            }
            p497q7.Lx1jI.iu8f9oI(context, networkCustomError.getAlertTitle(), networkCustomError.getAlertMessage());
            return true;
        }
        if (TextUtils.isEmpty(message) || !(message.equalsIgnoreCase(String.valueOf(499)) || message.equalsIgnoreCase(String.valueOf(502)) || message.equalsIgnoreCase(String.valueOf(503)) || message.equalsIgnoreCase(String.valueOf(504)))) {
            string = null;
            alertTitle = null;
        } else {
            string = networkCustomError.getAlertMessage();
            alertTitle = networkCustomError.getAlertTitle();
        }
        if (TextUtils.isEmpty(alertTitle) || TextUtils.isEmpty(string)) {
            if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(499))) {
                string = context.getResources().getString(R.string.message_499);
                context.getResources().getString(R.string.title_499);
            } else if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(502))) {
                string = context.getResources().getString(R.string.message_502);
                context.getResources().getString(R.string.title_502);
            } else if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(503))) {
                string = context.getResources().getString(R.string.message_503);
                context.getResources().getString(R.string.title_503);
            } else if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(504))) {
                string = context.getResources().getString(R.string.message_504);
                context.getResources().getString(R.string.title_504);
            }
        }
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(503))) {
            return true;
        }
        sgXstV(context, networkCustomError, str);
        return true;
    }

    public static CJRUserInfoV2 oZ7qYn(CJRUserInfo cJRUserInfo) {
        CJRUserInfoV2 cJRUserInfoV2 = new CJRUserInfoV2();
        CJRUserDefaultInfo cJRUserDefaultInfo = new CJRUserDefaultInfo();
        cJRUserInfoV2.setUserDefaultInfo(cJRUserDefaultInfo);
        cJRUserInfoV2.setUserId(cJRUserInfo.getId());
        cJRUserInfoV2.setMessage(cJRUserInfo.getMessage());
        cJRUserDefaultInfo.setFirstName(cJRUserInfo.getFirstName());
        cJRUserDefaultInfo.setLastName(cJRUserInfo.getLastName());
        cJRUserDefaultInfo.setDisplayName(cJRUserInfo.getDisplayName());
        cJRUserDefaultInfo.setGender(cJRUserInfo.getGender());
        cJRUserDefaultInfo.setEmail(cJRUserInfo.getEmail());
        cJRUserDefaultInfo.setPhone(cJRUserInfo.getMobile());
        cJRUserDefaultInfo.setDob(cJRUserInfo.getDOB());
        cJRUserDefaultInfo.setIsKyc(cJRUserInfo.getIsUserPrime().equalsIgnoreCase(eLbhX59K));
        cJRUserDefaultInfo.setEmailVerificationStatus(cJRUserInfo.getIsVerifiedEmail() == 1);
        cJRUserDefaultInfo.setPhoneVerificationStatus(cJRUserInfo.getIsVerifiedMobile() == 1);
        cJRUserDefaultInfo.setCustomerCreationDate(cJRUserInfo.getCreatedAt());
        cJRUserDefaultInfo.setCustomerStatus(cJRUserInfo.getStatus().equalsIgnoreCase("1") ? "active" : "inactive");
        cJRUserDefaultInfo.setUserPicture(cJRUserInfo.getUserPicture());
        return cJRUserInfoV2;
    }

    public static boolean osx7Pl0E(CJRRechargeCart cJRRechargeCart, Context context) {
        return dUI84(cJRRechargeCart, context, context.getResources().getString(R.string.unable_to_proceed));
    }

    public static void oyaOvpOs(Context context, View view, View.OnClickListener onClickListener) {
        p321ke.MY3jR[] mY3jRArrEszJ2B0a = p321ke.AAnYcst.aXYSYCVY().eszJ2B0a();
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.parent_layout_bottom);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1, 1.0f);
        for (int i10 = 0; i10 < mY3jRArrEszJ2B0a.length; i10++) {
            p321ke.MY3jR mY3jR = mY3jRArrEszJ2B0a[i10];
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.home_tab_item_layout, (ViewGroup) null, false);
            viewInflate.setTag(mY3jR);
            viewInflate.setOnClickListener(onClickListener);
            ((ImageView) viewInflate.findViewById(R.id.tab_img)).setImageDrawable(mY3jR.getIcon());
            TextView textView = (TextView) viewInflate.findViewById(R.id.tab_txt);
            textView.setText(mY3jR.getText());
            textView.setTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(context, mY3jR.getTextColorResource()));
            viewInflate.setLayoutParams(layoutParams);
            linearLayout.addView(viewInflate, i10);
        }
        rtsRj(linearLayout);
        if (view instanceof ViewGroup) {
            rtsRj((ViewGroup) view);
        }
    }

    public static float q1ORKN() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public static String qLLw0g() {
        return CJRJarvisApplication.getAppContext().getString(R.string.app_stamping_scheme_others, "2edac70f2d3", 722046, "172701");
    }

    public static void rJCQt16(Activity activity, NetworkCustomError networkCustomError, String str, Bundle bundle, boolean z10) {
        if (activity == null || activity.isFinishing() || networkCustomError == null) {
            return;
        }
        if (networkCustomError.getMessage() != null && (networkCustomError.getMessage().equalsIgnoreCase("401") || networkCustomError.getMessage().equalsIgnoreCase("410") || networkCustomError.getMessage().equalsIgnoreCase("403"))) {
            sVizei(activity, str, bundle, networkCustomError, true, false);
            return;
        }
        String fullUrl = networkCustomError.getFullUrl();
        if (TextUtils.isEmpty(fullUrl)) {
            return;
        }
        if (fullUrl.contains(GTMLoader.pGHyP().rtsRj() + "")) {
            nyeBEo(activity, networkCustomError, p497q7.SFMiYa.AUTH_ERROR_MAIL);
            return;
        }
        if (!fullUrl.contains(GTMLoader.pGHyP().n84TFkA9() + "")) {
            if (!fullUrl.contains(GTMLoader.pGHyP().oyaOvpOs() + "")) {
                if (fullUrl.contains(GTMLoader.pGHyP().bsO5Vo() + "")) {
                    nyeBEo(activity, networkCustomError, p497q7.SFMiYa.WALLET_ERROR_MAIL);
                    return;
                }
                return;
            }
        }
        nyeBEo(activity, networkCustomError, "error.kyc@paytm.com");
    }

    public static void rtsRj(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    public static void sMxPLer(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        if (str != null) {
            if (str.startsWith("paytmmp")) {
                net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.rjljd6i(context, str, null);
                return;
            }
            String str3 = ItX6BnZf.aXYSYCVY() ? "net.one97.paytm" : p497q7.SFMiYa.PACKAGE_NAME_PAYTMMALL;
            try {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str3);
                if (launchIntentForPackage == null) {
                    launchIntentForPackage = new Intent("android.intent.action.VIEW");
                    try {
                        launchIntentForPackage.setData(Uri.parse("market://details?id=" + str3 + "&referrer=deeplink%3D" + str + str2));
                    } catch (ActivityNotFoundException unused) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + str3 + "&referrer=deeplink%3D" + str)));
                    }
                } else {
                    launchIntentForPackage.setData(Uri.parse(str));
                }
                launchIntentForPackage.addFlags(268435456);
                context.startActivity(launchIntentForPackage);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static void sVizei(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11) {
        UvR31Td.wtGiK9b(activity, str, bundle, networkCustomError, z10, z11);
    }

    public static void sgXstV(final Context context, final NetworkCustomError networkCustomError, final String str) {
        if (context == null || networkCustomError == null) {
            return;
        }
        String string = context.getString(R.string.error_dialog_title);
        String string2 = context.getString(R.string.error_dialog_message);
        String strOZ7qYn = O0DWnU.oZ7qYn(context);
        if (!TextUtils.isEmpty(strOZ7qYn)) {
            String str2 = "/" + strOZ7qYn;
            if (string2.contains(str2)) {
                string2 = string2.replace(str2, "");
            }
        }
        String strELbhX59K = O0DWnU.eLbhX59K(context);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (string2.contains(str3)) {
                string2 = string2.replace(str3, "");
            }
        }
        DrXCNOo9.eLbhX59K(context, string, string2, new DrXCNOo9.RFQ3AA8() { // from class: net.one97.paytm.utils.RkdvoZ
            @Override // net.one97.paytm.utils.DrXCNOo9.RFQ3AA8
            public final void onDialogDismissed() {
                NetworkCustomError networkCustomError2 = networkCustomError;
                p497q7.Lx1jI.mVyDwN(networkCustomError2.getUrl(), networkCustomError2.getMessage(), context, str);
            }
        });
    }

    public static CJRError uTIfLNK0(Context context, String str) {
        if (context == null) {
            return null;
        }
        String string = context.getResources().getString(R.string.message_error_data_display);
        if (!TextUtils.isEmpty(str)) {
            string = string + "(" + str + ")";
        }
        String string2 = context.getResources().getString(R.string.error_data_display);
        CJRError cJRError = new CJRError();
        cJRError.setTitle(string2);
        cJRError.setMessage(string);
        return cJRError;
    }

    public static ArrayList uYRSwDm(Context context) {
        return ivfTYNl;
    }

    public static boolean wtGiK9b(Context context, NetworkCustomError networkCustomError, String str) {
        String string;
        String alertTitle;
        String message = networkCustomError.getMessage();
        if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(p497q7.SFMiYa.FAILURE_ERROR)) {
            if (networkCustomError.getAlertTitle() == null || networkCustomError.getAlertMessage() == null) {
                return false;
            }
            p497q7.Lx1jI.iu8f9oI(context, networkCustomError.getAlertTitle(), networkCustomError.getAlertMessage());
            return true;
        }
        if (TextUtils.isEmpty(message) || !(message.equalsIgnoreCase(String.valueOf(499)) || message.equalsIgnoreCase(String.valueOf(502)) || message.equalsIgnoreCase(String.valueOf(503)) || message.equalsIgnoreCase(String.valueOf(504)))) {
            string = null;
            alertTitle = null;
        } else {
            string = networkCustomError.getAlertMessage();
            alertTitle = networkCustomError.getAlertTitle();
        }
        if (TextUtils.isEmpty(alertTitle) || TextUtils.isEmpty(string)) {
            if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(499))) {
                string = context.getResources().getString(R.string.message_499);
                context.getResources().getString(R.string.title_499);
            } else if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(502))) {
                string = context.getResources().getString(R.string.message_502);
                context.getResources().getString(R.string.title_502);
            } else if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(503))) {
                string = context.getResources().getString(R.string.message_503);
                context.getResources().getString(R.string.title_503);
            } else if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(504))) {
                string = context.getResources().getString(R.string.message_504);
                context.getResources().getString(R.string.title_504);
            }
        }
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        if (!TextUtils.isEmpty(message) && message.equalsIgnoreCase(String.valueOf(503))) {
            return true;
        }
        myMyVU(context, networkCustomError, str);
        return true;
    }

    public static void ydGaB1bU(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError) {
        aNB31q(activity, str, bundle, networkCustomError, true);
    }

    public static CJRError yxejkub(Context context, NetworkCustomError networkCustomError) {
        String str = networkCustomError.getStatusCode() + "";
        if ("parsing_error".equalsIgnoreCase(str)) {
            return null;
        }
        CJRError cJRError = new CJRError();
        cJRError.setTitle(networkCustomError.getAlertTitle());
        cJRError.setMessage(networkCustomError.getAlertMessage());
        if (TextUtils.isEmpty(cJRError.getTitle()) || TextUtils.isEmpty(cJRError.getMessage())) {
            cJRError = ErrorUtils.getDisplayError(str, context);
            cJRError.setMessage(cJRError.getMessage() + "(" + networkCustomError.getUrl() + zDWsfFRp + networkCustomError.getMessage() + ")");
        }
        if (str.equalsIgnoreCase(String.valueOf(503))) {
            return null;
        }
        return cJRError;
    }

    public static HashMap z3luKc(String str) {
        Set<String> queryParameterNames;
        Uri uri = Uri.parse(str);
        try {
            queryParameterNames = uri.getQueryParameterNames();
        } catch (UnsupportedOperationException e10) {
            e10.getMessage();
            queryParameterNames = null;
        }
        HashMap map = new HashMap();
        if (queryParameterNames != null) {
            for (String str2 : queryParameterNames) {
                map.put(str2, uri.getQueryParameter(str2));
            }
        }
        return map;
    }

    public static boolean zDWsfFRp(String str, Context context) {
        if (str != null) {
            return GTMLoader.pGHyP().eGN7m5().contains(str);
        }
        return false;
    }

    public static void zPJpxWz(String str, String str2) {
        if (p497q7.AliKj1I.eszJ2B0a()) {
            return;
        }
        try {
            Ac.HicDZW.eLbhX59K(str + " - " + str2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00de A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6 A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102 A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x010a A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0112 A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x011a A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0121 A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x012a A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0133 A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x013a A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015b A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0176 A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0181  */
    /* JADX WARN: Code duplicated, block: B:76:0x0185 A[Catch: Exception -> 0x00d0, TryCatch #1 {Exception -> 0x00d0, blocks: (B:37:0x00c2, B:39:0x00ca, B:42:0x00d5, B:44:0x00de, B:46:0x00e6, B:48:0x00ee, B:50:0x00f6, B:51:0x00fb, B:53:0x0102, B:55:0x010a, B:57:0x0112, B:59:0x011a, B:61:0x0121, B:63:0x012a, B:65:0x0133, B:67:0x013a, B:68:0x0142, B:70:0x015b, B:71:0x0163, B:73:0x0176, B:76:0x0185, B:77:0x018c), top: B:88:0x00c2 }] */
    public static String rjljd6i(Context context, String str, String str2, CJRSelectCityModel cJRSelectCityModel) {
        String strMK94T;
        String strGA0EO;
        String str3;
        String str4;
        String str5;
        long j10;
        String str6;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String strGOqrBax;
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        if (cJRSelectCityModel == null || TextUtils.isEmpty(cJRSelectCityModel.getLatitude()) || TextUtils.isEmpty(cJRSelectCityModel.getLongitude())) {
            strMK94T = p497q7.LNd998w.mK94T(context);
            strGA0EO = p497q7.LNd998w.gA0EO(context);
        } else {
            strMK94T = cJRSelectCityModel.getLatitude();
            strGA0EO = cJRSelectCityModel.getLongitude();
        }
        String str7 = strGA0EO;
        String str8 = strMK94T;
        String str9 = Build.MANUFACTURER;
        String str10 = Build.MODEL;
        String str11 = Build.VERSION.RELEASE;
        String strZ3luKc = p497q7.LNd998w.z3luKc(context);
        String str12 = Build.DEVICE;
        String property = System.getProperty("http.agent");
        String strN84TFkA9 = p497q7.LNd998w.n84TFkA9(context);
        String strOZ7qYn = p497q7.LNd998w.oZ7qYn(context);
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String strC1pvtY = p497q7.LNd998w.c1pvtY(context);
        try {
            str3 = strN84TFkA9;
            try {
                str4 = strZ3luKc;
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
                str4 = strZ3luKc;
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e.getMessage();
                }
                str5 = null;
                if (p497q7.LNd998w.iQPti(context)) {
                    strGOqrBax = p497q7.LNd998w.gOqrBax(context);
                    if (TextUtils.isEmpty(strGOqrBax)) {
                        j10 = 0;
                    } else {
                        j10 = 0;
                    }
                } else {
                    j10 = 0;
                }
                str6 = str5;
                jSONObject3.put("user_id", j10);
                if (strOZ7qYn != null) {
                    jSONObject3.put("ga_id", strOZ7qYn);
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
                if (strC1pvtY != null) {
                    jSONObject6.put(ContactsConstant.IP, strC1pvtY);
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
                if (strOZ7qYn != null) {
                    jSONObject6.put("aaid", strOZ7qYn);
                }
                if (string != null) {
                    jSONObject6.put(fsCaRAQgJwKsm.NvFQNDrjEiuB, string);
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
                return jSONObject.toString();
            }
        } catch (PackageManager.NameNotFoundException e12) {
            e = e12;
            str3 = strN84TFkA9;
        }
        if (p497q7.LNd998w.iQPti(context)) {
            strGOqrBax = p497q7.LNd998w.gOqrBax(context);
            if (TextUtils.isEmpty(strGOqrBax) || !TextUtils.isDigitsOnly(strGOqrBax)) {
                j10 = 0;
            } else {
                try {
                    j10 = Long.parseLong(strGOqrBax);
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
            if (strOZ7qYn != null) {
                jSONObject3.put("ga_id", strOZ7qYn);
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
            if (strC1pvtY != null) {
                jSONObject6.put(ContactsConstant.IP, strC1pvtY);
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
            if (strOZ7qYn != null) {
                jSONObject6.put("aaid", strOZ7qYn);
            }
            if (string != null) {
                jSONObject6.put(fsCaRAQgJwKsm.NvFQNDrjEiuB, string);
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
            } catch (Exception e13) {
                e = e13;
                e.getMessage();
            }
        } catch (Exception e14) {
            e = e14;
            jSONObject = jSONObject7;
        }
        return jSONObject.toString();
    }
}
