package net.one97.paytm.scanner.utils;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();

    public final boolean eszJ2B0a(Context context, int i10) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        String strMdZSo = p497q7.Lx1jI.mdZSo(context);
        return (strMdZSo == null || (longOrNull = StringsKt.toLongOrNull(strMdZSo)) == null || longOrNull.longValue() % ((long) 100) >= ((long) i10)) ? false : true;
    }
}
