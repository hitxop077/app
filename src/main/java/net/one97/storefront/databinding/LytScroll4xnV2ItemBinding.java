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
public abstract class LytScroll4xnV2ItemBinding extends VI3TfJlk {
    public final LinearLayout accClParent;
    public final ItemSmartGrpGridBinding accItem1;
    public final ItemSmartGrpGridBinding accItem2;
    public final ItemSmartGrpGridBinding accItem3;
    public final ItemSmartGrpGridBinding accItem4;
    public final ItemSmartGrpGridBinding accItem5;
    public final ItemSmartGrpGridBinding accItem6;
    public final ItemSmartGrpGridBinding accItem7;
    public final ItemSmartGrpGridBinding accItem8;
    public final LinearLayout llBottom;
    public final LinearLayout llTop;
    protected Integer mActualPos1;
    protected Integer mActualPos2;
    protected Integer mActualPos3;
    protected Integer mActualPos4;
    protected Integer mActualPos5;
    protected Integer mActualPos6;
    protected Integer mActualPos7;
    protected Integer mActualPos8;
    protected CustomAction mCustomAction;
    protected ClickableRVChildViewHolder mHandler;
    protected Item mItem1Model;
    protected Item mItem2Model;
    protected Item mItem3Model;
    protected Item mItem4Model;
    protected Item mItem5Model;
    protected Item mItem6Model;
    protected Item mItem7Model;
    protected Item mItem8Model;
    protected View mView;

    public LytScroll4xnV2ItemBinding(Object obj, android.view.View view, int i10, LinearLayout linearLayout, ItemSmartGrpGridBinding itemSmartGrpGridBinding, ItemSmartGrpGridBinding itemSmartGrpGridBinding2, ItemSmartGrpGridBinding itemSmartGrpGridBinding3, ItemSmartGrpGridBinding itemSmartGrpGridBinding4, ItemSmartGrpGridBinding itemSmartGrpGridBinding5, ItemSmartGrpGridBinding itemSmartGrpGridBinding6, ItemSmartGrpGridBinding itemSmartGrpGridBinding7, ItemSmartGrpGridBinding itemSmartGrpGridBinding8, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        super(obj, view, i10);
        this.accClParent = linearLayout;
        this.accItem1 = itemSmartGrpGridBinding;
        this.accItem2 = itemSmartGrpGridBinding2;
        this.accItem3 = itemSmartGrpGridBinding3;
        this.accItem4 = itemSmartGrpGridBinding4;
        this.accItem5 = itemSmartGrpGridBinding5;
        this.accItem6 = itemSmartGrpGridBinding6;
        this.accItem7 = itemSmartGrpGridBinding7;
        this.accItem8 = itemSmartGrpGridBinding8;
        this.llBottom = linearLayout2;
        this.llTop = linearLayout3;
    }

    public static LytScroll4xnV2ItemBinding bind(android.view.View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytScroll4xnV2ItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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

    public Integer getActualPos5() {
        return this.mActualPos5;
    }

    public Integer getActualPos6() {
        return this.mActualPos6;
    }

    public Integer getActualPos7() {
        return this.mActualPos7;
    }

    public Integer getActualPos8() {
        return this.mActualPos8;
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

    public Item getItem5Model() {
        return this.mItem5Model;
    }

    public Item getItem6Model() {
        return this.mItem6Model;
    }

    public Item getItem7Model() {
        return this.mItem7Model;
    }

    public Item getItem8Model() {
        return this.mItem8Model;
    }

    public View getView() {
        return this.mView;
    }

    public abstract void setActualPos1(Integer num);

    public abstract void setActualPos2(Integer num);

    public abstract void setActualPos3(Integer num);

    public abstract void setActualPos4(Integer num);

    public abstract void setActualPos5(Integer num);

    public abstract void setActualPos6(Integer num);

    public abstract void setActualPos7(Integer num);

    public abstract void setActualPos8(Integer num);

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder);

    public abstract void setItem1Model(Item item);

    public abstract void setItem2Model(Item item);

    public abstract void setItem3Model(Item item);

    public abstract void setItem4Model(Item item);

    public abstract void setItem5Model(Item item);

    public abstract void setItem6Model(Item item);

    public abstract void setItem7Model(Item item);

    public abstract void setItem8Model(Item item);

    public abstract void setView(View view);

    @Deprecated
    public static LytScroll4xnV2ItemBinding bind(android.view.View view, Object obj) {
        return (LytScroll4xnV2ItemBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_scroll_4xn_v2_item);
    }

    @Deprecated
    public static LytScroll4xnV2ItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytScroll4xnV2ItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_scroll_4xn_v2_item, viewGroup, z10, obj);
    }

    public static LytScroll4xnV2ItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytScroll4xnV2ItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytScroll4xnV2ItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_scroll_4xn_v2_item, null, false, obj);
    }
}
