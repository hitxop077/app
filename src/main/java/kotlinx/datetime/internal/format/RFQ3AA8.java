package kotlinx.datetime.internal.format;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements O5Z56VT6 {
    public final List aXYSYCVY;
    public final U080F eszJ2B0a;

    public RFQ3AA8(U080F mainFormat, List formats) {
        Intrinsics.checkNotNullParameter(mainFormat, "mainFormat");
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.eszJ2B0a = mainFormat;
        this.aXYSYCVY = formats;
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        List listEmptyList = CollectionsKt.emptyList();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(this.eszJ2B0a.aXYSYCVY());
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            listCreateListBuilder.add(((U080F) it2.next()).aXYSYCVY());
        }
        return new kotlinx.datetime.internal.format.parser.Gyx10a(listEmptyList, CollectionsKt.build(listCreateListBuilder));
    }

    public final List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public p530rb.N1vNRFSd eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "AlternativesParsing(" + this.aXYSYCVY + ')';
    }

    public final U080F zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
