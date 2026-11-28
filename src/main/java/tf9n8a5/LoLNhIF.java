package tf9n8a5;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LoLNhIF extends Lambda implements Function0 {
    public static final LoLNhIF ihueSqAL = new LoLNhIF();

    public LoLNhIF() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Thread.currentThread().stop();
        return Unit.INSTANCE;
    }
}
