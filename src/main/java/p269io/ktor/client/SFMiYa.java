package p269io.ktor.client;

import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import p269io.ktor.client.engine.AAnYcst;
import p269io.ktor.client.engine.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class SFMiYa {
    public static final RFQ3AA8 aXYSYCVY(Lx1jI engineFactory, Function1 block) {
        Intrinsics.checkNotNullParameter(engineFactory, "engineFactory");
        Intrinsics.checkNotNullParameter(block, "block");
        HicDZW hicDZW = new HicDZW();
        block.invoke(hicDZW);
        final AAnYcst aAnYcstEszJ2B0a = engineFactory.eszJ2B0a(hicDZW.dUI84());
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(aAnYcstEszJ2B0a, hicDZW, true);
        CoroutineContext.Element element = rfq3aa8.getCoroutineContext().get(IDClkQ0.eTQUrp);
        Intrinsics.checkNotNull(element);
        ((IDClkQ0) element).q1ORKN(new Function1() { // from class: io.ktor.client.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFMiYa.eLbhX59K(aAnYcstEszJ2B0a, (Throwable) obj);
            }
        });
        return rfq3aa8;
    }

    public static final Unit eLbhX59K(AAnYcst aAnYcst, Throwable th2) throws IOException {
        aAnYcst.close();
        return Unit.INSTANCE;
    }
}
