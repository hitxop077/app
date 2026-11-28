package com.facebook.appevents.cloudbridge;

import com.appsflyer.AdRevenueScheme;
import java.util.Arrays;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum HicDZW {
    VALUE_TO_SUM("value"),
    EVENT_TIME("event_time"),
    EVENT_NAME(p497q7.SFMiYa.KEY_EVENT_NAME),
    CONTENT_IDS("content_ids"),
    CONTENTS("contents"),
    CONTENT_TYPE("content_type"),
    DESCRIPTION(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION),
    LEVEL("level"),
    MAX_RATING_VALUE("max_rating_value"),
    NUM_ITEMS("num_items"),
    PAYMENT_INFO_AVAILABLE("payment_info_available"),
    REGISTRATION_METHOD("registration_method"),
    SEARCH_STRING("search_string"),
    SUCCESS("success"),
    ORDER_ID("order_id"),
    AD_TYPE(AdRevenueScheme.AD_TYPE),
    CURRENCY(PayUtility.CURRENCY);

    private final String rawValue;

    HicDZW(String str) {
        this.rawValue = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static HicDZW[] valuesCustom() {
        HicDZW[] hicDZWArrValuesCustom = values();
        return (HicDZW[]) Arrays.copyOf(hicDZWArrValuesCustom, hicDZWArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
