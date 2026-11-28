package p524r4;

import com.paytm.android.pd.tobank.states.AAnYcst;
import com.paytm.android.pd.tobank.states.ComposeList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class NUIvmoc implements JmXmcSi {
    public final CWlPQz9u aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final C2215MY3jR aXYSYCVY = new C2215MY3jR(null);
        public final ComposeList eszJ2B0a;

        /* JADX INFO: renamed from: r4.NUIvmoc$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2215MY3jR {
            public /* synthetic */ C2215MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MY3jR eszJ2B0a() {
                return new MY3jR(AAnYcst.eszJ2B0a(new p098d4.AAnYcst[0]));
            }

            public C2215MY3jR() {
            }
        }

        public MY3jR(ComposeList items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.eszJ2B0a = items;
        }

        public final ComposeList aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final MY3jR eszJ2B0a(ComposeList items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new MY3jR(items);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "RecentState(items=" + this.eszJ2B0a + ")";
        }
    }

    public NUIvmoc(String title, CWlPQz9u state, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a = title;
        this.aXYSYCVY = state;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
    }

    public static /* synthetic */ NUIvmoc aXYSYCVY(NUIvmoc nUIvmoc, String str, CWlPQz9u cWlPQz9u, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nUIvmoc.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            cWlPQz9u = nUIvmoc.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = nUIvmoc.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            z11 = nUIvmoc.zDWsfFRp;
        }
        return nUIvmoc.eszJ2B0a(str, cWlPQz9u, z10, z11);
    }

    public final boolean eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && this.eLbhX59K == nUIvmoc.eLbhX59K && this.zDWsfFRp == nUIvmoc.zDWsfFRp;
    }

    public final NUIvmoc eszJ2B0a(String title, CWlPQz9u state, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        return new NUIvmoc(title, state, z10, z11);
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "RecentSection(title=" + this.eszJ2B0a + ", state=" + this.aXYSYCVY + ", showPayCta=" + this.eLbhX59K + ", isLongPressEnabled=" + this.zDWsfFRp + ")";
    }

    public final CWlPQz9u zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
