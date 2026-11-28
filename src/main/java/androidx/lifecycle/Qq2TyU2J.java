package androidx.lifecycle;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Qq2TyU2J {
    public final Map eszJ2B0a = new HashMap();

    public boolean eszJ2B0a(String name, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.eszJ2B0a.get(name);
        int iIntValue = num != null ? num.intValue() : 0;
        boolean z10 = (iIntValue & i10) != 0;
        this.eszJ2B0a.put(name, Integer.valueOf(i10 | iIntValue));
        return !z10;
    }
}
