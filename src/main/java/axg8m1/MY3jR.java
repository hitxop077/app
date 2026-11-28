package axg8m1;

import androidx.camera.core.impl.UjGBKKw;
import fvzau.LNd998w;
import fvzau.N1vNRFSd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.B7egvu;
import nuw20tz.BcXKTU;
import nuw20tz.HUwff;
import nuw20tz.IGmZk;
import nuw20tz.Sk4GIh;
import o6e1e5.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements RFQ3AA8 {
    public static final C0751MY3jR aXYSYCVY = new C0751MY3jR(null);
    public final UjGBKKw eszJ2B0a;

    /* JADX INFO: renamed from: axg8m1.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0751MY3jR {
        public /* synthetic */ C0751MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0751MY3jR() {
        }
    }

    public MY3jR(UjGBKKw cameraInfoInternal) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        this.eszJ2B0a = cameraInfoInternal;
    }

    public static /* synthetic */ AAnYcst eLbhX59K(MY3jR mY3jR, IGmZk iGmZk, List list, int i10, List list2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        if ((i11 & 8) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return mY3jR.aXYSYCVY(iGmZk, list, i10, list2);
    }

    public final AAnYcst aXYSYCVY(IGmZk iGmZk, List list, int i10, List list2) {
        if (i10 < list.size()) {
            int i11 = i10 + 1;
            AAnYcst aAnYcstAXYSYCVY = aXYSYCVY(iGmZk, list, i11, CollectionsKt.plus((Collection<? extends Object>) list2, list.get(i10)));
            return aAnYcstAXYSYCVY instanceof AAnYcst.MY3jR ? aAnYcstAXYSYCVY : aXYSYCVY(iGmZk, list, i11, list2);
        }
        Set setPlus = SetsKt.plus(iGmZk.oZ7qYn(), (Iterable) list2);
        BcXKTU.eszJ2B0a("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + setPlus + ", useCases = " + iGmZk.qLLw0g());
        return this.eszJ2B0a.rjljd6i(new knkelhif.AAnYcst(setPlus), iGmZk) ? new AAnYcst.MY3jR(new knkelhif.AAnYcst(setPlus)) : AAnYcst.C0750AAnYcst.eszJ2B0a;
    }

    @Override // axg8m1.RFQ3AA8
    public AAnYcst eszJ2B0a(IGmZk sessionConfig) {
        boolean z10;
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        List listQLLw0g = sessionConfig.qLLw0g();
        Set<j0ovot.AAnYcst> setOZ7qYn = sessionConfig.oZ7qYn();
        List listDUI84 = sessionConfig.dUI84();
        if (setOZ7qYn.isEmpty() && listDUI84.isEmpty()) {
            throw new IllegalArgumentException("Must have at least one required or preferred feature");
        }
        List<Sk4GIh> list = listQLLw0g;
        boolean z11 = list instanceof Collection;
        boolean z12 = false;
        if (!z11 || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                if (((Sk4GIh) it2.next()) instanceof B7egvu) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (!z11 || !list.isEmpty()) {
            for (Sk4GIh sk4GIh : list) {
                if ((sk4GIh instanceof HUwff) || XbU7b.dhljW(sk4GIh)) {
                    z12 = true;
                    break;
                }
            }
        }
        for (Sk4GIh sk4GIh2 : list) {
            if (knkelhif.RFQ3AA8.Companion.eLbhX59K(sk4GIh2) == knkelhif.RFQ3AA8.UNDEFINED) {
                return new AAnYcst.RFQ3AA8(sk4GIh2);
            }
        }
        for (j0ovot.AAnYcst aAnYcst : setOZ7qYn) {
            if (aAnYcst instanceof LNd998w) {
                if (!z10) {
                    return new AAnYcst.LNd998w(knkelhif.RFQ3AA8.IMAGE_CAPTURE.toString(), aAnYcst);
                }
            } else if ((aAnYcst instanceof fvzau.MY3jR) || (aAnYcst instanceof fvzau.RFQ3AA8) || (aAnYcst instanceof N1vNRFSd)) {
                if (!z12) {
                    return new AAnYcst.LNd998w(knkelhif.RFQ3AA8.PREVIEW + " or " + knkelhif.RFQ3AA8.VIDEO_CAPTURE, aAnYcst);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listDUI84) {
            if (((j0ovot.AAnYcst) obj) instanceof LNd998w ? z10 : true) {
                arrayList.add(obj);
            }
        }
        return eLbhX59K(this, sessionConfig, arrayList, 0, null, 12, null);
    }
}
