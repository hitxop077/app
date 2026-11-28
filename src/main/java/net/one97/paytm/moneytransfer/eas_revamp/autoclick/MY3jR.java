package net.one97.paytm.moneytransfer.eas_revamp.autoclick;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum MY3jR {
    STOP_CTA("stop_cta"),
    INSTRUMENT_CHANGED("instrument_changed"),
    SHEET_DISMISSED("sheet_dismissed"),
    SHEET_TAPPED("sheet_tapped"),
    LIFECYCLE_STOPPED("lifecycle_stopped"),
    NO_LONGER_ELIGIBLE("no_longer_eligible");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String analyticsLabel;

    MY3jR(String str) {
        this.analyticsLabel = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getAnalyticsLabel() {
        return this.analyticsLabel;
    }
}
