package p025am;

import android.os.SystemClock;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum MY3jR {
    INSTANCE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final HashMap<String, Long> clickTimeStore = new HashMap<>();

    MY3jR() {
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    private final boolean isViewAlreadyClicked(Object obj) {
        Long l10 = this.clickTimeStore.get(obj.getClass().getName());
        return l10 != null && SystemClock.elapsedRealtime() - l10.longValue() < 1000;
    }

    private final void storeLastTimeClick(Object obj) {
        this.clickTimeStore.put(obj.getClass().getName(), Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public final boolean validateIsAlreadyClicked(Object screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (isViewAlreadyClicked(screenName)) {
            return true;
        }
        storeLastTimeClick(screenName);
        return false;
    }
}
