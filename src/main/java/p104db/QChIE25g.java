package p104db;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class QChIE25g extends FunctionReferenceImpl implements Function2 {
    public final /* synthetic */ AAnYcst ihueSqAL;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ ArrayList zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QChIE25g(AAnYcst aAnYcst, ArrayList arrayList, String str) {
        super(2, Intrinsics.Kotlin.class, "add", "evaluate$add(Lai/protectt/app/security/appblocklisting/AccessibilityThreatScanner;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
        this.ihueSqAL = aAnYcst;
        this.zhrt = arrayList;
        this.yDLVZ = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String p10 = (String) obj;
        String p11 = (String) obj2;
        Intrinsics.checkNotNullParameter(p10, "p0");
        Intrinsics.checkNotNullParameter(p11, "p1");
        AAnYcst.zDWsfFRp(this.ihueSqAL, this.zhrt, this.yDLVZ, p10, p11);
        return Unit.INSTANCE;
    }
}
