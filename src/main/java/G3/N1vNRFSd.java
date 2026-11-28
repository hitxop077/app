package G3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum N1vNRFSd {
    TO_MOBILE_V4("/mt_send_to_mobile"),
    TO_MOBILE_V4_UPI_APPS("/mt_send_to_mobile_to_upi_apps"),
    TO_SEARCH_MOBILE_V4("/mt_search_contacts"),
    TO_SEARCH_MOBILE_V4_UPI_APPS("/mt_search_contacts_to_upi_apps"),
    TO_NEW_MOBILE_V4("/mt_new_mob_no"),
    CONTACT_SEARCH_PAGE("/mt_p2p_send_money_contact"),
    TO_MOBILE_NEW("/mt_p2p_to_mobile"),
    TO_UPI_APPS_NEW("/mt_p2p_to_upi_apps"),
    TO_MOBILE_REVAMP("/mt_send_to_mobile");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String screenName;

    N1vNRFSd(String str) {
        this.screenName = str;
    }

    public static EnumEntries<N1vNRFSd> getEntries() {
        return $ENTRIES;
    }

    public final String getScreenName() {
        return this.screenName;
    }
}
