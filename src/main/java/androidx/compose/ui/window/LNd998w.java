package androidx.compose.ui.window;

import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.layout.UvR31Td;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements UvR31Td {
    public static final LNd998w eszJ2B0a = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CuakH3s9 cuakH3s9) {
            super(1);
            this.$p = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$p, 0, 0, 0.0f, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ List<CuakH3s9> $placeables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(List<? extends CuakH3s9> list) {
            super(1);
            this.$placeables = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            int lastIndex = CollectionsKt.getLastIndex(this.$placeables);
            if (lastIndex < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                CuakH3s9.MY3jR mY3jR2 = mY3jR;
                CuakH3s9.MY3jR.uTIfLNK0(mY3jR2, this.$placeables.get(i10), 0, 0, 0.0f, 4, null);
                if (i10 == lastIndex) {
                    return;
                }
                i10++;
                mY3jR = mY3jR2;
            }
        }
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final O0DWnU mo12measure3p2s80s(QLaNltKD qLaNltKD, List list, long j10) {
        int i10;
        int i11;
        int size = list.size();
        if (size == 0) {
            return QLaNltKD.fJF5ikJ(qLaNltKD, 0, 0, null, MY3jR.INSTANCE, 4, null);
        }
        int i12 = 0;
        if (size == 1) {
            CuakH3s9 cuakH3s9PIeOLUO0 = ((QChIE25g) list.get(0)).pIeOLUO0(j10);
            return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new AAnYcst(cuakH3s9PIeOLUO0), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            arrayList.add(((QChIE25g) list.get(i13)).pIeOLUO0(j10));
        }
        int lastIndex = CollectionsKt.getLastIndex(arrayList);
        if (lastIndex >= 0) {
            int iMax = 0;
            int iMax2 = 0;
            while (true) {
                CuakH3s9 cuakH3s9 = (CuakH3s9) arrayList.get(i12);
                iMax = Math.max(iMax, cuakH3s9.yeAakhkZ());
                iMax2 = Math.max(iMax2, cuakH3s9.sxIF4R1());
                if (i12 == lastIndex) {
                    break;
                }
                i12++;
            }
            i10 = iMax;
            i11 = iMax2;
        } else {
            i10 = 0;
            i11 = 0;
        }
        return QLaNltKD.fJF5ikJ(qLaNltKD, i10, i11, null, new RFQ3AA8(arrayList), 4, null);
    }
}
