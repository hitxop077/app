package com.paytm.contactsSdk.api.enumeration;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/contactsSdk/api/enumeration/FetchFields;", "", "(Ljava/lang/String;I)V", "ALL", "DISPLAY_NAME", "IMAGE", "UPI_HANDLE_EXISTS", "IS_PAYTM_USER", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum FetchFields {
    ALL,
    DISPLAY_NAME,
    IMAGE,
    UPI_HANDLE_EXISTS,
    IS_PAYTM_USER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<FetchFields> getEntries() {
        return $ENTRIES;
    }
}
