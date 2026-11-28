package Y2;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final int aXYSYCVY;
    public final List eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW eszJ2B0a() {
            return new HicDZW(false, 0, null, null, false, 31, null);
        }

        public MY3jR() {
        }
    }

    public HicDZW(boolean z10, int i10, List list, String str, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = list;
        this.zDWsfFRp = str;
        this.ivfTYNl = z11;
    }

    public static /* synthetic */ HicDZW aXYSYCVY(HicDZW hicDZW, boolean z10, int i10, List list, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = hicDZW.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            i10 = hicDZW.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            list = hicDZW.eLbhX59K;
        }
        if ((i11 & 8) != 0) {
            str = hicDZW.zDWsfFRp;
        }
        if ((i11 & 16) != 0) {
            z11 = hicDZW.ivfTYNl;
        }
        boolean z12 = z11;
        List list2 = list;
        return hicDZW.eszJ2B0a(z10, i10, list2, str, z12);
    }

    public final boolean dUI84() {
        return this.eszJ2B0a;
    }

    public final List eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return this.eszJ2B0a == hicDZW.eszJ2B0a && this.aXYSYCVY == hicDZW.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, hicDZW.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, hicDZW.zDWsfFRp) && this.ivfTYNl == hicDZW.ivfTYNl;
    }

    public final HicDZW eszJ2B0a(boolean z10, int i10, List contacts, String query, boolean z11) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(query, "query");
        return new HicDZW(z10, i10, contacts, query, z11);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + Boolean.hashCode(this.ivfTYNl);
    }

    public final int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final boolean osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "ContactSearchState(isLoading=" + this.eszJ2B0a + ", scrollPosition=" + this.aXYSYCVY + ", contacts=" + this.eLbhX59K + ", query=" + this.zDWsfFRp + ", showContactAccessBanner=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public /* synthetic */ HicDZW(boolean z10, int i10, List list, String str, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? CollectionsKt.emptyList() : list, (i11 & 8) != 0 ? "" : str, (i11 & 16) != 0 ? false : z11);
    }
}
