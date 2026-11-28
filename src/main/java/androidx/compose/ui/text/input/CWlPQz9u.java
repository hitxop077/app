package androidx.compose.ui.text.input;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CWlPQz9u {
    public final long aXYSYCVY;
    public final androidx.compose.ui.text.Kuh1mAB7 eLbhX59K;
    public final androidx.compose.ui.text.LNd998w eszJ2B0a;
    public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(null);
    public static final androidx.compose.runtime.saveable.JQAVH ivfTYNl = androidx.compose.runtime.saveable.Lx1jI.eszJ2B0a(MY3jR.INSTANCE, AAnYcst.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CWlPQz9u invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            androidx.compose.runtime.saveable.JQAVH jqavhOZ7qYn = androidx.compose.ui.text.ZKBAd.oZ7qYn();
            Boolean bool = Boolean.FALSE;
            androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7 = null;
            androidx.compose.ui.text.LNd998w lNd998w = ((!Intrinsics.areEqual(obj2, bool) || (jqavhOZ7qYn instanceof androidx.compose.ui.text.NUIvmoc)) && obj2 != null) ? (androidx.compose.ui.text.LNd998w) jqavhOZ7qYn.aXYSYCVY(obj2) : null;
            Intrinsics.checkNotNull(lNd998w);
            Object obj3 = list.get(1);
            androidx.compose.runtime.saveable.JQAVH jqavhQ1ORKN = androidx.compose.ui.text.ZKBAd.q1ORKN(androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY);
            if ((!Intrinsics.areEqual(obj3, bool) || (jqavhQ1ORKN instanceof androidx.compose.ui.text.NUIvmoc)) && obj3 != null) {
                kuh1mAB7 = (androidx.compose.ui.text.Kuh1mAB7) jqavhQ1ORKN.aXYSYCVY(obj3);
            }
            Intrinsics.checkNotNull(kuh1mAB7);
            return new CWlPQz9u(lNd998w, kuh1mAB7.jAM6dcNA(), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, CWlPQz9u cWlPQz9u) {
            return CollectionsKt.arrayListOf(androidx.compose.ui.text.ZKBAd.eImdmIyv(cWlPQz9u.ivfTYNl(), androidx.compose.ui.text.ZKBAd.oZ7qYn(), bv3FS), androidx.compose.ui.text.ZKBAd.eImdmIyv(androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY(cWlPQz9u.dUI84()), androidx.compose.ui.text.ZKBAd.q1ORKN(androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY), bv3FS));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    public /* synthetic */ CWlPQz9u(androidx.compose.ui.text.LNd998w lNd998w, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, j10, kuh1mAB7);
    }

    public static /* synthetic */ CWlPQz9u eLbhX59K(CWlPQz9u cWlPQz9u, androidx.compose.ui.text.LNd998w lNd998w, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lNd998w = cWlPQz9u.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            j10 = cWlPQz9u.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            kuh1mAB7 = cWlPQz9u.eLbhX59K;
        }
        return cWlPQz9u.eszJ2B0a(lNd998w, j10, kuh1mAB7);
    }

    public static /* synthetic */ CWlPQz9u zDWsfFRp(CWlPQz9u cWlPQz9u, String str, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = cWlPQz9u.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            kuh1mAB7 = cWlPQz9u.eLbhX59K;
        }
        return cWlPQz9u.aXYSYCVY(str, j10, kuh1mAB7);
    }

    public final CWlPQz9u aXYSYCVY(String str, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7) {
        return new CWlPQz9u(new androidx.compose.ui.text.LNd998w(str, null, null, 6, null), j10, kuh1mAB7, (DefaultConstructorMarker) null);
    }

    public final long dUI84() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CWlPQz9u)) {
            return false;
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
        return androidx.compose.ui.text.Kuh1mAB7.dUI84(this.aXYSYCVY, cWlPQz9u.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, cWlPQz9u.eLbhX59K) && Intrinsics.areEqual(this.eszJ2B0a, cWlPQz9u.eszJ2B0a);
    }

    public final CWlPQz9u eszJ2B0a(androidx.compose.ui.text.LNd998w lNd998w, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7) {
        return new CWlPQz9u(lNd998w, j10, kuh1mAB7, (DefaultConstructorMarker) null);
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + androidx.compose.ui.text.Kuh1mAB7.yxejkub(this.aXYSYCVY)) * 31;
        androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7 = this.eLbhX59K;
        return iHashCode + (kuh1mAB7 != null ? androidx.compose.ui.text.Kuh1mAB7.yxejkub(kuh1mAB7.jAM6dcNA()) : 0);
    }

    public final androidx.compose.ui.text.LNd998w ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String oZ7qYn() {
        return this.eszJ2B0a.qLLw0g();
    }

    public final androidx.compose.ui.text.Kuh1mAB7 osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.eszJ2B0a) + "', selection=" + ((Object) androidx.compose.ui.text.Kuh1mAB7.rJCQt16(this.aXYSYCVY)) + ", composition=" + this.eLbhX59K + ')';
    }

    public /* synthetic */ CWlPQz9u(String str, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, kuh1mAB7);
    }

    public CWlPQz9u(androidx.compose.ui.text.LNd998w lNd998w, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = androidx.compose.ui.text.ECK8f.eLbhX59K(j10, 0, oZ7qYn().length());
        this.eLbhX59K = kuh1mAB7 != null ? androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY(androidx.compose.ui.text.ECK8f.eLbhX59K(kuh1mAB7.jAM6dcNA(), 0, oZ7qYn().length())) : null;
    }

    public /* synthetic */ CWlPQz9u(androidx.compose.ui.text.LNd998w lNd998w, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, (i10 & 2) != 0 ? androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a() : j10, (i10 & 4) != 0 ? null : kuh1mAB7, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ CWlPQz9u(String str, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a() : j10, (i10 & 4) != 0 ? null : kuh1mAB7, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CWlPQz9u(String str, long j10, androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(new androidx.compose.ui.text.LNd998w(str, null, null, 6, defaultConstructorMarker), j10, kuh1mAB7, defaultConstructorMarker);
    }
}
