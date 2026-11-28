package net.one97.storefront.view.adapter;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LytCategorySelectedBinding;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.view.actions.ICategoryClickListener;
import net.one97.storefront.view.actions.ICategoryGaListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001b\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R&\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00190#j\b\u0012\u0004\u0012\u00020\u0019`$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lnet/one97/storefront/view/adapter/SFCategoryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/view/actions/ICategoryClickListener;", "clickListener", "Lnet/one97/storefront/view/actions/ICategoryGaListener;", "gaListener", "", "isDarkModeEnable", "<init>", "(Lnet/one97/storefront/view/actions/ICategoryClickListener;Lnet/one97/storefront/view/actions/ICategoryGaListener;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "", "", "list", "updateList", "(Ljava/util/List;)V", "updateSelectedPosition", "(I)V", "getSelectedPosition", "Lnet/one97/storefront/view/actions/ICategoryClickListener;", "Lnet/one97/storefront/view/actions/ICategoryGaListener;", "Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "categoryList", "Ljava/util/ArrayList;", "selectedPosition", "I", "SelectedCatergoryVH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFCategoryAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private ArrayList<String> categoryList;
    private final ICategoryClickListener clickListener;
    private final ICategoryGaListener gaListener;
    private final boolean isDarkModeEnable;
    private int selectedPosition;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/adapter/SFCategoryAdapter$SelectedCatergoryVH;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/databinding/LytCategorySelectedBinding;", "binding", "Lnet/one97/storefront/view/actions/ICategoryClickListener;", "clickListener", "Lnet/one97/storefront/view/actions/ICategoryGaListener;", "gaListener", "<init>", "(Lnet/one97/storefront/databinding/LytCategorySelectedBinding;Lnet/one97/storefront/view/actions/ICategoryClickListener;Lnet/one97/storefront/view/actions/ICategoryGaListener;)V", "", "category", "", "isCurrentItem", "", "setContentDesc", "(Ljava/lang/String;Z)V", "", "position", "isDarkModeEnable", "bindView", "(Ljava/lang/String;ZIZ)V", "Lnet/one97/storefront/databinding/LytCategorySelectedBinding;", "Lnet/one97/storefront/view/actions/ICategoryClickListener;", "Lnet/one97/storefront/view/actions/ICategoryGaListener;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SelectedCatergoryVH extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private final LytCategorySelectedBinding binding;
        private final ICategoryClickListener clickListener;
        private final ICategoryGaListener gaListener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedCatergoryVH(LytCategorySelectedBinding binding, ICategoryClickListener clickListener, ICategoryGaListener gaListener) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            Intrinsics.checkNotNullParameter(gaListener, "gaListener");
            this.binding = binding;
            this.clickListener = clickListener;
            this.gaListener = gaListener;
        }

        private final void setContentDesc(String category, boolean isCurrentItem) {
            ConstraintLayout constraintLayout = this.binding.clParent;
            if (isCurrentItem) {
                category = "Selected " + category;
            }
            constraintLayout.setContentDescription(category);
        }

        public final void bindView(String category, boolean isCurrentItem, int position, boolean isDarkModeEnable) {
            Intrinsics.checkNotNullParameter(category, "category");
            this.binding.setIsSelected(Boolean.valueOf(isCurrentItem));
            this.binding.setCategory(category);
            this.binding.setHandler(this.clickListener);
            this.binding.setPosition(Integer.valueOf(position));
            this.binding.executePendingBindings();
            if (isCurrentItem) {
                this.binding.txvCategory.setTypeface(Typeface.DEFAULT_BOLD);
                if (isDarkModeEnable) {
                    LytCategorySelectedBinding lytCategorySelectedBinding = this.binding;
                    lytCategorySelectedBinding.clParent.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(lytCategorySelectedBinding.getRoot().getContext(), R.color.widget_bg_color_dark));
                } else {
                    LytCategorySelectedBinding lytCategorySelectedBinding2 = this.binding;
                    lytCategorySelectedBinding2.clParent.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(lytCategorySelectedBinding2.getRoot().getContext(), R.color.sf_new_white));
                }
            } else {
                this.binding.txvCategory.setTypeface(Typeface.DEFAULT);
                if (isDarkModeEnable) {
                    LytCategorySelectedBinding lytCategorySelectedBinding3 = this.binding;
                    lytCategorySelectedBinding3.clParent.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(lytCategorySelectedBinding3.getRoot().getContext(), R.color.sf_color_dark_background_offset_strong));
                } else {
                    LytCategorySelectedBinding lytCategorySelectedBinding4 = this.binding;
                    lytCategorySelectedBinding4.clParent.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(lytCategorySelectedBinding4.getRoot().getContext(), R.color.gray_background_color));
                }
            }
            this.binding.clParent.setClickable(!isCurrentItem);
            setContentDesc(category, isCurrentItem);
        }
    }

    public /* synthetic */ SFCategoryAdapter(ICategoryClickListener iCategoryClickListener, ICategoryGaListener iCategoryGaListener, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(iCategoryClickListener, iCategoryGaListener, (i10 & 4) != 0 ? false : z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.categoryList.size();
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SelectedCatergoryVH selectedCatergoryVH = (SelectedCatergoryVH) holder;
        String str = this.categoryList.get(position);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        selectedCatergoryVH.bindView(str, position == this.selectedPosition, position, this.isDarkModeEnable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LytCategorySelectedBinding lytCategorySelectedBinding = (LytCategorySelectedBinding) DataBindingUtils.getViewBinding(parent, R.layout.lyt_category_selected);
        if (this.isDarkModeEnable) {
            lytCategorySelectedBinding.txvCategory.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(parent.getContext(), R.color.title_color_dark));
            lytCategorySelectedBinding.divider.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(parent.getContext(), R.color.widget_border_color_dark));
            Drawable background = lytCategorySelectedBinding.selectedView.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(parent.getContext(), R.color.sf_color_dark_background_primary_strong)));
            lytCategorySelectedBinding.clParent.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(parent.getContext(), R.color.sf_color_dark_background_offset_weak));
        }
        Intrinsics.checkNotNull(lytCategorySelectedBinding);
        return new SelectedCatergoryVH(lytCategorySelectedBinding, this.clickListener, this.gaListener);
    }

    public final void updateList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.categoryList.clear();
        this.categoryList.addAll(list);
        notifyDataSetChanged();
    }

    public final void updateSelectedPosition(int position) {
        if (position == this.selectedPosition || position >= this.categoryList.size()) {
            return;
        }
        int i10 = this.selectedPosition;
        this.selectedPosition = position;
        notifyItemChanged(i10);
        notifyItemChanged(position);
    }

    public SFCategoryAdapter(ICategoryClickListener clickListener, ICategoryGaListener gaListener, boolean z10) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(gaListener, "gaListener");
        this.clickListener = clickListener;
        this.gaListener = gaListener;
        this.isDarkModeEnable = z10;
        this.categoryList = new ArrayList<>();
    }
}
