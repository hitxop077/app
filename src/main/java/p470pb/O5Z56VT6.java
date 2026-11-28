package p470pb;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final O5Z56VT6 eLbhX59K = new O5Z56VT6(CollectionsKt.listOf((Object[]) new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}));
    public static final O5Z56VT6 zDWsfFRp = new O5Z56VT6(CollectionsKt.listOf((Object[]) new String[]{"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"}));
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1, String.class, "toString", "toString()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return p10.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 eszJ2B0a() {
            return O5Z56VT6.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public O5Z56VT6(List names) {
        Intrinsics.checkNotNullParameter(names, "names");
        this.eszJ2B0a = names;
        if (names.size() != 7) {
            throw new IllegalArgumentException("Day of week names must contain exactly 7 elements");
        }
        Iterator<Integer> it2 = CollectionsKt.getIndices(names).iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            if (((CharSequence) this.eszJ2B0a.get(iNextInt)).length() <= 0) {
                throw new IllegalArgumentException("A day-of-week name can not be empty");
            }
            for (int i10 = 0; i10 < iNextInt; i10++) {
                if (Intrinsics.areEqual(this.eszJ2B0a.get(iNextInt), this.eszJ2B0a.get(i10))) {
                    throw new IllegalArgumentException(("Day-of-week names must be unique, but '" + ((String) this.eszJ2B0a.get(iNextInt)) + "' was repeated").toString());
                }
            }
        }
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof O5Z56VT6) && Intrinsics.areEqual(this.eszJ2B0a, ((O5Z56VT6) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.eszJ2B0a, ", ", "DayOfWeekNames(", ")", 0, null, AAnYcst.INSTANCE, 24, null);
    }
}
