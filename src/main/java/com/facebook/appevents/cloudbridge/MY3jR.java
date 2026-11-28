package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum MY3jR {
    MOBILE_APP_INSTALL,
    CUSTOM,
    OTHER;

    public static final C0836MY3jR Companion = new C0836MY3jR(null);

    /* JADX INFO: renamed from: com.facebook.appevents.cloudbridge.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0836MY3jR {
        public /* synthetic */ C0836MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            if (Intrinsics.areEqual(rawValue, "MOBILE_APP_INSTALL")) {
                return MY3jR.MOBILE_APP_INSTALL;
            }
            return Intrinsics.areEqual(rawValue, "CUSTOM_APP_EVENTS") ? MY3jR.CUSTOM : MY3jR.OTHER;
        }

        public C0836MY3jR() {
        }
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static MY3jR[] valuesCustom() {
        MY3jR[] mY3jRArrValuesCustom = values();
        return (MY3jR[]) Arrays.copyOf(mY3jRArrValuesCustom, mY3jRArrValuesCustom.length);
    }
}
