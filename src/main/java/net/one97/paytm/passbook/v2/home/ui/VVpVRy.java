package net.one97.paytm.passbook.v2.home.ui;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy {
    public final boolean aXYSYCVY;
    public final Function1 dUI84;
    public final List eLbhX59K;
    public final boolean eszJ2B0a;
    public final Function2 ivfTYNl;
    public final Function1 oZ7qYn;
    public final Function1 osx7Pl0E;
    public final Function0 rjljd6i;
    public final p658vi.LNd998w zDWsfFRp;

    public VVpVRy(boolean z10, boolean z11, List list, p658vi.LNd998w lNd998w, Function2 function2, Function1 function1, Function1 refreshNeeded, Function1 animateSound, Function0 scrollToTop) {
        Intrinsics.checkNotNullParameter(refreshNeeded, "refreshNeeded");
        Intrinsics.checkNotNullParameter(animateSound, "animateSound");
        Intrinsics.checkNotNullParameter(scrollToTop, "scrollToTop");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = list;
        this.zDWsfFRp = lNd998w;
        this.ivfTYNl = function2;
        this.osx7Pl0E = function1;
        this.dUI84 = refreshNeeded;
        this.oZ7qYn = animateSound;
        this.rjljd6i = scrollToTop;
    }

    public static final Unit ivfTYNl(boolean z10) {
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E() {
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(boolean z10) {
        return Unit.INSTANCE;
    }

    public final Function1 dUI84() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return this.eszJ2B0a == vVpVRy.eszJ2B0a && this.aXYSYCVY == vVpVRy.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, vVpVRy.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, vVpVRy.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, vVpVRy.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, vVpVRy.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, vVpVRy.dUI84) && Intrinsics.areEqual(this.oZ7qYn, vVpVRy.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, vVpVRy.rjljd6i);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31;
        List list = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        p658vi.LNd998w lNd998w = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31;
        Function2 function2 = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1 function1 = this.osx7Pl0E;
        return ((((((iHashCode4 + (function1 != null ? function1.hashCode() : 0)) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode();
    }

    public final List oZ7qYn() {
        return this.eLbhX59K;
    }

    public final Function1 q1ORKN() {
        return this.dUI84;
    }

    public final Function1 qLLw0g() {
        return this.osx7Pl0E;
    }

    public final Function2 rjljd6i() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "PassbookAccountUIState(isLoading=" + this.eszJ2B0a + ", isRenderedFromProfileCache=" + this.aXYSYCVY + ", categoriesWithTab=" + this.eLbhX59K + ", error=" + this.zDWsfFRp + ", checkBalanceClicked=" + this.ivfTYNl + ", onAutoFetchBalance=" + this.osx7Pl0E + ", refreshNeeded=" + this.dUI84 + ", animateSound=" + this.oZ7qYn + ", scrollToTop=" + this.rjljd6i + ")";
    }

    public final boolean uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final boolean uYRSwDm() {
        return this.aXYSYCVY;
    }

    public final p658vi.LNd998w zPJpxWz() {
        return this.zDWsfFRp;
    }

    public /* synthetic */ VVpVRy(boolean z10, boolean z11, List list, p658vi.LNd998w lNd998w, Function2 function2, Function1 function1, Function1 function3, Function1 function4, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : lNd998w, (i10 & 16) != 0 ? null : function2, (i10 & 32) != 0 ? null : function1, (i10 & 64) != 0 ? new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.zDWsfFRp(((Boolean) obj).booleanValue());
            }
        } : function3, (i10 & 128) != 0 ? new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.ivfTYNl(((Boolean) obj).booleanValue());
            }
        } : function4, (i10 & 256) != 0 ? new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VVpVRy.osx7Pl0E();
            }
        } : function0);
    }
}
