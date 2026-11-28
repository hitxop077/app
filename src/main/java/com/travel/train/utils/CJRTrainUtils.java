package com.travel.train.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.TextView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.pd.scanner.ui.AXWzg4r;
import com.travel.train.activity.AJREmbedWebView;
import com.travel.train.model.CJRExistingIrctcId;
import com.travel.train.model.CJRNewUserIrctcDetails;
import com.travel.train.model.CJRTrainIrctcPageReloadConfig;
import com.travel.train.model.CJRTrainRecentBooking;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p497q7.IJQvNt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CJRTrainUtils {
    public static final CJRTrainUtils eszJ2B0a = new CJRTrainUtils();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ Function0 eszJ2B0a;

        public MY3jR(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.invoke();
        }
    }

    public static final Unit aNB31q(Dialog dialog) {
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final void bsO5Vo(Context context, View view) {
        if (context == null || view == null) {
            return;
        }
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (view.getWindowToken() != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static final void ceTXybVl(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Context context, Map map) {
        d3penA(str, str2, str3, str4, str5, str6, str7, null, null, null, str8, str9, context, map);
    }

    public static final void d3penA(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Context context, Map map) {
        try {
            HashMap map2 = new HashMap();
            map2.put("event_category", str);
            map2.put("user_id", p497q7.Lx1jI.mdZSo(context));
            map2.put("event_action", str11);
            if (!TextUtils.isEmpty(str2)) {
                map2.put("event_label", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                map2.put("event_label2", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                map2.put("event_label3", str4);
            }
            if (!TextUtils.isEmpty(str5)) {
                map2.put("event_label4", str5);
            }
            if (!TextUtils.isEmpty(str6)) {
                map2.put("event_label5", str6);
            }
            if (!TextUtils.isEmpty(str7)) {
                map2.put("event_label6", str7);
            }
            if (!TextUtils.isEmpty(str8)) {
                map2.put("event_label7", str8);
            }
            if (!TextUtils.isEmpty(str9)) {
                map2.put("event_label8", str9);
            }
            if (!TextUtils.isEmpty(str10)) {
                map2.put("event_label9", str10);
            }
            map2.put("screenName", str12);
            map2.put(Ac.RFQ3AA8.GTM_KEY_VERTICAL_NAME_NEW, eszJ2B0a.c1pvtY(context) ? "trains_hybrid" : p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS);
            if (map != null) {
                map2.putAll(map);
            }
            SFMiYa.eszJ2B0a().sendCustomEventWithMap("custom_event", map2, context);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final HashMap dUI84(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Object objFromJson = new Gson().fromJson(str, new TypeToken<HashMap<String, Object>>() { // from class: com.travel.train.utils.CJRTrainUtils$convertStringToMap$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HashMap) objFromJson;
    }

    public static final void eImdmIyv(Context context, String str, String str2, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
        } else if (TextUtils.isEmpty(str2)) {
            str = "";
        } else {
            str = "paytmmp://train_order_summary_v2?url=https://travel.paytm.com/api/trains/v1/order/summary/" + str2;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strZDWsfFRp = zDWsfFRp(str, params);
        Bundle bundle = new Bundle();
        bundle.putString("origin", "deeplinking");
        SFMiYa.eszJ2B0a().handleDeeplink(context, strZDWsfFRp, bundle);
    }

    public static final void eLbhX59K(Context context, String str) {
        if (context != null) {
            VI3TfJlk.MY3jR mY3jR = VI3TfJlk.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            mY3jR.eLbhX59K(applicationContext).wtGiK9b(p497q7.SFMiYa.IRCTC_REGISTERED_USER_ID, str, false);
        }
    }

    public static final void eTQUrp(final View view, final Function0 clickHandler) {
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.travel.train.utils.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CJRTrainUtils.nyeBEo(view, clickHandler, view2);
                }
            });
        }
    }

    public static final void egsKh(String category, String str, String action, String screenName, Context context) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            HashMap map = new HashMap();
            map.put("event_category", category);
            map.put("user_id", p497q7.Lx1jI.mdZSo(context));
            map.put("event_action", action);
            map.put("event_label", str);
            map.put("screenName", screenName);
            map.put(Ac.RFQ3AA8.GTM_KEY_VERTICAL_NAME_NEW, eszJ2B0a.c1pvtY(context) ? "trains_hybrid" : p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS);
            SFMiYa.eszJ2B0a().sendCustomEventWithMap("custom_event", map, context);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final void f4bPf(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (TextUtils.isEmpty(str)) {
            eszJ2B0a.mK94T(textView);
        } else {
            textView.setText(str);
        }
    }

    public static final String fk0tr(String mobileNumber) {
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        return StringsKt.replace$default(mobileNumber, "+91", "", false, 4, (Object) null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void gA0EO(Context context, String type) {
        VibrationEffect vibrationEffectCreateOneShot;
        Intrinsics.checkNotNullParameter(type, "type");
        if (context != null) {
            try {
                int i10 = Build.VERSION.SDK_INT;
                Vibrator defaultVibrator = i10 >= 31 ? AXWzg4r.eszJ2B0a(context.getSystemService(HicDZW.eszJ2B0a())).getDefaultVibrator() : (Vibrator) context.getSystemService(Vibrator.class);
                if (defaultVibrator == null || !defaultVibrator.hasVibrator()) {
                    return;
                }
                if (i10 < 26) {
                    switch (type.hashCode()) {
                        case -1054461624:
                            if (type.equals("CRITICAL_ERROR")) {
                                defaultVibrator.vibrate(150L);
                            }
                            break;
                        case 69755582:
                            if (type.equals("VERY_SOFT_TRANSIENT")) {
                                defaultVibrator.vibrate(70L);
                            }
                            break;
                        case 73896487:
                            if (type.equals("SHORT_SHARP")) {
                                defaultVibrator.vibrate(100L);
                            }
                            break;
                        case 1192571056:
                            if (type.equals("DOUBLE_PULSE_FADE")) {
                                defaultVibrator.vibrate(new long[]{0, 50, 100, 50, 150, 30}, -1);
                            }
                            break;
                        case 1608142174:
                            if (type.equals("RISING_CRISP")) {
                                defaultVibrator.vibrate(new long[]{0, 30, 50, 60, 100, 80, 150, 100}, -1);
                            }
                            break;
                        default:
                            break;
                    }
                }
                switch (type.hashCode()) {
                    case -1054461624:
                        if (!type.equals("CRITICAL_ERROR")) {
                            return;
                        } else {
                            vibrationEffectCreateOneShot = VibrationEffect.createOneShot(150L, -1);
                        }
                        break;
                    case 69755582:
                        if (!type.equals("VERY_SOFT_TRANSIENT")) {
                            return;
                        } else {
                            vibrationEffectCreateOneShot = VibrationEffect.createOneShot(70L, 50);
                        }
                        break;
                    case 73896487:
                        if (!type.equals("SHORT_SHARP")) {
                            return;
                        } else {
                            vibrationEffectCreateOneShot = VibrationEffect.createOneShot(100L, -1);
                        }
                        break;
                    case 1192571056:
                        if (!type.equals("DOUBLE_PULSE_FADE")) {
                            return;
                        } else {
                            vibrationEffectCreateOneShot = VibrationEffect.createWaveform(new long[]{0, 50, 100, 50, 150, 30}, -1);
                        }
                        break;
                    case 1608142174:
                        if (!type.equals("RISING_CRISP")) {
                            return;
                        } else {
                            vibrationEffectCreateOneShot = VibrationEffect.createWaveform(new long[]{0, 30, 50, 60, 100, 80, 150, 100}, -1);
                        }
                        break;
                    default:
                        return;
                }
                defaultVibrator.vibrate(vibrationEffectCreateOneShot);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static final String ivfTYNl(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (URLUtil.isValidUrl(url)) {
            CJRTrainUtils cJRTrainUtils = eszJ2B0a;
            if (cJRTrainUtils.rjljd6i(context) != null) {
                return IJQvNt.eszJ2B0a(url, "&", "email", p497q7.SFMiYa.EQUAL_TO, cJRTrainUtils.rjljd6i(context));
            }
        }
        return url;
    }

    public static final float jAM6dcNA(long j10) {
        return (System.currentTimeMillis() - j10) / 1000.0f;
    }

    public static final String jdF33N(String str, String str2) {
        String strSubstring;
        String str3 = null;
        if (str != null && str2 != null) {
            try {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "irctci", false, 2, (Object) null) && !TextUtils.isEmpty(str2)) {
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String lowerCase2 = str2.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "password is :", false, 2, (Object) null)) {
                        Locale locale3 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                        String lowerCase3 = str2.toLowerCase(locale3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) lowerCase3, "password is :", 0, false, 6, (Object) null);
                        Locale locale4 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                        String lowerCase4 = str2.toLowerCase(locale4);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) lowerCase4, "-irctc", 0, false, 6, (Object) null);
                        if (iIndexOf$default2 == -1) {
                            Locale locale5 = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale5, "getDefault(...)");
                            String lowerCase5 = str2.toLowerCase(locale5);
                            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                            iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) lowerCase5, "- irctc", 0, false, 6, (Object) null);
                        }
                        int i10 = iIndexOf$default + 13;
                        if (i10 < str2.length()) {
                            if (iIndexOf$default2 != -1) {
                                strSubstring = str2.substring(i10, iIndexOf$default2);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            } else {
                                strSubstring = str2.substring(i10);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            }
                            str3 = strSubstring;
                            if (TextUtils.isEmpty(str3)) {
                                return str3;
                            }
                            int length = str3.length() - 1;
                            int i11 = 0;
                            boolean z10 = false;
                            while (i11 <= length) {
                                boolean z11 = Intrinsics.compare((int) str3.charAt(!z10 ? i11 : length), 32) <= 0;
                                if (z10) {
                                    if (!z11) {
                                        break;
                                    }
                                    length--;
                                } else if (z11) {
                                    i11++;
                                } else {
                                    z10 = true;
                                }
                            }
                            return str3.subSequence(i11, length + 1).toString();
                        }
                    }
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        return str3;
    }

    public static final Map mTWLV(String str) {
        String query;
        List listEmptyList;
        List listEmptyList2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!TextUtils.isEmpty(str) && (query = Uri.parse(str).getQuery()) != null && query.length() != 0 && StringsKt.contains$default((CharSequence) query, (CharSequence) "&", false, 2, (Object) null)) {
            List<String> listSplit = new Regex("&").split(query, 0);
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
            for (String str2 : (String[]) listEmptyList.toArray(new String[0])) {
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) p497q7.SFMiYa.EQUAL_TO, false, 2, (Object) null)) {
                    List<String> listSplit2 = new Regex(p497q7.SFMiYa.EQUAL_TO).split(str2, 0);
                    if (listSplit2.isEmpty()) {
                        listEmptyList2 = CollectionsKt.emptyList();
                        break;
                    }
                    ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            listEmptyList2 = CollectionsKt.emptyList();
                            break;
                        }
                        if (listIterator2.previous().length() != 0) {
                            listEmptyList2 = CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
                            break;
                        }
                    }
                    String[] strArr = (String[]) listEmptyList2.toArray(new String[0]);
                    if (strArr.length == 2) {
                        linkedHashMap.put(strArr[0], strArr[1]);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static final CJRTrainIrctcPageReloadConfig myMyVU(Context context) {
        CJRTrainIrctcPageReloadConfig cJRTrainIrctcPageReloadConfig = new CJRTrainIrctcPageReloadConfig();
        if (context != null) {
            L9.LNd998w lNd998wEszJ2B0a = SFMiYa.eszJ2B0a();
            cJRTrainIrctcPageReloadConfig.setRetryAllowed(lNd998wEszJ2B0a.getAppManagerBooleanValue("irctc_progress_dialog_retry_enabled", true));
            cJRTrainIrctcPageReloadConfig.setRetryTitle(context.getString(F9.W7Cnq5.pre_t_irctc_progress_bar_title));
            cJRTrainIrctcPageReloadConfig.setRetryFirstMessage(context.getString(F9.W7Cnq5.pre_t_irctc_progress_bar_message));
            cJRTrainIrctcPageReloadConfig.setRetrySecondMessage(context.getString(F9.W7Cnq5.pre_t_irctc_progress_bar_second_message));
            cJRTrainIrctcPageReloadConfig.setImageUrl(lNd998wEszJ2B0a.getAppManagerStringValue("irctc_progress_dialog_image_url", ""));
            cJRTrainIrctcPageReloadConfig.setRetryBtn(context.getString(F9.W7Cnq5.pre_t_irctc_progress_bar_retry));
            cJRTrainIrctcPageReloadConfig.setRetryShowTime(lNd998wEszJ2B0a.getAppManagerIntegerValue("irctc_progress_dialog_retry_time", 30));
            cJRTrainIrctcPageReloadConfig.setRetryCount(lNd998wEszJ2B0a.getAppManagerIntegerValue("irctc_progress_dialog_retry_count", 2));
        }
        return cJRTrainIrctcPageReloadConfig;
    }

    public static final String n84TFkA9(Context context) {
        return eszJ2B0a.c1pvtY(context) ? "trains_hybrid" : p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS;
    }

    public static final void nyeBEo(View view, Function0 function0, View view2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 0.95f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, 0.95f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new MY3jR(function0));
        animatorSet.start();
        gA0EO(view.getContext(), "VERY_SOFT_TRANSIENT");
    }

    public static final String oZ7qYn(String time, String str, String str2, Locale locale) {
        Date date;
        Intrinsics.checkNotNullParameter(time, "time");
        try {
            date = new SimpleDateFormat(str, locale).parse(time);
        } catch (Exception e10) {
            e10.getMessage();
            date = null;
        }
        if (date != null) {
            try {
                return new SimpleDateFormat(str2, locale).format(date);
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
        return "";
    }

    public static final String osx7Pl0E(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (URLUtil.isValidUrl(url)) {
            CJRTrainUtils cJRTrainUtils = eszJ2B0a;
            if (cJRTrainUtils.rjljd6i(context) != null) {
                url = IJQvNt.eszJ2B0a(url, "&", p497q7.SFMiYa.USER_EMAIL, p497q7.SFMiYa.EQUAL_TO, cJRTrainUtils.rjljd6i(context));
            }
            if (cJRTrainUtils.uTIfLNK0(context) != null) {
                return IJQvNt.eszJ2B0a(url, "&", p497q7.SFMiYa.USER_MOBILE, p497q7.SFMiYa.EQUAL_TO, cJRTrainUtils.uTIfLNK0(context));
            }
        }
        return url;
    }

    public static final Map oyaOvpOs(Context context) {
        HashMap map = new HashMap();
        map.put("pulse_hc5", eszJ2B0a.rtsRj(context));
        return map;
    }

    public static final String q1ORKN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return VI3TfJlk.eszJ2B0a.eLbhX59K(context).bsO5Vo(p497q7.SFMiYa.IRCTC_REGISTERED_USER_ID, "", false);
    }

    public static final HashMap qLLw0g(Context context) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(context));
        return map;
    }

    public static final String rJCQt16(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        VI3TfJlk.MY3jR mY3jR = VI3TfJlk.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext).bsO5Vo("sso_token=", "", true);
    }

    public static final String sMxPLer() {
        return !TextUtils.isEmpty(W7Cnq5.aXYSYCVY()) ? W7Cnq5.aXYSYCVY() : "";
    }

    public static final CJRTrainRecentBooking.RecentBookingBody sgXstV(Context context, boolean z10) {
        if (context == null) {
            return null;
        }
        if (!z10) {
            CJRTrainRecentBooking.RecentBookingBody recentBookingBody = new CJRTrainRecentBooking.RecentBookingBody();
            recentBookingBody.setTitle(context.getString(F9.W7Cnq5.confirm_irctc_details));
            recentBookingBody.setForgotIrctcUserId(context.getString(F9.W7Cnq5.forgot_user_id));
            recentBookingBody.setProceedText(context.getString(F9.W7Cnq5.proceed));
            recentBookingBody.setCreateNewAccountText(context.getString(F9.W7Cnq5.create_a_new_irctc_account));
            CJRExistingIrctcId cJRExistingIrctcId = new CJRExistingIrctcId();
            cJRExistingIrctcId.setTitle(context.getString(F9.W7Cnq5.enter_another_irctc_id));
            cJRExistingIrctcId.setDescription(context.getString(F9.W7Cnq5.enter_another_irctc_id_hint));
            recentBookingBody.setExistingIrctcId(cJRExistingIrctcId);
            return recentBookingBody;
        }
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody2 = new CJRTrainRecentBooking.RecentBookingBody();
        CJRNewUserIrctcDetails cJRNewUserIrctcDetails = new CJRNewUserIrctcDetails();
        cJRNewUserIrctcDetails.setTitle(context.getString(F9.W7Cnq5.pre_t_enter_irctc_user_id));
        cJRNewUserIrctcDetails.setSubTitle(context.getString(F9.W7Cnq5.irctc_user_id));
        cJRNewUserIrctcDetails.setForgotIdText(context.getString(F9.W7Cnq5.pre_t_forgot_id));
        cJRNewUserIrctcDetails.setDescription(context.getString(F9.W7Cnq5.pre_t_irctc_password_description));
        cJRNewUserIrctcDetails.setForgotPasswordText(context.getString(F9.W7Cnq5.train_forgot_password));
        cJRNewUserIrctcDetails.setButtonText(context.getString(F9.W7Cnq5.proceed));
        cJRNewUserIrctcDetails.setNewUserText(context.getString(F9.W7Cnq5.pre_t_create_new_irctc_account));
        recentBookingBody2.setNewUserIrctcDetails(cJRNewUserIrctcDetails);
        return recentBookingBody2;
    }

    public static final String uYRSwDm(String str) {
        if (TextUtils.isEmpty(str)) {
            return "home_normal";
        }
        Uri uri = Uri.parse(str);
        return !TextUtils.isEmpty(uri.getQueryParameter("pulse_journey_type")) ? uri.getQueryParameter("pulse_journey_type") : "home_normal";
    }

    public static final void wtGiK9b(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) AJREmbedWebView.class);
        intent.putExtra("url", str);
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("From", str2);
        }
        CJRTrainUtils cJRTrainUtils = eszJ2B0a;
        if (!TextUtils.isEmpty(cJRTrainUtils.yxejkub(str, "title"))) {
            intent.putExtra("title", cJRTrainUtils.yxejkub(str, "title"));
        }
        context.startActivity(intent);
    }

    public static final void ydGaB1bU(Context context, String str, String str2) {
        if (context != null) {
            View viewInflate = LayoutInflater.from(context).inflate(F9.XbU7b.pre_t_train_alert_dialog_layout, (ViewGroup) null);
            final Dialog dialog = new Dialog(context);
            dialog.setContentView(viewInflate);
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            dialog.show();
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setLayout((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.85d), -2);
            }
            TextView textView = (TextView) viewInflate.findViewById(F9.N1vNRFSd.tv_title);
            if (str == null) {
                str = context.getString(F9.W7Cnq5.error);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            textView.setText(str);
            TextView textView2 = (TextView) viewInflate.findViewById(F9.N1vNRFSd.tv_subtitle);
            if (str2 == null) {
                str2 = context.getString(F9.W7Cnq5.some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(str2, "getString(...)");
            }
            textView2.setText(str2);
            eTQUrp(viewInflate.findViewById(F9.N1vNRFSd.btn_exit), new Function0() { // from class: com.travel.train.utils.JQAVH
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CJRTrainUtils.aNB31q(dialog);
                }
            });
        }
    }

    public static final void z3luKc(Context context, Map map) {
        try {
            HashMap map2 = new HashMap();
            map2.put("user_id", p497q7.Lx1jI.mdZSo(context));
            map2.put(Ac.RFQ3AA8.GTM_KEY_VERTICAL_NAME_NEW, eszJ2B0a.c1pvtY(context) ? "trains_hybrid" : p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS);
            if (map != null) {
                map2.putAll(map);
            }
            SFMiYa.eszJ2B0a().sendCustomEventWithMap("custom_event", map2, context);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final String zDWsfFRp(String url, Map params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb2 = new StringBuilder(url);
        for (Map.Entry entry : params.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt.contains$default((CharSequence) string, (CharSequence) "?", false, 2, (Object) null)) {
                sb2.append("&");
                sb2.append(str);
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(str2);
            } else {
                sb2.append("?");
                sb2.append(str);
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(str2);
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static final HashMap zPJpxWz(Context context) {
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(context));
        return map;
    }

    public final boolean c1pvtY(Context context) {
        return SFMiYa.eszJ2B0a().isTravelH5(context, p497q7.SFMiYa.URL_TYPE_TRAIN);
    }

    public final void mK94T(View view) {
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public final String rjljd6i(Context context) {
        if (context == null) {
            return "";
        }
        VI3TfJlk.MY3jR mY3jR = VI3TfJlk.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext).bsO5Vo("email", "", true);
    }

    public final String rtsRj(Context context) {
        CJRTrainRecentBooking.RecentBookingBody recentBookingBody;
        if (!TextUtils.isEmpty(W7Cnq5.rjljd6i())) {
            return W7Cnq5.rjljd6i();
        }
        if (context != null) {
            if (!p497q7.Lx1jI.ywA25jds(context)) {
                return "non_logged_in_user";
            }
            if (W7Cnq5.zDWsfFRp() != null) {
                CJRTrainRecentBooking cJRTrainRecentBookingZDWsfFRp = W7Cnq5.zDWsfFRp();
                if ((cJRTrainRecentBookingZDWsfFRp != null ? cJRTrainRecentBookingZDWsfFRp.getRecentBookingBody() : null) != null) {
                    CJRTrainRecentBooking cJRTrainRecentBookingZDWsfFRp2 = W7Cnq5.zDWsfFRp();
                    return (cJRTrainRecentBookingZDWsfFRp2 == null || (recentBookingBody = cJRTrainRecentBookingZDWsfFRp2.getRecentBookingBody()) == null || !recentBookingBody.isNewUser()) ? "regular_user" : Ac.RFQ3AA8.GTM_EVENT_USER_TYPE_NEW;
                }
            }
        }
        return null;
    }

    public final String uTIfLNK0(Context context) {
        if (context == null) {
            return "";
        }
        VI3TfJlk.MY3jR mY3jR = VI3TfJlk.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext).bsO5Vo("mobile", "", true);
    }

    public final String yxejkub(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Uri uri = Uri.parse(str);
            if (!TextUtils.isEmpty(uri.getQueryParameter(str2))) {
                return uri.getQueryParameter(str2);
            }
        }
        return "";
    }
}
