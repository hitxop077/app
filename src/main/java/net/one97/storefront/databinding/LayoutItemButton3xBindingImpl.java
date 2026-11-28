package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.OnButton3XClickListener;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutItemButton3xBindingImpl extends LayoutItemButton3xBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback25;
    private final View.OnClickListener mCallback26;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.bottomStrip, 7);
    }

    public LayoutItemButton3xBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 8, sIncludes, sViewsWithIds));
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
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
            Item item = this.mItem;
            Integer num = this.mPosition;
            if (sFItemRVViewHolder != null) {
                sFItemRVViewHolder.handleDeepLink(item, num.intValue());
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        Item item2 = this.mItem;
        OnButton3XClickListener onButton3XClickListener = this.mListener;
        if (onButton3XClickListener != null) {
            onButton3XClickListener.onRefreshClick(item2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01ad A[PHI: r5
  0x01ad: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v10 java.lang.String) binds: [B:98:0x01a2, B:101:0x01a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x01f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:129:0x0202  */
    /* JADX WARN: Code duplicated, block: B:132:0x0207  */
    /* JADX WARN: Code duplicated, block: B:134:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x020d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0210  */
    /* JADX WARN: Code duplicated, block: B:139:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x021d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0223  */
    /* JADX WARN: Code duplicated, block: B:145:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x022f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0235  */
    /* JADX WARN: Code duplicated, block: B:150:0x023b  */
    /* JADX WARN: Code duplicated, block: B:151:0x023e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0242  */
    /* JADX WARN: Code duplicated, block: B:154:0x0245  */
    /* JADX WARN: Code duplicated, block: B:156:0x024e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0267 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0269  */
    /* JADX WARN: Code duplicated, block: B:166:0x026f  */
    /* JADX WARN: Code duplicated, block: B:170:0x027f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0282  */
    /* JADX WARN: Code duplicated, block: B:174:0x0285  */
    /* JADX WARN: Code duplicated, block: B:175:0x0287  */
    /* JADX WARN: Code duplicated, block: B:177:0x028b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x028d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0292  */
    /* JADX WARN: Code duplicated, block: B:181:0x0295  */
    /* JADX WARN: Code duplicated, block: B:183:0x0299  */
    /* JADX WARN: Code duplicated, block: B:184:0x029c  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:189:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:191:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:195:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:198:0x0307  */
    /* JADX WARN: Code duplicated, block: B:201:0x0327  */
    /* JADX WARN: Code duplicated, block: B:204:0x0332  */
    /* JADX WARN: Code duplicated, block: B:207:0x0360  */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00df  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:0x010d  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String str;
        Item.LayoutData layout;
        String str2;
        ItemCTA cta;
        String str3;
        String str4;
        String str5;
        boolean z10;
        String imageUrl;
        String label;
        String str6;
        boolean zIsEmpty;
        boolean z11;
        boolean z12;
        boolean z13;
        String str7;
        boolean z14;
        boolean z15;
        boolean z16;
        long j13;
        int i10;
        int i11;
        long j14;
        int i12;
        String str8;
        String str9;
        long j15;
        int i13;
        long j16;
        boolean z17;
        int i14;
        int i15;
        long j17;
        long j18;
        ItemCTA cta2;
        String labelTextColor;
        long j19;
        String str10;
        String str11;
        long j20;
        long j21;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        long j22 = 65;
        if ((121 & j10) != 0) {
            layout = item != null ? item.getLayout() : null;
            String bgColor = ((j10 & 73) == 0 || layout == null) ? null : layout.getBgColor();
            String textColor = ((j10 & 81) == 0 || layout == null) ? null : layout.getTextColor();
            str = ((j10 & 65) == 0 || layout == null) ? null : layout.mLabel;
            long j23 = j10 & 97;
            if (j23 != 0) {
                z10 = layout != null;
                if (j23 != 0) {
                    j10 = z10 ? j10 | 16384 : j10 | 8192;
                }
            } else {
                z10 = false;
            }
            if ((j10 & 81) != 0) {
                cta2 = item != null ? item.getCta() : null;
                imageUrl = cta2 != null ? cta2.getImageUrl() : null;
                if ((j10 & 65) != 0 && cta2 != null) {
                    label = cta2.getLabel();
                    labelTextColor = cta2.getLabelTextColor();
                }
                j19 = j10 & 97;
                if (j19 != 0) {
                    if (item != null) {
                        str10 = item.getmTitle();
                        str11 = item.getmName();
                    } else {
                        str10 = null;
                        str11 = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str10);
                    if (str10 != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (str11 != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (j19 != 0) {
                        if (zIsEmpty) {
                            j10 |= 83886080;
                        } else {
                            j10 |= 41943040;
                        }
                    }
                    if ((j10 & 97) != 0) {
                        if (z11) {
                            j21 = 4194304;
                        } else {
                            j21 = 2097152;
                        }
                        j10 |= j21;
                    }
                    if ((j10 & 97) != 0) {
                        if (z12) {
                            j20 = 4096;
                        } else {
                            j20 = 2048;
                        }
                        j10 |= j20;
                    }
                    str6 = labelTextColor;
                    str2 = bgColor;
                    cta = cta2;
                    str5 = textColor;
                    j11 = 83886080;
                    str3 = str10;
                    str4 = str11;
                    j12 = 16384;
                } else {
                    j12 = 16384;
                    str6 = labelTextColor;
                    str3 = null;
                    str4 = null;
                    zIsEmpty = false;
                    z11 = false;
                    z12 = false;
                    str2 = bgColor;
                    cta = cta2;
                    str5 = textColor;
                    j11 = 83886080;
                }
            } else {
                cta2 = null;
                imageUrl = null;
            }
            label = null;
            labelTextColor = null;
            j19 = j10 & 97;
            if (j19 != 0) {
                if (item != null) {
                    str10 = item.getmTitle();
                    str11 = item.getmName();
                } else {
                    str10 = null;
                    str11 = null;
                }
                zIsEmpty = TextUtils.isEmpty(str10);
                if (str10 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (str11 != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (j19 != 0) {
                    if (zIsEmpty) {
                        j10 |= 83886080;
                    } else {
                        j10 |= 41943040;
                    }
                }
                if ((j10 & 97) != 0) {
                    if (z11) {
                        j21 = 4194304;
                    } else {
                        j21 = 2097152;
                    }
                    j10 |= j21;
                }
                if ((j10 & 97) != 0) {
                    if (z12) {
                        j20 = 4096;
                    } else {
                        j20 = 2048;
                    }
                    j10 |= j20;
                }
                str6 = labelTextColor;
                str2 = bgColor;
                cta = cta2;
                str5 = textColor;
                j11 = 83886080;
                str3 = str10;
                str4 = str11;
                j12 = 16384;
            } else {
                j12 = 16384;
                str6 = labelTextColor;
                str3 = null;
                str4 = null;
                zIsEmpty = false;
                z11 = false;
                z12 = false;
                str2 = bgColor;
                cta = cta2;
                str5 = textColor;
                j11 = 83886080;
            }
        } else {
            j11 = 83886080;
            j12 = 16384;
            str = null;
            layout = null;
            str2 = null;
            cta = null;
            str3 = null;
            str4 = null;
            str5 = null;
            z10 = false;
            imageUrl = null;
            label = null;
            str6 = null;
            zIsEmpty = false;
            z11 = false;
            z12 = false;
        }
        Context context = ((j10 & 73) == 0 || sFItemRVViewHolder == null) ? null : sFItemRVViewHolder.getContext();
        long j24 = j10 & 97;
        if (j24 != 0) {
            String str12 = z12 ? str4 : "";
            String str13 = z11 ? str3 : "";
            z13 = true;
            str7 = ((str13 + " ") + str12) + " ";
        } else {
            j22 = 65;
            z13 = true;
            str7 = null;
        }
        if ((j10 & j12) == 0) {
            z14 = false;
        } else {
            if (layout != null) {
                str = layout.mLabel;
            }
            if (str != null) {
                z14 = z13;
            } else {
                z14 = false;
            }
        }
        if ((j10 & j11) != 0) {
            if (item != null) {
                cta = item.getCta();
            }
            if ((j10 & 16777216) != 0) {
                if (cta != null) {
                    imageUrl = cta.getImageUrl();
                }
                z15 = !TextUtils.isEmpty(imageUrl);
            } else {
                z15 = false;
            }
            if ((j10 & 67108864) != 0) {
                if (cta != null) {
                    label = cta.getLabel();
                }
                z16 = !TextUtils.isEmpty(label);
                label = label;
            }
            if (j24 != 0) {
                if (!z10) {
                    z14 = false;
                }
                if (zIsEmpty) {
                    z17 = z15;
                } else {
                    z17 = false;
                }
                if (!zIsEmpty) {
                    z16 = false;
                }
                if (j24 != 0) {
                    if (z14) {
                        j10 |= 65536;
                    } else {
                        j10 |= 32768;
                    }
                }
                if ((j10 & 97) != 0) {
                    if (z17) {
                        j18 = 262144;
                    } else {
                        j18 = 131072;
                    }
                    j10 |= j18;
                }
                if ((j10 & 97) != 0) {
                    if (z16) {
                        j17 = 1049600;
                    } else {
                        j17 = 524800;
                    }
                    j10 |= j17;
                }
                if (z17) {
                    i14 = 0;
                } else {
                    i14 = 8;
                }
                if (z16) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
                j13 = j10;
                i10 = i14;
                i11 = i15;
            } else {
                j13 = j10;
                i10 = 0;
                i11 = 0;
                z14 = false;
                z16 = false;
            }
            if ((j13 & 65536) != 0 && layout != null) {
                str = layout.mLabel;
            }
            if ((j13 & 1024) != 0) {
                if (item != null) {
                    cta = item.getCta();
                }
                if (cta != null) {
                    imageUrl = cta.getImageUrl();
                }
                z15 = !TextUtils.isEmpty(imageUrl);
            }
            j14 = j13 & 97;
            if (j14 != 0) {
                if (!z16) {
                    z15 = false;
                }
                if (z14) {
                    str9 = str;
                } else {
                    str9 = "";
                }
                if (j14 != 0) {
                    if (z15) {
                        j16 = 256;
                    } else {
                        j16 = 128;
                    }
                    j15 = j13 | j16;
                } else {
                    j15 = j13;
                }
                if (z15) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                str8 = str7 + str9;
                i12 = i13;
                j13 = j15;
            } else {
                i12 = 0;
                str8 = null;
            }
            if ((j13 & j22) != 0) {
                if (VI3TfJlk.getBuildSdkInt() >= 4) {
                    this.cashbackOverlay.setContentDescription(label);
                }
                cozkde5.XbU7b.osx7Pl0E(this.name, str4);
                cozkde5.XbU7b.osx7Pl0E(this.stripLabel, str);
                cozkde5.XbU7b.osx7Pl0E(this.textRefresh, label);
                AppCompatTextView appCompatTextView = this.textRefresh;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView, str6, VI3TfJlk.getColorFromResource(appCompatTextView, R.color.blue), 0, false, null, false);
            }
            if ((j13 & 64) != 0) {
                this.cashbackOverlay.setOnClickListener(this.mCallback26);
                this.clParent.setOnClickListener(this.mCallback25);
            }
            if ((j13 & 97) != 0) {
                this.cashbackOverlay.setVisibility(i10);
                CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.clParent, item, str8, null);
                this.iconRefresh.setVisibility(i12);
                this.textRefresh.setVisibility(i11);
                cozkde5.XbU7b.osx7Pl0E(this.title, str3);
            }
            if ((j13 & 73) != 0) {
                RecoWidgetViewBindings.setUserInital(this.clParent, context, str2);
            }
            if ((j13 & 81) != 0) {
                ClickableRVChildViewHolder.setImageUrl(this.iconRefresh, imageUrl, 0, false, false, 0, null, true, customAction, false);
                AppCompatTextView appCompatTextView2 = this.name;
                RecoWidgetViewBindings.setSubtitleColor(appCompatTextView2, str5, VI3TfJlk.getColorFromResource(appCompatTextView2, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.name, R.color.title_color_dark), false, customAction, false);
            }
            if ((j13 & 80) != 0) {
                CommonTextBindings.setTitleTextThemeWithoutFontChange(this.title, customAction);
            }
        }
        z15 = false;
        z16 = false;
        if (j24 != 0) {
            if (!z10) {
                z14 = false;
            }
            if (zIsEmpty) {
                z17 = z15;
            } else {
                z17 = false;
            }
            if (!zIsEmpty) {
                z16 = false;
            }
            if (j24 != 0) {
                if (z14) {
                    j10 |= 65536;
                } else {
                    j10 |= 32768;
                }
            }
            if ((j10 & 97) != 0) {
                if (z17) {
                    j18 = 262144;
                } else {
                    j18 = 131072;
                }
                j10 |= j18;
            }
            if ((j10 & 97) != 0) {
                if (z16) {
                    j17 = 1049600;
                } else {
                    j17 = 524800;
                }
                j10 |= j17;
            }
            if (z17) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            if (z16) {
                i15 = 0;
            } else {
                i15 = 8;
            }
            j13 = j10;
            i10 = i14;
            i11 = i15;
        } else {
            j13 = j10;
            i10 = 0;
            i11 = 0;
            z14 = false;
            z16 = false;
        }
        if ((j13 & 65536) != 0) {
            str = layout.mLabel;
        }
        if ((j13 & 1024) != 0) {
            if (item != null) {
                cta = item.getCta();
            }
            if (cta != null) {
                imageUrl = cta.getImageUrl();
            }
            z15 = !TextUtils.isEmpty(imageUrl);
        }
        j14 = j13 & 97;
        if (j14 != 0) {
            if (!z16) {
                z15 = false;
            }
            if (z14) {
                str9 = str;
            } else {
                str9 = "";
            }
            if (j14 != 0) {
                if (z15) {
                    j16 = 256;
                } else {
                    j16 = 128;
                }
                j15 = j13 | j16;
            } else {
                j15 = j13;
            }
            if (z15) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            str8 = str7 + str9;
            i12 = i13;
            j13 = j15;
        } else {
            i12 = 0;
            str8 = null;
        }
        if ((j13 & j22) != 0) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.cashbackOverlay.setContentDescription(label);
            }
            cozkde5.XbU7b.osx7Pl0E(this.name, str4);
            cozkde5.XbU7b.osx7Pl0E(this.stripLabel, str);
            cozkde5.XbU7b.osx7Pl0E(this.textRefresh, label);
            AppCompatTextView appCompatTextView3 = this.textRefresh;
            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView3, str6, VI3TfJlk.getColorFromResource(appCompatTextView3, R.color.blue), 0, false, null, false);
        }
        if ((j13 & 64) != 0) {
            this.cashbackOverlay.setOnClickListener(this.mCallback26);
            this.clParent.setOnClickListener(this.mCallback25);
        }
        if ((j13 & 97) != 0) {
            this.cashbackOverlay.setVisibility(i10);
            CommonAccessibilityBindings.setAccessibilityItemContentDescription(this.clParent, item, str8, null);
            this.iconRefresh.setVisibility(i12);
            this.textRefresh.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.title, str3);
        }
        if ((j13 & 73) != 0) {
            RecoWidgetViewBindings.setUserInital(this.clParent, context, str2);
        }
        if ((j13 & 81) != 0) {
            ClickableRVChildViewHolder.setImageUrl(this.iconRefresh, imageUrl, 0, false, false, 0, null, true, customAction, false);
            AppCompatTextView appCompatTextView4 = this.name;
            RecoWidgetViewBindings.setSubtitleColor(appCompatTextView4, str5, VI3TfJlk.getColorFromResource(appCompatTextView4, R.color.title_color_regular), VI3TfJlk.getColorFromResource(this.name, R.color.title_color_dark), false, customAction, false);
        }
        if ((j13 & 80) != 0) {
            CommonTextBindings.setTitleTextThemeWithoutFontChange(this.title, customAction);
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

    @Override // net.one97.storefront.databinding.LayoutItemButton3xBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutItemButton3xBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutItemButton3xBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutItemButton3xBinding
    public void setListener(OnButton3XClickListener onButton3XClickListener) {
        this.mListener = onButton3XClickListener;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutItemButton3xBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
        synchronized (this) {
            this.mDirtyFlags |= 4;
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
        if (BR.listener == i10) {
            setListener((OnButton3XClickListener) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
            return true;
        }
        if (BR.handler == i10) {
            setHandler((SFItemRVViewHolder) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private LayoutItemButton3xBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[7], (View) objArr[4], (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[3], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[2], (AppCompatTextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.cashbackOverlay.setTag(null);
        this.clParent.setTag(null);
        this.iconRefresh.setTag(null);
        this.name.setTag(null);
        this.stripLabel.setTag(null);
        this.textRefresh.setTag(null);
        this.title.setTag(null);
        setRootTag(view);
        this.mCallback25 = new OnClickListener(this, 1);
        this.mCallback26 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
