package p481pm;

import android.os.SystemClock;
import android.util.LruCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum RFQ3AA8 {
    INSTANCE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int DELAY_500_MILLI = 500;
    private final int DELAY_1000_MILLI = 1000;
    private final MY3jR clickTimeStore = new MY3jR();
    private int delay = 1000;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends LruCache {
        public MY3jR() {
            super(20);
        }

        @Override // android.util.LruCache
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z10, String str, Long l10, Long l11) {
            AAnYcst.eszJ2B0a.dUI84(RFQ3AA8.class.getSimpleName() + " cache resized : evicted:" + z10);
            super.entryRemoved(z10, str, l10, l11);
        }
    }

    RFQ3AA8() {
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    private final boolean isViewAlreadyClicked(Object obj) {
        Long l10 = (Long) this.clickTimeStore.get(String.valueOf(obj.hashCode()));
        if (l10 != null) {
            if (SystemClock.elapsedRealtime() - l10.longValue() < this.delay) {
                return true;
            }
            AAnYcst.eszJ2B0a.dUI84(RFQ3AA8.class.getSimpleName() + " removed manually");
            this.clickTimeStore.remove(String.valueOf(obj.hashCode()));
        }
        return false;
    }

    private final void storeLastTimeClick(Object obj) {
        this.clickTimeStore.put(String.valueOf(obj.hashCode()), Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public final void clear() {
        this.clickTimeStore.evictAll();
    }

    public final int getDELAY_1000_MILLI() {
        return this.DELAY_1000_MILLI;
    }

    public final int getDELAY_500_MILLI() {
        return this.DELAY_500_MILLI;
    }

    public final boolean validateIsAlreadyClicked(Object screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.delay = this.DELAY_1000_MILLI;
        if (isViewAlreadyClicked(screenName)) {
            return true;
        }
        storeLastTimeClick(screenName);
        return false;
    }

    public final boolean validateIsAlreadyClicked(Object screenName, int i10) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.delay = i10;
        if (isViewAlreadyClicked(screenName)) {
            return true;
        }
        storeLastTimeClick(screenName);
        return false;
    }
}
