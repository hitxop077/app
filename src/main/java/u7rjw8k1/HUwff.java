package u7rjw8k1;

import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HUwff {
    public ANa7XE aXYSYCVY;
    public boolean eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface AAnYcst {
        String value();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    public HUwff() {
        this.eszJ2B0a = null;
    }

    public static final LksRT6 oZ7qYn(HUwff hUwff, FtRxP0tp ftRxP0tp, MY3jR mY3jR, LksRT6 backStackEntry) {
        B7egvu b7egvuOsx7Pl0E;
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        B7egvu b7egvuZDWsfFRp = backStackEntry.zDWsfFRp();
        if (b7egvuZDWsfFRp == null) {
            b7egvuZDWsfFRp = null;
        }
        if (b7egvuZDWsfFRp == null || (b7egvuOsx7Pl0E = hUwff.osx7Pl0E(b7egvuZDWsfFRp, backStackEntry.aXYSYCVY(), ftRxP0tp, mY3jR)) == null) {
            return null;
        }
        return Intrinsics.areEqual(b7egvuOsx7Pl0E, b7egvuZDWsfFRp) ? backStackEntry : hUwff.zDWsfFRp().aXYSYCVY(b7egvuOsx7Pl0E, b7egvuOsx7Pl0E.dUI84(backStackEntry.aXYSYCVY()));
    }

    public static final Unit qLLw0g(PNhZ1c navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.zDWsfFRp(true);
        return Unit.INSTANCE;
    }

    public void dUI84(List entries, final FtRxP0tp ftRxP0tp, final MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator it2 = SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(entries), new Function1(ftRxP0tp, mY3jR) { // from class: u7rjw8k1.OhhnIqrf
            public final /* synthetic */ FtRxP0tp vo5p9AUA;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HUwff.oZ7qYn(this.njNibPNp, this.vo5p9AUA, null, (LksRT6) obj);
            }
        })).iterator();
        while (it2.hasNext()) {
            zDWsfFRp().q1ORKN((LksRT6) it2.next());
        }
    }

    public abstract B7egvu eLbhX59K();

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public B7egvu osx7Pl0E(B7egvu destination, Bundle bundle, FtRxP0tp ftRxP0tp, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return destination;
    }

    public void q1ORKN(Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
    }

    public void rjljd6i(ANa7XE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.aXYSYCVY = state;
        this.eLbhX59K = true;
    }

    public Bundle uTIfLNK0() {
        return null;
    }

    public void uYRSwDm(LksRT6 popUpTo, boolean z10) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        List list = (List) zDWsfFRp().eLbhX59K().getValue();
        if (!list.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        LksRT6 lksRT6 = null;
        while (yxejkub()) {
            lksRT6 = (LksRT6) listIterator.previous();
            if (Intrinsics.areEqual(lksRT6, popUpTo)) {
                break;
            }
        }
        if (lksRT6 != null) {
            zDWsfFRp().rjljd6i(lksRT6, z10);
        }
    }

    public boolean yxejkub() {
        return true;
    }

    public final ANa7XE zDWsfFRp() {
        ANa7XE aNa7XE = this.aXYSYCVY;
        if (aNa7XE != null) {
            return aNa7XE;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public void zPJpxWz(LksRT6 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        B7egvu b7egvuZDWsfFRp = backStackEntry.zDWsfFRp();
        if (b7egvuZDWsfFRp == null) {
            b7egvuZDWsfFRp = null;
        }
        if (b7egvuZDWsfFRp == null) {
            return;
        }
        osx7Pl0E(b7egvuZDWsfFRp, null, VaiTyLF.eszJ2B0a(new Function1() { // from class: u7rjw8k1.MCUSO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HUwff.qLLw0g((PNhZ1c) obj);
            }
        }), null);
        zDWsfFRp().dUI84(backStackEntry);
    }

    public HUwff(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = name;
    }
}
