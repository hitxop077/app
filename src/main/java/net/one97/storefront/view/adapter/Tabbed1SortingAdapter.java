package net.one97.storefront.view.adapter;

import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGridResponseUpdateListener;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.modal.grid.CJRGrid;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.activity.SFTabbed1FilterActivity;
import net.one97.storefront.view.viewholder.Tabbed1SortingViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bq\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020#H\u0016¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020#¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00162\u0006\u0010(\u001a\u00020#¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020#H\u0016¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u00020\u00162\u000e\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0019¢\u0006\u0004\b5\u00106R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010F\u001a\u0004\bK\u0010H\"\u0004\bL\u0010JR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010R\u001a\u0004\bS\u0010TR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010F\u001a\u0004\bU\u0010HR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bV\u0010HR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010F\u001a\u0004\bW\u0010HR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010F\u001a\u0004\bX\u0010HR$\u0010Y\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010A\u001a\u0004\bZ\u0010C\"\u0004\b[\u0010ER$\u0010\\\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010F\u001a\u0004\b]\u0010H\"\u0004\b^\u0010JR*\u0010_\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u00106R*\u0010d\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010`\u001a\u0004\be\u0010b\"\u0004\bf\u00106R\"\u0010h\u001a\u00020g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bh\u0010j\"\u0004\bk\u0010l¨\u0006m"}, d2 = {"Lnet/one97/storefront/view/adapter/Tabbed1SortingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/view/viewholder/Tabbed1SortingViewHolder;", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "mGridResponseUpdateListener", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lnet/one97/storefront/modal/grid/CJRGrid;", "grid", "", "currentUrl", "initialUrl", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "tabName", "tabId", "tabRequestId", "tabBannerId", "<init>", "(Lnet/one97/storefront/listeners/IGridResponseUpdateListener;Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/modal/grid/CJRGrid;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "fireFilterPageOpenImpression", "()V", "", "Lnet/one97/storefront/modal/grid/CJRSortingKeys;", "sortingKeys", "defaultSortParam", "modifySelectedKey", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "addPriceSortingItems", "(Ljava/util/List;)Ljava/util/List;", "Landroid/view/ViewGroup;", "viewGroup", "", "type", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/view/viewholder/Tabbed1SortingViewHolder;", "sfBaseViewHolder", "position", "onBindViewHolder", "(Lnet/one97/storefront/view/viewholder/Tabbed1SortingViewHolder;I)V", "Landroid/view/View;", "itemView", "setItemEndMargin", "(Landroid/view/View;I)V", "openFilters", "(I)V", "getItemCount", "()I", "Lnet/one97/storefront/modal/grid/CJRFilterItem;", "list", "setItem", "(Ljava/util/List;)V", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "getMGridResponseUpdateListener", "()Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "setMGridResponseUpdateListener", "(Lnet/one97/storefront/listeners/IGridResponseUpdateListener;)V", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "setActivity", "(Landroidx/fragment/app/FragmentActivity;)V", "Lnet/one97/storefront/modal/grid/CJRGrid;", "getGrid", "()Lnet/one97/storefront/modal/grid/CJRGrid;", "setGrid", "(Lnet/one97/storefront/modal/grid/CJRGrid;)V", "Ljava/lang/String;", "getCurrentUrl", "()Ljava/lang/String;", "setCurrentUrl", "(Ljava/lang/String;)V", "getInitialUrl", "setInitialUrl", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getTabName", "getTabId", "getTabRequestId", "getTabBannerId", "mGridResponse", "getMGridResponse", "setMGridResponse", "mGridUrl", "getMGridUrl", "setMGridUrl", "mItemList", "Ljava/util/List;", "getMItemList", "()Ljava/util/List;", "setMItemList", "mSortingKeys", "getMSortingKeys", "setMSortingKeys", "", "isSortApplied", "Z", "()Z", "setSortApplied", "(Z)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabbed1SortingAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private FragmentActivity activity;
    private String currentUrl;
    private CustomAction customAction;
    private CJRGrid grid;
    private String initialUrl;
    private boolean isSortApplied;
    private CJRGrid mGridResponse;
    private IGridResponseUpdateListener mGridResponseUpdateListener;
    private String mGridUrl;
    private List<? extends CJRFilterItem> mItemList;
    private List<? extends CJRSortingKeys> mSortingKeys;
    private final String tabBannerId;
    private final String tabId;
    private final String tabName;
    private final String tabRequestId;
    private final View view;

    public Tabbed1SortingAdapter(IGridResponseUpdateListener iGridResponseUpdateListener, FragmentActivity fragmentActivity, CJRGrid grid, String str, String str2, CustomAction customAction, View view, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(grid, "grid");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        this.mGridResponseUpdateListener = iGridResponseUpdateListener;
        this.activity = fragmentActivity;
        this.grid = grid;
        this.currentUrl = str;
        this.initialUrl = str2;
        this.customAction = customAction;
        this.view = view;
        this.tabName = str3;
        this.tabId = str4;
        this.tabRequestId = str5;
        this.tabBannerId = str6;
        this.mGridResponse = grid;
        this.mGridUrl = str;
        this.mItemList = grid.getFilterList();
        List<CJRSortingKeys> sortingKeys = this.grid.getSortingKeys();
        Intrinsics.checkNotNullExpressionValue(sortingKeys, "getSortingKeys(...)");
        this.mSortingKeys = modifySelectedKey(sortingKeys, this.grid.getDefaultSortParam());
    }

    private final void fireFilterPageOpenImpression() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", "filter_page_load");
        View view = this.view;
        if (view != null) {
            map.put("vertical_name", view.getVerticalName());
            Object id2 = view.getId();
            if (id2 == null) {
                id2 = "";
            }
            map.put("view_id", id2);
            String gaKey = view.getGaKey();
            if (gaKey == null) {
                gaKey = "";
            }
            map.put("screenName", gaKey);
            map.put("event_category", view.getType());
        }
        String str = this.tabName;
        if (str == null) {
            str = "";
        }
        map.put("title", str);
        String str2 = this.tabId;
        if (str2 == null) {
            str2 = "";
        }
        map.put("id", str2);
        String str3 = this.tabRequestId;
        if (str3 == null) {
            str3 = "";
        }
        map.put("request_id", str3);
        String str4 = this.tabBannerId;
        map.put("bannerId", str4 != null ? str4 : "");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<CJRSortingKeys> addPriceSortingItems(List<? extends CJRSortingKeys> sortingKeys) {
        if (sortingKeys == 0) {
            return sortingKeys;
        }
        ArrayList arrayList = new ArrayList();
        int size = sortingKeys.size();
        for (int i10 = 0; i10 < size; i10++) {
            CJRSortingKeys cJRSortingKeys = (CJRSortingKeys) sortingKeys.get(i10);
            if (Intrinsics.areEqual(cJRSortingKeys.getUrlParams(), "sort_price")) {
                CJRSortingKeys cJRSortingKeys2 = new CJRSortingKeys();
                cJRSortingKeys2.setName(SFConstants.LOW_TO_HIGH);
                cJRSortingKeys2.setDefault("sort_price=2");
                CJRSortingKeys cJRSortingKeys3 = new CJRSortingKeys();
                cJRSortingKeys3.setName(SFConstants.HIGH_TO_LOW);
                cJRSortingKeys3.setDefault("sort_price=1");
                arrayList.add(cJRSortingKeys2);
                arrayList.add(cJRSortingKeys3);
            } else {
                arrayList.add(cJRSortingKeys);
            }
        }
        return arrayList;
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final CJRGrid getGrid() {
        return this.grid;
    }

    public final String getInitialUrl() {
        return this.initialUrl;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<? extends CJRFilterItem> list = this.mItemList;
        if (list == null) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    public final CJRGrid getMGridResponse() {
        return this.mGridResponse;
    }

    public final IGridResponseUpdateListener getMGridResponseUpdateListener() {
        return this.mGridResponseUpdateListener;
    }

    public final String getMGridUrl() {
        return this.mGridUrl;
    }

    public final List<CJRFilterItem> getMItemList() {
        return this.mItemList;
    }

    public final List<CJRSortingKeys> getMSortingKeys() {
        return this.mSortingKeys;
    }

    public final String getTabBannerId() {
        return this.tabBannerId;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabRequestId() {
        return this.tabRequestId;
    }

    public final View getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: isSortApplied, reason: from getter */
    public final boolean getIsSortApplied() {
        return this.isSortApplied;
    }

    public final List<CJRSortingKeys> modifySelectedKey(List<? extends CJRSortingKeys> sortingKeys, String defaultSortParam) {
        int i10;
        int i11;
        CJRSortingKeys cJRSortingKeys;
        CJRSortingKeys cJRSortingKeys2;
        CJRSortingKeys cJRSortingKeys3;
        CJRSortingKeys cJRSortingKeys4;
        Intrinsics.checkNotNullParameter(sortingKeys, "sortingKeys");
        LogUtils.d("sorting", "sortingKeys " + sortingKeys);
        List<CJRSortingKeys> listAddPriceSortingItems = addPriceSortingItems(sortingKeys);
        LogUtils.d("sorting", "sortingKeys 1 " + listAddPriceSortingItems);
        String str = null;
        boolean z10 = false;
        if (listAddPriceSortingItems != null) {
            int size = listAddPriceSortingItems.size();
            i10 = -1;
            i11 = -1;
            for (int i12 = 0; i12 < size; i12++) {
                CJRSortingKeys cJRSortingKeys5 = listAddPriceSortingItems.get(i12);
                if (Intrinsics.areEqual(defaultSortParam, cJRSortingKeys5.getDefault())) {
                    i11 = i12;
                }
                if (Intrinsics.areEqual(cJRSortingKeys5.getUrlParams(), "sort_popular")) {
                    i10 = i12;
                }
                String str2 = this.mGridUrl;
                Intrinsics.checkNotNull(str2);
                String str3 = cJRSortingKeys5.getDefault();
                Intrinsics.checkNotNullExpressionValue(str3, "getDefault(...)");
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) str3, false, 2, (Object) null)) {
                    cJRSortingKeys5.setSelected(true);
                    if (!TextUtils.isEmpty(cJRSortingKeys5.getDefault()) && !Intrinsics.areEqual(cJRSortingKeys5.getDefault(), defaultSortParam)) {
                        z10 = true;
                    }
                    this.isSortApplied = z10;
                    z10 = true;
                    break;
                }
            }
        } else {
            i10 = -1;
            i11 = -1;
        }
        if (!z10 && i10 != -1) {
            if (TextUtils.isEmpty(defaultSortParam)) {
                if (listAddPriceSortingItems != null && (cJRSortingKeys = listAddPriceSortingItems.get(i10)) != null) {
                    cJRSortingKeys.setSelected(true);
                }
            } else if (i11 != -1) {
                if (listAddPriceSortingItems != null && (cJRSortingKeys4 = listAddPriceSortingItems.get(i11)) != null) {
                    str = cJRSortingKeys4.getDefault();
                }
                if (Intrinsics.areEqual(str, defaultSortParam) && listAddPriceSortingItems != null && (cJRSortingKeys3 = listAddPriceSortingItems.get(i11)) != null) {
                    cJRSortingKeys3.setSelected(true);
                }
            } else if (listAddPriceSortingItems != null && (cJRSortingKeys2 = listAddPriceSortingItems.get(i10)) != null) {
                cJRSortingKeys2.setSelected(true);
            }
        }
        LogUtils.d("sorting", "sortingKeys 2 " + listAddPriceSortingItems);
        return listAddPriceSortingItems;
    }

    public final void openFilters(int position) {
        try {
            Intent intent = new Intent(this.activity, (Class<?>) SFTabbed1FilterActivity.class);
            intent.putExtra(SFConstants.INTENT_KEY_GRID_URL, this.mGridUrl);
            intent.putExtra(SFConstants.INTENT_KEY_GRID_INTIAL_URL, this.initialUrl);
            intent.putExtra(SFConstants.INTENT_KEY_GRID_DATA, this.mGridResponse);
            intent.putExtra(SFConstants.INTENT_SF_VIEW, this.view);
            intent.putExtra(SFConstants.INTENT_SF_TAB_NAME, this.tabName);
            intent.putExtra(SFConstants.INTENT_SF_TAB_ID, this.tabId);
            intent.putExtra(SFConstants.INTENT_SF_TAB_BANNER_ID, this.tabBannerId);
            intent.putExtra(SFConstants.INTENT_SF_TAB_REQUEST_ID, this.tabRequestId);
            intent.putExtra("position", position);
            intent.putExtra("is_dark", CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction));
            intent.putExtra(SFConstants.INTENT_SF_UI_TYPE, SFUtils.getStorefrontUIType(this.customAction));
            Object obj = this.mGridResponseUpdateListener;
            if (obj instanceof Fragment) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                ((Fragment) obj).startActivityForResult(intent, 122);
            }
            fireFilterPageOpenImpression();
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public final void setActivity(FragmentActivity fragmentActivity) {
        this.activity = fragmentActivity;
    }

    public final void setCurrentUrl(String str) {
        this.currentUrl = str;
    }

    public final void setCustomAction(CustomAction customAction) {
        Intrinsics.checkNotNullParameter(customAction, "<set-?>");
        this.customAction = customAction;
    }

    public final void setGrid(CJRGrid cJRGrid) {
        Intrinsics.checkNotNullParameter(cJRGrid, "<set-?>");
        this.grid = cJRGrid;
    }

    public final void setInitialUrl(String str) {
        this.initialUrl = str;
    }

    public final void setItem(List<? extends CJRFilterItem> list) {
        this.mItemList = list;
    }

    public final void setItemEndMargin(android.view.View itemView, int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).rightMargin = position == getItemCount() + (-1) ? (int) itemView.getResources().getDimension(R.dimen.dimen_10dp) : 0;
    }

    public final void setMGridResponse(CJRGrid cJRGrid) {
        this.mGridResponse = cJRGrid;
    }

    public final void setMGridResponseUpdateListener(IGridResponseUpdateListener iGridResponseUpdateListener) {
        this.mGridResponseUpdateListener = iGridResponseUpdateListener;
    }

    public final void setMGridUrl(String str) {
        this.mGridUrl = str;
    }

    public final void setMItemList(List<? extends CJRFilterItem> list) {
        this.mItemList = list;
    }

    public final void setMSortingKeys(List<? extends CJRSortingKeys> list) {
        this.mSortingKeys = list;
    }

    public final void setSortApplied(boolean z10) {
        this.isSortApplied = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(Tabbed1SortingViewHolder sfBaseViewHolder, final int position) {
        List<? extends CJRSortingKeys> list;
        Intrinsics.checkNotNullParameter(sfBaseViewHolder, "sfBaseViewHolder");
        List<? extends CJRFilterItem> list2 = this.mItemList;
        if (list2 != null && (list = this.mSortingKeys) != null) {
            sfBaseViewHolder.bind(list2 != null ? list2.get(position) : null, list, this.isSortApplied);
        }
        sfBaseViewHolder.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.adapter.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                this.njNibPNp.openFilters(position);
            }
        });
        android.view.View itemView = sfBaseViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        setItemEndMargin(itemView, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public Tabbed1SortingViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        LogUtils.d("tabbed_sorting", "onCreateViewHolder");
        return new Tabbed1SortingViewHolder(this.mGridResponseUpdateListener, androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), R.layout.tabbed1_item_filter, viewGroup, false), this.customAction, this.tabName, this.tabId, this.tabRequestId, this.tabBannerId, this.view);
    }
}
