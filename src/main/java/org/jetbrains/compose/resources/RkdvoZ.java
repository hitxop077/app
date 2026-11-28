package org.jetbrains.compose.resources;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RkdvoZ extends SFMiYa {
    public final String eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RkdvoZ(String id2, String key, Set items) {
        super(id2, items, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(items, "items");
        this.eLbhX59K = key;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }
}
