package Ab;

import Cb.ZIAa4n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static final XbU7b aXYSYCVY(Eb.AAnYcst aAnYcst, XbU7b descriptor) {
        p739yb.AAnYcst aAnYcstELbhX59K;
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        KClass kClassEszJ2B0a = eszJ2B0a(descriptor);
        if (kClassEszJ2B0a == null || (aAnYcstELbhX59K = Eb.AAnYcst.eLbhX59K(aAnYcst, kClassEszJ2B0a, null, 2, null)) == null) {
            return null;
        }
        return aAnYcstELbhX59K.getDescriptor();
    }

    public static final XbU7b eLbhX59K(XbU7b xbU7b, KClass context) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return new RFQ3AA8(xbU7b, context);
    }

    public static final KClass eszJ2B0a(XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        if (xbU7b instanceof RFQ3AA8) {
            return ((RFQ3AA8) xbU7b).aXYSYCVY;
        }
        if (xbU7b instanceof ZIAa4n) {
            return eszJ2B0a(((ZIAa4n) xbU7b).zPJpxWz());
        }
        return null;
    }
}
