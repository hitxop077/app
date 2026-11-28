package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytScroll4xnItemBinding extends VI3TfJlk {
    public final ItemSmartGrpGridBinding accItem1;
    public final ItemSmartGrpGridBinding accItem2;
    public final ItemSmartGrpGridBinding accItem3;
    public final ItemSmartGrpGridBinding accItem4;
    public final LinearLayout accLlParent;
    protected Integer mActualPos1;
    protected Integer mActualPos2;
    protected Integer mActualPos3;
    protected Integer mActualPos4;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem1Model;
    protected Item mItem2Model;
    protected Item mItem3Model;
    protected Item mItem4Model;
    protected View mView;

    public LytScroll4xnItemBinding(Object obj, android.view.View view, int i10, ItemSmartGrpGridBinding itemSmartGrpGridBinding, ItemSmartGrpGridBinding itemSmartGrpGridBinding2, ItemSmartGrpGridBinding itemSmartGrpGridBinding3, ItemSmartGrpGridBinding itemSmartGrpGridBinding4, LinearLayout linearLayout) {
        super(obj, view, i10);
        this.accItem1 = itemSmartGrpGridBinding;
        this.accItem2 = itemSmartGrpGridBinding2;
        this.accItem3 = itemSmartGrpGridBinding3;
        this.accItem4 = itemSmartGrpGridBinding4;
        this.accLlParent = linearLayout;
    }

    public static LytScroll4xnItemBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytScroll4xnItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Integer getActualPos1() {
        return this.mActualPos1;
    }

    public Integer getActualPos2() {
        return this.mActualPos2;
    }

    public Integer getActualPos3() {
        return this.mActualPos3;
    }

    public Integer getActualPos4() {
        return this.mActualPos4;
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this.mHandler;
    }

    public Item getItem1Model() {
        return this.mItem1Model;
    }

    public Item getItem2Model() {
        return this.mItem2Model;
    }

    public Item getItem3Model() {
        return this.mItem3Model;
    }

    public Item getItem4Model() {
        return this.mItem4Model;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setActualPos1(Integer num);

    public abstract void setActualPos2(Integer num);

    public abstract void setActualPos3(Integer num);

    public abstract void setActualPos4(Integer num);

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem1Model(Item item);

    public abstract void setItem2Model(Item item);

    public abstract void setItem3Model(Item item);

    public abstract void setItem4Model(Item item);

    public abstract void setView(View view);

    @Deprecated
    public static LytScroll4xnItemBinding bind(android.view.View view, Object obj) {
        return (LytScroll4xnItemBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_scroll_4xn_item);
    }

    @Deprecated
    public static LytScroll4xnItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytScroll4xnItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_scroll_4xn_item, viewGroup, z10, obj);
    }

    public static LytScroll4xnItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytScroll4xnItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytScroll4xnItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_scroll_4xn_item, null, false, obj);
    }
}
