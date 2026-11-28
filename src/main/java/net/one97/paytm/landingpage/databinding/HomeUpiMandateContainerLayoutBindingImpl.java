package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.GU39Hcg;
import p229he.MY3jR;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class HomeUpiMandateContainerLayoutBindingImpl extends HomeUpiMandateContainerLayoutBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(6);
        sIncludes = hicDZW;
        int i10 = GU39Hcg.home_upi_mandate_collect_layout;
        hicDZW.eszJ2B0a(1, new String[]{"home_upi_mandate_collect_layout"}, new int[]{3}, new int[]{i10});
        hicDZW.eszJ2B0a(2, new String[]{"home_upi_mandate_collect_layout"}, new int[]{4}, new int[]{i10});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.empty_view, 5);
    }

    public HomeUpiMandateContainerLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    private boolean onChangeFirstPopup(HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeItem1(Item item, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeItem2(Item item, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeSecondPopup(HomeUpiMandateCollectLayoutBinding homeUpiMandateCollectLayoutBinding, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem1;
        Item item2 = this.mItem2;
        long j11 = 36 & j10;
        if ((33 & j10) != 0) {
            this.firstPopup.setItem(item);
        }
        if ((j10 & 32) != 0) {
            this.firstPopup.setFirst(Boolean.TRUE);
            this.secondPopup.setFirst(Boolean.FALSE);
        }
        if (j11 != 0) {
            this.secondPopup.setItem(item2);
        }
        VI3TfJlk.executeBindingsOn(this.secondPopup);
        VI3TfJlk.executeBindingsOn(this.firstPopup);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.secondPopup.hasPendingBindings() || this.firstPopup.hasPendingBindings();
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
        this.secondPopup.invalidateAll();
        this.firstPopup.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeItem1((Item) obj, i11);
        }
        if (i10 == 1) {
            return onChangeFirstPopup((HomeUpiMandateCollectLayoutBinding) obj, i11);
        }
        if (i10 == 2) {
            return onChangeItem2((Item) obj, i11);
        }
        if (i10 != 3) {
            return false;
        }
        return onChangeSecondPopup((HomeUpiMandateCollectLayoutBinding) obj, i11);
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateContainerLayoutBinding
    public void setActivity(HomeUpiMendateActivity homeUpiMendateActivity) {
        this.mActivity = homeUpiMendateActivity;
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateContainerLayoutBinding
    public void setItem1(Item item) {
        updateRegistration(0, item);
        this.mItem1 = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(MY3jR.zPJpxWz);
        super.requestRebind();
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateContainerLayoutBinding
    public void setItem2(Item item) {
        updateRegistration(2, item);
        this.mItem2 = item;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(MY3jR.qLLw0g);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.secondPopup.setLifecycleOwner(rkdvoZ);
        this.firstPopup.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (MY3jR.zPJpxWz == i10) {
            setItem1((Item) obj);
            return true;
        }
        if (MY3jR.qLLw0g == i10) {
            setItem2((Item) obj);
            return true;
        }
        if (MY3jR.aXYSYCVY != i10) {
            return false;
        }
        setActivity((HomeUpiMendateActivity) obj);
        return true;
    }

    private HomeUpiMandateContainerLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 4, (View) objArr[5], (HomeUpiMandateCollectLayoutBinding) objArr[4], (LinearLayout) objArr[2], (ConstraintLayout) objArr[0], (HomeUpiMandateCollectLayoutBinding) objArr[3], (LinearLayout) objArr[1]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.firstPopup);
        this.firstPopupLl.setTag(null);
        this.popupContainer.setTag(null);
        setContainedBinding(this.secondPopup);
        this.secondPopupLl.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
