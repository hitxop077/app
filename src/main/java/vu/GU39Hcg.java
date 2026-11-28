package vu;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg extends Lambda implements Function0 {
    public final /* synthetic */ Context ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(Context context) {
        super(0);
        this.ihueSqAL = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        Context appContext = this.ihueSqAL;
        Intrinsics.checkNotNullExpressionValue(appContext, "$appContext");
        return XbU7b.rjljd6i(appContext);
    }
}
