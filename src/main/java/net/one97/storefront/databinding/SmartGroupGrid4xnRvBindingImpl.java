package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SmartGroupGrid4xnRvBindingImpl extends SmartGroupGrid4xnRvBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback126;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gl_start, 3);
        sparseIntArray.put(R.id.gl_end, 4);
        sparseIntArray.put(R.id.gl_top, 5);
        sparseIntArray.put(R.id.gl_bottom, 6);
        sparseIntArray.put(R.id.right_text_view, 7);
        sparseIntArray.put(R.id.right_icon, 8);
        sparseIntArray.put(R.id.view_tab_image, 9);
        sparseIntArray.put(R.id.acc_expandGroup, 10);
        sparseIntArray.put(R.id.acc_footerViewChipRV, 11);
        sparseIntArray.put(R.id.footer_view_stub, 12);
        sparseIntArray.put(R.id.footer_2_view_stub, 13);
        sparseIntArray.put(R.id.acc_view_all_bottom_container, 14);
        sparseIntArray.put(R.id.config_shimmer_stub, 15);
        sparseIntArray.put(R.id.acc_footerShimmer, 16);
        sparseIntArray.put(R.id.textShimmer1, 17);
    }

    public SmartGroupGrid4xnRvBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 18, sIncludes, sViewsWithIds));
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
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ViewTab viewTab;
        SmartGroupGrid4XNVH smartGroupGrid4XNVH = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (view2 == null || (viewTab = view2.getViewTab()) == null || TextUtils.isEmpty(viewTab.getUrl()) || smartGroupGrid4XNVH == null) {
            return;
        }
        smartGroupGrid4XNVH.handleViewAllClickFor4xn(view2);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        int i10;
        boolean zIsEmpty;
        String title;
        SFTextColor sFTextColorCreateSfTextColorXML;
        String subtitle;
        String strConcat;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        SmartGroupGrid4XNVH smartGroupGrid4XNVH = this.mHandler;
        long j11 = j10 & 13;
        boolean zIsEmpty2 = false;
        String str = null;
        if (j11 != 0) {
            title = view != null ? view.getTitle() : null;
            zIsEmpty = TextUtils.isEmpty(title);
            if (j11 != 0) {
                j10 = zIsEmpty ? j10 | 2048 : j10 | 1024;
            }
            if ((j10 & 13) != 0) {
                j10 |= !zIsEmpty ? 128L : 64L;
            }
            i10 = !zIsEmpty ? 0 : 8;
        } else {
            i10 = 0;
            zIsEmpty = false;
            title = null;
        }
        if ((j10 & 10) != 0) {
            sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.quickMoney, R.color.color_000000), null, smartGroupGrid4XNVH != null ? smartGroupGrid4XNVH.getmCustomAction() : null);
        } else {
            sFTextColorCreateSfTextColorXML = null;
        }
        if ((3072 & j10) != r4) {
            subtitle = view != null ? view.getSubtitle() : null;
            zIsEmpty2 = TextUtils.isEmpty(subtitle);
            if ((j10 & 2048) != r4) {
                j10 |= zIsEmpty2 ? 32L : 16L;
            }
            if ((j10 & 1024) != 0) {
                j10 = zIsEmpty2 ? j10 | 512 : j10 | 256;
            }
        } else {
            subtitle = null;
        }
        if ((j10 & 768) != r4 && view != null) {
            title = view.getTitle();
        }
        String str2 = title;
        if ((256 & j10) != r4) {
            String str3 = " " + subtitle;
            if (str2 != null) {
                strConcat = str2.concat(str3);
            } else {
                strConcat = null;
            }
        } else {
            strConcat = null;
        }
        if ((2048 & j10) == r4) {
            subtitle = null;
        } else if (zIsEmpty2) {
            subtitle = "";
        }
        if ((1024 & j10) == r4) {
            strConcat = null;
        } else if (zIsEmpty2) {
            strConcat = str2;
        }
        long j12 = j10 & 13;
        if (j12 != r4) {
            str = zIsEmpty ? subtitle : strConcat;
        }
        if (j12 != r4) {
            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accLlParent, view, str);
            CommonAccessibilityBindings.setTitleContentDescription(this.quickMoney, str2);
            cozkde5.XbU7b.osx7Pl0E(this.quickMoney, str2);
            this.quickMoney.setVisibility(i10);
        }
        if ((8 & j10) != r4) {
            this.accTextRightContainer.setOnClickListener(this.mCallback126);
        }
        if ((j10 & 10) != r4) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.quickMoney, sFTextColorCreateSfTextColorXML);
        }
        if (this.accExpandGroup.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.accExpandGroup.dUI84());
        }
        if (this.accViewAllBottomContainer.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.accViewAllBottomContainer.dUI84());
        }
        if (this.configShimmerStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.configShimmerStub.dUI84());
        }
        if (this.footer2ViewStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.footer2ViewStub.dUI84());
        }
        if (this.footerViewStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.footerViewStub.dUI84());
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
            this.mDirtyFlags = 8L;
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

    @Override // net.one97.storefront.databinding.SmartGroupGrid4xnRvBinding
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
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((SmartGroupGrid4XNVH) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.SmartGroupGrid4xnRvBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private SmartGroupGrid4xnRvBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, new Gyx10a((ViewStub) objArr[10]), (ShimmerFrameLayout) objArr[16], (RecyclerView) objArr[11], (ConstraintLayout) objArr[0], (LinearLayout) objArr[2], new Gyx10a((ViewStub) objArr[14]), new Gyx10a((ViewStub) objArr[15]), new Gyx10a((ViewStub) objArr[13]), new Gyx10a((ViewStub) objArr[12]), (Guideline) objArr[6], (Guideline) objArr[4], (Guideline) objArr[3], (Guideline) objArr[5], (TextView) objArr[1], (SFBaseImageView) objArr[8], (TextView) objArr[7], (View) objArr[17], (SFBaseImageView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.accExpandGroup.qLLw0g(this);
        this.accLlParent.setTag(null);
        this.accTextRightContainer.setTag(null);
        this.accViewAllBottomContainer.qLLw0g(this);
        this.configShimmerStub.qLLw0g(this);
        this.footer2ViewStub.qLLw0g(this);
        this.footerViewStub.qLLw0g(this);
        this.quickMoney.setTag(null);
        setRootTag(view);
        this.mCallback126 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
