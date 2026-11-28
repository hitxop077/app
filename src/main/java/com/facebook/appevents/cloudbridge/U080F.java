package com.facebook.appevents.cloudbridge;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum U080F {
    URL("endpoint"),
    ENABLED(p497q7.SFMiYa.KEY_IS_ENABLED),
    DATASETID("dataset_id"),
    ACCESSKEY("access_key");

    private final String rawValue;

    U080F(String str) {
        this.rawValue = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static U080F[] valuesCustom() {
        U080F[] u080fArrValuesCustom = values();
        return (U080F[]) Arrays.copyOf(u080fArrValuesCustom, u080fArrValuesCustom.length);
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
