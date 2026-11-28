package androidx.compose.foundation.pager;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements androidx.compose.foundation.lazy.layout.U080F.MY3jR {
    public final Function4 aXYSYCVY;
    public final Function1 eszJ2B0a;

    public Bv3FS(Function1 function1, Function4 function4) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = function4;
    }

    public final Function4 eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.foundation.lazy.layout.U080F.MY3jR
    public Function1 getKey() {
        return this.eszJ2B0a;
    }
}
