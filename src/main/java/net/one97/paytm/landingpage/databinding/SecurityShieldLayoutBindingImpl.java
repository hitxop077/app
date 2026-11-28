package net.one97.paytm.landingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.storefront.widgets.callback.CustomAction;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class SecurityShieldLayoutBindingImpl extends SecurityShieldLayoutBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback8;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.divider1, 2);
        sparseIntArray.put(W7Cnq5.divider2, 3);
        sparseIntArray.put(W7Cnq5.iv_security_shield_badge, 4);
        sparseIntArray.put(W7Cnq5.tv_security_shield_title, 5);
        sparseIntArray.put(W7Cnq5.tv_security_shield_subtitle, 6);
    }

    public SecurityShieldLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    @Override // p290je.MY3jR.InterfaceC1475MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        CustomAction customAction = this.mCustomAction;
        LeftFlyoutViewModel leftFlyoutViewModel = this.mViewModel;
        if (leftFlyoutViewModel == null || view == null) {
            return;
        }
        leftFlyoutViewModel.hk3cm(view.getId(), customAction);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j10 & 4) != 0) {
            this.switchSecurityShield.setOnClickListener(this.mCallback8);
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

    @Override // net.one97.paytm.landingpage.databinding.SecurityShieldLayoutBinding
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
        if (p229he.MY3jR.uYRSwDm == i10) {
            setViewModel((LeftFlyoutViewModel) obj);
            return true;
        }
        if (p229he.MY3jR.zDWsfFRp != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    @Override // net.one97.paytm.landingpage.databinding.SecurityShieldLayoutBinding
    public void setViewModel(LeftFlyoutViewModel leftFlyoutViewModel) {
        this.mViewModel = leftFlyoutViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(p229he.MY3jR.uYRSwDm);
        super.requestRebind();
    }

    private SecurityShieldLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (View) objArr[2], (View) objArr[3], (AppCompatImageView) objArr[4], (TextView) objArr[1], (TextView) objArr[6], (TextView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.accIvBgSecurityShield.setTag(null);
        this.switchSecurityShield.setTag(null);
        setRootTag(view);
        this.mCallback8 = new MY3jR(this, 1);
        invalidateAll();
    }
}
