package net.one97.paytm.v2.features.scratchcard.v2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardFluxModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class O0DWnU extends RecyclerView.GU39Hcg {
    public AAnYcst gmzPK;
    public ArrayList njNibPNp;
    public Function4 vo5p9AUA;
    public final Context zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onLoadMore();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View njNibPNp;
        public final /* synthetic */ O0DWnU vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(O0DWnU o0DWnU, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = o0DWnU;
            this.njNibPNp = view;
        }

        public final View n84TFkA9() {
            return this.njNibPNp;
        }
    }

    public O0DWnU(ArrayList scratchCardList, Function4 itemCallback, AAnYcst listener, Context context) {
        Intrinsics.checkNotNullParameter(scratchCardList, "scratchCardList");
        Intrinsics.checkNotNullParameter(itemCallback, "itemCallback");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = scratchCardList;
        this.vo5p9AUA = itemCallback;
        this.gmzPK = listener;
        this.zYD7SXW6 = context;
    }

    public static final void mTWLV(O0DWnU o0DWnU, int i10, MY3jR mY3jR, View view) {
        o0DWnU.vo5p9AUA.invoke(4, Integer.valueOf(i10), mY3jR.itemView.findViewById(Mp.W7Cnq5.isccRoot), null);
    }

    public static final Unit uTIfLNK0(O0DWnU o0DWnU, int i10, ScratchCardData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        o0DWnU.vo5p9AUA.invoke(1, Integer.valueOf(i10), null, item);
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final void jAM6dcNA(ScratchCardFluxModel scratchCardFluxModel, V2ScratchCardCarouselActivity scratchCardCarouselActivity) {
        Intrinsics.checkNotNullParameter(scratchCardFluxModel, "scratchCardFluxModel");
        Intrinsics.checkNotNullParameter(scratchCardCarouselActivity, "scratchCardCarouselActivity");
        try {
            int iQLLw0g = qLLw0g(scratchCardFluxModel);
            if (iQLLw0g == -1) {
                return;
            }
            this.njNibPNp.remove(iQLLw0g);
            if (iQLLw0g != this.njNibPNp.size() - 1 && this.njNibPNp.size() != 1) {
                notifyItemRemoved(iQLLw0g);
                notifyItemRangeChanged(iQLLw0g, this.njNibPNp.size());
                return;
            }
            scratchCardCarouselActivity.kizXFy();
        } catch (Exception unused) {
            Ac.HicDZW.zDWsfFRp(new Exception("Exception in removeLuckyWheelInRecyclerView"));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final MY3jR holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.setIsRecyclable(false);
        net.one97.paytm.vipcashback.utils.EY5bX.MY3jR mY3jR = net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a;
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Context context = holder.n84TFkA9().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((FrameLayout) holder.n84TFkA9().findViewById(Mp.W7Cnq5.rootView)).addView(mY3jR.dUI84((ScratchCardData) obj, context, true, false, new Function1() { // from class: net.one97.paytm.v2.features.scratchcard.v2.QChIE25g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return O0DWnU.uTIfLNK0(this.njNibPNp, i10, (ScratchCardData) obj2);
            }
        }));
        ((FrameLayout) holder.itemView.findViewById(Mp.W7Cnq5.v2_hide_scratch)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.scratchcard.v2.UvR31Td
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                O0DWnU.mTWLV(this.njNibPNp, i10, holder, view);
            }
        });
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null || arrayList.size() <= 2 || i10 < (this.njNibPNp.size() - 1) / 2) {
            return;
        }
        this.gmzPK.onLoadMore();
    }

    public final int qLLw0g(ScratchCardFluxModel scratchCardFluxModel) {
        Iterator it2 = this.njNibPNp.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            String str = ((ScratchCardData) it2.next()).refrenceId;
            if (str == null) {
                str = "";
            }
            if (Intrinsics.areEqual(str, scratchCardFluxModel.getUniqueId())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.v2_item_scratch_card_carousel, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }
}
