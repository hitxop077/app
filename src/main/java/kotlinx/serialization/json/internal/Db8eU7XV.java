package kotlinx.serialization.json.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum Db8eU7XV {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public final char begin;
    public final char end;

    Db8eU7XV(char c10, char c11) {
        this.begin = c10;
        this.end = c11;
    }

    public static EnumEntries<Db8eU7XV> getEntries() {
        return $ENTRIES;
    }
}
