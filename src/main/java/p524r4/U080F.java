package p524r4;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F {
    public static final U080F eszJ2B0a = new U080F();

    public final String aXYSYCVY(boolean z10) {
        return z10 ? "to_bank_saved_tab" : "to_bank_payments_tab";
    }

    public final String eLbhX59K(String deeplinkSource) {
        Intrinsics.checkNotNullParameter(deeplinkSource, "deeplinkSource");
        return "recents_" + deeplinkSource;
    }

    public final String eszJ2B0a(VI3TfJlk config, boolean z10) {
        Intrinsics.checkNotNullParameter(config, "config");
        String entrySource = config.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = config.getListPurpose();
        }
        if (z10 || Intrinsics.areEqual(entrySource, "search")) {
            return "search";
        }
        if (Intrinsics.areEqual(entrySource, VI3TfJlk.LIST_PURPOSE_SEE_ALL_RECENT)) {
            return "recents_list_to_mobile";
        }
        return StringsKt.isBlank(entrySource) ? "recents_standalone" : eLbhX59K(entrySource);
    }
}
