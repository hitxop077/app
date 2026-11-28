package p186g2;

import B2.AAnYcst;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import com.paytm.android.chat.view.ChatHeadView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW extends Gyx10a {
    public LNd998w njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ImageView gmzPK;
        public final ChatHeadView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ HicDZW xINpNt2d;
        public final ImageView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final HicDZW hicDZW, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.xINpNt2d = hicDZW;
            View viewFindViewById = view.findViewById(JmXmcSi.ivRowPicture);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (ChatHeadView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(JmXmcSi.tvRowName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(JmXmcSi.ivRemoveRow);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (ImageView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(JmXmcSi.iv_selected_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (ImageView) viewFindViewById4;
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: g2.GU39Hcg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HicDZW.MY3jR.bsO5Vo(hicDZW, this, view2);
                }
            });
        }

        public static final void bsO5Vo(HicDZW hicDZW, MY3jR mY3jR, View view) {
            LNd998w lNd998wRjljd6i;
            List currentList = hicDZW.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            AAnYcst aAnYcst = (AAnYcst) CollectionsKt.getOrNull(currentList, mY3jR.getBindingAdapterPosition());
            if (aAnYcst == null || (lNd998wRjljd6i = hicDZW.rjljd6i()) == null) {
                return;
            }
            lNd998wRjljd6i.eszJ2B0a(aAnYcst);
        }

        public final void c1pvtY(AAnYcst group) {
            Intrinsics.checkNotNullParameter(group, "group");
            String strZDWsfFRp = group.zDWsfFRp();
            Bv3FS.qLLw0g(this.gmzPK);
            this.vo5p9AUA.setText(strZDWsfFRp);
            this.njNibPNp.setUI(group.ivfTYNl(), strZDWsfFRp);
            Bv3FS.eTQUrp(this.zYD7SXW6, group.dUI84());
            sMxPLer(group.osx7Pl0E());
        }

        public final void sMxPLer(float f10) {
            this.njNibPNp.setAlpha(f10);
            this.vo5p9AUA.setAlpha(f10);
        }
    }

    public HicDZW() {
        super(new JQAVH());
    }

    public final void q1ORKN(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Jg4Z0Io9.chat_selected_members_row_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(this, viewInflate);
    }

    public final LNd998w rjljd6i() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(holder.getBindingAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.c1pvtY((AAnYcst) item);
    }
}
