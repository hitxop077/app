package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class TPlO3 {
    public static final Db8eU7XV aXYSYCVY(Db.AAnYcst aAnYcst, Ab.XbU7b desc) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Ab.VVpVRy kind = desc.getKind();
        if (kind instanceof Ab.LNd998w) {
            return Db8eU7XV.POLY_OBJ;
        }
        if (Intrinsics.areEqual(kind, Ab.SFMiYa.AAnYcst.eszJ2B0a)) {
            return Db8eU7XV.LIST;
        }
        if (!Intrinsics.areEqual(kind, Ab.SFMiYa.RFQ3AA8.eszJ2B0a)) {
            return Db8eU7XV.OBJ;
        }
        Ab.XbU7b xbU7bEszJ2B0a = eszJ2B0a(desc.zDWsfFRp(0), aAnYcst.eszJ2B0a());
        Ab.VVpVRy kind2 = xbU7bEszJ2B0a.getKind();
        if ((kind2 instanceof Ab.N1vNRFSd) || Intrinsics.areEqual(kind2, Ab.VVpVRy.AAnYcst.eszJ2B0a)) {
            return Db8eU7XV.MAP;
        }
        if (aAnYcst.osx7Pl0E().eLbhX59K()) {
            return Db8eU7XV.LIST;
        }
        throw AliKj1I.zDWsfFRp(xbU7bEszJ2B0a);
    }

    public static final Ab.XbU7b eszJ2B0a(Ab.XbU7b xbU7b, Eb.AAnYcst module) {
        Ab.XbU7b xbU7bEszJ2B0a;
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(module, "module");
        if (!Intrinsics.areEqual(xbU7b.getKind(), Ab.VVpVRy.MY3jR.eszJ2B0a)) {
            return xbU7b.isInline() ? eszJ2B0a(xbU7b.zDWsfFRp(0), module) : xbU7b;
        }
        Ab.XbU7b xbU7bAXYSYCVY = Ab.AAnYcst.aXYSYCVY(module, xbU7b);
        return (xbU7bAXYSYCVY == null || (xbU7bEszJ2B0a = eszJ2B0a(xbU7bAXYSYCVY, module)) == null) ? xbU7b : xbU7bEszJ2B0a;
    }
}
