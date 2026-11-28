package com.paytm.network.download.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/paytm/network/download/utils/CacheDataValidationType;", "", "<init>", "(Ljava/lang/String;I)V", "NO_ENTRY", "INVALID_FILE_PATH", "STATUS_IN_PROGRESS", "FILE_EXPIRED", "FORCE_DOWNLOAD", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CacheDataValidationType {
    NO_ENTRY,
    INVALID_FILE_PATH,
    STATUS_IN_PROGRESS,
    FILE_EXPIRED,
    FORCE_DOWNLOAD;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<CacheDataValidationType> getEntries() {
        return $ENTRIES;
    }
}
