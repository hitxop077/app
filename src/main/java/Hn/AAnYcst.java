package Hn;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public Long ivfTYNl;
    public Long zDWsfFRp;
    public final List eszJ2B0a = new ArrayList();
    public final List aXYSYCVY = new ArrayList();
    public final List eLbhX59K = new ArrayList();

    public final List aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final void eLbhX59K(String section, boolean z10) {
        Intrinsics.checkNotNullParameter(section, "section");
        this.aXYSYCVY.add(new N1vNRFSd(section, z10));
    }

    public final RFQ3AA8 eszJ2B0a() {
        return new RFQ3AA8(CollectionsKt.toList(this.eszJ2B0a), CollectionsKt.toList(this.aXYSYCVY), new LNd998w(this.zDWsfFRp, this.ivfTYNl), CollectionsKt.toList(this.eLbhX59K));
    }
}
