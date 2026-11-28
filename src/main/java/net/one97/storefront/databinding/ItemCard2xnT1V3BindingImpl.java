package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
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
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SmartCard2XNV3VH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ItemCard2xnT1V3BindingImpl extends ItemCard2xnT1V3Binding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback118;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ivDot, 6);
    }

    public ItemCard2xnT1V3BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 7, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.itemSubtitle) {
            synchronized (this) {
                this.mDirtyFlags |= 16;
            }
            return true;
        }
        if (i10 != BR.mTitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SmartCard2XNV3VH smartCard2XNV3VH = this.mHandler;
        Item item = this.mItem;
        Integer num = this.mPosition;
        if (smartCard2XNV3VH != null) {
            smartCard2XNV3VH.handleDeepLink(item, num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0170  */
    /* JADX WARN: Code duplicated, block: B:103:0x0174  */
    /* JADX WARN: Code duplicated, block: B:104:0x0177  */
    /* JADX WARN: Code duplicated, block: B:106:0x017c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0189  */
    /* JADX WARN: Code duplicated, block: B:112:0x01af  */
    /* JADX WARN: Code duplicated, block: B:115:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:127:0x0200  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00de  */
    /* JADX WARN: Code duplicated, block: B:85:0x0137  */
    /* JADX WARN: Code duplicated, block: B:86:0x0149  */
    /* JADX WARN: Code duplicated, block: B:89:0x0153  */
    /* JADX WARN: Code duplicated, block: B:90:0x0158  */
    /* JADX WARN: Code duplicated, block: B:93:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0162  */
    /* JADX WARN: Code duplicated, block: B:97:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0168  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        long j13;
        int i10;
        String str;
        int i11;
        String itemSubtitle;
        int i12;
        int i13;
        String str2;
        boolean z10;
        int i14;
        View.OnClickListener clickListener;
        Context context;
        SFTextColor sFTextColorCreateSfTextColorXML;
        boolean zIsEmpty;
        long j14;
        long j15;
        int i15;
        long j16;
        boolean z11;
        int i16;
        long j17;
        int finalPos;
        long j18;
        String str3;
        long j19;
        Item.LayoutData layoutData;
        String str4;
        boolean zIsEmpty2;
        long j20;
        boolean zIsEmpty3;
        long j21;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SmartCard2XNV3VH smartCard2XNV3VH = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        if ((119 & j10) != 0) {
            long j22 = j10 & 81;
            if (j22 != 0) {
                itemSubtitle = item != null ? item.getItemSubtitle() : null;
                boolean zIsEmpty4 = TextUtils.isEmpty(itemSubtitle);
                if (j22 != 0) {
                    j10 |= zIsEmpty4 ? 20480L : 10240L;
                }
                i10 = zIsEmpty4 ? 2 : 1;
                i12 = zIsEmpty4 ? 8 : 0;
                j18 = j10 & 97;
                if (j18 != 0) {
                    if (item != null) {
                        str3 = item.getmTitle();
                    } else {
                        str3 = null;
                    }
                    zIsEmpty3 = TextUtils.isEmpty(str3);
                    if (j18 != 0) {
                        if (zIsEmpty3) {
                            j21 = 262144;
                        } else {
                            j21 = 131072;
                        }
                        j10 |= j21;
                    }
                    if (zIsEmpty3) {
                        i13 = 4;
                    } else {
                        i13 = 0;
                    }
                } else {
                    i13 = 0;
                    str3 = null;
                }
                j19 = j10 & 65;
                if (j19 != 0) {
                    if (item != null) {
                        str4 = item.getmTitle();
                        j11 = 128;
                        layoutData = item.mLayout;
                    } else {
                        j11 = 128;
                        layoutData = null;
                        str4 = null;
                    }
                    zIsEmpty2 = TextUtils.isEmpty(str4);
                    if (layoutData == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (j19 != 0) {
                        if (zIsEmpty2) {
                            j20 = 65536;
                        } else {
                            j20 = 32768;
                        }
                        j10 |= j20;
                    }
                    if ((j10 & 65) != 0) {
                        if (z10) {
                            j10 |= 256;
                        } else {
                            j10 |= j11;
                        }
                    }
                    if (layoutData != null) {
                        str = layoutData.mLabel;
                    } else {
                        str = null;
                    }
                    i11 = zIsEmpty2 ? 2 : 1;
                    j12 = 97;
                } else {
                    j11 = 128;
                    j12 = 97;
                    str = null;
                    i11 = 0;
                    z10 = false;
                }
                str2 = str3;
                j13 = 81;
            } else {
                i10 = 0;
                itemSubtitle = null;
            }
            j18 = j10 & 97;
            if (j18 != 0) {
                if (item != null) {
                    str3 = item.getmTitle();
                } else {
                    str3 = null;
                }
                zIsEmpty3 = TextUtils.isEmpty(str3);
                if (j18 != 0) {
                    if (zIsEmpty3) {
                        j21 = 262144;
                    } else {
                        j21 = 131072;
                    }
                    j10 |= j21;
                }
                if (zIsEmpty3) {
                    i13 = 4;
                } else {
                    i13 = 0;
                }
            } else {
                i13 = 0;
                str3 = null;
            }
            j19 = j10 & 65;
            if (j19 != 0) {
                if (item != null) {
                    str4 = item.getmTitle();
                    j11 = 128;
                    layoutData = item.mLayout;
                } else {
                    j11 = 128;
                    layoutData = null;
                    str4 = null;
                }
                zIsEmpty2 = TextUtils.isEmpty(str4);
                if (layoutData == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (j19 != 0) {
                    if (zIsEmpty2) {
                        j20 = 65536;
                    } else {
                        j20 = 32768;
                    }
                    j10 |= j20;
                }
                if ((j10 & 65) != 0) {
                    if (z10) {
                        j10 |= 256;
                    } else {
                        j10 |= j11;
                    }
                }
                if (layoutData != null) {
                    str = layoutData.mLabel;
                } else {
                    str = null;
                }
                i11 = zIsEmpty2 ? 2 : 1;
                j12 = 97;
            } else {
                j11 = 128;
                j12 = 97;
                str = null;
                i11 = 0;
                z10 = false;
            }
            str2 = str3;
            j13 = 81;
        } else {
            j11 = 128;
            j12 = 97;
            j13 = 81;
            i10 = 0;
            str = null;
            i11 = 0;
            itemSubtitle = null;
            i12 = 0;
            i13 = 0;
            str2 = null;
            z10 = false;
        }
        if ((j10 & 71) != 0) {
            int iSafeUnbox = VI3TfJlk.safeUnbox(num);
            if (smartCard2XNV3VH != null) {
                finalPos = smartCard2XNV3VH.getFinalPos(item, iSafeUnbox);
                clickListener = smartCard2XNV3VH.getClickListener(item, iSafeUnbox);
            } else {
                clickListener = null;
                finalPos = 0;
            }
            if ((j10 & 69) == 0 || smartCard2XNV3VH == null) {
                i14 = finalPos;
            } else {
                context = smartCard2XNV3VH.getContext();
                i14 = finalPos;
            }
            if ((j10 & 72) != 0) {
                sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, VI3TfJlk.getColorFromResource(this.tvLabel, R.color.sf_white), null, customAction);
            } else {
                sFTextColorCreateSfTextColorXML = null;
            }
            if ((j10 & j11) != 0) {
                zIsEmpty = TextUtils.isEmpty(str);
            } else {
                zIsEmpty = false;
            }
            j14 = j10 & 65;
            if (j14 != 0) {
                z11 = z10 ? true : zIsEmpty;
                if (j14 != 0) {
                    if (z11) {
                        j17 = 1024;
                    } else {
                        j17 = 512;
                    }
                    j15 = j10 | j17;
                } else {
                    j15 = j10;
                }
                if (z11) {
                    i16 = 8;
                } else {
                    i16 = 0;
                }
                i15 = i16;
            } else {
                j15 = j10;
                i15 = 0;
            }
            j16 = j15;
            if ((j15 & 64) != 0) {
                this.accLlChild.setOnClickListener(this.mCallback118);
                ClickableRVChildViewHolder.setImageUrl(this.groupImageView, null, 20, false, false, 0, null, false, null, false);
            }
            if ((j16 & 71) != 0) {
                CommonAccessibilityBindings.setVerticalListContentDesc(this.accLlChild, item, i14);
                this.groupImageView.setOnClickListener(clickListener);
            }
            if ((j16 & 69) != 0) {
                ClickableRVChildViewHolder.setImagePostMeasure(this.ivImg, item, 0, false, context);
            }
            if ((j16 & 65) != 0) {
                this.tvLabel.setVisibility(i15);
                cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str);
                this.tvSubTitle.setMaxLines(i11);
            }
            if ((j16 & 72) != 0) {
                SFPaletteUtility.setSfTextColorOnDataBinding(this.tvLabel, sFTextColorCreateSfTextColorXML);
            }
            if ((j16 & j13) != 0) {
                cozkde5.XbU7b.osx7Pl0E(this.tvSubTitle, itemSubtitle);
                this.tvSubTitle.setVisibility(i12);
                this.tvTitle.setMaxLines(i10);
            }
            if ((j16 & j12) != 0) {
                cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str2);
                this.tvTitle.setVisibility(i13);
            }
        }
        i14 = 0;
        clickListener = null;
        context = null;
        if ((j10 & 72) != 0) {
            sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, VI3TfJlk.getColorFromResource(this.tvLabel, R.color.sf_white), null, customAction);
        } else {
            sFTextColorCreateSfTextColorXML = null;
        }
        if ((j10 & j11) != 0) {
            zIsEmpty = TextUtils.isEmpty(str);
        } else {
            zIsEmpty = false;
        }
        j14 = j10 & 65;
        if (j14 != 0) {
            if (z10) {
            }
            if (j14 != 0) {
                if (z11) {
                    j17 = 1024;
                } else {
                    j17 = 512;
                }
                j15 = j10 | j17;
            } else {
                j15 = j10;
            }
            if (z11) {
                i16 = 8;
            } else {
                i16 = 0;
            }
            i15 = i16;
        } else {
            j15 = j10;
            i15 = 0;
        }
        j16 = j15;
        if ((j15 & 64) != 0) {
            this.accLlChild.setOnClickListener(this.mCallback118);
            ClickableRVChildViewHolder.setImageUrl(this.groupImageView, null, 20, false, false, 0, null, false, null, false);
        }
        if ((j16 & 71) != 0) {
            CommonAccessibilityBindings.setVerticalListContentDesc(this.accLlChild, item, i14);
            this.groupImageView.setOnClickListener(clickListener);
        }
        if ((j16 & 69) != 0) {
            ClickableRVChildViewHolder.setImagePostMeasure(this.ivImg, item, 0, false, context);
        }
        if ((j16 & 65) != 0) {
            this.tvLabel.setVisibility(i15);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str);
            this.tvSubTitle.setMaxLines(i11);
        }
        if ((j16 & 72) != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvLabel, sFTextColorCreateSfTextColorXML);
        }
        if ((j16 & j13) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvSubTitle, itemSubtitle);
            this.tvSubTitle.setVisibility(i12);
            this.tvTitle.setMaxLines(i10);
        }
        if ((j16 & j12) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.tvTitle, str2);
            this.tvTitle.setVisibility(i13);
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
            this.mDirtyFlags = 64L;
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

    @Override // net.one97.storefront.databinding.ItemCard2xnT1V3Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCard2xnT1V3Binding
    public void setHandler(SmartCard2XNV3VH smartCard2XNV3VH) {
        this.mHandler = smartCard2XNV3VH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCard2xnT1V3Binding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemCard2xnT1V3Binding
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
        if (BR.handler == i10) {
            setHandler((SmartCard2XNV3VH) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private ItemCard2xnT1V3BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[6], (AppCompatImageView) objArr[3], (TextView) objArr[1], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.accLlChild.setTag(null);
        this.groupImageView.setTag(null);
        this.ivImg.setTag(null);
        this.tvLabel.setTag(null);
        this.tvSubTitle.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        this.mCallback118 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
