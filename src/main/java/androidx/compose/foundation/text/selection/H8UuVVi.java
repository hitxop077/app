package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.QLaNltKD;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class H8UuVVi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Ref.BooleanRef $allTextsEmpty;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.BooleanRef booleanRef) {
            super(1);
            this.$allTextsEmpty = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JQAVH) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JQAVH jqavh) {
            if (jqavh.eLbhX59K().length() > 0) {
                this.$allTextsEmpty.element = false;
            }
        }
    }

    public static final androidx.compose.ui.text.style.HicDZW aXYSYCVY(QLaNltKD qLaNltKD, int i10) {
        return ivfTYNl(qLaNltKD, i10) ? qLaNltKD.eImdmIyv(i10) : qLaNltKD.eLbhX59K(i10);
    }

    public static final XR9Xco eLbhX59K(QLaNltKD qLaNltKD, int i10, int i11, int i12, long j10, boolean z10, boolean z11) {
        return new ItX6BnZf(z11, 1, 1, z10 ? null : new Lx1jI(new Lx1jI.MY3jR(aXYSYCVY(qLaNltKD, Kuh1mAB7.uYRSwDm(j10)), Kuh1mAB7.uYRSwDm(j10), 1L), new Lx1jI.MY3jR(aXYSYCVY(qLaNltKD, Kuh1mAB7.rjljd6i(j10)), Kuh1mAB7.rjljd6i(j10), 1L), Kuh1mAB7.uTIfLNK0(j10)), new JQAVH(1L, 1, i10, i11, i12, qLaNltKD));
    }

    public static final boolean ivfTYNl(QLaNltKD qLaNltKD, int i10) {
        if (qLaNltKD.q1ORKN().zPJpxWz().length() != 0) {
            int iRJCQt16 = qLaNltKD.rJCQt16(i10);
            if (i10 != 0 && iRJCQt16 == qLaNltKD.rJCQt16(i10 - 1)) {
                return false;
            }
            if (i10 != qLaNltKD.q1ORKN().zPJpxWz().length() && iRJCQt16 == qLaNltKD.rJCQt16(i10 + 1)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean zDWsfFRp(Lx1jI lx1jI, XR9Xco xR9Xco) {
        if (lx1jI == null || xR9Xco == null) {
            return true;
        }
        if (lx1jI.ivfTYNl().zDWsfFRp() == lx1jI.eLbhX59K().zDWsfFRp()) {
            return lx1jI.ivfTYNl().eLbhX59K() == lx1jI.eLbhX59K().eLbhX59K();
        }
        if ((lx1jI.zDWsfFRp() ? lx1jI.ivfTYNl() : lx1jI.eLbhX59K()).eLbhX59K() != 0) {
            return false;
        }
        if (xR9Xco.zPJpxWz().q1ORKN() != (lx1jI.zDWsfFRp() ? lx1jI.eLbhX59K() : lx1jI.ivfTYNl()).eLbhX59K()) {
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        xR9Xco.q1ORKN(new MY3jR(booleanRef));
        return booleanRef.element;
    }
}
