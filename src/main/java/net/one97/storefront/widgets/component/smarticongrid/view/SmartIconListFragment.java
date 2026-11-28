package net.one97.storefront.widgets.component.smarticongrid.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.FragmentSmartIconListBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.smarticongrid.constant.SmartIconGridConstants;
import net.one97.storefront.widgets.component.smarticongrid.viewmodel.SmartIconListViewModel;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0015R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment;", "Lsd/HicDZW;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "GRIDSPANCOUNT", "I", "Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartIconListViewModel;", "viewModel", "Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartIconListViewModel;", "getViewModel", "()Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartIconListViewModel;", "setViewModel", "(Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartIconListViewModel;)V", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "itemList", "Ljava/util/ArrayList;", "position", "Lnet/one97/storefront/databinding/FragmentSmartIconListBinding;", "binding", "Lnet/one97/storefront/databinding/FragmentSmartIconListBinding;", "ItemListListner", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconListFragment extends HicDZW {
    public static final int $stable = 8;
    private final int GRIDSPANCOUNT = 3;
    private FragmentSmartIconListBinding binding;
    private ArrayList<Item> itemList;
    private int position;
    public SmartIconListViewModel viewModel;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007H&¨\u0006\r"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment$ItemListListner;", "", "getItemList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "position", "", "itemClick", "", "pos", TooltipItemAddressModel.TYPE_ITEM, "listSize", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ItemListListner {
        ArrayList<Item> getItemList(int position);

        void itemClick(int pos, Item item, int listSize);
    }

    public final SmartIconListViewModel getViewModel() {
        SmartIconListViewModel smartIconListViewModel = this.viewModel;
        if (smartIconListViewModel != null) {
            return smartIconListViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setViewModel((SmartIconListViewModel) new KpPYc30(this).eszJ2B0a(SmartIconListViewModel.class));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        FragmentSmartIconListBinding fragmentSmartIconListBinding = (FragmentSmartIconListBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_smart_icon_list, container, false);
        this.binding = fragmentSmartIconListBinding;
        if (fragmentSmartIconListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSmartIconListBinding = null;
        }
        View root = fragmentSmartIconListBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        this.position = arguments != null ? arguments.getInt(SmartIconGridConstants.KEY_HOME_POSITION, 0) : 0;
        SmartIconListViewModel viewModel = getViewModel();
        RkdvoZ parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.storefront.widgets.component.smarticongrid.view.SmartIconListFragment.ItemListListner");
        viewModel.setItemListener((ItemListListner) parentFragment);
        this.itemList = getViewModel().getItemList(this.position);
        FragmentSmartIconListBinding fragmentSmartIconListBinding = this.binding;
        if (fragmentSmartIconListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSmartIconListBinding = null;
        }
        RecyclerView recyclerView = fragmentSmartIconListBinding.recyclerViewItem;
        recyclerView.setHasFixedSize(true);
        Context context = recyclerView.getContext();
        ArrayList<Item> arrayList = this.itemList;
        ItemListListner itemListener = getViewModel().getItemListener();
        Intrinsics.checkNotNull(itemListener, "null cannot be cast to non-null type net.one97.storefront.widgets.component.smarticongrid.view.SmartIconListFragment.ItemListListner");
        recyclerView.setAdapter(new SmartIconListAdapter(context, arrayList, itemListener));
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), this.GRIDSPANCOUNT));
    }

    public final void setViewModel(SmartIconListViewModel smartIconListViewModel) {
        Intrinsics.checkNotNullParameter(smartIconListViewModel, "<set-?>");
        this.viewModel = smartIconListViewModel;
    }
}
