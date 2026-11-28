package com.paytmbank.oauth.utils;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.oauth.OauthModule;
import fc6oya3h.RFQ3AA8;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import ku.XbU7b;
import p497q7.Lx1jI;
import p498q8.AAnYcst;
import p498q8.HicDZW;
import p498q8.MY3jR;
import p765z8.Country;
import p765z8.PhoneNumberSimMappingData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class OAuthUtils {
    public static final OAuthUtils eszJ2B0a = new OAuthUtils();

    public static final void q1ORKN(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation(HicDZW.payments_loader);
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public static final void uTIfLNK0(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    public final List aXYSYCVY() {
        Context applicationContext = OauthModule.getOathDataProvider().getApplicationContext();
        ArrayList arrayList = new ArrayList();
        if (RFQ3AA8.eszJ2B0a(applicationContext, "android.permission.READ_PHONE_STATE") == 0) {
            Object systemService = applicationContext.getSystemService("telephony_subscription_service");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
            try {
                List<SubscriptionInfo> activeSubscriptionInfoList = ((SubscriptionManager) systemService).getActiveSubscriptionInfoList();
                return activeSubscriptionInfoList == null ? new ArrayList() : activeSubscriptionInfoList;
            } catch (SecurityException e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            } catch (Exception e11) {
                Ac.HicDZW.zDWsfFRp(e11);
            }
        }
        return arrayList;
    }

    public final boolean dUI84() {
        return aXYSYCVY().size() > 1;
    }

    public final Country eLbhX59K(String str) {
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Country>>() { // from class: com.paytmbank.oauth.utils.OAuthUtils$getCountryFromIsoCode$listOfCountryObject$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Object objFromJson = gson.fromJson(AAnYcst.eszJ2B0a.eszJ2B0a().sMxPLer(), type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        ArrayList arrayList = (ArrayList) objFromJson;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Country country = (Country) obj;
            if (StringsKt.equals(country.getIsoCode(), str, true)) {
                return country;
            }
        }
        return null;
    }

    public final void eszJ2B0a(Activity activity) {
        if (MY3jR.eszJ2B0a) {
            return;
        }
        Lx1jI.pYrsb(activity, Lx1jI.AAnYcst.Restricted);
    }

    public final List ivfTYNl() {
        Context applicationContext = OauthModule.getOathDataProvider().getApplicationContext();
        ArrayList arrayList = new ArrayList();
        if (RFQ3AA8.eszJ2B0a(applicationContext, "android.permission.READ_PHONE_STATE") == 0) {
            Object systemService = applicationContext.getSystemService("telephony_subscription_service");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
            try {
                List<SubscriptionInfo> activeSubscriptionInfoList = ((SubscriptionManager) systemService).getActiveSubscriptionInfoList();
                if (activeSubscriptionInfoList == null) {
                    return new ArrayList();
                }
                int size = activeSubscriptionInfoList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    SubscriptionInfo subscriptionInfo = activeSubscriptionInfoList.get(i10);
                    String countryIso = activeSubscriptionInfoList.get(i10).getCountryIso();
                    Intrinsics.checkNotNullExpressionValue(countryIso, "getCountryIso(...)");
                    Country countryELbhX59K = eLbhX59K(countryIso);
                    String number = subscriptionInfo.getNumber();
                    Intrinsics.checkNotNullExpressionValue(number, "getNumber(...)");
                    arrayList.add(new PhoneNumberSimMappingData(zPJpxWz(number, countryELbhX59K), subscriptionInfo));
                }
            } catch (SecurityException e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            } catch (Exception e11) {
                Ac.HicDZW.zDWsfFRp(e11);
            }
        }
        return arrayList;
    }

    public final boolean oZ7qYn(String str) {
        if (OauthModule.getConfig().isSkipValidateMobile()) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^([6,7,8,9]{1}+[0-9]{9})$").matcher(str).find();
    }

    public final boolean osx7Pl0E(Context context) {
        return (context == null || Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 0) ? false : true;
    }

    public final boolean qLLw0g() {
        return !aXYSYCVY().isEmpty();
    }

    public final String rjljd6i(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (TextUtils.isEmpty(text)) {
            return "";
        }
        String strReplace = new Regex("\\s").replace(text, "");
        if (strReplace.length() < 10) {
            return StringsKt.replace$default(text, "+91", "", false, 4, (Object) null);
        }
        String strSubstring = strReplace.substring(strReplace.length() - 10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String zDWsfFRp(String carrierName) {
        p765z8.Lx1jI telcoIcons;
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        try {
            telcoIcons = ((p765z8.HicDZW) new Gson().fromJson(AAnYcst.eszJ2B0a.eszJ2B0a().rtsRj(), p765z8.HicDZW.class)).getTelcoIcons();
        } catch (JsonSyntaxException e10) {
            e10.getMessage();
            telcoIcons = null;
        } catch (Exception e11) {
            e11.getMessage();
            telcoIcons = null;
        }
        if (telcoIcons == null) {
            return "";
        }
        if (StringsKt.contains$default((CharSequence) carrierName, (CharSequence) "airtel", false, 2, (Object) null)) {
            return telcoIcons.getAirtel();
        }
        if (StringsKt.contains$default((CharSequence) carrierName, (CharSequence) "vodafone", false, 2, (Object) null)) {
            return telcoIcons.getVodafone();
        }
        if (StringsKt.contains$default((CharSequence) carrierName, (CharSequence) "jio", false, 2, (Object) null)) {
            return telcoIcons.getJio();
        }
        if (StringsKt.contains$default((CharSequence) carrierName, (CharSequence) "idea", false, 2, (Object) null)) {
            return telcoIcons.getIdea();
        }
        if (StringsKt.contains$default((CharSequence) carrierName, (CharSequence) "mtnl", false, 2, (Object) null)) {
            return telcoIcons.getMtnl();
        }
        if (StringsKt.contains$default((CharSequence) carrierName, (CharSequence) "bsnl", false, 2, (Object) null)) {
            return telcoIcons.getBsnl();
        }
        return StringsKt.contains$default((CharSequence) carrierName, (CharSequence) "rcom", false, 2, (Object) null) ? telcoIcons.getRcom() : "";
    }

    public final String zPJpxWz(String number, Country country) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(number, "number");
        if (TextUtils.isEmpty(number)) {
            return "";
        }
        if (country == null) {
            return number;
        }
        String strReplace$default = StringsKt.replace$default(new Regex("\\s").replace(number, ""), XbU7b.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
        if (TextUtils.isEmpty(country.getPattern())) {
            return strReplace$default;
        }
        List<String> listSplit = new Regex(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER).split(country.getPattern(), 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            if (listIterator.previous().length() != 0) {
                listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                break;
            }
        }
        int i10 = 0;
        for (String str : (String[]) listEmptyList.toArray(new String[0])) {
            i10 += Integer.parseInt(str);
        }
        if (strReplace$default.length() < i10) {
            return "";
        }
        String strSubstring = strReplace$default.substring(strReplace$default.length() - i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
