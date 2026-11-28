package androidx.compose.foundation.text;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf implements androidx.compose.ui.layout.UvR31Td {
    public final Function0 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ List<androidx.compose.ui.layout.QChIE25g> $measurables;
        final /* synthetic */ ItX6BnZf this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(List<? extends androidx.compose.ui.layout.QChIE25g> list, ItX6BnZf itX6BnZf) {
            super(1);
            this.$measurables = list;
            this.this$0 = itX6BnZf;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            List listRjljd6i = LNd998w.rjljd6i(this.$measurables, this.this$0.eszJ2B0a);
            if (listRjljd6i != null) {
                int size = listRjljd6i.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Pair pair = (Pair) listRjljd6i.get(i10);
                    androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = (androidx.compose.ui.layout.CuakH3s9) pair.component1();
                    Function0 function0 = (Function0) pair.component2();
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.qLLw0g(mY3jR, cuakH3s9, function0 != null ? ((fxz8mb.SFMiYa) function0.invoke()).rJCQt16() : fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a(), 0.0f, 2, null);
                }
            }
        }
    }

    public ItX6BnZf(Function0 function0) {
        this.eszJ2B0a = function0;
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.q1ORKN(j10), fxz8mb.AAnYcst.qLLw0g(j10), null, new MY3jR(list, this), 4, null);
    }
}
