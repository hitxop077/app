package azd8af;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements Iterable, KMappedMarker {
    public final Map njNibPNp;
    public static final AAnYcst vo5p9AUA = new AAnYcst(null);
    public static final Bv3FS gmzPK = new Bv3FS();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Map eszJ2B0a;

        public MY3jR(Bv3FS bv3FS) {
            this.eszJ2B0a = MapsKt.toMutableMap(bv3FS.njNibPNp);
        }

        public final Bv3FS eszJ2B0a() {
            return new Bv3FS(coil.util.RFQ3AA8.aXYSYCVY(this.eszJ2B0a), null);
        }
    }

    public /* synthetic */ Bv3FS(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public final MY3jR dUI84() {
        return new MY3jR(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Bv3FS) && Intrinsics.areEqual(this.njNibPNp, ((Bv3FS) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public final boolean isEmpty() {
        return this.njNibPNp.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map map = this.njNibPNp;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            android.support.v4.media.MY3jR.eszJ2B0a(entry.getValue());
            arrayList.add(TuplesKt.to(str, null));
        }
        return arrayList.iterator();
    }

    public final Map ivfTYNl() {
        if (isEmpty()) {
            return MapsKt.emptyMap();
        }
        Map map = this.njNibPNp;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = map.entrySet().iterator();
        if (!it2.hasNext()) {
            return linkedHashMap;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(((Map.Entry) it2.next()).getValue());
        throw null;
    }

    public final Object qLLw0g(String str) {
        android.support.v4.media.MY3jR.eszJ2B0a(this.njNibPNp.get(str));
        return null;
    }

    public String toString() {
        return "Parameters(entries=" + this.njNibPNp + ')';
    }

    public Bv3FS(Map map) {
        this.njNibPNp = map;
    }

    public Bv3FS() {
        this(MapsKt.emptyMap());
    }
}
