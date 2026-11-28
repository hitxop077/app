package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import cozkde5.W7Cnq5;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.Button3XVH;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutButton3xBindingImpl extends LayoutButton3xBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback112;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.gl_start, 5);
        sparseIntArray.put(R.id.gl_end, 6);
        sparseIntArray.put(R.id.gl_top, 7);
        sparseIntArray.put(R.id.gl_bottom, 8);
        sparseIntArray.put(R.id.headerImage, 9);
        sparseIntArray.put(R.id.view, 10);
        sparseIntArray.put(R.id.viewTwo, 11);
        sparseIntArray.put(R.id.acc_rvThinBanner, 12);
        sparseIntArray.put(R.id.shimmer_button_3x, 13);
        sparseIntArray.put(R.id.shimmer_ll, 14);
    }

    public LayoutButton3xBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 15, sIncludes, sViewsWithIds));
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
        Button3XVH button3XVH = this.mHandlerVH;
        net.one97.storefront.modal.sfcommon.View view2 = this.mView;
        if (view2 == null || (header = view2.getHeader()) == null || TextUtils.isEmpty(header.getUrl()) || button3XVH == null) {
            return;
        }
        button3XVH.handleHeaderClick(view2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0188  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01db  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:115:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x012d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0135  */
    /* JADX WARN: Code duplicated, block: B:70:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0147  */
    /* JADX WARN: Code duplicated, block: B:77:0x014c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0154 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0162  */
    /* JADX WARN: Code duplicated, block: B:86:0x0165  */
    /* JADX WARN: Code duplicated, block: B:89:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0170  */
    /* JADX WARN: Code duplicated, block: B:93:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    /* JADX WARN: Code duplicated, block: B:96:0x017b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180 A[PHI: r2
  0x0180: PHI (r2v3 long) = (r2v2 long), (r2v6 long) binds: [B:88:0x016b, B:97:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        Header header;
        String altImageUrl;
        String title;
        String titleColor;
        String url;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Context context;
        boolean z14;
        long j12;
        String str2;
        String str3;
        int i11;
        String str4;
        long j13;
        String title2;
        Header header2;
        long j14;
        long j15;
        String imageUrl;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        long j16;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        Button3XVH button3XVH = this.mHandlerVH;
        CustomAction customAction = this.mCustomAction;
        long j17 = 4096;
        String str5 = null;
        if ((31 & j10) != 0) {
            long j18 = j10 & 25;
            if (j18 != 0) {
                title2 = view != null ? view.getTitle() : null;
                boolean zIsEmpty3 = TextUtils.isEmpty(title2);
                if (j18 != 0) {
                    j10 |= zIsEmpty3 ? 256L : 128L;
                }
                if (zIsEmpty3) {
                    i10 = 8;
                }
                if ((j10 & 23) != 0) {
                    if (view != null) {
                        header2 = view.getHeader();
                    } else {
                        header2 = null;
                    }
                    j14 = j10 & 17;
                    if (j14 != 0) {
                        if (header2 != null) {
                            title = header2.getTitle();
                            imageUrl = header2.getImageUrl();
                            titleColor = header2.getTitleColor();
                            url = header2.getUrl();
                        } else {
                            title = null;
                            imageUrl = null;
                            titleColor = null;
                            url = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(imageUrl);
                        zIsEmpty2 = TextUtils.isEmpty(titleColor);
                        z12 = !zIsEmpty;
                        z13 = !zIsEmpty2;
                        z10 = !TextUtils.isEmpty(url);
                        if (j14 != 0) {
                            if (zIsEmpty) {
                                j10 |= 8192;
                            } else {
                                j10 |= 16384;
                            }
                        }
                        if ((j10 & 17) != 0) {
                            if (zIsEmpty2) {
                                j16 = 512;
                            } else {
                                j16 = 1024;
                            }
                            j10 |= j16;
                        }
                    } else {
                        title = null;
                        titleColor = null;
                        url = null;
                        z10 = false;
                        z12 = false;
                        z13 = false;
                    }
                    j15 = j10 & 21;
                    if (j15 != 0) {
                        if (header2 != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (j15 != 0) {
                            if (z11) {
                                j10 |= 4096;
                            } else {
                                j10 |= 2048;
                            }
                        }
                    } else {
                        z11 = false;
                    }
                    if (header2 != null) {
                        altImageUrl = header2.getAltImageUrl();
                        j17 = 4096;
                    } else {
                        j17 = 4096;
                        altImageUrl = null;
                    }
                    str = title2;
                    header = header2;
                    j11 = 0;
                } else {
                    str = title2;
                    j11 = 0;
                    header = null;
                    altImageUrl = null;
                    title = null;
                    titleColor = null;
                    url = null;
                    z10 = false;
                }
                if ((j10 & 23) != j11 || button3XVH == null) {
                    context = null;
                } else {
                    context = button3XVH.getContext();
                }
                if ((j10 & 16384) != j11) {
                    z14 = !TextUtils.isEmpty(title);
                } else {
                    z14 = false;
                }
                j12 = j10 & 17;
                if (j12 != j11) {
                    if (!z13) {
                        titleColor = SFConstants.SF_WHITE_COLOR_CONSTANT;
                    }
                    str2 = titleColor;
                } else {
                    str2 = null;
                }
                if ((j10 & j17) != j11 && header != null) {
                    url = header.getUrl();
                }
                if ((j10 & 21) != j11) {
                    if (z11) {
                        str5 = url;
                    } else {
                        str5 = "";
                    }
                }
                str3 = str5;
                if (j12 != j11) {
                    if (!z12) {
                        z14 = false;
                    }
                    if (j12 != j11) {
                        if (z14) {
                            j13 = 64;
                        } else {
                            j13 = 32;
                        }
                        j10 |= j13;
                    }
                    i11 = z14 ? 0 : 8;
                }
                if ((j10 & 25) != j11) {
                    CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accClParent, view, str);
                    cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                    this.viewName.setVisibility(i10);
                    CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
                }
                if ((j10 & 17) != j11) {
                    this.ctaImage.setVisibility(i11);
                    str4 = title;
                    cozkde5.XbU7b.osx7Pl0E(this.ctaLabel, str4);
                    this.ctaLabel.setVisibility(i11);
                    CommonAccessibilityBindings.setTitleContentDescription(this.ctaLabel, str4);
                    CommonTextBindings.settextColor(this.ctaLabel, str2);
                    this.overlay.setVisibility(i11);
                    W7Cnq5.eLbhX59K(this.overlay, this.mCallback112, z10);
                    if (VI3TfJlk.getBuildSdkInt() >= 4) {
                        this.overlay.setContentDescription(str4);
                    }
                }
                if ((j10 & 23) != j11) {
                    ClickableRVChildViewHolder.setImageUrl(this.ctaImage, altImageUrl, 0, false, true, 0, context, false, customAction, false);
                }
                if ((j10 & 21) != j11) {
                    CommonColorBindings.setDarkForegroundWithUrlAction(this.overlay, str3, customAction);
                }
                if ((j10 & 20) != j11) {
                    CommonTextBindings.setHeaderTextTheme(this.viewName, customAction);
                }
            }
            title2 = null;
            i10 = 0;
            if ((j10 & 23) != 0) {
                if (view != null) {
                    header2 = view.getHeader();
                } else {
                    header2 = null;
                }
                j14 = j10 & 17;
                if (j14 != 0) {
                    if (header2 != null) {
                        title = header2.getTitle();
                        imageUrl = header2.getImageUrl();
                        titleColor = header2.getTitleColor();
                        url = header2.getUrl();
                    } else {
                        title = null;
                        imageUrl = null;
                        titleColor = null;
                        url = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(imageUrl);
                    zIsEmpty2 = TextUtils.isEmpty(titleColor);
                    z12 = !zIsEmpty;
                    z13 = !zIsEmpty2;
                    z10 = !TextUtils.isEmpty(url);
                    if (j14 != 0) {
                        if (zIsEmpty) {
                            j10 |= 16384;
                        } else {
                            j10 |= 8192;
                        }
                    }
                    if ((j10 & 17) != 0) {
                        if (zIsEmpty2) {
                            j16 = 1024;
                        } else {
                            j16 = 512;
                        }
                        j10 |= j16;
                    }
                } else {
                    title = null;
                    titleColor = null;
                    url = null;
                    z10 = false;
                    z12 = false;
                    z13 = false;
                }
                j15 = j10 & 21;
                if (j15 != 0) {
                    if (header2 != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (j15 != 0) {
                        if (z11) {
                            j10 |= 4096;
                        } else {
                            j10 |= 2048;
                        }
                    }
                } else {
                    z11 = false;
                }
                if (header2 != null) {
                    altImageUrl = header2.getAltImageUrl();
                    j17 = 4096;
                } else {
                    j17 = 4096;
                    altImageUrl = null;
                }
                str = title2;
                header = header2;
                j11 = 0;
            } else {
                str = title2;
                j11 = 0;
                header = null;
                altImageUrl = null;
                title = null;
                titleColor = null;
                url = null;
                z10 = false;
            }
            if ((j10 & 23) != j11) {
                context = null;
            } else {
                context = null;
            }
            if ((j10 & 16384) != j11) {
                z14 = !TextUtils.isEmpty(title);
            } else {
                z14 = false;
            }
            j12 = j10 & 17;
            if (j12 != j11) {
                if (!z13) {
                    titleColor = SFConstants.SF_WHITE_COLOR_CONSTANT;
                }
                str2 = titleColor;
            } else {
                str2 = null;
            }
            if ((j10 & j17) != j11) {
                url = header.getUrl();
            }
            if ((j10 & 21) != j11) {
                if (z11) {
                    str5 = url;
                } else {
                    str5 = "";
                }
            }
            str3 = str5;
            if (j12 != j11) {
                if (!z12) {
                    z14 = false;
                }
                if (j12 != j11) {
                    if (z14) {
                        j13 = 64;
                    } else {
                        j13 = 32;
                    }
                    j10 |= j13;
                }
                if (z14) {
                }
            }
            if ((j10 & 25) != j11) {
                CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accClParent, view, str);
                cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
                this.viewName.setVisibility(i10);
                CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
            }
            if ((j10 & 17) != j11) {
                this.ctaImage.setVisibility(i11);
                str4 = title;
                cozkde5.XbU7b.osx7Pl0E(this.ctaLabel, str4);
                this.ctaLabel.setVisibility(i11);
                CommonAccessibilityBindings.setTitleContentDescription(this.ctaLabel, str4);
                CommonTextBindings.settextColor(this.ctaLabel, str2);
                this.overlay.setVisibility(i11);
                W7Cnq5.eLbhX59K(this.overlay, this.mCallback112, z10);
                if (VI3TfJlk.getBuildSdkInt() >= 4) {
                    this.overlay.setContentDescription(str4);
                }
            }
            if ((j10 & 23) != j11) {
                ClickableRVChildViewHolder.setImageUrl(this.ctaImage, altImageUrl, 0, false, true, 0, context, false, customAction, false);
            }
            if ((j10 & 21) != j11) {
                CommonColorBindings.setDarkForegroundWithUrlAction(this.overlay, str3, customAction);
            }
            if ((j10 & 20) != j11) {
                CommonTextBindings.setHeaderTextTheme(this.viewName, customAction);
            }
        }
        j11 = 0;
        str = null;
        header = null;
        altImageUrl = null;
        title = null;
        titleColor = null;
        url = null;
        i10 = 0;
        z10 = false;
        z11 = z10;
        z12 = z11;
        z13 = z12;
        if ((j10 & 23) != j11) {
            context = null;
        } else {
            context = null;
        }
        if ((j10 & 16384) != j11) {
            z14 = !TextUtils.isEmpty(title);
        } else {
            z14 = false;
        }
        j12 = j10 & 17;
        if (j12 != j11) {
            if (!z13) {
                titleColor = SFConstants.SF_WHITE_COLOR_CONSTANT;
            }
            str2 = titleColor;
        } else {
            str2 = null;
        }
        if ((j10 & j17) != j11) {
            url = header.getUrl();
        }
        if ((j10 & 21) != j11) {
            if (z11) {
                str5 = url;
            } else {
                str5 = "";
            }
        }
        str3 = str5;
        if (j12 != j11) {
            if (!z12) {
                z14 = false;
            }
            if (j12 != j11) {
                if (z14) {
                    j13 = 64;
                } else {
                    j13 = 32;
                }
                j10 |= j13;
            }
            if (z14) {
            }
        }
        if ((j10 & 25) != j11) {
            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.accClParent, view, str);
            cozkde5.XbU7b.osx7Pl0E(this.viewName, str);
            this.viewName.setVisibility(i10);
            CommonAccessibilityBindings.setTitleContentDescription(this.viewName, str);
        }
        if ((j10 & 17) != j11) {
            this.ctaImage.setVisibility(i11);
            str4 = title;
            cozkde5.XbU7b.osx7Pl0E(this.ctaLabel, str4);
            this.ctaLabel.setVisibility(i11);
            CommonAccessibilityBindings.setTitleContentDescription(this.ctaLabel, str4);
            CommonTextBindings.settextColor(this.ctaLabel, str2);
            this.overlay.setVisibility(i11);
            W7Cnq5.eLbhX59K(this.overlay, this.mCallback112, z10);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.overlay.setContentDescription(str4);
            }
        }
        if ((j10 & 23) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.ctaImage, altImageUrl, 0, false, true, 0, context, false, customAction, false);
        }
        if ((j10 & 21) != j11) {
            CommonColorBindings.setDarkForegroundWithUrlAction(this.overlay, str3, customAction);
        }
        if ((j10 & 20) != j11) {
            CommonTextBindings.setHeaderTextTheme(this.viewName, customAction);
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

    @Override // net.one97.storefront.databinding.LayoutButton3xBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutButton3xBinding
    public void setHandlerVH(Button3XVH button3XVH) {
        this.mHandlerVH = button3XVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handlerVH);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.handlerVH == i10) {
            setHandlerVH((Button3XVH) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.LayoutButton3xBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LayoutButton3xBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (RecyclerView) objArr[12], (SFBaseImageView) objArr[1], (SFRobotoTextView) objArr[2], (Guideline) objArr[8], (Guideline) objArr[6], (Guideline) objArr[5], (Guideline) objArr[7], (SFBaseImageView) objArr[9], (View) objArr[3], (ShimmerFrameLayout) objArr[13], (LinearLayout) objArr[14], (View) objArr[10], (SFRobotoTextView) objArr[4], (View) objArr[11]);
        this.mDirtyFlags = -1L;
        this.accClParent.setTag(null);
        this.ctaImage.setTag(null);
        this.ctaLabel.setTag(null);
        this.overlay.setTag(null);
        this.viewName.setTag(null);
        setRootTag(view);
        this.mCallback112 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
