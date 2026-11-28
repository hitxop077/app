package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFReferralContactWidgetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfReferralContactWidgetBindingImpl extends SfReferralContactWidgetBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback92;
    private final View.OnClickListener mCallback93;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.Icon0, 9);
        sparseIntArray.put(R.id.Icon1, 10);
        sparseIntArray.put(R.id.Icon2, 11);
        sparseIntArray.put(R.id.divider_top, 12);
        sparseIntArray.put(R.id.acc_rvThinBanner, 13);
        sparseIntArray.put(R.id.accessButton_lottie, 14);
        sparseIntArray.put(R.id.divider_bottom, 15);
    }

    public SfReferralContactWidgetBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            net.one97.storefront.modal.sfcommon.View view2 = this.mView;
            SFReferralContactWidgetVH sFReferralContactWidgetVH = this.mHandle;
            if (sFReferralContactWidgetVH != null) {
                sFReferralContactWidgetVH.fireCta(view2);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        net.one97.storefront.modal.sfcommon.View view3 = this.mView;
        SFReferralContactWidgetVH sFReferralContactWidgetVH2 = this.mHandle;
        if (sFReferralContactWidgetVH2 != null) {
            sFReferralContactWidgetVH2.fireCta(view3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x010c  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        SFTextColor sFTextColor;
        SFTextColor sFTextColorCreateSfTextColorXML;
        String imageUrl;
        String str;
        SFTextColor sFTextColorCreateSfTextColorXML2;
        SFTextColor sFTextColorCreateSfTextColorXML3;
        String str2;
        String str3;
        String str4;
        int i10;
        int i11;
        boolean zIsEmpty;
        boolean z10;
        String str5;
        String subtitle;
        String title;
        String tabName;
        int i12;
        long j11;
        boolean zIsEmpty2;
        long j12;
        MetaLayout metaLayout;
        Header header;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        CustomAction customAction = this.mCustomAction;
        long j13 = 13;
        long j14 = 12;
        long j15 = 9;
        int i13 = 0;
        String str6 = null;
        if ((j10 & 13) != 0) {
            long j16 = j10 & 9;
            if (j16 != 0) {
                if (view != null) {
                    metaLayout = view.getmMetaLayout();
                    header = view.getHeader();
                } else {
                    metaLayout = null;
                    header = null;
                }
                str5 = metaLayout != null ? metaLayout.getmBgImage() : null;
                if (header != null) {
                    title = header.getTitle();
                    subtitle = header.getSubtitle();
                } else {
                    subtitle = null;
                    title = null;
                }
                zIsEmpty = TextUtils.isEmpty(title);
                if (j16 != 0) {
                    j10 |= zIsEmpty ? 160L : 80L;
                }
                i10 = zIsEmpty ? 8 : 0;
            } else {
                str5 = null;
                subtitle = null;
                title = null;
                i10 = 0;
                zIsEmpty = false;
            }
            Properties properties = view != null ? view.getProperties() : null;
            if ((j10 & 9) != 0) {
                tabName = properties != null ? properties.getTabName() : null;
                boolean zIsEmpty3 = TextUtils.isEmpty(tabName);
                if ((j10 & 2057) != 0) {
                    j10 |= zIsEmpty3 ? 512L : 256L;
                }
                if (zIsEmpty3) {
                    i12 = 8;
                }
                if (properties != null) {
                    imageUrl = properties.getImageUrl();
                } else {
                    imageUrl = null;
                }
                j11 = j10 & 9;
                if (j11 != 0) {
                    zIsEmpty2 = TextUtils.isEmpty(imageUrl);
                    z10 = !zIsEmpty2;
                    if (j11 != 0) {
                        if (zIsEmpty2) {
                            j12 = 1024;
                        } else {
                            j12 = 2048;
                        }
                        j10 |= j12;
                    }
                } else {
                    z10 = false;
                }
                if ((j10 & 12) != 0) {
                    SFPalette.TEXT text = SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR;
                    SFRobotoTextView sFRobotoTextView = this.ctaLabel;
                    int i14 = R.color.white;
                    sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(text, VI3TfJlk.getColorFromResource(sFRobotoTextView, i14), null, customAction);
                    SFTextColor sFTextColorCreateSfTextColorXML4 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.viewName, i14), null, customAction);
                    sFTextColorCreateSfTextColorXML3 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.subtitle, i14), null, customAction);
                    sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, VI3TfJlk.getColorFromResource(this.accessButton, i14), null, customAction);
                    sFTextColor = sFTextColorCreateSfTextColorXML4;
                } else {
                    sFTextColor = null;
                    sFTextColorCreateSfTextColorXML = null;
                    sFTextColorCreateSfTextColorXML2 = null;
                    sFTextColorCreateSfTextColorXML3 = null;
                }
                str4 = str5;
                str = subtitle;
                str2 = title;
                str3 = tabName;
                i11 = i12;
            } else {
                tabName = null;
            }
            i12 = 0;
            if (properties != null) {
                imageUrl = properties.getImageUrl();
            } else {
                imageUrl = null;
            }
            j11 = j10 & 9;
            if (j11 != 0) {
                zIsEmpty2 = TextUtils.isEmpty(imageUrl);
                z10 = !zIsEmpty2;
                if (j11 != 0) {
                    if (zIsEmpty2) {
                        j12 = 2048;
                    } else {
                        j12 = 1024;
                    }
                    j10 |= j12;
                }
            } else {
                z10 = false;
            }
            if ((j10 & 12) != 0) {
                SFPalette.TEXT text2 = SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR;
                SFRobotoTextView sFRobotoTextView2 = this.ctaLabel;
                int i15 = R.color.white;
                sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(text2, VI3TfJlk.getColorFromResource(sFRobotoTextView2, i15), null, customAction);
                SFTextColor sFTextColorCreateSfTextColorXML5 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.viewName, i15), null, customAction);
                sFTextColorCreateSfTextColorXML3 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.VIEW_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.subtitle, i15), null, customAction);
                sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, VI3TfJlk.getColorFromResource(this.accessButton, i15), null, customAction);
                sFTextColor = sFTextColorCreateSfTextColorXML5;
            } else {
                sFTextColor = null;
                sFTextColorCreateSfTextColorXML = null;
                sFTextColorCreateSfTextColorXML2 = null;
                sFTextColorCreateSfTextColorXML3 = null;
            }
            str4 = str5;
            str = subtitle;
            str2 = title;
            str3 = tabName;
            i11 = i12;
        } else {
            j13 = 13;
            j14 = 12;
            j15 = 9;
            sFTextColor = null;
            sFTextColorCreateSfTextColorXML = null;
            imageUrl = null;
            str = null;
            sFTextColorCreateSfTextColorXML2 = null;
            sFTextColorCreateSfTextColorXML3 = null;
            str2 = null;
            str3 = null;
            str4 = null;
            i10 = 0;
            i11 = 0;
            zIsEmpty = false;
            z10 = false;
        }
        long j17 = j10 & j15;
        if (j17 != 0) {
            str6 = zIsEmpty ? "" : str2;
            i13 = z10 ? i11 : 8;
        }
        if (j17 != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.accLlParent.setContentDescription(str6);
                this.ctaView.setContentDescription(str3);
            }
            this.ctaImage.setVisibility(i13);
            cozkde5.XbU7b.osx7Pl0E(this.ctaLabel, str3);
            this.ctaLabel.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.subtitle, str);
            ClickableRVChildViewHolder.setImageUrl(this.viewBg, str4, 0, false, true, 0, null, false, null, false);
            cozkde5.XbU7b.osx7Pl0E(this.viewName, str2);
            this.viewName.setVisibility(i10);
        }
        if ((j10 & 8) != 0) {
            this.accessButton.setOnClickListener(this.mCallback93);
            this.ctaView.setOnClickListener(this.mCallback92);
        }
        if ((j10 & j14) != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.accessButton, sFTextColorCreateSfTextColorXML2);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.ctaLabel, sFTextColorCreateSfTextColorXML);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.subtitle, sFTextColorCreateSfTextColorXML3);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.viewName, sFTextColor);
        }
        if ((j10 & j13) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.ctaImage, imageUrl, 0, false, false, 0, null, false, customAction, true);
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

    @Override // net.one97.storefront.databinding.SfReferralContactWidgetBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfReferralContactWidgetBinding
    public void setHandle(SFReferralContactWidgetVH sFReferralContactWidgetVH) {
        this.mHandle = sFReferralContactWidgetVH;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handle);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.handle == i10) {
            setHandle((SFReferralContactWidgetVH) obj);
            return true;
        }
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.SfReferralContactWidgetBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private SfReferralContactWidgetBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[9], (View) objArr[10], (View) objArr[11], (ConstraintLayout) objArr[0], (RecyclerView) objArr[13], (TextView) objArr[8], (LottieAnimationView) objArr[14], (ConstraintLayout) objArr[5], (SFBaseImageView) objArr[7], (SFRobotoTextView) objArr[6], (View) objArr[4], (View) objArr[15], (View) objArr[12], (SFRobotoTextView) objArr[3], (SFBaseImageView) objArr[1], (SFRobotoTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.accLlParent.setTag(null);
        this.accessButton.setTag(null);
        this.clIcons.setTag(null);
        this.ctaImage.setTag(null);
        this.ctaLabel.setTag(null);
        this.ctaView.setTag(null);
        this.subtitle.setTag(null);
        this.viewBg.setTag(null);
        this.viewName.setTag(null);
        setRootTag(view);
        this.mCallback92 = new OnClickListener(this, 1);
        this.mCallback93 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
