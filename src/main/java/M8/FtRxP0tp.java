package M8;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FtRxP0tp extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q5YIo f301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f302b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtRxP0tp(Q5YIo q5YIo, List list) {
        super(1);
        this.f301a = q5YIo;
        this.f302b = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Q5YIo q5YIo = this.f301a;
        this.f302b.get(iIntValue);
        q5YIo.getClass();
        return null;
    }
}
