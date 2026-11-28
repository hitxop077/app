package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum AAnYcst {
    ANON_ID("anon_id"),
    APP_USER_ID("app_user_id"),
    ADVERTISER_ID("advertiser_id"),
    PAGE_ID("page_id"),
    PAGE_SCOPED_USER_ID("page_scoped_user_id"),
    USER_DATA("ud"),
    ADV_TE("advertiser_tracking_enabled"),
    APP_TE("application_tracking_enabled"),
    CONSIDER_VIEWS("consider_views"),
    DEVICE_TOKEN("device_token"),
    EXT_INFO("extInfo"),
    INCLUDE_DWELL_DATA("include_dwell_data"),
    INCLUDE_VIDEO_DATA("include_video_data"),
    INSTALL_REFERRER("install_referrer"),
    INSTALLER_PACKAGE("installer_package"),
    RECEIPT_DATA("receipt_data"),
    URL_SCHEMES("url_schemes");

    public static final MY3jR Companion = new MY3jR(null);
    private final String rawValue;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (AAnYcst aAnYcst : AAnYcst.valuesCustom()) {
                if (Intrinsics.areEqual(aAnYcst.getRawValue(), rawValue)) {
                    return aAnYcst;
                }
            }
            return null;
        }

        public MY3jR() {
        }
    }

    AAnYcst(String str) {
        this.rawValue = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static AAnYcst[] valuesCustom() {
        AAnYcst[] aAnYcstArrValuesCustom = values();
        return (AAnYcst[]) Arrays.copyOf(aAnYcstArrValuesCustom, aAnYcstArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
