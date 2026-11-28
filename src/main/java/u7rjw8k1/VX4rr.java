package u7rjw8k1;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VX4rr {
    public final androidx.navigation.internal.W7Cnq5 aXYSYCVY;
    public Bundle dUI84;
    public final Activity eLbhX59K;
    public final Context eszJ2B0a;
    public Q5YIo ivfTYNl;
    public final List osx7Pl0E;
    public final Intent zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Bundle aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, Bundle bundle) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = bundle;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final Bundle eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public VX4rr(Context context) {
        Intent launchIntentForPackage;
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new androidx.navigation.internal.W7Cnq5(context);
        Activity activity = (Activity) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(context, (Function1<? super Context, ? extends Context>) new Function1() { // from class: u7rjw8k1.ZQB7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VX4rr.eLbhX59K((Context) obj);
            }
        }), new Function1() { // from class: u7rjw8k1.AL02fFI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VX4rr.zDWsfFRp((Context) obj);
            }
        }));
        this.eLbhX59K = activity;
        if (activity != null) {
            launchIntentForPackage = new Intent(context, activity.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.zDWsfFRp = launchIntentForPackage;
        this.osx7Pl0E = new ArrayList();
    }

    public static final Context eLbhX59K(Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ContextWrapper contextWrapper = it2 instanceof ContextWrapper ? (ContextWrapper) it2 : null;
        if (contextWrapper != null) {
            return contextWrapper.getBaseContext();
        }
        return null;
    }

    public static /* synthetic */ VX4rr qLLw0g(VX4rr vX4rr, int i10, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bundle = null;
        }
        return vX4rr.zPJpxWz(i10, bundle);
    }

    public static final Activity zDWsfFRp(Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof Activity) {
            return (Activity) it2;
        }
        return null;
    }

    public final void dUI84() {
        ArrayList arrayList = new ArrayList();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        B7egvu b7egvu = null;
        for (MY3jR mY3jR : this.osx7Pl0E) {
            int iAXYSYCVY = mY3jR.aXYSYCVY();
            Bundle bundleEszJ2B0a = mY3jR.eszJ2B0a();
            B7egvu b7egvuOZ7qYn = oZ7qYn(iAXYSYCVY);
            if (b7egvuOZ7qYn == null) {
                throw new IllegalArgumentException("Navigation destination " + B7egvu.fdmP9GD.zDWsfFRp(this.aXYSYCVY, iAXYSYCVY) + " cannot be found in the navigation graph " + this.ivfTYNl);
            }
            for (int i10 : b7egvuOZ7qYn.qLLw0g(b7egvu)) {
                arrayList.add(Integer.valueOf(i10));
                arrayList2.add(bundleEszJ2B0a);
            }
            b7egvu = b7egvuOZ7qYn;
        }
        this.zDWsfFRp.putExtra("android-support-nav:controller:deepLinkIds", CollectionsKt.toIntArray(arrayList));
        this.zDWsfFRp.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
    }

    public final VX4rr ivfTYNl(int i10, Bundle bundle) {
        this.osx7Pl0E.add(new MY3jR(i10, bundle));
        if (this.ivfTYNl != null) {
            q1ORKN();
        }
        return this;
    }

    public final B7egvu oZ7qYn(int i10) {
        ArrayDeque arrayDeque = new ArrayDeque();
        Q5YIo q5YIo = this.ivfTYNl;
        Intrinsics.checkNotNull(q5YIo);
        arrayDeque.add(q5YIo);
        while (!arrayDeque.isEmpty()) {
            B7egvu b7egvu = (B7egvu) arrayDeque.removeFirst();
            if (b7egvu.eImdmIyv() == i10) {
                return b7egvu;
            }
            if (b7egvu instanceof Q5YIo) {
                Iterator it2 = ((Q5YIo) b7egvu).iterator();
                while (it2.hasNext()) {
                    arrayDeque.add((B7egvu) it2.next());
                }
            }
        }
        return null;
    }

    public final ypmo8tp.GMtmhHQ osx7Pl0E() {
        if (this.ivfTYNl == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        if (this.osx7Pl0E.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        dUI84();
        ypmo8tp.GMtmhHQ gMtmhHQELbhX59K = ypmo8tp.GMtmhHQ.dUI84(this.eszJ2B0a).eLbhX59K(new Intent(this.zDWsfFRp));
        Intrinsics.checkNotNullExpressionValue(gMtmhHQELbhX59K, "addNextIntentWithParentStack(...)");
        int iQ1ORKN = gMtmhHQELbhX59K.q1ORKN();
        for (int i10 = 0; i10 < iQ1ORKN; i10++) {
            Intent intentQLLw0g = gMtmhHQELbhX59K.qLLw0g(i10);
            if (intentQLLw0g != null) {
                intentQLLw0g.putExtra("android-support-nav:controller:deepLinkIntent", this.zDWsfFRp);
            }
        }
        return gMtmhHQELbhX59K;
    }

    public final void q1ORKN() {
        Iterator it2 = this.osx7Pl0E.iterator();
        while (it2.hasNext()) {
            int iAXYSYCVY = ((MY3jR) it2.next()).aXYSYCVY();
            if (oZ7qYn(iAXYSYCVY) == null) {
                throw new IllegalArgumentException("Navigation destination " + B7egvu.fdmP9GD.zDWsfFRp(this.aXYSYCVY, iAXYSYCVY) + " cannot be found in the navigation graph " + this.ivfTYNl);
            }
        }
    }

    public final VX4rr rjljd6i(Bundle bundle) {
        this.dUI84 = bundle;
        this.zDWsfFRp.putExtra("android-support-nav:controller:deepLinkExtras", bundle);
        return this;
    }

    public final VX4rr zPJpxWz(int i10, Bundle bundle) {
        this.osx7Pl0E.clear();
        this.osx7Pl0E.add(new MY3jR(i10, bundle));
        if (this.ivfTYNl != null) {
            q1ORKN();
        }
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VX4rr(EY5bX navController) {
        this(navController.rJCQt16());
        Intrinsics.checkNotNullParameter(navController, "navController");
        this.ivfTYNl = navController.oyaOvpOs();
    }
}
