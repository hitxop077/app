package o13po;

import androidx.datastore.core.LNd998w;
import androidx.datastore.core.N1vNRFSd;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements N1vNRFSd {
    public final Function1 eszJ2B0a;

    public AAnYcst(Function1 produceNewData) {
        Intrinsics.checkNotNullParameter(produceNewData, "produceNewData");
        this.eszJ2B0a = produceNewData;
    }

    @Override // androidx.datastore.core.N1vNRFSd
    public Object eszJ2B0a(LNd998w lNd998w, Continuation continuation) {
        return this.eszJ2B0a.invoke(lNd998w);
    }
}
