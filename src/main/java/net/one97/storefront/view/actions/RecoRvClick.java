package net.one97.storefront.view.actions;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/view/actions/RecoRvClick;", "", "onItemClick", "", "itemView", "Landroid/view/View;", "position", "", "onItemLongClick", "isOptionClick", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RecoRvClick {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onItemLongClick$default(RecoRvClick recoRvClick, int i10, boolean z10, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onItemLongClick");
            }
            if ((i11 & 2) != 0) {
                z10 = false;
            }
            recoRvClick.onItemLongClick(i10, z10);
        }
    }

    void onItemClick(View itemView, int position);

    void onItemLongClick(int position, boolean isOptionClick);
}
