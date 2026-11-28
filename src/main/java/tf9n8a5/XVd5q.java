package tf9n8a5;

import com.paytm.sprint.sdk.SprintConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XVd5q extends Lambda implements Function0 {
    public static final XVd5q ihueSqAL = new XVd5q();

    public XVd5q() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (O5Z56VT6.rtsRj) {
            O5Z56VT6.rtsRj = false;
            O5Z56VT6.zDWsfFRp(SprintConfig.DEFAULT_CACHE_TIMEOUT);
        }
        return Unit.INSTANCE;
    }
}
