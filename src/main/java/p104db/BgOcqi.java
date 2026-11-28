package p104db;

import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BgOcqi {
    public static final BgOcqi eLbhX59K = new BgOcqi(MapsKt.emptyMap(), SetsKt.emptySet());
    public final Set aXYSYCVY;
    public final Map eszJ2B0a;

    public BgOcqi(Map findingsByPackage, Set pkgsWithEnabledService) {
        Intrinsics.checkNotNullParameter(findingsByPackage, "findingsByPackage");
        Intrinsics.checkNotNullParameter(pkgsWithEnabledService, "pkgsWithEnabledService");
        this.eszJ2B0a = findingsByPackage;
        this.aXYSYCVY = pkgsWithEnabledService;
    }
}
