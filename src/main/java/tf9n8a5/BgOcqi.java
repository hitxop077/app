package tf9n8a5;

import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BgOcqi extends Lambda implements Function0 {
    public static final BgOcqi ihueSqAL = new BgOcqi();

    public BgOcqi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return NativeInteractor.INSTANCE.shredJWT();
    }
}
