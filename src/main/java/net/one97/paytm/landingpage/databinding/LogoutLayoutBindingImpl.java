package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LogoutLayoutBindingImpl extends LogoutLayoutBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback2;
    private final View.OnClickListener mCallback3;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.tv_welcome, 3);
        sparseIntArray.put(W7Cnq5.tv_welcome_subtitle, 4);
    }

    public LogoutLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // p290je.MY3jR.InterfaceC1475MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            LeftFlyoutViewModel leftFlyoutViewModel = this.mVm;
            CustomAction customAction = this.mCustomAction;
            if (leftFlyoutViewModel == null || view == null) {
                return;
            }
            leftFlyoutViewModel.hk3cm(view.getId(), customAction);
            return;
        }
        if (i10 != 2) {
            return;
        }
        LeftFlyoutViewModel leftFlyoutViewModel2 = this.mVm;
        CustomAction customAction2 = this.mCustomAction;
        if (leftFlyoutViewModel2 == null || view == null) {
            return;
        }
        leftFlyoutViewModel2.hk3cm(view.getId(), customAction2);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j10 & 4) != 0) {
            this.lnProfileLogin.setOnClickListener(this.mCallback2);
            this.lnProfileSignup.setOnClickListener(this.mCallback3);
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

    @Override // net.one97.paytm.landingpage.databinding.LogoutLayoutBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(p229he.MY3jR.zDWsfFRp);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p229he.MY3jR.yxejkub == i10) {
            setVm((LeftFlyoutViewModel) obj);
            return true;
        }
        if (p229he.MY3jR.zDWsfFRp != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    @Override // net.one97.paytm.landingpage.databinding.LogoutLayoutBinding
    public void setVm(LeftFlyoutViewModel leftFlyoutViewModel) {
        this.mVm = leftFlyoutViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(p229he.MY3jR.yxejkub);
        super.requestRebind();
    }

    private LogoutLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[1], (AppCompatTextView) objArr[2], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.accProfileContainerLayout.setTag(null);
        this.lnProfileLogin.setTag(null);
        this.lnProfileSignup.setTag(null);
        setRootTag(view);
        this.mCallback3 = new MY3jR(this, 2);
        this.mCallback2 = new MY3jR(this, 1);
        invalidateAll();
    }
}
