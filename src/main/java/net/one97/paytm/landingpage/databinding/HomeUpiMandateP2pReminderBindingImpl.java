package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.homepage.fragment.HomeUpiMendateActivity;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class HomeUpiMandateP2pReminderBindingImpl extends HomeUpiMandateP2pReminderBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback9;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.popUpActivityLayout, 3);
        sparseIntArray.put(W7Cnq5.iconIv, 4);
        sparseIntArray.put(W7Cnq5.iconTv, 5);
        sparseIntArray.put(W7Cnq5.headerTv, 6);
        sparseIntArray.put(W7Cnq5.title_tv, 7);
        sparseIntArray.put(W7Cnq5.name_tv, 8);
        sparseIntArray.put(W7Cnq5.action_button_container, 9);
        sparseIntArray.put(W7Cnq5.received_payment_button, 10);
        sparseIntArray.put(W7Cnq5.popupCardClose, 11);
    }

    public HomeUpiMandateP2pReminderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 != p229he.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // p290je.MY3jR.InterfaceC1475MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        HomeUpiMendateActivity homeUpiMendateActivity = this.mActivity;
        if (homeUpiMendateActivity != null) {
            homeUpiMendateActivity.jbJcSKo();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        long j11 = 5 & j10;
        String str = null;
        if (j11 != 0) {
            str = (item != null ? item.getmBrand() : null) + " Button";
        }
        if ((j10 & 4) != 0) {
            this.dummyScanView.setOnClickListener(this.mCallback9);
        }
        if (j11 == 0 || VI3TfJlk.getBuildSdkInt() < 4) {
            return;
        }
        this.markPaid.setContentDescription(str);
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

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateP2pReminderBinding
    public void setActivity(HomeUpiMendateActivity homeUpiMendateActivity) {
        this.mActivity = homeUpiMendateActivity;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(p229he.MY3jR.aXYSYCVY);
        super.requestRebind();
    }

    @Override // net.one97.paytm.landingpage.databinding.HomeUpiMandateP2pReminderBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(p229he.MY3jR.rjljd6i);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p229he.MY3jR.rjljd6i == i10) {
            setItem((Item) obj);
            return true;
        }
        if (p229he.MY3jR.aXYSYCVY != i10) {
            return false;
        }
        setActivity((HomeUpiMendateActivity) obj);
        return true;
    }

    private HomeUpiMandateP2pReminderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[9], (View) objArr[2], (TextView) objArr[6], (ImageView) objArr[4], (TextView) objArr[5], (TextView) objArr[1], (TextView) objArr[8], (ConstraintLayout) objArr[3], (ImageView) objArr[11], (TextView) objArr[10], (TextView) objArr[7], (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.dummyScanView.setTag(null);
        this.markPaid.setTag(null);
        this.upiPopupActivityContainer.setTag(null);
        setRootTag(view);
        this.mCallback9 = new MY3jR(this, 1);
        invalidateAll();
    }
}
