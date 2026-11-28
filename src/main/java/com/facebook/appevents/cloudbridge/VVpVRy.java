package com.facebook.appevents.cloudbridge;

import com.appsflyer.AdRevenueScheme;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum VVpVRy {
    EVENT_TIME("_logTime"),
    EVENT_NAME("_eventName"),
    VALUE_TO_SUM("_valueToSum"),
    CONTENT_IDS("fb_content_id"),
    CONTENTS("fb_content"),
    CONTENT_TYPE("fb_content_type"),
    DESCRIPTION("fb_description"),
    LEVEL("fb_level"),
    MAX_RATING_VALUE("fb_max_rating_value"),
    NUM_ITEMS("fb_num_items"),
    PAYMENT_INFO_AVAILABLE("fb_payment_info_available"),
    REGISTRATION_METHOD("fb_registration_method"),
    SEARCH_STRING("fb_search_string"),
    SUCCESS("fb_success"),
    ORDER_ID("fb_order_id"),
    AD_TYPE(AdRevenueScheme.AD_TYPE),
    CURRENCY("fb_currency");

    public static final MY3jR Companion = new MY3jR(null);
    private final String rawValue;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VVpVRy eszJ2B0a(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (VVpVRy vVpVRy : VVpVRy.valuesCustom()) {
                if (Intrinsics.areEqual(vVpVRy.getRawValue(), rawValue)) {
                    return vVpVRy;
                }
            }
            return null;
        }

        public MY3jR() {
        }
    }

    VVpVRy(String str) {
        this.rawValue = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static VVpVRy[] valuesCustom() {
        VVpVRy[] vVpVRyArrValuesCustom = values();
        return (VVpVRy[]) Arrays.copyOf(vVpVRyArrValuesCustom, vVpVRyArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
