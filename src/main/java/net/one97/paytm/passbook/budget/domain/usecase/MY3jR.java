package net.one97.paytm.passbook.budget.domain.usecase;

import java.util.Arrays;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public final String eszJ2B0a() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(BgOcqi.eszJ2B0a.eszJ2B0a());
        String str = String.format("%02d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(1))}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
