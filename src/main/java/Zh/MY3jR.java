package Zh;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.passbook.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum MY3jR {
    ADD_TAG(Gyx10a.passbook_tag_add_tag),
    EDIT_TAG(Gyx10a.passbook_tag_edit_tag);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f579id;

    MY3jR(int i10) {
        this.f579id = i10;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.f579id;
    }
}
