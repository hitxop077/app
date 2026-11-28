package p524r4;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum XbU7b {
    ALLOW_CONTACT_ACCESS("Allow Contact Access"),
    GO_TO_SETTINGS("Go to Settings");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(boolean z10) {
            return z10 ? XbU7b.GO_TO_SETTINGS : XbU7b.ALLOW_CONTACT_ACCESS;
        }

        public MY3jR() {
        }
    }

    XbU7b(String str) {
        this.value = str;
    }

    public static EnumEntries<XbU7b> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
