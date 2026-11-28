package net.one97.paytm.landingpage.databinding;

import Ld.AAnYcst;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import net.one97.paytm.homepage.customviews.HomeRecyclerView;
import net.one97.paytm.homepage.viewmodel.SFHomeVM;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;
import p229he.GU39Hcg;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class FragmentSFHomeWithoutDoodleBindingImpl extends FragmentSFHomeWithoutDoodleBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback1;
    private long mDirtyFlags;

    static {
        VI3TfJlk.HicDZW hicDZW = new VI3TfJlk.HicDZW(21);
        sIncludes = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"sf_tool_bar_lyt"}, new int[]{4}, new int[]{GU39Hcg.sf_tool_bar_lyt});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.vs_no_network, 2);
        sparseIntArray.put(W7Cnq5.home_header_decor, 5);
        sparseIntArray.put(W7Cnq5.action_bar_transparent_overlay, 6);
        sparseIntArray.put(W7Cnq5.top_transparent_overlay, 7);
        sparseIntArray.put(W7Cnq5.bottom_transparent_overlay, 8);
        sparseIntArray.put(W7Cnq5.homelottie, 9);
        sparseIntArray.put(W7Cnq5.home_app_bar, 10);
        sparseIntArray.put(W7Cnq5.acc_container, 11);
        sparseIntArray.put(W7Cnq5.acc_home_rv, 12);
        sparseIntArray.put(W7Cnq5.progressLoader, 13);
        sparseIntArray.put(W7Cnq5.progressLoaderDark, 14);
        sparseIntArray.put(W7Cnq5.screenoverlay, 15);
        sparseIntArray.put(W7Cnq5.launch_time_view, 16);
        sparseIntArray.put(W7Cnq5.scan_icon, 17);
        sparseIntArray.put(W7Cnq5.scan_any_text, 18);
        sparseIntArray.put(W7Cnq5.acc_floating_nav_container, 19);
        sparseIntArray.put(W7Cnq5.scroll_indicator_container, 20);
    }

    public FragmentSFHomeWithoutDoodleBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 21, sIncludes, sViewsWithIds));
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
            this.accScanBtn.setOnClickListener(this.mCallback1);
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

    @Override // net.one97.paytm.landingpage.databinding.FragmentSFHomeWithoutDoodleBinding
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

    @Override // net.one97.paytm.landingpage.databinding.FragmentSFHomeWithoutDoodleBinding
    public void setViewModel(SFHomeVM sFHomeVM) {
        this.mViewModel = sFHomeVM;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(p229he.MY3jR.uYRSwDm);
        super.requestRebind();
    }

    private FragmentSFHomeWithoutDoodleBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SfToolBarLytBinding) objArr[4], (ConstraintLayout) objArr[11], (LinearLayout) objArr[19], (HomeRecyclerView) objArr[12], (CoordinatorLayout) objArr[0], (LinearLayout) objArr[3], (View) objArr[6], (View) objArr[8], (AppBarLayout) objArr[10], (CollapsingToolbarLayout) objArr[1], (ConstraintLayout) objArr[5], (LottieAnimationView) objArr[9], (FrameLayout) objArr[16], (LottieAnimationView) objArr[13], (LottieAnimationView) objArr[14], (TextView) objArr[18], (AppCompatImageView) objArr[17], (View) objArr[15], (LinearLayout) objArr[20], (View) objArr[7], new Gyx10a((ViewStub) objArr[2]));
        this.mDirtyFlags = -1L;
        setContainedBinding(this.accCommonToolbar);
        this.accParentLayout.setTag(null);
        this.accScanBtn.setTag(null);
        this.homeCollapsingToolbar.setTag(null);
        this.vsNoNetwork.qLLw0g(this);
        setRootTag(view);
        this.mCallback1 = new MY3jR(this, 1);
        invalidateAll();
    }
}
