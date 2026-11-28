package p115dm;

import Ml.RFQ3AA8;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR extends RecyclerView.GU39Hcg {
    public RFQ3AA8 njNibPNp;

    public MY3jR(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8 != null) {
            return rfq3aa8.getItemCount();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8 != null) {
            return rfq3aa8.getItemId(i10);
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        return rfq3aa8 != null ? rfq3aa8.getItemViewType(i10) : super.getItemViewType(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8 != null) {
            rfq3aa8.aYNvW(gMtmhHQ, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8 != null) {
            return rfq3aa8.kbvYIwF(viewGroup, i10);
        }
        return null;
    }
}
