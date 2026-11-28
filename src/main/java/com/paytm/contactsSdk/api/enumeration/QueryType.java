package com.paytm.contactsSdk.api.enumeration;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/paytm/contactsSdk/api/enumeration/QueryType;", "", "(Ljava/lang/String;I)V", "FETCH_CONTACT_LAZILY", "FETCH_CONTACT_MULTIPLE_QUERY", "GET_CONTACT_ENRICHMENT_BY_NUMBER_ON_BG", "DELTA_SYNC", "SYNC_VIA_HEALTH_OR_START", SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QueryType {
    FETCH_CONTACT_LAZILY,
    FETCH_CONTACT_MULTIPLE_QUERY,
    GET_CONTACT_ENRICHMENT_BY_NUMBER_ON_BG,
    DELTA_SYNC,
    SYNC_VIA_HEALTH_OR_START,
    DEFAULT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<QueryType> getEntries() {
        return $ENTRIES;
    }
}
