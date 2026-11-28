package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import cozkde5.W7Cnq5;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonLayoutBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRvWithHeaderFooterBindingImpl extends ItemRvWithHeaderFooterBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback52;
    private final View.OnClickListener mCallback53;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.viewstub_footer, 8);
        sparseIntArray.put(R.id.gl_start, 9);
        sparseIntArray.put(R.id.gl_end, 10);
        sparseIntArray.put(R.id.gl_top, 11);
        sparseIntArray.put(R.id.gl_bottom, 12);
        sparseIntArray.put(R.id.StartMarginView, 13);
        sparseIntArray.put(R.id.icon_end_view, 14);
        sparseIntArray.put(R.id.acc_rvThinBanner, 15);
        sparseIntArray.put(R.id.view2, 16);
    }

    public ItemRvWithHeaderFooterBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 17, sIncludes, sViewsWithIds));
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
        Header header;
        if (i10 == 1) {
            ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
            net.one97.storefront.modal.sfcommon.View view2 = this.mView;
            if (clickableRVChildViewHolder == null || TextUtils.isEmpty(clickableRVChildViewHolder.getViewAllDeepLink(view2))) {
                return;
            }
            clickableRVChildViewHolder.handleHeaderClick(view2);
            return;
        }
        if (i10 != 2) {
            return;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder2 = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view3 = this.mView;
        if (view3 == null || (header = view3.getHeader()) == null || TextUtils.isEmpty(header.getUrl()) || clickableRVChildViewHolder2 == null) {
            return;
        }
        clickableRVChildViewHolder2.handleSubHeaderClick(view3);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0203 A[PHI: r11 r35
  0x0203: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v6 java.lang.String) binds: [B:114:0x01e5, B:120:0x01f9] A[DONT_GENERATE, DONT_INLINE]
  0x0203: PHI (r35v2 boolean) = (r35v1 boolean), (r35v6 boolean) binds: [B:114:0x01e5, B:120:0x01f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x0222 A[PHI: r25
  0x0222: PHI (r25v5 long) = (r25v4 long), (r25v10 long) binds: [B:126:0x0209, B:135:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        float f10;
        long j12;
        long j13;
        long j14;
        String str;
        Header header;
        String title;
        String str2;
        String titleColor;
        String imageUrl;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        boolean z13;
        boolean z14;
        long j15;
        Context context;
        boolean z15;
        long j16;
        int i13;
        int i14;
        boolean z16;
        Header header2;
        String title2;
        String imageUrl2;
        int i15;
        boolean z17;
        String url;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        String str3 = null;
        float f11 = 0.0f;
        if ((31 & j10) != 0) {
            long j17 = j10 & 25;
            if (j17 != 0) {
                String title3 = view != null ? view.getTitle() : null;
                boolean zIsEmpty = TextUtils.isEmpty(title3);
                if (j17 != 0) {
                    j10 |= zIsEmpty ? 64L : 32L;
                }
                z10 = !zIsEmpty;
                j11 = 0;
                float dimension = this.title.getResources().getDimension(zIsEmpty ? R.dimen.dimen_0dp : R.dimen.dimen_14dp);
                if ((j10 & 25) != 0) {
                    j10 |= !zIsEmpty ? 327680L : 163840L;
                }
                i10 = !zIsEmpty ? 0 : 8;
                String str4 = title3;
                f11 = dimension;
                str = str4;
            } else {
                j11 = 0;
                str = null;
                i10 = 0;
                z10 = false;
            }
            if ((j10 & 23) != j11) {
                header2 = view != null ? view.getHeader() : null;
                long j18 = j10 & 17;
                if (j18 != j11) {
                    if (header2 != null) {
                        title2 = header2.getTitle();
                        titleColor = header2.getTitleColor();
                        url = header2.getUrl();
                    } else {
                        title2 = null;
                        titleColor = null;
                        url = null;
                    }
                    boolean zIsEmpty2 = TextUtils.isEmpty(title2);
                    boolean zIsEmpty3 = TextUtils.isEmpty(titleColor);
                    z12 = !zIsEmpty2;
                    z13 = !zIsEmpty3;
                    z17 = !TextUtils.isEmpty(url);
                    if (j18 != j11) {
                        j10 = !zIsEmpty2 ? j10 | 1048576 : j10 | 524288;
                    }
                    if ((j10 & 17) != j11) {
                        j10 |= !zIsEmpty3 ? 16384L : 8192L;
                    }
                    i15 = !zIsEmpty2 ? 0 : 8;
                } else {
                    title2 = null;
                    titleColor = null;
                    i15 = 0;
                    z17 = false;
                    z12 = false;
                    z13 = false;
                }
                imageUrl2 = header2 != null ? header2.getImageUrl() : null;
                long j19 = j10 & 17;
                if (j19 != j11) {
                    boolean zIsEmpty4 = TextUtils.isEmpty(imageUrl2);
                    z14 = !zIsEmpty4;
                    if (j19 != j11) {
                        j10 |= !zIsEmpty4 ? 4194304L : 2097152L;
                    }
                } else {
                    z14 = false;
                }
            } else {
                header2 = null;
                title2 = null;
                titleColor = null;
                imageUrl2 = null;
                i15 = 0;
                z17 = false;
                z12 = false;
                z13 = false;
                z14 = false;
            }
            if ((j10 & 21) != j11) {
                imageUrl = view != null ? view.getImageUrl() : null;
                long j20 = j10 & 17;
                if (j20 != j11) {
                    boolean zIsEmpty5 = TextUtils.isEmpty(imageUrl);
                    if (j20 != j11) {
                        j10 |= !zIsEmpty5 ? 256L : 128L;
                    }
                    i12 = !zIsEmpty5 ? 0 : 8;
                }
                f10 = f11;
                header = header2;
                j12 = 524288;
                i11 = i15;
                title = title2;
                j13 = 1048576;
                z11 = z17;
                str2 = imageUrl2;
                j14 = 23;
            } else {
                imageUrl = null;
            }
            i12 = 0;
            f10 = f11;
            header = header2;
            j12 = 524288;
            i11 = i15;
            title = title2;
            j13 = 1048576;
            z11 = z17;
            str2 = imageUrl2;
            j14 = 23;
        } else {
            j11 = 0;
            f10 = 0.0f;
            j12 = 524288;
            j13 = 1048576;
            j14 = 23;
            str = null;
            header = null;
            title = null;
            str2 = null;
            titleColor = null;
            imageUrl = null;
            i10 = 0;
            z10 = false;
            i11 = 0;
            z11 = false;
            i12 = 0;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if ((j10 & j14) != j11) {
            Context context2 = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getContext() : null;
            if ((j10 & 19) != j11) {
                z16 = !TextUtils.isEmpty(clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getViewAllDeepLink(view) : null);
            } else {
                z16 = false;
            }
            long j21 = j10;
            z15 = z16;
            j15 = j21;
            context = context2;
        } else {
            j15 = j10;
            context = null;
            z15 = false;
        }
        long j22 = j15 & 17;
        if (j22 != j11) {
            str3 = z13 ? titleColor : SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        String str5 = str3;
        if ((j15 & 4325376) == j11) {
            j16 = j15;
        } else {
            if (view != null) {
                header = view.getHeader();
            }
            if (header != null) {
                title = header.getTitle();
            }
            boolean zIsEmpty6 = TextUtils.isEmpty(title);
            z12 = !zIsEmpty6;
            if (j22 != j11) {
                j16 = !zIsEmpty6 ? j15 | j13 : j15 | j12;
            } else {
                j16 = j15;
            }
        }
        long j23 = j16 & 25;
        if (j23 == j11) {
            i13 = 0;
        } else {
            boolean z18 = z10 ? true : z12;
            if (j23 != j11) {
                j16 |= z18 ? 4096L : 2048L;
            }
            if (z18) {
                i13 = 0;
            } else {
                i13 = 8;
            }
        }
        long j24 = j16 & 17;
        if (j24 != j11) {
            if (!z14) {
                z12 = false;
            }
            if (j24 != j11) {
                j16 |= z12 ? 1024L : 512L;
            }
            i14 = z12 ? 0 : 8;
        } else {
            i14 = 0;
        }
        String str6 = str2;
        if ((j16 & 25) != j11) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.accClParent.setContentDescription(str);
                this.headerTitle.setContentDescription(str);
            }
            cozkde5.XbU7b.osx7Pl0E(this.headerTitle, str);
            this.headerTitle.setVisibility(i10);
            CommonLayoutBindings.setTopMargin(this.title, f10);
            this.view.setVisibility(i13);
        }
        if ((j16 & 20) != j11) {
            CommonTextBindings.setTitleTextTheme(this.headerTitle, customAction);
            CommonTextBindings.setTitleTextTheme(this.title, customAction);
            if (this.viewstubFooter.zPJpxWz()) {
                this.viewstubFooter.dUI84().setVariable(BR.customAction, customAction);
            }
        }
        if ((j16 & 19) != j11) {
            W7Cnq5.eLbhX59K(this.headerTitle, this.mCallback52, z15);
        }
        if ((j16 & 17) != j11) {
            this.icon.setVisibility(i14);
            W7Cnq5.eLbhX59K(this.overlay, this.mCallback53, z11);
            cozkde5.XbU7b.osx7Pl0E(this.title, title);
            this.title.setVisibility(i11);
            CommonTextBindings.settextColor(this.title, str5);
            this.viewBg.setVisibility(i12);
            if (this.viewstubFooter.zPJpxWz()) {
                this.viewstubFooter.dUI84().setVariable(BR.view, view);
            }
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.overlay.setContentDescription(title);
            }
        }
        if ((j16 & j14) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.icon, str6, 0, false, true, 0, context, false, customAction, false);
        }
        if ((j16 & 18) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.iconStart, null, 0, false, false, 0, context, false, null, false);
            if (this.viewstubFooter.zPJpxWz()) {
                this.viewstubFooter.dUI84().setVariable(BR.handler, clickableRVChildViewHolder);
            }
        }
        if ((j16 & 21) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.viewBg, imageUrl, 0, false, true, 0, null, false, customAction, false);
        }
        if (this.viewstubFooter.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.viewstubFooter.dUI84());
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

    @Override // net.one97.storefront.databinding.ItemRvWithHeaderFooterBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRvWithHeaderFooterBinding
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
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemRvWithHeaderFooterBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemRvWithHeaderFooterBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[13], (ConstraintLayout) objArr[0], (RecyclerView) objArr[15], (Guideline) objArr[12], (Guideline) objArr[10], (Guideline) objArr[9], (Guideline) objArr[11], (SFRobotoTextView) objArr[2], (SFBaseImageView) objArr[5], (View) objArr[14], (SFBaseImageView) objArr[3], (View) objArr[6], (TextView) objArr[4], (View) objArr[7], (View) objArr[16], (SFBaseImageView) objArr[1], new Gyx10a((ViewStub) objArr[8]));
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.headerTitle.setTag(null);
        this.icon.setTag(null);
        this.iconStart.setTag(null);
        this.overlay.setTag(null);
        this.title.setTag(null);
        this.view.setTag(null);
        this.viewBg.setTag(null);
        this.viewstubFooter.qLLw0g(this);
        setRootTag(view);
        this.mCallback52 = new OnClickListener(this, 1);
        this.mCallback53 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
