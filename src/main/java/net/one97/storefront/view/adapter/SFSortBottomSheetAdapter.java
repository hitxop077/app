package net.one97.storefront.view.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemSortfilterDetailBinding;
import net.one97.storefront.listeners.IGridResponseUpdateListener;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.view.viewholder.SFSortBottomSheetVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFSortBottomSheetAdapter extends RecyclerView.GU39Hcg {
    private IGridResponseUpdateListener mGridResponseUpdateListener;
    private List<CJRSortingKeys> mSortingKeys;

    public SFSortBottomSheetAdapter(List<CJRSortingKeys> list, IGridResponseUpdateListener iGridResponseUpdateListener) {
        this.mSortingKeys = list;
        this.mGridResponseUpdateListener = iGridResponseUpdateListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<CJRSortingKeys> list = this.mSortingKeys;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFSortBottomSheetVH sFSortBottomSheetVH, int i10) {
        sFSortBottomSheetVH.bind(this.mSortingKeys.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFSortBottomSheetVH onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new SFSortBottomSheetVH(this.mGridResponseUpdateListener, (ItemSortfilterDetailBinding) androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), R.layout.item_sortfilter_detail, viewGroup, false));
    }
}
