package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface QLaNltKD extends NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
    }

    static /* synthetic */ O0DWnU fJF5ikJ(QLaNltKD qLaNltKD, int i10, int i11, Map map, Function1 function1, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i12 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return qLaNltKD.qTUhfZ(i10, i11, map, function1);
    }

    O0DWnU i8UtiT(int i10, int i11, Map map, Function1 function1, Function1 function2);

    default O0DWnU qTUhfZ(int i10, int i11, Map map, Function1 function1) {
        return i8UtiT(i10, i11, map, null, function1);
    }
}
