package p269io.ktor.client.engine;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.IJQvNt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VI3TfJlk implements Function1 {
    public final /* synthetic */ IJQvNt njNibPNp;

    public VI3TfJlk(IJQvNt iJQvNt) {
        this.njNibPNp = iJQvNt;
    }

    public final void eszJ2B0a(Throwable th2) {
        this.njNibPNp.dispose();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        eszJ2B0a((Throwable) obj);
        return Unit.INSTANCE;
    }
}
