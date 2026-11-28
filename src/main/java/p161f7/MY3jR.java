package p161f7;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static long aXYSYCVY = 300;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        ONETIME(0),
        PERIODIC(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        AAnYcst(int i10) {
            this.value = i10;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: f7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1366MY3jR {
        SUCCESS,
        CANCELLED,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC1366MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public final long eszJ2B0a() {
        return aXYSYCVY;
    }
}
