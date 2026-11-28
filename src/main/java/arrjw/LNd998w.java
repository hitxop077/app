package arrjw;

import Ab.SFMiYa;
import Ab.XbU7b;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p739yb.Gyx10a;
import u7rjw8k1.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final void aXYSYCVY(p739yb.AAnYcst aAnYcst, Map map, Function3 function3) {
        int iIvfTYNl = aAnYcst.getDescriptor().ivfTYNl();
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            String strOsx7Pl0E = aAnYcst.getDescriptor().osx7Pl0E(i10);
            ROakya rOakya = (ROakya) map.get(strOsx7Pl0E);
            if (rOakya == null) {
                throw new IllegalStateException(("Cannot locate NavType for argument [" + strOsx7Pl0E + ']').toString());
            }
            function3.invoke(Integer.valueOf(i10), strOsx7Pl0E, rOakya);
        }
    }

    public static final int eLbhX59K(p739yb.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        int iHashCode = aAnYcst.getDescriptor().oZ7qYn().hashCode();
        int iIvfTYNl = aAnYcst.getDescriptor().ivfTYNl();
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            iHashCode = (iHashCode * 31) + aAnYcst.getDescriptor().osx7Pl0E(i10).hashCode();
        }
        return iHashCode;
    }

    public static final Unit ivfTYNl(Map map, MY3jR mY3jR, int i10, String argName, ROakya navType) {
        Intrinsics.checkNotNullParameter(argName, "argName");
        Intrinsics.checkNotNullParameter(navType, "navType");
        Object obj = map.get(argName);
        Intrinsics.checkNotNull(obj);
        mY3jR.eLbhX59K(i10, argName, navType, (List) obj);
        return Unit.INSTANCE;
    }

    public static final boolean osx7Pl0E(XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        return Intrinsics.areEqual(xbU7b.getKind(), SFMiYa.MY3jR.eszJ2B0a) && xbU7b.isInline() && xbU7b.ivfTYNl() == 1;
    }

    public static final String zDWsfFRp(Object route, Map typeMap) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(typeMap, "typeMap");
        p739yb.AAnYcst aAnYcstEszJ2B0a = Gyx10a.eszJ2B0a(Reflection.getOrCreateKotlinClass(route.getClass()));
        final Map mapF4bPf = new AAnYcst(aAnYcstEszJ2B0a, typeMap).f4bPf(route);
        final MY3jR mY3jR = new MY3jR(aAnYcstEszJ2B0a);
        aXYSYCVY(aAnYcstEszJ2B0a, typeMap, new Function3() { // from class: arrjw.RFQ3AA8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return LNd998w.ivfTYNl(mapF4bPf, mY3jR, ((Integer) obj).intValue(), (String) obj2, (ROakya) obj3);
            }
        });
        return mY3jR.zDWsfFRp();
    }
}
