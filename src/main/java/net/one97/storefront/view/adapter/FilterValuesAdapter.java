package net.one97.storefront.view.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.ItemFilterLinearRectBinding;
import net.one97.storefront.databinding.ItemFilterRadioButtonBinding;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FilterValuesAdapter extends RecyclerView.GU39Hcg {
    private static final String TAG = "FilterValuesAdapter";
    CustomAction customAction;
    private CJRFilterItem filterItem;
    private String mFilterParam;
    private List<CJRFilterValue> mFilterValueList;
    private Set<String> mSelectedIDs;
    private RecyclerView rv;
    private boolean showBrandSection;
    private String type;
    int oldPosition = -1;
    ArrayList<CJRFilterValue> appliedFilterList = new ArrayList<>();

    /* JADX INFO: compiled from: Obfuscated */
    public class FilterValuesItemHolder extends RecyclerView.GMtmhHQ {
        private final ItemFilterLinearRectBinding mItemViewBinding;

        public FilterValuesItemHolder(CustomAction customAction, ItemFilterLinearRectBinding itemFilterLinearRectBinding) {
            super(itemFilterLinearRectBinding.getRoot());
            this.mItemViewBinding = itemFilterLinearRectBinding;
            itemFilterLinearRectBinding.setCustomAction(customAction);
            boolean zIsDarkModeEnabled = CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction);
            itemFilterLinearRectBinding.colorImageView.setButtonDrawable(FilterValuesAdapter.this.buildTintedSelector(itemFilterLinearRectBinding.getRoot().getContext(), zIsDarkModeEnabled ? R.drawable.tabbed1_sf_filtered_checkbox_dark : R.drawable.sf_filter_checkbox, zIsDarkModeEnabled ? R.drawable.tabbed1_sf_filter_checkbox_off_dark : R.drawable.sf_filter_checkbox_off, customAction));
        }

        private Drawable getParsedColor(CJRFilterValue cJRFilterValue) {
            try {
                return new ColorDrawable(Color.parseColor(cJRFilterValue.getmColorCode()));
            } catch (Exception unused) {
                return new ColorDrawable(-1);
            }
        }

        private void setColor(CJRFilterValue cJRFilterValue, View view) {
            if (TextUtils.isEmpty(cJRFilterValue.getmColorCode()) || view == null) {
                return;
            }
            try {
                try {
                    view.setBackground(getParsedColor(cJRFilterValue));
                } catch (Exception unused) {
                    if (view.getContext() != null) {
                        view.setBackground(new ColorDrawable(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), R.color.sf_white)));
                    }
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }

        private void setSelected(String str, boolean z10) {
            if (z10) {
                FilterValuesAdapter.this.mSelectedIDs.add(str);
            } else {
                FilterValuesAdapter.this.mSelectedIDs.remove(str);
            }
        }

        public void bind(CJRFilterValue cJRFilterValue, Integer num) {
            if (FilterValuesAdapter.this.mFilterParam != null && FilterValuesAdapter.this.mFilterParam.equals("color_filter") && cJRFilterValue.getmColorCode() != null) {
                View root = this.mItemViewBinding.getRoot();
                int i10 = R.id.colorImageView;
                if (root.findViewById(i10) instanceof CheckBox) {
                    ((CheckBox) this.mItemViewBinding.getRoot().findViewById(i10)).setVisibility(0);
                } else if (this.mItemViewBinding.getRoot().findViewById(i10) instanceof RadioButton) {
                    RadioButton radioButton = (RadioButton) this.mItemViewBinding.getRoot().findViewById(i10);
                    radioButton.setVisibility(0);
                    setColor(cJRFilterValue, radioButton);
                }
            }
            boolean zIsChecked = cJRFilterValue.isChecked();
            this.mItemViewBinding.setIsApplied(Boolean.valueOf(zIsChecked));
            setSelected(cJRFilterValue.getID(), zIsChecked);
            this.mItemViewBinding.colorImageView.setChecked(zIsChecked);
            this.mItemViewBinding.setItem(cJRFilterValue);
            this.mItemViewBinding.setPosition(num);
            this.mItemViewBinding.setHandler(this);
            if (num.intValue() == FilterValuesAdapter.this.getItemCount() - 1) {
                this.mItemViewBinding.divider.setVisibility(8);
            } else {
                this.mItemViewBinding.divider.setVisibility(0);
                CommonColorBindings.tabbed1FilterValueDivider(this.mItemViewBinding.divider, FilterValuesAdapter.this.customAction);
            }
            this.mItemViewBinding.executePendingBindings();
        }

        public void onFilterSelected(int i10, CJRFilterValue cJRFilterValue) {
            LogUtils.d(FilterValuesAdapter.TAG, "onFilterSelected: position [" + i10 + "] name [" + cJRFilterValue.getName() + "]");
            boolean zIsChecked = cJRFilterValue.isChecked();
            boolean z10 = zIsChecked ^ true;
            setSelected(cJRFilterValue.getID(), z10);
            FilterValuesAdapter.this.appliedFilterList = new ArrayList<>(FilterValuesAdapter.this.filterItem.getFilterApplied());
            if (zIsChecked) {
                FilterValuesAdapter.this.appliedFilterList.remove(cJRFilterValue);
                LogUtils.d(FilterValuesAdapter.TAG, "appliedFilterList REMOVE== " + FilterValuesAdapter.this.appliedFilterList);
            } else {
                FilterValuesAdapter.this.appliedFilterList.add(cJRFilterValue);
                LogUtils.d(FilterValuesAdapter.TAG, "appliedFilterList ADD== " + FilterValuesAdapter.this.appliedFilterList);
            }
            LogUtils.d(FilterValuesAdapter.TAG, "appliedFilterList end== " + FilterValuesAdapter.this.appliedFilterList.size());
            FilterValuesAdapter.this.filterItem.setFilterApplied(FilterValuesAdapter.this.appliedFilterList);
            ((CJRFilterValue) FilterValuesAdapter.this.mFilterValueList.get(i10)).setChecked(z10);
            FilterValuesAdapter filterValuesAdapter = FilterValuesAdapter.this;
            filterValuesAdapter.notifyItemChanged(i10, filterValuesAdapter.mFilterValueList);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class FilterValuesRadioItemHolder extends RecyclerView.GMtmhHQ {
        private final CustomAction mCustomAction;
        private final ItemFilterRadioButtonBinding mItemViewBinding;

        public FilterValuesRadioItemHolder(CustomAction customAction, ItemFilterRadioButtonBinding itemFilterRadioButtonBinding) {
            super(itemFilterRadioButtonBinding.getRoot());
            this.mItemViewBinding = itemFilterRadioButtonBinding;
            this.mCustomAction = customAction;
            itemFilterRadioButtonBinding.setCustomAction(customAction);
            itemFilterRadioButtonBinding.colorImageView.setButtonDrawable(FilterValuesAdapter.this.buildTintedSelector(itemFilterRadioButtonBinding.getRoot().getContext(), R.drawable.sf_radio_button_selected, CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction) ? R.drawable.sf_filter_radio_dark_button : R.drawable.sf_radio_button_deselected, customAction));
        }

        private void setSelected(String str, boolean z10) {
            if (z10) {
                FilterValuesAdapter.this.mSelectedIDs.add(str);
            } else {
                FilterValuesAdapter.this.mSelectedIDs.remove(str);
            }
        }

        public void bind(CJRFilterValue cJRFilterValue, Integer num) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            Drawable placeholderDrawable = SFUtils.isDarkUIType(this.mCustomAction) ? ImageUtility.getPlaceholderDrawable(this.itemView.getContext(), this.mCustomAction) : fc6oya3h.RFQ3AA8.osx7Pl0E(this.itemView.getContext(), R.drawable.sf_grid_placeholder_tabbed1);
            handleRadioButton(cJRFilterValue);
            this.mItemViewBinding.setItem(cJRFilterValue);
            this.mItemViewBinding.setPosition(num);
            this.mItemViewBinding.setHandler(this);
            com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.itemView.getContext()).ivfTYNl(B7.AAnYcst.ALL).pIeOLUO0(cJRFilterValue.getImage()).aB0u11(placeholderDrawable).oFBLnx7(this.mItemViewBinding.ivRadioPlaceholder);
            if (num.intValue() == FilterValuesAdapter.this.getItemCount() - 1) {
                this.mItemViewBinding.divider.setVisibility(8);
            } else {
                this.mItemViewBinding.divider.setVisibility(0);
                CommonColorBindings.tabbed1FilterValueDivider(this.mItemViewBinding.divider, FilterValuesAdapter.this.customAction);
            }
            this.mItemViewBinding.executePendingBindings();
        }

        public void handleRadioButton(CJRFilterValue cJRFilterValue) {
            boolean zIsChecked = cJRFilterValue.isChecked();
            this.mItemViewBinding.colorImageView.setChecked(zIsChecked);
            LogUtils.d(FilterValuesAdapter.TAG, "onFilterSelected:isChecked == " + zIsChecked + " , name == " + cJRFilterValue.getName());
            setSelected(cJRFilterValue.getID(), zIsChecked);
        }

        public void onFilterSelected(int i10, CJRFilterValue cJRFilterValue) {
            LogUtils.d(FilterValuesAdapter.TAG, "onFilterSelected: position [" + i10 + "] name [" + cJRFilterValue.getName() + "]");
            LogUtils.d(FilterValuesAdapter.TAG, "onFilterSelected: position [" + i10 + "] name [" + cJRFilterValue.getName() + "]");
            boolean zIsChecked = cJRFilterValue.isChecked();
            boolean z10 = zIsChecked ^ true;
            FilterValuesAdapter.this.appliedFilterList = new ArrayList<>(FilterValuesAdapter.this.filterItem.getFilterApplied());
            FilterValuesAdapter.this.appliedFilterList.clear();
            for (int i11 = 0; i11 < FilterValuesAdapter.this.mFilterValueList.size(); i11++) {
                ((CJRFilterValue) FilterValuesAdapter.this.mFilterValueList.get(i11)).setChecked(false);
                setSelected(((CJRFilterValue) FilterValuesAdapter.this.mFilterValueList.get(i11)).getID(), false);
            }
            this.mItemViewBinding.colorImageView.setChecked(z10);
            setSelected(cJRFilterValue.getID(), z10);
            ((CJRFilterValue) FilterValuesAdapter.this.mFilterValueList.get(i10)).setChecked(z10);
            FilterValuesAdapter.this.oldPosition = i10;
            LogUtils.d(FilterValuesAdapter.TAG, "appliedFilterList CLEAR == " + FilterValuesAdapter.this.appliedFilterList);
            if (zIsChecked) {
                FilterValuesAdapter.this.appliedFilterList.remove(cJRFilterValue);
            } else {
                FilterValuesAdapter.this.appliedFilterList.add(cJRFilterValue);
            }
            LogUtils.d(FilterValuesAdapter.TAG, "appliedFilterList ADD OR REMOVE == " + FilterValuesAdapter.this.appliedFilterList);
            LogUtils.d(FilterValuesAdapter.TAG, "appliedFilterList ADD OR REMOVE == " + FilterValuesAdapter.this.appliedFilterList.size());
            FilterValuesAdapter.this.filterItem.setFilterApplied(FilterValuesAdapter.this.appliedFilterList);
            Bundle bundle = new Bundle();
            bundle.putBoolean("RADIO_TOGGLE_SELECT_POS", true);
            FilterValuesAdapter filterValuesAdapter = FilterValuesAdapter.this;
            filterValuesAdapter.notifyItemRangeChanged(0, filterValuesAdapter.getItemCount(), bundle);
        }
    }

    public FilterValuesAdapter(CJRFilterItem cJRFilterItem, Set<String> set, String str, String str2, RecyclerView recyclerView, CustomAction customAction) {
        this.filterItem = cJRFilterItem;
        sortFilterValues(cJRFilterItem);
        this.mFilterValueList = cJRFilterItem.getFilterValues();
        this.mSelectedIDs = set;
        this.mFilterParam = str;
        this.type = str2;
        this.rv = recyclerView;
        this.customAction = customAction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable buildTintedSelector(Context context, int i10, int i11, CustomAction customAction) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
        if (drawableOsx7Pl0E != null) {
            drawableOsx7Pl0E = drawableOsx7Pl0E.mutate();
            drawableOsx7Pl0E.setColorFilter(SFPaletteUtility.resolveColor(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_PRIMARY_STRONG, R.color.color_004299, null, customAction)), PorterDuff.Mode.SRC_IN);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, drawableOsx7Pl0E);
        stateListDrawable.addState(new int[0], fc6oya3h.RFQ3AA8.osx7Pl0E(context, i11));
        return stateListDrawable;
    }

    public static /* synthetic */ int rjljd6i(CJRFilterValue cJRFilterValue, CJRFilterValue cJRFilterValue2) {
        if (cJRFilterValue.isPopular() == cJRFilterValue2.isPopular()) {
            return 0;
        }
        return (!cJRFilterValue.isPopular() || cJRFilterValue2.isPopular()) ? 1 : -1;
    }

    private void sortFilterValues(CJRFilterItem cJRFilterItem) {
        ArrayList arrayList;
        if (cJRFilterItem == null || TextUtils.isEmpty(cJRFilterItem.getFilterParam()) || !"brand".equalsIgnoreCase(cJRFilterItem.getFilterParam()) || (arrayList = (ArrayList) cJRFilterItem.getFilterValues()) == null || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new Comparator() { // from class: net.one97.storefront.view.adapter.LNd998w
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return FilterValuesAdapter.rjljd6i((CJRFilterValue) obj, (CJRFilterValue) obj2);
            }
        });
        this.showBrandSection = ((CJRFilterValue) arrayList.get(0)).isPopular();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<CJRFilterValue> list = this.mFilterValueList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return "linear-rectangular".equals(this.type) ? new FilterValuesItemHolder(this.customAction, (ItemFilterLinearRectBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_filter_linear_rect)) : new FilterValuesRadioItemHolder(this.customAction, (ItemFilterRadioButtonBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_filter_radio_button));
    }

    public void updateData(CJRFilterItem cJRFilterItem) {
        this.mFilterValueList = cJRFilterItem.getFilterValues();
        this.mFilterParam = cJRFilterItem.getFilterParam();
        notifyDataSetChanged();
    }

    public void updateFilterValueList(List<CJRFilterValue> list) {
        this.mFilterValueList = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List<Object> list) {
        super.onBindViewHolder(gMtmhHQ, i10, list);
        if (gMtmhHQ instanceof FilterValuesItemHolder) {
            ((FilterValuesItemHolder) gMtmhHQ).bind(this.mFilterValueList.get(i10), Integer.valueOf(i10));
            return;
        }
        if (list.isEmpty()) {
            ((FilterValuesRadioItemHolder) gMtmhHQ).bind(this.mFilterValueList.get(i10), Integer.valueOf(i10));
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if ((list.get(i11) instanceof Bundle) && ((Bundle) list.get(i11)).getBoolean("RADIO_TOGGLE_SELECT_POS")) {
                ((FilterValuesRadioItemHolder) gMtmhHQ).handleRadioButton(this.mFilterValueList.get(i10));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
    }
}
