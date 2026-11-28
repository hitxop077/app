package ltl6b3m;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface N1vNRFSd extends RFQ3AA8, AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR extends List, Collection, KMutableCollection, KMutableList {
        N1vNRFSd build();
    }

    @Override // ltl6b3m.N1vNRFSd
    N1vNRFSd add(int i10, Object obj);

    @Override // java.util.List, ltl6b3m.N1vNRFSd
    N1vNRFSd add(Object obj);

    @Override // java.util.List, ltl6b3m.N1vNRFSd
    N1vNRFSd addAll(Collection collection);

    MY3jR builder();

    N1vNRFSd pRC4y(int i10);

    @Override // java.util.List, ltl6b3m.N1vNRFSd
    N1vNRFSd remove(Object obj);

    @Override // java.util.List, ltl6b3m.N1vNRFSd
    N1vNRFSd removeAll(Collection collection);

    @Override // ltl6b3m.N1vNRFSd
    N1vNRFSd set(int i10, Object obj);

    N1vNRFSd sxIF4R1(Function1 function1);
}
