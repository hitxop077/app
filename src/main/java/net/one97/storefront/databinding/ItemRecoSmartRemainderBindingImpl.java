package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRecoSmartRemainderBindingImpl extends ItemRecoSmartRemainderBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.barrier, 8);
        sparseIntArray.put(R.id.gl_right, 9);
    }

    public ItemRecoSmartRemainderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.mTitle) {
            synchronized (this) {
                this.mDirtyFlags |= 16;
            }
            return true;
        }
        if (i10 == BR.itemSubtitle) {
            synchronized (this) {
                this.mDirtyFlags |= 32;
            }
            return true;
        }
        if (i10 != BR.longSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0248 A[PHI: r2
  0x0248: PHI (r2v4 long) = (r2v3 long), (r2v17 long) binds: [B:147:0x022e, B:156:0x0243] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:73:0x0116  */
    /* JADX WARN: Code duplicated, block: B:75:0x011b  */
    /* JADX WARN: Code duplicated, block: B:76:0x011e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    /* JADX WARN: Code duplicated, block: B:81:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0131  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136  */
    /* JADX WARN: Code duplicated, block: B:86:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0140  */
    /* JADX WARN: Code duplicated, block: B:90:0x0162  */
    /* JADX WARN: Code duplicated, block: B:91:0x0168  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String label;
        String nameIntial;
        String imageBgColor;
        String str;
        String str2;
        String longSubtitle;
        long j11;
        long j12;
        long j13;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean zIsEmpty;
        boolean z11;
        boolean z12;
        String str3;
        String str4;
        String verticalName;
        Context context;
        int i13;
        boolean zIsEmpty2;
        int i14;
        String str5;
        int i15;
        String subTitleColor;
        String textColor;
        int i16;
        int i17;
        long j14;
        String itemSubtitle;
        String str6;
        long j15;
        String str7;
        boolean zIsEmpty3;
        long j16;
        long j17;
        boolean zIsEmpty4;
        boolean zIsEmpty5;
        long j18;
        long j19;
        Item.LayoutData layout;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        if ((251 & j10) != 0) {
            if ((j10 & 137) == 0 || item == null) {
                nameIntial = null;
                imageBgColor = null;
            } else {
                nameIntial = item.getNameIntial();
                imageBgColor = item.getImageBgColor();
            }
            long j20 = j10 & 129;
            if (j20 != 0) {
                if (item != null) {
                    layout = item.getLayout();
                    subTitleColor = item.getSubTitleColor();
                    cta = item.getCta();
                } else {
                    layout = null;
                    subTitleColor = null;
                    cta = null;
                }
                boolean chevronDisabled = layout != null ? layout.getChevronDisabled() : false;
                if (j20 != 0) {
                    j10 |= chevronDisabled ? 536870912L : 268435456L;
                }
                if (cta != null) {
                    label = cta.getLabel();
                    textColor = cta.getTextColor();
                } else {
                    label = null;
                    textColor = null;
                }
                i17 = 4;
                i16 = chevronDisabled ? 4 : 0;
                boolean zIsEmpty6 = TextUtils.isEmpty(label);
                if ((j10 & 129) != 0) {
                    j10 |= zIsEmpty6 ? 8388608L : 4194304L;
                }
                if (!zIsEmpty6) {
                }
                j14 = j10 & 225;
                if (j14 != 0) {
                    if (item != null) {
                        itemSubtitle = item.getItemSubtitle();
                        longSubtitle = item.getLongSubtitle();
                    } else {
                        itemSubtitle = null;
                        longSubtitle = null;
                    }
                    zIsEmpty4 = TextUtils.isEmpty(itemSubtitle);
                    zIsEmpty5 = TextUtils.isEmpty(longSubtitle);
                    z11 = !zIsEmpty4;
                    z12 = !zIsEmpty5;
                    if (j14 != 0) {
                        if (zIsEmpty4) {
                            j19 = 65536;
                        } else {
                            j19 = 131072;
                        }
                        j10 |= j19;
                    }
                    if ((j10 & 225) != 0) {
                        if (zIsEmpty5) {
                            j18 = 1048576;
                        } else {
                            j18 = 2097152;
                        }
                        j10 |= j18;
                    }
                } else {
                    itemSubtitle = null;
                    longSubtitle = null;
                    z11 = false;
                    z12 = false;
                }
                if ((j10 & 139) != 0) {
                    if (item != null) {
                        str6 = item.getmImageUrl();
                    } else {
                        str6 = null;
                    }
                    j16 = j10 & 129;
                    if (j16 != 0) {
                        zIsEmpty = TextUtils.isEmpty(str6);
                        if (j16 != 0) {
                            if (zIsEmpty) {
                                j17 = 34816;
                            } else {
                                j17 = 17408;
                            }
                            j10 |= j17;
                        }
                        if (zIsEmpty) {
                            i12 = 8;
                        } else {
                            i12 = 0;
                        }
                    }
                    j15 = j10 & 145;
                    if (j15 != 0) {
                        if (item != null) {
                            str7 = item.getmName();
                        } else {
                            str7 = null;
                        }
                        zIsEmpty3 = TextUtils.isEmpty(str7);
                        if (j15 != 0) {
                            if (zIsEmpty3) {
                                j10 |= 33554432;
                            } else {
                                j10 |= 16777216;
                            }
                        }
                        z10 = zIsEmpty3;
                        j13 = 145;
                    } else {
                        j13 = 145;
                        z10 = false;
                    }
                    i10 = i16;
                    str3 = textColor;
                    str = itemSubtitle;
                    int i18 = i17;
                    str2 = subTitleColor;
                    j11 = 33554432;
                    i11 = i18;
                    str4 = str6;
                    j12 = 137;
                } else {
                    str6 = null;
                }
                i12 = 0;
                zIsEmpty = false;
                j15 = j10 & 145;
                if (j15 != 0) {
                    if (item != null) {
                        str7 = item.getmName();
                    } else {
                        str7 = null;
                    }
                    zIsEmpty3 = TextUtils.isEmpty(str7);
                    if (j15 != 0) {
                        if (zIsEmpty3) {
                            j10 |= 33554432;
                        } else {
                            j10 |= 16777216;
                        }
                    }
                    z10 = zIsEmpty3;
                    j13 = 145;
                } else {
                    j13 = 145;
                    z10 = false;
                }
                i10 = i16;
                str3 = textColor;
                str = itemSubtitle;
                int i19 = i17;
                str2 = subTitleColor;
                j11 = 33554432;
                i11 = i19;
                str4 = str6;
                j12 = 137;
            } else {
                label = null;
                subTitleColor = null;
                textColor = null;
                i16 = 0;
            }
            i17 = 0;
            j14 = j10 & 225;
            if (j14 != 0) {
                if (item != null) {
                    itemSubtitle = item.getItemSubtitle();
                    longSubtitle = item.getLongSubtitle();
                } else {
                    itemSubtitle = null;
                    longSubtitle = null;
                }
                zIsEmpty4 = TextUtils.isEmpty(itemSubtitle);
                zIsEmpty5 = TextUtils.isEmpty(longSubtitle);
                z11 = !zIsEmpty4;
                z12 = !zIsEmpty5;
                if (j14 != 0) {
                    if (zIsEmpty4) {
                        j19 = 131072;
                    } else {
                        j19 = 65536;
                    }
                    j10 |= j19;
                }
                if ((j10 & 225) != 0) {
                    if (zIsEmpty5) {
                        j18 = 2097152;
                    } else {
                        j18 = 1048576;
                    }
                    j10 |= j18;
                }
            } else {
                itemSubtitle = null;
                longSubtitle = null;
                z11 = false;
                z12 = false;
            }
            if ((j10 & 139) != 0) {
                if (item != null) {
                    str6 = item.getmImageUrl();
                } else {
                    str6 = null;
                }
                j16 = j10 & 129;
                if (j16 != 0) {
                    zIsEmpty = TextUtils.isEmpty(str6);
                    if (j16 != 0) {
                        if (zIsEmpty) {
                            j17 = 34816;
                        } else {
                            j17 = 17408;
                        }
                        j10 |= j17;
                    }
                    if (zIsEmpty) {
                        i12 = 8;
                    } else {
                        i12 = 0;
                    }
                }
                j15 = j10 & 145;
                if (j15 != 0) {
                    if (item != null) {
                        str7 = item.getmName();
                    } else {
                        str7 = null;
                    }
                    zIsEmpty3 = TextUtils.isEmpty(str7);
                    if (j15 != 0) {
                        if (zIsEmpty3) {
                            j10 |= 33554432;
                        } else {
                            j10 |= 16777216;
                        }
                    }
                    z10 = zIsEmpty3;
                    j13 = 145;
                } else {
                    j13 = 145;
                    z10 = false;
                }
                i10 = i16;
                str3 = textColor;
                str = itemSubtitle;
                int i110 = i17;
                str2 = subTitleColor;
                j11 = 33554432;
                i11 = i110;
                str4 = str6;
                j12 = 137;
            } else {
                str6 = null;
            }
            i12 = 0;
            zIsEmpty = false;
            j15 = j10 & 145;
            if (j15 != 0) {
                if (item != null) {
                    str7 = item.getmName();
                } else {
                    str7 = null;
                }
                zIsEmpty3 = TextUtils.isEmpty(str7);
                if (j15 != 0) {
                    if (zIsEmpty3) {
                        j10 |= 33554432;
                    } else {
                        j10 |= 16777216;
                    }
                }
                z10 = zIsEmpty3;
                j13 = 145;
            } else {
                j13 = 145;
                z10 = false;
            }
            i10 = i16;
            str3 = textColor;
            str = itemSubtitle;
            int i111 = i17;
            str2 = subTitleColor;
            j11 = 33554432;
            i11 = i111;
            str4 = str6;
            j12 = 137;
        } else {
            label = null;
            nameIntial = null;
            imageBgColor = null;
            str = null;
            str2 = null;
            longSubtitle = null;
            j11 = 33554432;
            j12 = 137;
            j13 = 145;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
            zIsEmpty = false;
            z11 = false;
            z12 = false;
            str3 = null;
            str4 = null;
        }
        if ((j10 & 139) != 0) {
            verticalName = view != null ? view.getVerticalName() : null;
            context = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getContext() : null;
        } else {
            verticalName = null;
            context = null;
        }
        long j21 = j10 & 225;
        if (j21 != 0) {
            boolean z13 = z11 ? true : z12;
            if (z12) {
                z11 = true;
            }
            if (j21 != 0) {
                j10 |= z13 ? 134217728L : 67108864L;
            }
            if ((j10 & 225) != 0) {
                j10 |= z11 ? 8192L : 4096L;
            }
            i13 = z13 ? 0 : 8;
        } else {
            i13 = 0;
            z11 = false;
        }
        boolean z14 = (j10 & 2048) != 0 ? !TextUtils.isEmpty(imageBgColor) : false;
        if ((j10 & j11) != 0) {
            zIsEmpty2 = TextUtils.isEmpty(item != null ? item.getmTitle() : null);
        } else {
            zIsEmpty2 = false;
        }
        long j22 = j10 & 129;
        if (j22 != 0) {
            if (!zIsEmpty) {
                z14 = false;
            }
            if (j22 != 0) {
                j10 = z14 ? j10 | 512 : j10 | 256;
            }
        } else {
            z14 = false;
        }
        long j23 = j10 & j13;
        if (j23 == 0) {
            i14 = 0;
        } else {
            if (!z10) {
                zIsEmpty2 = false;
            }
            if (j23 != 0) {
                j10 |= zIsEmpty2 ? 524288L : 262144L;
            }
            if (zIsEmpty2) {
                i14 = 8;
            } else {
                i14 = 0;
            }
        }
        if ((j10 & 225) != 0) {
            if (z11) {
                str = longSubtitle;
            }
            str5 = str;
        } else {
            str5 = null;
        }
        boolean z15 = (j10 & 512) != 0 ? !TextUtils.isEmpty(nameIntial) : false;
        long j24 = j10 & 129;
        if (j24 != 0) {
            if (!z14) {
                z15 = false;
            }
            if (j24 != 0) {
                j10 |= z15 ? 2147483648L : 1073741824L;
            }
            i15 = z15 ? 0 : 8;
        } else {
            i15 = 0;
        }
        if ((j10 & j12) != 0) {
            RecoWidgetViewBindings.setItemBG(this.clRecco, item, context, null);
            RecoWidgetViewBindings.setUserInital(this.tvUserInital, nameIntial, context, imageBgColor);
        }
        if ((j10 & 129) != 0) {
            RecoWidgetViewBindings.setDrawableTintColor(this.ivCtaArrow, str3);
            this.ivCtaArrow.setVisibility(i10);
            this.ivRecco.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.tvCta, label);
            this.tvCta.setVisibility(i11);
            AppCompatTextView appCompatTextView = this.tvCta;
            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView, str3, VI3TfJlk.getColorFromResource(appCompatTextView, R.color.color_00B8F5), 0, false, null, false);
            SFRobotoTextView sFRobotoTextView = this.tvReccoSubtitle;
            RecoWidgetViewBindings.setSubtitleColor(sFRobotoTextView, str2, VI3TfJlk.getColorFromResource(sFRobotoTextView, R.color.color_text_101010), 0, false, null, false);
            this.tvUserInital.setVisibility(i15);
        }
        if ((j10 & 139) != 0) {
            RecoWidgetViewBindings.setCircularImage(this.ivRecco, str4, context, verticalName, 0, null);
        }
        if ((j10 & j13) != 0) {
            this.tvReccoName.setVisibility(i14);
        }
        if ((j10 & 225) != 0) {
            this.tvReccoSubtitle.setVisibility(i13);
            this.tvReccoSubtitle.setText(str5);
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
            this.mDirtyFlags = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return onChangeItem((Item) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((ClickableRVChildViewHolder) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemRecoSmartRemainderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (Barrier) objArr[8], (ConstraintLayout) objArr[1], (Guideline) objArr[9], (SFBaseImageView) objArr[7], (SFBaseImageView) objArr[2], (AppCompatTextView) objArr[6], (SFRobotoTextView) objArr[4], (SFRobotoTextView) objArr[5], (AppCompatTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.clRecco.setTag(null);
        this.ivCtaArrow.setTag(null);
        this.ivRecco.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        this.tvCta.setTag(null);
        this.tvReccoName.setTag(null);
        this.tvReccoSubtitle.setTag(null);
        this.tvUserInital.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
