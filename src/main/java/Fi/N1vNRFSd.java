package Fi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum N1vNRFSd {
    CAMERA_FRONT("Front Camera"),
    CAMERA_BACK("Back Camera"),
    STORAGE("Storage");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String source;

    N1vNRFSd(String str) {
        this.source = str;
    }

    public static EnumEntries<N1vNRFSd> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }
}
