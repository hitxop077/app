package Z9;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZNtCTIY extends Lambda implements Function2 {
    public static final ZNtCTIY ihueSqAL = new ZNtCTIY();

    public ZNtCTIY() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String tag = (String) obj;
        String message = (String) obj2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogUtil.INSTANCE.getClass();
        return Unit.INSTANCE;
    }
}
