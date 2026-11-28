package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi implements U080F {
    public final Function1 eszJ2B0a;

    public JmXmcSi(Function1 operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.eszJ2B0a = operation;
    }

    @Override // kotlinx.datetime.internal.format.parser.U080F
    public Object eszJ2B0a(Object obj, CharSequence input, int i10) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.eszJ2B0a.invoke(obj);
        return Lx1jI.eszJ2B0a.aXYSYCVY(i10);
    }
}
