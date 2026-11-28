package net.one97.storefront.sfpopuplanding.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UjGBKKw;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfpopuplanding.ui.SFPopup3xnFragment;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00126\u0010\t\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b0\u0006j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b`\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0019\u001a\u00020\u00182\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00182\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010!\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0015J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(RF\u0010\t\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b0\u0006j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b`\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010+R.\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"Lnet/one97/storefront/sfpopuplanding/adapter/PopupPagerAdapter;", "Landroidx/fragment/app/UjGBKKw;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "gridSize", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "urlList", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "storefrontUIType", "<init>", "(Landroidx/fragment/app/FragmentManager;ILjava/util/ArrayList;Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;)V", "getCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", TooltipItemAddressModel.TYPE_ITEM, "pos", "", "updateItemAt", "(Ljava/util/ArrayList;I)V", "addItem", "(Ljava/util/ArrayList;)V", "Landroid/view/ViewGroup;", "container", "", SFMiYa.PARAM_TYPE_OBJECT, "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "getPagerFragment", "getItemPosition", "(Ljava/lang/Object;)I", "removeFragment", "(I)V", "I", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/View;", "Ljava/lang/String;", "Ljava/util/HashMap;", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "getMap", "()Ljava/util/HashMap;", "setMap", "(Ljava/util/HashMap;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PopupPagerAdapter extends UjGBKKw {
    public static final int $stable = 8;
    private final int gridSize;
    private HashMap<Integer, Fragment> map;
    private String storefrontUIType;
    private ArrayList<ArrayList<Item>> urlList;
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupPagerAdapter(FragmentManager fragmentManager, int i10, ArrayList<ArrayList<Item>> urlList, View view, String storefrontUIType) {
        super(fragmentManager, 1);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(storefrontUIType, "storefrontUIType");
        this.gridSize = i10;
        this.urlList = urlList;
        this.view = view;
        this.storefrontUIType = storefrontUIType;
        this.map = new HashMap<>();
    }

    public final void addItem(ArrayList<Item> item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.urlList.add(item);
    }

    @Override // androidx.fragment.app.UjGBKKw, androidx.viewpager.widget.MY3jR
    public void destroyItem(ViewGroup container, int position, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.destroyItem(container, position, object);
        this.map.remove(Integer.valueOf(position));
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        return this.urlList.size();
    }

    @Override // androidx.fragment.app.UjGBKKw
    public Fragment getItem(int position) {
        SFPopup3xnFragment.Companion companion = SFPopup3xnFragment.INSTANCE;
        int i10 = this.gridSize;
        ArrayList<Item> arrayList = this.urlList.get(position);
        Intrinsics.checkNotNullExpressionValue(arrayList, "get(...)");
        SFPopup3xnFragment sFPopup3xnFragmentNewInstance = companion.newInstance(i10, arrayList, this.view, this.storefrontUIType);
        this.map.put(Integer.valueOf(position), sFPopup3xnFragmentNewInstance);
        if (sFPopup3xnFragmentNewInstance != null) {
            View view = this.view;
            sFPopup3xnFragmentNewInstance.setCacheResponse(view != null ? view.isCacheResponse() : true);
        }
        return sFPopup3xnFragmentNewInstance;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    public final HashMap<Integer, Fragment> getMap() {
        return this.map;
    }

    public final Fragment getPagerFragment(int pos) {
        return this.map.get(Integer.valueOf(pos));
    }

    public final void removeFragment(int pos) {
        this.map.remove(Integer.valueOf(pos));
        this.urlList.remove(pos);
        notifyDataSetChanged();
    }

    public final void setMap(HashMap<Integer, Fragment> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    public final void updateItemAt(ArrayList<Item> item, int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.urlList.set(pos, item);
    }
}
