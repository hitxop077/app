package net.one97.paytm.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.text.Typography;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRUrlUtmData;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Q5YIo {
    public static CJRHomePageItem eszJ2B0a(Context context, String str) {
        String str2;
        String str3;
        String str4;
        String[] strArrSplit;
        Set<String> queryParameterNames;
        String str5;
        if (str == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str.replace(Typography.dollar, Typography.amp));
            if (uri == null) {
                return null;
            }
            String queryParameter = uri.getQueryParameter("from");
            if (!TextUtils.isEmpty(queryParameter) && queryParameter.equalsIgnoreCase(Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_EVENT)) {
                String host = uri.getHost();
                HashMap map = new HashMap();
                map.put("user_id", p497q7.LNd998w.gOqrBax(context) != null ? p497q7.LNd998w.gOqrBax(context) : "");
                map.put("event_category", Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_EVENT);
                map.put("event_action", Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_CLICKED_ACTION);
                map.put("event_label", host);
                net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_EVENT, map, context);
            }
            String queryParameter2 = uri.getQueryParameter("url");
            String host2 = uri.getHost();
            List listMnnFu = GTMLoader.pGHyP().mnnFu();
            if ((!TextUtils.isEmpty(host2) && !"external".equalsIgnoreCase(host2) && !TextUtils.isEmpty(queryParameter2) && !p497q7.Lx1jI.e6rmnLZn(listMnnFu, queryParameter2, context)) || TextUtils.isEmpty(host2)) {
                return null;
            }
            if (host2.equalsIgnoreCase("homepage_secondary") || host2.equalsIgnoreCase("homepage")) {
                host2 = "homepage_secondary";
            }
            CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
            if (!TextUtils.isEmpty(queryParameter2)) {
                cJRHomePageItem.setUrl(queryParameter2);
            }
            cJRHomePageItem.setDeeplink(str);
            cJRHomePageItem.setUrlType(host2);
            if (str.contains("isAppLink=true")) {
                cJRHomePageItem.setAppLink(true);
            } else {
                cJRHomePageItem.setAppLink(false);
            }
            if (uri.toString().contains("utm")) {
                try {
                    CJRUrlUtmData cJRUrlUtmData = new CJRUrlUtmData();
                    if (uri.getQueryParameter("utm_source") != null) {
                        cJRUrlUtmData.addToUtmSource(uri.getQueryParameter("utm_source"));
                    }
                    if (uri.getQueryParameter("utm_medium") != null) {
                        cJRUrlUtmData.setUtmMedium(uri.getQueryParameter("utm_medium"));
                    }
                    if (uri.getQueryParameter("utm_term") != null) {
                        cJRUrlUtmData.setUtmTerm(uri.getQueryParameter("utm_term"));
                    }
                    if (uri.getQueryParameter("utm_content") != null) {
                        cJRUrlUtmData.setUtmContent(uri.getQueryParameter("utm_content"));
                    }
                    if (uri.getQueryParameter("utm_campaign") != null) {
                        cJRUrlUtmData.setUtmCampaign(uri.getQueryParameter("utm_campaign"));
                    }
                    cJRUrlUtmData.setFromPush(true);
                    CJRJarvisApplication.getAppContext().setUtmData(cJRUrlUtmData);
                } catch (Exception e10) {
                    e = e10;
                }
            } else {
                queryParameter2 = queryParameter2;
            }
            cJRHomePageItem.setPushUtmSource(uri.getQueryParameter("utm_source"));
            if (host2.equalsIgnoreCase("grid") || host2.equalsIgnoreCase("smart_list") || host2.equalsIgnoreCase("list") || host2.equalsIgnoreCase("homepage_secondary") || (host2.equalsIgnoreCase("embed") | host2.equalsIgnoreCase("ae_embed"))) {
                String queryParameter3 = uri.getQueryParameter("title");
                if (TextUtils.isEmpty(queryParameter3)) {
                    queryParameter3 = context.getString(R.string.offer_action_bar);
                }
                cJRHomePageItem.setName(queryParameter3);
            }
            if (host2.equalsIgnoreCase("utility") || host2.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_CREDIT_CARD)) {
                str2 = "cst_issue";
                String queryParameter4 = uri.getQueryParameter("title");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    cJRHomePageItem.setName(queryParameter4);
                }
            } else if (host2.contains("prepaid") || host2.contains("postpaid")) {
                str2 = "cst_issue";
                cJRHomePageItem.setName(p497q7.SFMiYa.MOBILE_TYPE);
            } else {
                if (host2.equalsIgnoreCase("dth")) {
                    cJRHomePageItem.setName("dth");
                } else if ("automatic".equalsIgnoreCase(host2)) {
                    cJRHomePageItem.setName("automatic");
                } else {
                    str2 = "cst_issue";
                    if ("cash_wallet".equalsIgnoreCase(host2)) {
                        String queryParameter5 = uri.getQueryParameter("display_name");
                        if (!TextUtils.isEmpty(queryParameter5)) {
                            cJRHomePageItem.setName(queryParameter5);
                        }
                    }
                }
                str2 = "cst_issue";
            }
            if ("checkout".equalsIgnoreCase(host2)) {
                cJRHomePageItem.setDeeplinkType(2);
            }
            if (host2.contains("prepaid") || host2.contains("postpaid") || host2.equalsIgnoreCase("utility") || host2.equalsIgnoreCase("dth") || host2.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_CREDIT_CARD) || "automatic".equalsIgnoreCase(host2)) {
                cJRHomePageItem.setCategoryId(PGzD6265.jdF33N(cJRHomePageItem));
            }
            String str6 = "related_category";
            if (host2.contains("prepaid") || host2.contains("postpaid") || host2.equalsIgnoreCase("utility") || host2.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_CREDIT_CARD) || "automatic".equalsIgnoreCase(host2)) {
                String queryParameter6 = uri.getQueryParameter("label");
                if (queryParameter6 != null) {
                    cJRHomePageItem.setLabel(queryParameter6);
                }
                if (uri.getQueryParameter("related_category") != null) {
                    String queryParameter7 = uri.getQueryParameter("related_category");
                    if (U080F.eszJ2B0a(queryParameter7) != null) {
                        cJRHomePageItem.setRelatedCategories(U080F.eszJ2B0a(queryParameter7));
                    }
                }
            }
            if (!TextUtils.isEmpty(queryParameter2) && (queryParameterNames = uri.getQueryParameterNames()) != null) {
                Iterator<String> it2 = queryParameterNames.iterator();
                String strSubstring = queryParameter2;
                while (it2.hasNext()) {
                    String next = it2.next();
                    if (next.equalsIgnoreCase("url")) {
                        str6 = str6;
                    } else {
                        String queryParameter8 = uri.getQueryParameter(next);
                        if (next.equalsIgnoreCase(str6)) {
                            queryParameter8 = URLEncoder.encode(queryParameter8, Constants.PROTOCOL_CHARSET);
                        }
                        if (strSubstring.contains("?")) {
                            str5 = strSubstring + "&" + next + p497q7.SFMiYa.EQUAL_TO + queryParameter8;
                        } else {
                            str5 = strSubstring + "?" + next + p497q7.SFMiYa.EQUAL_TO + queryParameter8;
                        }
                        strSubstring = str5;
                    }
                    it2 = it2;
                    str6 = str6;
                }
                if (!TextUtils.isEmpty(strSubstring) && strSubstring.contains("&") && !strSubstring.contains("?")) {
                    strSubstring = strSubstring.replaceFirst("&", "?");
                }
                if (strSubstring.charAt(strSubstring.length() - 1) == '/') {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                if (!TextUtils.isEmpty(strSubstring) && !strSubstring.contains("versionidentifier") && !TextUtils.isEmpty(host2) && !host2.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_TRAIN_ORDER_SUMMARY) && !host2.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_TRAIN_NEW_ORDER_SUMMARY)) {
                    if (strSubstring.contains("?")) {
                        strSubstring = strSubstring + "&versionidentifier" + p497q7.SFMiYa.EQUAL_TO + 1;
                    } else {
                        strSubstring = strSubstring + "?versionidentifier" + p497q7.SFMiYa.EQUAL_TO + 1;
                    }
                }
                cJRHomePageItem.setUrl(strSubstring);
            }
            cJRHomePageItem.setPushQuantity(uri.getQueryParameter("quantity"));
            cJRHomePageItem.setPushPromoCode(uri.getQueryParameter("promo_code"));
            cJRHomePageItem.setPushProductId(uri.getQueryParameter("product_id"));
            cJRHomePageItem.setPushCashAdd(uri.getQueryParameter("amount"));
            cJRHomePageItem.setPushFeatureType(uri.getQueryParameter("featuretype"));
            cJRHomePageItem.setPushWalletCode(uri.getQueryParameter("wallet_code"));
            cJRHomePageItem.setPushRecipient(uri.getQueryParameter("recipient"));
            cJRHomePageItem.setPushComment(uri.getQueryParameter("comment"));
            cJRHomePageItem.setUtmMedium(uri.getQueryParameter("utm_medium"));
            cJRHomePageItem.setUtmTerm(uri.getQueryParameter("utm_term"));
            cJRHomePageItem.setUtmContent(uri.getQueryParameter("utm_content"));
            cJRHomePageItem.setUtmCampaign(uri.getQueryParameter("utm_campaign"));
            cJRHomePageItem.setDeepLinking(true);
            cJRHomePageItem.setMaxPrice(uri.getQueryParameter(p497q7.SFMiYa.MAX_PRICE));
            cJRHomePageItem.setMinPrice(uri.getQueryParameter(p497q7.SFMiYa.MIN_PRICE));
            String queryParameter9 = uri.getQueryParameter("showpopup");
            if (TextUtils.isEmpty(queryParameter9) || !queryParameter9.equalsIgnoreCase("true")) {
                cJRHomePageItem.setPushShowPopup(false);
            } else {
                cJRHomePageItem.setPushShowPopup(true);
            }
            cJRHomePageItem.setPushCheckInDate(uri.getQueryParameter(p497q7.SFMiYa.PUSH_CHECK_IN_DATE));
            cJRHomePageItem.setPushCheckOutDate(uri.getQueryParameter(p497q7.SFMiYa.PUSH_CHECK_OUT_DATE));
            cJRHomePageItem.setPushCity(uri.getQueryParameter("city"));
            cJRHomePageItem.setPushCityValue(uri.getQueryParameter(p497q7.SFMiYa.PUSH_CITY_VALUE));
            cJRHomePageItem.setPushRoomDetailsJson(uri.getQueryParameter(p497q7.SFMiYa.PUSH_ROOMS_DETAILS));
            cJRHomePageItem.setPushFilterJson(uri.getQueryParameter(p497q7.SFMiYa.PUSH_FILTER_DETAILS));
            cJRHomePageItem.setQueryString(uri.getQueryParameter(p497q7.SFMiYa.PUSH_QUERY_STRING));
            cJRHomePageItem.setQrid(uri.getQueryParameter(p497q7.SFMiYa.PUSH_QRID));
            cJRHomePageItem.setPushHotelName(uri.getQueryParameter(p497q7.SFMiYa.PUSH_HOTEL_NAME));
            cJRHomePageItem.setPushHotelId(uri.getQueryParameter(p497q7.SFMiYa.PUSH_HOTEL_ID));
            cJRHomePageItem.setPushHotelExtras(uri.getQueryParameter(p497q7.SFMiYa.PUSH_HOTEL_EXTRAS));
            cJRHomePageItem.setPushHotelFinalPriceWithTax(uri.getQueryParameter(p497q7.SFMiYa.PUSH_HOTEL_FINAL_PRICE_WITH_TAX));
            cJRHomePageItem.setPushSourceCityName(uri.getQueryParameter("source_city_name"));
            cJRHomePageItem.setPushSourceCityShortName(uri.getQueryParameter(p497q7.SFMiYa.PUSH_SOURCE_CITY_SHORT_NAME));
            cJRHomePageItem.setPushDestinationCityName(uri.getQueryParameter("destination_city_name"));
            cJRHomePageItem.setPushDestinationCityShortName(uri.getQueryParameter(p497q7.SFMiYa.PUSH_DESTINATION_CITY_SHORT_NAME));
            cJRHomePageItem.setPushDate(uri.getQueryParameter("date"));
            cJRHomePageItem.setPushPassengerCount(uri.getQueryParameter(p497q7.SFMiYa.PUSH_PASSENGER_COUNT));
            cJRHomePageItem.setPushRechargeNumber(uri.getQueryParameter("recharge_number"));
            cJRHomePageItem.setPushRechargeAmount(uri.getQueryParameter("price"));
            cJRHomePageItem.setPushRechargePromo(uri.getQueryParameter(p497q7.SFMiYa.PUSH_RECHARGE_PROMO));
            cJRHomePageItem.setPushRechargeRoaming(uri.getQueryParameter(p497q7.SFMiYa.ROAMING_ENABLED));
            cJRHomePageItem.setPushType(uri.getQueryParameter("type"));
            cJRHomePageItem.setPushCode(uri.getQueryParameter("code"));
            cJRHomePageItem.setContentID(uri.getQueryParameter(p497q7.SFMiYa.MOVIE_CONTENT_ID));
            cJRHomePageItem.setMovieCode(uri.getQueryParameter(p497q7.SFMiYa.MOVIE_CODE));
            cJRHomePageItem.setPushFlightClass(uri.getQueryParameter(p497q7.SFMiYa.PUSH_FLIGHT_CLASS));
            cJRHomePageItem.setPushFlightTripType(uri.getQueryParameter("flight_trip_type"));
            cJRHomePageItem.setPushFlightDepartDate(uri.getQueryParameter(p497q7.SFMiYa.PUSH_FLIGHT_DEPART_DATE));
            cJRHomePageItem.setPushFlightReturnDate(uri.getQueryParameter(p497q7.SFMiYa.PUSH_FLIGHT_RETURN_DATE));
            try {
                p497q7.Lx1jI.p9kPGd(context, uri.getQueryParameter("referrer"));
            } catch (Exception e11) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e11.getMessage();
                }
            }
            cJRHomePageItem.setOrigin("deeplinking");
            cJRHomePageItem.setIfsc(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_IFSC));
            cJRHomePageItem.setBankName(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_NAME));
            cJRHomePageItem.setVertical(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_VERTICAL));
            cJRHomePageItem.setDbtConsent(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_DBT_CONSENT));
            cJRHomePageItem.setNonAadhaar(uri.getQueryParameter("non_aadhaar"));
            cJRHomePageItem.setOpenScreen(uri.getQueryParameter("open_screen"));
            cJRHomePageItem.setAadhaarOtp(uri.getQueryParameter("aadhaar_otp"));
            cJRHomePageItem.setForm60(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_FORM_60));
            cJRHomePageItem.setCallBackUrl(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_CALLBACK));
            cJRHomePageItem.setBankAccountNumber(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_ACC_NO));
            cJRHomePageItem.setAccount(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_MT_ACCOUNT_NO));
            cJRHomePageItem.setMtReminderKey(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_MT_SET_REMINDER_KEY));
            cJRHomePageItem.setMtTitle(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_MT_TITLE));
            cJRHomePageItem.setPayeeAddress(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_MT_UPI_ID));
            cJRHomePageItem.setPayeeName(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_MT_PAYEE_NAME));
            cJRHomePageItem.setMtComment(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_MT_COMMENTS));
            cJRHomePageItem.setMtAmount(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_MT_PAYMENT_AMOUNT));
            cJRHomePageItem.setBankUserName(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_USER_NAME));
            cJRHomePageItem.setBankComment(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_SEND_COMMENT));
            cJRHomePageItem.setBankAmount(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_BANK_AMOUNT));
            cJRHomePageItem.setTrainSourceCityCode(uri.getQueryParameter("source"));
            cJRHomePageItem.setTrainDestinationCityCode(uri.getQueryParameter("destination"));
            cJRHomePageItem.setTrainDepartureDate(uri.getQueryParameter("departureDate"));
            cJRHomePageItem.setTrainSourceCityName(uri.getQueryParameter("source_name"));
            cJRHomePageItem.setTrainDestinationCityName(uri.getQueryParameter("destination_name"));
            cJRHomePageItem.setTrainRoundTrip(uri.getQueryParameter("is_round_trip") != null ? Boolean.valueOf(uri.getQueryParameter("is_round_trip")).booleanValue() : false);
            cJRHomePageItem.setP2pmobilenumber(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2P_NUMBER));
            cJRHomePageItem.setP2pamount(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2P_AMOUNT));
            cJRHomePageItem.setP2pcomment(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2P_SEND_COMMENT));
            cJRHomePageItem.setEventName(uri.getQueryParameter(p497q7.SFMiYa.PUSH_EVENTS_NAME));
            cJRHomePageItem.setmEventId(uri.getQueryParameter(p497q7.SFMiYa.PUSH_EVENTS_ID));
            cJRHomePageItem.setEventCategory(uri.getQueryParameter("category_name"));
            cJRHomePageItem.setEventSubCategory(uri.getQueryParameter(p497q7.SFMiYa.PUSH_EVENTS_SUB_CATEGORY_NAME));
            cJRHomePageItem.setEventProviderId(uri.getQueryParameter("provider_id"));
            cJRHomePageItem.setEventCityName(uri.getQueryParameter("city_name"));
            cJRHomePageItem.setmGroupId(uri.getQueryParameter(p497q7.SFMiYa.PUSH_GROUP_EVENT_ID));
            cJRHomePageItem.setmParkName(uri.getQueryParameter(p497q7.SFMiYa.PUSH_PARK_NAME));
            cJRHomePageItem.setmParkId(uri.getQueryParameter(p497q7.SFMiYa.PUSH_PARK_ID));
            cJRHomePageItem.setmParkCategory(uri.getQueryParameter("category_name"));
            cJRHomePageItem.setmParkProviderId(uri.getQueryParameter("provider_id"));
            cJRHomePageItem.setmParkCityName(uri.getQueryParameter("city_name"));
            cJRHomePageItem.setmParkcityLabel(uri.getQueryParameter(p497q7.SFMiYa.PUSH_PARK_CITY_LABEL));
            cJRHomePageItem.setParkcityValue(uri.getQueryParameter(p497q7.SFMiYa.PUSH_PARK_CITY_VALUE));
            cJRHomePageItem.setGiftCardUrl(uri.getQueryParameter("url"));
            cJRHomePageItem.setLanding_page(uri.getQueryParameter(p497q7.SFMiYa.KYC_LANDING_PAGE));
            cJRHomePageItem.setMode(uri.getQueryParameter(p497q7.SFMiYa.KYC_MODE));
            cJRHomePageItem.setKyc_name(uri.getQueryParameter(p497q7.SFMiYa.KYC_USER_NAME));
            cJRHomePageItem.setAadhar_number(uri.getQueryParameter(p497q7.SFMiYa.KYC_USER_POI_NUMBER));
            cJRHomePageItem.setOverlay(uri.getQueryParameter(p497q7.SFMiYa.SHOW_CODE_OVERLAY));
            cJRHomePageItem.setmTicketId(uri.getQueryParameter(p497q7.SFMiYa.INTENT_EXTRA_ISSUE_TICKET_NUMBER));
            cJRHomePageItem.setmFlightReferral(uri.getQueryParameter("referral"));
            cJRHomePageItem.setCinemaMovieCode(uri.getQueryParameter(p497q7.SFMiYa.CINEMA_MOVIE_CODE));
            cJRHomePageItem.setMovieName(uri.getQueryParameter(p497q7.SFMiYa.MOVIE_NAME));
            cJRHomePageItem.setPostOrderCinemaId(uri.getQueryParameter(p497q7.SFMiYa.POST_ORDER_FB_CINEMA_ID));
            cJRHomePageItem.setPostOrderProviderId(uri.getQueryParameter(p497q7.SFMiYa.POST_ORDER_FB_PORVIDER_ID));
            cJRHomePageItem.setP2mamount(uri.getQueryParameter("amount"));
            cJRHomePageItem.setMerchantMID(uri.getQueryParameter("recipient"));
            cJRHomePageItem.setP2mComment(uri.getQueryParameter("comment"));
            cJRHomePageItem.setP2mIsCommentEnable(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2M_COMMENT_EDITABLE));
            cJRHomePageItem.setP2mIsAmountEnable(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_P2M_AMOUNT_EDITABLE));
            cJRHomePageItem.setContactUsIssueParentId(uri.getQueryParameter("parent_id"));
            cJRHomePageItem.setContactUsIssueVerticalLabel(uri.getQueryParameter(p497q7.SFMiYa.DEEPLINK_CONTACTUS_ISSUE_VERTICAL_LABEL));
            if (!TextUtils.isEmpty(uri.getQueryParameter(p497q7.SFMiYa.LIFAFA_FEATURE_TYPE))) {
                cJRHomePageItem.setFeatureType(uri.getQueryParameter(p497q7.SFMiYa.LIFAFA_FEATURE_TYPE));
            }
            cJRHomePageItem.setLifafaId(uri.getQueryParameter(p497q7.SFMiYa.LIFAFA_ID));
            cJRHomePageItem.setChannelsMerchantId(uri.getQueryParameter("cid"));
            cJRHomePageItem.setChannelMerchantType(uri.getQueryParameter(p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE));
            if (!TextUtils.isEmpty(uri.getQueryParameter("featuretype"))) {
                cJRHomePageItem.setFeatureType(uri.getQueryParameter("featuretype"));
            }
            cJRHomePageItem.setLinkId(uri.getQueryParameter(p497q7.SFMiYa.LINK_ID));
            cJRHomePageItem.setLinkName(uri.getQueryParameter(p497q7.SFMiYa.LINK_NAME));
            cJRHomePageItem.setmWifiHotspotSSID(uri.getQueryParameter("ssid"));
            cJRHomePageItem.setPdcQrCodeId(uri.getQueryParameter("pdc_qrcode_id"));
            if (!TextUtils.isEmpty(uri.getQueryParameter("ssid"))) {
                cJRHomePageItem.setmWifiHotspotSSID(uri.getQueryParameter("ssid"));
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_ADHAAR))) {
                cJRHomePageItem.setPushFeatureType(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_ADHAAR));
            }
            cJRHomePageItem.setParentreason(uri.getQueryParameter(p497q7.SFMiYa.CST_PARENT_REASON));
            cJRHomePageItem.setReplacementreson(uri.getQueryParameter(p497q7.SFMiYa.CST_REPLACEMENT_REASON));
            cJRHomePageItem.setChildreason(uri.getQueryParameter(p497q7.SFMiYa.CST_CHILD_REASON));
            String str7 = str2;
            if (!TextUtils.isEmpty(uri.getQueryParameter(str7))) {
                cJRHomePageItem.setPushFeatureType(uri.getQueryParameter(str7));
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_NEW_FLOW))) {
                cJRHomePageItem.setPushFeatureType(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_NEW_FLOW));
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_VERTICAL_DETAIL))) {
                cJRHomePageItem.setPushFeatureType(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_VERTICAL_DETAIL));
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_ALL_TOPICS))) {
                cJRHomePageItem.setPushFeatureType(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_ALL_TOPICS));
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_ALL_VIDEO))) {
                cJRHomePageItem.setPushFeatureType(uri.getQueryParameter(p497q7.SFMiYa.FEATURE_TYPE_CST_ALL_VIDEO));
            }
            cJRHomePageItem.setVerticalid(uri.getQueryParameter("verticalid"));
            cJRHomePageItem.setL1(uri.getQueryParameter(p497q7.SFMiYa.CST_L1));
            cJRHomePageItem.setL2(uri.getQueryParameter("l2"));
            cJRHomePageItem.setTrendingId(uri.getQueryParameter(p497q7.SFMiYa.CST_NEW_FLOW_TRENDING_ID));
            cJRHomePageItem.setVerticalId(uri.getQueryParameter(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID));
            cJRHomePageItem.setTemplateId(uri.getQueryParameter("templateId"));
            cJRHomePageItem.setCstOrderId(uri.getQueryParameter("orderId"));
            cJRHomePageItem.setCstItemId(uri.getQueryParameter("item_id"));
            if (!TextUtils.isEmpty(uri.getQueryParameter(str7))) {
                cJRHomePageItem.setPushFeatureType(uri.getQueryParameter(str7));
            }
            cJRHomePageItem.setIssueId(uri.getQueryParameter(p497q7.SFMiYa.INTENT_EXTRA_CST_ISSUEID));
            cJRHomePageItem.setIssueText(uri.getQueryParameter(p497q7.SFMiYa.INTENT_EXTRA_CST_ISSUE_TEXT));
            cJRHomePageItem.setTab(uri.getQueryParameter("tab"));
            cJRHomePageItem.setItemID(uri.getQueryParameter("id"));
            cJRHomePageItem.setmLandingPage(uri.getQueryParameter("landing"));
            cJRHomePageItem.setmType(uri.getQueryParameter("type"));
            cJRHomePageItem.setmAmount(uri.getQueryParameter("amount"));
            cJRHomePageItem.setmGram(uri.getQueryParameter(p497q7.SFMiYa.PUSH_GOLD_GRAM));
            String queryParameter10 = uri.getQueryParameter(p497q7.SFMiYa.PUSH_GOLD_PROCEED);
            if (!TextUtils.isEmpty(host2) && host2.contains(p497q7.SFMiYa.URL_TYPE_QUICK_PAY)) {
                String queryParameter11 = uri.getQueryParameter("id");
                if (TextUtils.isEmpty(queryParameter11) && (strArrSplit = host2.split(p497q7.SFMiYa.EQUAL_TO)) != null && strArrSplit.length > 1) {
                    queryParameter11 = strArrSplit[1];
                }
                cJRHomePageItem.setSsId(queryParameter11);
            }
            if (TextUtils.isEmpty(host2)) {
                str3 = str;
            } else {
                if (host2.contains(p497q7.SFMiYa.URL_TYPE_EDC)) {
                    str3 = str;
                } else {
                    str3 = str;
                    if (str3.contains("edcpos")) {
                    }
                    e = e10;
                }
                String queryParameter12 = uri.getQueryParameter("mid");
                String queryParameter13 = uri.getQueryParameter(p497q7.SFMiYa.EDC_TID);
                cJRHomePageItem.setAcquirementId(uri.getQueryParameter(p497q7.SFMiYa.EDC_ACQUIRMENT_ID));
                cJRHomePageItem.setMid(queryParameter12);
                cJRHomePageItem.setTxnId(queryParameter13);
            }
            cJRHomePageItem.setmVibeCategory(uri.getQueryParameter("category"));
            cJRHomePageItem.setmVibeArticleId(uri.getQueryParameter("article_id"));
            cJRHomePageItem.setLocale(uri.getQueryParameter("locale"));
            if (!TextUtils.isEmpty(queryParameter10) && queryParameter10.equalsIgnoreCase("true")) {
                cJRHomePageItem.setmProceed(true);
            }
            if (p497q7.SFMiYa.URL_TYPE_GAMEPIND.equalsIgnoreCase(cJRHomePageItem.getURLType())) {
                cJRHomePageItem.setContentID(uri.getQueryParameter("product_id"));
            }
            if (p594te.MY3jR.oyaOvpOs(host2)) {
                try {
                    String[] strArrSplit2 = str3.split(p497q7.SFMiYa.DEEPLINK_URL_PREFIX);
                    if (strArrSplit2.length == 2) {
                        str4 = strArrSplit2[0] + p497q7.SFMiYa.DEEPLINK_URL_PREFIX + cJRHomePageItem.mUrl;
                    } else {
                        str4 = str3;
                    }
                    cJRHomePageItem.setDeeplink(str4);
                } catch (Exception e12) {
                    e12.getMessage();
                }
            }
            return cJRHomePageItem;
        } catch (Exception e13) {
            e = e13;
        }
        e.getMessage();
        return 0;
    }
}
