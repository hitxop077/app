package p115dm;

import Ol.AAnYcst;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.shopping.LayoutType;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import p267im.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends RecyclerView.GU39Hcg {
    public ArrayList gmzPK;
    public Context njNibPNp;
    public RecyclerView.GU39Hcg vo5p9AUA;
    public List zYD7SXW6;

    public RFQ3AA8(Context context, RecyclerView.GU39Hcg gU39Hcg, List list) {
        this.njNibPNp = context;
        this.vo5p9AUA = gU39Hcg;
        this.zYD7SXW6 = list;
        ArrayList arrayList = new ArrayList();
        this.gmzPK = arrayList;
        arrayList.addAll(list);
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                View view = (View) list.get(i10);
                if (view.getType().equalsIgnoreCase(ViewHolderFactory.TYPE_SMART_ICON_GRID) || view.getType().equalsIgnoreCase("carousel-1")) {
                    LayoutType layoutType = view.getType().equalsIgnoreCase("carousel-1") ? LayoutType.LAYOUT_CAROUSEL1 : LayoutType.LAYOUT_SMART_ICON_GRID;
                    AAnYcst aAnYcst = new AAnYcst();
                    aAnYcst.aXYSYCVY(layoutType, context);
                    this.gmzPK.add(i10, aAnYcst);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        if (this.gmzPK.get(i10) instanceof AAnYcst) {
            return LayoutType.LAYOUT_RECHARGE_HEADER_WIDGET.getIndex();
        }
        return ViewHolderFactory.getViewType(((View) this.zYD7SXW6.get(this.zYD7SXW6.indexOf(this.gmzPK.get(i10)))).getType());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        LayoutType layoutTypeRjljd6i = rjljd6i(i10);
        if (layoutTypeRjljd6i == null || layoutTypeRjljd6i != LayoutType.LAYOUT_RECHARGE_HEADER_WIDGET) {
            this.vo5p9AUA.onBindViewHolder(gMtmhHQ, this.zYD7SXW6.indexOf(this.gmzPK.get(i10)));
            return;
        }
        ArrayList arrayList = this.gmzPK;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Object obj = this.gmzPK.get(i10);
        if (obj instanceof AAnYcst) {
            ((TextView) gMtmhHQ.itemView).setText(((AAnYcst) obj).eszJ2B0a());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutType layoutTypeFromIndex = LayoutType.fromIndex(i10);
        return (layoutTypeFromIndex == null || layoutTypeFromIndex != LayoutType.LAYOUT_RECHARGE_HEADER_WIDGET) ? this.vo5p9AUA.onCreateViewHolder(viewGroup, i10) : new HicDZW(LayoutInflater.from(this.njNibPNp).inflate(SFMiYa.storefront_header_view, viewGroup, false));
    }

    public final LayoutType rjljd6i(int i10) {
        return this.gmzPK.get(i10) instanceof AAnYcst ? LayoutType.LAYOUT_RECHARGE_HEADER_WIDGET : LayoutType.LAYOUT_IGNORE_TYPE;
    }
}
