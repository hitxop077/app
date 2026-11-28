package androidx.compose.foundation.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt implements androidx.compose.ui.layout.UvR31Td {
    public final Function0 aXYSYCVY;
    public final Function0 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ List<Pair<androidx.compose.ui.layout.CuakH3s9, fxz8mb.SFMiYa>> $inlineContentToPlace;
        final /* synthetic */ List<Pair<androidx.compose.ui.layout.CuakH3s9, Function0<fxz8mb.SFMiYa>>> $linksToPlace;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(List<? extends Pair<? extends androidx.compose.ui.layout.CuakH3s9, fxz8mb.SFMiYa>> list, List<? extends Pair<? extends androidx.compose.ui.layout.CuakH3s9, ? extends Function0<fxz8mb.SFMiYa>>> list2) {
            super(1);
            this.$inlineContentToPlace = list;
            this.$linksToPlace = list2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            List<Pair<androidx.compose.ui.layout.CuakH3s9, fxz8mb.SFMiYa>> list = this.$inlineContentToPlace;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Pair<androidx.compose.ui.layout.CuakH3s9, fxz8mb.SFMiYa> pair = list.get(i10);
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.qLLw0g(mY3jR, pair.component1(), pair.component2().rJCQt16(), 0.0f, 2, null);
                }
            }
            List<Pair<androidx.compose.ui.layout.CuakH3s9, Function0<fxz8mb.SFMiYa>>> list2 = this.$linksToPlace;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    Pair<androidx.compose.ui.layout.CuakH3s9, Function0<fxz8mb.SFMiYa>> pair2 = list2.get(i11);
                    androidx.compose.ui.layout.CuakH3s9 cuakH3s9Component1 = pair2.component1();
                    Function0<fxz8mb.SFMiYa> function0Component2 = pair2.component2();
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.qLLw0g(mY3jR, cuakH3s9Component1, function0Component2 != null ? function0Component2.invoke().rJCQt16() : fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a(), 0.0f, 2, null);
                }
            }
        }
    }

    public IJQvNt(Function0 function0, Function0 function1) {
        this.eszJ2B0a = function0;
        this.aXYSYCVY = function1;
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (!(((androidx.compose.ui.layout.QChIE25g) obj).osx7Pl0E() instanceof PNhZ1c)) {
                arrayList.add(obj);
            }
        }
        List list2 = (List) this.aXYSYCVY.invoke();
        ArrayList arrayList2 = null;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                fu36n3.HicDZW hicDZW = (fu36n3.HicDZW) list2.get(i11);
                Pair pair = hicDZW != null ? new Pair(((androidx.compose.ui.layout.QChIE25g) arrayList.get(i11)).pIeOLUO0(fxz8mb.RFQ3AA8.aXYSYCVY(0, (int) Math.floor(hicDZW.uYRSwDm()), 0, (int) Math.floor(hicDZW.oZ7qYn()), 5, null)), fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(Math.round(hicDZW.rjljd6i()), Math.round(hicDZW.q1ORKN())))) : null;
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            arrayList2 = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list.size();
        for (int i12 = 0; i12 < size3; i12++) {
            Object obj2 = list.get(i12);
            if (((androidx.compose.ui.layout.QChIE25g) obj2).osx7Pl0E() instanceof PNhZ1c) {
                arrayList4.add(obj2);
            }
        }
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.q1ORKN(j10), fxz8mb.AAnYcst.qLLw0g(j10), null, new MY3jR(arrayList2, LNd998w.rjljd6i(arrayList4, this.eszJ2B0a)), 4, null);
    }
}
