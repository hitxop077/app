package androidx.compose.material3;

import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LzHtV {
    public static final float dUI84;
    public static final float ivfTYNl;
    public static final float osx7Pl0E;
    public static final float zDWsfFRp;
    public static final LzHtV eszJ2B0a = new LzHtV();
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(56);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(280);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.graphics.IDClkQ0, FunctionAdapter {
        public final /* synthetic */ Function0 njNibPNp;

        public MY3jR(Function0 function0) {
            this.njNibPNp = function0;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.compose.ui.graphics.IDClkQ0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.compose.ui.graphics.IDClkQ0
        /* JADX INFO: renamed from: invoke-0d7_KjU */
        public final /* synthetic */ long mo143invoke0d7_KjU() {
            return ((androidx.compose.ui.graphics.ANa7XE) this.njNibPNp.invoke()).sMxPLer();
        }
    }

    static {
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
        zDWsfFRp = fQLLw0g;
        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(2);
        ivfTYNl = fQLLw0g2;
        osx7Pl0E = fQLLw0g;
        dUI84 = fQLLw0g2;
    }

    public static /* synthetic */ androidx.compose.foundation.layout.Q5YIo aXYSYCVY(LzHtV lzHtV, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = androidx.compose.material3.internal.XR9Xco.jAM6dcNA();
        }
        if ((i10 & 2) != 0) {
            f11 = androidx.compose.material3.internal.XR9Xco.rJCQt16();
        }
        if ((i10 & 4) != 0) {
            f12 = androidx.compose.material3.internal.XR9Xco.jAM6dcNA();
        }
        if ((i10 & 8) != 0) {
            f13 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return lzHtV.eszJ2B0a(f10, f11, f12, f13);
    }

    public final androidx.compose.foundation.layout.Q5YIo eszJ2B0a(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.Db8eU7XV.zDWsfFRp(f10, f11, f12, f13);
    }
}
