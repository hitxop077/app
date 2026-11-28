package eu;

import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public enum MY3jR {
    ZERO,
    ONE,
    TWO,
    FEW,
    MANY,
    OTHER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final C1356MY3jR Companion = new C1356MY3jR(null);

    /* JADX INFO: renamed from: eu.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1356MY3jR {
        public /* synthetic */ C1356MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(String name) {
            MY3jR next;
            Intrinsics.checkNotNullParameter(name, "name");
            Iterator<MY3jR> it2 = MY3jR.getEntries().iterator();
            while (it2.hasNext()) {
                next = it2.next();
                if (StringsKt.equals(next.name(), name, true)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public C1356MY3jR() {
        }
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }
}
