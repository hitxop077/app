package p269io.ktor.client.plugins.api;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {
    public static final AAnYcst aXYSYCVY(String name, Function0 createConfiguration, Function1 body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createConfiguration, "createConfiguration");
        Intrinsics.checkNotNullParameter(body, "body");
        return new N1vNRFSd(name, createConfiguration, body);
    }

    public static final AAnYcst eLbhX59K(String name, Function1 body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        return aXYSYCVY(name, new Function0() { // from class: io.ktor.client.plugins.api.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.zDWsfFRp();
            }
        }, body);
    }

    public static final Unit zDWsfFRp() {
        return Unit.INSTANCE;
    }
}
