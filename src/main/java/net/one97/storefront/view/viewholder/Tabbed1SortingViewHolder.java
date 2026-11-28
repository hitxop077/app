package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.Tabbed1ItemFilterBinding;
import net.one97.storefront.listeners.IGridResponseUpdateListener;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFTabbed1SortFilterFragment;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u0004\u0018\u00010\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010 \u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u00109R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b:\u00109R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b;\u00109R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b<\u00109R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\b>\u0010?R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010B\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lnet/one97/storefront/view/viewholder/Tabbed1SortingViewHolder;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "mGridResponseUpdateListener", "Landroidx/databinding/VI3TfJlk;", "mViewDataBinding", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "tabName", "tabId", "tabRequestId", "tabBannerId", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "<init>", "(Lnet/one97/storefront/listeners/IGridResponseUpdateListener;Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/View;)V", "", "Lnet/one97/storefront/modal/grid/CJRSortingKeys;", "sortingKeys", "Lnet/one97/storefront/modal/grid/CJRFilterItem;", TooltipItemAddressModel.TYPE_ITEM, "getSelectedSortingKey", "(Ljava/util/List;Lnet/one97/storefront/modal/grid/CJRFilterItem;)Ljava/lang/String;", "title", "", "handleFilterClickImpression", "(Ljava/lang/String;)V", "sortClickImpression", "()V", "", "isSortApplied", "bind", "(Lnet/one97/storefront/modal/grid/CJRFilterItem;Ljava/util/List;Z)V", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "handleFilterClick", "(Lnet/one97/storefront/modal/grid/CJRFilterItem;)V", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "getMGridResponseUpdateListener", "()Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "setMGridResponseUpdateListener", "(Lnet/one97/storefront/listeners/IGridResponseUpdateListener;)V", "Landroidx/databinding/VI3TfJlk;", "getMViewDataBinding", "()Landroidx/databinding/VI3TfJlk;", "setMViewDataBinding", "(Landroidx/databinding/VI3TfJlk;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Ljava/lang/String;", "getTabName", "()Ljava/lang/String;", "getTabId", "getTabRequestId", "getTabBannerId", "Lnet/one97/storefront/modal/sfcommon/View;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "mSortingKeys", "Ljava/util/List;", "mOnItemClickListener", "Landroid/view/View$OnClickListener;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabbed1SortingViewHolder extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private CustomAction customAction;
    private IGridResponseUpdateListener mGridResponseUpdateListener;
    private View.OnClickListener mOnItemClickListener;
    private List<? extends CJRSortingKeys> mSortingKeys;
    private androidx.databinding.VI3TfJlk mViewDataBinding;
    private final String tabBannerId;
    private final String tabId;
    private final String tabName;
    private final String tabRequestId;
    private final net.one97.storefront.modal.sfcommon.View view;

    public Tabbed1SortingViewHolder(IGridResponseUpdateListener iGridResponseUpdateListener, androidx.databinding.VI3TfJlk vI3TfJlk, CustomAction customAction, String str, String str2, String str3, String str4, net.one97.storefront.modal.sfcommon.View view) {
        super(vI3TfJlk, null, customAction);
        this.mGridResponseUpdateListener = iGridResponseUpdateListener;
        this.mViewDataBinding = vI3TfJlk;
        this.customAction = customAction;
        this.tabName = str;
        this.tabId = str2;
        this.tabRequestId = str3;
        this.tabBannerId = str4;
        this.view = view;
        if (vI3TfJlk instanceof Tabbed1ItemFilterBinding) {
            Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.Tabbed1ItemFilterBinding");
            ((Tabbed1ItemFilterBinding) vI3TfJlk).setCustomAction(this.customAction);
        }
    }

    public static /* synthetic */ void bind$default(Tabbed1SortingViewHolder tabbed1SortingViewHolder, CJRFilterItem cJRFilterItem, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        tabbed1SortingViewHolder.bind(cJRFilterItem, list, z10);
    }

    private final String getSelectedSortingKey(List<? extends CJRSortingKeys> sortingKeys, CJRFilterItem item) {
        for (CJRSortingKeys cJRSortingKeys : sortingKeys) {
            if (cJRSortingKeys.isSelected()) {
                return cJRSortingKeys.getName();
            }
        }
        return "Popular";
    }

    private final void handleFilterClickImpression(String title) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", "filter_" + title + "_clicked");
        net.one97.storefront.modal.sfcommon.View view = this.view;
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

    /* JADX WARN: Code duplicated, block: B:53:0x014b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0151  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c6  */
    public final void bind(CJRFilterItem item, List<? extends CJRSortingKeys> sortingKeys, boolean isSortApplied) {
        androidx.databinding.VI3TfJlk vI3TfJlk;
        View root;
        View root2;
        CJRFilterValue cJRFilterValue;
        String filterValuePrefix;
        View root3;
        Intrinsics.checkNotNullParameter(sortingKeys, "sortingKeys");
        this.mSortingKeys = sortingKeys;
        androidx.databinding.VI3TfJlk vI3TfJlk2 = this.mViewDataBinding;
        Intrinsics.checkNotNull(vI3TfJlk2);
        TextView textView = (TextView) vI3TfJlk2.getRoot().findViewById(R.id.filterTxtValue2);
        boolean z10 = false;
        if (textView == null || item == null) {
            isSortApplied = z10;
        } else {
            String title = item.getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
            if (StringsKt.contains$default((CharSequence) title, (CharSequence) "Sort", false, 2, (Object) null)) {
                textView.setText(getSelectedSortingKey(sortingKeys, item));
                androidx.databinding.VI3TfJlk vI3TfJlk3 = this.mViewDataBinding;
                if (vI3TfJlk3 != null && (root3 = vI3TfJlk3.getRoot()) != null) {
                    root3.setContentDescription(item.getTitle() + " " + ((Object) textView.getText()));
                }
            } else if (item.getFilterAppliedRange() == null || !item.getType().equals("range-slider")) {
                if (item.getFilterApplied() != null || item.getFilterApplied().size() <= 0) {
                    textView.setText(getContext().getResources().getString(R.string.filter_fixed_value));
                } else {
                    List<CJRFilterValue> filterApplied = item.getFilterApplied();
                    Intrinsics.checkNotNull(filterApplied, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.grid.CJRFilterValue>");
                    ArrayList arrayList = (ArrayList) filterApplied;
                    if (arrayList.isEmpty()) {
                        textView.setText(getContext().getResources().getString(R.string.filter_fixed_value));
                    } else {
                        if (arrayList.size() == 1) {
                            textView.setText(((CJRFilterValue) arrayList.get(0)).getName());
                        } else {
                            textView.setText("(" + arrayList.size() + ")");
                        }
                        z10 = true;
                    }
                }
                vI3TfJlk = this.mViewDataBinding;
                if (vI3TfJlk != null && (root = vI3TfJlk.getRoot()) != null) {
                    root.setContentDescription("Filter " + item.getTitle() + " " + ((Object) textView.getText()));
                }
                isSortApplied = z10;
            } else {
                CJRFilterValue filterAppliedRange = item.getFilterAppliedRange();
                if ((filterAppliedRange != null ? filterAppliedRange.getAbsoluteMin() : 0) <= 0) {
                    if (item.getFilterApplied() != null) {
                        textView.setText(getContext().getResources().getString(R.string.filter_fixed_value));
                    } else {
                        textView.setText(getContext().getResources().getString(R.string.filter_fixed_value));
                    }
                    vI3TfJlk = this.mViewDataBinding;
                    if (vI3TfJlk != null) {
                        root.setContentDescription("Filter " + item.getTitle() + " " + ((Object) textView.getText()));
                    }
                    isSortApplied = z10;
                } else {
                    CJRFilterValue filterAppliedRange2 = item.getFilterAppliedRange();
                    if ((filterAppliedRange2 != null ? filterAppliedRange2.getAbsoluteMax() : 0) > 0) {
                        CJRFilterValue filterAppliedRange3 = item.getFilterAppliedRange();
                        String string = filterAppliedRange3 != null ? Integer.valueOf(filterAppliedRange3.getAbsoluteMin()).toString() : null;
                        CJRFilterValue filterAppliedRange4 = item.getFilterAppliedRange();
                        String string2 = filterAppliedRange4 != null ? Integer.valueOf(filterAppliedRange4.getAbsoluteMax()).toString() : null;
                        String str = "";
                        if (item.getFilterValues() != null && item.getFilterValues().size() > 0 && (cJRFilterValue = item.getFilterValues().get(0)) != null && (filterValuePrefix = cJRFilterValue.getFilterValuePrefix()) != null) {
                            str = filterValuePrefix;
                        }
                        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                            textView.setText(str + " " + string + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str + " " + string2);
                            androidx.databinding.VI3TfJlk vI3TfJlk4 = this.mViewDataBinding;
                            if (vI3TfJlk4 != null && (root2 = vI3TfJlk4.getRoot()) != null) {
                                root2.setContentDescription("Filter " + item.getTitle() + " " + str + " " + string + " to " + str + " " + string2);
                            }
                            isSortApplied = true;
                        }
                    } else {
                        if (item.getFilterApplied() != null) {
                            textView.setText(getContext().getResources().getString(R.string.filter_fixed_value));
                        } else {
                            textView.setText(getContext().getResources().getString(R.string.filter_fixed_value));
                        }
                        vI3TfJlk = this.mViewDataBinding;
                        if (vI3TfJlk != null) {
                            root.setContentDescription("Filter " + item.getTitle() + " " + ((Object) textView.getText()));
                        }
                    }
                    isSortApplied = z10;
                }
            }
        }
        enableItemClick();
        androidx.databinding.VI3TfJlk vI3TfJlk5 = this.mViewDataBinding;
        Intrinsics.checkNotNull(vI3TfJlk5);
        vI3TfJlk5.setVariable(BR.item, item);
        androidx.databinding.VI3TfJlk vI3TfJlk6 = this.mViewDataBinding;
        Intrinsics.checkNotNull(vI3TfJlk6);
        vI3TfJlk6.setVariable(BR.handler, this);
        androidx.databinding.VI3TfJlk vI3TfJlk7 = this.mViewDataBinding;
        Intrinsics.checkNotNull(vI3TfJlk7);
        vI3TfJlk7.setVariable(BR.filterApplied, Boolean.valueOf(isSortApplied));
        androidx.databinding.VI3TfJlk vI3TfJlk8 = this.mViewDataBinding;
        Intrinsics.checkNotNull(vI3TfJlk8);
        vI3TfJlk8.executePendingBindings();
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGridResponseUpdateListener getMGridResponseUpdateListener() {
        return this.mGridResponseUpdateListener;
    }

    public final androidx.databinding.VI3TfJlk getMViewDataBinding() {
        return this.mViewDataBinding;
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

    public final net.one97.storefront.modal.sfcommon.View getView() {
        return this.view;
    }

    public final void handleFilterClick(CJRFilterItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String title = item.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        if (!StringsKt.contains$default((CharSequence) title, (CharSequence) "Sort", false, 2, (Object) null)) {
            if (this.mOnItemClickListener != null) {
                String title2 = item.getTitle();
                Intrinsics.checkNotNullExpressionValue(title2, "getTitle(...)");
                handleFilterClickImpression(title2);
                View.OnClickListener onClickListener = this.mOnItemClickListener;
                Intrinsics.checkNotNull(onClickListener);
                androidx.databinding.VI3TfJlk vI3TfJlk = this.mViewDataBinding;
                Intrinsics.checkNotNull(vI3TfJlk);
                onClickListener.onClick(vI3TfJlk.getRoot());
                return;
            }
            return;
        }
        sortClickImpression();
        SFTabbed1SortFilterFragment sFTabbed1SortFilterFragment = new SFTabbed1SortFilterFragment();
        SFTabbed1SortFilterFragment.Companion companion = SFTabbed1SortFilterFragment.INSTANCE;
        sFTabbed1SortFilterFragment.setArguments(companion.getDataBundle(this.mSortingKeys));
        companion.setCustomAction(this.customAction);
        sFTabbed1SortFilterFragment.setItemClickListener(this.mGridResponseUpdateListener);
        if (this.mSortingKeys != null) {
            androidx.databinding.VI3TfJlk vI3TfJlk2 = this.mViewDataBinding;
            Intrinsics.checkNotNull(vI3TfJlk2);
            Context context = vI3TfJlk2.getRoot().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            sFTabbed1SortFilterFragment.show(((FragmentActivity) context).getSupportFragmentManager(), sFTabbed1SortFilterFragment.getTag());
        }
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setMGridResponseUpdateListener(IGridResponseUpdateListener iGridResponseUpdateListener) {
        this.mGridResponseUpdateListener = iGridResponseUpdateListener;
    }

    public final void setMViewDataBinding(androidx.databinding.VI3TfJlk vI3TfJlk) {
        this.mViewDataBinding = vI3TfJlk;
    }

    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnItemClickListener = onClickListener;
    }

    private final void sortClickImpression() {
        HashMap<String, Object> map = new HashMap<>();
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mViewDataBinding;
        Intrinsics.checkNotNull(vI3TfJlk);
        map.put("event_label", "sort_" + ((Object) ((TextView) vI3TfJlk.getRoot().findViewById(R.id.filterTxtValue2)).getText()));
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", "sort_clicked");
        map.put("event_label2", "sort_default");
        net.one97.storefront.modal.sfcommon.View view = this.view;
        if (view != null) {
            String verticalName = view.getVerticalName();
            if (verticalName == null) {
                verticalName = "";
            }
            map.put("vertical_name", verticalName);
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
        map.put(unxpZGuGQEiNMG.WXUbMXFVht, str4 != null ? str4 : "");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }
}
