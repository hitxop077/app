package com.paytm.android.chat.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Bv3FS {
    public static final String eszJ2B0a(String splitId, String description) {
        Intrinsics.checkNotNullParameter(splitId, "splitId");
        Intrinsics.checkNotNullParameter(description, "description");
        return "SplitID " + splitId + " " + description;
    }
}
