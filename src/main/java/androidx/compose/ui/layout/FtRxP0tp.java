package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtRxP0tp extends androidx.compose.ui.node.EY5bX.XbU7b {
    public static final FtRxP0tp aXYSYCVY = new FtRxP0tp();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CuakH3s9 cuakH3s9) {
            super(1);
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.rJCQt16(mY3jR, this.$placeable, 0, 0, 0.0f, null, 12, null);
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
            List<CuakH3s9> list = this.$placeables;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                CuakH3s9.MY3jR.rJCQt16(mY3jR, list.get(i10), 0, 0, 0.0f, null, 12, null);
            }
        }
    }

    public FtRxP0tp() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public O0DWnU mo12measure3p2s80s(QLaNltKD qLaNltKD, List list, long j10) {
        if (list.isEmpty()) {
            return QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.uTIfLNK0(j10), null, MY3jR.INSTANCE, 4, null);
        }
        if (list.size() == 1) {
            CuakH3s9 cuakH3s9PIeOLUO0 = ((QChIE25g) list.get(0)).pIeOLUO0(j10);
            return QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.RFQ3AA8.rjljd6i(j10, cuakH3s9PIeOLUO0.yeAakhkZ()), fxz8mb.RFQ3AA8.oZ7qYn(j10, cuakH3s9PIeOLUO0.sxIF4R1()), null, new AAnYcst(cuakH3s9PIeOLUO0), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((QChIE25g) list.get(i10)).pIeOLUO0(j10));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i11 = 0; i11 < size2; i11++) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) arrayList.get(i11);
            iMax = Math.max(cuakH3s9.yeAakhkZ(), iMax);
            iMax2 = Math.max(cuakH3s9.sxIF4R1(), iMax2);
        }
        return QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.RFQ3AA8.rjljd6i(j10, iMax), fxz8mb.RFQ3AA8.oZ7qYn(j10, iMax2), null, new RFQ3AA8(arrayList), 4, null);
    }
}
