package p524r4;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum GU39Hcg {
    ALL(""),
    RECENTS_ONLY(SFMiYa.PREF_RECENTS),
    CONTACTS_ONLY("contacts");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg eszJ2B0a(String str) {
            GU39Hcg gU39Hcg = GU39Hcg.RECENTS_ONLY;
            if (Intrinsics.areEqual(str, gU39Hcg.getValue())) {
                return gU39Hcg;
            }
            GU39Hcg gU39Hcg2 = GU39Hcg.CONTACTS_ONLY;
            return Intrinsics.areEqual(str, gU39Hcg2.getValue()) ? gU39Hcg2 : GU39Hcg.ALL;
        }

        public MY3jR() {
        }
    }

    GU39Hcg(String str) {
        this.value = str;
    }

    public static EnumEntries<GU39Hcg> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
