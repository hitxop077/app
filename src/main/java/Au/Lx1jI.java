package Au;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Lx1jI extends Lambda implements Function1 {
    public static final Lx1jI ihueSqAL = new Lx1jI();

    public Lx1jI() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<Pair> list;
        JQAVH result = (JQAVH) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        JQAVH jqavh = XbU7b.eszJ2B0a;
        XbU7b.eszJ2B0a = result;
        synchronized (XbU7b.aXYSYCVY) {
            XbU7b.eLbhX59K = false;
            ArrayList arrayList = XbU7b.zDWsfFRp;
            list = CollectionsKt.toList(arrayList);
            arrayList.clear();
            Unit unit = Unit.INSTANCE;
        }
        for (Pair pair : list) {
            XbU7b.eszJ2B0a(result, (Rule) pair.component1(), (VVpVRy) pair.component2());
        }
        return Unit.INSTANCE;
    }
}
