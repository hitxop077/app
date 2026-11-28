package u7rjw8k1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0017\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0011\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lu7rjw8k1/IJQvNt;", "Lu7rjw8k1/HUwff;", "Lu7rjw8k1/Q5YIo;", "Lu7rjw8k1/LzHtV;", "navigatorProvider", "<init>", "(Lu7rjw8k1/LzHtV;)V", "rJCQt16", "()Lu7rjw8k1/Q5YIo;", "", "Lu7rjw8k1/LksRT6;", "entries", "Lu7rjw8k1/FtRxP0tp;", "navOptions", "Lu7rjw8k1/HUwff$MY3jR;", "navigatorExtras", "", "dUI84", "(Ljava/util/List;Lu7rjw8k1/FtRxP0tp;Lu7rjw8k1/HUwff$MY3jR;)V", "entry", "jAM6dcNA", "(Lu7rjw8k1/LksRT6;Lu7rjw8k1/FtRxP0tp;Lu7rjw8k1/HUwff$MY3jR;)V", "zDWsfFRp", "Lu7rjw8k1/LzHtV;", "ivfTYNl", "MY3jR", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@HUwff.AAnYcst("navigation")
public class IJQvNt extends HUwff {

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final LzHtV navigatorProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IJQvNt(LzHtV navigatorProvider) {
        super("navigation");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        this.navigatorProvider = navigatorProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean rtsRj(Ref.ObjectRef objectRef, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t10 = objectRef.element;
        return t10 == 0 || !sw8h7mi.RFQ3AA8.aXYSYCVY(sw8h7mi.RFQ3AA8.eszJ2B0a((Bundle) t10), key);
    }

    @Override // u7rjw8k1.HUwff
    public void dUI84(List entries, FtRxP0tp navOptions, HUwff.MY3jR navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator it2 = entries.iterator();
        while (it2.hasNext()) {
            jAM6dcNA((LksRT6) it2.next(), navOptions, navigatorExtras);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, android.os.Bundle] */
    public final void jAM6dcNA(LksRT6 entry, FtRxP0tp navOptions, HUwff.MY3jR navigatorExtras) {
        Pair[] pairArr;
        B7egvu b7egvuZDWsfFRp = entry.zDWsfFRp();
        Intrinsics.checkNotNull(b7egvuZDWsfFRp, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        Q5YIo q5YIo = (Q5YIo) b7egvuZDWsfFRp;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = entry.aXYSYCVY();
        int iBaBvqf = q5YIo.baBvqf();
        String strZlPyDfl = q5YIo.zlPyDfl();
        if (iBaBvqf == 0 && strZlPyDfl == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + q5YIo.c1pvtY()).toString());
        }
        B7egvu b7egvuAkPTh9t = strZlPyDfl != null ? q5YIo.akPTh9t(strZlPyDfl, false) : (B7egvu) q5YIo.dhljW().ivfTYNl(iBaBvqf);
        if (b7egvuAkPTh9t == null) {
            throw new IllegalArgumentException("navigation destination " + q5YIo.pXVfQS() + " is not a direct child of this NavGraph");
        }
        if (strZlPyDfl != null) {
            if (!Intrinsics.areEqual(strZlPyDfl, b7egvuAkPTh9t.egsKh())) {
                B7egvu.AAnYcst aAnYcstMyMyVU = b7egvuAkPTh9t.myMyVU(strZlPyDfl);
                Bundle bundleDUI84 = aAnYcstMyMyVU != null ? aAnYcstMyMyVU.dUI84() : null;
                if (bundleDUI84 != null && !sw8h7mi.RFQ3AA8.bsO5Vo(sw8h7mi.RFQ3AA8.eszJ2B0a(bundleDUI84))) {
                    Map mapEmptyMap = MapsKt.emptyMap();
                    if (mapEmptyMap.isEmpty()) {
                        pairArr = new Pair[0];
                    } else {
                        ArrayList arrayList = new ArrayList(mapEmptyMap.size());
                        for (Map.Entry entry2 : mapEmptyMap.entrySet()) {
                            arrayList.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                        }
                        pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                    }
                    ?? AXYSYCVY = p4g65ppv.LNd998w.aXYSYCVY((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                    Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(AXYSYCVY);
                    sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a, bundleDUI84);
                    Bundle bundle = (Bundle) objectRef.element;
                    if (bundle != null) {
                        sw8h7mi.Lx1jI.aXYSYCVY(bundleEszJ2B0a, bundle);
                    }
                    objectRef.element = AXYSYCVY;
                }
            }
            if (!b7egvuAkPTh9t.mTWLV().isEmpty()) {
                List listEszJ2B0a = XR9Xco.eszJ2B0a(b7egvuAkPTh9t.mTWLV(), new Function1() { // from class: u7rjw8k1.CuakH3s9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(IJQvNt.rtsRj(objectRef, (String) obj));
                    }
                });
                if (!listEszJ2B0a.isEmpty()) {
                    throw new IllegalArgumentException(("Cannot navigate to startDestination " + b7egvuAkPTh9t + ". Missing required arguments [" + listEszJ2B0a + ']').toString());
                }
            }
        }
        this.navigatorProvider.zDWsfFRp(b7egvuAkPTh9t.wtGiK9b()).dUI84(CollectionsKt.listOf(zDWsfFRp().aXYSYCVY(b7egvuAkPTh9t, b7egvuAkPTh9t.dUI84((Bundle) objectRef.element))), navOptions, navigatorExtras);
    }

    @Override // u7rjw8k1.HUwff
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public Q5YIo eLbhX59K() {
        return new Q5YIo(this);
    }
}
