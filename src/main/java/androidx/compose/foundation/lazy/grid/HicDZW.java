package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW implements androidx.compose.foundation.lazy.layout.U080F.MY3jR {
    public final Function2 aXYSYCVY;
    public final Function1 eLbhX59K;
    public final Function1 eszJ2B0a;
    public final Function4 zDWsfFRp;

    public HicDZW(Function1 function1, Function2 function2, Function1 function3, Function4 function4) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = function2;
        this.eLbhX59K = function3;
        this.zDWsfFRp = function4;
    }

    public final Function2 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Function4 eszJ2B0a() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.foundation.lazy.layout.U080F.MY3jR
    public Function1 getKey() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.foundation.lazy.layout.U080F.MY3jR
    public Function1 getType() {
        return this.eLbhX59K;
    }
}
