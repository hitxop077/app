package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XR9Xco {
    public static final Jg4Z0Io9 eszJ2B0a(List predicates) {
        Intrinsics.checkNotNullParameter(predicates, "predicates");
        if (predicates.isEmpty()) {
            return IMpOqqn.eszJ2B0a;
        }
        return predicates.size() == 1 ? (Jg4Z0Io9) CollectionsKt.single(predicates) : new HicDZW(predicates);
    }
}
