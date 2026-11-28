package p021ai.protectt.app.security.main;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Fo9J extends Lambda implements Function0 {
    public static final Fo9J ihueSqAL = new Fo9J();

    public Fo9J() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AppProtecttInteractor.INSTANCE.getCurrentActivity();
    }
}
