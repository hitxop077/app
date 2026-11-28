package androidx.constraintlayout.compose;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg extends AAnYcst {
    public final Object eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(Object id2, int i10, List tasks) {
        super(tasks, i10);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.eLbhX59K = id2;
    }

    @Override // androidx.constraintlayout.compose.AAnYcst
    public vdb0zgj.MY3jR eLbhX59K(H8UuVVi state) {
        Intrinsics.checkNotNullParameter(state, "state");
        vdb0zgj.MY3jR mY3jRELbhX59K = state.eLbhX59K(this.eLbhX59K);
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "state.constraints(id)");
        return mY3jRELbhX59K;
    }
}
