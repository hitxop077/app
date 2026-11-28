package net.one97.paytm.upi;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AliKj1I extends RecyclerView.GU39Hcg implements IGAHandlerListener {
    public final StoreFrontGAHandler gmzPK;
    public final List njNibPNp;
    public final FragmentManager vo5p9AUA;
    public Context zYD7SXW6;

    public AliKj1I(List list, FragmentManager fragmentManager, StoreFrontGAHandler gaListener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(gaListener, "gaListener");
        this.njNibPNp = list;
        this.vo5p9AUA = fragmentManager;
        this.gmzPK = gaListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return WidgetLayoutType.INSTANCE.getLayoutTypeIndexfromName((View) this.njNibPNp.get(i10));
    }

    @Override // net.one97.storefront.listeners.IGAClickListener
    public boolean isClickEnable() {
        return true;
    }

    @Override // net.one97.storefront.listeners.IGAClickListener
    public void onItemClick(Item item, int i10, boolean z10) {
        zPJpxWz();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SFBaseViewHolder holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind((View) this.njNibPNp.get(i10), null);
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(Item item, int i10) {
        this.gmzPK.fireImpression(item, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFBaseViewHolder onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.zYD7SXW6 = parent.getContext();
        SFBaseViewHolder viewHolder = ViewHolderFactory.getViewHolder(parent, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), this.vo5p9AUA, this);
        Intrinsics.checkNotNullExpressionValue(viewHolder, "getViewHolder(...)");
        return viewHolder;
    }

    public final void zPJpxWz() {
    }

    @Override // net.one97.storefront.listeners.IGAHandlerListener
    public void fireImpression(View view, int i10) {
    }
}
