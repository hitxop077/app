package androidx.paging;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BgOcqi extends RecyclerView.GU39Hcg {
    public final kotlinx.coroutines.flow.HicDZW gmzPK;
    public boolean njNibPNp;
    public final LNd998w vo5p9AUA;
    public final kotlinx.coroutines.flow.HicDZW zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public boolean njNibPNp = true;

        public AAnYcst() {
        }

        public void eszJ2B0a(JQAVH loadStates) {
            Intrinsics.checkNotNullParameter(loadStates, "loadStates");
            if (this.njNibPNp) {
                this.njNibPNp = false;
            } else if (loadStates.ivfTYNl().osx7Pl0E() instanceof H8UuVVi.RFQ3AA8) {
                BgOcqi.rjljd6i(BgOcqi.this);
                BgOcqi.this.q1ORKN(this);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((JQAVH) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeInserted(int i10, int i11) {
            BgOcqi.rjljd6i(BgOcqi.this);
            BgOcqi.this.unregisterAdapterDataObserver(this);
            super.onItemRangeInserted(i10, i11);
        }
    }

    public /* synthetic */ BgOcqi(androidx.recyclerview.widget.JQAVH.XbU7b xbU7b, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(xbU7b, (i10 & 2) != 0 ? kotlinx.coroutines.Q5YIo.eLbhX59K() : coroutineContext, (i10 & 4) != 0 ? kotlinx.coroutines.Q5YIo.eszJ2B0a() : coroutineContext2);
    }

    public static final void rjljd6i(BgOcqi bgOcqi) {
        if (bgOcqi.getStateRestorationPolicy() != RecyclerView.GU39Hcg.MY3jR.PREVENT || bgOcqi.njNibPNp) {
            return;
        }
        bgOcqi.setStateRestorationPolicy(RecyclerView.GU39Hcg.MY3jR.ALLOW);
    }

    public final Object getItem(int i10) {
        return this.vo5p9AUA.rjljd6i(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.zPJpxWz();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final long getItemId(int i10) {
        return super.getItemId(i10);
    }

    public final void mTWLV(androidx.lifecycle.VI3TfJlk lifecycle, CWlPQz9u pagingData) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(pagingData, "pagingData");
        this.vo5p9AUA.yxejkub(lifecycle, pagingData);
    }

    public final void q1ORKN(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.vo5p9AUA.uTIfLNK0(listener);
    }

    public final void qLLw0g(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.vo5p9AUA.osx7Pl0E(listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable ids are unsupported on PagingDataAdapter.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void setStateRestorationPolicy(RecyclerView.GU39Hcg.MY3jR strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.njNibPNp = true;
        super.setStateRestorationPolicy(strategy);
    }

    public final Object uTIfLNK0(CWlPQz9u cWlPQz9u, Continuation continuation) {
        Object objUYRSwDm = this.vo5p9AUA.uYRSwDm(cWlPQz9u, continuation);
        return objUYRSwDm == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUYRSwDm : Unit.INSTANCE;
    }

    public BgOcqi(androidx.recyclerview.widget.JQAVH.XbU7b diffCallback, CoroutineContext mainDispatcher, CoroutineContext workerDispatcher) {
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(workerDispatcher, "workerDispatcher");
        LNd998w lNd998w = new LNd998w(diffCallback, new androidx.recyclerview.widget.AAnYcst(this), mainDispatcher, workerDispatcher);
        this.vo5p9AUA = lNd998w;
        super.setStateRestorationPolicy(RecyclerView.GU39Hcg.MY3jR.PREVENT);
        registerAdapterDataObserver(new MY3jR());
        qLLw0g(new AAnYcst());
        this.gmzPK = lNd998w.qLLw0g();
        this.zYD7SXW6 = lNd998w.q1ORKN();
    }
}
