package p524r4;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum JQAVH {
    CLOSE,
    OPEN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JQAVH eszJ2B0a(Integer num) {
            if (num != null && num.intValue() == 0) {
                return JQAVH.CLOSE;
            }
            return (num != null && num.intValue() == 1) ? JQAVH.OPEN : JQAVH.CLOSE;
        }

        public MY3jR() {
        }
    }

    public static EnumEntries<JQAVH> getEntries() {
        return $ENTRIES;
    }
}
