package p524r4;

import com.paytm.android.pd.tobank.states.ComposeList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements JmXmcSi {
    public final CWlPQz9u aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        public MY3jR(String id2, String name, String number) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(number, "number");
            this.eszJ2B0a = id2;
            this.aXYSYCVY = name;
            this.eLbhX59K = number;
            this.zDWsfFRp = com.paytm.android.pd.tomobile.W7Cnq5.zPJpxWz(name);
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "Contact(id=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", number=" + this.eLbhX59K + ")";
        }
    }

    public W7Cnq5(String title, CWlPQz9u state, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a = title;
        this.aXYSYCVY = state;
        this.eLbhX59K = z10;
    }

    public static /* synthetic */ W7Cnq5 aXYSYCVY(W7Cnq5 w7Cnq5, String str, CWlPQz9u cWlPQz9u, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = w7Cnq5.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            cWlPQz9u = w7Cnq5.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            z10 = w7Cnq5.eLbhX59K;
        }
        return w7Cnq5.eszJ2B0a(str, cWlPQz9u, z10);
    }

    public final boolean eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && this.eLbhX59K == w7Cnq5.eLbhX59K;
    }

    public final W7Cnq5 eszJ2B0a(String title, CWlPQz9u state, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(state, "state");
        return new W7Cnq5(title, state, z10);
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "ContactSection(title=" + this.eszJ2B0a + ", state=" + this.aXYSYCVY + ", showPayCta=" + this.eLbhX59K + ")";
    }

    public final CWlPQz9u zDWsfFRp() {
        return this.aXYSYCVY;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final MY3jR osx7Pl0E = new MY3jR(null);
        public final ComposeList aXYSYCVY;
        public final boolean eLbhX59K;
        public final boolean eszJ2B0a;
        public final boolean ivfTYNl;
        public final boolean zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AAnYcst eszJ2B0a() {
                return new AAnYcst(true, com.paytm.android.pd.tobank.states.AAnYcst.eszJ2B0a(new MY3jR[0]), false, false, false, 28, null);
            }

            public MY3jR() {
            }
        }

        public AAnYcst(boolean z10, ComposeList items, boolean z11, boolean z12, boolean z13) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = items;
            this.eLbhX59K = z11;
            this.zDWsfFRp = z12;
            this.ivfTYNl = z13;
        }

        public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, boolean z10, ComposeList composeList, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = aAnYcst.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                composeList = aAnYcst.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                z11 = aAnYcst.eLbhX59K;
            }
            if ((i10 & 8) != 0) {
                z12 = aAnYcst.zDWsfFRp;
            }
            if ((i10 & 16) != 0) {
                z13 = aAnYcst.ivfTYNl;
            }
            boolean z14 = z13;
            boolean z15 = z11;
            return aAnYcst.eszJ2B0a(z10, composeList, z15, z12, z14);
        }

        public final boolean dUI84() {
            return this.ivfTYNl;
        }

        public final boolean eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K && this.zDWsfFRp == aAnYcst.zDWsfFRp && this.ivfTYNl == aAnYcst.ivfTYNl;
        }

        public final AAnYcst eszJ2B0a(boolean z10, ComposeList items, boolean z11, boolean z12, boolean z13) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new AAnYcst(z10, items, z11, z12, z13);
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl);
        }

        public final boolean ivfTYNl() {
            return this.eLbhX59K;
        }

        public final boolean osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "ContactState(hasPermission=" + this.eszJ2B0a + ", items=" + this.aXYSYCVY + ", noResultFound=" + this.eLbhX59K + ", showPrivacyPolicy=" + this.zDWsfFRp + ", isPermissionBlocked=" + this.ivfTYNl + ")";
        }

        public final ComposeList zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public /* synthetic */ AAnYcst(boolean z10, ComposeList composeList, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, composeList, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? true : z12, (i10 & 16) != 0 ? false : z13);
        }
    }
}
