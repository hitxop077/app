package com.paytm.onboarding.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum NUIvmoc {
    Organic("Organic"),
    NonOrganic("Non-Organic"),
    Default("default");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NUIvmoc eszJ2B0a(String str) {
            NUIvmoc nUIvmoc = NUIvmoc.Organic;
            for (NUIvmoc nUIvmoc2 : NUIvmoc.values()) {
                if (str != null && StringsKt.equals(nUIvmoc2.getValue(), str, true)) {
                    nUIvmoc = nUIvmoc2;
                }
            }
            return nUIvmoc;
        }

        public MY3jR() {
        }
    }

    NUIvmoc(String str) {
        this.value = str;
    }

    public static EnumEntries<NUIvmoc> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
