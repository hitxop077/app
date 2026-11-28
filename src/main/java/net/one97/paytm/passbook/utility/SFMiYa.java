package net.one97.paytm.passbook.utility;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    public final void eszJ2B0a(List list, Function1 list2) {
        Intrinsics.checkNotNullParameter(list2, "list");
        List list3 = list;
        if (list3 == null || list3.isEmpty()) {
            return;
        }
        list2.invoke(list);
    }
}
