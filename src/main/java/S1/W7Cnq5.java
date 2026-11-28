package S1;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum W7Cnq5 {
    SF("sf"),
    UNKNOWN(SDKConstants.UNKNOWN);

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
        public final W7Cnq5 eszJ2B0a(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            for (W7Cnq5 w7Cnq5 : W7Cnq5.values()) {
                if (Intrinsics.areEqual(w7Cnq5.getValue(), value)) {
                    if (w7Cnq5 == null) {
                        return W7Cnq5.UNKNOWN;
                    }
                    return w7Cnq5;
                }
            }
            w7Cnq5 = null;
            if (w7Cnq5 == null) {
                return W7Cnq5.UNKNOWN;
            }
            return w7Cnq5;
        }

        public MY3jR() {
        }
    }

    W7Cnq5(String str) {
        this.value = str;
    }

    public static EnumEntries<W7Cnq5> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
