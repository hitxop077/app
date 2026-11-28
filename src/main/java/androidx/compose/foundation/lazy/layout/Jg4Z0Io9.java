package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Jg4Z0Io9 {
    public static final int eszJ2B0a(JmXmcSi jmXmcSi, Object obj, int i10) {
        int index;
        return (obj == null || jmXmcSi.getItemCount() == 0 || (i10 < jmXmcSi.getItemCount() && Intrinsics.areEqual(obj, jmXmcSi.getKey(i10))) || (index = jmXmcSi.getIndex(obj)) == -1) ? i10 : index;
    }
}
