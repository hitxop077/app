package net.one97.paytm.pluginupi.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum VI3TfJlk {
    SUCCESS,
    ERROR,
    LOADING,
    AUTHENTICATION_FAILURE,
    FAILURE,
    PENDING,
    ABORTED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<VI3TfJlk> getEntries() {
        return $ENTRIES;
    }

    public final boolean isLoading() {
        return this == LOADING;
    }

    public final boolean isSuccessful() {
        return this == SUCCESS;
    }
}
