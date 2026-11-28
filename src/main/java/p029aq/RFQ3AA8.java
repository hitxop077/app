package p029aq;

import Ac.HicDZW;
import Mp.GU39Hcg;
import Mp.W7Cnq5;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardFluxModel;
import net.one97.paytm.vipcashback.pps.utils.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 extends RecyclerView.GU39Hcg {
    public AAnYcst gmzPK;
    public ArrayList njNibPNp;
    public Function4 vo5p9AUA;
    public RecyclerView xINpNt2d;
    public final Context zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onLoadMore();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8 rfq3aa8, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = view;
        }

        public final View n84TFkA9() {
            return this.njNibPNp;
        }
    }

    public RFQ3AA8(ArrayList scratchCardList, Function4 itemCallback, AAnYcst listener, Context context) {
        Intrinsics.checkNotNullParameter(scratchCardList, "scratchCardList");
        Intrinsics.checkNotNullParameter(itemCallback, "itemCallback");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = scratchCardList;
        this.vo5p9AUA = itemCallback;
        this.gmzPK = listener;
        this.zYD7SXW6 = context;
    }

    public static final void mTWLV(RFQ3AA8 rfq3aa8, int i10, MY3jR mY3jR, View view) {
        rfq3aa8.vo5p9AUA.invoke(4, Integer.valueOf(i10), mY3jR.itemView.findViewById(W7Cnq5.isccRoot), null);
    }

    public static final Unit uTIfLNK0(RFQ3AA8 rfq3aa8, int i10, ScratchCardData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        rfq3aa8.vo5p9AUA.invoke(1, Integer.valueOf(i10), null, item);
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final void jAM6dcNA(ScratchCardFluxModel scratchCardFluxModel, Function0 syncViewPager) {
        Intrinsics.checkNotNullParameter(scratchCardFluxModel, "scratchCardFluxModel");
        Intrinsics.checkNotNullParameter(syncViewPager, "syncViewPager");
        try {
            Iterator it2 = this.njNibPNp.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                String str = ((ScratchCardData) it2.next()).refrenceId;
                if (str == null) {
                    str = "";
                }
                if (Intrinsics.areEqual(str, scratchCardFluxModel.getUniqueId())) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            this.njNibPNp.remove(i10);
            if (this.njNibPNp.isEmpty()) {
                syncViewPager.invoke();
                return;
            }
            if (i10 != this.njNibPNp.size() - 1 && this.njNibPNp.size() != 1) {
                notifyItemRemoved(i10);
                notifyItemRangeChanged(i10, this.njNibPNp.size());
                return;
            }
            syncViewPager.invoke();
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(new Exception("Exception in V4 removeLuckyWheelInRecyclerView", e10));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.xINpNt2d = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.xINpNt2d = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final MY3jR holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.setIsRecyclable(false);
        LzHtV.MY3jR mY3jR = LzHtV.eszJ2B0a;
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Context context = holder.n84TFkA9().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((FrameLayout) holder.n84TFkA9().findViewById(W7Cnq5.v4RootView)).addView(mY3jR.dUI84((ScratchCardData) obj, context, true, false, new Function1() { // from class: aq.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RFQ3AA8.uTIfLNK0(this.njNibPNp, i10, (ScratchCardData) obj2);
            }
        }));
        ((FrameLayout) holder.itemView.findViewById(W7Cnq5.v4DisableScratchLayer)).setOnClickListener(new View.OnClickListener() { // from class: aq.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.mTWLV(this.njNibPNp, i10, holder, view);
            }
        });
        if (this.njNibPNp.size() <= 2 || i10 < (this.njNibPNp.size() - 1) / 2) {
            return;
        }
        this.gmzPK.onLoadMore();
    }

    public final ArrayList qLLw0g() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(GU39Hcg.v4_item_scratch_card_carousel, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    public final void rtsRj(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.njNibPNp = arrayList;
    }
}
