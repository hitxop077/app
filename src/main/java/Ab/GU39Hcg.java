package Ab;

import Cb.PNhZ1c;
import Cb.TPlO3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg implements XbU7b, Cb.Bv3FS {
    public final VVpVRy aXYSYCVY;
    public final XbU7b[] dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final Set ivfTYNl;
    public final List[] oZ7qYn;
    public final String[] osx7Pl0E;
    public final Lazy q1ORKN;
    public final XbU7b[] qLLw0g;
    public final boolean[] rjljd6i;
    public final List zDWsfFRp;
    public final Map zPJpxWz;

    public GU39Hcg(String serialName, VVpVRy kind, int i10, List typeParameters, MY3jR builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.eszJ2B0a = serialName;
        this.aXYSYCVY = kind;
        this.eLbhX59K = i10;
        this.zDWsfFRp = builder.eLbhX59K();
        this.ivfTYNl = CollectionsKt.toHashSet(builder.osx7Pl0E());
        String[] strArr = (String[]) builder.osx7Pl0E().toArray(new String[0]);
        this.osx7Pl0E = strArr;
        this.dUI84 = TPlO3.aXYSYCVY(builder.ivfTYNl());
        this.oZ7qYn = (List[]) builder.zDWsfFRp().toArray(new List[0]);
        this.rjljd6i = CollectionsKt.toBooleanArray(builder.dUI84());
        Iterable<IndexedValue> iterableWithIndex = ArraysKt.withIndex(strArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10));
        for (IndexedValue indexedValue : iterableWithIndex) {
            arrayList.add(TuplesKt.to(indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex())));
        }
        this.zPJpxWz = MapsKt.toMap(arrayList);
        this.qLLw0g = TPlO3.aXYSYCVY(typeParameters);
        this.q1ORKN = LazyKt.lazy(new Function0() { // from class: Ab.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(GU39Hcg.qLLw0g(this.njNibPNp));
            }
        });
    }

    public static final int qLLw0g(GU39Hcg gU39Hcg) {
        return PNhZ1c.aXYSYCVY(gU39Hcg, gU39Hcg.qLLw0g);
    }

    @Override // Ab.XbU7b
    public List dUI84(int i10) {
        return this.oZ7qYn[i10];
    }

    @Override // Ab.XbU7b
    public int eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = (Integer) this.zPJpxWz.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        if (!Intrinsics.areEqual(oZ7qYn(), xbU7b.oZ7qYn()) || !Arrays.equals(this.qLLw0g, ((GU39Hcg) obj).qLLw0g) || ivfTYNl() != xbU7b.ivfTYNl()) {
            return false;
        }
        int iIvfTYNl = ivfTYNl();
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            if (!Intrinsics.areEqual(zDWsfFRp(i10).oZ7qYn(), xbU7b.zDWsfFRp(i10).oZ7qYn()) || !Intrinsics.areEqual(zDWsfFRp(i10).getKind(), xbU7b.zDWsfFRp(i10).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // Cb.Bv3FS
    public Set eszJ2B0a() {
        return this.ivfTYNl;
    }

    @Override // Ab.XbU7b
    public List getAnnotations() {
        return this.zDWsfFRp;
    }

    @Override // Ab.XbU7b
    public VVpVRy getKind() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return q1ORKN();
    }

    @Override // Ab.XbU7b
    public int ivfTYNl() {
        return this.eLbhX59K;
    }

    @Override // Ab.XbU7b
    public String oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // Ab.XbU7b
    public String osx7Pl0E(int i10) {
        return this.osx7Pl0E[i10];
    }

    public final int q1ORKN() {
        return ((Number) this.q1ORKN.getValue()).intValue();
    }

    @Override // Ab.XbU7b
    public boolean rjljd6i(int i10) {
        return this.rjljd6i[i10];
    }

    public String toString() {
        return PNhZ1c.eLbhX59K(this);
    }

    @Override // Ab.XbU7b
    public XbU7b zDWsfFRp(int i10) {
        return this.dUI84[i10];
    }
}
