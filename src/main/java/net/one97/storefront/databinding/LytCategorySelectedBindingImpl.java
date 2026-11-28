package net.one97.storefront.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.view.actions.ICategoryClickListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytCategorySelectedBindingImpl extends LytCategorySelectedBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback32;
    private long mDirtyFlags;

    public LytCategorySelectedBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ICategoryClickListener iCategoryClickListener = this.mHandler;
        String str = this.mCategory;
        Integer num = this.mPosition;
        if (iCategoryClickListener != null) {
            iCategoryClickListener.onCategoryClick(str, num.intValue());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mIsSelected;
        String str = this.mCategory;
        long j11 = j10 & 17;
        int i11 = 0;
        if (j11 != 0) {
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(bool);
            if (j11 != 0) {
                j10 |= zSafeUnbox ? 320L : 160L;
            }
            int i12 = zSafeUnbox ? 8 : 0;
            i10 = zSafeUnbox ? 0 : 8;
            i11 = i12;
        } else {
            i10 = 0;
        }
        if ((24 & j10) != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.clParent.setContentDescription(str);
            }
            cozkde5.XbU7b.osx7Pl0E(this.txvCategory, str);
        }
        if ((16 & j10) != 0) {
            this.clParent.setOnClickListener(this.mCallback32);
        }
        if ((j10 & 17) != 0) {
            this.divider.setVisibility(i11);
            this.selectedView.setVisibility(i10);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.storefront.databinding.LytCategorySelectedBinding
    public void setCategory(String str) {
        this.mCategory = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.category);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytCategorySelectedBinding
    public void setHandler(ICategoryClickListener iCategoryClickListener) {
        this.mHandler = iCategoryClickListener;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytCategorySelectedBinding
    public void setIsSelected(Boolean bool) {
        this.mIsSelected = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.isSelected);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytCategorySelectedBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.isSelected == i10) {
            setIsSelected((Boolean) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((ICategoryClickListener) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.category != i10) {
            return false;
        }
        setCategory((String) obj);
        return true;
    }

    private LytCategorySelectedBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (View) objArr[2], (View) objArr[3], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.clParent.setTag(null);
        this.divider.setTag(null);
        this.selectedView.setTag(null);
        this.txvCategory.setTag(null);
        setRootTag(view);
        this.mCallback32 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
