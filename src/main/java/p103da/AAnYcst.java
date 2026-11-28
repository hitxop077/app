package p103da;

import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends Lambda implements Function1 {
    public static final AAnYcst ihueSqAL = new AAnYcst();

    public AAnYcst() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        Lx1jI lx1jI;
        Params param = (Params) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        String className = param.getAddpar1();
        Intrinsics.checkNotNull(className);
        String methodName = param.getAddpar2();
        Intrinsics.checkNotNull(methodName);
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        List listZDWsfFRp = MY3jR.zDWsfFRp(className, methodName);
        Iterator it2 = listZDWsfFRp.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((GU39Hcg) next).eszJ2B0a());
        GU39Hcg gU39Hcg = (GU39Hcg) next;
        if (gU39Hcg == null && (gU39Hcg = (GU39Hcg) CollectionsKt.firstOrNull(listZDWsfFRp)) == null) {
            lx1jI = new Lx1jI(false, "unresolved", "", "", "");
        } else {
            boolean zEszJ2B0a = gU39Hcg.eszJ2B0a();
            String strELbhX59K = gU39Hcg.eLbhX59K();
            String strName = gU39Hcg.osx7Pl0E.name();
            String strName2 = gU39Hcg.qLLw0g.name();
            String str = gU39Hcg.q1ORKN;
            if (str.length() == 0) {
                str = gU39Hcg.rjljd6i;
            }
            lx1jI = new Lx1jI(zEszJ2B0a, strELbhX59K, strName, strName2, str);
        }
        return TuplesKt.to(param, lx1jI);
    }
}
