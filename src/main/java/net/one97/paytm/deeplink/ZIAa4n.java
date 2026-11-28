package net.one97.paytm.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import kotlin.text.Typography;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.ScanPayDeeplinkConstants;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ZIAa4n {
    public static String aXYSYCVY(DeepLinkData deepLinkData) {
        if (deepLinkData == null) {
            return "";
        }
        if (TextUtils.isEmpty(deepLinkData.getUrlType())) {
            return "paytmmp://".equals(deepLinkData.getMDeepLinkUrl()) ? Uri.parse(deepLinkData.getMDeepLinkUrl()).getHost() : "";
        }
        return deepLinkData.getUrlType();
    }

    public static boolean eszJ2B0a(DeepLinkData deepLinkData) {
        deepLinkData.getMDeepLinkUrl();
        String strAXYSYCVY = aXYSYCVY(deepLinkData);
        return ScanPayDeeplinkConstants.URL_TYPE_PAY_SCANQR.equalsIgnoreCase(strAXYSYCVY) || "cash_wallet".equalsIgnoreCase(strAXYSYCVY) || "cashier_page".equalsIgnoreCase(strAXYSYCVY) || "scan_pay".equalsIgnoreCase(strAXYSYCVY) || "beneficiary".equalsIgnoreCase(strAXYSYCVY) || ScanPayDeeplinkConstants.URL_TYPE_SPLIT_BILL.equalsIgnoreCase(strAXYSYCVY) || "lifafa".equalsIgnoreCase(strAXYSYCVY) || ScanPayDeeplinkConstants.URL_TYPE_SCANNER_SHORTCUT.equalsIgnoreCase(strAXYSYCVY) || p454op.MY3jR.eImdmIyv(deepLinkData.getMDeepLinkUrl());
    }

    public static Bundle ivfTYNl(Context context, DeepLinkData deepLinkData) {
        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.ivfTYNl(context, "cashier_page_referrer")) {
            return deepLinkData.getMBundle();
        }
        return null;
    }

    public static void zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        HashMap map = new HashMap();
        map.put("event_category", "cashier_page_referrer");
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", deepLinkData.getIsInternal() ? p497q7.SFMiYa.URL_TYPE_INTERNAL : "external");
        map.put("event_label", deepLinkData.getMDeepLinkUrl());
        map.put("name", deepLinkData.getUrlType());
        net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", map, context, 0, false);
    }

    public static JmXmcSi eLbhX59K(Context context, String str, DeepLinkData deepLinkData) {
        Intent intentEszJ2B0a;
        Intent intentEszJ2B0a2;
        String str2;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        deepLinkData.getUrlType();
        if (ScanPayDeeplinkConstants.URL_TYPE_PAY_SCANQR.equalsIgnoreCase(deepLinkData.getUrlType())) {
            QrScanSessionLogger.getInstance().setTriggerPoint("Scan");
            intentEszJ2B0a = net.one97.paytm.scanner.utils.GU39Hcg.eszJ2B0a.eszJ2B0a(context);
            intentEszJ2B0a.putExtra("scan_only", true);
            intentEszJ2B0a.putExtra("TRIGGER", "MIDDLE_SCAN");
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mDeepLinkUri != null) {
                intentEszJ2B0a.putExtra("utm_medium", mDeepLinkUri.getQueryParameter("utm_medium"));
            }
        } else {
            if (ScanPayDeeplinkConstants.URL_TYPE_SCANNER_SHORTCUT.equalsIgnoreCase(deepLinkData.getUrlType())) {
                p497q7.CuakH3s9.eszJ2B0a.eszJ2B0a(context, new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("paytmmp").authority(ScanPayDeeplinkConstants.URL_TYPE_PAY_SCANQR).appendQueryParameter("utm_medium", "growth_shortcut").build()), context.getString(R.string.scanner_shortcut_title), R.drawable.scanner_shortcut_icon, "paytm-scanner-shortcut");
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
            if ("scan_pay".equalsIgnoreCase(deepLinkData.getUrlType())) {
                Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri2 != null) {
                    String queryParameter = mDeepLinkUri2.getQueryParameter("recipient");
                    String queryParameter2 = mDeepLinkUri2.getQueryParameter("amount");
                    String queryParameter3 = mDeepLinkUri2.getQueryParameter("comment");
                    String queryParameter4 = mDeepLinkUri2.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2M_COMMENT_EDITABLE);
                    String queryParameter5 = mDeepLinkUri2.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2M_AMOUNT_EDITABLE);
                    String queryParameter6 = mDeepLinkUri2.getQueryParameter("utm_medium");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        Ec.MY3jR.eszJ2B0a().handleDeepLink(context, Ec.MY3jR.eszJ2B0a().getPayDeeplink(null, null, null, queryParameter, null, queryParameter2, queryParameter3, p454op.AAnYcst.rtsRj(queryParameter5), p454op.AAnYcst.rtsRj(queryParameter4), null, queryParameter6, true), null);
                        return JmXmcSi.AAnYcst.eszJ2B0a;
                    }
                }
                intentEszJ2B0a2 = net.one97.paytm.scanner.utils.GU39Hcg.eszJ2B0a.eszJ2B0a(context);
                if (deepLinkData.getMBundle() != null) {
                    intentEszJ2B0a2.putExtra("isFromScan", deepLinkData.getMBundle().getBoolean("isFromScan", false));
                }
                if (mDeepLinkUri2 != null) {
                    intentEszJ2B0a2.putExtra("utm_medium", mDeepLinkUri2.getQueryParameter("utm_medium"));
                }
                intentEszJ2B0a2.putExtra("isFromDeeplink", true);
            } else if (!"cash_wallet".equalsIgnoreCase(deepLinkData.getUrlType())) {
                if ("cashier_page".equalsIgnoreCase(deepLinkData.getUrlType())) {
                    if (!TextUtils.isEmpty(str)) {
                        Uri uri = Uri.parse(str);
                        String queryParameter7 = uri.getQueryParameter(ScanPayDeeplinkConstants.QP_QR_ID);
                        String queryParameter8 = uri.getQueryParameter("mid");
                        String queryParameter9 = uri.getQueryParameter("vpa");
                        if (!TextUtils.isEmpty(queryParameter8) || !TextUtils.isEmpty(queryParameter9) || !TextUtils.isEmpty(queryParameter7)) {
                            String payDeeplink = Ec.MY3jR.eszJ2B0a().getPayDeeplink(null, queryParameter8, queryParameter9, queryParameter7, uri.getQueryParameter("name"), null, null, true, true, uri.getQueryParameter("imageurl"), uri.getQueryParameter("source"), true);
                            new net.one97.paytm.scanner.utils.JQAVH(Ec.MY3jR.eszJ2B0a()).eszJ2B0a("cashier_eas_redirection", "Deeplink", deepLinkData.getMDeepLinkUrl() + " redirected to " + str, CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS, fsCaRAQgJwKsm.gIb, fsCaRAQgJwKsm.gIb);
                            zDWsfFRp(context, deepLinkData);
                            Ec.MY3jR.eszJ2B0a().handleDeepLink(context, payDeeplink, ivfTYNl(context, deepLinkData));
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                        intentEszJ2B0a = net.one97.paytm.scanner.utils.GU39Hcg.eszJ2B0a.eszJ2B0a(context);
                        if (deepLinkData.getMBundle() != null) {
                            intentEszJ2B0a.putExtra("isFromScan", deepLinkData.getMBundle().getBoolean("isFromScan", false));
                        }
                        intentEszJ2B0a.putExtra("utm_medium", uri.getQueryParameter("utm_medium"));
                        intentEszJ2B0a.putExtra("isFromDeeplink", true);
                    }
                } else if (p454op.MY3jR.eImdmIyv(str)) {
                    Uri uri2 = Uri.parse(str);
                    if (uri2 != null) {
                        String deeplink = Ec.MY3jR.eszJ2B0a().getDeeplinkDataItem(context, str).getDeeplink();
                        if (!TextUtils.isEmpty(deeplink)) {
                            Ec.MY3jR.eszJ2B0a().handleDeepLink(context, Ec.MY3jR.eszJ2B0a().getPayDeeplink(null, null, null, deeplink, null, null, null, true, true, null, uri2.getQueryParameter("source"), true), null);
                            return JmXmcSi.AAnYcst.eszJ2B0a;
                        }
                    }
                    return new JmXmcSi.MY3jR("QR Code Id is missing in the deeplink");
                }
                intentEszJ2B0a2 = null;
            } else if (TextUtils.isEmpty(str)) {
                intentEszJ2B0a2 = null;
            } else {
                Uri uri3 = Uri.parse(str);
                String queryParameter10 = uri3.getQueryParameter(ScanPayDeeplinkConstants.QP_QR_ID);
                String queryParameter11 = uri3.getQueryParameter("mid");
                String queryParameter12 = uri3.getQueryParameter("vpa");
                if (!TextUtils.isEmpty(queryParameter11) || !TextUtils.isEmpty(queryParameter12) || !TextUtils.isEmpty(queryParameter10)) {
                    new net.one97.paytm.scanner.utils.JQAVH(Ec.MY3jR.eszJ2B0a()).eszJ2B0a("cashier_eas_redirection", "Deeplink", deepLinkData.getMDeepLinkUrl() + " redirected to " + str, CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS, fsCaRAQgJwKsm.gIb, fsCaRAQgJwKsm.gIb);
                    String payDeeplink2 = Ec.MY3jR.eszJ2B0a().getPayDeeplink(null, queryParameter11, queryParameter12, queryParameter10, uri3.getQueryParameter("name"), null, null, true, true, uri3.getQueryParameter("imageurl"), uri3.getQueryParameter("source"), true);
                    zDWsfFRp(context, deepLinkData);
                    Ec.MY3jR.eszJ2B0a().handleDeepLink(context, payDeeplink2, ivfTYNl(context, deepLinkData));
                    return JmXmcSi.AAnYcst.eszJ2B0a;
                }
                try {
                    Uri uri4 = Uri.parse(str.replace(Typography.dollar, Typography.amp));
                    String queryParameter13 = uri4.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2P_NUMBER);
                    if (TextUtils.isEmpty(queryParameter13) || deepLinkData.getMFeatureType() == null || !deepLinkData.getMFeatureType().equalsIgnoreCase("sendmoneymobile")) {
                        str2 = "utm_medium";
                    } else {
                        str2 = "utm_medium";
                        try {
                            if (GTMLoader.pGHyP().mK94T("sendmoney_deeplink", true)) {
                                String queryParameter14 = uri4.getQueryParameter("amount");
                                String queryParameter15 = uri4.getQueryParameter("comment");
                                String queryParameter16 = uri4.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2M_AMOUNT_EDITABLE);
                                String queryParameter17 = uri4.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2M_COMMENT_EDITABLE);
                                if (queryParameter16 == null) {
                                    zIsEmpty = TextUtils.isEmpty(queryParameter14);
                                } else {
                                    zIsEmpty = queryParameter16.equalsIgnoreCase("1") || queryParameter16.equalsIgnoreCase("true");
                                }
                                if (queryParameter17 == null) {
                                    zIsEmpty2 = TextUtils.isEmpty(queryParameter15);
                                } else {
                                    zIsEmpty2 = queryParameter17.equalsIgnoreCase("1") || queryParameter17.equalsIgnoreCase("true");
                                }
                                String payDeeplink3 = Ec.MY3jR.eszJ2B0a().getPayDeeplink(queryParameter13, null, null, null, uri4.getQueryParameter("name"), queryParameter14, queryParameter15, zIsEmpty, zIsEmpty2, uri4.getQueryParameter("imageurl"), uri4.getQueryParameter("source"), false);
                                new net.one97.paytm.scanner.utils.JQAVH(Ec.MY3jR.eszJ2B0a()).eszJ2B0a("eas_redirection", "Deeplink", deepLinkData.getMDeepLinkUrl() + " redirected to " + str, CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS, fsCaRAQgJwKsm.gIb, fsCaRAQgJwKsm.gIb);
                                Ec.MY3jR.eszJ2B0a().handleDeepLink(context, payDeeplink3, null);
                                return JmXmcSi.AAnYcst.eszJ2B0a;
                            }
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
                intentEszJ2B0a = net.one97.paytm.scanner.utils.GU39Hcg.eszJ2B0a.eszJ2B0a(context);
                if (deepLinkData.getMBundle() != null) {
                    intentEszJ2B0a.putExtra("isFromScan", deepLinkData.getMBundle().getBoolean("isFromScan", false));
                }
                String str3 = str2;
                intentEszJ2B0a.putExtra(str3, uri3.getQueryParameter(str3));
                intentEszJ2B0a.putExtra("isFromDeeplink", true);
            }
            intentEszJ2B0a = intentEszJ2B0a2;
        }
        if (intentEszJ2B0a == null) {
            return new JmXmcSi.MY3jR("This deeplink (" + str + ") cannot be handled.");
        }
        if (intentEszJ2B0a.getComponent() != null && !TextUtils.isEmpty(intentEszJ2B0a.getComponent().getClassName()) && intentEszJ2B0a.getComponent().getClassName().equalsIgnoreCase("PaySendActivityV2")) {
            net.one97.paytm.scanner.utils.MY3jR.rjljd6i = true;
        }
        CJRHomePageItem deeplinkDataItem = Ec.MY3jR.eszJ2B0a().getDeeplinkDataItem(context, str);
        intentEszJ2B0a.addFlags(268435456);
        intentEszJ2B0a.putExtra("extra_home_data", deeplinkDataItem);
        context.startActivity(intentEszJ2B0a);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }
}
