package p590ta;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum XbU7b {
    MONDAY("Mon"),
    TUESDAY("Tue"),
    WEDNESDAY("Wed"),
    THURSDAY("Thu"),
    FRIDAY("Fri"),
    SATURDAY("Sat"),
    SUNDAY("Sun");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(int i10) {
            return XbU7b.getEntries().get(i10);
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
