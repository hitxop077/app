package net.one97.paytm.landingpage.databinding;

import Ld.AAnYcst;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;
import p229he.GU39Hcg;
import p229he.MY3jR;
import p229he.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FragmentHomeDarkBindingImpl extends FragmentHomeDarkBinding {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(16);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"sf_tool_bar_lyt"}, new int[]{2}, new int[]{GU39Hcg.sf_tool_bar_lyt});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.vs_no_network, 1);
        sparseIntArray.put(W7Cnq5.cl_parent, 3);
        sparseIntArray.put(W7Cnq5.app_bar, 4);
        sparseIntArray.put(W7Cnq5.toolbar_layout, 5);
        sparseIntArray.put(W7Cnq5.frame_container, 6);
        sparseIntArray.put(W7Cnq5.toolbar, 7);
        sparseIntArray.put(W7Cnq5.scannerRV, 8);
        sparseIntArray.put(W7Cnq5.emptyPixelScanPay, 9);
        sparseIntArray.put(W7Cnq5.emptyPixelPaytmLogo, 10);
        sparseIntArray.put(W7Cnq5.acc_dark_home_shimmer, 11);
        sparseIntArray.put(W7Cnq5.iv_shimmer, 12);
        sparseIntArray.put(W7Cnq5.launch_time_view, 13);
        sparseIntArray.put(W7Cnq5.acc_floating_nav_container, 14);
        sparseIntArray.put(W7Cnq5.scroll_indicator_container, 15);
    }

    public FragmentHomeDarkBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
    }

    private boolean onChangeAccCommonToolbar(SfToolBarLytBinding sfToolBarLytBinding, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelNoNetworkLiveData(SingleEventLiveData<Integer> singleEventLiveData, int i10) {
        if (i10 != MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        Integer num;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        AAnYcst aAnYcst = this.mHandler;
        SFHomeVM sFHomeVM = this.mViewModel;
        long j11 = j10 & 26;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = sFHomeVM != null;
            if (j11 != 0) {
                j10 = z10 ? j10 | 64 : j10 | 32;
            }
        }
        Integer numValueOf = null;
        if ((j10 & 64) == 0) {
            num = null;
        } else {
            SingleEventLiveData noNetworkLiveData = sFHomeVM != null ? sFHomeVM.getNoNetworkLiveData() : null;
            updateLiveDataRegistration(1, noNetworkLiveData);
            if (noNetworkLiveData != null) {
                num = (Integer) noNetworkLiveData.getValue();
            } else {
                num = null;
            }
        }
        long j12 = 26 & j10;
        if (j12 != 0) {
            numValueOf = Integer.valueOf(z10 ? num.intValue() : 8);
        }
        if ((j10 & 20) != 0) {
            this.accCommonToolbar.setClickHandler(aAnYcst);
        }
        if (j12 != 0 && !this.vsNoNetwork.zPJpxWz()) {
            this.vsNoNetwork.rjljd6i().setVisibility(numValueOf.intValue());
        }
        VI3TfJlk.executeBindingsOn(this.accCommonToolbar);
        if (this.vsNoNetwork.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.vsNoNetwork.dUI84());
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.mDirtyFlags != 0) {
                    return true;
                }
                return this.accCommonToolbar.hasPendingBindings();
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
        this.accCommonToolbar.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeAccCommonToolbar((SfToolBarLytBinding) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeViewModelNoNetworkLiveData((SingleEventLiveData) obj, i11);
    }

    @Override // net.one97.paytm.landingpage.databinding.FragmentHomeDarkBinding
    public void setHandler(AAnYcst aAnYcst) {
        this.mHandler = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(MY3jR.dUI84);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.accCommonToolbar.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (MY3jR.dUI84 == i10) {
            setHandler((AAnYcst) obj);
            return true;
        }
        if (MY3jR.uYRSwDm != i10) {
            return false;
        }
        setViewModel((SFHomeVM) obj);
        return true;
    }

    @Override // net.one97.paytm.landingpage.databinding.FragmentHomeDarkBinding
    public void setViewModel(SFHomeVM sFHomeVM) {
        this.mViewModel = sFHomeVM;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(MY3jR.uYRSwDm);
        super.requestRebind();
    }

    private FragmentHomeDarkBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SfToolBarLytBinding) objArr[2], (ShimmerFrameLayout) objArr[11], (LinearLayout) objArr[14], (RelativeLayout) objArr[0], (AppBarLayout) objArr[4], (CoordinatorLayout) objArr[3], (View) objArr[10], (View) objArr[9], (FrameLayout) objArr[6], (ImageView) objArr[12], (FrameLayout) objArr[13], (RecyclerView) objArr[8], (LinearLayout) objArr[15], (Toolbar) objArr[7], (CollapsingToolbarLayout) objArr[5], new Gyx10a((ViewStub) objArr[1]));
        this.mDirtyFlags = -1L;
        setContainedBinding(this.accCommonToolbar);
        this.accParentLayout.setTag(null);
        this.vsNoNetwork.qLLw0g(this);
        setRootTag(view);
        invalidateAll();
    }
}
