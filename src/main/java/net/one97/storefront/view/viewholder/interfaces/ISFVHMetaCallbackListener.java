package net.one97.storefront.view.viewholder.interfaces;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\b\u0010\u0007J!\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/interfaces/ISFVHMetaCallbackListener;", "", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "holder", "model", "", "onAttach", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;Ljava/lang/Object;)V", "onDetach", "onRecycled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ISFVHMetaCallbackListener {
    void onAttach(RecyclerView.GMtmhHQ holder, Object model);

    void onDetach(RecyclerView.GMtmhHQ holder, Object model);

    void onRecycled(RecyclerView.GMtmhHQ holder, Object model);
}
