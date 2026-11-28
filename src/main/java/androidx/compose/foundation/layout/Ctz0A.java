package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Ctz0A implements androidx.compose.ui.layout.UvR31Td {
    public static final Ctz0A eszJ2B0a = new Ctz0A();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
        }
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.zPJpxWz(j10) ? fxz8mb.AAnYcst.q1ORKN(j10) : 0, fxz8mb.AAnYcst.rjljd6i(j10) ? fxz8mb.AAnYcst.qLLw0g(j10) : 0, null, MY3jR.INSTANCE, 4, null);
    }
}
