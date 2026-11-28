package net.one97.paytm.utils;

import X7.bmQ.LXsi;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.navigation.internal.BX.meAnPBps;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.share.LinkGenerator;
import com.appsflyer.share.ShareInviteHelper;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfig;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;
import p045bc.ReferalData;
import p045bc.ReferalResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class AliKj1I {
    public static final AliKj1I eszJ2B0a = new AliKj1I();
    public static boolean aXYSYCVY = true;
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public AAnYcst(Context context, String str, String str2, String str3, boolean z10, String str4, String str5) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = str3;
            this.xINpNt2d = z10;
            this.fdmP9GD = str4;
            this.vskcqLTQ = str5;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            boolean z10 = this.xINpNt2d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z10);
            AliKj1I.eszJ2B0a.ceTXybVl(this.njNibPNp, "ReferralAppsFlyer", "AssociationResponse", CollectionsKt.arrayListOf(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, "", "failure", "Error_Code " + i10, sb2.toString(), this.fdmP9GD, this.vskcqLTQ), "Paytm landing");
            if (i10 == 401 || i10 == 403 || i10 == 410) {
                Intent intent = new Intent("af_login_time_out_broadcast_event");
                intent.putExtra("referral_unique_link", this.gmzPK);
                aedbszp.MY3jR.aXYSYCVY(CJRJarvisApplication.INSTANCE.aXYSYCVY()).zDWsfFRp(intent);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            String deeplink;
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            if (ijrPaytmDataModel instanceof ReferalResponse) {
                ReferalResponse referalResponse = (ReferalResponse) ijrPaytmDataModel;
                Integer status = referalResponse.getStatus();
                ReferalData data = referalResponse.getData();
                if (status == null || status.intValue() != 1) {
                    AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
                    Context context = this.njNibPNp;
                    String str = this.vo5p9AUA;
                    String str2 = this.gmzPK;
                    String str3 = this.zYD7SXW6;
                    boolean z10 = this.xINpNt2d;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(z10);
                    aliKj1I.ceTXybVl(context, "ReferralAppsFlyer", "AssociationResponse", CollectionsKt.arrayListOf(str, str2, str3, "", "failure", sb2.toString(), this.fdmP9GD, this.vskcqLTQ), "Paytm landing");
                    return;
                }
                if (data == null || (deeplink = data.getDeeplink()) == null) {
                    Context context2 = this.njNibPNp;
                    String str4 = this.vo5p9AUA;
                    String str5 = this.gmzPK;
                    String str6 = this.zYD7SXW6;
                    boolean z11 = this.xINpNt2d;
                    String str7 = this.fdmP9GD;
                    String str8 = this.vskcqLTQ;
                    AliKj1I aliKj1I2 = AliKj1I.eszJ2B0a;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(z11);
                    aliKj1I2.ceTXybVl(context2, "ReferralAppsFlyer", "AssociationResponse", CollectionsKt.arrayListOf(str4, str5, str6, "", "failure", sb3.toString(), str7, str8), "Paytm landing");
                } else {
                    Context context3 = this.njNibPNp;
                    String str9 = this.vo5p9AUA;
                    String str10 = this.gmzPK;
                    String str11 = this.zYD7SXW6;
                    boolean z12 = this.xINpNt2d;
                    String str12 = this.fdmP9GD;
                    String str13 = this.vskcqLTQ;
                    CommonUtility.eszJ2B0a.rE2D9ww(true);
                    AliKj1I aliKj1I3 = AliKj1I.eszJ2B0a;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(z12);
                    aliKj1I3.ceTXybVl(context3, "ReferralAppsFlyer", "AssociationResponse", CollectionsKt.arrayListOf(str9, str10, str11, deeplink, "success", sb4.toString(), str12, str13), "Paytm landing");
                    aliKj1I3.uYRSwDm(deeplink, context3);
                }
                Context context4 = this.njNibPNp;
                if (context4 != null) {
                    AliKj1I.eszJ2B0a.eTQUrp(context4);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class LNd998w implements AppsFlyerConversionListener {
        public final /* synthetic */ Context eszJ2B0a;

        public LNd998w(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onAppOpenAttribution(Map map) {
            if (map != null) {
                Context context = this.eszJ2B0a;
                map.toString();
                com.paytm.onboarding.XbU7b.nyeBEo.eszJ2B0a().d3penA(map);
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) "url_encoded", false, 2, (Object) null)) {
                        String strDecode = URLDecoder.decode(str2);
                        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                        map.put(str, strDecode);
                    }
                }
                map.put("appsflyer_current_date_time", String.valueOf(System.currentTimeMillis()));
                AliKj1I.eszJ2B0a.bsO5Vo((HashMap) map, context, true);
            }
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onAttributionFailure(String str) {
            AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
            Context context = this.eszJ2B0a;
            if (str == null) {
                str = "";
            }
            aliKj1I.ceTXybVl(context, "CentralAppsFlyer", "af_att_failed", CollectionsKt.arrayListOf(str), "Paytm landing");
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onConversionDataFail(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            AliKj1I.eszJ2B0a.ceTXybVl(this.eszJ2B0a, "CentralAppsFlyer", "af_con_failed", CollectionsKt.arrayListOf(errorMessage), "Paytm landing");
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0042  */
        /* JADX WARN: Code duplicated, block: B:63:0x0167 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:4:0x0026, B:6:0x002c, B:8:0x0036, B:13:0x0048, B:15:0x004e, B:17:0x0060, B:20:0x0069, B:22:0x007b, B:23:0x0091, B:26:0x00a6, B:28:0x00b1, B:30:0x00b7, B:32:0x00c2, B:33:0x00ca, B:35:0x00d2, B:37:0x00e6, B:39:0x00ec, B:41:0x0103, B:45:0x0126, B:48:0x0135, B:53:0x013f, B:56:0x0147, B:58:0x0156, B:62:0x0163, B:64:0x0177, B:66:0x017d, B:68:0x0185, B:69:0x019d, B:72:0x01a7, B:123:0x0300, B:125:0x0306, B:126:0x030d, B:127:0x030e, B:129:0x0317, B:131:0x031d, B:133:0x0329, B:136:0x0339, B:138:0x033f, B:140:0x034b, B:141:0x0369, B:143:0x0371, B:145:0x0377, B:63:0x0167, B:73:0x01ae, B:75:0x01ba, B:81:0x01c5, B:83:0x01cd, B:87:0x01d5, B:89:0x01e0, B:93:0x01e8, B:95:0x01f3, B:99:0x01fb, B:101:0x0201, B:103:0x020a, B:107:0x0252, B:111:0x0285, B:114:0x028f, B:118:0x0299, B:121:0x02a1, B:105:0x021e, B:122:0x02c0), top: B:196:0x0026, inners: #1 }] */
        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onConversionDataSuccess(Map map) {
            Object obj;
            Object obj2;
            String str;
            Exception e10;
            String queryParameter;
            String str2;
            String str3;
            String str4 = "campaign";
            String str5 = "af_scheme_parameter";
            String str6 = "af_scheme";
            if (map == null) {
                obj = "af_url_parameter";
                obj2 = "af_url";
                if (map != null) {
                    return;
                } else {
                    return;
                }
            }
            try {
                Object obj3 = map.get("af_status");
                if (obj3 != null) {
                    obj = "af_url_parameter";
                    Context context = this.eszJ2B0a;
                    obj2 = "af_url";
                    if (obj3 instanceof String) {
                        AliKj1I.eszJ2B0a.nyeBEo(context, (String) obj3);
                    }
                } else {
                    obj = "af_url_parameter";
                    obj2 = "af_url";
                }
                if (map != null || !map.containsKey("is_first_launch")) {
                    return;
                }
                Object obj4 = map.get("is_first_launch");
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                if (!((Boolean) obj4).booleanValue()) {
                    return;
                }
                if (map.containsKey("retargeting_conversion_type")) {
                    Object obj5 = map.get("retargeting_conversion_type");
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                    if ("re-attribution".equals((String) obj5)) {
                        HashMap map2 = new HashMap();
                        map2.put("afVerifier", "central");
                        CWlPQz9u.eszJ2B0a.uTIfLNK0(this.eszJ2B0a, "reinstall", map2);
                    }
                }
                map.put("appsflyer_current_date_time", String.valueOf(System.currentTimeMillis()));
                String str7 = "";
                if (map.containsKey("campaign")) {
                    Object obj6 = map.get("campaign");
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                    queryParameter = (String) obj6;
                } else {
                    queryParameter = "";
                }
                if (map.containsKey("shortlink")) {
                    Object obj7 = map.get("shortlink");
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                    str2 = (String) obj7;
                } else {
                    str2 = "";
                }
                Iterator it2 = map.entrySet().iterator();
                while (true) {
                    str7 = str7;
                    if (!it2.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    String str8 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        Iterator it3 = it2;
                        if (value instanceof String) {
                            String str9 = str4;
                            String str10 = str5;
                            String str11 = str6;
                            if (StringsKt.contains$default((CharSequence) value, (CharSequence) "url_encoded", false, 2, (Object) null)) {
                                String strDecode = URLDecoder.decode((String) value);
                                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                                map.put(str8, strDecode);
                            }
                            it2 = it3;
                            str5 = str10;
                            str6 = str11;
                            str4 = str9;
                        } else {
                            it2 = it3;
                        }
                    }
                }
                String str12 = str4;
                String str13 = str5;
                String str14 = str6;
                str = "tyc933xt";
                boolean z10 = map.containsKey("referral_unique_link") || str2.equals("tyc933xt");
                if (map.containsKey("af_status")) {
                    Object obj8 = map.get("af_status");
                    Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                    if ("Non-organic".equals((String) obj8)) {
                        AliKj1I.eszJ2B0a.wtGiK9b(this.eszJ2B0a, z10 ? "referral" : CJRConstants.TAB_PAID);
                    } else {
                        AliKj1I aliKj1I = AliKj1I.eszJ2B0a;
                        Context context2 = this.eszJ2B0a;
                        Object obj9 = map.get("af_status");
                        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
                        aliKj1I.wtGiK9b(context2, (String) obj9);
                    }
                } else {
                    AliKj1I aliKj1I2 = AliKj1I.eszJ2B0a;
                    Context context3 = this.eszJ2B0a;
                    Object obj10 = map.get("af_status");
                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.String");
                    aliKj1I2.wtGiK9b(context3, (String) obj10);
                }
                if (map.containsKey("af_paytm_deeplink")) {
                    String str15 = (String) map.get("af_paytm_deeplink");
                    if (str15 != null) {
                        Context context4 = this.eszJ2B0a;
                        AliKj1I aliKj1I3 = AliKj1I.eszJ2B0a;
                        aliKj1I3.ceTXybVl(context4, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(str2, str15, queryParameter), "Paytm landing");
                        aliKj1I3.jdF33N(context4, str15);
                    }
                    AliKj1I.eszJ2B0a.mTWLV(this.eszJ2B0a, str15, map);
                    return;
                }
                if (z10) {
                    AliKj1I aliKj1I4 = AliKj1I.eszJ2B0a;
                    aliKj1I4.f4bPf(this.eszJ2B0a);
                    try {
                        boolean zContainsKey = map.containsKey("paytmReferralQr");
                        Object obj11 = map.get("referral_unique_link");
                        String str16 = obj11 instanceof String ? (String) obj11 : null;
                        if (str16 == null) {
                            str16 = str7;
                        }
                        Object obj12 = map.get(p497q7.SFMiYa.SOURCE_PARAM);
                        String str17 = obj12 instanceof String ? (String) obj12 : null;
                        if (str17 == null) {
                            str17 = str7;
                        }
                        Object obj13 = map.get("utmt");
                        String str18 = obj13 instanceof String ? (String) obj13 : null;
                        if (str18 == null) {
                            str18 = str7;
                        }
                        Object obj14 = map.get("utm_source");
                        String str19 = obj14 instanceof String ? (String) obj14 : null;
                        if (str19 == null) {
                            str19 = str7;
                        }
                        if (str2.equals("tyc933xt")) {
                            if (StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "referral_unique_link", false, 2, (Object) null)) {
                                str3 = "https://p.paytm.me/xCTH/tyc933xt?c=" + ((Object) queryParameter);
                            } else {
                                str3 = "https://p.paytm.me/xCTH/tyc933xt?referral_unique_link=" + ((Object) str16) + "&c=" + ((Object) queryParameter) + "&paytmReferralQr=" + zContainsKey + "&src=" + ((Object) str17) + "&utmt=" + ((Object) str18);
                            }
                            String str20 = str3;
                            if (str20 != null) {
                                Uri uri = Uri.parse(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str20, Typography.dollar, Typography.amp, false, 4, (Object) null), "?paytmReferralQr", "&paytmReferralQr", false, 4, (Object) null), "?utmt", "&utmt", false, 4, (Object) null));
                                if (uri == null) {
                                    uri = null;
                                }
                                if (uri != null) {
                                    queryParameter = uri.getQueryParameter("c");
                                    if (queryParameter == null) {
                                        queryParameter = str7;
                                    }
                                    String queryParameter2 = uri.getQueryParameter("referral_unique_link");
                                    str16 = queryParameter2 == null ? str7 : queryParameter2;
                                    String queryParameter3 = uri.getQueryParameter(p497q7.SFMiYa.SOURCE_PARAM);
                                    if (queryParameter3 == null) {
                                        queryParameter3 = str7;
                                    }
                                    map.put(str12, queryParameter);
                                    map.put("referral_unique_link", str16);
                                    boolean booleanQueryParameter = uri.getBooleanQueryParameter("paytmReferralQr", false);
                                    map.put("paytmReferralQr", Boolean.valueOf(booleanQueryParameter));
                                    map.put(p497q7.SFMiYa.SOURCE_PARAM, queryParameter3);
                                    map.put("utmt", str18);
                                    str17 = queryParameter3;
                                    zContainsKey = booleanQueryParameter;
                                }
                            }
                        }
                        Context context5 = this.eszJ2B0a;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(zContainsKey);
                        String str21 = str2;
                        String str22 = queryParameter;
                        aliKj1I4.ceTXybVl(context5, "ReferralAppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(str22, str16, str21, str17, DataProviderConfig.RENDER_MODE_DEFERRED, sb2.toString(), "onFirstData", "not_log_in", str18, str19), "Paytm landing");
                        aliKj1I4.fk0tr(this.eszJ2B0a, str22);
                        aliKj1I4.sgXstV(map, this.eszJ2B0a, true);
                        aliKj1I4.myMyVU(map, this.eszJ2B0a);
                        return;
                    } finally {
                        AliKj1I.eszJ2B0a.d3penA(this.eszJ2B0a);
                    }
                }
                String str23 = str2;
                try {
                    if (!map.containsKey(str14) || map.get(str14) == null || TextUtils.isEmpty((String) map.get(str14))) {
                        if (map.containsKey("af_dp")) {
                            String strZDWsfFRp = HicDZW.eszJ2B0a.zDWsfFRp(map, (String) map.get("af_dp"));
                            if (strZDWsfFRp != null) {
                                Context context6 = this.eszJ2B0a;
                                AliKj1I aliKj1I5 = AliKj1I.eszJ2B0a;
                                aliKj1I5.ceTXybVl(context6, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(str23, strZDWsfFRp, queryParameter), "Paytm landing");
                                aliKj1I5.jdF33N(context6, strZDWsfFRp);
                            }
                            AliKj1I.eszJ2B0a.mTWLV(this.eszJ2B0a, strZDWsfFRp, map);
                            return;
                        }
                        String str24 = (String) map.get("af_sub1");
                        String str25 = (String) map.get("af_status");
                        if (TextUtils.isEmpty(str24) || TextUtils.isEmpty(str25) || !StringsKt.equals(str25, "Non-organic", true)) {
                            return;
                        }
                        String str26 = "paytmmp://" + str24;
                        AliKj1I aliKj1I6 = AliKj1I.eszJ2B0a;
                        String strRtsRj = aliKj1I6.rtsRj(map);
                        if (!TextUtils.isEmpty(strRtsRj)) {
                            str26 = str26 + strRtsRj;
                        }
                        aliKj1I6.uYRSwDm(str26, this.eszJ2B0a);
                        return;
                    }
                    String str27 = (String) map.get(str14);
                    if (map.containsKey(str13) && map.get(str13) != null && !TextUtils.isEmpty((String) map.get(str13))) {
                        str27 = str27 + "?" + AliKj1I.eszJ2B0a.yxejkub((String) map.get(str13));
                    }
                    Object obj15 = obj2;
                    if (map.containsKey(obj15) && map.get(obj15) != null && !TextUtils.isEmpty((String) map.get(obj15))) {
                        String str28 = (str27 == null || !StringsKt.contains$default((CharSequence) str27, (CharSequence) "?", false, 2, (Object) null)) ? "?" : "&";
                        str27 = str27 + str28 + p497q7.SFMiYa.DEEPLINK_URL_PREFIX + ((String) map.get(obj15));
                    }
                    Object obj16 = obj;
                    if (map.containsKey(obj16) && map.get(obj16) != null && !TextUtils.isEmpty((String) map.get(obj16))) {
                        str27 = str27 + "?" + AliKj1I.eszJ2B0a.yxejkub((String) map.get(obj16));
                    }
                    if (str27 != null) {
                        Context context7 = this.eszJ2B0a;
                        AliKj1I aliKj1I7 = AliKj1I.eszJ2B0a;
                        aliKj1I7.ceTXybVl(context7, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(str23, str27, queryParameter), "Paytm landing");
                        aliKj1I7.jdF33N(context7, str27);
                        aliKj1I7.ceTXybVl(context7, "CentralAppsFlyer", "afCustomEventTriggered", CollectionsKt.arrayListOf(str27), "home");
                    }
                    AliKj1I.eszJ2B0a.mTWLV(this.eszJ2B0a, str27, map);
                    return;
                } catch (Exception e11) {
                    e10 = e11;
                }
            } catch (Exception e12) {
                e10 = e12;
                str = null;
            }
            AliKj1I.eszJ2B0a.ceTXybVl(this.eszJ2B0a, "CentralAppsFlyer", "af_conversion_data_exception", CollectionsKt.arrayListOf(map != null ? map.toString() : str), "Paytm landing");
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class MY3jR implements LinkGenerator.ResponseListener {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ Function2 eszJ2B0a;

        public MY3jR(Function2 function2, int i10) {
            this.eszJ2B0a = function2;
            this.aXYSYCVY = i10;
        }

        @Override // com.appsflyer.share.LinkGenerator.ResponseListener
        public void onResponse(String s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            this.eszJ2B0a.invoke(s10, Integer.valueOf(this.aXYSYCVY));
        }

        @Override // com.appsflyer.share.LinkGenerator.ResponseListener
        public void onResponseError(String s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            this.eszJ2B0a.invoke(s10, Integer.valueOf(this.aXYSYCVY));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ Context njNibPNp;

        public RFQ3AA8(Context context) {
            this.njNibPNp = context;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            String deeplink;
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            if (ijrPaytmDataModel instanceof ReferalResponse) {
                ReferalResponse referalResponse = (ReferalResponse) ijrPaytmDataModel;
                Integer status = referalResponse.getStatus();
                ReferalData data = referalResponse.getData();
                if (status != null && status.intValue() == 1) {
                    if (data != null) {
                        if (!Intrinsics.areEqual(data.getValid(), Boolean.TRUE)) {
                            data = null;
                        }
                        if (data != null && (deeplink = data.getDeeplink()) != null) {
                            Context context = this.njNibPNp;
                            CommonUtility.eszJ2B0a.rE2D9ww(true);
                            AliKj1I.eszJ2B0a.uYRSwDm(deeplink, context);
                        }
                    }
                    AliKj1I.eszJ2B0a.eTQUrp(this.njNibPNp);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x030e  */
    public final void bsO5Vo(HashMap map, Context context, boolean z10) {
        String str;
        String strReplace$default;
        Context context2;
        boolean z11;
        Context context3;
        AliKj1I aliKj1I = this;
        Intrinsics.checkNotNullParameter(context, "context");
        if (map == null) {
            return;
        }
        String str2 = "";
        if (map.containsKey("campaign")) {
            Object obj = map.get("campaign");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            str = (String) obj;
        } else {
            str = "";
        }
        if (map.containsKey("shortlink")) {
            Object obj2 = map.get("shortlink");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            strReplace$default = (String) obj2;
        } else {
            strReplace$default = "";
        }
        if (map.containsKey("af_paytm_deeplink")) {
            String str3 = (String) map.get("af_paytm_deeplink");
            if (str3 != null) {
                AliKj1I aliKj1I2 = eszJ2B0a;
                aliKj1I2.ceTXybVl(context, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(strReplace$default, str3, str), "Paytm landing");
                aliKj1I2.gA0EO(map, context, str3);
                return;
            }
            return;
        }
        if (!map.containsKey("referral_unique_link") && !n84TFkA9(map)) {
            if (!map.containsKey("af_scheme") || map.get("af_scheme") == null || TextUtils.isEmpty((CharSequence) map.get("af_scheme"))) {
                if (map.containsKey("af_dp")) {
                    String strZDWsfFRp = HicDZW.eszJ2B0a.zDWsfFRp(map, (String) map.get("af_dp"));
                    if (strZDWsfFRp != null) {
                        AliKj1I aliKj1I3 = eszJ2B0a;
                        aliKj1I3.ceTXybVl(context, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(strReplace$default, strZDWsfFRp, str), "Paytm landing");
                        aliKj1I3.gA0EO(map, context, strZDWsfFRp);
                        return;
                    }
                    return;
                }
                return;
            }
            String str4 = (String) map.get("af_scheme");
            try {
                if (map.containsKey("af_scheme_parameter") && map.get("af_scheme_parameter") != null && !TextUtils.isEmpty((CharSequence) map.get("af_scheme_parameter"))) {
                    str4 = str4 + "?" + aliKj1I.yxejkub((String) map.get("af_scheme_parameter"));
                }
                if (map.containsKey("af_url") && map.get("af_url") != null && !TextUtils.isEmpty((CharSequence) map.get("af_url"))) {
                    String str5 = (str4 == null || !StringsKt.contains$default((CharSequence) str4, (CharSequence) "?", false, 2, (Object) null)) ? "?" : "&";
                    str4 = str4 + str5 + p497q7.SFMiYa.DEEPLINK_URL_PREFIX + map.get("af_url");
                }
                if (map.containsKey("af_url_parameter") && map.get("af_url_parameter") != null && !TextUtils.isEmpty((CharSequence) map.get("af_url_parameter"))) {
                    str4 = str4 + "?" + aliKj1I.yxejkub((String) map.get("af_url_parameter"));
                }
                String str6 = str4;
                if (str6 != null) {
                    AliKj1I aliKj1I4 = eszJ2B0a;
                    aliKj1I4.ceTXybVl(context, "CentralAppsFlyer", "afCustomEventTriggered", CollectionsKt.arrayListOf(str6), "home");
                    aliKj1I4.ceTXybVl(context, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(strReplace$default, str6, str), "Paytm landing");
                    aliKj1I4.gA0EO(map, context, str6);
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
            } catch (Exception unused) {
                Unit unit2 = Unit.INSTANCE;
                return;
            }
        }
        if (z10) {
            aliKj1I.f4bPf(context);
        }
        try {
            boolean zContainsKey = map.containsKey("paytmReferralQr");
            String str7 = (String) map.get("utmt");
            if (str7 == null) {
                str7 = "";
            }
            String str8 = (String) map.get("referral_unique_link");
            if (str8 == null) {
                str8 = "";
            }
            String str9 = (String) map.get(p497q7.SFMiYa.SOURCE_PARAM);
            if (str9 == null) {
                str9 = "";
            }
            String str10 = (String) map.get("utm_source");
            String str11 = str10 == null ? "" : str10;
            if (TextUtils.isEmpty(str8) && n84TFkA9(map)) {
                String str12 = (String) map.get("link");
                if (str12 != null) {
                    String strReplace$default2 = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str12, Typography.dollar, Typography.amp, false, 4, (Object) null), "?paytmReferralQr", "&paytmReferralQr", false, 4, (Object) null), "?utmt", "&utmt", false, 4, (Object) null);
                    Uri uri = Uri.parse(strReplace$default2);
                    if (uri == null) {
                        uri = null;
                    }
                    if (uri != null) {
                        String queryParameter = uri.getQueryParameter("c");
                        str = queryParameter == null ? "" : queryParameter;
                        String queryParameter2 = uri.getQueryParameter("referral_unique_link");
                        str8 = queryParameter2 == null ? "" : queryParameter2;
                        String queryParameter3 = uri.getQueryParameter(p497q7.SFMiYa.SOURCE_PARAM);
                        str9 = queryParameter3 == null ? "" : queryParameter3;
                        String path = uri.getPath();
                        if (path != null) {
                            strReplace$default = StringsKt.replace$default(path, "/xCTH/", "", false, 4, (Object) null);
                        }
                        zContainsKey = StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) "paytmReferralQr", false, 2, (Object) null);
                        String queryParameter4 = uri.getQueryParameter("utmt");
                        if (queryParameter4 != null) {
                            str2 = queryParameter4;
                        }
                        str7 = str2;
                    }
                }
            } else if (TextUtils.isEmpty(strReplace$default)) {
                if (map.containsKey("path")) {
                    Object obj3 = map.get("path");
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    str2 = (String) obj3;
                }
                strReplace$default = StringsKt.replace$default(str2, "/xCTH/", "", false, 4, (Object) null);
            }
            String str13 = str7;
            String str14 = str;
            String str15 = strReplace$default;
            String str16 = str8;
            String str17 = str9;
            aliKj1I.fk0tr(context, str14);
            aliKj1I.sgXstV(map, context, false);
            myMyVU(map, context);
            OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
            oAuthPreferenceHelper.ceTXybVl();
            boolean zIQPti = p497q7.LNd998w.iQPti(context);
            boolean zEGN7m5 = p497q7.Lx1jI.eGN7m5(context);
            String str18 = zIQPti ? "log_in" : "not_log_in";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(zContainsKey);
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str14, str16, str15, str17, "", sb2.toString(), "onAppOpen", str13, str11);
            Context context4 = context;
            try {
                aliKj1I.ceTXybVl(context4, "ReferralAppsFlyer", "ClickedEvent", arrayListArrayListOf, "Paytm landing");
                try {
                    if (oAuthPreferenceHelper.ceTXybVl() && p497q7.LNd998w.iQPti(context) && aXYSYCVY) {
                        z11 = zContainsKey;
                    } else if (zIQPti && zEGN7m5) {
                        z11 = zContainsKey;
                        eImdmIyv(context, str16, str14, str15, z11, str17, str13);
                    } else {
                        z11 = zContainsKey;
                    }
                    if (zEGN7m5) {
                        aliKj1I = this;
                        context3 = context;
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(z11);
                        ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(str14, str16, str15, str18, "non deferred", sb3.toString(), str13);
                        aliKj1I = this;
                        context4 = context;
                        aliKj1I.ceTXybVl(context4, "ReferralAppsFlyer", "no_internet_at_assoc_time", arrayListArrayListOf2, "Paytm landing");
                        context3 = context4;
                    }
                    if (z10) {
                        aliKj1I.d3penA(context3);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    aliKj1I = this;
                    context2 = context;
                    if (z10) {
                        aliKj1I.d3penA(context2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                context2 = context4;
            }
        } catch (Throwable th4) {
            th = th4;
            context2 = context;
        }
    }

    public final void c1pvtY(Context context, String tag, String code) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(code, "code");
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("applyReferralCodeApi");
        if (strMO2eijT == null || strMO2eijT.length() == 0) {
            strMO2eijT = null;
        }
        if (strMO2eijT == null) {
            strMO2eijT = "https://gateway.paytm.com/api/v5/promocard/supercash/referral/apply-referral-code";
        }
        String string = Uri.parse(strMO2eijT).buildUpon().appendQueryParameter(Item.KEY_TAG, tag).appendQueryParameter("code", code).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strOZ7qYn = O0DWnU.oZ7qYn(context);
        if (strOZ7qYn == null) {
            strOZ7qYn = "";
        }
        new CJRCommonNetworkCallBuilder().setContext(context).setUrl(string).setType(CJRCommonNetworkCall.MethodType.POST).setRequestHeaders(MapsKt.hashMapOf(TuplesKt.to("sso_token", strOZ7qYn), TuplesKt.to("x-user-id", p497q7.LNd998w.gOqrBax(context)), TuplesKt.to("Content-Type", "application/json"))).setPaytmCommonApiListener(new RFQ3AA8(context)).setModel(new ReferalResponse(null, null, null, 7, null)).setVerticalId(CJRCommonNetworkCall.VerticalId.CASHBACK).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("CJRAppsFlyerHelper").build().performNetworkRequest();
    }

    public final void ceTXybVl(Context context, String str, String str2, ArrayList arrayList, String str3) {
        String str4 = "referral";
        if (str != null && (Intrinsics.areEqual("AppsFlyer", str) || Intrinsics.areEqual("CentralAppsFlyer", str))) {
            str4 = "home";
        }
        net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, str, str2, arrayList, "", str3, str4);
    }

    public final void d3penA(Context context) {
        ceTXybVl(context, "ReferralAppsFlyer", "referral_appsflyer_link_resolved", new ArrayList(), "Paytm landing");
    }

    public final void eImdmIyv(Context context, String link, String campaignName, String shortCode, boolean z10, String source, String utmt) {
        String str;
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(campaignName, "campaignName");
        Intrinsics.checkNotNullParameter(shortCode, "shortCode");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(utmt, "utmt");
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("referral_link");
        String str2 = p480pl.MY3jR.mTWLV() ? "https://staging.paytm.com/papi/v5/promocard/supercash/referral/association" : "https://gateway.paytm.com/api/v5/promocard/supercash/referral/association";
        if (TextUtils.isEmpty(strMO2eijT)) {
            str = str2 + "?link=" + link + "&clicked_at=" + System.currentTimeMillis();
        } else {
            str = strMO2eijT + "?link=" + link + "&clicked_at=" + System.currentTimeMillis();
        }
        String str3 = str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z10);
        ceTXybVl(context, "ReferralAppsFlyer", "AssociationEventTriggered", CollectionsKt.arrayListOf(campaignName, link, shortCode, sb2.toString(), source, utmt), "Paytm landing");
        HashMap map = new HashMap();
        String strOZ7qYn = O0DWnU.oZ7qYn(context);
        if (strOZ7qYn == null) {
            strOZ7qYn = "";
        }
        map.put("sso_token", strOZ7qYn);
        new CJRCommonNetworkCallBuilder().setContext(context).setUrl(str3).setType(CJRCommonNetworkCall.MethodType.GET).setRequestHeaders(map).setPaytmCommonApiListener(new AAnYcst(context, campaignName, link, shortCode, z10, source, utmt)).setModel(new ReferalResponse(null, null, null, 7, null)).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("CJRAppsFlyerHelper").build().performNetworkRequest();
    }

    public final void eTQUrp(Context context) {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
        aAnYcstEszJ2B0a.wtGiK9b("appsflyer_map_data", "", false);
        aAnYcstEszJ2B0a.eImdmIyv("af_is_deferred", false, false);
        aAnYcstEszJ2B0a.wtGiK9b("h5_referral_unique_link", "", false);
        aAnYcstEszJ2B0a.wtGiK9b("login_referral_tag", "", false);
        aAnYcstEszJ2B0a.wtGiK9b("login_referral_code", "", false);
    }

    public final Unit egsKh(String str, Context context) {
        if (str == null) {
            return null;
        }
        eszJ2B0a.uYRSwDm(str, context);
        return Unit.INSTANCE;
    }

    public final void f4bPf(Context context) {
        ceTXybVl(context, "ReferralAppsFlyer", "referral_appsflyer_link_resolutionstarted", new ArrayList(), "Paytm landing");
    }

    public final void fk0tr(Context context, String str) {
        HashMap map = new HashMap();
        map.put("campaign", str);
        map.put("afVerifier", "referral");
        CWlPQz9u.eszJ2B0a.uTIfLNK0(context, "referral_active", map);
    }

    public final void gA0EO(HashMap map, Context context, String str) {
        if (OAuthPreferenceHelper.eszJ2B0a.ceTXybVl() && p497q7.LNd998w.iQPti(context)) {
            if (aXYSYCVY) {
                sgXstV(map, context, false);
                return;
            } else {
                egsKh(str, context);
                return;
            }
        }
        DeepLinkData deepLinkDataEszJ2B0a = net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a(context, str, null);
        if (deepLinkDataEszJ2B0a != null && net.one97.paytm.deeplink.NUIvmoc.oZ7qYn(context, deepLinkDataEszJ2B0a) && aXYSYCVY) {
            sgXstV(map, context, false);
        } else {
            egsKh(str, context);
        }
    }

    public final void jAM6dcNA(Context context, String str, HashMap map, Function2 generateShortUrl, int i10) {
        Intrinsics.checkNotNullParameter(generateShortUrl, "generateShortUrl");
        LinkGenerator linkGeneratorGenerateInviteUrl = ShareInviteHelper.generateInviteUrl(context);
        linkGeneratorGenerateInviteUrl.setChannel(str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (!StringsKt.equals("af_dp", str2, true)) {
                    linkGeneratorGenerateInviteUrl.addParameter(str2, str3);
                }
                if (!map.containsKey("is_retargeting")) {
                    linkGeneratorGenerateInviteUrl.addParameter("is_retargeting", "true");
                }
            }
            String str4 = (String) map.get("af_dp");
            if (!TextUtils.isEmpty(str4)) {
                String strReplace$default = str4 != null ? StringsKt.replace$default(str4, Typography.amp, Typography.dollar, false, 4, (Object) null) : null;
                if (strReplace$default == null || !StringsKt.startsWith$default(strReplace$default, "paytmmp://", false, 2, (Object) null)) {
                    linkGeneratorGenerateInviteUrl.setBaseDeeplink(strReplace$default);
                } else {
                    try {
                        String strReplace$default2 = StringsKt.replace$default(strReplace$default, "paytmmp://", "", false, 4, (Object) null);
                        linkGeneratorGenerateInviteUrl.setBaseDeeplink("paytmmp://");
                        linkGeneratorGenerateInviteUrl.setDeeplinkPath(strReplace$default2);
                    } catch (Exception unused) {
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        linkGeneratorGenerateInviteUrl.setBrandDomain("p.paytm.me");
        linkGeneratorGenerateInviteUrl.generateLink(context, new MY3jR(generateShortUrl, i10));
    }

    public final void jdF33N(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str != null ? StringsKt.replace$default(str, Typography.dollar, Typography.amp, false, 4, (Object) null) : null);
        Uri uri2 = uri != null ? uri : null;
        if (uri2 != null) {
            String queryParameter = uri2.getQueryParameter("utm_medium");
            if (queryParameter == null) {
                queryParameter = "";
            }
            CPitRVD.eszJ2B0a.eszJ2B0a(context).wtGiK9b("af_utm_medium", queryParameter, false);
        }
    }

    public final void mK94T(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppsFlyerLib.getInstance().init(p497q7.SFMiYa.APPSFLYER_DEV_KEY, new LNd998w(context), context.getApplicationContext());
    }

    public final void mTWLV(Context context, String str, Map map) {
        DeepLinkData deepLinkDataEszJ2B0a = net.one97.paytm.deeplink.NUIvmoc.eszJ2B0a(context, str, null);
        if (deepLinkDataEszJ2B0a == null || !net.one97.paytm.deeplink.NUIvmoc.oZ7qYn(context, deepLinkDataEszJ2B0a)) {
            egsKh(str, context);
        } else {
            sgXstV(map, context, true);
        }
    }

    public final boolean n84TFkA9(HashMap map) {
        return map != null && map.containsKey("link") && map.get("link") != null && StringsKt.startsWith$default(String.valueOf(map.get("link")), "https://p.paytm.me/xCTH/tyc933xt", false, 2, (Object) null);
    }

    public final void nyeBEo(Context context, String str) {
        CPitRVD.eszJ2B0a.eszJ2B0a(context).wtGiK9b("af_status", str, false);
    }

    public final void oyaOvpOs(Context activity, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            try {
                AppsFlyerLib.getInstance().setAndroidIdData(Settings.Secure.getString(activity.getContentResolver(), "android_id"));
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            AppsFlyerLib.getInstance().setCollectIMEI(false);
            AppsFlyerLib.getInstance().setOneLinkCustomDomain("p.paytm.me");
            AppsFlyerLib.getInstance().setAppInviteOneLink("xCTH");
            AppsFlyerLib.getInstance().setDebugLog(false);
            AppsFlyerLib.getInstance().setCurrencyCode("INR");
            AppsFlyerLib.getInstance().start(activity);
            if (z10) {
                return;
            }
            z3luKc(CollectionsKt.arrayListOf("success"), "CentralAppsFlyer", "af_initialized", activity);
        } catch (Exception e11) {
            if (!z10) {
                z3luKc(CollectionsKt.arrayListOf("failed"), "CentralAppsFlyer", "af_initialized", activity);
            }
            if (p497q7.Lx1jI.jAM6dcNA) {
                e11.getMessage();
            }
        }
    }

    public final void rJCQt16(HashMap map, Context context) {
        String str;
        String str2;
        Context context2;
        Context context3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (map != null) {
            if (map.containsKey("campaign")) {
                Object obj = map.get("campaign");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj;
            } else {
                str = "";
            }
            if (map.containsKey("shortlink")) {
                Object obj2 = map.get("shortlink");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                str2 = (String) obj2;
            } else {
                str2 = "";
            }
            if (map.containsKey("af_paytm_deeplink")) {
                String str3 = (String) map.get("af_paytm_deeplink");
                if (str3 != null) {
                    eszJ2B0a.ceTXybVl(context, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(str2, str3, str), "Paytm landing");
                }
                egsKh(str3, context);
                return;
            }
            if (map.containsKey("referral_unique_link")) {
                String str4 = (String) map.get("referral_unique_link");
                String str5 = (String) map.get(p497q7.SFMiYa.SOURCE_PARAM);
                String str6 = (String) map.get("utmt");
                boolean zContainsKey = map.containsKey("paytmReferralQr");
                if (TextUtils.isEmpty(str4) || !p497q7.Lx1jI.eGN7m5(context)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(zContainsKey);
                    ceTXybVl(context, "ReferralAppsFlyer", "no_internet_at_assoc_time", CollectionsKt.arrayListOf(str, str4, str2, "log_in", DataProviderConfig.RENDER_MODE_DEFERRED, sb2.toString(), "onFirstData", str5, str6), "Paytm landing");
                    return;
                } else {
                    if (str4 != null) {
                        eImdmIyv(context, str4, str, str2, zContainsKey, str5 == null ? "" : str5, str6 == null ? "" : str6);
                        return;
                    }
                    return;
                }
            }
            if (!map.containsKey("af_scheme") || map.get("af_scheme") == null || TextUtils.isEmpty((String) map.get("af_scheme"))) {
                if (map.containsKey("af_dp")) {
                    String strZDWsfFRp = HicDZW.eszJ2B0a.zDWsfFRp(map, (String) map.get("af_dp"));
                    if (strZDWsfFRp != null) {
                        context2 = context;
                        eszJ2B0a.ceTXybVl(context2, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(str2, strZDWsfFRp, str), "Paytm landing");
                    } else {
                        context2 = context;
                    }
                    egsKh(strZDWsfFRp, context2);
                    return;
                }
                return;
            }
            String str7 = (String) map.get("af_scheme");
            try {
                if (map.containsKey("af_scheme_parameter") && map.get("af_scheme_parameter") != null && !TextUtils.isEmpty((String) map.get("af_scheme_parameter"))) {
                    str7 = str7 + "?" + yxejkub((String) map.get("af_scheme_parameter"));
                }
                if (map.containsKey("af_url") && map.get("af_url") != null && !TextUtils.isEmpty((String) map.get("af_url"))) {
                    String str8 = (str7 == null || !StringsKt.contains$default((CharSequence) str7, (CharSequence) "?", false, 2, (Object) null)) ? "?" : "&";
                    str7 = str7 + str8 + p497q7.SFMiYa.DEEPLINK_URL_PREFIX + ((String) map.get("af_url"));
                }
                if (map.containsKey("af_url_parameter") && map.get("af_url_parameter") != null && !TextUtils.isEmpty((String) map.get("af_url_parameter"))) {
                    str7 = str7 + "?" + yxejkub((String) map.get("af_url_parameter"));
                }
                String str9 = str7;
                if (str9 != null) {
                    eszJ2B0a.ceTXybVl(context, "AppsFlyer", "ClickedEvent", CollectionsKt.arrayListOf(str2, str9, str), "Paytm landing");
                    context3 = context;
                } else {
                    context3 = context;
                }
                egsKh(str9, context3);
            } catch (Exception unused) {
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final String sMxPLer(Object obj) {
        if (obj == null) {
            return "";
        }
        String string = obj instanceof String ? (String) obj : obj.toString();
        return TextUtils.isEmpty(string) ? "" : string;
    }

    public final void uYRSwDm(String str, Context context) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, StringsKt.replace$default(str, Typography.dollar, Typography.amp, false, 4, (Object) null), null, null, 8, null);
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    public final void wtGiK9b(Context context, String str) {
        CPitRVD.eszJ2B0a.eszJ2B0a(context).wtGiK9b("af_conversion_type", str, false);
    }

    public final String yxejkub(String str) {
        String str2 = "";
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                if (TextUtils.isEmpty(str2)) {
                    str2 = str2 + next + p497q7.SFMiYa.EQUAL_TO + string;
                } else {
                    str2 = str2 + "&" + next + p497q7.SFMiYa.EQUAL_TO + string;
                }
            }
        } catch (Exception unused) {
        }
        return str2;
    }

    public final void z3luKc(ArrayList messages, String customMessage1, String customMessage2, Context context) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(customMessage2, "customMessage2");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String str = PI2oT3rO.RFQ3AA8.LocalError.stringValue;
            if (str == null) {
                str = "";
            }
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            String json = new Gson().toJson(messages);
            n1vNRFSd.vBYu1("home");
            n1vNRFSd.pIeOLUO0(json);
            n1vNRFSd.cNOKsX(customMessage1);
            n1vNRFSd.u4hrVG5i(customMessage2);
            n1vNRFSd.qTUhfZ(customMessage1);
            n1vNRFSd.xAepMXB(str);
            PI2oT3rO.qLLw0g(n1vNRFSd, str, context);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final String rtsRj(Map map) {
        if (map == null) {
            return null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            boolean z10 = true;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (!TextUtils.isEmpty(str)) {
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.CharSequence");
                    if (!TextUtils.isEmpty((CharSequence) value)) {
                        if (z10) {
                            sb2.append(meAnPBps.BCirHLInUc);
                            z10 = false;
                        } else {
                            sb2.append("&");
                        }
                        sb2.append(URLEncoder.encode(str, "UTF-8"));
                        sb2.append(p497q7.SFMiYa.EQUAL_TO);
                        sb2.append(URLEncoder.encode((String) value, "UTF-8"));
                    }
                }
            }
            return sb2.toString();
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public final void sgXstV(Map map, Context context, boolean z10) {
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, tqdchUKWAvwgVj.OhWQDLew);
        C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(applicationContext);
        aAnYcstEszJ2B0a.wtGiK9b("appsflyer_map_data", new Gson().toJson(map), false);
        aAnYcstEszJ2B0a.eImdmIyv("af_is_deferred", z10, false);
    }

    public final void myMyVU(Map map, Context context) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(applicationContext);
        aAnYcstEszJ2B0a.wtGiK9b("h5_referrer_name", sMxPLer(map.get("referrer_name")), false);
        aAnYcstEszJ2B0a.wtGiK9b(LXsi.funa, sMxPLer(map.get("referrerCustId")), false);
    }
}
