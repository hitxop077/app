package net.one97.paytm.pluginupi.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum UvR31Td {
    PAYMENT_TYPE_UPI("UPI"),
    PAYMENT_TYPE_BANK(SDKConstants.TYPE_BANK),
    PAYMENT_TYPE_NEW_INSTRUMENT_ADDITION("UPI_NEW_INSTRUMENT_ADDITION"),
    PAYMENT_TYPE_UPI_ONBOARDING("UPI_ONBOARDING"),
    PAYMENT_TYPE_RE_REGISTRATION("UPI_RE_REGISTRATION"),
    PAYMENT_TYPE_BANK_ACCOUNT_OPENING("BANK_ACCOUNT_OPENING");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    UvR31Td(String str) {
        this.type = str;
    }

    public static EnumEntries<UvR31Td> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
