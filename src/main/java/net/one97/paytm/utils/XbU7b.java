package net.one97.paytm.utils;

import android.content.Context;
import android.text.TextUtils;
import java.net.URL;
import java.util.HashMap;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.dynamic.module.mall.communicator.util.DeepLinkBeanFactory;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class XbU7b {
    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    public static String aXYSYCVY(boolean z10, String str, String str2, String str3) {
        String str4;
        if (!z10) {
            str4 = str.contains("?") ? "&" : "?";
        }
        return str.concat(str4).concat(str2).concat(p497q7.SFMiYa.EQUAL_TO).concat(str3);
    }

    public static String bsO5Vo(String str, String str2) {
        return "paytmmall://product?url=" + str2.replace("paytmmall.com/", "catalog.paytm.com/");
    }

    public static String c1pvtY() {
        return "paytmmp://cash_wallet?featuretype=money_transfer_bankaccount";
    }

    public static String dUI84(String str, String[] strArr, String str2) {
        if (strArr == null) {
            return "";
        }
        return eszJ2B0a(eszJ2B0a("paytmmp://" + str2, "isAppLink", "true"), "url", str);
    }

    public static String eImdmIyv(String str) {
        return ("paytmmall://mpordersummary?url=" + GTMLoader.pGHyP().yRR2N()) + str.substring(str.lastIndexOf("/") + 1);
    }

    public static String eLbhX59K(String str) {
        return p497q7.SFMiYa.BASE_URL_DEEPLINK_TRAVEL + str;
    }

    public static String eTQUrp() {
        return "paytmmp://nearby";
    }

    public static String eszJ2B0a(String str, String str2, String str3) {
        return str.concat(str.contains("?") ? "&" : "?").concat(str2).concat(p497q7.SFMiYa.EQUAL_TO).concat(str3);
    }

    public static void fk0tr(String str, Context context) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strReplace = str.replace(p497q7.SFMiYa.BASE_URL, "").replace("/", Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
            HashMap map = new HashMap();
            map.put("event_category", SDKConstants.KEY_APPLINK);
            map.put("event_action", "applink_open");
            map.put("event_label", strReplace);
            map.put("user_id", p497q7.LNd998w.gOqrBax(context));
            map.put("screenName", strReplace);
            map.put("vertical_name", strReplace);
            net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, context);
        } catch (Exception unused) {
        }
    }

    public static String gA0EO() {
        String strOZ7qYn = GTMLoader.pGHyP().oZ7qYn();
        return TextUtils.isEmpty(strOZ7qYn) ? "storefront.paytm.com" : strOZ7qYn;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
    public static CJRHomePageItem ivfTYNl(Context context, String str) {
        String strWtGiK9b;
        if (!str.startsWith("https")) {
            strWtGiK9b = str;
        } else if (str.contains("paytmmall.com")) {
            String strReplace = str.replace("https://paytmmall.com/", p497q7.SFMiYa.DEEPLINK_SCHEMA_PAYTM_MALL);
            if (strReplace.contains("-pdp") || strReplace.contains("nps-feedback")) {
                strWtGiK9b = bsO5Vo(strReplace, str);
            } else if (strReplace.contains("glpid") || strReplace.contains(DeepLinkBeanFactory.GRID_BCLPID_URL_TYPE_IDENTIFIER) || strReplace.contains(DeepLinkBeanFactory.SEARCH_LLPID_URL_TYPE_IDENTIFIER) || strReplace.contains("llpid") || strReplace.contains(DeepLinkBeanFactory.HOMEPAGE_SLPID_URL_TYPE_IDENTIFIER)) {
                strWtGiK9b = rtsRj(strReplace, str, context);
            } else if (strReplace.contains(DeepLinkBeanFactory.HOMEPAGE_CLPID_URL_TYPE_IDENTIFIER)) {
                strWtGiK9b = n84TFkA9(strReplace, str);
            } else if (strReplace.contains("/shop/p/")) {
                strWtGiK9b = sMxPLer(strReplace, str);
            } else if (strReplace.contains("/shop/g/")) {
                strWtGiK9b = jAM6dcNA(strReplace, str);
            } else if (strReplace.contains("/shop/h/")) {
                strWtGiK9b = oyaOvpOs(strReplace, str);
            } else {
                strWtGiK9b = strReplace.contains("/shop/summary/") ? eImdmIyv(strReplace) : q1ORKN(strReplace, str);
            }
        } else if (str.contains("paytminsurance.co.in")) {
            if (str.equals("https://paytminsurance.co.in/")) {
                strWtGiK9b = mTWLV();
            } else if (str.equals("https://paytminsurance.co.in/myinsurance")) {
                strWtGiK9b = "paytmmp://myins";
            } else {
                strWtGiK9b = str;
            }
        } else if (str.contains("bharatbillpay.com")) {
            strWtGiK9b = yxejkub(str.replace("https://bharatbillpay.com/", "paytmmp://"), str);
        } else {
            String str2 = str.contains("tickets.paytm.com") ? "https://tickets.paytm.com/" : p497q7.SFMiYa.BASE_URL;
            String strReplace2 = str.replace(str2, "paytmmp://");
            if (str2.equals(str)) {
                strWtGiK9b = strReplace2;
            } else if (strReplace2.contains("/h/gift-cards")) {
                strWtGiK9b = uTIfLNK0(strReplace2, str);
            } else if (strReplace2.contains("/h/deals")) {
                strWtGiK9b = oZ7qYn();
            } else if (strReplace2.contains(DeepLinkBeanFactory.PRODUCT_URL_TYPE_IDENTIFIER)) {
                strWtGiK9b = uYRSwDm(strReplace2, str);
            } else if (strReplace2.contains(DeepLinkBeanFactory.HOMEPAGE_URL_TYPE_IDENTIFIER)) {
                strWtGiK9b = zPJpxWz(strReplace2, str);
            } else if (strReplace2.contains(DeepLinkBeanFactory.GRID_URL_TYPE_IDENTIFIER)) {
                strWtGiK9b = rjljd6i(strReplace2, str);
            } else if (strReplace2.contains(Ac.RFQ3AA8.GTM_KEY_SCREEN_LOGIN)) {
                strWtGiK9b = rJCQt16(strReplace2);
            } else if (strReplace2.contains("/myorders") && !str.contains("/movies")) {
                strWtGiK9b = mK94T(strReplace2);
            } else if (strReplace2.contains("/nearby")) {
                strWtGiK9b = eTQUrp();
            } else if (strReplace2.contains("/passbook")) {
                strWtGiK9b = nyeBEo();
            } else if (strReplace2.contains(Ac.RFQ3AA8.MONEY_TRANSFER_HOME_SCREEN_NAME)) {
                strWtGiK9b = c1pvtY();
            } else {
                strWtGiK9b = strReplace2.contains("/instore-payments") ? wtGiK9b() : qLLw0g(strReplace2, str);
            }
            if (!TextUtils.isEmpty(str)) {
                fk0tr(str, context);
            }
        }
        p594te.MY3jR.z3luKc(context, PGzD6265.z3luKc(str));
        CJRHomePageItem cJRHomePageItemEszJ2B0a = Q5YIo.eszJ2B0a(context, strWtGiK9b.replace(ku.XbU7b.ANY_NON_NULL_MARKER, "%2B"));
        if (cJRHomePageItemEszJ2B0a != null) {
            cJRHomePageItemEszJ2B0a.originalUrl = str;
        }
        return cJRHomePageItemEszJ2B0a;
    }

    public static String jAM6dcNA(String str, String str2) {
        return "paytmmall://grid?url=" + str2.replace("paytmmall.com/shop", jdF33N() + "/v1");
    }

    public static String jdF33N() {
        String strDUI84 = GTMLoader.pGHyP().dUI84();
        return TextUtils.isEmpty(strDUI84) ? "middleware.paytmmall.com" : strDUI84;
    }

    public static String mK94T(String str) {
        return "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiIiLCJwYXRoIjoiL2g1bXlvcmRlcnN2dWUvdjEvaW5kZXguaHRtbCMvIiwic3BhcmFtcyI6eyJwdWxsUmVmcmVzaCI6ZmFsc2UsImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX19&url=https://webappsstatic.paytm.com";
    }

    public static String mTWLV() {
        return p480pl.MY3jR.mTWLV() ? "paytmmp://sflanding?url=https://storefront.paytm.com/v2/h/dummy-insurance-home&title=Insurance&backbtn=true" : "paytmmp://sflanding?url=https://storefront.paytm.com/v2/h/insurance-home&title=Insurance&backbtn=true";
    }

    public static String n84TFkA9(String str, String str2) {
        return "paytmmall://homepage?url=" + str2.replace("paytmmall.com/", gA0EO() + "/");
    }

    public static String nyeBEo() {
        return "paytmmp://cash_wallet?featuretype=cash_ledger";
    }

    public static String oZ7qYn() {
        return "paytmmp://deals";
    }

    public static String osx7Pl0E(String str, String str2, String str3, String str4) {
        String str5 = "events";
        byte b10 = 3;
        String[] strArrSplit = str2.split("/");
        boolean z10 = false;
        String str6 = strArrSplit[0];
        String str7 = strArrSplit.length > 1 ? strArrSplit[1] : null;
        String str8 = strArrSplit.length > 2 ? strArrSplit[2] : null;
        String str9 = strArrSplit.length > 3 ? strArrSplit[3] : null;
        str6.getClass();
        switch (str6.hashCode()) {
            case -2028349116:
                b10 = !str6.equals("challan-bill-payment") ? (byte) -1 : (byte) 0;
                break;
            case -2011152049:
                b10 = !str6.equals("apartments-electricity-recharge") ? (byte) -1 : (byte) 1;
                break;
            case -1968982256:
                b10 = !str6.equals("metro-card-recharge") ? (byte) -1 : (byte) 2;
                break;
            case -1961950516:
                if (!str6.equals("toll-tag-recharge")) {
                    b10 = -1;
                }
                break;
            case -1764389124:
                b10 = !str6.equals("dth-recharge") ? (byte) -1 : (byte) 4;
                break;
            case -1499089892:
                b10 = !str6.equals("electricity-bill-payment") ? (byte) -1 : (byte) 5;
                break;
            case -1370373854:
                b10 = !str6.equals("financial-services") ? (byte) -1 : (byte) 6;
                break;
            case -1291329255:
                b10 = !str6.equals("events") ? (byte) -1 : (byte) 7;
                break;
            case -1281671806:
                b10 = !str6.equals("fastag") ? (byte) -1 : (byte) 8;
                break;
            case -1211468481:
                b10 = !str6.equals("hotels") ? (byte) -1 : (byte) 9;
                break;
            case -1136202100:
                b10 = !str6.equals("google-play-gift-card-recharge") ? (byte) -1 : (byte) 10;
                break;
            case -1111774296:
                b10 = !str6.equals("municipal-payments") ? (byte) -1 : (byte) 11;
                break;
            case -1092399203:
                b10 = !str6.equals("insurance-premium-payment") ? (byte) -1 : (byte) 12;
                break;
            case -1068259517:
                b10 = !str6.equals("movies") ? (byte) -1 : (byte) 13;
                break;
            case -971152375:
                b10 = !str6.equals("credit-card-bill-payment") ? (byte) -1 : (byte) 14;
                break;
            case -966573022:
                b10 = !str6.equals("train-tickets") ? (byte) -1 : (byte) 15;
                break;
            case -865710229:
                b10 = !str6.equals(p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS) ? (byte) -1 : (byte) 16;
                break;
            case -822288586:
                b10 = !str6.equals("water-bill-payment") ? (byte) -1 : (byte) 17;
                break;
            case -806191449:
                b10 = !str6.equals("recharge") ? (byte) -1 : (byte) 18;
                break;
            case -771814909:
                b10 = !str6.equals("flights") ? (byte) -1 : (byte) 19;
                break;
            case -669291125:
                b10 = !str6.equals("mobile-bill-payment") ? (byte) -1 : (byte) 20;
                break;
            case -658382951:
                b10 = !str6.equals("loans-credit-cards") ? (byte) -1 : (byte) 21;
                break;
            case -455638860:
                b10 = !str6.equals("gas-bill-payment") ? (byte) -1 : (byte) 22;
                break;
            case -448954509:
                b10 = !str6.equals("datacard-bill-payment") ? (byte) -1 : (byte) 23;
                break;
            case -290756696:
                b10 = !str6.equals(p497q7.SFMiYa.URL_TYPE_EDUCATION) ? (byte) -1 : (byte) 24;
                break;
            case 97920:
                b10 = !str6.equals("bus") ? (byte) -1 : (byte) 25;
                break;
            case 3046161:
                b10 = !str6.equals("care") ? (byte) -1 : (byte) 26;
                break;
            case 3235931:
                b10 = !str6.equals("imax") ? (byte) -1 : (byte) 27;
                break;
            case 55438788:
                b10 = !str6.equals("international-flights") ? (byte) -1 : (byte) 28;
                break;
            case 143805786:
                b10 = !str6.equals("datacard-recharge") ? (byte) -1 : (byte) 29;
                break;
            case 295629974:
                b10 = !str6.equals("broadband-bill-payment") ? (byte) -1 : (byte) 30;
                break;
            case 539402111:
                b10 = !str6.equals("cabletv") ? (byte) -1 : (byte) 31;
                break;
            case 582247662:
                b10 = !str6.equals("landline-bill-payment") ? (byte) -1 : (byte) 32;
                break;
            case 666179667:
                b10 = !str6.equals("buy-insurance") ? (byte) -1 : (byte) 33;
                break;
            case 757836652:
                b10 = !str6.equals("postpaid") ? (byte) -1 : (byte) 34;
                break;
            case 813644701:
                b10 = !str6.equals("loan-emi-payment") ? (byte) -1 : (byte) 35;
                break;
            case 820276314:
                b10 = !str6.equals("paytmwallet") ? (byte) -1 : (byte) 36;
                break;
            case 865392794:
                b10 = !str6.equals("bus-tickets") ? (byte) -1 : (byte) 37;
                break;
            case 1112842872:
                b10 = !str6.equals("digitalgold") ? (byte) -1 : (byte) 38;
                break;
            case 1115243790:
                b10 = !str6.equals(Ac.RFQ3AA8.GTM_DEVOTION_EVENT_CATEGORY) ? (byte) -1 : (byte) 39;
                break;
            case 1434631203:
                b10 = !str6.equals("settings") ? (byte) -1 : (byte) 40;
                break;
            case 1480941877:
                b10 = !str6.equals("cabletv-recharge") ? (byte) -1 : (byte) 41;
                break;
            case 2050694846:
                b10 = !str6.equals("credit-score") ? (byte) -1 : (byte) 42;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_CHALLAN_BILL_PAYMENT;
                break;
            case 1:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_ELECTRICITY_APARTMENTS;
                break;
            case 2:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_METRO_CARD_COPY;
                break;
            case 3:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_TOLL_TAG_RECHARGE;
                break;
            case 4:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_DTH;
                break;
            case 5:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_ELECTRICITY_BILL_PAYMENT;
                break;
            case 6:
            case 12:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_FINANCIAL_SERVICES_COPY;
                break;
            case 7:
                break;
            case 8:
                str5 = p497q7.SFMiYa.URL_TYPE_FASTAG;
                break;
            case 9:
                str5 = p497q7.SFMiYa.URL_TYPE_HOTELS;
                break;
            case 10:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_GOOGLE_GIFT_CARD;
                break;
            case 11:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_MUNICIPAL_PAYMENTS;
                break;
            case 13:
                str5 = p497q7.SFMiYa.URL_TYPE_MOVIETICKET;
                break;
            case 14:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_CREDIT_CARD_BILL_PAYMENT_COPY;
                break;
            case 15:
            case 16:
                return dUI84(str3, strArrSplit, p497q7.SFMiYa.URL_TYPE_TRAIN);
            case 17:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_WATER_COPY;
                break;
            case 18:
                str5 = "mobile_prepaid";
                break;
            case 19:
            case 28:
                return dUI84(str3, strArrSplit, p497q7.SFMiYa.URL_TYPE_FLIGHTTICKET);
            case 20:
                str5 = "mobile-postpaid";
                break;
            case 21:
                str5 = "personal-loan";
                if (!"personal-loan".equals(str7) || !str2.matches("[a-zA-Z0-9/_-]+")) {
                    return eLbhX59K(str3);
                }
                break;
            case 22:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_GAS_COPY;
                break;
            case 23:
            case 29:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_DATACARD;
                break;
            case 24:
                str5 = "utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/46007";
                break;
            case 25:
            case 37:
                return dUI84(str3, strArrSplit, p497q7.SFMiYa.URL_TYPE_BUSTICKET);
            case 26:
                str5 = p497q7.SFMiYa.URL_TYPE_CONTACT_US;
                break;
            case 27:
                str5 = p497q7.SFMiYa.URL_TYPE_IMAXPAGE;
                break;
            case 30:
            case 32:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_LANDLINE_BILL_PAYMENT_COPY;
                break;
            case 31:
            case 41:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_CABLE_TV;
                break;
            case 33:
                str5 = "insurance_buy";
                break;
            case 34:
                str5 = "paytm-postpaid";
                break;
            case 35:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_LOAN_EMI_PAYMENT;
                break;
            case 36:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_PAYTM_WALLET_COPY;
                break;
            case 38:
                str5 = p497q7.SFMiYa.URL_TYPE_GOLD;
                break;
            case 39:
                str5 = p497q7.SFMiYa.APP_LINK_URL_TYPE_UTILITY_DEVOTION;
                break;
            case 40:
                str5 = "myprofile";
                break;
            case 42:
                str5 = "fs-cir";
                break;
            default:
                return eLbhX59K(str3);
        }
        if (!TextUtils.isEmpty(str5) && str5.contains("?")) {
            z10 = true;
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "";
        }
        String strReplaceFirst = str.replace(str4, "").replaceFirst(str2, str5);
        String strAXYSYCVY = aXYSYCVY(z10, str4, "isAppLink", "1");
        if (!TextUtils.isEmpty(str7)) {
            strAXYSYCVY = aXYSYCVY(z10, strAXYSYCVY, p497q7.SFMiYa.APP_LINK_LEVEL_1_KEY, str7);
        }
        if (!TextUtils.isEmpty(str8)) {
            strAXYSYCVY = aXYSYCVY(z10, strAXYSYCVY, p497q7.SFMiYa.APP_LINK_LEVEL_2_KEY, str8);
        }
        if (!TextUtils.isEmpty(str9)) {
            strAXYSYCVY = aXYSYCVY(z10, strAXYSYCVY, p497q7.SFMiYa.APP_LINK_LEVEL_3_KEY, str9);
        }
        String str10 = strReplaceFirst + strAXYSYCVY;
        return !TextUtils.isEmpty(str10) ? str10 : eLbhX59K(str3);
    }

    public static String oyaOvpOs(String str, String str2) {
        return "paytmmall://homepage?url=" + str2.replace("paytmmall.com/shop", gA0EO() + "/v1");
    }

    public static String q1ORKN(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase("https://paytmmall.com/")) {
            return p497q7.SFMiYa.DEEPLINK_SCHEMA_PAYTM_MALL;
        }
        if (str.contains("care/ticket")) {
            return str.replace("care/ticket", p497q7.SFMiYa.URL_TYPE_CONTACT_US);
        }
        if (str.contains("care")) {
            return str.replace("care", p497q7.SFMiYa.URL_TYPE_CONTACT_US);
        }
        if (str.contains("settings")) {
            return str.replace("settings", "myprofile");
        }
        if (str.contains("myorders")) {
            return str.replace("myorders", "my_orders");
        }
        String strBsO5Vo = bsO5Vo(str, str2);
        try {
            URL url = new URL(str2);
            String host = url.getHost();
            String path = url.getPath();
            return ("paytmmall.com".equalsIgnoreCase(host) && (TextUtils.isEmpty(path) || "/".equalsIgnoreCase(path))) ? "paytmmp://mall" : strBsO5Vo;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static String qLLw0g(String str, String str2) {
        String strSubstring;
        if (!str.startsWith("paytmmp://")) {
            return str;
        }
        String strSubstring2 = str.substring(10);
        if (strSubstring2.contains("?")) {
            int iIndexOf = strSubstring2.indexOf("?");
            strSubstring = strSubstring2.substring(iIndexOf, strSubstring2.length());
            strSubstring2 = strSubstring2.substring(0, iIndexOf);
        } else {
            strSubstring = null;
        }
        return !TextUtils.isEmpty(strSubstring2) ? osx7Pl0E(str, strSubstring2, str2, strSubstring) : str;
    }

    public static String rJCQt16(String str) {
        return str + "?screen=loginMobile";
    }

    public static String rjljd6i(String str, String str2) {
        return "paytmmp://grid?url=" + str2.replace("paytm.com/shop/g", jdF33N() + "/v1/g");
    }

    public static String rtsRj(String str, String str2, Context context) {
        String strReplace;
        if (str2.contains(DeepLinkBeanFactory.SEARCH_LLPID_URL_TYPE_IDENTIFIER)) {
            strReplace = str2.replace("https://paytmmall.com/shop/search", GTMLoader.pGHyP().n40GqHTQ()).replace("?q=", "?userQuery=");
        } else {
            strReplace = str2.replace("paytmmall.com/", jdF33N() + "/");
        }
        return "paytmmall://grid?url=" + strReplace;
    }

    public static String sMxPLer(String str, String str2) {
        return "paytmmall://product?url=" + str2.replace("paytmmall.com/shop", "catalog.paytm.com/v1");
    }

    public static String uTIfLNK0(String str, String str2) {
        return "paytmmp://giftcards";
    }

    public static String uYRSwDm(String str, String str2) {
        return "paytmmp://product?url=" + str2.replace("paytm.com/shop/p", "catalog.paytm.com/v1/p");
    }

    public static String wtGiK9b() {
        return "paytmmp://homepage_primary";
    }

    public static String yxejkub(String str, String str2) {
        int iIndexOf;
        String strSubstring = str.substring(10);
        String strSubstring2 = (!strSubstring.contains("?") || (iIndexOf = strSubstring.indexOf("?") + 1) >= strSubstring.length()) ? null : strSubstring.substring(iIndexOf);
        if (TextUtils.isEmpty(strSubstring)) {
            return str;
        }
        return ("paytmmp://utility?url=https://catalog.paytm.com/v1/mobile/getproductlist/26?isBBPSPaylink=1") + "&" + strSubstring2;
    }

    public static String zDWsfFRp(Context context, String str) {
        if (!str.startsWith("https")) {
            return str;
        }
        if (!str.contains("paytmmall.com")) {
            String strReplace = str.replace(p497q7.SFMiYa.BASE_URL, "paytmmp://");
            if (!p497q7.SFMiYa.BASE_URL.equals(str)) {
                if (strReplace.contains("/h/gift-cards")) {
                    strReplace = uTIfLNK0(strReplace, str);
                } else if (strReplace.contains("/h/deals")) {
                    strReplace = oZ7qYn();
                } else if (strReplace.contains(DeepLinkBeanFactory.PRODUCT_URL_TYPE_IDENTIFIER)) {
                    strReplace = uYRSwDm(strReplace, str);
                } else if (strReplace.contains(DeepLinkBeanFactory.HOMEPAGE_URL_TYPE_IDENTIFIER)) {
                    strReplace = zPJpxWz(strReplace, str);
                } else {
                    strReplace = strReplace.contains(DeepLinkBeanFactory.GRID_URL_TYPE_IDENTIFIER) ? rjljd6i(strReplace, str) : qLLw0g(strReplace, str);
                }
            }
            if (!TextUtils.isEmpty(str)) {
                fk0tr(str, context);
            }
            return strReplace;
        }
        String strReplace2 = str.replace("https://paytmmall.com/", p497q7.SFMiYa.DEEPLINK_SCHEMA_PAYTM_MALL);
        if (strReplace2.contains("-pdp")) {
            return bsO5Vo(strReplace2, str);
        }
        if (strReplace2.contains("glpid") || strReplace2.contains(DeepLinkBeanFactory.GRID_BCLPID_URL_TYPE_IDENTIFIER) || strReplace2.contains(DeepLinkBeanFactory.SEARCH_LLPID_URL_TYPE_IDENTIFIER) || strReplace2.contains("llpid") || strReplace2.contains(DeepLinkBeanFactory.HOMEPAGE_SLPID_URL_TYPE_IDENTIFIER)) {
            return rtsRj(strReplace2, str, context);
        }
        if (strReplace2.contains(DeepLinkBeanFactory.HOMEPAGE_CLPID_URL_TYPE_IDENTIFIER)) {
            return n84TFkA9(strReplace2, str);
        }
        if (strReplace2.contains("/shop/p/")) {
            return sMxPLer(strReplace2, str);
        }
        if (strReplace2.contains("/shop/g/")) {
            return jAM6dcNA(strReplace2, str);
        }
        if (strReplace2.contains("/shop/h/")) {
            return oyaOvpOs(strReplace2, str);
        }
        return strReplace2.contains("/shop/summary/") ? eImdmIyv(strReplace2) : q1ORKN(strReplace2, str);
    }

    public static String zPJpxWz(String str, String str2) {
        return "paytmmp://homepage?url=" + str2.replace("paytm.com/shop/h", gA0EO() + "/v2/h");
    }
}
