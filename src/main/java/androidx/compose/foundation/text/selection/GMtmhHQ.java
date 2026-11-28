package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.B7egvu;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.input.CWlPQz9u;
import androidx.compose.ui.text.input.YcaGN;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ extends AAnYcst {
    public final B7egvu qLLw0g;
    public final CWlPQz9u zPJpxWz;

    public GMtmhHQ(CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, B7egvu b7egvu, AfGFIA afGFIA2) {
        super(cWlPQz9u.ivfTYNl(), cWlPQz9u.dUI84(), b7egvu != null ? b7egvu.osx7Pl0E() : null, afGFIA, afGFIA2, null);
        this.zPJpxWz = cWlPQz9u;
        this.qLLw0g = b7egvu;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public final int akPTh9t(B7egvu b7egvu, int i10) {
        fu36n3.HicDZW hicDZWEszJ2B0a;
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ELbhX59K = b7egvu.eLbhX59K();
        if (jg4Z0Io9ELbhX59K != null) {
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9AXYSYCVY = b7egvu.aXYSYCVY();
            hicDZWEszJ2B0a = jg4Z0Io9AXYSYCVY != null ? androidx.compose.ui.layout.Jg4Z0Io9.fk0tr(jg4Z0Io9AXYSYCVY, jg4Z0Io9ELbhX59K, false, 2, null) : null;
            if (hicDZWEszJ2B0a == null) {
                hicDZWEszJ2B0a = fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
            }
        } else {
            hicDZWEszJ2B0a = fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
        }
        fu36n3.HicDZW hicDZWIvfTYNl = b7egvu.osx7Pl0E().ivfTYNl(mTWLV().aXYSYCVY(Kuh1mAB7.rjljd6i(this.zPJpxWz.dUI84())));
        return mTWLV().eszJ2B0a(b7egvu.osx7Pl0E().c1pvtY(fu36n3.GU39Hcg.eszJ2B0a(hicDZWIvfTYNl.rjljd6i(), hicDZWIvfTYNl.q1ORKN() + (fu36n3.VVpVRy.dUI84(hicDZWEszJ2B0a.qLLw0g()) * i10))));
    }

    public final GMtmhHQ htsFy() {
        B7egvu b7egvu;
        if (sMxPLer().length() > 0 && (b7egvu = this.qLLw0g) != null) {
            hOK23P5(akPTh9t(b7egvu, -1));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final List kOOHmYh(Function1 function1) {
        if (!Kuh1mAB7.oZ7qYn(n84TFkA9())) {
            return CollectionsKt.listOf((Object[]) new androidx.compose.ui.text.input.HicDZW[]{new androidx.compose.ui.text.input.MY3jR("", 0), new YcaGN(Kuh1mAB7.q1ORKN(n84TFkA9()), Kuh1mAB7.q1ORKN(n84TFkA9()))});
        }
        androidx.compose.ui.text.input.HicDZW hicDZW = (androidx.compose.ui.text.input.HicDZW) function1.invoke(this);
        if (hicDZW != null) {
            return CollectionsKt.listOf(hicDZW);
        }
        return null;
    }

    public final GMtmhHQ oqgjooY() {
        B7egvu b7egvu;
        if (sMxPLer().length() > 0 && (b7egvu = this.qLLw0g) != null) {
            hOK23P5(akPTh9t(b7egvu, 1));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final CWlPQz9u wZvYQ() {
        return CWlPQz9u.eLbhX59K(this.zPJpxWz, ivfTYNl(), n84TFkA9(), null, 4, null);
    }
}
