package com.paytm.scannerx.usecase;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HicDZW {
    public static final N1vNRFSd eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return new GU39Hcg(contentResolver, Build.VERSION.SDK_INT < 28);
    }
}
