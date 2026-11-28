package com.paytm.contactsSdk.api.enumeration;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytm/contactsSdk/api/enumeration/ContactsConsentStrategy;", "", "(Ljava/lang/String;I)V", "ALWAYS_REQUEST_FROM_SERVER", "USE_LOCAL_CACHED", "REQUEST_SERVER_IF_NOT_AVAILABLE_LOCAL", "NO_CONSENT_CHECK", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum ContactsConsentStrategy {
    ALWAYS_REQUEST_FROM_SERVER,
    USE_LOCAL_CACHED,
    REQUEST_SERVER_IF_NOT_AVAILABLE_LOCAL,
    NO_CONSENT_CHECK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ContactsConsentStrategy> getEntries() {
        return $ENTRIES;
    }
}
