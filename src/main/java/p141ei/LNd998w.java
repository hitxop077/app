package p141ei;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum LNd998w {
    FAILED(1),
    SUCCESS(2),
    PENDING(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    LNd998w(int i10) {
        this.value = i10;
    }

    public static EnumEntries<LNd998w> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
