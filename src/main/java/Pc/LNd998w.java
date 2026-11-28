package Pc;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w extends RecyclerView.GU39Hcg {
    public final AAnYcst njNibPNp;
    public final List vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final LinearLayout gmzPK;
        public final TextView njNibPNp;
        public final ImageView vo5p9AUA;
        public final /* synthetic */ LNd998w zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LNd998w lNd998w, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = lNd998w;
            View viewFindViewById = itemView.findViewById(Kc.W7Cnq5.tv_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(Kc.W7Cnq5.image_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(Kc.W7Cnq5.layoutMenu);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (LinearLayout) viewFindViewById3;
        }

        public final ImageView getIcon() {
            return this.vo5p9AUA;
        }

        public final TextView getLabel() {
            return this.njNibPNp;
        }

        public final LinearLayout n84TFkA9() {
            return this.gmzPK;
        }
    }

    public LNd998w(AAnYcst callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.njNibPNp = callback;
        this.vo5p9AUA = new ArrayList();
    }

    public static final void qLLw0g(LNd998w lNd998w, int i10, View view) {
        lNd998w.njNibPNp.eszJ2B0a(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Kc.GU39Hcg.popup_menu_list_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    public final void uTIfLNK0(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.vo5p9AUA.clear();
        this.vo5p9AUA.addAll(items);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        XbU7b xbU7b = (XbU7b) this.vo5p9AUA.get(i10);
        if (xbU7b.eLbhX59K() != null) {
            holder.getIcon().setVisibility(0);
            holder.getIcon().setImageDrawable(xbU7b.eLbhX59K());
        } else {
            holder.getIcon().setVisibility(8);
            holder.getIcon().setImageDrawable(null);
        }
        holder.getLabel().setText(xbU7b.zDWsfFRp());
        if (xbU7b.aXYSYCVY() != null && xbU7b.ivfTYNl() != null) {
            holder.n84TFkA9().setBackgroundColor(xbU7b.aXYSYCVY().intValue());
            holder.getIcon().setColorFilter(xbU7b.ivfTYNl().intValue());
            holder.getLabel().setTextColor(xbU7b.ivfTYNl().intValue());
        } else if (xbU7b.eszJ2B0a()) {
            int iELbhX59K = Yc.XbU7b.eszJ2B0a.eLbhX59K(holder.getLabel(), Kc.AAnYcst.textNegativeStrong);
            holder.getIcon().setColorFilter(iELbhX59K);
            holder.getLabel().setTextColor(iELbhX59K);
        } else {
            int iELbhX59K2 = Yc.XbU7b.eszJ2B0a.eLbhX59K(holder.getLabel(), Kc.AAnYcst.textNeutralStrong);
            holder.getLabel().setTextColor(iELbhX59K2);
            holder.getIcon().setColorFilter(iELbhX59K2);
        }
        if (xbU7b.osx7Pl0E() != null) {
            TextView label = holder.getLabel();
            Yc.N1vNRFSd n1vNRFSd = Yc.N1vNRFSd.eszJ2B0a;
            Context context = holder.getLabel().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            label.setTypeface(n1vNRFSd.eszJ2B0a(context, xbU7b.osx7Pl0E().intValue()), 0);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: Pc.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LNd998w.qLLw0g(this.njNibPNp, i10, view);
            }
        });
    }
}
