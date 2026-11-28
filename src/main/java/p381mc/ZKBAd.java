package p381mc;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZKBAd implements LksRT6 {
    public static final ZKBAd eszJ2B0a = new ZKBAd();

    @Override // p381mc.LksRT6
    public void launchCall(AAnYcst params, Function1 onResult) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        AXWzg4r.eszJ2B0a.aXYSYCVY("NoOpCallingSdkBridge", "launchCall called before the Calling SDK dependency was wired (PAI-44271/PAI-44278)");
        onResult.invoke(new RFQ3AA8.AAnYcst("calling_sdk_not_integrated"));
    }
}
