package Ed;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final Dd.AAnYcst eszJ2B0a(LNd998w platformContext) {
        Intrinsics.checkNotNullParameter(platformContext, "platformContext");
        if (platformContext.osx7Pl0E()) {
            return Dd.AAnYcst.eLbhX59K.aXYSYCVY("First launch");
        }
        if (platformContext.zDWsfFRp() || platformContext.ivfTYNl()) {
            return null;
        }
        return Dd.AAnYcst.eLbhX59K.aXYSYCVY("Home not settled and not deeplink launch");
    }
}
