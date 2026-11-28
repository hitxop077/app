package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SmartStatus4xnItemsVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemSmartStatus4xnBindingImpl extends ItemSmartStatus4xnBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback1;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.left_progress, 5);
        sparseIntArray.put(R.id.right_progress, 6);
        sparseIntArray.put(R.id.guideline, 7);
        sparseIntArray.put(R.id.left_guideline_progress, 8);
        sparseIntArray.put(R.id.right_guideline_progress, 9);
    }

    public ItemSmartStatus4xnBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 10, sIncludes, sViewsWithIds));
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

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        SmartStatus4xnItemsVH smartStatus4xnItemsVH = this.mHandler;
        Item item = this.mItem;
        if (smartStatus4xnItemsVH != null) {
            smartStatus4xnItemsVH.handleItemClick(item, Boolean.FALSE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0175  */
    /* JADX WARN: Code duplicated, block: B:104:0x017a  */
    /* JADX WARN: Code duplicated, block: B:106:0x017f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0182 A[PHI: r2 r9
  0x0182: PHI (r2v8 long) = (r2v7 long), (r2v10 long) binds: [B:94:0x0163, B:105:0x017d] A[DONT_GENERATE, DONT_INLINE]
  0x0182: PHI (r9v5 java.lang.String) = (r9v3 java.lang.String), (r9v7 java.lang.String) binds: [B:94:0x0163, B:105:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x0193  */
    /* JADX WARN: Code duplicated, block: B:113:0x0195  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:125:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:129:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:140:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:156:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:158:0x0200  */
    /* JADX WARN: Code duplicated, block: B:160:0x0204  */
    /* JADX WARN: Code duplicated, block: B:163:0x0235  */
    /* JADX WARN: Code duplicated, block: B:165:0x023c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0268  */
    /* JADX WARN: Code duplicated, block: B:170:0x0274  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0133  */
    /* JADX WARN: Code duplicated, block: B:84:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0142  */
    /* JADX WARN: Code duplicated, block: B:86:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:91:0x0157  */
    /* JADX WARN: Code duplicated, block: B:92:0x015a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0167  */
    /* JADX WARN: Code duplicated, block: B:98:0x016b  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        Object obj;
        String str;
        SFJsonObject customProperties;
        String str2;
        Item.LayoutData layoutData;
        Object obj2;
        String str3;
        boolean z10;
        boolean z11;
        boolean zIsEmpty;
        boolean zSafeUnbox;
        int i10;
        String str4;
        String string;
        String str5;
        int i11;
        boolean z12;
        long j12;
        long j13;
        int i12;
        String str6;
        String str7;
        String str8;
        long j14;
        boolean zIsEmpty2;
        long j15;
        boolean zIsEmpty3;
        String string2;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            j11 = 0;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Boolean bool = this.mIsCompleted;
        long j16 = 9;
        long j17 = j10 & 9;
        String str9 = null;
        if (j17 != 0) {
            if (item != null) {
                customProperties = item.getCustomProperties();
                str2 = item.getmName();
                layoutData = item.mLayout;
            } else {
                customProperties = null;
                str2 = null;
                layoutData = null;
            }
            if (customProperties != null) {
                obj2 = customProperties.get("tag_bg_color");
                obj = customProperties.get("tag_text_color");
                string2 = customProperties.getString("done_img");
            } else {
                obj = null;
                string2 = null;
                obj2 = null;
            }
            z11 = str2 == null;
            if (j17 != 0) {
                j10 |= z11 ? 32768L : 16384L;
            }
            str = layoutData != null ? layoutData.mLabel : null;
            String string3 = obj2 != null ? obj2.toString() : null;
            String string4 = obj != null ? obj.toString() : null;
            boolean zIsEmpty4 = TextUtils.isEmpty(string3);
            zIsEmpty = TextUtils.isEmpty(string4);
            if ((j10 & 9) != j11) {
                j10 |= zIsEmpty4 ? 524288L : 262144L;
            }
            if ((j10 & 9) != j11) {
                j10 |= zIsEmpty ? 128L : 64L;
            }
            str3 = string2;
            z10 = zIsEmpty4;
        } else {
            j11 = 0;
            obj = null;
            str = null;
            customProperties = null;
            str2 = null;
            layoutData = null;
            obj2 = null;
            str3 = null;
            z10 = false;
            z11 = false;
            zIsEmpty = false;
        }
        long j18 = j10 & 11;
        if (j18 != j11) {
            zSafeUnbox = VI3TfJlk.safeUnbox(bool);
            if (j18 != j11) {
                j10 |= zSafeUnbox ? 2228256L : 1114128L;
            }
            if ((j10 & 10) != j11) {
                j10 |= zSafeUnbox ? 512L : 256L;
            }
            if ((j10 & 10) != j11) {
                j16 = 9;
                i10 = zSafeUnbox ? 0 : 8;
            }
            if ((j10 & 3342352) != j11) {
                if ((j10 & 65536) != j11 || item == null) {
                    str4 = null;
                } else {
                    str4 = item.getmAltImageUrl();
                }
                if ((j10 & 2228224) != j11) {
                    if (item != null) {
                        customProperties = item.getCustomProperties();
                    }
                    if (customProperties != null) {
                        string = customProperties.getString("completed_image_url");
                    } else {
                        string = null;
                    }
                    zIsEmpty3 = TextUtils.isEmpty(string);
                    z12 = !zIsEmpty3;
                    if ((j10 & 131072) != j11) {
                        if (zIsEmpty3) {
                            j10 |= 1024;
                        } else {
                            j10 |= 2048;
                        }
                    }
                    if ((j10 & 2097152) != j11) {
                        if (zIsEmpty3) {
                            j10 |= 4194304;
                        } else {
                            j10 |= 8388608;
                        }
                    }
                } else {
                    string = null;
                    z12 = false;
                }
                j14 = j10 & 16;
                if (j14 == j11) {
                    i11 = 0;
                } else {
                    if (item != null) {
                        layoutData = item.mLayout;
                    }
                    if (layoutData != null) {
                        str = layoutData.mLabel;
                    }
                    zIsEmpty2 = TextUtils.isEmpty(str);
                    if (j14 != j11) {
                        if (zIsEmpty2) {
                            j15 = 8192;
                        } else {
                            j15 = 4096;
                        }
                        j10 |= j15;
                    }
                    if (zIsEmpty2) {
                        i11 = 8;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j10 & 1048576) != j11 || item == null) {
                    str5 = null;
                } else {
                    str5 = item.getmImageUrl();
                }
            } else {
                str4 = null;
                string = null;
                str5 = null;
                i11 = 0;
                z12 = false;
            }
            j12 = j10 & j16;
            if (j12 != j11) {
                if (zIsEmpty) {
                    obj = SFConstants.SF_DARK_COLOR_CONSTANT;
                }
                if (z11) {
                    str2 = " ";
                }
                if (z10) {
                    obj2 = "#ffc81d";
                }
            } else {
                obj = null;
                str2 = null;
                obj2 = null;
            }
            j13 = j10 & 11;
            if (j13 != j11) {
                i12 = zSafeUnbox ? 8 : i11;
            } else {
                i12 = 0;
            }
            if ((j10 & 1024) != j11 && item != null) {
                str4 = item.getmAltImageUrl();
            }
            if ((j10 & 4194304) != j11 && item != null) {
                str5 = item.getmImageUrl();
            }
            if ((j10 & 131072) != j11) {
                str6 = null;
            } else if (z12) {
                str6 = string;
            } else {
                str6 = str4;
            }
            if ((j10 & 2097152) != j11) {
                string = null;
            } else if (!z12) {
                string = str5;
            }
            if (j13 != j11) {
                if (zSafeUnbox) {
                    str8 = str6;
                } else {
                    str8 = str4;
                }
                if (!zSafeUnbox) {
                    string = str5;
                }
                str7 = str8;
                str9 = string;
            } else {
                str7 = null;
            }
            if (j13 != j11) {
                ClickableRVChildViewHolder.setImageUrl(this.activeItemImage, str7, 0, false, false, 0, null, false, null, false);
                ClickableRVChildViewHolder.setImageUrl(this.inactiveItemImage, str9, 0, false, false, 0, null, false, null, false);
                this.itemStepRemaining.setVisibility(i12);
            }
            if ((j10 & 10) != j11) {
                this.itemStepCompleted.setVisibility(i10);
            }
            if (j12 != j11) {
                ClickableRVChildViewHolder.setImageUrl(this.itemStepCompleted, str3, 0, false, false, 0, null, false, null, false);
                cozkde5.XbU7b.osx7Pl0E(this.itemStepRemaining, str);
                CommonTextBindings.setTextBgAndColor(this.itemStepRemaining, (String) obj2, (String) obj);
                if (VI3TfJlk.getBuildSdkInt() >= 4) {
                    this.ssItemContainer.setContentDescription(str2);
                }
            }
            if ((j10 & 8) != j11) {
                this.ssItemContainer.setOnClickListener(this.mCallback1);
            }
        }
        zSafeUnbox = false;
        i10 = 0;
        if ((j10 & 3342352) != j11) {
            if ((j10 & 65536) != j11) {
                str4 = null;
            } else {
                str4 = null;
            }
            if ((j10 & 2228224) != j11) {
                if (item != null) {
                    customProperties = item.getCustomProperties();
                }
                if (customProperties != null) {
                    string = customProperties.getString("completed_image_url");
                } else {
                    string = null;
                }
                zIsEmpty3 = TextUtils.isEmpty(string);
                z12 = !zIsEmpty3;
                if ((j10 & 131072) != j11) {
                    if (zIsEmpty3) {
                        j10 |= 2048;
                    } else {
                        j10 |= 1024;
                    }
                }
                if ((j10 & 2097152) != j11) {
                    if (zIsEmpty3) {
                        j10 |= 8388608;
                    } else {
                        j10 |= 4194304;
                    }
                }
            } else {
                string = null;
                z12 = false;
            }
            j14 = j10 & 16;
            if (j14 == j11) {
                i11 = 0;
            } else {
                if (item != null) {
                    layoutData = item.mLayout;
                }
                if (layoutData != null) {
                    str = layoutData.mLabel;
                }
                zIsEmpty2 = TextUtils.isEmpty(str);
                if (j14 != j11) {
                    if (zIsEmpty2) {
                        j15 = 8192;
                    } else {
                        j15 = 4096;
                    }
                    j10 |= j15;
                }
                if (zIsEmpty2) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
            }
            if ((j10 & 1048576) != j11) {
                str5 = null;
            } else {
                str5 = null;
            }
        } else {
            str4 = null;
            string = null;
            str5 = null;
            i11 = 0;
            z12 = false;
        }
        j12 = j10 & j16;
        if (j12 != j11) {
            if (zIsEmpty) {
                obj = SFConstants.SF_DARK_COLOR_CONSTANT;
            }
            if (z11) {
                str2 = " ";
            }
            if (z10) {
                obj2 = "#ffc81d";
            }
        } else {
            obj = null;
            str2 = null;
            obj2 = null;
        }
        j13 = j10 & 11;
        if (j13 != j11) {
            i12 = zSafeUnbox ? 8 : i11;
        } else {
            i12 = 0;
        }
        if ((j10 & 1024) != j11) {
            str4 = item.getmAltImageUrl();
        }
        if ((j10 & 4194304) != j11) {
            str5 = item.getmImageUrl();
        }
        if ((j10 & 131072) != j11) {
            str6 = null;
        } else if (z12) {
            str6 = string;
        } else {
            str6 = str4;
        }
        if ((j10 & 2097152) != j11) {
            string = null;
        } else if (!z12) {
            string = str5;
        }
        if (j13 != j11) {
            if (zSafeUnbox) {
                str8 = str6;
            } else {
                str8 = str4;
            }
            if (!zSafeUnbox) {
                string = str5;
            }
            str7 = str8;
            str9 = string;
        } else {
            str7 = null;
        }
        if (j13 != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.activeItemImage, str7, 0, false, false, 0, null, false, null, false);
            ClickableRVChildViewHolder.setImageUrl(this.inactiveItemImage, str9, 0, false, false, 0, null, false, null, false);
            this.itemStepRemaining.setVisibility(i12);
        }
        if ((j10 & 10) != j11) {
            this.itemStepCompleted.setVisibility(i10);
        }
        if (j12 != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.itemStepCompleted, str3, 0, false, false, 0, null, false, null, false);
            cozkde5.XbU7b.osx7Pl0E(this.itemStepRemaining, str);
            CommonTextBindings.setTextBgAndColor(this.itemStepRemaining, (String) obj2, (String) obj);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.ssItemContainer.setContentDescription(str2);
            }
        }
        if ((j10 & 8) != j11) {
            this.ssItemContainer.setOnClickListener(this.mCallback1);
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
        return onChangeItem((Item) obj, i11);
    }

    @Override // net.one97.storefront.databinding.ItemSmartStatus4xnBinding
    public void setHandler(SmartStatus4xnItemsVH smartStatus4xnItemsVH) {
        this.mHandler = smartStatus4xnItemsVH;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartStatus4xnBinding
    public void setIsCompleted(Boolean bool) {
        this.mIsCompleted = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.isCompleted);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemSmartStatus4xnBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.item == i10) {
            setItem((Item) obj);
            return true;
        }
        if (BR.isCompleted == i10) {
            setIsCompleted((Boolean) obj);
            return true;
        }
        if (BR.handler != i10) {
            return false;
        }
        setHandler((SmartStatus4xnItemsVH) obj);
        return true;
    }

    private ItemSmartStatus4xnBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (SFBaseImageView) objArr[2], (Guideline) objArr[7], (SFBaseImageView) objArr[1], (SFBaseImageView) objArr[3], (TextView) objArr[4], (Guideline) objArr[8], (View) objArr[5], (Guideline) objArr[9], (View) objArr[6], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.activeItemImage.setTag(null);
        this.inactiveItemImage.setTag(null);
        this.itemStepCompleted.setTag(null);
        this.itemStepRemaining.setTag(null);
        this.ssItemContainer.setTag(null);
        setRootTag(view);
        this.mCallback1 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
