package net.one97.storefront.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import java.util.List;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.SFBindingAdaptersKt;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.SFSmartIconHeader;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSmartIconHeaderBindingImpl extends ItemSmartIconHeaderBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback10;
    private final View.OnClickListener mCallback11;
    private final View.OnClickListener mCallback9;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline_33, 16);
        sparseIntArray.put(R.id.guideline_66, 17);
    }

    public ItemSmartIconHeaderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 18, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeItemItemsGetInt0(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeItemItemsGetInt1(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeItemItemsGetInt2(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeItemItemsSizeInt0ItemItemsGetInt0JavaLangObjectNull(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeItemItemsSizeInt1ItemItemsGetInt1JavaLangObjectNull(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeItemItemsSizeInt2ItemItemsGetInt2JavaLangObjectNull(Item item, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        List<Item> items;
        List<Item> items2;
        List<Item> items3;
        if (i10 == 1) {
            SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
            Item item = this.mItem;
            Integer num = this.mPosition;
            if (sFItemRVViewHolder == null || item == null || (items = item.getItems()) == null) {
                return;
            }
            sFItemRVViewHolder.handleDeepLink(items.get(0), num.intValue() * 3);
            return;
        }
        if (i10 == 2) {
            SFItemRVViewHolder sFItemRVViewHolder2 = this.mHandler;
            Item item2 = this.mItem;
            Integer num2 = this.mPosition;
            if (sFItemRVViewHolder2 == null || item2 == null || (items2 = item2.getItems()) == null) {
                return;
            }
            sFItemRVViewHolder2.handleDeepLink(items2.get(1), (num2.intValue() * 3) + 1);
            return;
        }
        if (i10 != 3) {
            return;
        }
        SFItemRVViewHolder sFItemRVViewHolder3 = this.mHandler;
        Item item3 = this.mItem;
        Integer num3 = this.mPosition;
        if (sFItemRVViewHolder3 == null || item3 == null || (items3 = item3.getItems()) == null) {
            return;
        }
        sFItemRVViewHolder3.handleDeepLink(items3.get(2), (num3.intValue() * 3) + 2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0169  */
    /* JADX WARN: Code duplicated, block: B:105:0x016b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0177  */
    /* JADX WARN: Code duplicated, block: B:110:0x017a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0189  */
    /* JADX WARN: Code duplicated, block: B:116:0x0191  */
    /* JADX WARN: Code duplicated, block: B:119:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x019f  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:92:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x014c  */
    /* JADX WARN: Code duplicated, block: B:94:0x014e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0157  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        long j12;
        long j13;
        List<Item> items;
        int i12;
        int i13;
        int i14;
        int i15;
        Context context;
        CustomAction customAction;
        Item item;
        String description;
        String str;
        Item item2;
        String description2;
        String str2;
        Item item3;
        String str3;
        String description3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i16;
        int i17;
        int i18;
        int i19;
        long j14;
        long j15;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item4 = this.mItem;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        String str8 = null;
        if ((895 & j10) != 0) {
            items = item4 != null ? item4.getItems() : null;
            long j16 = j10 & 513;
            int size = items != null ? items.size() : 0;
            j11 = 577;
            if ((j10 & 793) != 0) {
                z11 = size > 1;
                if (j16 != 0) {
                    j10 |= z11 ? 34359746560L : 17179873280L;
                }
                if ((j10 & 537) != 0) {
                    j10 |= z11 ? 8388608L : 4194304L;
                }
                if ((j10 & 785) != 0) {
                    j10 = z11 ? j10 | 33554432 : j10 | 16777216;
                }
                if ((j10 & 529) != 0) {
                    j10 = z11 ? j10 | 536870912 : j10 | 268435456;
                }
                if ((j10 & 513) != 0) {
                    i10 = z11 ? 0 : 4;
                    i13 = z11 ? 0 : 8;
                } else {
                    i10 = 0;
                    i13 = 0;
                }
            } else {
                i10 = 0;
                z11 = false;
                i13 = 0;
            }
            if ((j10 & 775) != 0) {
                z12 = size > 2;
                if ((j10 & 513) != 0) {
                    j10 |= z12 ? 2147614720L : 1073807360L;
                }
                if ((j10 & 519) != 0) {
                    j10 |= z12 ? 2097152L : 1048576L;
                }
                if ((j10 & 515) != 0) {
                    j10 = z12 ? j10 | 8589934592L : j10 | 4294967296L;
                }
                if ((j10 & 771) != 0) {
                    j10 = z12 ? j10 | 549755813888L : j10 | 274877906944L;
                }
                if ((j10 & 513) != 0) {
                    i17 = z12 ? 0 : 4;
                    i18 = z12 ? 0 : 8;
                } else {
                    i17 = 0;
                }
                if ((j10 & 865) != 0) {
                    if (size > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((j10 & 513) != 0) {
                        if (z10) {
                            j15 = 526336;
                        } else {
                            j15 = 263168;
                        }
                        j10 |= j15;
                    }
                    if ((j10 & 833) != 0) {
                        if (z10) {
                            j10 |= 32768;
                        } else {
                            j10 |= 16384;
                        }
                    }
                    if ((j10 & 577) != 0) {
                        if (z10) {
                            j10 |= 134217728;
                        } else {
                            j10 |= 67108864;
                        }
                    }
                    if ((j10 & 609) != 0) {
                        if (z10) {
                            j14 = 137438953472L;
                        } else {
                            j14 = 68719476736L;
                        }
                        j10 |= j14;
                    }
                    if ((j10 & 513) != 0) {
                        if (z10) {
                            i19 = 0;
                        } else {
                            i19 = 4;
                        }
                        i11 = i19;
                        i12 = z10 ? 0 : 8;
                        i13 = i13;
                        j12 = 32768;
                    } else {
                        j12 = 32768;
                        i12 = 0;
                    }
                    i14 = i17;
                    i15 = i18;
                    j13 = 549755813888L;
                } else {
                    j12 = 32768;
                    z10 = false;
                    i12 = 0;
                }
                i11 = i12;
                i14 = i17;
                i15 = i18;
                j13 = 549755813888L;
            } else {
                z12 = false;
                i17 = 0;
            }
            i18 = i17;
            if ((j10 & 865) != 0) {
                if (size > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((j10 & 513) != 0) {
                    if (z10) {
                        j15 = 526336;
                    } else {
                        j15 = 263168;
                    }
                    j10 |= j15;
                }
                if ((j10 & 833) != 0) {
                    if (z10) {
                        j10 |= 32768;
                    } else {
                        j10 |= 16384;
                    }
                }
                if ((j10 & 577) != 0) {
                    if (z10) {
                        j10 |= 134217728;
                    } else {
                        j10 |= 67108864;
                    }
                }
                if ((j10 & 609) != 0) {
                    if (z10) {
                        j14 = 137438953472L;
                    } else {
                        j14 = 68719476736L;
                    }
                    j10 |= j14;
                }
                if ((j10 & 513) != 0) {
                    if (z10) {
                        i19 = 0;
                    } else {
                        i19 = 4;
                    }
                    i11 = i19;
                    i12 = z10 ? 0 : 8;
                    i13 = i13;
                    j12 = 32768;
                } else {
                    j12 = 32768;
                    i12 = 0;
                }
                i14 = i17;
                i15 = i18;
                j13 = 549755813888L;
            } else {
                j12 = 32768;
                z10 = false;
                i12 = 0;
            }
            i11 = i12;
            i14 = i17;
            i15 = i18;
            j13 = 549755813888L;
        } else {
            j11 = 577;
            i10 = 0;
            z10 = false;
            z11 = false;
            z12 = false;
            i11 = 0;
            j12 = 32768;
            j13 = 549755813888L;
            items = null;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        if ((j10 & 851) != 0) {
            Context context2 = ((j10 & 833) == 0 || sFItemRVViewHolder == null) ? null : sFItemRVViewHolder.getContext();
            customAction = sFItemRVViewHolder != null ? sFItemRVViewHolder.getmCustomAction() : null;
            context = context2;
        } else {
            context = null;
            customAction = null;
        }
        if ((j10 & 558347845632L) != 0) {
            item = items != null ? items.get(2) : null;
            updateRegistration(1, item);
            description = ((j10 & 8589934592L) == 0 || item == null) ? null : item.getDescription();
            str = ((j10 & j13) == 0 || item == null) ? null : item.getmImageUrl();
        } else {
            item = null;
            description = null;
            str = null;
        }
        if ((j10 & 578813952) != 0) {
            item2 = items != null ? items.get(1) : null;
            updateRegistration(4, item2);
            description2 = ((j10 & 536870912) == 0 || item2 == null) ? null : item2.getDescription();
            str2 = ((j10 & 33554432) == 0 || item2 == null) ? null : item2.getmImageUrl();
        } else {
            item2 = null;
            description2 = null;
            str2 = null;
        }
        if ((j10 & 137573203968L) != 0) {
            item3 = items != null ? items.get(0) : null;
            updateRegistration(6, item3);
            str3 = ((j10 & j12) == 0 || item3 == null) ? null : item3.getmImageUrl();
            description3 = ((j10 & 134217728) == 0 || item3 == null) ? null : item3.getDescription();
        } else {
            item3 = null;
            str3 = null;
            description3 = null;
        }
        long j17 = j10 & 833;
        if (j17 != 0) {
            if (!z10) {
                str3 = "";
            }
            str4 = str3;
        } else {
            str4 = null;
        }
        long j18 = j10 & 519;
        if (j18 != 0) {
            if (!z12) {
                item = null;
            }
            updateRegistration(2, item);
        } else {
            item = null;
        }
        long j19 = j10 & 537;
        if (j19 != 0) {
            if (!z11) {
                item2 = null;
            }
            updateRegistration(3, item2);
        } else {
            item2 = null;
        }
        long j20 = j10 & 785;
        if (j20 == 0) {
            str2 = null;
        } else if (!z11) {
            str2 = "";
        }
        long j21 = j10 & j11;
        if (j21 != 0) {
            if (!z10) {
                description3 = "";
            }
            str5 = description3;
        } else {
            str5 = null;
        }
        long j22 = j10 & 529;
        if (j22 != 0) {
            if (!z11) {
                description2 = "";
            }
            str6 = description2;
        } else {
            str6 = null;
        }
        long j23 = j10 & 515;
        if (j23 != 0) {
            if (!z12) {
                description = "";
            }
            str7 = description;
        } else {
            str7 = null;
        }
        long j24 = j10 & 609;
        if (j24 != 0) {
            if (!z10) {
                item3 = null;
            }
            updateRegistration(5, item3);
        } else {
            item3 = null;
        }
        long j25 = j10 & 771;
        if (j25 != 0) {
            str8 = z12 ? str : "";
        }
        if (j17 != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.gridImage1, str4, 0, false, false, 0, context, false, customAction, false);
        }
        if (j20 != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.gridImage2, str2, 0, false, false, 0, null, false, customAction, false);
        }
        if (j25 != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.gridImage3, str8, 0, false, false, 0, null, false, customAction, false);
        }
        if ((j10 & 513) != 0) {
            this.gridText1.setVisibility(i12);
            this.gridText2.setVisibility(i13);
            this.gridText3.setVisibility(i15);
            SFSmartIconHeader.setTextnew(this.gridText3, items, 2);
            int i20 = i11;
            this.icRaises1.setVisibility(i20);
            SFSmartIconHeader.labelVisibility(this.icRaises1, items, 0);
            this.icRaises2.setVisibility(i10);
            SFSmartIconHeader.labelVisibility(this.icRaises2, items, 1);
            this.icRaises3.setVisibility(i15);
            SFSmartIconHeader.labelVisibility(this.icRaises3, items, 2);
            this.imageContainer1.setVisibility(i12);
            this.imageContainer2.setVisibility(i13);
            this.imageContainer3.setVisibility(i15);
            this.tvLabel1.setVisibility(i20);
            SFSmartIconHeader.labelVisibility(this.tvLabel1, items, 0);
            this.tvLabel2.setVisibility(i10);
            SFSmartIconHeader.labelVisibility(this.tvLabel2, items, 1);
            this.tvLabel3.setVisibility(i14);
            SFSmartIconHeader.labelVisibility(this.tvLabel3, items, 2);
        }
        if (j24 != 0) {
            SFBindingAdaptersKt.setText(this.gridText1, item3);
            SFSmartIconHeader.setlableText(this.tvLabel1, item3);
        }
        if (j19 != 0) {
            SFBindingAdaptersKt.setText(this.gridText2, item2);
            SFSmartIconHeader.setlableText(this.tvLabel2, item2);
        }
        if (j21 != 0 && VI3TfJlk.getBuildSdkInt() >= 4) {
            this.imageContainer1.setContentDescription(str5);
        }
        if ((j10 & 512) != 0) {
            this.imageContainer1.setOnClickListener(this.mCallback9);
            this.imageContainer2.setOnClickListener(this.mCallback10);
            this.imageContainer3.setOnClickListener(this.mCallback11);
        }
        if (j22 != 0) {
            i16 = 4;
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.imageContainer2.setContentDescription(str6);
            }
        } else {
            i16 = 4;
        }
        if (j23 != 0 && VI3TfJlk.getBuildSdkInt() >= i16) {
            this.imageContainer3.setContentDescription(str7);
        }
        if (j18 != 0) {
            SFSmartIconHeader.setlableText(this.tvLabel3, item);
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
            this.mDirtyFlags = 512L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        switch (i10) {
            case 0:
                return onChangeItem((Item) obj, i11);
            case 1:
                return onChangeItemItemsGetInt2((Item) obj, i11);
            case 2:
                return onChangeItemItemsSizeInt2ItemItemsGetInt2JavaLangObjectNull((Item) obj, i11);
            case 3:
                return onChangeItemItemsSizeInt1ItemItemsGetInt1JavaLangObjectNull((Item) obj, i11);
            case 4:
                return onChangeItemItemsGetInt1((Item) obj, i11);
            case 5:
                return onChangeItemItemsSizeInt0ItemItemsGetInt0JavaLangObjectNull((Item) obj, i11);
            case 6:
                return onChangeItemItemsGetInt0((Item) obj, i11);
            default:
                return false;
        }
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconHeaderBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconHeaderBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartIconHeaderBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 128;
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

    private ItemSmartIconHeaderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 7, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[4], (SFBaseImageView) objArr[9], (SFBaseImageView) objArr[14], (SFRobotoTextView) objArr[5], (SFRobotoTextView) objArr[10], (SFRobotoTextView) objArr[15], (Guideline) objArr[16], (Guideline) objArr[17], (SFBaseImageView) objArr[1], (SFBaseImageView) objArr[6], (SFBaseImageView) objArr[11], (View) objArr[3], (View) objArr[8], (View) objArr[13], (TextView) objArr[2], (TextView) objArr[7], (TextView) objArr[12]);
        this.mDirtyFlags = -1L;
        this.accClItemParent.setTag(null);
        this.gridImage1.setTag(null);
        this.gridImage2.setTag(null);
        this.gridImage3.setTag(null);
        this.gridText1.setTag(null);
        this.gridText2.setTag(null);
        this.gridText3.setTag(null);
        this.icRaises1.setTag(null);
        this.icRaises2.setTag(null);
        this.icRaises3.setTag(null);
        this.imageContainer1.setTag(null);
        this.imageContainer2.setTag(null);
        this.imageContainer3.setTag(null);
        this.tvLabel1.setTag(null);
        this.tvLabel2.setTag(null);
        this.tvLabel3.setTag(null);
        setRootTag(view);
        this.mCallback11 = new OnClickListener(this, 3);
        this.mCallback9 = new OnClickListener(this, 1);
        this.mCallback10 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
