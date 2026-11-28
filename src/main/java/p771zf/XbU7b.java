package p771zf;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public final ArrayDeque aXYSYCVY;
    public boolean eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public N1vNRFSd zDWsfFRp;

    public XbU7b(RFQ3AA8 reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        this.eszJ2B0a = reducer;
        this.aXYSYCVY = new ArrayDeque();
        this.zDWsfFRp = new N1vNRFSd(false, null, null, false, null, false, false, null, false, false, false, false, false, false, null, 32767, null);
    }

    public final N1vNRFSd aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final void eLbhX59K() {
        this.aXYSYCVY.clear();
        this.eLbhX59K = false;
        this.zDWsfFRp = new N1vNRFSd(false, null, null, false, null, false, false, null, false, false, false, false, false, false, null, 32767, null);
    }

    public final List eszJ2B0a(AAnYcst event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.aXYSYCVY.addLast(event);
        if (this.eLbhX59K) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.eLbhX59K = true;
        while (!this.aXYSYCVY.isEmpty()) {
            try {
                RFQ3AA8.MY3jR mY3jRQLLw0g = this.eszJ2B0a.qLLw0g(this.zDWsfFRp, (AAnYcst) this.aXYSYCVY.removeFirst());
                this.zDWsfFRp = mY3jRQLLw0g.aXYSYCVY();
                arrayList.addAll(mY3jRQLLw0g.eszJ2B0a());
            } catch (Throwable th2) {
                this.eLbhX59K = false;
                throw th2;
            }
        }
        this.eLbhX59K = false;
        return arrayList;
    }

    public /* synthetic */ XbU7b(RFQ3AA8 rfq3aa8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new RFQ3AA8() : rfq3aa8);
    }
}
