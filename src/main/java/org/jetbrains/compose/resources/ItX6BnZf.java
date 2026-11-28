package org.jetbrains.compose.resources;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public enum ItX6BnZf implements Bv3FS {
    LIGHT,
    DARK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ItX6BnZf eszJ2B0a(boolean z10) {
            return z10 ? ItX6BnZf.DARK : ItX6BnZf.LIGHT;
        }

        public MY3jR() {
        }
    }

    public static EnumEntries<ItX6BnZf> getEntries() {
        return $ENTRIES;
    }
}
