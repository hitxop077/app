package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SmartGroupGrid4xnRvV2BindingImpl extends SmartGroupGrid4xnRvV2Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback78;
    private final View.OnClickListener mCallback79;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gl_start, 7);
        sparseIntArray.put(R.id.gl_end, 8);
        sparseIntArray.put(R.id.gl_top, 9);
        sparseIntArray.put(R.id.gl_bottom, 10);
        sparseIntArray.put(R.id.ll_title, 11);
        sparseIntArray.put(R.id.tvrecent, 12);
        sparseIntArray.put(R.id.recent_image, 13);
        sparseIntArray.put(R.id.view_switcher_left, 14);
        sparseIntArray.put(R.id.ll_child_one, 15);
        sparseIntArray.put(R.id.ll_child_two, 16);
        sparseIntArray.put(R.id.view_switcher_image, 17);
        sparseIntArray.put(R.id.tv_tab_v2, 18);
        sparseIntArray.put(R.id.view_tab_image, 19);
        sparseIntArray.put(R.id.acc_headerShimmer, 20);
        sparseIntArray.put(R.id.textShimmer2, 21);
        sparseIntArray.put(R.id.input_cta, 22);
        sparseIntArray.put(R.id.acc_expandGroup, 23);
        sparseIntArray.put(R.id.itemBarrier, 24);
    }

    public SmartGroupGrid4xnRvV2BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 25, sIncludes, sViewsWithIds));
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
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ViewTab viewTab;
        if (i10 == 1) {
            SmartGroupGrid4XNVH smartGroupGrid4XNVH = this.mHandler;
            net.one97.storefront.modal.sfcommon.View view2 = this.mView;
            if (smartGroupGrid4XNVH != null) {
                smartGroupGrid4XNVH.handleTitleClick(view2);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        SmartGroupGrid4XNVH smartGroupGrid4XNVH2 = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view3 = this.mView;
        if (view3 == null || (viewTab = view3.getViewTab()) == null || TextUtils.isEmpty(viewTab.getUrl()) || smartGroupGrid4XNVH2 == null) {
            return;
        }
        smartGroupGrid4XNVH2.handleViewAllClick(view3);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        long j11 = 20 & j10;
        long j12 = 25 & j10;
        String title = (j12 == 0 || view == null) ? null : view.getTitle();
        if (j12 != 0) {
            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accLlParent, view, title);
            CommonAccessibilityBindings.setTitleViewContentDescription(this.clColorSupport, title);
        }
        if ((j10 & 16) != 0) {
            this.accTextRightContainer.setOnClickListener(this.mCallback79);
            this.quickMoney.setOnClickListener(this.mCallback78);
        }
        if (j11 != 0) {
            CommonTextBindings.setHeaderTextTheme(this.leftLabelOne, customAction);
            CommonTextBindings.setHeaderTextTheme(this.leftLabelTwo, customAction);
            CommonTextBindings.setHeaderTextTheme(this.quickMoney, customAction);
            CommonTextBindings.setHeaderTextTheme(this.tvLeftTabV2, customAction);
        }
        if (this.accExpandGroup.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.accExpandGroup.dUI84());
        }
        if (this.inputCta.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.inputCta.dUI84());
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
        if (i10 != 0) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.SmartGroupGrid4xnRvV2Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SmartGroupGrid4xnRvV2Binding
    public void setHandler(SmartGroupGrid4XNVH smartGroupGrid4XNVH) {
        this.mHandler = smartGroupGrid4XNVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((SmartGroupGrid4XNVH) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.SmartGroupGrid4xnRvV2Binding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private SmartGroupGrid4xnRvV2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, new Gyx10a((ViewStub) objArr[23]), (ShimmerFrameLayout) objArr[20], (ConstraintLayout) objArr[0], (LinearLayout) objArr[4], (ConstraintLayout) objArr[1], (Guideline) objArr[10], (Guideline) objArr[8], (Guideline) objArr[7], (Guideline) objArr[9], new Gyx10a((ViewStub) objArr[22]), (Barrier) objArr[24], (TextView) objArr[5], (TextView) objArr[6], (LinearLayout) objArr[15], (LinearLayout) objArr[16], (LinearLayout) objArr[11], (TextView) objArr[2], (SFBaseImageView) objArr[13], (View) objArr[21], (TextView) objArr[3], (TextView) objArr[18], (TextView) objArr[12], (SFBaseImageView) objArr[17], (ViewSwitcher) objArr[14], (SFBaseImageView) objArr[19]);
        this.mDirtyFlags = -1L;
        this.accExpandGroup.qLLw0g(this);
        this.accLlParent.setTag(null);
        this.accTextRightContainer.setTag(null);
        this.clColorSupport.setTag(null);
        this.inputCta.qLLw0g(this);
        this.leftLabelOne.setTag(null);
        this.leftLabelTwo.setTag(null);
        this.quickMoney.setTag(null);
        this.tvLeftTabV2.setTag(null);
        setRootTag(view);
        this.mCallback79 = new OnClickListener(this, 2);
        this.mCallback78 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
