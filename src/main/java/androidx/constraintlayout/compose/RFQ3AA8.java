package androidx.constraintlayout.compose;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 implements RkdvoZ {
    public final int aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ HicDZW.RFQ3AA8 $anchor;
        final /* synthetic */ float $goneMargin;
        final /* synthetic */ float $margin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(HicDZW.RFQ3AA8 rfq3aa8, float f10, float f11) {
            super(1);
            this.$anchor = rfq3aa8;
            this.$margin = f10;
            this.$goneMargin = f11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((H8UuVVi) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(H8UuVVi state) {
            Intrinsics.checkNotNullParameter(state, "state");
            fxz8mb.AXWzg4r aXWzg4rMTWLV = state.mTWLV();
            androidx.constraintlayout.compose.MY3jR mY3jR = androidx.constraintlayout.compose.MY3jR.eszJ2B0a;
            int iDUI84 = mY3jR.dUI84(RFQ3AA8.this.aXYSYCVY, aXWzg4rMTWLV);
            int iDUI85 = mY3jR.dUI84(this.$anchor.aXYSYCVY(), aXWzg4rMTWLV);
            ((vdb0zgj.MY3jR) mY3jR.osx7Pl0E()[iDUI84][iDUI85].invoke(RFQ3AA8.this.eLbhX59K(state), this.$anchor.eszJ2B0a(), state.mTWLV())).sMxPLer(fxz8mb.GU39Hcg.oZ7qYn(this.$margin)).eImdmIyv(fxz8mb.GU39Hcg.oZ7qYn(this.$goneMargin));
        }
    }

    public RFQ3AA8(List tasks, int i10) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.eszJ2B0a = tasks;
        this.aXYSYCVY = i10;
    }

    public abstract vdb0zgj.MY3jR eLbhX59K(H8UuVVi h8UuVVi);

    @Override // androidx.constraintlayout.compose.RkdvoZ
    public final void eszJ2B0a(HicDZW.RFQ3AA8 anchor, float f10, float f11) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.eszJ2B0a.add(new MY3jR(anchor, f10, f11));
    }
}
