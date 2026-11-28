package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.W7Cnq5;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonLayoutBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class WidgetHeaderLayoutBindingImpl extends WidgetHeaderLayoutBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback41;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.animating_views, 10);
        sparseIntArray.put(R.id.end_barrier, 11);
    }

    public WidgetHeaderLayoutBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 12, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.title) {
            synchronized (this) {
                this.mDirtyFlags |= 8;
            }
            return true;
        }
        if (i10 != BR.spannableTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        ViewTab viewTab;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (view2 == null || (viewTab = view2.getViewTab()) == null || TextUtils.isEmpty(viewTab.getUrl()) || clickableRVChildViewHolder == null) {
            return;
        }
        clickableRVChildViewHolder.handleViewAllClick(view2);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01d6 A[PHI: r2
  0x01d6: PHI (r2v24 long) = (r2v2 long), (r2v29 long) binds: [B:105:0x01b7, B:114:0x01d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:185:0x02a9 A[PHI: r2
  0x02a9: PHI (r2v5 long) = (r2v4 long), (r2v18 long) binds: [B:173:0x028f, B:182:0x02a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:200:0x02d1 A[PHI: r2
  0x02d1: PHI (r2v7 long) = (r2v6 long), (r2v16 long) binds: [B:187:0x02af, B:198:0x02cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab A[PHI: r2
  0x00ab: PHI (r2v45 long) = (r2v37 long), (r2v47 long) binds: [B:34:0x0089, B:44:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        CharSequence charSequence;
        String title;
        String str;
        ViewTab viewTab;
        String subtitle;
        int i10;
        boolean z10;
        int i11;
        boolean zCheckHeaderAnimationTabVisibility;
        boolean z11;
        String str2;
        boolean zCheckWidgetHeaderVisibility;
        boolean zCheckHeaderSubtitleVisibility;
        long j13;
        boolean z12;
        int i12;
        boolean zCheckViewAllVisibilityForCommonHeader;
        String str3;
        boolean z13;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z14;
        boolean z15;
        String viewAllLabel;
        CharSequence spannableTitle;
        boolean z16;
        String imageUrl;
        int i18;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        int i19 = 0;
        if ((63 & j10) != 0) {
            if ((j10 & 57) == 0 || view == null) {
                title = null;
                spannableTitle = null;
            } else {
                title = view.getTitle();
                spannableTitle = view.getSpannableTitle();
            }
            long j14 = j10 & 33;
            if (j14 != 0) {
                if (view != null) {
                    viewTab = view.getViewTab();
                    subtitle = view.getSubtitle();
                } else {
                    viewTab = null;
                    subtitle = null;
                }
                boolean zIsEmpty = TextUtils.isEmpty(viewTab != null ? viewTab.getUrl() : null);
                z16 = !zIsEmpty;
                if (j14 != 0) {
                    j10 |= !zIsEmpty ? 8589934592L : 4294967296L;
                }
            } else {
                viewTab = null;
                subtitle = null;
                z16 = false;
            }
            if ((j10 & 37) != 0) {
                ViewTab viewTab2 = view != null ? view.getViewTab() : null;
                long j15 = j10 & 33;
                if (j15 == 0) {
                    i18 = 0;
                } else {
                    boolean zIsEmpty2 = TextUtils.isEmpty(viewTab2 != null ? viewTab2.getBgColor() : null);
                    if (j15 != 0) {
                        j10 |= zIsEmpty2 ? 33554432L : 16777216L;
                    }
                    if (zIsEmpty2) {
                        i18 = 8;
                    } else {
                        i18 = 0;
                    }
                }
                imageUrl = viewTab2 != null ? viewTab2.getImageUrl() : null;
            } else {
                imageUrl = null;
                i18 = 0;
            }
            if ((j10 & 35) != 0) {
                zCheckHeaderAnimationTabVisibility = WidgetUtil.checkHeaderAnimationTabVisibility(view);
                if ((j10 & 33) != 0) {
                    j10 |= zCheckHeaderAnimationTabVisibility ? 512L : 256L;
                }
                if ((j10 & 35) != 0) {
                    j10 |= zCheckHeaderAnimationTabVisibility ? 2684354560L : 1342177280L;
                }
                int i20 = ((j10 & 33) == 0 || zCheckHeaderAnimationTabVisibility) ? 0 : 8;
                z11 = !zCheckHeaderAnimationTabVisibility;
                if ((j10 & 35) != 0) {
                    j10 |= !zCheckHeaderAnimationTabVisibility ? 524288L : 262144L;
                }
                str = imageUrl;
                z10 = z16;
                charSequence = spannableTitle;
                j11 = 0;
                i10 = i18;
                j12 = 33;
                i11 = i20;
            } else {
                zCheckHeaderAnimationTabVisibility = false;
                z11 = false;
                str = imageUrl;
                z10 = z16;
                i11 = 0;
                charSequence = spannableTitle;
                j11 = 0;
                i10 = i18;
                j12 = 33;
            }
        } else {
            j11 = 0;
            j12 = 33;
            charSequence = null;
            title = null;
            str = null;
            viewTab = null;
            subtitle = null;
            i10 = 0;
            z10 = false;
            i11 = 0;
            zCheckHeaderAnimationTabVisibility = false;
            z11 = false;
        }
        if ((j10 & 43) != j11) {
            long j16 = j10 & 35;
            if (j16 != j11) {
                if (clickableRVChildViewHolder != null) {
                    viewAllLabel = clickableRVChildViewHolder.getViewAllLabel(view);
                    zCheckHeaderSubtitleVisibility = clickableRVChildViewHolder.checkHeaderSubtitleVisibility(view);
                } else {
                    viewAllLabel = null;
                    zCheckHeaderSubtitleVisibility = false;
                }
                if (j16 != j11) {
                    j10 = zCheckHeaderSubtitleVisibility ? j10 | 2097152 : j10 | 1048576;
                }
            } else {
                viewAllLabel = null;
                zCheckHeaderSubtitleVisibility = false;
            }
            zCheckWidgetHeaderVisibility = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.checkWidgetHeaderVisibility(view) : false;
            if ((j10 & 43) != j11) {
                j10 = zCheckWidgetHeaderVisibility ? j10 | 8388608 : j10 | 4194304;
            }
            str2 = viewAllLabel;
        } else {
            str2 = null;
            zCheckWidgetHeaderVisibility = false;
            zCheckHeaderSubtitleVisibility = false;
        }
        if ((j10 & 1353187328) != j11) {
            long j17 = j10 & 1073741824;
            if (j17 == j11) {
                i12 = 0;
            } else {
                boolean zCheckViewAllImageVisibilityForCommonHeader = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.checkViewAllImageVisibilityForCommonHeader(view) : false;
                if (j17 != j11) {
                    j10 |= zCheckViewAllImageVisibilityForCommonHeader ? 134217728L : 67108864L;
                }
                if (zCheckViewAllImageVisibilityForCommonHeader) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
            }
            if ((j10 & 8388608) != j11) {
                if (view != null) {
                    title = view.getTitle();
                }
                z14 = !TextUtils.isEmpty(title);
            } else {
                z14 = false;
            }
            if ((j10 & 2097152) != j11) {
                if (view != null) {
                    subtitle = view.getSubtitle();
                }
                z15 = !TextUtils.isEmpty(subtitle);
            } else {
                z15 = false;
            }
            if ((j10 & 268959744) != j11) {
                zCheckViewAllVisibilityForCommonHeader = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.checkViewAllVisibilityForCommonHeader(view) : false;
                if ((j10 & 268435456) != j11) {
                    j10 = zCheckViewAllVisibilityForCommonHeader ? j10 | 128 : j10 | 64;
                }
            } else {
                zCheckViewAllVisibilityForCommonHeader = false;
            }
            str3 = subtitle;
            z12 = z14;
            z13 = z15;
            j13 = 35;
        } else {
            j13 = 35;
            z12 = false;
            i12 = 0;
            zCheckViewAllVisibilityForCommonHeader = false;
            str3 = subtitle;
            z13 = false;
        }
        long j18 = j10 & j13;
        if (j18 != j11) {
            boolean z17 = z11 ? zCheckViewAllVisibilityForCommonHeader : false;
            if (!zCheckHeaderSubtitleVisibility) {
                z13 = false;
            }
            if (zCheckHeaderAnimationTabVisibility) {
                i12 = 8;
            }
            if (j18 != j11) {
                j10 |= z17 ? 32768L : 16384L;
            }
            if ((j10 & j13) != j11) {
                j10 |= z13 ? 8192L : 4096L;
            }
            int i21 = z17 ? 0 : 8;
            i13 = z13 ? 0 : 8;
            i14 = i12;
            i15 = i21;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        long j19 = j10 & 43;
        if (j19 == j11) {
            i16 = 0;
        } else {
            if (!zCheckWidgetHeaderVisibility) {
                z12 = false;
            }
            if (j19 != j11) {
                j10 |= z12 ? 131072L : 65536L;
            }
            if (z12) {
                i16 = 0;
            } else {
                i16 = 8;
            }
        }
        long j20 = j10 & 128;
        if (j20 == j11) {
            i17 = 0;
        } else {
            if (view != null) {
                viewTab = view.getViewTab();
            }
            boolean zIsEmpty3 = TextUtils.isEmpty(viewTab != null ? viewTab.getImageUrl() : null);
            if (j20 != j11) {
                j10 |= zIsEmpty3 ? 2048L : 1024L;
            }
            if (zIsEmpty3) {
                i17 = 8;
            } else {
                i17 = 0;
            }
        }
        if ((j10 & 268435456) == j11) {
            i17 = 0;
        } else if (!zCheckViewAllVisibilityForCommonHeader) {
            i17 = 8;
        }
        long j21 = j10 & j13;
        if (j21 != j11) {
            i19 = zCheckHeaderAnimationTabVisibility ? 8 : i17;
        }
        if ((j10 & 43) != j11) {
            this.accClParent.setVisibility(i16);
        }
        if ((j10 & j12) != j11) {
            if (!this.animatingViews.zPJpxWz()) {
                this.animatingViews.rjljd6i().setVisibility(i11);
            }
            if (this.animatingViews.zPJpxWz()) {
                this.animatingViews.dUI84().setVariable(BR.view, view);
            }
            CommonLayoutBindings.setPillTabBackground(this.pillBg, view);
            W7Cnq5.eLbhX59K(this.pillBg, this.mCallback41, z10);
            cozkde5.XbU7b.osx7Pl0E(this.subtitle, str3);
            CommonTextBindings.setViewTabTextSize(this.viewAll, view);
            this.viewLeftPadding.setVisibility(i10);
        }
        if ((34 & j10) != j11 && this.animatingViews.zPJpxWz()) {
            this.animatingViews.dUI84().setVariable(BR.handler, clickableRVChildViewHolder);
        }
        if ((36 & j10) != j11) {
            if (this.animatingViews.zPJpxWz()) {
                this.animatingViews.dUI84().setVariable(BR.customAction, customAction);
            }
            CommonColorBindings.updateDarkForeground(this.pillBg, customAction);
            CommonTextBindings.setTitleTextTheme(this.subtitle, customAction);
            CommonTextBindings.setHeaderTextTheme(this.title, customAction);
            CommonColorBindings.updateDarkForeground(this.viewAll, customAction);
        }
        if ((j10 & 37) != j11) {
            CommonColorBindings.setHeaderBackgroundColor(this.background, view, customAction);
            CommonTextBindings.setViewTabTextColor(this.viewAll, view, customAction);
            ClickableRVChildViewHolder.setImageUrl(this.viewTabImage, str, 0, false, false, 0, null, false, customAction, true);
            ClickableRVChildViewHolder.setImageUrl(this.viewTabPillImage, str, 0, false, false, 0, null, false, customAction, false);
        }
        if (j21 != j11) {
            CommonLayoutBindings.setGuidelineEnd(this.glEnd, view, clickableRVChildViewHolder);
            this.subtitle.setVisibility(i13);
            String str4 = str2;
            cozkde5.XbU7b.osx7Pl0E(this.viewAll, str4);
            this.viewAll.setVisibility(i15);
            this.viewTabImage.setVisibility(i14);
            this.viewTabPillImage.setVisibility(i19);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.pillBg.setContentDescription(str4);
            }
        }
        if ((j10 & 41) != j11) {
            CommonAccessibilityBindings.setTitleContentDescription(this.title, title);
        }
        if ((j10 & 57) != j11) {
            CommonTextBindings.setSfHighlightText(this.title, charSequence, title);
        }
        if (this.animatingViews.dUI84() != null) {
            VI3TfJlk.executeBindingsOn(this.animatingViews.dUI84());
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
            this.mDirtyFlags = 32L;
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

    @Override // net.one97.storefront.databinding.WidgetHeaderLayoutBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.WidgetHeaderLayoutBinding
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

    @Override // net.one97.storefront.databinding.WidgetHeaderLayoutBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private WidgetHeaderLayoutBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], new Gyx10a((ViewStub) objArr[10]), (View) objArr[1], (Barrier) objArr[11], (Guideline) objArr[3], (View) objArr[4], (AppCompatTextView) objArr[9], (TextView) objArr[2], (AppCompatTextView) objArr[7], (View) objArr[5], (SFBaseImageView) objArr[8], (SFBaseImageView) objArr[6]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.animatingViews.qLLw0g(this);
        this.background.setTag(null);
        this.glEnd.setTag(null);
        this.pillBg.setTag(null);
        this.subtitle.setTag(null);
        this.title.setTag(null);
        this.viewAll.setTag(null);
        this.viewLeftPadding.setTag(null);
        this.viewTabImage.setTag(null);
        this.viewTabPillImage.setTag(null);
        setRootTag(view);
        this.mCallback41 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
