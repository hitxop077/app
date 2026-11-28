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
public final class AfGFIA {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final AfGFIA eLbhX59K = new AfGFIA(CollectionsKt.listOf((Object[]) new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"}));
    public static final AfGFIA zDWsfFRp = new AfGFIA(CollectionsKt.listOf((Object[]) new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"}));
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

        public final AfGFIA eszJ2B0a() {
            return AfGFIA.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public AfGFIA(List names) {
        Intrinsics.checkNotNullParameter(names, "names");
        this.eszJ2B0a = names;
        if (names.size() != 12) {
            throw new IllegalArgumentException("Month names must contain exactly 12 elements");
        }
        Iterator<Integer> it2 = CollectionsKt.getIndices(names).iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            if (((CharSequence) this.eszJ2B0a.get(iNextInt)).length() <= 0) {
                throw new IllegalArgumentException("A month name can not be empty");
            }
            for (int i10 = 0; i10 < iNextInt; i10++) {
                if (Intrinsics.areEqual(this.eszJ2B0a.get(iNextInt), this.eszJ2B0a.get(i10))) {
                    throw new IllegalArgumentException(("Month names must be unique, but '" + ((String) this.eszJ2B0a.get(iNextInt)) + "' was repeated").toString());
                }
            }
        }
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AfGFIA) && Intrinsics.areEqual(this.eszJ2B0a, ((AfGFIA) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.eszJ2B0a, ", ", "MonthNames(", ")", 0, null, AAnYcst.INSTANCE, 24, null);
    }
}
