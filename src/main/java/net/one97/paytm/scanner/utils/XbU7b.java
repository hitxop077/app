package net.one97.paytm.scanner.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum XbU7b {
    UI_VALIDATION_ERROR("UIVE"),
    REQUEST_VALIDATION_ERROR("RQVE"),
    RESPONSE_VALIDATION_ERROR("RSVE"),
    EXCEPTION_ERROR("EE"),
    DEBUGGING_ERROR("DE"),
    PARSING_ERROR("PE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    XbU7b(String str) {
        this.value = str;
    }

    public static EnumEntries<XbU7b> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
