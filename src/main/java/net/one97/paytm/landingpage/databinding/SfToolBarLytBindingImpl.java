package net.one97.paytm.landingpage.databinding;

import Ld.AAnYcst;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.widget.HomeImageView;
import p229he.W7Cnq5;
import p290je.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SfToolBarLytBindingImpl extends SfToolBarLytBinding implements MY3jR.InterfaceC1475MY3jR {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback10;
    private final View.OnClickListener mCallback11;
    private final View.OnClickListener mCallback12;
    private final View.OnClickListener mCallback13;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(W7Cnq5.toolbar_static_row, 5);
        sparseIntArray.put(W7Cnq5.festive_lottie, 6);
        sparseIntArray.put(W7Cnq5.ic_user_img, 7);
        sparseIntArray.put(W7Cnq5.ic_user_name_img, 8);
        sparseIntArray.put(W7Cnq5.update_lottie, 9);
        sparseIntArray.put(W7Cnq5.noti_circle, 10);
        sparseIntArray.put(W7Cnq5.homeLogo, 11);
        sparseIntArray.put(W7Cnq5.llHeaderPill, 12);
        sparseIntArray.put(W7Cnq5.ivHeaderPill, 13);
        sparseIntArray.put(W7Cnq5.tvHeaderPill, 14);
        sparseIntArray.put(W7Cnq5.searchHeaderStub, 15);
    }

    public SfToolBarLytBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
    }

    @Override // p290je.MY3jR.InterfaceC1475MY3jR
    public final void _internalCallbackOnClick(int i10, View view) {
        AAnYcst aAnYcst;
        if (i10 == 1) {
            AAnYcst aAnYcst2 = this.mClickHandler;
            if (aAnYcst2 != null) {
                aAnYcst2.gW1Jxr();
                return;
            }
            return;
        }
        if (i10 == 2) {
            AAnYcst aAnYcst3 = this.mClickHandler;
            if (aAnYcst3 != null) {
                aAnYcst3.uahdTd();
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4 && (aAnYcst = this.mClickHandler) != null) {
                aAnYcst.r1Qlf();
                return;
            }
            return;
        }
        AAnYcst aAnYcst4 = this.mClickHandler;
        if (aAnYcst4 != null) {
            aAnYcst4.njNibPNp();
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j10 & 2) != 0) {
            this.grpTitle.setOnClickListener(this.mCallback10);
            this.helpSupportIcon.setOnClickListener(this.mCallback13);
            this.searchIcon.setOnClickListener(this.mCallback11);
            this.updateIconHome.setOnClickListener(this.mCallback12);
        }
        if (this.searchHeaderStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.searchHeaderStub.dUI84());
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        return false;
    }

    @Override // net.one97.paytm.landingpage.databinding.SfToolBarLytBinding
    public void setClickHandler(AAnYcst aAnYcst) {
        this.mClickHandler = aAnYcst;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(p229he.MY3jR.eLbhX59K);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (p229he.MY3jR.eLbhX59K != i10) {
            return false;
        }
        setClickHandler((AAnYcst) obj);
        return true;
    }

    private SfToolBarLytBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 0, (ConstraintLayout) objArr[0], (LottieAnimationView) objArr[6], (View) objArr[1], (AppCompatImageView) objArr[4], (HomeImageView) objArr[11], (AppCompatImageView) objArr[7], (TextView) objArr[8], (AppCompatImageView) objArr[13], (LinearLayout) objArr[12], (AppCompatTextView) objArr[10], new Gyx10a((ViewStub) objArr[15]), (AppCompatImageView) objArr[2], (ConstraintLayout) objArr[5], (AppCompatTextView) objArr[14], (AppCompatImageView) objArr[3], (LottieAnimationView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.accRootHeader.setTag(null);
        this.grpTitle.setTag(null);
        this.helpSupportIcon.setTag(null);
        this.searchHeaderStub.qLLw0g(this);
        this.searchIcon.setTag(null);
        this.updateIconHome.setTag(null);
        setRootTag(view);
        this.mCallback12 = new MY3jR(this, 3);
        this.mCallback13 = new MY3jR(this, 4);
        this.mCallback10 = new MY3jR(this, 1);
        this.mCallback11 = new MY3jR(this, 2);
        invalidateAll();
    }
}
