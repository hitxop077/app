package coil3.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        Verbose,
        Debug,
        Info,
        Warn,
        Error;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    void aXYSYCVY(String str, MY3jR mY3jR, String str2, Throwable th2);

    MY3jR eszJ2B0a();
}
