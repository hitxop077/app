package An;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum AAnYcst {
    HEADER_ONLY("header_only"),
    HEADER_AND_BODY("header_and_body");

    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(String fromLabel) {
            Intrinsics.checkNotNullParameter(fromLabel, "fromLabel");
            for (AAnYcst aAnYcst : AAnYcst.values()) {
                if (StringsKt.equals(aAnYcst.getLabel(), fromLabel, true)) {
                    return aAnYcst;
                }
            }
            return null;
        }

        public MY3jR() {
        }
    }

    AAnYcst(String str) {
        this.label = str;
    }

    public static EnumEntries<AAnYcst> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.label;
    }
}
