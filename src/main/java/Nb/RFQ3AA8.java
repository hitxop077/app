package Nb;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 extends RecyclerView.GU39Hcg {
    public List dNE3s;
    public StoreFrontGAHandler i2VlO;
    public Context pz7TsV;
    public int njNibPNp = 0;
    public int vo5p9AUA = 1;
    public int gmzPK = 2;
    public int zYD7SXW6 = 3;
    public int xINpNt2d = 4;
    public CJRHomePageV2 fdmP9GD = new CJRHomePageV2();
    public ArrayList vskcqLTQ = new ArrayList();

    public RFQ3AA8(Context context, List list, StoreFrontGAHandler storeFrontGAHandler) {
        this.pz7TsV = context;
        this.dNE3s = list;
        this.i2VlO = storeFrontGAHandler;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.dNE3s;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return ViewHolderFactory.getViewType(((View) this.dNE3s.get(i10)).getType());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        ((SFBaseViewHolder) gMtmhHQ).bind((View) this.dNE3s.get(i10), null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return ViewHolderFactory.getViewHolder(viewGroup, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), null, this.i2VlO);
    }
}
