package net.one97.paytm.nativesdk.instruments.upicollect.view.vpalist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.instruments.upicollect.view.vpalist.VPAListAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0019¨\u0006%"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$VpaListItemHolder;", "Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$OnVpaItemClick;", "onVpaItemClick", "", "", "vpaList", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$OnVpaItemClick;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$VpaListItemHolder;", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$VpaListItemHolder;I)V", "getItemCount", "()I", "list", "setList", "(Ljava/util/List;)V", "Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$OnVpaItemClick;", "getOnVpaItemClick", "()Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$OnVpaItemClick;", "setOnVpaItemClick", "(Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$OnVpaItemClick;)V", "Ljava/util/List;", "getVpaList", "()Ljava/util/List;", "setVpaList", "VpaListItemHolder", "OnVpaItemClick", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPAListAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private OnVpaItemClick onVpaItemClick;
    private List<String> vpaList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$OnVpaItemClick;", "", "onClick", "", "vpaName", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnVpaItemClick {
        void onClick(String vpaName);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/view/vpalist/VPAListAdapter$VpaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "vpaName", "Landroid/widget/TextView;", "getVpaName", "()Landroid/widget/TextView;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class VpaListItemHolder extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private final TextView vpaName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VpaListItemHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.vpa_name_textview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.vpaName = (TextView) viewFindViewById;
        }

        public final TextView getVpaName() {
            return this.vpaName;
        }
    }

    public VPAListAdapter(OnVpaItemClick onVpaItemClick, List<String> list) {
        Intrinsics.checkNotNullParameter(onVpaItemClick, "onVpaItemClick");
        this.onVpaItemClick = onVpaItemClick;
        this.vpaList = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$2$lambda$1$lambda$0(VPAListAdapter vPAListAdapter, VpaListItemHolder vpaListItemHolder, View view) {
        vPAListAdapter.onVpaItemClick.onClick(vpaListItemHolder.getVpaName().getText().toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<String> list = this.vpaList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final OnVpaItemClick getOnVpaItemClick() {
        return this.onVpaItemClick;
    }

    public final List<String> getVpaList() {
        return this.vpaList;
    }

    public final void setList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.vpaList = list;
        notifyDataSetChanged();
    }

    public final void setOnVpaItemClick(OnVpaItemClick onVpaItemClick) {
        Intrinsics.checkNotNullParameter(onVpaItemClick, "<set-?>");
        this.onVpaItemClick = onVpaItemClick;
    }

    public final void setVpaList(List<String> list) {
        this.vpaList = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(final VpaListItemHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<String> list = this.vpaList;
        if (list != null) {
            holder.getVpaName().setText("@" + ((Object) list.get(position)));
            holder.getVpaName().setContentDescription("@" + SDKUtility.makeVpaSuggestionTagsAccessible(list.get(position)));
            holder.getVpaName().setOnClickListener(new View.OnClickListener() { // from class: bg.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VPAListAdapter.onBindViewHolder$lambda$2$lambda$1$lambda$0(this.njNibPNp, holder, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public VpaListItemHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.nativesdk_vpa_chip_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new VpaListItemHolder(viewInflate);
    }
}
