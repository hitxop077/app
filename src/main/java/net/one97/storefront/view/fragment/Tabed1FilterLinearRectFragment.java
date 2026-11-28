package net.one97.storefront.view.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import net.one97.storefront.databinding.SfTabed1FragmentFilterRectBinding;
import net.one97.storefront.listeners.ITabed1FilterValueListener;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.FilterValuesAdapter;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002LMB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0006\u0010:\u001a\u00020;J\b\u0010<\u001a\u00020;H\u0002J\u0006\u0010=\u001a\u00020;J\u0018\u0010>\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u0010?\u001a\u0004\u0018\u00010\u001bJ\u001e\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020\b2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\b\u0010D\u001a\u0004\u0018\u00010\u001bJ\u001a\u0010E\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010FH\u0016J\u001a\u0010G\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010FH\u0016J\n\u0010H\u001a\u0004\u0018\u00010IH\u0016J\u0012\u0010J\u001a\u00020;2\b\u0010K\u001a\u0004\u0018\u00010\u001bH\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010 \u001a\b\u0018\u00010!R\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006N"}, d2 = {"Lnet/one97/storefront/view/fragment/Tabed1FilterLinearRectFragment;", "Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;", "Lnet/one97/storefront/listeners/ITabed1FilterValueListener;", "Landroid/widget/Filterable;", "<init>", "()V", "mFilterValues", "", "Lnet/one97/storefront/modal/grid/CJRFilterValue;", "getMFilterValues", "()Ljava/util/List;", "setMFilterValues", "(Ljava/util/List;)V", "mFragmentBinding", "Lnet/one97/storefront/databinding/SfTabed1FragmentFilterRectBinding;", "getMFragmentBinding", "()Lnet/one97/storefront/databinding/SfTabed1FragmentFilterRectBinding;", "setMFragmentBinding", "(Lnet/one97/storefront/databinding/SfTabed1FragmentFilterRectBinding;)V", "mSelectedIDs", "", "", "getMSelectedIDs", "()Ljava/util/Set;", "setMSelectedIDs", "(Ljava/util/Set;)V", "mFilterItem", "Lnet/one97/storefront/modal/grid/CJRFilterItem;", "getMFilterItem", "()Lnet/one97/storefront/modal/grid/CJRFilterItem;", "setMFilterItem", "(Lnet/one97/storefront/modal/grid/CJRFilterItem;)V", "searchFilter", "Lnet/one97/storefront/view/fragment/Tabed1FilterLinearRectFragment$SearchFilter;", "getSearchFilter", "()Lnet/one97/storefront/view/fragment/Tabed1FilterLinearRectFragment$SearchFilter;", "setSearchFilter", "(Lnet/one97/storefront/view/fragment/Tabed1FilterLinearRectFragment$SearchFilter;)V", "adapter", "Lnet/one97/storefront/view/adapter/FilterValuesAdapter;", "getAdapter", "()Lnet/one97/storefront/view/adapter/FilterValuesAdapter;", "setAdapter", "(Lnet/one97/storefront/view/adapter/FilterValuesAdapter;)V", "darkMode", "", "getDarkMode", "()Z", "setDarkMode", "(Z)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setupRecyclerView", "", "handleBgOfSearch", "updateDataVariables", "modifySelectedValues", "filterItem", "checkIfFilterValueApplied", "cjrFilterValue", "appliedValues", "getSelectedIds", "getFilterItem", "getUpdatedFilterValues", "Landroid/util/Pair;", "getUpdatedFilterCategoryTitleAndValues", "getFilter", "Landroid/widget/Filter;", "onClear", "cjrFilterItem", "Companion", "SearchFilter", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabed1FilterLinearRectFragment extends SFTabbed1FilterDetailFragment implements ITabed1FilterValueListener, Filterable {
    private static CustomAction fragCustomAction;
    private FilterValuesAdapter adapter;
    private boolean darkMode;
    private CJRFilterItem mFilterItem;
    private List<? extends CJRFilterValue> mFilterValues;
    private SfTabed1FragmentFilterRectBinding mFragmentBinding;
    private Set<String> mSelectedIDs;
    private SearchFilter searchFilter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/view/fragment/Tabed1FilterLinearRectFragment$Companion;", "", "<init>", "()V", "fragCustomAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getFragCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setFragCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getInstance", "Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/grid/CJRFilterItem;", "customAction", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CustomAction getFragCustomAction() {
            return Tabed1FilterLinearRectFragment.fragCustomAction;
        }

        public final SFTabbed1FilterDetailFragment getInstance(CJRFilterItem item, CustomAction customAction) {
            Tabed1FilterLinearRectFragment tabed1FilterLinearRectFragment = new Tabed1FilterLinearRectFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(SFConstants.KEY_FILTER_ITEM, item);
            tabed1FilterLinearRectFragment.setArguments(bundle);
            setFragCustomAction(customAction);
            return tabed1FilterLinearRectFragment;
        }

        public final void setFragCustomAction(CustomAction customAction) {
            Tabed1FilterLinearRectFragment.fragCustomAction = customAction;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0014¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/view/fragment/Tabed1FilterLinearRectFragment$SearchFilter;", "Landroid/widget/Filter;", "<init>", "(Lnet/one97/storefront/view/fragment/Tabed1FilterLinearRectFragment;)V", "performFiltering", "Landroid/widget/Filter$FilterResults;", "constraint", "", "publishResults", "", "results", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class SearchFilter extends Filter {
        public SearchFilter() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence constraint) {
            Intrinsics.checkNotNullParameter(constraint, "constraint");
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (constraint.length() <= 0) {
                List<CJRFilterValue> mFilterValues = Tabed1FilterLinearRectFragment.this.getMFilterValues();
                Intrinsics.checkNotNull(mFilterValues);
                filterResults.count = mFilterValues.size();
                filterResults.values = Tabed1FilterLinearRectFragment.this.getMFilterValues();
                return filterResults;
            }
            ArrayList arrayList = new ArrayList();
            List<CJRFilterValue> mFilterValues2 = Tabed1FilterLinearRectFragment.this.getMFilterValues();
            Intrinsics.checkNotNull(mFilterValues2);
            for (CJRFilterValue cJRFilterValue : mFilterValues2) {
                constraint.length();
                cJRFilterValue.getName();
                constraint.toString();
                if (constraint.length() <= 3) {
                    String name = cJRFilterValue.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = name.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String string = constraint.toString();
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String lowerCase2 = string.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.startsWith$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
                        constraint.length();
                        cJRFilterValue.getName();
                        constraint.toString();
                        arrayList.add(cJRFilterValue);
                    }
                }
                if (constraint.length() > 3) {
                    String name2 = cJRFilterValue.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    Locale locale3 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                    String lowerCase3 = name2.toLowerCase(locale3);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    String string2 = constraint.toString();
                    Locale locale4 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                    String lowerCase4 = string2.toLowerCase(locale4);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) lowerCase4, false, 2, (Object) null)) {
                        constraint.length();
                        cJRFilterValue.getName();
                        constraint.toString();
                        arrayList.add(cJRFilterValue);
                    }
                }
            }
            filterResults.count = arrayList.size();
            filterResults.values = arrayList;
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence constraint, Filter.FilterResults results) {
            Intrinsics.checkNotNullParameter(constraint, "constraint");
            Intrinsics.checkNotNullParameter(results, "results");
            Object obj = results.values;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<net.one97.storefront.modal.grid.CJRFilterValue>");
            FilterValuesAdapter adapter = Tabed1FilterLinearRectFragment.this.getAdapter();
            Intrinsics.checkNotNull(adapter);
            adapter.updateFilterValueList((List) obj);
        }
    }

    private final void handleBgOfSearch() {
        EditText editText;
        EditText editText2;
        SFBaseImageView sFBaseImageView;
        LinearLayout linearLayout;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(contextRequireContext, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.sf_white, null, fragCustomAction), false, 4, null);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(contextRequireContext2, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.CTA_BORDER_NEUTRAL_WEAK, R.color.color_EBEBEB, null, fragCustomAction), false, 4, null);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        int iResolveColor$default3 = SFPaletteUtility.resolveColor$default(contextRequireContext3, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.title_color_regular, null, fragCustomAction), false, 4, null);
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), R.drawable.sf_round_sqaure);
        Intrinsics.checkNotNull(drawableOsx7Pl0E, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableOsx7Pl0E;
        gradientDrawable.clearColorFilter();
        try {
            gradientDrawable.setColor(iResolveColor$default);
            gradientDrawable.setStroke(PriceRangeSeekBar.dpToPx(getContext(), 1), iResolveColor$default2);
        } catch (Exception e10) {
            WidgetUtil.INSTANCE.getTAG();
            e10.getMessage();
        }
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding = this.mFragmentBinding;
        if (sfTabed1FragmentFilterRectBinding != null && (linearLayout = sfTabed1FragmentFilterRectBinding.lytSearch) != null) {
            linearLayout.setBackground(gradientDrawable);
        }
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding2 = this.mFragmentBinding;
        if (sfTabed1FragmentFilterRectBinding2 != null && (sFBaseImageView = sfTabed1FragmentFilterRectBinding2.searchIcon) != null) {
            CommonColorBindings.filterSearchIconTint(sFBaseImageView, fragCustomAction);
        }
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding3 = this.mFragmentBinding;
        if (sfTabed1FragmentFilterRectBinding3 != null && (editText2 = sfTabed1FragmentFilterRectBinding3.searchTxt) != null) {
            editText2.setTextColor(iResolveColor$default3);
        }
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding4 = this.mFragmentBinding;
        if (sfTabed1FragmentFilterRectBinding4 == null || (editText = sfTabed1FragmentFilterRectBinding4.searchTxt) == null) {
            return;
        }
        editText.setHintTextColor(iResolveColor$default3);
    }

    public final boolean checkIfFilterValueApplied(CJRFilterValue cjrFilterValue, List<? extends CJRFilterValue> appliedValues) {
        Intrinsics.checkNotNullParameter(cjrFilterValue, "cjrFilterValue");
        if (appliedValues != null && !appliedValues.isEmpty()) {
            int size = appliedValues.size();
            for (int i10 = 0; i10 < size; i10++) {
                CJRFilterValue cJRFilterValue = appliedValues.get(i10);
                if (cJRFilterValue != null && Intrinsics.areEqual(cJRFilterValue, cjrFilterValue)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final FilterValuesAdapter getAdapter() {
        return this.adapter;
    }

    public final boolean getDarkMode() {
        return this.darkMode;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.searchFilter == null) {
            this.searchFilter = new SearchFilter();
        }
        return this.searchFilter;
    }

    public final CJRFilterItem getFilterItem() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(SFConstants.KEY_FILTER_ITEM)) {
            return null;
        }
        return (CJRFilterItem) arguments.get(SFConstants.KEY_FILTER_ITEM);
    }

    public final CJRFilterItem getMFilterItem() {
        return this.mFilterItem;
    }

    public final List<CJRFilterValue> getMFilterValues() {
        return this.mFilterValues;
    }

    public final SfTabed1FragmentFilterRectBinding getMFragmentBinding() {
        return this.mFragmentBinding;
    }

    public final Set<String> getMSelectedIDs() {
        return this.mSelectedIDs;
    }

    public final SearchFilter getSearchFilter() {
        return this.searchFilter;
    }

    public final Set<String> getSelectedIds() {
        HashSet hashSet = new HashSet();
        List<? extends CJRFilterValue> list = this.mFilterValues;
        Intrinsics.checkNotNull(list);
        for (CJRFilterValue cJRFilterValue : list) {
            if (cJRFilterValue.isChecked()) {
                hashSet.add(cJRFilterValue.getID());
            }
        }
        return hashSet;
    }

    @Override // net.one97.storefront.listeners.ITabed1FilterValueListener
    public Pair<String, String> getUpdatedFilterCategoryTitleAndValues() {
        String cSVValue = Utils.getCSVValue(this.mSelectedIDs);
        CJRFilterItem cJRFilterItem = this.mFilterItem;
        return new Pair<>(cJRFilterItem != null ? cJRFilterItem.getTitle() : null, cSVValue);
    }

    @Override // net.one97.storefront.listeners.ITabed1FilterValueListener
    public Pair<String, String> getUpdatedFilterValues() {
        String cSVValue = Utils.getCSVValue(this.mSelectedIDs);
        CJRFilterItem cJRFilterItem = this.mFilterItem;
        Intrinsics.checkNotNull(cJRFilterItem);
        return new Pair<>(cJRFilterItem.getFilterParam(), cSVValue);
    }

    public final List<CJRFilterValue> modifySelectedValues(CJRFilterItem filterItem) {
        List<CJRFilterValue> filterValues = filterItem != null ? filterItem.getFilterValues() : null;
        List<CJRFilterValue> filterApplied = filterItem != null ? filterItem.getFilterApplied() : null;
        ArrayList arrayList = new ArrayList();
        Iterator<CJRFilterValue> it2 = filterValues != null ? filterValues.iterator() : null;
        if (it2 != null) {
            while (it2.hasNext()) {
                CJRFilterValue next = it2.next();
                Intrinsics.checkNotNull(next);
                if (checkIfFilterValueApplied(next, filterApplied)) {
                    next.setChecked(true);
                    arrayList.add(next);
                    it2.remove();
                } else {
                    next.setChecked(false);
                }
            }
        }
        if (filterValues != null) {
            arrayList.addAll(filterValues);
        }
        if (filterItem != null) {
            filterItem.setFilterValues(arrayList);
        }
        return arrayList;
    }

    @Override // net.one97.storefront.view.fragment.SFTabbed1FilterDetailFragment
    public void onClear(CJRFilterItem cjrFilterItem) {
        this.mFilterItem = cjrFilterItem;
        updateDataVariables();
        FilterValuesAdapter filterValuesAdapter = this.adapter;
        if (filterValuesAdapter != null) {
            Intrinsics.checkNotNull(filterValuesAdapter);
            filterValuesAdapter.updateData(this.mFilterItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding = (SfTabed1FragmentFilterRectBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.sf_tabed1_fragment_filter_rect, container, false);
        this.mFragmentBinding = sfTabed1FragmentFilterRectBinding;
        if (sfTabed1FragmentFilterRectBinding != null) {
            sfTabed1FragmentFilterRectBinding.setCustomAction(fragCustomAction);
        }
        this.mFilterItem = getFilterItem();
        setupRecyclerView();
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding2 = this.mFragmentBinding;
        if (sfTabed1FragmentFilterRectBinding2 != null) {
            return sfTabed1FragmentFilterRectBinding2.getRoot();
        }
        return null;
    }

    public final void setAdapter(FilterValuesAdapter filterValuesAdapter) {
        this.adapter = filterValuesAdapter;
    }

    public final void setDarkMode(boolean z10) {
        this.darkMode = z10;
    }

    public final void setMFilterItem(CJRFilterItem cJRFilterItem) {
        this.mFilterItem = cJRFilterItem;
    }

    public final void setMFilterValues(List<? extends CJRFilterValue> list) {
        this.mFilterValues = list;
    }

    public final void setMFragmentBinding(SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding) {
        this.mFragmentBinding = sfTabed1FragmentFilterRectBinding;
    }

    public final void setMSelectedIDs(Set<String> set) {
        this.mSelectedIDs = set;
    }

    public final void setSearchFilter(SearchFilter searchFilter) {
        this.searchFilter = searchFilter;
    }

    public final void setupRecyclerView() {
        RecyclerView recyclerView;
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding;
        LinearLayout linearLayout;
        List<CJRFilterValue> filterValues;
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding2 = this.mFragmentBinding;
        EditText editText = sfTabed1FragmentFilterRectBinding2 != null ? sfTabed1FragmentFilterRectBinding2.searchTxt : null;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: net.one97.storefront.view.fragment.Tabed1FilterLinearRectFragment.setupRecyclerView.1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s10) {
                    Intrinsics.checkNotNullParameter(s10, "s");
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s10, "s");
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s10, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s10, "s");
                    Objects.toString(s10);
                    Filter filter = Tabed1FilterLinearRectFragment.this.getFilter();
                    if (filter != null) {
                        filter.filter(s10);
                    }
                }
            });
        }
        CJRFilterItem cJRFilterItem = this.mFilterItem;
        if (((cJRFilterItem == null || (filterValues = cJRFilterItem.getFilterValues()) == null) ? 0 : filterValues.size()) > 9 && (sfTabed1FragmentFilterRectBinding = this.mFragmentBinding) != null && (linearLayout = sfTabed1FragmentFilterRectBinding.lytSearch) != null) {
            linearLayout.setVisibility(0);
        }
        updateDataVariables();
        CJRFilterItem cJRFilterItem2 = this.mFilterItem;
        Set<String> set = this.mSelectedIDs;
        Intrinsics.checkNotNull(cJRFilterItem2);
        String filterParam = cJRFilterItem2.getFilterParam();
        CJRFilterItem filterItem = getFilterItem();
        String type = filterItem != null ? filterItem.getType() : null;
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding3 = this.mFragmentBinding;
        FilterValuesAdapter filterValuesAdapter = new FilterValuesAdapter(cJRFilterItem2, set, filterParam, type, sfTabed1FragmentFilterRectBinding3 != null ? sfTabed1FragmentFilterRectBinding3.rvFilterValues : null, fragCustomAction);
        this.adapter = filterValuesAdapter;
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding4 = this.mFragmentBinding;
        if (sfTabed1FragmentFilterRectBinding4 != null && (recyclerView = sfTabed1FragmentFilterRectBinding4.rvFilterValues) != null) {
            recyclerView.setAdapter(filterValuesAdapter);
        }
        this.darkMode = false;
        handleBgOfSearch();
    }

    public final void updateDataVariables() {
        TextView textView;
        List<CJRFilterValue> filterValues;
        TextView textView2;
        this.mFilterValues = modifySelectedValues(this.mFilterItem);
        this.mSelectedIDs = getSelectedIds();
        CJRFilterItem cJRFilterItem = this.mFilterItem;
        if (cJRFilterItem == null || (filterValues = cJRFilterItem.getFilterValues()) == null || !(!filterValues.isEmpty())) {
            SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding = this.mFragmentBinding;
            if (sfTabed1FragmentFilterRectBinding == null || (textView = sfTabed1FragmentFilterRectBinding.noFilter) == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        SfTabed1FragmentFilterRectBinding sfTabed1FragmentFilterRectBinding2 = this.mFragmentBinding;
        if (sfTabed1FragmentFilterRectBinding2 == null || (textView2 = sfTabed1FragmentFilterRectBinding2.noFilter) == null) {
            return;
        }
        textView2.setVisibility(8);
    }
}
