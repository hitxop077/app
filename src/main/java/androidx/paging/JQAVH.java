package androidx.paging;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public final H8UuVVi aXYSYCVY;
    public final H8UuVVi eLbhX59K;
    public final H8UuVVi eszJ2B0a;
    public final LksRT6 ivfTYNl;
    public final LksRT6 zDWsfFRp;

    public JQAVH(H8UuVVi refresh, H8UuVVi prepend, H8UuVVi append, LksRT6 source, LksRT6 lksRT6) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        Intrinsics.checkNotNullParameter(source, "source");
        this.eszJ2B0a = refresh;
        this.aXYSYCVY = prepend;
        this.eLbhX59K = append;
        this.zDWsfFRp = source;
        this.ivfTYNl = lksRT6;
    }

    public final LksRT6 aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final H8UuVVi eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(JQAVH.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.paging.CombinedLoadStates");
        JQAVH jqavh = (JQAVH) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jqavh.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, jqavh.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, jqavh.ivfTYNl);
    }

    public final H8UuVVi eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
        LksRT6 lksRT6 = this.ivfTYNl;
        return iHashCode + (lksRT6 != null ? lksRT6.hashCode() : 0);
    }

    public final LksRT6 ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "CombinedLoadStates(refresh=" + this.eszJ2B0a + ", prepend=" + this.aXYSYCVY + ", append=" + this.eLbhX59K + ", source=" + this.zDWsfFRp + ", mediator=" + this.ivfTYNl + ')';
    }

    public final H8UuVVi zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ JQAVH(H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2, H8UuVVi h8UuVVi3, LksRT6 lksRT6, LksRT6 lksRT7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(h8UuVVi, h8UuVVi2, h8UuVVi3, lksRT6, (i10 & 16) != 0 ? null : lksRT7);
    }
}
