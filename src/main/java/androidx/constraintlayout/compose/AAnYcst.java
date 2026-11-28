package androidx.constraintlayout.compose;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst implements JmXmcSi {
    public final int aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ HicDZW.AAnYcst $anchor;
        final /* synthetic */ float $goneMargin;
        final /* synthetic */ float $margin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(HicDZW.AAnYcst aAnYcst, float f10, float f11) {
            super(1);
            this.$anchor = aAnYcst;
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
            vdb0zgj.MY3jR mY3jRELbhX59K = AAnYcst.this.eLbhX59K(state);
            AAnYcst aAnYcst = AAnYcst.this;
            HicDZW.AAnYcst aAnYcst2 = this.$anchor;
            ((vdb0zgj.MY3jR) androidx.constraintlayout.compose.MY3jR.eszJ2B0a.ivfTYNl()[aAnYcst.aXYSYCVY][aAnYcst2.aXYSYCVY()].invoke(mY3jRELbhX59K, aAnYcst2.eszJ2B0a())).sMxPLer(fxz8mb.GU39Hcg.oZ7qYn(this.$margin)).eImdmIyv(fxz8mb.GU39Hcg.oZ7qYn(this.$goneMargin));
        }
    }

    public AAnYcst(List tasks, int i10) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.eszJ2B0a = tasks;
        this.aXYSYCVY = i10;
    }

    public abstract vdb0zgj.MY3jR eLbhX59K(H8UuVVi h8UuVVi);

    @Override // androidx.constraintlayout.compose.JmXmcSi
    public final void eszJ2B0a(HicDZW.AAnYcst anchor, float f10, float f11) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.eszJ2B0a.add(new MY3jR(anchor, f10, f11));
    }
}
