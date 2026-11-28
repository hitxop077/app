package com.paytm.android.pd.tomobile;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final boolean eszJ2B0a(Integer num, String loggedInCustomerId) {
        Intrinsics.checkNotNullParameter(loggedInCustomerId, "loggedInCustomerId");
        if (num != null && num.intValue() >= 1) {
            if (num.intValue() == 100) {
                return true;
            }
            Long longOrNull = StringsKt.toLongOrNull(loggedInCustomerId);
            if ((longOrNull != null ? longOrNull.longValue() : 0L) % ((long) 100) <= num.intValue()) {
                return true;
            }
        }
        return false;
    }
}
