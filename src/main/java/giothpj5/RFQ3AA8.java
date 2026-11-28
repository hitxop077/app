package giothpj5;

import androidx.lifecycle.KpPYc30;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public final Map eszJ2B0a = new LinkedHashMap();

    public final KpPYc30.RFQ3AA8 aXYSYCVY() {
        return bwv65fs.GU39Hcg.eszJ2B0a.eszJ2B0a(this.eszJ2B0a.values());
    }

    public final void eszJ2B0a(KClass clazz, Function1 initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        if (!this.eszJ2B0a.containsKey(clazz)) {
            this.eszJ2B0a.put(clazz, new XbU7b(clazz, initializer));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + bwv65fs.MY3jR.eszJ2B0a(clazz) + '.').toString());
    }
}
