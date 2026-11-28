package com.paytmbank.walletnew;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class OmqZlU extends RecyclerView.GU39Hcg {
    public IGAHandlerListener njNibPNp;
    public List vo5p9AUA = new ArrayList();

    public OmqZlU(IGAHandlerListener iGAHandlerListener) {
        this.njNibPNp = iGAHandlerListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return WidgetLayoutType.INSTANCE.getLayoutTypeIndexfromName((View) this.vo5p9AUA.get(i10));
    }

    public final void rjljd6i(List list) {
        if (list == null) {
            list = this.vo5p9AUA;
        }
        this.vo5p9AUA = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SFBaseViewHolder holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = (View) this.vo5p9AUA.get(i10);
        HashMap map = new HashMap();
        map.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(i10));
        view.setGaData(map);
        holder.bind(view, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFBaseViewHolder onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SFBaseViewHolder viewHolder = ViewHolderFactory.getViewHolder(parent, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), null, this.njNibPNp);
        Intrinsics.checkNotNullExpressionValue(viewHolder, "getViewHolder(...)");
        return viewHolder;
    }
}
