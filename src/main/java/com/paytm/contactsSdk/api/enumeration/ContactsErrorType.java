package com.paytm.contactsSdk.api.enumeration;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "", "(Ljava/lang/String;I)V", "NO_ERROR", "CONTACT_PERMISSION_NOT_GRANTED", "NO_INTERNET", "CONTACT_CONSENT_NOT_ACCEPTED", "UNKNOWN_ERROR", SDKConstants.API_ERROR, "JSON_PARSING_ERROR", "NOT_LOGGED_IN", "NO_CONTACTS_FOR_QUERY", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum ContactsErrorType {
    NO_ERROR,
    CONTACT_PERMISSION_NOT_GRANTED,
    NO_INTERNET,
    CONTACT_CONSENT_NOT_ACCEPTED,
    UNKNOWN_ERROR,
    API_ERROR,
    JSON_PARSING_ERROR,
    NOT_LOGGED_IN,
    NO_CONTACTS_FOR_QUERY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ContactsErrorType> getEntries() {
        return $ENTRIES;
    }
}
