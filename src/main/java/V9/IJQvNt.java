package V9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IJQvNt extends Lambda implements Function1 {
    public final /* synthetic */ CuakH3s9 ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IJQvNt(CuakH3s9 cuakH3s9) {
        super(1);
        this.ihueSqAL = cuakH3s9;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InstalledAppMetaData app2 = (InstalledAppMetaData) obj;
        Intrinsics.checkNotNullParameter(app2, "app");
        return Boolean.valueOf(!CuakH3s9.eTQUrp(this.ihueSqAL, app2.getPackageName()));
    }
}
