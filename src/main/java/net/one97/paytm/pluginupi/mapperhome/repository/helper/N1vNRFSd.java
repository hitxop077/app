package net.one97.paytm.pluginupi.mapperhome.repository.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum N1vNRFSd {
    GET_MAPPER_PORT_DETAILS("GET_MAPPER_PORT_DETAILS"),
    ACTIVATE_MAPPER("ACTIVATE_MAPPER"),
    UNKNOWN("UNKNOWN");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    N1vNRFSd(String str) {
        this.value = str;
    }

    public static EnumEntries<N1vNRFSd> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
