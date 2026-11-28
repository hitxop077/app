package com.paytm.android.chat.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Jg4Z0Io9 {
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();

    public final boolean eszJ2B0a(Integer num, String customerId) {
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        if (num != null && num.intValue() >= 1) {
            if (num.intValue() == 100) {
                return true;
            }
            Long longOrNull = StringsKt.toLongOrNull(customerId);
            if ((longOrNull != null ? longOrNull.longValue() : 0L) % ((long) 100) <= num.intValue()) {
                return true;
            }
        }
        return false;
    }
}
