package p087co;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.databinding.I1KGSb0S;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GMtmhHQ extends RecyclerView.GU39Hcg {
    public List gmzPK;
    public final Context njNibPNp;
    public final p027ao.MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GMtmhHQ {
        public final I1KGSb0S gmzPK;
        public final View njNibPNp;
        public final p027ao.MY3jR vo5p9AUA;
        public int zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView, p027ao.MY3jR listener) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.njNibPNp = itemView;
            this.vo5p9AUA = listener;
            I1KGSb0S i1KGSb0SEszJ2B0a = I1KGSb0S.eszJ2B0a(itemView);
            Intrinsics.checkNotNullExpressionValue(i1KGSb0SEszJ2B0a, "bind(...)");
            this.gmzPK = i1KGSb0SEszJ2B0a;
            i1KGSb0SEszJ2B0a.getRoot().setOnClickListener(new View.OnClickListener() { // from class: co.ItX6BnZf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GMtmhHQ.MY3jR.sMxPLer(this.njNibPNp, view);
                }
            });
        }

        public static final void eImdmIyv(MY3jR mY3jR, int i10, View view) {
            mY3jR.vo5p9AUA.eszJ2B0a(i10);
        }

        public static final void sMxPLer(MY3jR mY3jR, View view) {
            mY3jR.vo5p9AUA.eszJ2B0a(mY3jR.zYD7SXW6);
        }

        public final void c1pvtY(p057bo.MY3jR optionData, final int i10) {
            Intrinsics.checkNotNullParameter(optionData, "optionData");
            this.zYD7SXW6 = i10;
            this.gmzPK.fdmP9GD.setText(this.njNibPNp.getContext().getString(optionData.eLbhX59K()));
            this.gmzPK.xINpNt2d.setText(this.njNibPNp.getContext().getString(optionData.eszJ2B0a(), optionData.ivfTYNl()));
            this.gmzPK.gmzPK.setImageResource(optionData.aXYSYCVY());
            this.gmzPK.zYD7SXW6.setChecked(optionData.zDWsfFRp());
            this.gmzPK.zYD7SXW6.jumpDrawablesToCurrentState();
            this.gmzPK.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: co.AliKj1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GMtmhHQ.MY3jR.eImdmIyv(this.njNibPNp, i10, view);
                }
            });
        }
    }

    public GMtmhHQ(Context context, p027ao.MY3jR listener, List pinOptionDataModels) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(pinOptionDataModels, "pinOptionDataModels");
        this.njNibPNp = context;
        this.vo5p9AUA = listener;
        this.gmzPK = pinOptionDataModels;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.size();
    }

    public final void q1ORKN(int i10) {
        notifyItemChanged(i10);
    }

    public final void qLLw0g(List options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.gmzPK = options;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.c1pvtY((p057bo.MY3jR) this.gmzPK.get(i10), i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(SFMiYa.pin_reset_option_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(viewInflate, this.vo5p9AUA);
    }
}
