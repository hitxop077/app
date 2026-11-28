package com.facebook.appevents.cloudbridge;

import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Arrays;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum SFMiYa {
    EVENT(GAUtil.EVENT),
    ACTION_SOURCE("action_source"),
    APP(CJRConstants.APP),
    MOBILE_APP_INSTALL("MobileAppInstall"),
    INSTALL_EVENT_TIME("install_timestamp");

    private final String rawValue;

    SFMiYa(String str) {
        this.rawValue = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static SFMiYa[] valuesCustom() {
        SFMiYa[] sFMiYaArrValuesCustom = values();
        return (SFMiYa[]) Arrays.copyOf(sFMiYaArrValuesCustom, sFMiYaArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
