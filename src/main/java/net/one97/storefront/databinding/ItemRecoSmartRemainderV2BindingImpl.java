package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SmartReccoItem;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemRecoSmartRemainderV2BindingImpl extends ItemRecoSmartRemainderV2Binding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.barrier, 12);
        sparseIntArray.put(R.id.rl_desc, 13);
        sparseIntArray.put(R.id.cl_cta, 14);
        sparseIntArray.put(R.id.gl_right, 15);
    }

    public ItemRecoSmartRemainderV2BindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 16, sIncludes, sViewsWithIds));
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

    /* JADX WARN: Code duplicated, block: B:100:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:102:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:136:0x024e A[PHI: r2
  0x024e: PHI (r2v2 long) = (r2v1 long), (r2v47 long) binds: [B:124:0x0231, B:133:0x0249] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:224:0x0345 A[PHI: r2
  0x0345: PHI (r2v7 long) = (r2v6 long), (r2v37 long) binds: [B:214:0x0330, B:223:0x0343] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x013d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0145  */
    /* JADX WARN: Code duplicated, block: B:74:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    /* JADX WARN: Code duplicated, block: B:79:0x015d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0160  */
    /* JADX WARN: Code duplicated, block: B:81:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    /* JADX WARN: Code duplicated, block: B:86:0x0178  */
    /* JADX WARN: Code duplicated, block: B:89:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0182  */
    /* JADX WARN: Code duplicated, block: B:91:0x0185  */
    /* JADX WARN: Code duplicated, block: B:92:0x018d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0197  */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String labelBgColor;
        String nameIntial;
        String str;
        String labelColor;
        String iconImageUrl;
        String subTitleColor;
        String str2;
        String parentImageUrl;
        String altLabel;
        String str3;
        String iconImageLabel;
        String reminderSubTitle;
        long j12;
        int i10;
        boolean z10;
        boolean zIsEmpty;
        boolean z11;
        boolean z12;
        boolean zIsEmpty2;
        int i11;
        int i12;
        int i13;
        String str4;
        String verticalName;
        Context context;
        int i14;
        int i15;
        boolean zIsEmpty3;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        String str5;
        String str6;
        int i21;
        int i22;
        String label;
        int i23;
        long j13;
        long j14;
        long j15;
        int i24;
        long j16;
        String str7;
        String str8;
        boolean zIsEmpty4;
        boolean zIsEmpty5;
        long j17;
        long j18;
        Item.LayoutData layoutData;
        Item.LayoutData layout;
        ItemCTA cta;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        SmartReccoItem smartReccoItem = this.mReccoVh;
        if ((223 & j10) != 0) {
            nameIntial = ((j10 & 133) == 0 || item == null) ? null : item.getNameIntial();
            if ((j10 & 137) != 0) {
                if (item != null) {
                    layout = item.getLayout();
                    subTitleColor = item.getSubTitleColor();
                    str2 = item.getmAltImageUrl();
                    parentImageUrl = item.getParentImageUrl();
                    cta = item.getCta();
                    j11 = 8589934592L;
                    layoutData = item.mLayout;
                } else {
                    j11 = 8589934592L;
                    layoutData = null;
                    layout = null;
                    subTitleColor = null;
                    str2 = null;
                    parentImageUrl = null;
                    cta = null;
                }
                labelColor = layout != null ? layout.getLabelColor() : null;
                iconImageUrl = cta != null ? cta.getIconImageUrl() : null;
                labelBgColor = layoutData != null ? layoutData.getLabelBgColor() : null;
                long j19 = j10 & 129;
                if (j19 != 0) {
                    boolean zIsEmpty6 = TextUtils.isEmpty(parentImageUrl);
                    if (j19 != 0) {
                        j10 |= zIsEmpty6 ? 8192L : 4096L;
                    }
                    if (cta != null) {
                        label = cta.getLabel();
                        iconImageLabel = cta.getIconImageLabel();
                        altLabel = cta.getAltLabel();
                    } else {
                        altLabel = null;
                        label = null;
                        iconImageLabel = null;
                    }
                    str = layoutData != null ? layoutData.mLabel : null;
                    i23 = zIsEmpty6 ? 8 : 0;
                    boolean zIsEmpty7 = TextUtils.isEmpty(label);
                    if ((j10 & 129) != 0) {
                        j10 |= zIsEmpty7 ? 2097152L : 1048576L;
                    }
                    i12 = zIsEmpty7 ? 8 : 0;
                    z10 = !zIsEmpty7;
                    if ((j10 & 129) != 0) {
                        j10 = !zIsEmpty7 ? j10 | 137438953472L : j10 | 68719476736L;
                    }
                } else {
                    str = null;
                    altLabel = null;
                    label = null;
                }
                j13 = j10 & 129;
                if (j13 != 0) {
                    if (item != null) {
                        reminderSubTitle = item.getReminderSubTitle();
                        str8 = item.getmAltImageUrl();
                    } else {
                        reminderSubTitle = null;
                        str8 = null;
                    }
                    zIsEmpty4 = TextUtils.isEmpty(reminderSubTitle);
                    zIsEmpty5 = TextUtils.isEmpty(str8);
                    z11 = !zIsEmpty4;
                    z12 = !zIsEmpty5;
                    if (j13 != 0) {
                        if (zIsEmpty4) {
                            j18 = 17179869184L;
                        } else {
                            j18 = 34359738368L;
                        }
                        j10 |= j18;
                    }
                    if ((j10 & 129) != 0) {
                        if (zIsEmpty5) {
                            j17 = 1024;
                        } else {
                            j17 = 2048;
                        }
                        j10 |= j17;
                    }
                    if (zIsEmpty4) {
                        i11 = 8;
                    } else {
                        i11 = 0;
                    }
                } else {
                    reminderSubTitle = null;
                    i11 = 0;
                    z11 = false;
                    z12 = false;
                }
                j14 = j10 & 193;
                if (j14 != 0) {
                    if (item != null) {
                        str7 = item.getmName();
                    } else {
                        str7 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str7);
                    if (j14 != 0) {
                        if (zIsEmpty) {
                            j10 |= j11;
                        } else {
                            j10 |= 4294967296L;
                        }
                    }
                } else {
                    zIsEmpty = false;
                }
                if ((j10 & 135) != 0) {
                    if (item != null) {
                        str3 = item.getmImageUrl();
                    } else {
                        str3 = null;
                    }
                    j15 = j10 & 129;
                    if (j15 != 0) {
                        zIsEmpty2 = TextUtils.isEmpty(str3);
                        if (j15 != 0) {
                            if (zIsEmpty2) {
                                j16 = 545259520;
                            } else {
                                j16 = 272629760;
                            }
                            j10 |= j16;
                        }
                        if (zIsEmpty2) {
                            i24 = 8;
                        } else {
                            i24 = 0;
                        }
                        i13 = i24;
                    }
                    str4 = label;
                    i10 = i23;
                    j12 = 137438953472L;
                } else {
                    str3 = null;
                }
                zIsEmpty2 = false;
                i13 = 0;
                str4 = label;
                i10 = i23;
                j12 = 137438953472L;
            } else {
                j11 = 8589934592L;
                str = null;
                labelColor = null;
                iconImageUrl = null;
                subTitleColor = null;
                str2 = null;
                parentImageUrl = null;
                altLabel = null;
                labelBgColor = null;
                label = null;
            }
            iconImageLabel = label;
            i23 = 0;
            i12 = 0;
            z10 = false;
            j13 = j10 & 129;
            if (j13 != 0) {
                if (item != null) {
                    reminderSubTitle = item.getReminderSubTitle();
                    str8 = item.getmAltImageUrl();
                } else {
                    reminderSubTitle = null;
                    str8 = null;
                }
                zIsEmpty4 = TextUtils.isEmpty(reminderSubTitle);
                zIsEmpty5 = TextUtils.isEmpty(str8);
                z11 = !zIsEmpty4;
                z12 = !zIsEmpty5;
                if (j13 != 0) {
                    if (zIsEmpty4) {
                        j18 = 34359738368L;
                    } else {
                        j18 = 17179869184L;
                    }
                    j10 |= j18;
                }
                if ((j10 & 129) != 0) {
                    if (zIsEmpty5) {
                        j17 = 2048;
                    } else {
                        j17 = 1024;
                    }
                    j10 |= j17;
                }
                if (zIsEmpty4) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
            } else {
                reminderSubTitle = null;
                i11 = 0;
                z11 = false;
                z12 = false;
            }
            j14 = j10 & 193;
            if (j14 != 0) {
                if (item != null) {
                    str7 = item.getmName();
                } else {
                    str7 = null;
                }
                zIsEmpty = TextUtils.isEmpty(str7);
                if (j14 != 0) {
                    if (zIsEmpty) {
                        j10 |= j11;
                    } else {
                        j10 |= 4294967296L;
                    }
                }
            } else {
                zIsEmpty = false;
            }
            if ((j10 & 135) != 0) {
                if (item != null) {
                    str3 = item.getmImageUrl();
                } else {
                    str3 = null;
                }
                j15 = j10 & 129;
                if (j15 != 0) {
                    zIsEmpty2 = TextUtils.isEmpty(str3);
                    if (j15 != 0) {
                        if (zIsEmpty2) {
                            j16 = 545259520;
                        } else {
                            j16 = 272629760;
                        }
                        j10 |= j16;
                    }
                    if (zIsEmpty2) {
                        i24 = 8;
                    } else {
                        i24 = 0;
                    }
                    i13 = i24;
                }
                str4 = label;
                i10 = i23;
                j12 = 137438953472L;
            } else {
                str3 = null;
            }
            zIsEmpty2 = false;
            i13 = 0;
            str4 = label;
            i10 = i23;
            j12 = 137438953472L;
        } else {
            j11 = 8589934592L;
            labelBgColor = null;
            nameIntial = null;
            str = null;
            labelColor = null;
            iconImageUrl = null;
            subTitleColor = null;
            str2 = null;
            parentImageUrl = null;
            altLabel = null;
            str3 = null;
            iconImageLabel = null;
            reminderSubTitle = null;
            j12 = 137438953472L;
            i10 = 0;
            z10 = false;
            zIsEmpty = false;
            z11 = false;
            z12 = false;
            zIsEmpty2 = false;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            str4 = null;
        }
        if ((j10 & 135) != 0) {
            verticalName = view != null ? view.getVerticalName() : null;
            context = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getContext() : null;
        } else {
            verticalName = null;
            context = null;
        }
        long j20 = j10 & 145;
        if (j20 == 0) {
            i14 = 0;
        } else {
            boolean zCheckReccoLabelVisibility = smartReccoItem != null ? smartReccoItem.checkReccoLabelVisibility(item) : false;
            if (j20 != 0) {
                j10 |= zCheckReccoLabelVisibility ? 131072L : 65536L;
            }
            if (zCheckReccoLabelVisibility) {
                i14 = 0;
            } else {
                i14 = 8;
            }
        }
        long j21 = j10 & 129;
        if (j21 != 0) {
            if (!z12) {
                z11 = false;
            }
            if (j21 != 0) {
                j10 |= z11 ? 524288L : 262144L;
            }
            i15 = z11 ? 0 : 8;
        } else {
            i15 = 0;
        }
        boolean z13 = (j10 & j12) != 0 ? !TextUtils.isEmpty(iconImageUrl) : false;
        if ((j10 & j11) != 0) {
            zIsEmpty3 = TextUtils.isEmpty(item != null ? item.getmTitle() : null);
        } else {
            zIsEmpty3 = false;
        }
        boolean z14 = (j10 & 536870912) != 0 ? !TextUtils.isEmpty(nameIntial) : false;
        long j22 = j10 & 129;
        if (j22 != 0) {
            if (!zIsEmpty2) {
                z14 = false;
            }
            if (!z10) {
                z13 = false;
            }
            if (j22 != 0) {
                j10 |= z14 ? 134217728L : 67108864L;
            }
            if ((j10 & 129) != 0) {
                j10 |= z13 ? 2181038080L : 1090519040L;
            }
            i16 = z14 ? 0 : 8;
            i17 = z13 ? 0 : 8;
        } else {
            z13 = false;
            i16 = 0;
            i17 = 0;
        }
        long j23 = j10 & 193;
        if (j23 != 0) {
            if (!zIsEmpty) {
                zIsEmpty3 = false;
            }
            if (j23 != 0) {
                j10 |= zIsEmpty3 ? 32768L : 16384L;
            }
            i18 = zIsEmpty3 ? 8 : 0;
        } else {
            i18 = 0;
        }
        boolean z15 = (j10 & 33554432) != 0 ? !TextUtils.isEmpty(altLabel) : false;
        long j24 = j10 & 129;
        if (j24 != 0) {
            if (!z13) {
                z15 = false;
            }
            if (j24 != 0) {
                j10 |= z15 ? 512L : 256L;
            }
            i19 = z15 ? 0 : 8;
        }
        if ((j10 & 133) != 0) {
            RecoWidgetViewBindings.setItemBG(this.clRecco, item, context, null);
            RecoWidgetViewBindings.setUserInitalBG(this.tvUserInital, nameIntial, context);
        }
        if ((j10 & 136) != 0) {
            CommonTextBindings.setSubtitleTextTheme(this.ctaAltLabel, customAction);
            CommonTextBindings.setCtaTextTheme(this.tvCta, customAction);
            int i25 = i14;
            AppCompatTextView appCompatTextView = this.tvCta;
            str5 = str;
            str6 = labelColor;
            i21 = i19;
            i20 = i25;
            i22 = i10;
            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView, null, VI3TfJlk.getColorFromResource(appCompatTextView, R.color.cta_color_regular), VI3TfJlk.getColorFromResource(this.tvCta, R.color.cta_color_dark), true, customAction, true);
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.tvReccoName, customAction);
            CommonTextBindings.setTitleTextTheme(this.tvReccoSubtitle, customAction);
        } else {
            i20 = i14;
            str5 = str;
            str6 = labelColor;
            i21 = i19;
            i22 = i10;
        }
        if ((j10 & 129) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.ctaAltLabel, altLabel);
            this.ctaAltLabel.setVisibility(i21);
            this.ctaImgIcon.setVisibility(i17);
            this.ivAltIcon.setVisibility(i15);
            this.ivRecco.setVisibility(i13);
            this.ivReccoOption.setVisibility(i22);
            cozkde5.XbU7b.osx7Pl0E(this.tvCta, str4);
            RecoWidgetViewBindings.setCTABGColor(this.tvCta, item);
            this.tvCta.setVisibility(i12);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str5);
            this.tvReccoSubtitle.setVisibility(i11);
            this.tvReccoSubtitle.setText(reminderSubTitle);
            this.tvUserInital.setVisibility(i16);
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.ctaImgIcon.setContentDescription(iconImageLabel);
            }
        }
        if ((j10 & 137) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.ctaImgIcon, iconImageUrl, 0, false, false, 0, null, true, customAction, false);
            ClickableRVChildViewHolder.setImageUrl(this.ivAltIcon, str2, 0, false, false, 0, null, true, customAction, false);
            ClickableRVChildViewHolder.setImageUrl(this.ivReccoOption, parentImageUrl, 0, false, true, 0, null, false, customAction, false);
            TextView textView = this.tvLabel;
            RecoWidgetViewBindings.setReccoLabelTextBackground(textView, labelBgColor, customAction, VI3TfJlk.getColorFromResource(textView, R.color.color_FED533), VI3TfJlk.getColorFromResource(this.tvLabel, R.color.divider_color_dark));
            CommonTextBindings.setTextColorWithItem(this.tvLabel, str6, customAction, 0, 0);
            SFRobotoTextView sFRobotoTextView = this.tvReccoSubtitle;
            RecoWidgetViewBindings.setSubtitleColor(sFRobotoTextView, subTitleColor, VI3TfJlk.getColorFromResource(sFRobotoTextView, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.tvReccoSubtitle, R.color.title_color_dark), false, customAction, false);
        }
        if ((j10 & 135) != 0) {
            RecoWidgetViewBindings.setCircularImage(this.ivRecco, str3, context, verticalName, 0, null);
        }
        if ((j10 & 145) != 0) {
            this.tvLabel.setVisibility(i20);
        }
        if ((j10 & 193) != 0) {
            this.tvReccoName.setVisibility(i18);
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

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderV2Binding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderV2Binding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderV2Binding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderV2Binding
    public void setPosition(Integer num) {
        this.mPosition = num;
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderV2Binding
    public void setReccoVh(SmartReccoItem smartReccoItem) {
        this.mReccoVh = smartReccoItem;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.reccoVh);
        super.requestRebind();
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
        if (BR.handler == i10) {
            setHandler((ClickableRVChildViewHolder) obj);
            return true;
        }
        if (BR.customAction == i10) {
            setCustomAction((CustomAction) obj);
            return true;
        }
        if (BR.reccoVh == i10) {
            setReccoVh((SmartReccoItem) obj);
            return true;
        }
        if (BR.position != i10) {
            return false;
        }
        setPosition((Integer) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.ItemRecoSmartRemainderV2Binding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private ItemRecoSmartRemainderV2BindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (Barrier) objArr[12], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[1], (AppCompatTextView) objArr[11], (SFBaseImageView) objArr[10], (Guideline) objArr[15], (SFBaseImageView) objArr[7], (SFBaseImageView) objArr[3], (SFBaseImageView) objArr[4], (RelativeLayout) objArr[13], (AppCompatTextView) objArr[9], (TextView) objArr[2], (SFRobotoTextView) objArr[6], (SFRobotoTextView) objArr[8], (AppCompatTextView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.clRecco.setTag(null);
        this.ctaAltLabel.setTag(null);
        this.ctaImgIcon.setTag(null);
        this.ivAltIcon.setTag(null);
        this.ivRecco.setTag(null);
        this.ivReccoOption.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        this.tvCta.setTag(null);
        this.tvLabel.setTag(null);
        this.tvReccoName.setTag(null);
        this.tvReccoSubtitle.setTag(null);
        this.tvUserInital.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
