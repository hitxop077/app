package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.view.viewholder.SFSortBottomSheetVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSortfilterDetailBindingImpl extends ItemSortfilterDetailBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback109;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    public ItemSortfilterDetailBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 2, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFSortBottomSheetVH sFSortBottomSheetVH = this.mHandler;
        CJRSortingKeys cJRSortingKeys = this.mItem;
        if (sFSortBottomSheetVH != null) {
            sFSortBottomSheetVH.handleSortItemClick(cJRSortingKeys);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CJRSortingKeys cJRSortingKeys = this.mItem;
        long j11 = 6 & j10;
        String name = (j11 == 0 || cJRSortingKeys == null) ? null : cJRSortingKeys.getName();
        if ((j10 & 4) != 0) {
            this.mboundView0.setOnClickListener(this.mCallback109);
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.sortFilterName, name);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.ItemSortfilterDetailBinding
    public void setHandler(SFSortBottomSheetVH sFSortBottomSheetVH) {
        this.mHandler = sFSortBottomSheetVH;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSortfilterDetailBinding
    public void setItem(CJRSortingKeys cJRSortingKeys) {
        this.mItem = cJRSortingKeys;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SFSortBottomSheetVH) obj);
            return true;
        }
        if (BR.item != i10) {
            return false;
        }
        setItem((CJRSortingKeys) obj);
        return true;
    }

    private ItemSortfilterDetailBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.sortFilterName.setTag(null);
        setRootTag(view);
        this.mCallback109 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
