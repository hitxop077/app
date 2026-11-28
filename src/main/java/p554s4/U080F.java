package p554s4;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum U080F {
    RecPayId("recPayId"),
    CustId("cust id"),
    Mid("mid"),
    AccRefId("accrefid"),
    Vpa("vpa"),
    Mobile("mob no");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    U080F(String str) {
        this.type = str;
    }

    public static EnumEntries<U080F> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
