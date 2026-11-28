package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.SFRecoItemVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRecommendationBannerBindingImpl extends ItemRecommendationBannerBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback35;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.grid_container_1, 5);
        sparseIntArray.put(R.id.first_item_image_container, 6);
    }

    public ItemRecommendationBannerBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.itemSubtitle) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i10 != BR.mTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFRecoItemVH sFRecoItemVH = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (sFRecoItemVH != null) {
            sFRecoItemVH.handleDeepLink(item, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        int i11;
        int i12;
        String itemSubtitle;
        String str;
        String str2;
        String str3;
        int i13;
        String label;
        int i14;
        String str4;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        SFRecoItemVH sFRecoItemVH = this.mHandler;
        long j12 = 41;
        Context context = null;
        if ((61 & j10) != 0) {
            str3 = ((j10 & 37) == 0 || item == null) ? null : item.getmImageUrl();
            long j13 = j10 & 33;
            if (j13 != 0) {
                ItemCTA cta = item != null ? item.getCta() : null;
                label = cta != null ? cta.getLabel() : null;
                boolean zIsEmpty = TextUtils.isEmpty(label);
                if (j13 != 0) {
                    j10 |= zIsEmpty ? 512L : 256L;
                }
                i13 = zIsEmpty ? 4 : 0;
            } else {
                i13 = 0;
                label = null;
            }
            long j14 = j10 & 49;
            if (j14 != 0) {
                str4 = item != null ? item.getmTitle() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(str4);
                if (j14 != 0) {
                    j10 |= zIsEmpty2 ? 2048L : 1024L;
                }
                i14 = zIsEmpty2 ? 8 : 0;
            } else {
                i14 = 0;
                str4 = null;
            }
            long j15 = j10 & 41;
            if (j15 != 0) {
                itemSubtitle = item != null ? item.getItemSubtitle() : null;
                boolean zIsEmpty3 = TextUtils.isEmpty(itemSubtitle);
                if (j15 != 0) {
                    j10 |= zIsEmpty3 ? 128L : 64L;
                }
                i11 = zIsEmpty3 ? 4 : 0;
            } else {
                i11 = 0;
                itemSubtitle = null;
            }
            i10 = i13;
            str = label;
            i12 = i14;
            str2 = str4;
        } else {
            j11 = 0;
            j12 = 41;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            itemSubtitle = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        long j16 = 37 & j10;
        if (j16 != j11 && sFRecoItemVH != null) {
            context = sFRecoItemVH.getContext();
        }
        Context context2 = context;
        if ((49 & j10) != j11) {
            this.categoryTitle.setVisibility(i12);
            this.categoryTitle.setText(str2);
        }
        if ((j10 & 33) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.categorycta, str);
            this.categorycta.setVisibility(i10);
        }
        if (j16 != j11) {
            RecoWidgetViewBindings.setCircularImage(this.groupImageView, str3, context2, null, 0, null);
        }
        if ((32 & j10) != j11) {
            this.mainLayoutReco.setOnClickListener(this.mCallback35);
        }
        if ((j10 & j12) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.recoLabel, itemSubtitle);
            this.recoLabel.setVisibility(i11);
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
            this.mDirtyFlags = 32L;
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

    @Override // net.one97.storefront.databinding.ItemRecommendationBannerBinding
    public void setHandler(SFRecoItemVH sFRecoItemVH) {
        this.mHandler = sFRecoItemVH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecommendationBannerBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecommendationBannerBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((SFRecoItemVH) obj);
        return true;
    }

    private ItemRecommendationBannerBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFRobotoTextView) objArr[3], (SFRobotoTextView) objArr[4], (View) objArr[6], (Group) objArr[5], (SFBaseImageView) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.categoryTitle.setTag(null);
        this.categorycta.setTag(null);
        this.groupImageView.setTag(null);
        this.mainLayoutReco.setTag(null);
        this.recoLabel.setTag(null);
        setRootTag(view);
        this.mCallback35 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
