package com.paytm.android.pd.tomobilenew.usecase;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Map aXYSYCVY = new LinkedHashMap();
    public static final int eLbhX59K = 8;

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.usecase.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1145MY3jR {
        TO_MOBILE,
        CONTACTS_PAGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC1145MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public final synchronized boolean eszJ2B0a(EnumC1145MY3jR surface, int i10) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (i10 == 0) {
            return false;
        }
        Map map = aXYSYCVY;
        Integer num = (Integer) map.get(surface);
        int iIntValue = num != null ? num.intValue() : 0;
        if (i10 > 0 && iIntValue >= i10) {
            return false;
        }
        map.put(surface, Integer.valueOf(iIntValue + 1));
        return true;
    }
}
