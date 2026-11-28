package net.one97.storefront.view.actions;

import android.view.View;
import kotlin.Metadata;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\f"}, d2 = {"Lnet/one97/storefront/view/actions/UrgentRvClick;", "", "onThreeOptionClick", "", "position", "", "holder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "onCTA1Click", "itemView", "Landroid/view/View;", "onCTA2Click", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UrgentRvClick {
    void onCTA1Click(View itemView, int position);

    void onCTA2Click(View itemView, int position);

    void onThreeOptionClick(int position, SFItemRVViewHolder holder);
}
