package net.one97.paytm.pluginupi.common.model.transaction;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum Gyx10a {
    APPLIED,
    ELIGIBLE,
    INELIGIBLE,
    INVITE,
    ACTIVE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<Gyx10a> getEntries() {
        return $ENTRIES;
    }

    public final String getMessage() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final String getStatusLabel(boolean z10) {
        if (this == INELIGIBLE) {
            return z10 ? "not_eligible_shown" : "not_eligible_not_shown";
        }
        return getMessage();
    }
}
