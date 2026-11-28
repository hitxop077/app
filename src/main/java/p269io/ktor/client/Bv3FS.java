package p269io.ktor.client;

import java.util.Iterator;
import java.util.ServiceLoader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import p269io.ktor.client.engine.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public static final Lx1jI eszJ2B0a;

    static {
        Lx1jI factory;
        Iterator it2 = ServiceLoader.load(JQAVH.class, JQAVH.class.getClassLoader()).iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        JQAVH jqavh = (JQAVH) SequencesKt.firstOrNull(SequencesKt.asSequence(it2));
        if (jqavh == null || (factory = jqavh.getFactory()) == null) {
            throw new IllegalStateException("Failed to find HTTP client engine implementation: consider adding client engine dependency. See https://ktor.io/docs/http-client-engines.html");
        }
        eszJ2B0a = factory;
    }

    public static final RFQ3AA8 aXYSYCVY(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return SFMiYa.aXYSYCVY(eszJ2B0a, block);
    }

    public static /* synthetic */ RFQ3AA8 eLbhX59K(Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new Function1() { // from class: io.ktor.client.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Bv3FS.zDWsfFRp((HicDZW) obj2);
                }
            };
        }
        return aXYSYCVY(function1);
    }

    public static final Unit zDWsfFRp(HicDZW hicDZW) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        return Unit.INSTANCE;
    }
}
