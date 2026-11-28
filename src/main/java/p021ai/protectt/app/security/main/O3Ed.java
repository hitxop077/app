package p021ai.protectt.app.security.main;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O3Ed extends Lambda implements Function1 {
    public static final O3Ed ihueSqAL = new O3Ed();

    public O3Ed() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppProtecttInteractor.INSTANCE.setCurrentActivity((Activity) obj);
        return Unit.INSTANCE;
    }
}
