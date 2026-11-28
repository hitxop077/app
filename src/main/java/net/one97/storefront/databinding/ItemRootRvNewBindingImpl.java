package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.FlashSaleView;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewbindings.CommonLayoutBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRootRvNewBindingImpl extends ItemRootRvNewBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback16;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.layout_background, 4);
        sparseIntArray.put(R.id.view_top_layout, 5);
        sparseIntArray.put(R.id.barrier1, 6);
        sparseIntArray.put(R.id.marginView1, 7);
        sparseIntArray.put(R.id.background, 8);
        sparseIntArray.put(R.id.iv_flash_image, 9);
        sparseIntArray.put(R.id.tv_ends_in, 10);
        sparseIntArray.put(R.id.timer_view, 11);
        sparseIntArray.put(R.id.super_layout, 12);
        sparseIntArray.put(R.id.color_background, 13);
        sparseIntArray.put(R.id.acc_rvThinBanner, 14);
        sparseIntArray.put(R.id.img_bg, 15);
    }

    public ItemRootRvNewBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFItemVHWithRV sFItemVHWithRV = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (sFItemVHWithRV != null) {
            sFItemVHWithRV.handleViewAllClick(view2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f A[PHI: r2
  0x002f: PHI (r2v1 long) = (r2v0 long), (r2v8 long) binds: [B:7:0x0019, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        String str;
        String str2;
        String viewAllLabel;
        boolean zCheckViewAllVisibility;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SFItemVHWithRV sFItemVHWithRV = this.mHandler;
        Boolean bool = this.mTitle;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = j10 & 72;
        int i11 = 0;
        if (j11 != 0) {
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(bool);
            if (j11 != 0) {
                j10 |= zSafeUnbox ? 256L : 128L;
            }
            if (zSafeUnbox) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        String title = null;
        if ((101 & j10) != 0) {
            long j12 = j10 & 69;
            if (j12 != 0) {
                if (sFItemVHWithRV != null) {
                    zCheckViewAllVisibility = sFItemVHWithRV.checkViewAllVisibility(view);
                    viewAllLabel = sFItemVHWithRV.getViewAllLabel(view);
                } else {
                    zCheckViewAllVisibility = false;
                    viewAllLabel = null;
                }
                if (j12 != 0) {
                    j10 |= zCheckViewAllVisibility ? 1024L : 512L;
                }
                i11 = zCheckViewAllVisibility ? 0 : 8;
            } else {
                viewAllLabel = null;
            }
            if ((j10 & 97) != 0 && view != null) {
                title = view.getTitle();
            }
            str2 = title;
            str = viewAllLabel;
        } else {
            str = null;
            str2 = null;
        }
        if ((69 & j10) != 0) {
            CommonLayoutBindings.setTitleItemMargin(this.marginView2, view, sFItemVHWithRV);
            cozkde5.XbU7b.osx7Pl0E(this.viewAll, str);
            this.viewAll.setVisibility(i11);
        }
        if ((64 & j10) != 0) {
            this.viewAll.setOnClickListener(this.mCallback16);
        }
        if ((j10 & 97) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.viewName, str2);
        }
        if ((65 & j10) != 0) {
            RecoWidgetViewBindings.setTitleColor(this.viewName, view);
            RecoWidgetViewBindings.setTitleSize(this.viewName, view);
        }
        if ((j10 & 72) != 0) {
            this.viewName.setVisibility(i10);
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
            this.mDirtyFlags = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemRootRvNewBinding
    public void setAdapter(SFItemRVAdapter sFItemRVAdapter) {
        this.mAdapter = sFItemRVAdapter;
    }

    @Override // net.one97.storefront.databinding.ItemRootRvNewBinding
    public void setHandler(SFItemVHWithRV sFItemVHWithRV) {
        this.mHandler = sFItemVHWithRV;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRootRvNewBinding
    public void setLayoutManager(RecyclerView.VI3TfJlk vI3TfJlk) {
        this.mLayoutManager = vI3TfJlk;
    }

    @Override // net.one97.storefront.databinding.ItemRootRvNewBinding
    public void setTitle(Boolean bool) {
        this.mTitle = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.title);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.layoutManager == i10) {
            setLayoutManager((RecyclerView.VI3TfJlk) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((SFItemVHWithRV) obj);
            return true;
        }
        if (BR.title == i10) {
            setTitle((Boolean) obj);
            return true;
        }
        if (BR.adapter == i10) {
            setAdapter((SFItemRVAdapter) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemRootRvNewBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemRootRvNewBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (RecyclerView) objArr[14], (View) objArr[8], (Barrier) objArr[6], (View) objArr[13], (SFBaseImageView) objArr[15], (SFBaseImageView) objArr[9], (View) objArr[4], (View) objArr[7], (View) objArr[3], (View) objArr[12], (FlashSaleView) objArr[11], (TextView) objArr[10], (SFRobotoTextView) objArr[2], (SFRobotoTextView) objArr[1], (View) objArr[5]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.marginView2.setTag(null);
        this.viewAll.setTag(null);
        this.viewName.setTag(null);
        setRootTag(view);
        this.mCallback16 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
