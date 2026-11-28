package androidx.compose.foundation.pager;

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
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.foundation.lazy.layout.GU39Hcg {
        public final /* synthetic */ AliKj1I eszJ2B0a;

        public MY3jR(AliKj1I aliKj1I) {
            this.eszJ2B0a = aliKj1I;
        }

        @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
        public void aXYSYCVY(Qq2TyU2J qq2TyU2J, int i10, int i11) {
            this.eszJ2B0a.gbFHS2(i10, i11 / this.eszJ2B0a.egsKh(), true);
        }

        public final int dUI84() {
            return this.eszJ2B0a.z3luKc() + this.eszJ2B0a.ceTXybVl();
        }

        @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
        public int eLbhX59K() {
            return ((XbU7b) CollectionsKt.last(this.eszJ2B0a.wtGiK9b().zPJpxWz())).getIndex();
        }

        @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
        public int eszJ2B0a() {
            return this.eszJ2B0a.eImdmIyv();
        }

        @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
        public int getItemCount() {
            return this.eszJ2B0a.fk0tr();
        }

        @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
        public Object ivfTYNl(Function2 function2, Continuation continuation) {
            Object objZDWsfFRp = UvR31Td.zDWsfFRp(this.eszJ2B0a, null, function2, continuation, 1, null);
            return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
        public int osx7Pl0E() {
            return this.eszJ2B0a.mK94T();
        }

        @Override // androidx.compose.foundation.lazy.layout.GU39Hcg
        public float zDWsfFRp(int i10) {
            Object obj;
            List listZPJpxWz = this.eszJ2B0a.wtGiK9b().zPJpxWz();
            int size = listZPJpxWz.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    obj = null;
                    break;
                }
                obj = listZPJpxWz.get(i11);
                if (((XbU7b) obj).getIndex() == i10) {
                    break;
                }
                i11++;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return xbU7b == null ? ((i10 - this.eszJ2B0a.bsO5Vo()) * dUI84()) - (this.eszJ2B0a.sMxPLer() * this.eszJ2B0a.egsKh()) : xbU7b.eszJ2B0a();
        }
    }

    public static final androidx.compose.foundation.lazy.layout.GU39Hcg eszJ2B0a(AliKj1I aliKj1I) {
        return new MY3jR(aliKj1I);
    }
}
