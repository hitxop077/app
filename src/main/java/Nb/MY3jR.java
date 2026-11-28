package Nb;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.cst.CJRCSTRaiseIssue;
import net.one97.paytm.common.entity.replacement.CJRReplacementReason;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends RecyclerView.GU39Hcg {
    public List gmzPK;
    public Context njNibPNp;
    public List vo5p9AUA;
    public ArrayList xINpNt2d = null;
    public CJROrderedCart zYD7SXW6;

    /* JADX INFO: renamed from: Nb.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0125MY3jR extends RecyclerView.GMtmhHQ {
        public TextView njNibPNp;
        public View vo5p9AUA;

        /* JADX INFO: renamed from: Nb.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class ViewOnClickListenerC0126MY3jR implements View.OnClickListener {
            public final /* synthetic */ MY3jR njNibPNp;
            public final /* synthetic */ View vo5p9AUA;

            public ViewOnClickListenerC0126MY3jR(MY3jR mY3jR, View view) {
                this.njNibPNp = mY3jR;
                this.vo5p9AUA = view;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int adapterPosition = C0125MY3jR.this.getAdapterPosition();
                Bundle bundle = new Bundle();
                bundle.putSerializable("intent_extra_cst_order_item", MY3jR.this.zYD7SXW6);
                if (MY3jR.this.vo5p9AUA != null && MY3jR.this.vo5p9AUA.size() > 0) {
                    bundle.putSerializable("intent_extra_cst_order_reasons", (Serializable) MY3jR.this.vo5p9AUA.get(adapterPosition));
                    bundle.putInt(SFMiYa.INTENT_EXTRA_CST_ISSUES_LEVEL_NUMBER, 3);
                } else if (MY3jR.this.gmzPK != null && MY3jR.this.gmzPK.size() > 0) {
                    CJRReplacementReason cJRReplacementReason = new CJRReplacementReason();
                    cJRReplacementReason.setIssueText(SFMiYa.CHAT_UPDATES_NAV_CLICKED_ORDERS);
                    cJRReplacementReason.setId(SFMiYa.CST_RECENT_ORDERS);
                    CJRReplacementReason cJRReplacementReason2 = new CJRReplacementReason();
                    cJRReplacementReason2.setIssueText(((CJRCSTRaiseIssue) MY3jR.this.gmzPK.get(adapterPosition)).getNode().getTemplate());
                    bundle.putSerializable(SFMiYa.INTENT_EXTRA_CST_ORDER_REASONS_L2, cJRReplacementReason2);
                    bundle.putString("From", "order_summary");
                    bundle.putSerializable("intent_extra_cst_order_reasons", cJRReplacementReason);
                    bundle.putSerializable(SFMiYa.INTENT_EXTRA_CST_ATTRIBUTES, MY3jR.this.xINpNt2d);
                    bundle.putInt(SFMiYa.INTENT_EXTRA_CST_ISSUES_NODE_NUMBER, ((CJRCSTRaiseIssue) MY3jR.this.gmzPK.get(adapterPosition)).getNode().getId());
                }
                net.one97.paytm.deeplink.AAnYcst.eLbhX59K(this.vo5p9AUA.getContext().getApplicationContext(), bundle);
            }
        }

        public C0125MY3jR(View view) {
            super(view);
            this.njNibPNp = (TextView) view.findViewById(R.id.list_item_text);
            this.vo5p9AUA = view.findViewById(R.id.divider_top);
            view.setOnClickListener(new ViewOnClickListenerC0126MY3jR(MY3jR.this, view));
        }
    }

    public MY3jR(Context context, List list, List list2, CJROrderedCart cJROrderedCart) {
        this.njNibPNp = context;
        this.vo5p9AUA = list;
        this.gmzPK = list2;
        this.zYD7SXW6 = cJROrderedCart;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.vo5p9AUA;
        if (list != null && list.size() > 0) {
            return this.vo5p9AUA.size();
        }
        List list2 = this.gmzPK;
        if (list2 != null) {
            return list2.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public C0125MY3jR onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new C0125MY3jR(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.issue_list_recycler_item, (ViewGroup) null));
    }

    public void rJCQt16(ArrayList arrayList) {
        this.xINpNt2d = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0125MY3jR c0125MY3jR, int i10) {
        List list = this.vo5p9AUA;
        if (list == null || list.size() <= 0) {
            List list2 = this.gmzPK;
            if (list2 != null && list2.size() > 0) {
                c0125MY3jR.njNibPNp.setText(((CJRCSTRaiseIssue) this.gmzPK.get(i10)).getNode().getTemplate());
            }
        } else {
            c0125MY3jR.njNibPNp.setText(((CJRReplacementReason) this.vo5p9AUA.get(i10)).getIssueText());
        }
        if (i10 == 0) {
            c0125MY3jR.vo5p9AUA.setVisibility(8);
        } else {
            c0125MY3jR.vo5p9AUA.setVisibility(0);
        }
    }
}
