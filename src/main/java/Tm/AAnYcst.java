package Tm;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.GU39Hcg;
import p229he.W7Cnq5;
import p229he.XbU7b;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends RecyclerView.GU39Hcg {
    public double dNE3s;
    public int fdmP9GD;
    public final String gmzPK;
    public final Context njNibPNp;
    public int pz7TsV;
    public final Vm.MY3jR vo5p9AUA;
    public int vskcqLTQ;
    public ArrayList xINpNt2d;
    public final CustomAction zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public LinearLayout gmzPK;
        public final String njNibPNp;
        public TextView vo5p9AUA;
        public final /* synthetic */ AAnYcst zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final AAnYcst aAnYcst, View itemView, String str) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = aAnYcst;
            this.njNibPNp = str;
            TextView textView = (TextView) itemView.findViewById(W7Cnq5.tvPill);
            this.vo5p9AUA = textView;
            textView.setMaxWidth(aAnYcst.qLLw0g());
            LinearLayout linearLayout = (LinearLayout) itemView.findViewById(W7Cnq5.ll_pill);
            this.gmzPK = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: Tm.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AAnYcst.MY3jR.bsO5Vo(aAnYcst, this, view);
                }
            });
            if (StringsKt.equals("v2", str, true)) {
                ViewGroup.LayoutParams layoutParams = this.gmzPK.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(LNd998w.osx7Pl0E(6));
                this.vo5p9AUA.setTextColor(ROakya.resolveColor$default(ROakya.TEXT_NEUTRAL_MODERATE, aAnYcst.getContext(), p229he.LNd998w.color_101010, null, 4, null));
            }
            LinearLayout linearLayout2 = this.gmzPK;
            ROakya rOakya = ROakya.SURFACE_1;
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout2.setForeground(rOakya.setCustomForeground(context, Integer.valueOf(LNd998w.osx7Pl0E(30))));
        }

        public static final void bsO5Vo(AAnYcst aAnYcst, MY3jR mY3jR, View view) {
            if (aAnYcst.q1ORKN() == mY3jR.getAbsoluteAdapterPosition() || mY3jR.getAbsoluteAdapterPosition() == -1) {
                return;
            }
            aAnYcst.jAM6dcNA(mY3jR.getAbsoluteAdapterPosition());
            aAnYcst.notifyItemChanged(aAnYcst.rjljd6i());
            aAnYcst.rJCQt16(aAnYcst.q1ORKN());
            aAnYcst.notifyItemChanged(aAnYcst.q1ORKN());
            Object obj = aAnYcst.getList().get(aAnYcst.q1ORKN());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            mY3jR.eImdmIyv((Item) obj, mY3jR.getPosition());
        }

        public final void c1pvtY() {
            this.gmzPK.setSelected(false);
            this.gmzPK.setClickable(true);
            this.vo5p9AUA.setTextColor(ROakya.resolveColor$default(ROakya.TEXT_NEUTRAL_MODERATE, this.zYD7SXW6.getContext(), p229he.LNd998w.color_101010, null, 4, null));
            ExtensionUtils.INSTANCE.setCustomFont(this.vo5p9AUA, this.zYD7SXW6.getContext(), SFConstants.INTER_MEDIUM);
            this.gmzPK.setBackgroundResource(XbU7b.home_search_pill_unselected);
        }

        public final void eImdmIyv(Item item, int i10) {
            item.getmName();
            this.zYD7SXW6.zPJpxWz().vo5p9AUA(item, i10);
        }

        public final void eTQUrp(Item item, int i10) {
            if (item == null) {
                return;
            }
            String str = " button " + (i10 + 1) + " of " + item.getItemListSize();
            if (item.getmName() != null) {
                str = item.getmName() + str;
            }
            this.gmzPK.setContentDescription(str);
        }

        public final void mK94T() {
            this.gmzPK.setSelected(true);
            this.gmzPK.setClickable(false);
            this.vo5p9AUA.setTextColor(ROakya.resolveColor$default(ROakya.TEXT_UNIVERSAL_LIGHT, this.zYD7SXW6.getContext(), p229he.LNd998w.color_101010, null, 4, null));
            ExtensionUtils.INSTANCE.setCustomFont(this.vo5p9AUA, this.zYD7SXW6.getContext(), SFConstants.INTER_SEMIBOLD);
            this.gmzPK.setBackgroundResource(XbU7b.home_search_pill_selected);
        }

        public final void sMxPLer(Item item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.vo5p9AUA.setText(item.getmName());
            eTQUrp(item, i10);
        }
    }

    public AAnYcst(Context context, Vm.MY3jR listener, String str, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        this.njNibPNp = context;
        this.vo5p9AUA = listener;
        this.gmzPK = str;
        this.zYD7SXW6 = customAction;
        this.xINpNt2d = new ArrayList();
        this.dNE3s = 0.8d;
        this.fdmP9GD = (int) (this.dNE3s * ((double) Resources.getSystem().getDisplayMetrics().widthPixels));
    }

    public final Context getContext() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.xINpNt2d.size();
    }

    public final ArrayList getList() {
        return this.xINpNt2d;
    }

    public final void jAM6dcNA(int i10) {
        this.vskcqLTQ = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.njNibPNp).inflate(GU39Hcg.item_search_pills, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate, this.gmzPK);
    }

    public final int q1ORKN() {
        return this.vskcqLTQ;
    }

    public final int qLLw0g() {
        return this.fdmP9GD;
    }

    public final void rJCQt16(int i10) {
        this.pz7TsV = i10;
    }

    public final int rjljd6i() {
        return this.pz7TsV;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i10 == this.vskcqLTQ) {
            holder.mK94T();
        } else {
            holder.c1pvtY();
        }
        Object obj = this.xINpNt2d.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.sMxPLer((Item) obj, i10);
    }

    public final void updateList(ArrayList itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.xINpNt2d.clear();
        this.xINpNt2d.addAll(itemList);
        this.vskcqLTQ = 0;
        this.pz7TsV = 0;
        notifyDataSetChanged();
    }

    public final Vm.MY3jR zPJpxWz() {
        return this.vo5p9AUA;
    }
}
