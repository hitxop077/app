package giothpj5;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final C1383MY3jR aXYSYCVY = new C1383MY3jR(null);
    public final Map eszJ2B0a = new LinkedHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public static final AAnYcst eLbhX59K = new AAnYcst();

        @Override // giothpj5.MY3jR
        public Object eszJ2B0a(RFQ3AA8 key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }
    }

    /* JADX INFO: renamed from: giothpj5.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1383MY3jR {
        public /* synthetic */ C1383MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1383MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    public final Map aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
    }

    public abstract Object eszJ2B0a(RFQ3AA8 rfq3aa8);

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "CreationExtras(extras=" + this.eszJ2B0a + ')';
    }
}
