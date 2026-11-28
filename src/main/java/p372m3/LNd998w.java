package p372m3;

import M2.ItX6BnZf;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.utils.JmXmcSi;
import com.paytm.android.chat.utils.Lx1jI;
import com.paytm.android.chat.view.MenuItem;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w extends RecyclerView.GU39Hcg {
    public final List njNibPNp = new ArrayList();
    public N1vNRFSd vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final ItX6BnZf njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(final LNd998w lNd998w, ItX6BnZf binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = lNd998w;
            this.njNibPNp = binding;
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: m3.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LNd998w.MY3jR.bsO5Vo(lNd998w, this, view);
                }
            });
        }

        public static final void bsO5Vo(LNd998w lNd998w, MY3jR mY3jR, View view) {
            MenuItem menuItem;
            N1vNRFSd n1vNRFSdRjljd6i;
            if (!JmXmcSi.eszJ2B0a() || (menuItem = (MenuItem) CollectionsKt.getOrNull(lNd998w.getList(), mY3jR.getAdapterPosition())) == null || (n1vNRFSdRjljd6i = lNd998w.rjljd6i()) == null) {
                return;
            }
            n1vNRFSdRjljd6i.eszJ2B0a(menuItem, mY3jR.getAdapterPosition());
        }

        public final void sMxPLer(MenuItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.njNibPNp.zYD7SXW6.setText(item.getTitle());
            Context context = this.njNibPNp.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(Lx1jI.eLbhX59K(context, false, false, 6, null), item.getIcon(), null, 2, null), this.njNibPNp.gmzPK, null, 2, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    public final List getList() {
        return this.njNibPNp;
    }

    public final void q1ORKN(N1vNRFSd n1vNRFSd) {
        this.vo5p9AUA = n1vNRFSd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItX6BnZf itX6BnZfELbhX59K = ItX6BnZf.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itX6BnZfELbhX59K, "inflate(...)");
        return new MY3jR(this, itX6BnZfELbhX59K);
    }

    public final N1vNRFSd rjljd6i() {
        return this.vo5p9AUA;
    }

    public final void updateList(List newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.njNibPNp.clear();
        this.njNibPNp.addAll(newList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MenuItem menuItem = (MenuItem) CollectionsKt.getOrNull(this.njNibPNp, i10);
        if (menuItem != null) {
            holder.sMxPLer(menuItem);
        }
    }
}
