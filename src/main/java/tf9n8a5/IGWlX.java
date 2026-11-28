package tf9n8a5;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IGWlX extends Lambda implements Function1 {
    public static final IGWlX ihueSqAL = new IGWlX();

    public IGWlX() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair it2 = (Pair) obj;
        Intrinsics.checkNotNullParameter(it2, "it");
        return (CharSequence) it2.getSecond();
    }
}
