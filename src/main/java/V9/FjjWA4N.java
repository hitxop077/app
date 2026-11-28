package V9;

import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FjjWA4N extends Lambda implements Function1 {
    public final /* synthetic */ Set ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FjjWA4N(Set set) {
        super(1);
        this.ihueSqAL = set;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it2 = (String) obj;
        Intrinsics.checkNotNullParameter(it2, "it");
        return Boolean.valueOf(!this.ihueSqAL.contains(it2));
    }
}
