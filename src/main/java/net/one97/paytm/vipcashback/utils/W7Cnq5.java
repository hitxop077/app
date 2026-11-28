package net.one97.paytm.vipcashback.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.referral.activity.RefereeTransparentActivity;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.cashbackoffers.ui.OfferListActivity;
import net.one97.paytm.v2.features.offerdetail.ui.CashBackOfferDetailActivity;
import net.one97.paytm.v2.features.offerdetail.ui.CashbackCompaignGameDetail;
import net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity;
import net.one97.paytm.vipcashback.activity.CashbackVoucherDetailsActivity;
import net.one97.paytm.vipcashback.activity.MerchantCashbackOfferDetailActivity;
import net.one97.paytm.vipcashback.pps.activity.V4ScratchCardCarouselActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class W7Cnq5 {
    public static boolean aXYSYCVY(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase("true") || str.equalsIgnoreCase("TRUE");
    }

    public static void eszJ2B0a(Context context, DeepLinkData deepLinkData) {
        String str;
        String string;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String string2;
        String str10;
        String str11;
        String str12;
        String string3;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        boolean z10;
        String str22;
        Context context2;
        String str23;
        String str24;
        Intent intent;
        int iOZ7qYn;
        if (deepLinkData.getPushBundle() == null && deepLinkData.getMDeepLinkUri() == null) {
            return;
        }
        if (deepLinkData.getMDeepLinkUri() != null) {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            String queryParameter = mDeepLinkUri.getQueryParameter("screen");
            String queryParameter2 = mDeepLinkUri.getQueryParameter(p497q7.SFMiYa.CASHBACK_OFFER_ID);
            String queryParameter3 = mDeepLinkUri.getQueryParameter(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID);
            String queryParameter4 = mDeepLinkUri.getQueryParameter(p497q7.SFMiYa.CASHBACK_OFFER_TAG);
            String queryParameter5 = mDeepLinkUri.getQueryParameter("showHomeOnBack");
            str = "showHomeOnBack";
            String queryParameter6 = mDeepLinkUri.getQueryParameter("is_from_category");
            String queryParameter7 = mDeepLinkUri.getQueryParameter("promocode");
            String queryParameter8 = mDeepLinkUri.getQueryParameter("vouchercode");
            String queryParameter9 = mDeepLinkUri.getQueryParameter("siteid");
            String queryParameter10 = mDeepLinkUri.getQueryParameter("stageNumber");
            String queryParameter11 = mDeepLinkUri.getQueryParameter("offerType");
            String queryParameter12 = mDeepLinkUri.getQueryParameter("headerImg");
            String queryParameter13 = mDeepLinkUri.getQueryParameter("activityName");
            String queryParameter14 = mDeepLinkUri.getQueryParameter("source");
            String queryParameter15 = mDeepLinkUri.getQueryParameter("screentype");
            String queryParameter16 = mDeepLinkUri.getQueryParameter("clientId");
            String queryParameter17 = mDeepLinkUri.getQueryParameter("type");
            String queryParameter18 = mDeepLinkUri.getQueryParameter("ids");
            string = mDeepLinkUri.getQueryParameter("referralAtLast");
            String queryParameter19 = mDeepLinkUri.getQueryParameter("offer_type");
            String queryParameter20 = mDeepLinkUri.getQueryParameter("dealIds");
            boolean booleanQueryParameter = mDeepLinkUri.getBooleanQueryParameter("finishOnGoldClick", false);
            str14 = queryParameter4;
            str16 = queryParameter12;
            str18 = queryParameter13;
            str11 = queryParameter9;
            str4 = queryParameter7;
            str5 = queryParameter11;
            str6 = queryParameter2;
            str7 = queryParameter3;
            str15 = queryParameter6;
            str8 = queryParameter10;
            str9 = queryParameter15;
            str17 = queryParameter16;
            string2 = mDeepLinkUri.getQueryParameter("dummyscid");
            str2 = queryParameter;
            str10 = queryParameter5;
            str3 = queryParameter8;
            str12 = queryParameter17;
            string3 = mDeepLinkUri.getQueryParameter("scIds");
            str13 = queryParameter14;
            str19 = queryParameter18;
            str21 = queryParameter20;
            z10 = booleanQueryParameter;
            str20 = queryParameter19;
        } else {
            str = "showHomeOnBack";
            Bundle pushBundle = deepLinkData.getPushBundle();
            String string4 = pushBundle.getString("screen", null);
            String string5 = pushBundle.getString(p497q7.SFMiYa.CASHBACK_OFFER_ID, null);
            String string6 = pushBundle.getString(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID, null);
            String string7 = pushBundle.getString(p497q7.SFMiYa.CASHBACK_OFFER_TAG, null);
            String string8 = pushBundle.getString(str, null);
            String string9 = pushBundle.getString("promocode", null);
            String string10 = pushBundle.getString("vouchercode", null);
            String string11 = pushBundle.getString("siteid", null);
            String string12 = pushBundle.getString("stageNumber", null);
            String string13 = pushBundle.getString("offerType", null);
            String string14 = pushBundle.getString("source");
            String string15 = pushBundle.getString("screentype");
            String string16 = pushBundle.getString("clientId");
            String string17 = pushBundle.getString("type");
            String string18 = pushBundle.getString("ids");
            string = pushBundle.getString("referralAtLast");
            String string19 = pushBundle.getString("offer_type");
            String string20 = pushBundle.getString("dealIds");
            boolean z11 = pushBundle.getBoolean("finishOnGoldClick", false);
            str2 = string4;
            str3 = string10;
            str4 = string9;
            str5 = string13;
            str6 = string5;
            str7 = string6;
            str8 = string12;
            str9 = string15;
            string2 = pushBundle.getString("dummyscid");
            str10 = string8;
            str11 = string11;
            str12 = string17;
            string3 = pushBundle.getString("scIds");
            str13 = string14;
            str14 = string7;
            str15 = "";
            str16 = str15;
            str17 = string16;
            str18 = str16;
            str19 = string18;
            str20 = string19;
            str21 = string20;
            z10 = z11;
        }
        String str25 = string;
        if (TextUtils.isEmpty(str10)) {
            str22 = str10;
        } else {
            str22 = str10;
            str22.equalsIgnoreCase(SDKConstants.FALSE);
        }
        String str26 = str22;
        boolean z12 = !TextUtils.isEmpty(str15) && str15.equalsIgnoreCase("true");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String str27 = str2;
        String str28 = str20;
        if (str27.equalsIgnoreCase("homescreen") || str27.equalsIgnoreCase("homescreenMerchant")) {
            context2 = context;
            str23 = "show_home_on_back";
            str24 = "homescreen";
            intent = new Intent(context2, (Class<?>) AJRVIPCashBackActivity.class);
            intent.putExtra("screen", str27);
            intent.putExtra(str23, false);
            if (str14 != null) {
                intent = new Intent(context2, (Class<?>) OfferListActivity.class);
                intent.putExtra(p497q7.SFMiYa.CASHBACK_OFFER_TAG, str14);
                intent.putExtra("offer_type_card", Zp.RFQ3AA8.AAnYcst.eszJ2B0a.ivfTYNl());
            } else if (str27.equalsIgnoreCase("homescreenMerchant") && !TextUtils.isEmpty(str9) && str9.equalsIgnoreCase("voucher")) {
                intent.putExtra("KEY_FRAGMENT", 1);
            }
        } else if (str27.equalsIgnoreCase(p497q7.SFMiYa.CASHBACK_SCREEN_MY_OFFERS)) {
            context2 = context;
            intent = new Intent(context2, (Class<?>) AJRVIPCashBackActivity.class);
            intent.putExtra("screen", "homescreen");
            intent.putExtra("KEY_FRAGMENT", 1);
            intent.putExtra("show_home_on_back", true);
            str23 = "show_home_on_back";
            str24 = "homescreen";
        } else {
            context2 = context;
            if (str27.equalsIgnoreCase("myvouchers")) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(context2, Tp.N1vNRFSd.eszJ2B0a.oG3PNj());
                return;
            }
            if (str27.equalsIgnoreCase(p497q7.SFMiYa.CASHBACK_SCREEN_HISTORY) || str27.equalsIgnoreCase(p497q7.SFMiYa.CASHBACK_SCREEN_CONFIRMATION) || str27.equalsIgnoreCase(p497q7.SFMiYa.CASHBACK_SCREEN_COMPLETION) || str27.equalsIgnoreCase("supercampaigndetails")) {
                str23 = "show_home_on_back";
                String str29 = str;
                str24 = "homescreen";
                String str30 = str6;
                String str31 = str7;
                intent = new Intent(context2, (Class<?>) CashbackCompaignGameDetail.class);
                if (!TextUtils.isEmpty(str30)) {
                    intent.putExtra(p497q7.SFMiYa.CASHBACK_OFFER_ID, str30);
                }
                if (!TextUtils.isEmpty(str31)) {
                    intent.putExtra(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID, str31);
                }
                intent.putExtra(str29, false);
            } else if (str27.equalsIgnoreCase("topoffer") || str27.equalsIgnoreCase(p497q7.SFMiYa.CASHBACK_SCREEN_CAMPAIGN_DETAILS)) {
                str23 = "show_home_on_back";
                String str32 = str;
                String str33 = str18;
                str24 = "homescreen";
                String str34 = str7;
                intent = new Intent(context2, (Class<?>) CashBackOfferDetailActivity.class);
                if (!TextUtils.isEmpty(str34)) {
                    intent.putExtra(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID, str34);
                }
                intent.putExtra(str32, false);
                if (!TextUtils.isEmpty(str33)) {
                    intent.putExtra("activityName", str33);
                }
            } else {
                if (!str27.equalsIgnoreCase("voucherdetails")) {
                    String str35 = str11;
                    if (str27.equalsIgnoreCase("merchantCampaignDetail") || str27.equalsIgnoreCase("myOfferDetailMerchant")) {
                        str23 = "show_home_on_back";
                        str24 = "homescreen";
                        intent = new Intent(context2, (Class<?>) MerchantCashbackOfferDetailActivity.class);
                        intent.putExtra(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID, str7);
                        intent.putExtra(p497q7.SFMiYa.CASHBACK_OFFER_ID, str6);
                        intent.putExtra(str, false);
                        intent.putExtra("stageNumber", str8);
                    } else {
                        if (str27.equalsIgnoreCase("categoryNewOffers")) {
                            Intent intent2 = new Intent(context2, (Class<?>) OfferListActivity.class);
                            if (str14 != null) {
                                intent2.putExtra(p497q7.SFMiYa.CASHBACK_OFFER_TAG, str14);
                                intent2.putExtra("is_from_category", z12);
                                intent2.putExtra("header_image_url", str16);
                                if (str13 != null && str13.equalsIgnoreCase("cashbackLanding")) {
                                    intent2.putExtra("activityName", "net.one97.paytm.vipcashback.activity.AJRVIPCashBackActivity");
                                } else if (!TextUtils.isEmpty(str18)) {
                                    intent2.putExtra("activityName", str18);
                                }
                            }
                            intent = intent2;
                        } else if (str27.equalsIgnoreCase("myvoucherdetails")) {
                            intent = new Intent(context2, (Class<?>) CashbackVoucherDetailsActivity.class);
                            if (!TextUtils.isEmpty(str4)) {
                                intent.putExtra("promocode", str4);
                                intent.putExtra("siteid", str35);
                                intent.putExtra("client", str17);
                                intent.putExtra("redemptionType", str12);
                            }
                        } else if (str27.equalsIgnoreCase("myactiveoffers")) {
                            intent = new Intent(context2, (Class<?>) RefereeTransparentActivity.class);
                            intent.putExtra("is_active_offer_bottom_sheet", true);
                            intent.putExtra("referralAtLast", CommonUtility.eszJ2B0a.zlPyDfl(str25));
                            intent.putExtra("offer_type", str28);
                        } else if (str27.equalsIgnoreCase("cashbacksummary") && !str5.isEmpty()) {
                            intent = new Intent(context2, (Class<?>) OfferListActivity.class);
                            String str36 = str5;
                            if (str36.equals("cashback")) {
                                iOZ7qYn = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E();
                            } else {
                                iOZ7qYn = str36.equals("points") ? Zp.RFQ3AA8.AAnYcst.eszJ2B0a.oZ7qYn() : 0;
                            }
                            intent.putExtra("offer_type_card", iOZ7qYn);
                        } else if (str27.equalsIgnoreCase("appOpen")) {
                            intent = new Intent(context2, (Class<?>) AJRVIPCashBackActivity.class);
                            intent.putExtra("showScratchCardOnAppOPen", true);
                        } else if (!str27.equalsIgnoreCase("allscratchcards") || Tp.N1vNRFSd.eszJ2B0a.yiLiUsMh()) {
                            str23 = "show_home_on_back";
                            String str37 = str19;
                            String str38 = str21;
                            if (str27.equalsIgnoreCase("accessibilityfeatures")) {
                                intent = new Intent(context2, (Class<?>) AJRVIPCashBackActivity.class);
                                str24 = "homescreen";
                                intent.putExtra("screen", str24);
                                intent.putExtra("show_accessibility_features", true);
                                intent.putExtra(str23, false);
                            } else {
                                str24 = "homescreen";
                                if (str27.equalsIgnoreCase("ppsscratchcards") || (Tp.N1vNRFSd.eszJ2B0a.yiLiUsMh() && str27.equalsIgnoreCase("allscratchcards"))) {
                                    intent = new Intent(context2, (Class<?>) V4ScratchCardCarouselActivity.class);
                                    intent.putExtra("is_pps_flow", false);
                                    intent.putExtra("ids", str37);
                                    if (!TextUtils.isEmpty(str38)) {
                                        intent.putExtra("dealIds", str38);
                                    }
                                    intent.putExtra("finishOnGoldClick", z10);
                                    intent.putExtra("dummyscid", string2);
                                    intent.putExtra("scIds", string3);
                                    intent.putExtra(str23, aXYSYCVY(str26));
                                } else {
                                    intent = null;
                                }
                            }
                        } else {
                            intent = new Intent(context2, (Class<?>) AJRVIPCashBackActivity.class);
                            if (!TextUtils.isEmpty(str21)) {
                                intent.putExtra("dealIds", str21);
                            }
                            intent.putExtra("ids", str19);
                            intent.putExtra("screen", "allscratchcards");
                            str23 = "show_home_on_back";
                            intent.putExtra(str23, false);
                        }
                        str23 = "show_home_on_back";
                    }
                } else {
                    if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str11)) {
                        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(context2, Tp.N1vNRFSd.eszJ2B0a.oG3PNj());
                        return;
                    }
                    intent = new Intent(context2, (Class<?>) CashbackVoucherDetailsActivity.class);
                    intent.putExtra("promocode", str3);
                    intent.putExtra("siteid", str11);
                    intent.putExtra("client", str17);
                    intent.putExtra("redemptionType", str12);
                    str23 = "show_home_on_back";
                }
                str24 = "homescreen";
            }
        }
        if (intent != null) {
            if (deepLinkData.getPushBundle() != null) {
                intent.addFlags(67108864);
                intent.addFlags(268435456);
            }
            context2.startActivity(intent);
            return;
        }
        Intent intent3 = new Intent(context2, (Class<?>) AJRVIPCashBackActivity.class);
        intent3.putExtra("screen", str24);
        intent3.putExtra("KEY_FRAGMENT", 0);
        intent3.putExtra(str23, true);
        if (!(context2 instanceof Activity)) {
            intent3.addFlags(268435456);
        }
        context2.startActivity(intent3);
    }
}
