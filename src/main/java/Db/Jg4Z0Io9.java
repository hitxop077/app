package Db;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Jg4Z0Io9 {
    public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aAnYcst = AAnYcst.zDWsfFRp;
        }
        return eszJ2B0a(aAnYcst, function1);
    }

    public static final AAnYcst eszJ2B0a(AAnYcst from, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        N1vNRFSd n1vNRFSd = new N1vNRFSd(from);
        builderAction.invoke(n1vNRFSd);
        return new JmXmcSi(n1vNRFSd.eszJ2B0a(), n1vNRFSd.aXYSYCVY());
    }
}
