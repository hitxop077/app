package p502qd;

import androidx.recyclerview.widget.JQAVH;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.home.LeftNavigationModel;
import net.one97.paytm.profilecard.entity.AAnYcst;
import net.one97.paytm.profilecard.entity.LNd998w;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR extends JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areContentsTheSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (!(oldItem instanceof View) || !(newItem instanceof View)) {
            return areCustomItemContentSame(oldItem, newItem);
        }
        View view = (View) oldItem;
        view.hashCode();
        View view2 = (View) newItem;
        view2.hashCode();
        return eszJ2B0a(view, view2);
    }

    public final boolean areCustomItemContentSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof Boolean) && (newItem instanceof Boolean)) {
            Objects.toString(oldItem);
            Objects.toString(newItem);
            return Intrinsics.areEqual(oldItem, newItem);
        }
        if ((oldItem instanceof LNd998w) && (newItem instanceof LNd998w)) {
            return Objects.hash(oldItem) == Objects.hash(newItem);
        }
        if ((oldItem instanceof AAnYcst) && (newItem instanceof AAnYcst)) {
            return ((AAnYcst) oldItem).hashCode() == ((AAnYcst) newItem).hashCode();
        }
        return (oldItem instanceof LeftNavigationModel) && (newItem instanceof LeftNavigationModel);
    }

    public final boolean areCustomItemSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof Boolean) && (newItem instanceof Boolean)) {
            return true;
        }
        if ((oldItem instanceof LNd998w) && (newItem instanceof LNd998w)) {
            return true;
        }
        if ((oldItem instanceof LeftNavigationModel) && (newItem instanceof LeftNavigationModel)) {
            return true;
        }
        return (oldItem instanceof AAnYcst) && (newItem instanceof AAnYcst);
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areItemsTheSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        oldItem.hashCode();
        newItem.hashCode();
        boolean z10 = oldItem instanceof View;
        boolean zAreCustomItemSame = false;
        if (z10 && (newItem instanceof View)) {
            View view = (View) oldItem;
            if (view.getId() != null && view.getId().equals(((View) newItem).getId())) {
                zAreCustomItemSame = true;
            }
        } else if (!z10 && !(newItem instanceof View)) {
            zAreCustomItemSame = areCustomItemSame(oldItem, newItem);
        }
        if (!z10 || !(newItem instanceof View)) {
            oldItem.toString();
            oldItem.toString();
            newItem.toString();
            return zAreCustomItemSame;
        }
        View view2 = (View) oldItem;
        view2.getType();
        Properties properties = view2.getProperties();
        if (properties != null) {
            properties.getCustomType();
        }
        Object customModel = view2.getCustomModel();
        View view3 = (View) newItem;
        view3.getType();
        Properties properties2 = view3.getProperties();
        if (properties2 != null) {
            properties2.getCustomType();
        }
        Object customModel2 = view3.getCustomModel();
        Objects.toString(customModel);
        Objects.toString(customModel2);
        return zAreCustomItemSame;
    }

    public final boolean eszJ2B0a(View view, View view2) {
        boolean z10 = view.getComputedHash() == view2.getComputedHash() && view.getAdRequestId() != null && view.getAdRequestId().equals(view2.getAdRequestId()) && !view.isCacheResponse();
        view.getType();
        Properties properties = view.getProperties();
        if (properties != null) {
            properties.getCustomType();
        }
        view.isCacheResponse();
        view2.toString();
        view.getComputedHash();
        view2.getComputedHash();
        view.getAdRequestId();
        view2.getAdRequestId();
        view.isCacheResponse();
        return z10;
    }
}
