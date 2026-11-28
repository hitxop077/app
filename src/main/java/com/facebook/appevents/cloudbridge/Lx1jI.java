package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum Lx1jI {
    USER_DATA("user_data"),
    APP_DATA("app_data"),
    CUSTOM_DATA(SFConstants.KEY_CUSTOM_DATA),
    CUSTOM_EVENTS("custom_events");

    private final String rawValue;

    Lx1jI(String str) {
        this.rawValue = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Lx1jI[] valuesCustom() {
        Lx1jI[] lx1jIArrValuesCustom = values();
        return (Lx1jI[]) Arrays.copyOf(lx1jIArrValuesCustom, lx1jIArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
