package V4;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AfGFIA implements RNKsLmd {
    public static final List eszJ2B0a = CollectionsKt.listOf((Object[]) new String[]{"lxc", "docker", "waydroid", "redroid", "container"});

    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "EmulatorAdvanced";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String strRjljd6i = UjGBKKw.rjljd6i("/proc/self/cgroup");
        for (String str : eszJ2B0a) {
            if (StringsKt.contains((CharSequence) strRjljd6i, (CharSequence) str, true)) {
                ujGBKKw.zDWsfFRp("EmulatorAdvanced", "Container cgroup namespace detected", str);
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(false);
    }
}
