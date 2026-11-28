package W3;

import android.view.Choreographer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements LNd998w {
    @Override // W3.LNd998w
    public Choreographer get() {
        Choreographer choreographer = Choreographer.getInstance();
        Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
        return choreographer;
    }
}
