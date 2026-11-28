package androidx.compose.runtime;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Q5YIo implements JmDWKvbs {
    public final Lazy eszJ2B0a;

    public Q5YIo(Function0 function0) {
        this.eszJ2B0a = LazyKt.lazy(function0);
    }

    public final Object aXYSYCVY() {
        return this.eszJ2B0a.getValue();
    }

    @Override // androidx.compose.runtime.JmDWKvbs
    public Object eszJ2B0a(ANa7XE aNa7XE) {
        return aXYSYCVY();
    }
}
