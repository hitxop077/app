package p470pb;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r extends Lx1jI {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final List oZ7qYn = CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final List rjljd6i = CollectionsKt.listOf((Object[]) new Integer[]{2, 1, 0, 2, 1, 0, 2, 1, 0});
    public final int ivfTYNl;
    public final int osx7Pl0E;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ AXWzg4r(int i10, int i11, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i12 & 4) != 0 ? oZ7qYn : list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AXWzg4r)) {
            return false;
        }
        AXWzg4r aXWzg4r = (AXWzg4r) obj;
        return this.ivfTYNl == aXWzg4r.ivfTYNl && this.osx7Pl0E == aXWzg4r.osx7Pl0E;
    }

    public int hashCode() {
        return (this.ivfTYNl * 31) + this.osx7Pl0E;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(int i10, int i11, List zerosToAdd) {
        super(UvR31Td.eszJ2B0a.eszJ2B0a(), i10, i11, zerosToAdd);
        Intrinsics.checkNotNullParameter(zerosToAdd, "zerosToAdd");
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
    }
}
