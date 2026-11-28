package arrjw;

import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import u7rjw8k1.ROakya;
import u7rjw8k1.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public String eLbhX59K;
    public final p739yb.AAnYcst eszJ2B0a;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[EnumC0747MY3jR.values().length];
            try {
                iArr[EnumC0747MY3jR.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0747MY3jR.QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: arrjw.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC0747MY3jR {
        PATH,
        QUERY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC0747MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public MY3jR(p739yb.AAnYcst serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.eLbhX59K = "";
        this.zDWsfFRp = "";
        this.eszJ2B0a = serializer;
        this.aXYSYCVY = serializer.getDescriptor().oZ7qYn();
    }

    public final void aXYSYCVY(String str, String str2) {
        this.zDWsfFRp += (this.zDWsfFRp.length() == 0 ? "?" : "&") + str + '=' + str2;
    }

    public final void eLbhX59K(int i10, String name, ROakya type, List value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        int i11 = AAnYcst.eszJ2B0a[ivfTYNl(i10, type).ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Iterator it2 = value.iterator();
            while (it2.hasNext()) {
                aXYSYCVY(name, (String) it2.next());
            }
            return;
        }
        if (value.size() == 1) {
            eszJ2B0a((String) CollectionsKt.first(value));
            return;
        }
        throw new IllegalArgumentException(("Expected one value for argument " + name + ", found " + value.size() + "values instead.").toString());
    }

    public final void eszJ2B0a(String str) {
        this.eLbhX59K += '/' + str;
    }

    public final EnumC0747MY3jR ivfTYNl(int i10, ROakya rOakya) {
        return ((rOakya instanceof W7Cnq5) || this.eszJ2B0a.getDescriptor().rjljd6i(i10)) ? EnumC0747MY3jR.QUERY : EnumC0747MY3jR.PATH;
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY + this.eLbhX59K + this.zDWsfFRp;
    }
}
