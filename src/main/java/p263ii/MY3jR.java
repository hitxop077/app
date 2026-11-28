package p263ii;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum MY3jR {
    FIRST_LISTING_FETCH("first_listing_fetch", false),
    CACHE_FEATURE_DISABLED("cache_disabled_gtm", true),
    DB_INSERT_FAILURE("db_insert_failure", true),
    LOCALE_CHANGE("locale_change", true),
    V3_DATA_ISSUE("v3_data_issue", true),
    RECON_INVALIDATE("recon_invalidate", true),
    DELTA_INVALIDATE("delta_invalidate", true),
    BG_SYNC_NO_DELTA_PREF("bg_sync_no_delta_pref", false),
    LOG_OUT("log_out", false);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String cm1;
    private final boolean exceptOffline;

    MY3jR(String str, boolean z10) {
        this.cm1 = str;
        this.exceptOffline = z10;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getCm1() {
        return this.cm1;
    }

    public final boolean getExceptOffline() {
        return this.exceptOffline;
    }
}
