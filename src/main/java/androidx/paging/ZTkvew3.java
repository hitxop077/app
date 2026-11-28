package androidx.paging;

import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZTkvew3 {
    public final Integer aXYSYCVY;
    public final YcaGN eLbhX59K;
    public final List eszJ2B0a;
    public final int zDWsfFRp;

    public ZTkvew3(List pages, Integer num, YcaGN config, int i10) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(config, "config");
        this.eszJ2B0a = pages;
        this.aXYSYCVY = num;
        this.eLbhX59K = config;
        this.zDWsfFRp = i10;
    }

    public final YcaGN aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final List eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ZTkvew3)) {
            return false;
        }
        ZTkvew3 zTkvew3 = (ZTkvew3) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, zTkvew3.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, zTkvew3.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, zTkvew3.eLbhX59K) && this.zDWsfFRp == zTkvew3.zDWsfFRp;
    }

    public final Integer eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode();
        Integer num = this.aXYSYCVY;
        return iHashCode + (num != null ? num.hashCode() : 0) + this.eLbhX59K.hashCode() + Integer.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "PagingState(pages=" + this.eszJ2B0a + ", anchorPosition=" + this.aXYSYCVY + ", config=" + this.eLbhX59K + ", leadingPlaceholderCount=" + this.zDWsfFRp + ')';
    }

    public final Object zDWsfFRp() {
        Object objPrevious;
        List listELbhX59K;
        List list = this.eszJ2B0a;
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((ECK8f.AAnYcst.RFQ3AA8) objPrevious).eLbhX59K().isEmpty());
        ECK8f.AAnYcst.RFQ3AA8 rfq3aa8 = (ECK8f.AAnYcst.RFQ3AA8) objPrevious;
        if (rfq3aa8 == null || (listELbhX59K = rfq3aa8.eLbhX59K()) == null) {
            return null;
        }
        return CollectionsKt.lastOrNull(listELbhX59K);
    }
}
