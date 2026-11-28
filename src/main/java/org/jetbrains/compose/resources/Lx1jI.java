package org.jetbrains.compose.resources;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Lx1jI extends Exception {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(String path) {
        super("Missing resource with path: " + path);
        Intrinsics.checkNotNullParameter(path, "path");
    }
}
