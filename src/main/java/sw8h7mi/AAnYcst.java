package sw8h7mi;

import android.os.Bundle;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements XR9Xco {
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public final JQAVH njNibPNp;

    /* JADX INFO: renamed from: sw8h7mi.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C2251AAnYcst implements W7Cnq5.AAnYcst {
        public final Set eszJ2B0a;

        public C2251AAnYcst(W7Cnq5 registry) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            this.eszJ2B0a = new LinkedHashSet();
            registry.eLbhX59K("androidx.savedstate.Restarter", this);
        }

        public final void aXYSYCVY(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.eszJ2B0a.add(className);
        }

        @Override // sw8h7mi.W7Cnq5.AAnYcst
        public Bundle eszJ2B0a() {
            Pair[] pairArr;
            Map mapEmptyMap = MapsKt.emptyMap();
            if (mapEmptyMap.isEmpty()) {
                pairArr = new Pair[0];
            } else {
                ArrayList arrayList = new ArrayList(mapEmptyMap.size());
                for (Map.Entry entry : mapEmptyMap.entrySet()) {
                    arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
                }
                pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            }
            Bundle bundleAXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            Lx1jI.jAM6dcNA(Lx1jI.eszJ2B0a(bundleAXYSYCVY), "classes_to_restore", CollectionsKt.toList(this.eszJ2B0a));
            return bundleAXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(JQAVH owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.njNibPNp = owner;
    }

    public final void eszJ2B0a(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, AAnYcst.class.getClassLoader()).asSubclass(W7Cnq5.MY3jR.class);
            Intrinsics.checkNotNull(clsAsSubclass);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    Intrinsics.checkNotNull(objNewInstance);
                    ((W7Cnq5.MY3jR) objNewInstance).eszJ2B0a(this.njNibPNp);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + str, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + str + " wasn't found", e12);
        }
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != VI3TfJlk.MY3jR.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.getLifecycle().zDWsfFRp(this);
        Bundle bundleEszJ2B0a = this.njNibPNp.getSavedStateRegistry().eszJ2B0a("androidx.savedstate.Restarter");
        if (bundleEszJ2B0a == null) {
            return;
        }
        List listN84TFkA9 = RFQ3AA8.n84TFkA9(RFQ3AA8.eszJ2B0a(bundleEszJ2B0a), "classes_to_restore");
        if (listN84TFkA9 == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator it2 = listN84TFkA9.iterator();
        while (it2.hasNext()) {
            eszJ2B0a((String) it2.next());
        }
    }
}
