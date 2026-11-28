package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements androidx.compose.foundation.lazy.layout.U080F.MY3jR {
    public final Function1 aXYSYCVY;
    public final Function4 eLbhX59K;
    public final Function1 eszJ2B0a;

    public JQAVH(Function1 function1, Function1 function2, Function4 function4) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = function2;
        this.eLbhX59K = function4;
    }

    public final Function4 eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.foundation.lazy.layout.U080F.MY3jR
    public Function1 getKey() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.foundation.lazy.layout.U080F.MY3jR
    public Function1 getType() {
        return this.aXYSYCVY;
    }
}
