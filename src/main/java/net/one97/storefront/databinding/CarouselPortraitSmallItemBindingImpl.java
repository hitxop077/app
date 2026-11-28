package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CarouselPortraitSmallItemBindingImpl extends CarouselPortraitSmallItemBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback123;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public CarouselPortraitSmallItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 4, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.mTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (sFItemRVViewHolder != null) {
            sFItemRVViewHolder.handleDeepLink(item, num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        long j11;
        int i10;
        String str3;
        String str4;
        SFTextColor sFTextColorCreateSfTextColorXML;
        CustomAction customAction;
        SFTextColor sFTextColorCreateSfTextColorXML2;
        String str5;
        int i11;
        long j12;
        String str6;
        boolean zIsEmpty;
        long j13;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        int i12 = 0;
        if ((31 & j10) != 0) {
            String str7 = ((j10 & 21) == 0 || item == null) ? null : item.getmImageUrl();
            long j14 = j10 & 25;
            if (j14 != 0) {
                str5 = item != null ? item.getmTitle() : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(str5);
                if (j14 != 0) {
                    j10 |= !zIsEmpty2 ? 64L : 32L;
                }
                if (zIsEmpty2) {
                    i11 = 8;
                }
                j12 = j10 & 17;
                if (j12 != 0) {
                    if (item != null) {
                        str6 = item.getmName();
                    } else {
                        str6 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str6);
                    if (j12 != 0) {
                        if (zIsEmpty) {
                            j13 = 128;
                        } else {
                            j13 = 256;
                        }
                        j10 |= j13;
                    }
                    String str8 = str5;
                    str2 = str7;
                    i10 = zIsEmpty ? 8 : 0;
                    i12 = i11;
                    str = str8;
                    str3 = str6;
                    j11 = 17;
                } else {
                    String str9 = str5;
                    str2 = str7;
                    i10 = 0;
                    i12 = i11;
                    str = str9;
                    j11 = 17;
                    str3 = null;
                }
            } else {
                str5 = null;
            }
            i11 = 0;
            j12 = j10 & 17;
            if (j12 != 0) {
                if (item != null) {
                    str6 = item.getmName();
                } else {
                    str6 = null;
                }
                zIsEmpty = TextUtils.isEmpty(str6);
                if (j12 != 0) {
                    if (zIsEmpty) {
                        j13 = 256;
                    } else {
                        j13 = 128;
                    }
                    j10 |= j13;
                }
                String str10 = str5;
                str2 = str7;
                i10 = zIsEmpty ? 8 : 0;
                i12 = i11;
                str = str10;
                str3 = str6;
                j11 = 17;
            } else {
                String str11 = str5;
                str2 = str7;
                i10 = 0;
                i12 = i11;
                str = str11;
                j11 = 17;
                str3 = null;
            }
        } else {
            str = null;
            str2 = null;
            j11 = 17;
            i10 = 0;
            str3 = null;
        }
        long j15 = j10 & 19;
        if (j15 != 0) {
            str4 = SFConstants.IMAGE + (VI3TfJlk.safeUnbox(num) + 1);
        } else {
            str4 = null;
        }
        long j16 = j10 & 21;
        if (j16 != 0) {
            customAction = sFItemRVViewHolder != null ? sFItemRVViewHolder.getmCustomAction() : null;
            if ((j10 & 20) != 0) {
                SFPalette.TEXT text = SFPalette.TEXT.ITEM_SUBTITLE_COLOR;
                TextView textView = this.itemSubtitle;
                int i13 = R.color.home_text_color;
                sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(text, VI3TfJlk.getColorFromResource(textView, i13), null, customAction);
                sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.itemTitle, i13), null, customAction);
            } else {
                sFTextColorCreateSfTextColorXML = null;
                sFTextColorCreateSfTextColorXML2 = null;
            }
        } else {
            sFTextColorCreateSfTextColorXML = null;
            customAction = null;
            sFTextColorCreateSfTextColorXML2 = null;
        }
        if ((j10 & 25) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.itemSubtitle, str);
            this.itemSubtitle.setVisibility(i12);
        }
        if ((j10 & 20) != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.itemSubtitle, sFTextColorCreateSfTextColorXML2);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.itemTitle, sFTextColorCreateSfTextColorXML);
        }
        if ((j10 & j11) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.itemTitle, str3);
            this.itemTitle.setVisibility(i10);
        }
        if ((j10 & 16) != 0) {
            RoundedImageViewUtility.setRoundedImageCornerRadius(this.ivImage, 10);
            this.mboundView0.setOnClickListener(this.mCallback123);
        }
        if (j16 != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.ivImage, str2, 0, false, false, 0, null, false, customAction, true);
        }
        if (j15 != 0) {
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.ivImage, item, str4, null);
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
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.CarouselPortraitSmallItemBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.CarouselPortraitSmallItemBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.CarouselPortraitSmallItemBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((SFItemRVViewHolder) obj);
        return true;
    }

    private CarouselPortraitSmallItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (TextView) objArr[3], (TextView) objArr[2], (RoundedImageViewUtility) objArr[1]);
        this.mDirtyFlags = -1L;
        this.itemSubtitle.setTag(null);
        this.itemTitle.setTag(null);
        this.ivImage.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        this.mCallback123 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
