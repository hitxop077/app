package p269io.ktor.client.engine;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Gyx10a implements Function1 {
    public final /* synthetic */ IDClkQ0 njNibPNp;

    public Gyx10a(IDClkQ0 iDClkQ0) {
        this.njNibPNp = iDClkQ0;
    }

    public final void eszJ2B0a(Throwable th2) {
        if (th2 == null) {
            return;
        }
        this.njNibPNp.dUI84(new CancellationException(th2.getMessage()));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        eszJ2B0a((Throwable) obj);
        return Unit.INSTANCE;
    }
}
