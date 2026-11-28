package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytTravelWidgetItemBindingImpl extends LytTravelWidgetItemBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.center_view, 6);
        sparseIntArray.put(R.id.source_tv, 7);
        sparseIntArray.put(R.id.dest_tv, 8);
    }

    public LytTravelWidgetItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.itemSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        String itemSubtitle;
        String str2;
        String str3;
        String str4;
        String str5;
        String parentImageUrl;
        String itemSubtitle2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        long j12 = 13 & j10;
        if (j12 != 0) {
            if ((j10 & 9) != 0) {
                if (item != null) {
                    parentImageUrl = item.getParentImageUrl();
                    str2 = item.getmName();
                    str3 = item.getmTitle();
                    itemSubtitle2 = item.getItemSubtitle();
                } else {
                    parentImageUrl = null;
                    str2 = null;
                    str3 = null;
                    itemSubtitle2 = null;
                }
                str4 = "From " + str3;
                str = "To " + itemSubtitle2;
            } else {
                str = null;
                parentImageUrl = null;
                str2 = null;
                str3 = null;
                str4 = null;
            }
            itemSubtitle = item != null ? item.getItemSubtitle() : null;
            str5 = parentImageUrl;
        } else {
            j11 = 0;
            str = null;
            itemSubtitle = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        }
        if ((j10 & 9) != j11) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.accClParent.setContentDescription(str2);
                this.fromClickableView.setContentDescription(str4);
                this.toClickableView.setContentDescription(str);
            }
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.accClParent, item, null, null);
            ClickableRVChildViewHolder.setImageUrl(this.ivImage, str5, 0, false, false, 0, null, false, null, false);
            cozkde5.XbU7b.osx7Pl0E(this.sourceNameTv, str3);
        }
        if (j12 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.destNameTv, itemSubtitle);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytTravelWidgetItemBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
    }

    @Override // net.one97.storefront.databinding.LytTravelWidgetItemBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((ClickableRVChildViewHolder) obj);
        return true;
    }

    private LytTravelWidgetItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (View) objArr[6], (TextView) objArr[5], (TextView) objArr[8], (View) objArr[1], (SFBaseImageView) objArr[4], (TextView) objArr[3], (TextView) objArr[7], (View) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.destNameTv.setTag(null);
        this.fromClickableView.setTag(null);
        this.ivImage.setTag(null);
        this.sourceNameTv.setTag(null);
        this.toClickableView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
