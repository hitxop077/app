package M8;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class J91M57db extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f318a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J91M57db(List list) {
        super(1);
        this.f318a = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f318a.get(((Number) obj).intValue());
        return null;
    }
}
