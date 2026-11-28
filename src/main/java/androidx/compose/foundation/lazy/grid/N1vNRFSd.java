package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.UvR31Td;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements androidx.compose.foundation.lazy.layout.GU39Hcg {
    public final AfGFIA eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ boolean $isVertical;
        final /* synthetic */ List<Lx1jI> $visibleItems;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(boolean z10, List<? extends Lx1jI> list) {
            super(1);
            this.$isVertical = z10;
            this.$visibleItems = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i10) {
            return Integer.valueOf(this.$isVertical ? this.$visibleItems.get(i10).zPJpxWz() : this.$visibleItems.get(i10).eszJ2B0a());
        }
    }

    public N1vNRFSd(AfGFIA afGFIA) {
        this.eszJ2B0a = afGFIA;
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public void aXYSYCVY(androidx.compose.foundation.gestures.Qq2TyU2J qq2TyU2J, int i10, int i11) {
        this.eszJ2B0a.sgXstV(i10, i11, true);
    }

    public final int dUI84(O5Z56VT6 o5z56vt6) {
        boolean z10 = o5z56vt6.eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical;
        List listRjljd6i = o5z56vt6.rjljd6i();
        MY3jR mY3jR = new MY3jR(z10, listRjljd6i);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < listRjljd6i.size()) {
            int iIntValue = ((Number) mY3jR.invoke(Integer.valueOf(i10))).intValue();
            if (iIntValue == -1) {
                i10++;
            } else {
                int iMax = 0;
                while (i10 < listRjljd6i.size() && ((Number) mY3jR.invoke(Integer.valueOf(i10))).intValue() == iIntValue) {
                    iMax = Math.max(iMax, z10 ? fxz8mb.NUIvmoc.osx7Pl0E(((Lx1jI) listRjljd6i.get(i10)).aXYSYCVY()) : fxz8mb.NUIvmoc.dUI84(((Lx1jI) listRjljd6i.get(i10)).aXYSYCVY()));
                    i10++;
                }
                i11 += iMax;
                i12++;
            }
        }
        return (i11 / i12) + o5z56vt6.oZ7qYn();
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public int eLbhX59K() {
        Lx1jI lx1jI = (Lx1jI) CollectionsKt.lastOrNull(this.eszJ2B0a.bsO5Vo().rjljd6i());
        if (lx1jI != null) {
            return lx1jI.getIndex();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public int eszJ2B0a() {
        return this.eszJ2B0a.jAM6dcNA();
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public int getItemCount() {
        return this.eszJ2B0a.bsO5Vo().dUI84();
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public Object ivfTYNl(Function2 function2, Continuation continuation) {
        Object objZDWsfFRp = UvR31Td.zDWsfFRp(this.eszJ2B0a, null, function2, continuation, 1, null);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public int osx7Pl0E() {
        return this.eszJ2B0a.rtsRj();
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public float zDWsfFRp(int i10) {
        Object obj;
        O5Z56VT6 o5z56vt6BsO5Vo = this.eszJ2B0a.bsO5Vo();
        if (o5z56vt6BsO5Vo.rjljd6i().isEmpty()) {
            return 0.0f;
        }
        List listRjljd6i = o5z56vt6BsO5Vo.rjljd6i();
        int size = listRjljd6i.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = listRjljd6i.get(i11);
            if (((Lx1jI) obj).getIndex() == i10) {
                break;
            }
            i11++;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        if (lx1jI != null) {
            return o5z56vt6BsO5Vo.eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical ? fxz8mb.SFMiYa.qLLw0g(lx1jI.oZ7qYn()) : fxz8mb.SFMiYa.zPJpxWz(lx1jI.oZ7qYn());
        }
        int iFk0tr = this.eszJ2B0a.fk0tr();
        return (dUI84(o5z56vt6BsO5Vo) * (((i10 - eszJ2B0a()) + ((iFk0tr - 1) * (i10 < eszJ2B0a() ? -1 : 1))) / iFk0tr)) - osx7Pl0E();
    }
}
