package net.one97.paytm.recharge;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends RecyclerView.GU39Hcg {
    public List njNibPNp;
    public StoreFrontGAHandler vo5p9AUA;

    public RFQ3AA8(List list, StoreFrontGAHandler storeFrontGAHandler) {
        this.njNibPNp = list;
        this.vo5p9AUA = storeFrontGAHandler;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.njNibPNp;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return ViewHolderFactory.getViewType(((View) this.njNibPNp.get(i10)).getType());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        ((SFBaseViewHolder) gMtmhHQ).bind((View) this.njNibPNp.get(i10), null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return ViewHolderFactory.getViewHolder(viewGroup, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), null, this.vo5p9AUA);
    }
}
