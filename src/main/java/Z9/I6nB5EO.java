package Z9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class I6nB5EO extends Lambda implements Function1 {
    public static final I6nB5EO ihueSqAL = new I6nB5EO();

    public I6nB5EO() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it2 = (String) obj;
        Intrinsics.checkNotNullParameter(it2, "it");
        return Regex.INSTANCE.escape(it2);
    }
}
