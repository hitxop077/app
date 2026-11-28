package u7rjw8k1;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Ctz0A {
    public static final Ctz0A eszJ2B0a = new Ctz0A();

    public static final EY5bX eLbhX59K(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EY5bX eY5bXZDWsfFRp = eszJ2B0a.zDWsfFRp(view);
        if (eY5bXZDWsfFRp != null) {
            return eY5bXZDWsfFRp;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    public static final View ivfTYNl(View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object parent = it2.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static final void oZ7qYn(View view, EY5bX eY5bX) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag(IvVqPzQ.nav_controller_view_tag, eY5bX);
    }

    public static final EY5bX osx7Pl0E(View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return eszJ2B0a.dUI84(it2);
    }

    public final EY5bX dUI84(View view) {
        Object tag = view.getTag(IvVqPzQ.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (EY5bX) ((WeakReference) tag).get();
        }
        if (tag instanceof EY5bX) {
            return (EY5bX) tag;
        }
        return null;
    }

    public final EY5bX zDWsfFRp(View view) {
        return (EY5bX) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(view, (Function1<? super View, ? extends View>) new Function1() { // from class: u7rjw8k1.ZIAa4n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.ivfTYNl((View) obj);
            }
        }), new Function1() { // from class: u7rjw8k1.FjjWA4N
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Ctz0A.osx7Pl0E((View) obj);
            }
        }));
    }
}
