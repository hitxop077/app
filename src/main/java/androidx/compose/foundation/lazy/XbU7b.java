package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Qq2TyU2J;
import androidx.compose.foundation.gestures.UvR31Td;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements androidx.compose.foundation.lazy.layout.GU39Hcg {
    public final PGzD6265 eszJ2B0a;

    public XbU7b(PGzD6265 pGzD6265) {
        this.eszJ2B0a = pGzD6265;
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public void aXYSYCVY(Qq2TyU2J qq2TyU2J, int i10, int i11) {
        this.eszJ2B0a.aNB31q(i10, i11, true);
    }

    public final int dUI84(Gyx10a gyx10a) {
        List listRjljd6i = gyx10a.rjljd6i();
        int size = listRjljd6i.size();
        int iAXYSYCVY = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iAXYSYCVY += ((Bv3FS) listRjljd6i.get(i10)).aXYSYCVY();
        }
        return (iAXYSYCVY / listRjljd6i.size()) + gyx10a.oZ7qYn();
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public int eLbhX59K() {
        Bv3FS bv3FS = (Bv3FS) CollectionsKt.lastOrNull(this.eszJ2B0a.c1pvtY().rjljd6i());
        if (bv3FS != null) {
            return bv3FS.getIndex();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public int eszJ2B0a() {
        return this.eszJ2B0a.rtsRj();
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public int getItemCount() {
        return this.eszJ2B0a.c1pvtY().dUI84();
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public Object ivfTYNl(Function2 function2, Continuation continuation) {
        Object objZDWsfFRp = UvR31Td.zDWsfFRp(this.eszJ2B0a, null, function2, continuation, 1, null);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public int osx7Pl0E() {
        return this.eszJ2B0a.oyaOvpOs();
    }

    @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
    public float zDWsfFRp(int i10) {
        Object obj;
        Gyx10a gyx10aC1pvtY = this.eszJ2B0a.c1pvtY();
        if (gyx10aC1pvtY.rjljd6i().isEmpty()) {
            return 0.0f;
        }
        List listRjljd6i = gyx10aC1pvtY.rjljd6i();
        int size = listRjljd6i.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = listRjljd6i.get(i11);
            if (((Bv3FS) obj).getIndex() == i10) {
                break;
            }
            i11++;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return bv3FS == null ? (dUI84(gyx10aC1pvtY) * (i10 - eszJ2B0a())) - osx7Pl0E() : bv3FS.eszJ2B0a();
    }
}
