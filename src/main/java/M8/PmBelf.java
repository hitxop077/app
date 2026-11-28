package M8;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PmBelf extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.constraintlayout.compose.XR9Xco f350a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PmBelf(androidx.constraintlayout.compose.XR9Xco xR9Xco) {
        super(1);
        this.f350a = xR9Xco;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.ui.semantics.XR9Xco semantics = (androidx.compose.ui.semantics.XR9Xco) obj;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.constraintlayout.compose.LksRT6.eszJ2B0a(semantics, this.f350a);
        return Unit.INSTANCE;
    }
}
