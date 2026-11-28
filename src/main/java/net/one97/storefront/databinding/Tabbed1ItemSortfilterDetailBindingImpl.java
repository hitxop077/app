package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.Tabbed1SortBottomSheetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Tabbed1ItemSortfilterDetailBindingImpl extends Tabbed1ItemSortfilterDetailBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback98;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;
    private final View mboundView2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.imagSelected, 3);
    }

    public Tabbed1ItemSortfilterDetailBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        Tabbed1SortBottomSheetVH tabbed1SortBottomSheetVH = this.mHandler;
        CJRSortingKeys cJRSortingKeys = this.mItem;
        if (tabbed1SortBottomSheetVH != null) {
            tabbed1SortBottomSheetVH.handleSortItemClick(cJRSortingKeys);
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
        CustomAction customAction = this.mCustomAction;
        long j11 = 10 & j10;
        String name = (j11 == 0 || cJRSortingKeys == null) ? null : cJRSortingKeys.getName();
        long j12 = 12 & j10;
        if ((j10 & 8) != 0) {
            this.mboundView0.setOnClickListener(this.mCallback98);
        }
        if (j12 != 0) {
            CommonColorBindings.tabbedDivider(this.mboundView2, customAction);
            CommonTextBindings.setTitleTextTheme(this.sortFilterName, customAction);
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
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemSortfilterDetailBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemSortfilterDetailBinding
    public void setHandler(Tabbed1SortBottomSheetVH tabbed1SortBottomSheetVH) {
        this.mHandler = tabbed1SortBottomSheetVH;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.Tabbed1ItemSortfilterDetailBinding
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
            setHandler((Tabbed1SortBottomSheetVH) obj);
            return true;
        }
        if (BR.item == i10) {
            setItem((CJRSortingKeys) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private Tabbed1ItemSortfilterDetailBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (SFBaseImageView) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        View view2 = (View) objArr[2];
        this.mboundView2 = view2;
        view2.setTag(null);
        this.sortFilterName.setTag(null);
        setRootTag(view);
        this.mCallback98 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
