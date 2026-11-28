package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GU39Hcg implements U080F {
    public final List eszJ2B0a;

    public GU39Hcg(List formats) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.eszJ2B0a = formats;
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        List list = this.eszJ2B0a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((O5Z56VT6) it2.next()).aXYSYCVY());
        }
        return kotlinx.datetime.internal.format.parser.SFMiYa.aXYSYCVY(arrayList);
    }

    public final List eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GU39Hcg) && Intrinsics.areEqual(this.eszJ2B0a, ((GU39Hcg) obj).eszJ2B0a);
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public p530rb.N1vNRFSd eszJ2B0a() {
        List list = this.eszJ2B0a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((O5Z56VT6) it2.next()).eszJ2B0a());
        }
        return arrayList.size() == 1 ? (p530rb.N1vNRFSd) CollectionsKt.single((List) arrayList) : new p530rb.MY3jR(arrayList);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "ConcatenatedFormatStructure(" + CollectionsKt.joinToString$default(this.eszJ2B0a, ", ", null, null, 0, null, null, 62, null) + ')';
    }
}
