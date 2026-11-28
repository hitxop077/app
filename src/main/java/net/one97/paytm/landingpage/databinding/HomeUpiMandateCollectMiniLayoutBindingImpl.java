package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.MY3jR;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class HomeUpiMandateCollectMiniLayoutBindingImpl extends HomeUpiMandateCollectMiniLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.mini_icon_iv, 3);
        sparseIntArray.put(W7Cnq5.mini_cta_text, 4);
    }

    public HomeUpiMandateCollectMiniLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        long j11 = j10 & 5;
        if (j11 == 0 || item == null) {
            str = null;
            str2 = null;
        } else {
            str = item.getmName();
            str2 = item.getmTitle();
        }
        if (j11 != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.miniNameTv, str);
            cozkde5.XbU7b.osx7Pl0E(this.miniTitleTv, str2);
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
        if (i10 != 0) {
            return false;
        }
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateCollectMiniLayoutBinding
    public void setActivity(HomeUpiMendateActivity homeUpiMendateActivity) {
        this.mActivity = homeUpiMendateActivity;
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateCollectMiniLayoutBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(MY3jR.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (MY3jR.rjljd6i == i10) {
            setItem((Item) obj);
            return true;
        }
        if (MY3jR.aXYSYCVY != i10) {
            return false;
        }
        setActivity((HomeUpiMendateActivity) obj);
        return true;
    }

    private HomeUpiMandateCollectMiniLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (TextView) objArr[4], (ImageView) objArr[3], (TextView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.miniNameTv.setTag(null);
        this.miniPopupLayout.setTag(null);
        this.miniTitleTv.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
