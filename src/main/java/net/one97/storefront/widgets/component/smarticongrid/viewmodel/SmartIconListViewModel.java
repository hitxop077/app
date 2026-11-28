package net.one97.storefront.widgets.component.smarticongrid.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.smarticongrid.view.SmartIconListFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartIconListViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "itemListener", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment$ItemListListner;", "getItemListener", "()Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment$ItemListListner;", "setItemListener", "(Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment$ItemListListner;)V", "getItemList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "position", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconListViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private SmartIconListFragment.ItemListListner itemListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartIconListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public final ArrayList<Item> getItemList(int position) {
        SmartIconListFragment.ItemListListner itemListListner = this.itemListener;
        if (itemListListner != null) {
            return itemListListner.getItemList(position);
        }
        return null;
    }

    public final SmartIconListFragment.ItemListListner getItemListener() {
        return this.itemListener;
    }

    public final void setItemListener(SmartIconListFragment.ItemListListner itemListListner) {
        this.itemListener = itemListListner;
    }
}
