package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CarouselPortraitSmallLayoutBindingImpl extends CarouselPortraitSmallLayoutBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback87;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.acc_rv, 3);
        sparseIntArray.put(R.id.custom_seekbar_stub, 4);
    }

    public CarouselPortraitSmallLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 5, sIncludes, sViewsWithIds));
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
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (clickableRVChildViewHolder != null) {
            clickableRVChildViewHolder.viewAllRedirection(view2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008a  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        SFBgColor sFBgColorCreateSfBgColorXML;
        String str;
        int i10;
        String imageUrl;
        int i11;
        boolean zIsEmpty;
        long j11;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        String title = null;
        if ((j10 & 18) != 0) {
            sFBgColorCreateSfBgColorXML = SFPaletteUtility.createSfBgColorXML(SFPalette.BG.ITEM_RIPPLE_COLOR, VI3TfJlk.getColorFromResource(this.viewAllIv, R.color.gray_background_color), null, clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getmCustomAction() : null);
        } else {
            sFBgColorCreateSfBgColorXML = null;
        }
        int i12 = 0;
        if ((j10 & 25) != 0) {
            long j12 = j10 & 17;
            if (j12 != 0) {
                ViewTab viewTab = view != null ? view.getViewTab() : null;
                imageUrl = viewTab != null ? viewTab.getImageUrl() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(imageUrl);
                if (j12 != 0) {
                    j10 |= !zIsEmpty2 ? 64L : 32L;
                }
                if (zIsEmpty2) {
                    i11 = 8;
                }
                title = view != null ? view.getTitle() : null;
                zIsEmpty = TextUtils.isEmpty(title);
                if ((j10 & 25) != 0) {
                    if (zIsEmpty) {
                        j11 = 128;
                    } else {
                        j11 = 256;
                    }
                    j10 |= j11;
                }
                i10 = zIsEmpty ? 8 : 0;
                str = imageUrl;
                i12 = i11;
            } else {
                imageUrl = null;
            }
            i11 = 0;
            if (view != null) {
            }
            zIsEmpty = TextUtils.isEmpty(title);
            if ((j10 & 25) != 0) {
                if (zIsEmpty) {
                    j11 = 256;
                } else {
                    j11 = 128;
                }
                j10 |= j11;
            }
            i10 = zIsEmpty ? 8 : 0;
            str = imageUrl;
            i12 = i11;
        } else {
            str = null;
            i10 = 0;
        }
        if ((25 & j10) != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.accClParent.setContentDescription(title);
            }
            cozkde5.XbU7b.osx7Pl0E(this.viewName, title);
            CommonAccessibilityBindings.setTitleContentDescription(this.viewName, title);
            this.viewName.setVisibility(i10);
        }
        if ((j10 & 17) != 0) {
            this.viewAllIv.setVisibility(i12);
            ClickableRVChildViewHolder.setImageUrl(this.viewAllIv, str, 0, false, false, 0, null, false, null, false);
        }
        if ((16 & j10) != 0) {
            this.viewAllIv.setOnClickListener(this.mCallback87);
        }
        if ((j10 & 18) != 0) {
            SFPaletteUtility.setSfBgColorOnDataBinding(this.viewAllIv, sFBgColorCreateSfBgColorXML);
        }
        if (this.customSeekbarStub.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.customSeekbarStub.dUI84());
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

    @Override // net.one97.storefront.databinding.CarouselPortraitSmallLayoutBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
    }

    @Override // net.one97.storefront.databinding.CarouselPortraitSmallLayoutBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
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

    @Override // net.one97.storefront.databinding.CarouselPortraitSmallLayoutBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private CarouselPortraitSmallLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (RelativeLayout) objArr[0], (RecyclerView) objArr[3], new Gyx10a((ViewStub) objArr[4]), (SFBaseImageView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.customSeekbarStub.qLLw0g(this);
        this.viewAllIv.setTag(null);
        this.viewName.setTag(null);
        setRootTag(view);
        this.mCallback87 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
