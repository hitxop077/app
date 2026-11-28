package ximl1q;

import android.graphics.Rect;
import androidx.window.core.GU39Hcg;
import androidx.window.core.JQAVH;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final C2336MY3jR aXYSYCVY = new C2336MY3jR(null);
    public static final String eLbhX59K = MY3jR.class.getSimpleName();
    public final JQAVH eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(SidecarDisplayFeature require) {
            Intrinsics.checkNotNullParameter(require, "$this$require");
            boolean z10 = true;
            if (require.getType() != 1 && require.getType() != 2) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(SidecarDisplayFeature require) {
            Intrinsics.checkNotNullParameter(require, "$this$require");
            boolean z10 = true;
            if (require.getType() == 1 && require.getRect().width() != 0 && require.getRect().height() != 0) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: ximl1q.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2336MY3jR {
        public /* synthetic */ C2336MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY(SidecarDeviceState sidecarDeviceState) {
            Intrinsics.checkNotNullParameter(sidecarDeviceState, "sidecarDeviceState");
            int iEszJ2B0a = eszJ2B0a(sidecarDeviceState);
            if (iEszJ2B0a < 0 || iEszJ2B0a > 4) {
                return 0;
            }
            return iEszJ2B0a;
        }

        public final List eLbhX59K(SidecarWindowLayoutInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            try {
                try {
                    List list = info.displayFeatures;
                    return list == null ? CollectionsKt.emptyList() : list;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    return CollectionsKt.emptyList();
                }
            } catch (NoSuchFieldError unused2) {
                Object objInvoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(info, null);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                return (List) objInvoke;
            }
            return CollectionsKt.emptyList();
        }

        public final int eszJ2B0a(SidecarDeviceState sidecarDeviceState) {
            Intrinsics.checkNotNullParameter(sidecarDeviceState, "sidecarDeviceState");
            try {
                try {
                    return sidecarDeviceState.posture;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    return 0;
                }
            } catch (NoSuchFieldError unused2) {
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                return ((Integer) objInvoke).intValue();
            }
        }

        public final void zDWsfFRp(SidecarDeviceState sidecarDeviceState, int i10) {
            Intrinsics.checkNotNullParameter(sidecarDeviceState, "sidecarDeviceState");
            try {
                try {
                    sidecarDeviceState.posture = i10;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
            } catch (NoSuchFieldError unused2) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i10));
            }
        }

        public C2336MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(SidecarDisplayFeature require) {
            Intrinsics.checkNotNullParameter(require, "$this$require");
            return Boolean.valueOf(require.getRect().left == 0 || require.getRect().top == 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(SidecarDisplayFeature require) {
            Intrinsics.checkNotNullParameter(require, "$this$require");
            return Boolean.valueOf((require.getRect().width() == 0 && require.getRect().height() == 0) ? false : true);
        }
    }

    public MY3jR(JQAVH verificationMode) {
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        this.eszJ2B0a = verificationMode;
    }

    public final boolean aXYSYCVY(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (Intrinsics.areEqual(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return Intrinsics.areEqual(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    public final androidx.window.layout.MY3jR dUI84(SidecarDisplayFeature feature, SidecarDeviceState deviceState) {
        androidx.window.layout.LNd998w.AAnYcst aAnYcstEszJ2B0a;
        androidx.window.layout.RFQ3AA8.AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(deviceState, "deviceState");
        GU39Hcg.MY3jR mY3jR = GU39Hcg.eszJ2B0a;
        String TAG = eLbhX59K;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) GU39Hcg.MY3jR.aXYSYCVY(mY3jR, feature, TAG, this.eszJ2B0a, null, 4, null).eLbhX59K("Type must be either TYPE_FOLD or TYPE_HINGE", AAnYcst.INSTANCE).eLbhX59K("Feature bounds must not be 0", RFQ3AA8.INSTANCE).eLbhX59K("TYPE_FOLD must have 0 area", LNd998w.INSTANCE).eLbhX59K("Feature be pinned to either left or top", N1vNRFSd.INSTANCE).eszJ2B0a();
        if (sidecarDisplayFeature == null) {
            return null;
        }
        int type = sidecarDisplayFeature.getType();
        if (type == 1) {
            aAnYcstEszJ2B0a = androidx.window.layout.LNd998w.AAnYcst.aXYSYCVY.eszJ2B0a();
        } else {
            if (type != 2) {
                return null;
            }
            aAnYcstEszJ2B0a = androidx.window.layout.LNd998w.AAnYcst.aXYSYCVY.aXYSYCVY();
        }
        int iAXYSYCVY = aXYSYCVY.aXYSYCVY(deviceState);
        if (iAXYSYCVY == 0 || iAXYSYCVY == 1) {
            return null;
        }
        if (iAXYSYCVY == 2) {
            aAnYcst = androidx.window.layout.RFQ3AA8.AAnYcst.zDWsfFRp;
        } else {
            if (iAXYSYCVY != 3 && iAXYSYCVY == 4) {
                return null;
            }
            aAnYcst = androidx.window.layout.RFQ3AA8.AAnYcst.eLbhX59K;
        }
        Rect rect = feature.getRect();
        Intrinsics.checkNotNullExpressionValue(rect, "getRect(...)");
        return new androidx.window.layout.LNd998w(new androidx.window.core.AAnYcst(rect), aAnYcstEszJ2B0a, aAnYcst);
    }

    public final boolean eLbhX59K(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!aXYSYCVY((SidecarDisplayFeature) list.get(i10), (SidecarDisplayFeature) list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final boolean eszJ2B0a(SidecarDeviceState sidecarDeviceState, SidecarDeviceState sidecarDeviceState2) {
        if (Intrinsics.areEqual(sidecarDeviceState, sidecarDeviceState2)) {
            return true;
        }
        if (sidecarDeviceState == null || sidecarDeviceState2 == null) {
            return false;
        }
        C2336MY3jR c2336MY3jR = aXYSYCVY;
        return c2336MY3jR.aXYSYCVY(sidecarDeviceState) == c2336MY3jR.aXYSYCVY(sidecarDeviceState2);
    }

    public final androidx.window.layout.JQAVH ivfTYNl(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (sidecarWindowLayoutInfo == null) {
            return new androidx.window.layout.JQAVH(CollectionsKt.emptyList());
        }
        SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
        C2336MY3jR c2336MY3jR = aXYSYCVY;
        c2336MY3jR.zDWsfFRp(sidecarDeviceState, c2336MY3jR.aXYSYCVY(state));
        return new androidx.window.layout.JQAVH(osx7Pl0E(c2336MY3jR.eLbhX59K(sidecarWindowLayoutInfo), sidecarDeviceState));
    }

    public final List osx7Pl0E(List sidecarDisplayFeatures, SidecarDeviceState deviceState) {
        Intrinsics.checkNotNullParameter(sidecarDisplayFeatures, "sidecarDisplayFeatures");
        Intrinsics.checkNotNullParameter(deviceState, "deviceState");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = sidecarDisplayFeatures.iterator();
        while (it2.hasNext()) {
            androidx.window.layout.MY3jR mY3jRDUI84 = dUI84((SidecarDisplayFeature) it2.next(), deviceState);
            if (mY3jRDUI84 != null) {
                arrayList.add(mY3jRDUI84);
            }
        }
        return arrayList;
    }

    public final boolean zDWsfFRp(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarWindowLayoutInfo sidecarWindowLayoutInfo2) {
        if (Intrinsics.areEqual(sidecarWindowLayoutInfo, sidecarWindowLayoutInfo2)) {
            return true;
        }
        if (sidecarWindowLayoutInfo == null || sidecarWindowLayoutInfo2 == null) {
            return false;
        }
        C2336MY3jR c2336MY3jR = aXYSYCVY;
        return eLbhX59K(c2336MY3jR.eLbhX59K(sidecarWindowLayoutInfo), c2336MY3jR.eLbhX59K(sidecarWindowLayoutInfo2));
    }

    public /* synthetic */ MY3jR(JQAVH jqavh, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? JQAVH.QUIET : jqavh);
    }
}
