package com.paytmbank.walletnew.utilitycommon;

import java.util.Calendar;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0005J\u000e\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u001c\u00100\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,¨\u00068"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/UtilsConstants;", "", "<init>", "()V", "VISA", "", UtilsConstants.IB, "MASTER", UtilsConstants.KMB, UtilsConstants.SCB, UtilsConstants.CB, UtilsConstants.CNB, "HDFC", "AMEX", "PPBL", UtilsConstants.STATUS_MESSAGE, UtilsConstants.SAVED_CARD, UtilsConstants.SAVED_CARDS, UtilsConstants.EDIT_MODE, UtilsConstants.PAYMENT_MODE_CHANGE, UtilsConstants.AMOUNT_CHANGE, "STATUS", UtilsConstants.IS_DEACTIVATED, "REQUESTCODE_FAILURE", "", UtilsConstants.isTransactionOrSubscriptionFailed, "WALLET_BALANCE", "SOURCE", UtilsConstants.CARD_NAME, "EVENT_TYPE_OPEN_SCREEN", "EVENT_TYPE_CUSTOM_EVENT", "IS_OR_OFFER_FLOW_ENABLED", "IS_MANUAL_PROMO_FLOW_ENABLED", "IS_VPA_FEATURE_ENABLED", "KNOW_MORE_TAG", "ACTIVATE_NOW_TAG", "VPA_DETAILS_TAG", "IS_CASA_ACCOUNT_EXIST", "CASA_ACCOUNT_TYPE", "IS_FROM_THIRD_PARTY_APP", "AM_PGP_KEY", "getAM_PGP_KEY", "()Ljava/lang/String;", "setAM_PGP_KEY", "(Ljava/lang/String;)V", "AM_PGP_PASSPHRASE", "getAM_PGP_PASSPHRASE", "setAM_PGP_PASSPHRASE", "AM_DEFAULT_PGP_KEY", "getAM_DEFAULT_PGP_KEY", "setAM_DEFAULT_PGP_KEY", "expiryValidate", "", "value", "modifyYearExpiryValidity", "inputYear", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UtilsConstants {
    public static final String ACTIVATE_NOW_TAG = "activate_now";
    public static final String AMEX = "amex";
    public static final String AMOUNT_CHANGE = "AMOUNT_CHANGE";
    public static final String CARD_NAME = "CARD_NAME";
    public static final String CASA_ACCOUNT_TYPE = "casa_account_type";
    public static final String CB = "CB";
    public static final String CNB = "CNB";
    public static final String EDIT_MODE = "EDIT_MODE";
    public static final String EVENT_TYPE_CUSTOM_EVENT = "custom_event";
    public static final String EVENT_TYPE_OPEN_SCREEN = "openScreen";
    public static final String HDFC = "hdfc";
    public static final String IB = "IB";
    public static final String IS_CASA_ACCOUNT_EXIST = "is_casa_account_exist";
    public static final String IS_DEACTIVATED = "IS_DEACTIVATED";
    public static final String IS_FROM_THIRD_PARTY_APP = "is_from_third_party_app";
    public static final String IS_MANUAL_PROMO_FLOW_ENABLED = "is_manual_promo_flow_enabled";
    public static final String IS_OR_OFFER_FLOW_ENABLED = "is_or_offer_flow_enabled";
    public static final String IS_VPA_FEATURE_ENABLED = "is_vpa_feature_enabled";
    public static final String KMB = "KMB";
    public static final String KNOW_MORE_TAG = "know_more";
    public static final String MASTER = "master";
    public static final String PAYMENT_MODE_CHANGE = "PAYMENT_MODE_CHANGE";
    public static final String PPBL = "PPBL";
    public static final int REQUESTCODE_FAILURE = 2091;
    public static final String SAVED_CARD = "SAVED_CARD";
    public static final String SAVED_CARDS = "SAVED_CARDS";
    public static final String SCB = "SCB";
    public static final String SOURCE = "source";
    public static final String STATUS = "STATUS";
    public static final String STATUS_MESSAGE = "STATUS_MESSAGE";
    public static final String VISA = "visa";
    public static final String VPA_DETAILS_TAG = "vpa_details";
    public static final String WALLET_BALANCE = "walletBalance";
    public static final String isTransactionOrSubscriptionFailed = "isTransactionOrSubscriptionFailed";
    public static final UtilsConstants INSTANCE = new UtilsConstants();
    private static String AM_PGP_KEY = "";
    private static String AM_PGP_PASSPHRASE = "";
    private static String AM_DEFAULT_PGP_KEY = "";

    private UtilsConstants() {
    }

    public final boolean expiryValidate(String value) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(value, "value");
        List<String> listSplit = new Regex("/").split(value, 0);
        if (!listSplit.isEmpty()) {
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
        } else {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        strArr[1] = modifyYearExpiryValidity(strArr[1]);
        Calendar calendar = Calendar.getInstance();
        if (Integer.valueOf(strArr[0]).intValue() <= 12) {
            if (Integer.valueOf(strArr[1]).intValue() <= calendar.get(1)) {
                Integer numValueOf = Integer.valueOf(strArr[1]);
                int i10 = calendar.get(1);
                if (numValueOf != null && numValueOf.intValue() == i10 && Integer.valueOf(strArr[0]).intValue() > calendar.get(2)) {
                }
            }
            return true;
        }
        return false;
    }

    public final String getAM_DEFAULT_PGP_KEY() {
        return AM_DEFAULT_PGP_KEY;
    }

    public final String getAM_PGP_KEY() {
        return AM_PGP_KEY;
    }

    public final String getAM_PGP_PASSPHRASE() {
        return AM_PGP_PASSPHRASE;
    }

    public final String modifyYearExpiryValidity(String inputYear) {
        Intrinsics.checkNotNullParameter(inputYear, "inputYear");
        String strValueOf = String.valueOf(Calendar.getInstance().get(1) / 100);
        StringBuilder sb2 = new StringBuilder(inputYear);
        sb2.insert(0, strValueOf);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setAM_DEFAULT_PGP_KEY(String str) {
        AM_DEFAULT_PGP_KEY = str;
    }

    public final void setAM_PGP_KEY(String str) {
        AM_PGP_KEY = str;
    }

    public final void setAM_PGP_PASSPHRASE(String str) {
        AM_PGP_PASSPHRASE = str;
    }
}
