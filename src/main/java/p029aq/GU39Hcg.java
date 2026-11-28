package p029aq;

import Mp.W7Cnq5;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.vipcashback.pps.utils.LzHtV;
import net.one97.paytm.vipcashback.utils.IJQvNt;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GU39Hcg extends RecyclerView.GU39Hcg {
    public final Context gmzPK;
    public ArrayList njNibPNp;
    public Function4 vo5p9AUA;
    public final Lazy xINpNt2d;
    public final Lazy zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View njNibPNp;
        public final /* synthetic */ GU39Hcg vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(GU39Hcg gU39Hcg, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = gU39Hcg;
            this.njNibPNp = view;
        }

        public final View n84TFkA9() {
            return this.njNibPNp;
        }
    }

    public GU39Hcg(ArrayList scratchCardList, Function4 itemCallback, Context context) {
        Intrinsics.checkNotNullParameter(scratchCardList, "scratchCardList");
        Intrinsics.checkNotNullParameter(itemCallback, "itemCallback");
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = scratchCardList;
        this.vo5p9AUA = itemCallback;
        this.gmzPK = context;
        this.zYD7SXW6 = LazyKt.lazy(new Function0() { // from class: aq.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(GU39Hcg.mTWLV());
            }
        });
        this.xINpNt2d = LazyKt.lazy(new Function0() { // from class: aq.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(GU39Hcg.uTIfLNK0());
            }
        });
    }

    public static final int mTWLV() {
        return LNd998w.osx7Pl0E(295);
    }

    public static final void n84TFkA9(GU39Hcg gU39Hcg, int i10, View view) {
        gU39Hcg.vo5p9AUA.invoke(5, Integer.valueOf(i10), null, gU39Hcg.njNibPNp.get(i10));
    }

    public static final Unit oyaOvpOs(ScratchCardData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Unit.INSTANCE;
    }

    public static final int uTIfLNK0() {
        return LNd998w.osx7Pl0E(260);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.v2_item_scratch_card_rail, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final int jAM6dcNA() {
        return ((Number) this.zYD7SXW6.getValue()).intValue();
    }

    public final int rJCQt16() {
        return ((Number) this.xINpNt2d.getValue()).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, final int i10) {
        View viewFindViewById;
        View viewFindViewById2;
        LinearLayout linearLayout;
        View viewFindViewById3;
        View viewFindViewById4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.njNibPNp.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        ScratchCardData scratchCardData = (ScratchCardData) obj;
        LzHtV.MY3jR mY3jR = LzHtV.eszJ2B0a;
        Context context = holder.n84TFkA9().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewDUI84 = mY3jR.dUI84(scratchCardData, context, false, false, new Function1() { // from class: aq.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return GU39Hcg.oyaOvpOs((ScratchCardData) obj2);
            }
        });
        IJQvNt.eszJ2B0a.iQPti(viewDUI84, scratchCardData);
        if (viewDUI84 != null && (viewFindViewById4 = viewDUI84.findViewById(W7Cnq5.v4SparkleLottieAnimation)) != null) {
            viewFindViewById4.setVisibility(8);
        }
        if (scratchCardData.isCardScratched || scratchCardData.isAssured) {
            if (viewDUI84 != null && (viewFindViewById = viewDUI84.findViewById(W7Cnq5.root_v4_scratch_card_item)) != null) {
                viewFindViewById.setVisibility(0);
            }
        } else if (viewDUI84 != null && (viewFindViewById3 = viewDUI84.findViewById(W7Cnq5.root_v4_scratch_card_item)) != null) {
            viewFindViewById3.setVisibility(8);
        }
        View viewN84TFkA9 = holder.n84TFkA9();
        int i11 = W7Cnq5.rail_card_container;
        ((FrameLayout) viewN84TFkA9.findViewById(i11)).removeAllViews();
        ((FrameLayout) holder.n84TFkA9().findViewById(i11)).addView(viewDUI84);
        if (viewDUI84 != null && (linearLayout = (LinearLayout) viewDUI84.findViewById(W7Cnq5.v4_locked_timer)) != null) {
            linearLayout.setVisibility(8);
        }
        if (viewDUI84 != null && (viewFindViewById2 = viewDUI84.findViewById(W7Cnq5.handAnimation)) != null) {
            viewFindViewById2.setVisibility(8);
        }
        if (scratchCardData.isBetterLuck) {
            ((FrameLayout) holder.n84TFkA9().findViewById(W7Cnq5.adapterDummyLayout)).getLayoutParams().height = rJCQt16();
        } else {
            ((FrameLayout) holder.n84TFkA9().findViewById(W7Cnq5.adapterDummyLayout)).getLayoutParams().height = jAM6dcNA();
        }
        ((FrameLayout) holder.n84TFkA9().findViewById(W7Cnq5.adapterDummyLayout)).setOnClickListener(new View.OnClickListener() { // from class: aq.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.n84TFkA9(this.njNibPNp, i10, view);
            }
        });
    }

    public final void sMxPLer(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.njNibPNp = arrayList;
    }
}
