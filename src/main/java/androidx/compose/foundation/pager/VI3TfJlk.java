package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.QLaNltKD;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk extends androidx.compose.foundation.lazy.layout.U080F {
    public final Function1 aXYSYCVY;
    public final int eLbhX59K;
    public final Function4 eszJ2B0a;
    public final androidx.compose.foundation.lazy.layout.LNd998w zDWsfFRp;

    public VI3TfJlk(Function4 function4, Function1 function1, int i10) {
        this.eszJ2B0a = function4;
        this.aXYSYCVY = function1;
        this.eLbhX59K = i10;
        QLaNltKD qLaNltKD = new QLaNltKD();
        qLaNltKD.eLbhX59K(i10, new Bv3FS(function1, function4));
        this.zDWsfFRp = qLaNltKD;
    }

    @Override // androidx.compose.foundation.lazy.layout.U080F
    public androidx.compose.foundation.lazy.layout.LNd998w q1ORKN() {
        return this.zDWsfFRp;
    }
}
