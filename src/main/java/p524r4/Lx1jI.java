package p524r4;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum Lx1jI {
    ALPHABET,
    NUMERIC;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lx1jI eszJ2B0a(Integer num) {
            if (num != null && num.intValue() == 1) {
                return Lx1jI.ALPHABET;
            }
            return (num != null && num.intValue() == 2) ? Lx1jI.NUMERIC : Lx1jI.ALPHABET;
        }

        public MY3jR() {
        }
    }

    public static EnumEntries<Lx1jI> getEntries() {
        return $ENTRIES;
    }
}
