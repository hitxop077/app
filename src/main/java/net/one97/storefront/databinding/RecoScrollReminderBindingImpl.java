package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RecoScrollReminderBindingImpl extends RecoScrollReminderBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final FrameLayout mboundView1;

    public RecoScrollReminderBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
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

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 != BR._all) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0277 A[PHI: r2
  0x0277: PHI (r2v4 long) = (r2v3 long), (r2v14 long) binds: [B:147:0x025d, B:156:0x0271] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:185:0x02b8 A[PHI: r2
  0x02b8: PHI (r2v6 long) = (r2v5 long), (r2v12 long) binds: [B:173:0x029e, B:182:0x02b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x010b  */
    /* JADX WARN: Code duplicated, block: B:81:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0113  */
    /* JADX WARN: Code duplicated, block: B:85:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0121  */
    /* JADX WARN: Code duplicated, block: B:87:0x0126  */
    /* JADX WARN: Code duplicated, block: B:89:0x012a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String nameIntial;
        String str;
        String str2;
        String str3;
        long j11;
        int i10;
        int i11;
        boolean zIsEmpty;
        boolean z10;
        int i12;
        String str4;
        String str5;
        String str6;
        boolean z11;
        Context context;
        SFTextColor sFTextColorCreateSfTextColorXML;
        SFTextColor sFTextColorCreateSfTextColorXML2;
        String str7;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        int i15;
        Context context2;
        SFTextColor sFTextColorCreateSfTextColorXML3;
        ItemCTA cta;
        String imageUrl;
        int i16;
        String label;
        int i17;
        String textColor;
        boolean zIsEmpty2;
        long j12;
        long j13;
        boolean zIsEmpty3;
        long j14;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        Boolean bool = this.mDisableCTA;
        Boolean bool2 = this.mDisableImages;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        long j15 = 1052672;
        SFTextColor sFTextColor = null;
        if ((235 & j10) != 0) {
            nameIntial = ((j10 & 161) == 0 || item == null) ? null : item.getNameIntial();
            long j16 = j10 & 129;
            String reminderSubTitle = (j16 == 0 || item == null) ? null : item.getReminderSubTitle();
            String subTitleColor = ((j10 & 193) == 0 || item == null) ? null : item.getSubTitleColor();
            if ((j10 & 163) != 0) {
                str = item != null ? item.getmImageUrl() : null;
                if (j16 != 0) {
                    zIsEmpty = TextUtils.isEmpty(str);
                    if (j16 != 0) {
                        j10 = zIsEmpty ? j10 | 2105344 : j10 | 1052672;
                    }
                    i10 = zIsEmpty ? 8 : 0;
                }
                if ((j10 & 233) != 0) {
                    if (item != null) {
                        cta = item.getCta();
                    } else {
                        cta = null;
                    }
                    if ((j10 & 161) != 0) {
                        if (cta != null) {
                            imageUrl = cta.getImageUrl();
                        } else {
                            imageUrl = null;
                        }
                        j13 = j10 & 129;
                        if (j13 != 0) {
                            zIsEmpty3 = TextUtils.isEmpty(imageUrl);
                            if (j13 != 0) {
                                if (zIsEmpty3) {
                                    j14 = 8388608;
                                } else {
                                    j14 = 4194304;
                                }
                                j10 |= j14;
                            }
                            i16 = zIsEmpty3 ? 8 : 0;
                        }
                        if ((j10 & 137) != 0) {
                            if (cta != null) {
                                label = cta.getLabel();
                            } else {
                                label = null;
                            }
                            zIsEmpty2 = TextUtils.isEmpty(label);
                            if ((j10 & 129) != 0) {
                                if (zIsEmpty2) {
                                    j12 = 2048;
                                } else {
                                    j12 = 1024;
                                }
                                j10 |= j12;
                            }
                            if ((j10 & 129) == 0 && zIsEmpty2) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            z10 = !zIsEmpty2;
                            if ((j10 & 137) != 0) {
                                if (zIsEmpty2) {
                                    j10 |= 65536;
                                } else {
                                    j10 |= 131072;
                                }
                            }
                        } else {
                            label = null;
                            i17 = 0;
                            z10 = false;
                        }
                        if ((j10 & 193) != 0) {
                            if (cta != null) {
                                textColor = cta.getTextColor();
                            } else {
                                textColor = null;
                            }
                            if (textColor != null) {
                                i10 = i10;
                                str3 = label;
                                i12 = i17;
                                str2 = imageUrl;
                                str4 = reminderSubTitle;
                                str5 = subTitleColor;
                                j11 = 131072;
                                str6 = textColor;
                                j15 = 1052672;
                                i11 = i16;
                            }
                        }
                        str3 = label;
                        i12 = i17;
                        str2 = imageUrl;
                        i11 = i16;
                        str6 = null;
                    } else {
                        imageUrl = null;
                    }
                    if ((j10 & 137) != 0) {
                        if (cta != null) {
                            label = cta.getLabel();
                        } else {
                            label = null;
                        }
                        zIsEmpty2 = TextUtils.isEmpty(label);
                        if ((j10 & 129) != 0) {
                            if (zIsEmpty2) {
                                j12 = 2048;
                            } else {
                                j12 = 1024;
                            }
                            j10 |= j12;
                        }
                        if ((j10 & 129) == 0) {
                            i17 = 0;
                        } else {
                            i17 = 0;
                        }
                        z10 = !zIsEmpty2;
                        if ((j10 & 137) != 0) {
                            if (zIsEmpty2) {
                                j10 |= 131072;
                            } else {
                                j10 |= 65536;
                            }
                        }
                    } else {
                        label = null;
                        i17 = 0;
                        z10 = false;
                    }
                    if ((j10 & 193) != 0) {
                        if (cta != null) {
                            textColor = cta.getTextColor();
                        } else {
                            textColor = null;
                        }
                        if (textColor != null) {
                            i10 = i10;
                            str3 = label;
                            i12 = i17;
                            str2 = imageUrl;
                            str4 = reminderSubTitle;
                            str5 = subTitleColor;
                            j11 = 131072;
                            str6 = textColor;
                            j15 = 1052672;
                            i11 = i16;
                        }
                    }
                    str3 = label;
                    i12 = i17;
                    str2 = imageUrl;
                    i11 = i16;
                    str6 = null;
                } else {
                    str2 = null;
                    str3 = null;
                    i11 = 0;
                    z10 = false;
                    i12 = 0;
                    str6 = null;
                }
                str4 = reminderSubTitle;
                str5 = subTitleColor;
                j11 = 131072;
            } else {
                str = null;
            }
            i10 = 0;
            zIsEmpty = false;
            if ((j10 & 233) != 0) {
                if (item != null) {
                    cta = item.getCta();
                } else {
                    cta = null;
                }
                if ((j10 & 161) != 0) {
                    if (cta != null) {
                        imageUrl = cta.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                    j13 = j10 & 129;
                    if (j13 != 0) {
                        zIsEmpty3 = TextUtils.isEmpty(imageUrl);
                        if (j13 != 0) {
                            if (zIsEmpty3) {
                                j14 = 8388608;
                            } else {
                                j14 = 4194304;
                            }
                            j10 |= j14;
                        }
                        if (zIsEmpty3) {
                        }
                    }
                    if ((j10 & 137) != 0) {
                        if (cta != null) {
                            label = cta.getLabel();
                        } else {
                            label = null;
                        }
                        zIsEmpty2 = TextUtils.isEmpty(label);
                        if ((j10 & 129) != 0) {
                            if (zIsEmpty2) {
                                j12 = 2048;
                            } else {
                                j12 = 1024;
                            }
                            j10 |= j12;
                        }
                        if ((j10 & 129) == 0) {
                            i17 = 0;
                        } else {
                            i17 = 0;
                        }
                        z10 = !zIsEmpty2;
                        if ((j10 & 137) != 0) {
                            if (zIsEmpty2) {
                                j10 |= 131072;
                            } else {
                                j10 |= 65536;
                            }
                        }
                    } else {
                        label = null;
                        i17 = 0;
                        z10 = false;
                    }
                    if ((j10 & 193) != 0) {
                        if (cta != null) {
                            textColor = cta.getTextColor();
                        } else {
                            textColor = null;
                        }
                        if (textColor != null) {
                            i10 = i10;
                            str3 = label;
                            i12 = i17;
                            str2 = imageUrl;
                            str4 = reminderSubTitle;
                            str5 = subTitleColor;
                            j11 = 131072;
                            str6 = textColor;
                            j15 = 1052672;
                            i11 = i16;
                        }
                    }
                    str3 = label;
                    i12 = i17;
                    str2 = imageUrl;
                    i11 = i16;
                    str6 = null;
                } else {
                    imageUrl = null;
                }
                if ((j10 & 137) != 0) {
                    if (cta != null) {
                        label = cta.getLabel();
                    } else {
                        label = null;
                    }
                    zIsEmpty2 = TextUtils.isEmpty(label);
                    if ((j10 & 129) != 0) {
                        if (zIsEmpty2) {
                            j12 = 2048;
                        } else {
                            j12 = 1024;
                        }
                        j10 |= j12;
                    }
                    if ((j10 & 129) == 0) {
                        i17 = 0;
                    } else {
                        i17 = 0;
                    }
                    z10 = !zIsEmpty2;
                    if ((j10 & 137) != 0) {
                        if (zIsEmpty2) {
                            j10 |= 131072;
                        } else {
                            j10 |= 65536;
                        }
                    }
                } else {
                    label = null;
                    i17 = 0;
                    z10 = false;
                }
                if ((j10 & 193) != 0) {
                    if (cta != null) {
                        textColor = cta.getTextColor();
                    } else {
                        textColor = null;
                    }
                    if (textColor != null) {
                        i10 = i10;
                        str3 = label;
                        i12 = i17;
                        str2 = imageUrl;
                        str4 = reminderSubTitle;
                        str5 = subTitleColor;
                        j11 = 131072;
                        str6 = textColor;
                        j15 = 1052672;
                        i11 = i16;
                    }
                }
                str3 = label;
                i12 = i17;
                str2 = imageUrl;
                i11 = i16;
                str6 = null;
            } else {
                str2 = null;
                str3 = null;
                i11 = 0;
                z10 = false;
                i12 = 0;
                str6 = null;
            }
            str4 = reminderSubTitle;
            str5 = subTitleColor;
            j11 = 131072;
        } else {
            nameIntial = null;
            str = null;
            str2 = null;
            str3 = null;
            j11 = 131072;
            j15 = 1052672;
            i10 = 0;
            i11 = 0;
            zIsEmpty = false;
            z10 = false;
            i12 = 0;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        String verticalName = ((j10 & 163) == 0 || view == null) ? null : view.getVerticalName();
        long j17 = j10 & 145;
        if (j17 != 0) {
            boolean zSafeUnbox = VI3TfJlk.safeUnbox(bool2);
            z11 = !zSafeUnbox;
            if (j17 != 0) {
                j10 = !zSafeUnbox ? j10 | 134217728 : j10 | 67108864;
            }
        } else {
            z11 = false;
        }
        if ((j10 & 227) != 0) {
            context = clickableRVChildViewHolder != null ? clickableRVChildViewHolder.getContext() : null;
        } else {
            context = null;
        }
        long j18 = 225;
        if ((j10 & 225) != 0) {
            if ((j10 & 193) != 0) {
                sFTextColorCreateSfTextColorXML3 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.HEADER_CTA_TEXT_COLOR, VI3TfJlk.getColorFromResource(this.tvCta, R.color.color_1576DB), str6, customAction);
                sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.tvReccoSubtitle, R.color.color_414244), str5, customAction);
            } else {
                sFTextColorCreateSfTextColorXML3 = null;
                sFTextColorCreateSfTextColorXML2 = null;
            }
            SFTextColor sFTextColor2 = sFTextColorCreateSfTextColorXML3;
            sFTextColorCreateSfTextColorXML = (j10 & 192) != 0 ? SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_MODERATE_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.tvReccoName, R.color.color_414244), null, customAction) : null;
            sFTextColor = sFTextColor2;
        } else {
            j18 = 225;
            sFTextColorCreateSfTextColorXML = null;
            sFTextColorCreateSfTextColorXML2 = null;
        }
        if ((j10 & 134217728) != 0) {
            if (item != null) {
                str = item.getmImageUrl();
            }
            zIsEmpty = TextUtils.isEmpty(str);
            if ((j10 & 129) != 0) {
                j10 = zIsEmpty ? j10 | 2105344 : j10 | j15;
            }
            z12 = !zIsEmpty;
            if ((j10 & 134217728) != 0) {
                j10 |= !zIsEmpty ? 32768L : 16384L;
            }
            str7 = str;
        } else {
            str7 = str;
            z12 = false;
        }
        boolean z14 = true;
        boolean z15 = (j10 & j11) != 0 ? !VI3TfJlk.safeUnbox(bool) : false;
        long j19 = j10 & 137;
        if (j19 == 0) {
            i13 = 0;
        } else {
            if (!z10) {
                z15 = false;
            }
            if (j19 != 0) {
                j10 |= z15 ? 33554432L : 16777216L;
            }
            if (z15) {
                i13 = 0;
            } else {
                i13 = 8;
            }
        }
        if ((j10 & 2113536) != 0) {
            if (item != null) {
                nameIntial = item.getNameIntial();
            }
            z13 = !TextUtils.isEmpty(nameIntial);
        } else {
            z13 = false;
        }
        if ((j10 & 134217728) == 0) {
            z14 = false;
        } else if (!z12) {
            z14 = z13;
        }
        long j20 = j10 & 129;
        if (j20 == 0) {
            i14 = 0;
        } else {
            if (!zIsEmpty) {
                z13 = false;
            }
            if (j20 != 0) {
                j10 |= z13 ? 524288L : 262144L;
            }
            if (z13) {
                i14 = 0;
            } else {
                i14 = 8;
            }
        }
        long j21 = j10 & 145;
        if (j21 != 0) {
            if (!z11) {
                z14 = false;
            }
            if (j21 != 0) {
                j10 |= z14 ? 512L : 256L;
            }
            i15 = z14 ? 0 : 8;
        } else {
            i15 = 0;
        }
        if ((j10 & 129) != 0) {
            this.ivCta.setVisibility(i11);
            this.ivRecco.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.tvCta, str3);
            this.tvCta.setVisibility(i12);
            this.tvReccoSubtitle.setText(str4);
            this.tvUserInital.setVisibility(i14);
        }
        if ((j10 & 161) != 0) {
            Context context3 = context;
            ClickableRVChildViewHolder.setImageUrl(this.ivCta, str2, 0, false, false, 0, context3, false, null, false);
            context2 = context3;
            RecoWidgetViewBindings.setUserInitalBG(this.tvUserInital, nameIntial, context2);
        } else {
            context2 = context;
        }
        if ((j10 & 163) != 0) {
            RecoWidgetViewBindings.setCircularImage(this.ivRecco, str7, context2, verticalName, 0, null);
        }
        if ((j10 & 137) != 0) {
            this.llCta.setVisibility(i13);
        }
        if ((j10 & j18) != 0) {
            RecoWidgetViewBindings.setItemBG(this.llRecco, item, context2, customAction);
        }
        if ((j10 & 145) != 0) {
            this.mboundView1.setVisibility(i15);
        }
        if ((j10 & 193) != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvCta, sFTextColor);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvReccoSubtitle, sFTextColorCreateSfTextColorXML2);
        }
        if ((j10 & 192) != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.tvReccoName, sFTextColorCreateSfTextColorXML);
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

    @Override // net.one97.storefront.databinding.RecoScrollReminderBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.RecoScrollReminderBinding
    public void setDisableCTA(Boolean bool) {
        this.mDisableCTA = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.disableCTA);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.RecoScrollReminderBinding
    public void setDisableImages(Boolean bool) {
        this.mDisableImages = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.disableImages);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.RecoScrollReminderBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.RecoScrollReminderBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.RecoScrollReminderBinding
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
        if (BR.disableCTA == i10) {
            setDisableCTA((Boolean) obj);
            return true;
        }
        if (BR.disableImages == i10) {
            setDisableImages((Boolean) obj);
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

    @Override // net.one97.storefront.databinding.RecoScrollReminderBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(1, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private RecoScrollReminderBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (AppCompatImageView) objArr[8], (SFBaseImageView) objArr[2], (LinearLayout) objArr[6], (LinearLayout) objArr[0], (AppCompatTextView) objArr[7], (SFRobotoTextView) objArr[4], (SFRobotoTextView) objArr[5], (AppCompatTextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.ivCta.setTag(null);
        this.ivRecco.setTag(null);
        this.llCta.setTag(null);
        this.llRecco.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.mboundView1 = frameLayout;
        frameLayout.setTag(null);
        this.tvCta.setTag(null);
        this.tvReccoName.setTag(null);
        this.tvReccoSubtitle.setTag(null);
        this.tvUserInital.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
