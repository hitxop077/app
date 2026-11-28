package androidx.room.util;

import androidx.collection.Jg4Z0Io9;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class JQAVH {
    public static final void eszJ2B0a(Jg4Z0Io9 map, boolean z10, Function1 fetchBlock) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(fetchBlock, "fetchBlock");
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(999);
        int iMTWLV = map.mTWLV();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iMTWLV) {
            if (z10) {
                jg4Z0Io9.rjljd6i(map.oZ7qYn(i10), map.rJCQt16(i10));
            } else {
                jg4Z0Io9.rjljd6i(map.oZ7qYn(i10), null);
            }
            i10++;
            i11++;
            if (i11 == 999) {
                fetchBlock.invoke(jg4Z0Io9);
                if (!z10) {
                    map.zPJpxWz(jg4Z0Io9);
                }
                jg4Z0Io9.eszJ2B0a();
                i11 = 0;
            }
        }
        if (i11 > 0) {
            fetchBlock.invoke(jg4Z0Io9);
            if (z10) {
                return;
            }
            map.zPJpxWz(jg4Z0Io9);
        }
    }
}
