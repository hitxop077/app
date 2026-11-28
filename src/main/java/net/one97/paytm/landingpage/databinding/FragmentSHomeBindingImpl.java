package net.one97.paytm.landingpage.databinding;

import Ld.AAnYcst;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.tabs.TabLayout;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.home_refresh.HomeSwipeRefreshLayout;
import net.one97.paytm.homepage.customviews.HomeRecyclerView;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import net.one97.paytm.widget.PBPullToRefreshAnimationView;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;
import p229he.GU39Hcg;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FragmentSHomeBindingImpl extends FragmentSHomeBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback4;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(17);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(0, new String[]{"sf_tool_bar_lyt"}, new int[]{3}, new int[]{GU39Hcg.sf_tool_bar_lyt});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.vs_no_network, 1);
        sparseIntArray.put(W7Cnq5.acc_tab_layout, 4);
        sparseIntArray.put(W7Cnq5.progressLoader, 5);
        sparseIntArray.put(W7Cnq5.iv_shimmer, 6);
        sparseIntArray.put(W7Cnq5.ptr_container, 7);
        sparseIntArray.put(W7Cnq5.pull_to_refresh_view, 8);
        sparseIntArray.put(W7Cnq5.acc_home_rv, 9);
        sparseIntArray.put(W7Cnq5.loader_bottom, 10);
        sparseIntArray.put(W7Cnq5.screenoverlay, 11);
        sparseIntArray.put(W7Cnq5.scan_icon, 12);
        sparseIntArray.put(W7Cnq5.scan_any_text, 13);
        sparseIntArray.put(W7Cnq5.acc_floating_nav_container, 14);
        sparseIntArray.put(W7Cnq5.scroll_indicator_container, 15);
        sparseIntArray.put(W7Cnq5.popup_container, 16);
    }

    public FragmentSHomeBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 17, sIncludes, sViewsWithIds));
    }

    private boolean onChangeAccCommonToolbar(SfToolBarLytBinding sfToolBarLytBinding, int i10) {
        if (i10 != p229he.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelNoNetworkLiveData(SingleEventLiveData<Integer> singleEventLiveData, int i10) {
        if (i10 != p229he.MY3jR.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // p290je.MY3jR.InterfaceC1475MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        AAnYcst aAnYcst = this.mHandler;
        if (aAnYcst != null) {
            aAnYcst.tLvuDX9();
        }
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
        if ((20 & j10) != 0) {
            this.accCommonToolbar.setClickHandler(aAnYcst);
        }
        if ((j10 & 16) != 0) {
            this.accScanBtn.setOnClickListener(this.mCallback4);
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

    @Override // net.one97.paytm.landingpage.databinding.FragmentSHomeBinding
    public void setHandler(AAnYcst aAnYcst) {
        this.mHandler = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(p229he.MY3jR.dUI84);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.accCommonToolbar.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p229he.MY3jR.dUI84 == i10) {
            setHandler((AAnYcst) obj);
            return true;
        }
        if (p229he.MY3jR.uYRSwDm != i10) {
            return false;
        }
        setViewModel((SFHomeVM) obj);
        return true;
    }

    @Override // net.one97.paytm.landingpage.databinding.FragmentSHomeBinding
    public void setViewModel(SFHomeVM sFHomeVM) {
        this.mViewModel = sFHomeVM;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(p229he.MY3jR.uYRSwDm);
        super.requestRebind();
    }

    private FragmentSHomeBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SfToolBarLytBinding) objArr[3], (LinearLayout) objArr[14], (HomeRecyclerView) objArr[9], (ConstraintLayout) objArr[0], (LinearLayout) objArr[2], (TabLayout) objArr[4], (ImageView) objArr[6], (LottieAnimationView) objArr[10], (FrameLayout) objArr[16], (ShimmerFrameLayout) objArr[5], (PBPullToRefreshAnimationView) objArr[7], (HomeSwipeRefreshLayout) objArr[8], (TextView) objArr[13], (AppCompatImageView) objArr[12], (View) objArr[11], (LinearLayout) objArr[15], new Gyx10a((ViewStub) objArr[1]));
        this.mDirtyFlags = -1L;
        setContainedBinding(this.accCommonToolbar);
        this.accParentLayout.setTag(null);
        this.accScanBtn.setTag(null);
        this.vsNoNetwork.qLLw0g(this);
        setRootTag(view);
        this.mCallback4 = new MY3jR(this, 1);
        invalidateAll();
    }
}
