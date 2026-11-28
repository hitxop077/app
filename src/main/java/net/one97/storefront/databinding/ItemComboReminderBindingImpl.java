package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.StaticComboReminderVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemComboReminderBindingImpl extends ItemComboReminderBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback114;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(9);
        sIncludes = hicDZW;
        int i10 = R.layout.item_combo_reminder_child;
        hicDZW.eszJ2B0a(1, new String[]{"item_combo_reminder_child", "item_combo_reminder_child"}, new int[]{6, 7}, new int[]{i10, i10});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ivBanner, 8);
    }

    public ItemComboReminderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
    }

    private boolean onChangeAccItem1(ItemComboReminderChildBinding itemComboReminderChildBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeAccItem2(ItemComboReminderChildBinding itemComboReminderChildBinding, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeItem1Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeItem2Model(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ViewTab viewTab;
        StaticComboReminderVH staticComboReminderVH = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (view2 == null || (viewTab = view2.getViewTab()) == null || TextUtils.isEmpty(viewTab.getUrl()) || staticComboReminderVH == null) {
            return;
        }
        staticComboReminderVH.handleReminderViewAllClick(view2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d A[PHI: r2
  0x005d: PHI (r2v14 long) = (r2v0 long), (r2v22 long) binds: [B:15:0x0044, B:22:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String str;
        String str2;
        String str3;
        String textColour;
        int i10;
        int i11;
        int i12;
        boolean z10;
        long j13;
        int i13;
        int i14;
        String bgColor;
        String imageUrl;
        int i15;
        String label;
        String label2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        Item item = this.mItem2Model;
        Integer num = this.mActualPos1;
        Integer num2 = this.mActualPos2;
        StaticComboReminderVH staticComboReminderVH = this.mHandler;
        Item item2 = this.mItem1Model;
        CustomAction customAction = this.mCustomAction;
        String str4 = null;
        if ((j10 & 772) != 0) {
            ViewTab viewTab = view != null ? view.getViewTab() : null;
            if (viewTab != null) {
                bgColor = viewTab.getBgColor();
                imageUrl = viewTab.getImageUrl();
            } else {
                bgColor = null;
                imageUrl = null;
            }
            long j14 = j10 & 516;
            if (j14 != 0) {
                boolean zIsEmpty = TextUtils.isEmpty(imageUrl);
                if (j14 != 0) {
                    j10 |= !zIsEmpty ? 32768L : 16384L;
                }
                if (zIsEmpty) {
                    i15 = 8;
                } else {
                    i15 = 0;
                }
            } else {
                i15 = 0;
            }
            long j15 = j10 & 516;
            if (j15 != 0) {
                if (viewTab != null) {
                    label = viewTab.getLabel();
                    textColour = viewTab.getTextColour();
                    label2 = viewTab.getLabel();
                } else {
                    label = null;
                    textColour = null;
                    label2 = null;
                }
                boolean z11 = viewTab != null;
                if (j15 != 0) {
                    j10 |= z11 ? 2048L : 1024L;
                }
                boolean zIsEmpty2 = TextUtils.isEmpty(textColour);
                boolean zIsEmpty3 = TextUtils.isEmpty(label2);
                i12 = z11 ? 0 : 8;
                z10 = !zIsEmpty2;
                if ((j10 & 516) != 0) {
                    j10 |= !zIsEmpty2 ? 131072L : 65536L;
                }
                if ((j10 & 516) != 0) {
                    j10 |= !zIsEmpty3 ? 8192L : 4096L;
                }
                str3 = label;
                str = bgColor;
                i10 = i15;
                str2 = imageUrl;
                j11 = 0;
                i11 = !zIsEmpty3 ? 0 : 8;
                j12 = 772;
            } else {
                j12 = 772;
                str3 = null;
                textColour = null;
                i11 = 0;
                i12 = 0;
                z10 = false;
                str2 = imageUrl;
                str = bgColor;
                j11 = 0;
                i10 = i15;
            }
        } else {
            j11 = 0;
            j12 = 772;
            str = null;
            str2 = null;
            str3 = null;
            textColour = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
        }
        long j16 = j10 & 520;
        if (j16 != j11) {
            boolean z12 = item != null;
            if (j16 != j11) {
                j10 |= z12 ? 524288L : 262144L;
            }
            int i16 = z12 ? 0 : 8;
            j13 = j10;
            i13 = i16;
        } else {
            j13 = j10;
            i13 = 0;
        }
        long j17 = j13 & 528;
        if (j17 != j11) {
            boolean z13 = item2 != null;
            if (j17 != j11) {
                j13 |= z13 ? 2097152L : 1048576L;
            }
            i14 = z13 ? 0 : 8;
        } else {
            i14 = 0;
        }
        long j18 = j13 & 516;
        if (j18 != j11 && z10) {
            str4 = textColour;
        }
        String str5 = str2;
        String str6 = str4;
        String str7 = str;
        if ((j13 & 528) != j11) {
            this.accItem1.getRoot().setVisibility(i14);
            this.accItem1.setItem(item2);
        }
        if ((j13 & 640) != j11) {
            this.accItem1.setHandler(staticComboReminderVH);
            this.accItem2.setHandler(staticComboReminderVH);
        }
        if ((j13 & 768) != j11) {
            this.accItem1.setCustomAction(customAction);
            this.accItem2.setCustomAction(customAction);
            CommonTextBindings.setTitleTextTheme(this.tvTabLabel, customAction);
            CommonColorBindings.setDividerTheme(this.viewDivider, customAction);
        }
        if (j18 != j11) {
            this.accItem1.setView(view);
            this.accItem2.setView(view);
            this.ivTabIcon.setVisibility(i10);
            this.llTabChild.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.tvTabLabel, str3);
            this.tvTabLabel.setVisibility(i11);
            CommonTextBindings.settextColor(this.tvTabLabel, str6);
        }
        if ((j13 & 544) != j11) {
            this.accItem1.setPosition(num);
        }
        if ((j13 & 520) != j11) {
            this.accItem2.getRoot().setVisibility(i13);
            this.accItem2.setItem(item);
            this.viewDivider.setVisibility(i13);
        }
        if ((j13 & 576) != j11) {
            this.accItem2.setPosition(num2);
        }
        if ((j13 & j12) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.ivTabIcon, str5, 0, false, true, 0, null, false, customAction, false);
            LinearLayout linearLayout = this.llTabChild;
            CommonColorBindings.setColorBgTheme(linearLayout, str7, VI3TfJlk.getColorFromResource(linearLayout, R.color.sf_white), VI3TfJlk.getColorFromResource(this.llTabChild, R.color.sf_view_bg_color), customAction);
        }
        if ((j13 & 512) != j11) {
            this.llTabChild.setOnClickListener(this.mCallback114);
        }
        VI3TfJlk.executeBindingsOn(this.accItem1);
        VI3TfJlk.executeBindingsOn(this.accItem2);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.accItem1.hasPendingBindings() || this.accItem2.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 512L;
        }
        this.accItem1.invalidateAll();
        this.accItem2.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeAccItem1((ItemComboReminderChildBinding) obj, i11);
        }
        if (i10 == 1) {
            return onChangeAccItem2((ItemComboReminderChildBinding) obj, i11);
        }
        if (i10 == 2) {
            return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
        }
        if (i10 == 3) {
            return onChangeItem2Model((Item) obj, i11);
        }
        if (i10 != 4) {
            return false;
        }
        return onChangeItem1Model((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderBinding
    public void setActualPos1(Integer num) {
        this.mActualPos1 = num;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.actualPos1);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderBinding
    public void setActualPos2(Integer num) {
        this.mActualPos2 = num;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.actualPos2);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderBinding
    public void setHandler(StaticComboReminderVH staticComboReminderVH) {
        this.mHandler = staticComboReminderVH;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderBinding
    public void setItem1Model(Item item) {
        updateRegistration(4, item);
        this.mItem1Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.item1Model);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderBinding
    public void setItem2Model(Item item) {
        updateRegistration(3, item);
        this.mItem2Model = item;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.item2Model);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.accItem1.setLifecycleOwner(rkdvoZ);
        this.accItem2.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.item2Model == i10) {
            setItem2Model((Item) obj);
            return true;
        }
        if (BR.actualPos1 == i10) {
            setActualPos1((Integer) obj);
            return true;
        }
        if (BR.actualPos2 == i10) {
            setActualPos2((Integer) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((StaticComboReminderVH) obj);
            return true;
        }
        if (BR.item1Model == i10) {
            setItem1Model((Item) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemComboReminderBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(2, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemComboReminderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 5, (ItemComboReminderChildBinding) objArr[6], (ItemComboReminderChildBinding) objArr[7], (LinearLayout) objArr[1], (LinearLayout) objArr[0], (SFBaseImageView) objArr[8], (SFBaseImageView) objArr[4], (LinearLayout) objArr[3], (TextView) objArr[5], (View) objArr[2]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.accItem1);
        setContainedBinding(this.accItem2);
        this.clFirst.setTag(null);
        this.clParent.setTag(null);
        this.ivTabIcon.setTag(null);
        this.llTabChild.setTag(null);
        this.tvTabLabel.setTag(null);
        this.viewDivider.setTag(null);
        setRootTag(view);
        this.mCallback114 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
