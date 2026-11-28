package Jd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFRVAdapter;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd extends SFRVAdapter {
    public N1vNRFSd() {
        super(null, 1, 0 == true ? 1 : 0);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getItemViewTypeFromVertical(Object model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof Integer) {
            return 110;
        }
        return super.getItemViewTypeFromVertical(model, i10);
    }

    @Override // net.one97.storefront.client.SFRVAdapter, net.one97.storefront.client.SFRVHybridAdapter
    public SFBaseViewHolder getViewHolderFromVertical(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 110) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(GU39Hcg.dummy_view_holder, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new Pd.MY3jR(viewInflate);
        }
        SFBaseViewHolder viewHolder = ViewHolderFactory.getViewHolder(parent, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), null, null, null);
        Intrinsics.checkNotNull(viewHolder);
        return viewHolder;
    }
}
