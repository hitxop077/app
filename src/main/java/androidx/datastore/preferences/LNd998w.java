package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.IMpOqqn;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(InputStream input) throws androidx.datastore.core.LNd998w {
            Intrinsics.checkNotNullParameter(input, "input");
            try {
                XbU7b xbU7bGOqrBax = XbU7b.gOqrBax(input);
                Intrinsics.checkNotNullExpressionValue(xbU7bGOqrBax, "{\n                Prefer…From(input)\n            }");
                return xbU7bGOqrBax;
            } catch (IMpOqqn e10) {
                throw new androidx.datastore.core.LNd998w("Unable to parse preferences proto.", e10);
            }
        }

        public MY3jR() {
        }
    }
}
