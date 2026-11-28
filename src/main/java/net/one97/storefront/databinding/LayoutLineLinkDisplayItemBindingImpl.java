package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LayoutLineLinkDisplayItemBindingImpl extends LayoutLineLinkDisplayItemBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback37;
    private final View.OnClickListener mCallback38;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ll_icon, 9);
        sparseIntArray.put(R.id.rl_desc, 10);
        sparseIntArray.put(R.id.cta_icon_small, 11);
        sparseIntArray.put(R.id.cta_icon_big, 12);
    }

    public LayoutLineLinkDisplayItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 13, sIncludes, sViewsWithIds));
    }

    private boolean onChangeItem(Item item, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 == BR.spannableName) {
            synchronized (this) {
                this.mDirtyFlags |= 32;
            }
            return true;
        }
        if (i10 != BR.spannableTitle) {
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

    @Override // net.one97.storefront.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i10, View view) {
        if (i10 == 1) {
            ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
            Item item = this.mItem;
            Integer num = this.mPosition;
            if (clickableRVChildViewHolder != null) {
                clickableRVChildViewHolder.handleDeepLink(item, num.intValue());
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder2 = this.mHandler;
        Item item2 = this.mItem;
        if (clickableRVChildViewHolder2 != null) {
            clickableRVChildViewHolder2.handleCTAClick(item2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0163  */
    /* JADX WARN: Code duplicated, block: B:102:0x0169  */
    /* JADX WARN: Code duplicated, block: B:104:0x016f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0172  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:70:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0102  */
    /* JADX WARN: Code duplicated, block: B:73:0x0108  */
    /* JADX WARN: Code duplicated, block: B:75:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0111  */
    /* JADX WARN: Code duplicated, block: B:78:0x0115  */
    /* JADX WARN: Code duplicated, block: B:79:0x0118  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0122  */
    /* JADX WARN: Code duplicated, block: B:85:0x0127  */
    /* JADX WARN: Code duplicated, block: B:87:0x012c  */
    /* JADX WARN: Code duplicated, block: B:88:0x012f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0132  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0148  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151  */
    /* JADX WARN: Code duplicated, block: B:97:0x015b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0161 A[DONT_INVERT] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        String str2;
        String str3;
        String label;
        String itemSubtitle;
        CharSequence spannableName;
        String str4;
        CharSequence charSequence;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean zIsEmpty;
        boolean z10;
        int i16;
        long j12;
        int i17;
        String nameIntial;
        long j13;
        CharSequence spannableTitle;
        long j14;
        boolean zIsEmpty2;
        int i18;
        long j15;
        String str5;
        ItemCTA cta;
        String str6;
        boolean zIsEmpty3;
        boolean zIsEmpty4;
        boolean zIsEmpty5;
        long j16;
        long j17;
        long j18;
        long j19;
        boolean zIsEmpty6;
        long j20;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        long j21 = 524288;
        long j22 = 145;
        long j23 = 129;
        String str7 = null;
        if ((249 & j10) != 0) {
            if ((j10 & 145) != 0) {
                str3 = item != null ? item.getmAltImageUrl() : null;
                long j24 = j10 & 129;
                if (j24 != 0) {
                    boolean zIsEmpty7 = TextUtils.isEmpty(str3);
                    if (j24 != 0) {
                        j10 |= !zIsEmpty7 ? 512L : 256L;
                    }
                    if (zIsEmpty7) {
                        i17 = 8;
                    }
                }
                if ((j10 & 137) != 0 || item == null) {
                    nameIntial = null;
                } else {
                    nameIntial = item.getNameIntial();
                }
                if ((j10 & 161) != 0) {
                    if (item != null) {
                        spannableName = item.getSpannableName();
                        str4 = item.getmName();
                    } else {
                        spannableName = null;
                        str4 = null;
                    }
                    j19 = j10 & 129;
                    if (j19 != 0) {
                        zIsEmpty6 = TextUtils.isEmpty(str4);
                        if (j19 != 0) {
                            if (zIsEmpty6) {
                                j20 = 1048576;
                            } else {
                                j20 = 2097152;
                            }
                            j10 |= j20;
                        }
                        if (!zIsEmpty6) {
                            i11 = 8;
                        }
                    }
                    j13 = j10 & 129;
                    if (j13 != 0) {
                        if (item != null) {
                            str5 = item.getmImageUrl();
                            cta = item.getCta();
                            str6 = item.getmImageUrl();
                            itemSubtitle = item.getItemSubtitle();
                        } else {
                            str5 = null;
                            cta = null;
                            str6 = null;
                            itemSubtitle = null;
                        }
                        zIsEmpty = TextUtils.isEmpty(str5);
                        zIsEmpty3 = TextUtils.isEmpty(str6);
                        zIsEmpty4 = TextUtils.isEmpty(itemSubtitle);
                        if (j13 != 0) {
                            if (zIsEmpty) {
                                j10 |= 524288;
                            } else {
                                j10 |= 262144;
                            }
                        }
                        if (cta != null) {
                            label = cta.getLabel();
                        } else {
                            label = null;
                        }
                        z10 = !zIsEmpty4;
                        zIsEmpty5 = TextUtils.isEmpty(label);
                        if ((j10 & 129) != 0) {
                            if (zIsEmpty3) {
                                j18 = 1024;
                            } else {
                                j18 = 2048;
                            }
                            j10 |= j18;
                        }
                        if ((j10 & 129) != 0) {
                            if (zIsEmpty4) {
                                j17 = 16793600;
                            } else {
                                j17 = 33587200;
                            }
                            j10 |= j17;
                        }
                        if (zIsEmpty3) {
                            i12 = 8;
                        } else {
                            i12 = 0;
                        }
                        if (zIsEmpty4) {
                            i13 = 8;
                        } else {
                            i13 = 0;
                        }
                        if ((j10 & 129) != 0) {
                            if (zIsEmpty5) {
                                j16 = 4096;
                            } else {
                                j16 = 8192;
                            }
                            j10 |= j16;
                        }
                        if (zIsEmpty5) {
                            i14 = 8;
                        } else {
                            i14 = 0;
                        }
                    } else {
                        label = null;
                        itemSubtitle = null;
                        zIsEmpty = false;
                        z10 = false;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                    }
                    if ((j10 & 193) != 0) {
                        if (item != null) {
                            spannableTitle = item.getSpannableTitle();
                            str = item.getmTitle();
                        } else {
                            str = null;
                            spannableTitle = null;
                        }
                        j14 = j10 & 129;
                        if (j14 != 0) {
                            zIsEmpty2 = TextUtils.isEmpty(str);
                            if (j14 != 0) {
                                if (zIsEmpty2) {
                                    j15 = 4194304;
                                } else {
                                    j15 = 8388608;
                                }
                                j10 |= j15;
                            }
                            if (zIsEmpty2) {
                                i18 = 8;
                            } else {
                                i18 = 0;
                            }
                            spannableName = spannableName;
                            str4 = str4;
                            i14 = i14;
                            charSequence = spannableTitle;
                            i15 = i18;
                        } else {
                            charSequence = spannableTitle;
                        }
                        i10 = i17;
                        str2 = nameIntial;
                        j11 = 0;
                    } else {
                        str = null;
                        charSequence = null;
                    }
                    i15 = 0;
                    i10 = i17;
                    str2 = nameIntial;
                    j11 = 0;
                } else {
                    spannableName = null;
                    str4 = null;
                }
                i11 = 0;
                j13 = j10 & 129;
                if (j13 != 0) {
                    if (item != null) {
                        str5 = item.getmImageUrl();
                        cta = item.getCta();
                        str6 = item.getmImageUrl();
                        itemSubtitle = item.getItemSubtitle();
                    } else {
                        str5 = null;
                        cta = null;
                        str6 = null;
                        itemSubtitle = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str5);
                    zIsEmpty3 = TextUtils.isEmpty(str6);
                    zIsEmpty4 = TextUtils.isEmpty(itemSubtitle);
                    if (j13 != 0) {
                        if (zIsEmpty) {
                            j10 |= 524288;
                        } else {
                            j10 |= 262144;
                        }
                    }
                    if (cta != null) {
                        label = cta.getLabel();
                    } else {
                        label = null;
                    }
                    z10 = !zIsEmpty4;
                    zIsEmpty5 = TextUtils.isEmpty(label);
                    if ((j10 & 129) != 0) {
                        if (zIsEmpty3) {
                            j18 = 2048;
                        } else {
                            j18 = 1024;
                        }
                        j10 |= j18;
                    }
                    if ((j10 & 129) != 0) {
                        if (zIsEmpty4) {
                            j17 = 33587200;
                        } else {
                            j17 = 16793600;
                        }
                        j10 |= j17;
                    }
                    if (zIsEmpty3) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    if (zIsEmpty4) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if ((j10 & 129) != 0) {
                        if (zIsEmpty5) {
                            j16 = 8192;
                        } else {
                            j16 = 4096;
                        }
                        j10 |= j16;
                    }
                    if (zIsEmpty5) {
                        i14 = 0;
                    } else {
                        i14 = 8;
                    }
                } else {
                    label = null;
                    itemSubtitle = null;
                    zIsEmpty = false;
                    z10 = false;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                }
                if ((j10 & 193) != 0) {
                    if (item != null) {
                        spannableTitle = item.getSpannableTitle();
                        str = item.getmTitle();
                    } else {
                        str = null;
                        spannableTitle = null;
                    }
                    j14 = j10 & 129;
                    if (j14 != 0) {
                        zIsEmpty2 = TextUtils.isEmpty(str);
                        if (j14 != 0) {
                            if (zIsEmpty2) {
                                j15 = 8388608;
                            } else {
                                j15 = 4194304;
                            }
                            j10 |= j15;
                        }
                        if (zIsEmpty2) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        spannableName = spannableName;
                        str4 = str4;
                        i14 = i14;
                        charSequence = spannableTitle;
                        i15 = i18;
                    } else {
                        charSequence = spannableTitle;
                    }
                    i10 = i17;
                    str2 = nameIntial;
                    j11 = 0;
                } else {
                    str = null;
                    charSequence = null;
                }
                i15 = 0;
                i10 = i17;
                str2 = nameIntial;
                j11 = 0;
            } else {
                str3 = null;
            }
            i17 = 0;
            if ((j10 & 137) != 0) {
                nameIntial = null;
            } else {
                nameIntial = null;
            }
            if ((j10 & 161) != 0) {
                if (item != null) {
                    spannableName = item.getSpannableName();
                    str4 = item.getmName();
                } else {
                    spannableName = null;
                    str4 = null;
                }
                j19 = j10 & 129;
                if (j19 != 0) {
                    zIsEmpty6 = TextUtils.isEmpty(str4);
                    if (j19 != 0) {
                        if (zIsEmpty6) {
                            j20 = 2097152;
                        } else {
                            j20 = 1048576;
                        }
                        j10 |= j20;
                    }
                    if (!zIsEmpty6) {
                        i11 = 8;
                    }
                }
                j13 = j10 & 129;
                if (j13 != 0) {
                    if (item != null) {
                        str5 = item.getmImageUrl();
                        cta = item.getCta();
                        str6 = item.getmImageUrl();
                        itemSubtitle = item.getItemSubtitle();
                    } else {
                        str5 = null;
                        cta = null;
                        str6 = null;
                        itemSubtitle = null;
                    }
                    zIsEmpty = TextUtils.isEmpty(str5);
                    zIsEmpty3 = TextUtils.isEmpty(str6);
                    zIsEmpty4 = TextUtils.isEmpty(itemSubtitle);
                    if (j13 != 0) {
                        if (zIsEmpty) {
                            j10 |= 524288;
                        } else {
                            j10 |= 262144;
                        }
                    }
                    if (cta != null) {
                        label = cta.getLabel();
                    } else {
                        label = null;
                    }
                    z10 = !zIsEmpty4;
                    zIsEmpty5 = TextUtils.isEmpty(label);
                    if ((j10 & 129) != 0) {
                        if (zIsEmpty3) {
                            j18 = 2048;
                        } else {
                            j18 = 1024;
                        }
                        j10 |= j18;
                    }
                    if ((j10 & 129) != 0) {
                        if (zIsEmpty4) {
                            j17 = 33587200;
                        } else {
                            j17 = 16793600;
                        }
                        j10 |= j17;
                    }
                    if (zIsEmpty3) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    if (zIsEmpty4) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if ((j10 & 129) != 0) {
                        if (zIsEmpty5) {
                            j16 = 8192;
                        } else {
                            j16 = 4096;
                        }
                        j10 |= j16;
                    }
                    if (zIsEmpty5) {
                        i14 = 0;
                    } else {
                        i14 = 8;
                    }
                } else {
                    label = null;
                    itemSubtitle = null;
                    zIsEmpty = false;
                    z10 = false;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                }
                if ((j10 & 193) != 0) {
                    if (item != null) {
                        spannableTitle = item.getSpannableTitle();
                        str = item.getmTitle();
                    } else {
                        str = null;
                        spannableTitle = null;
                    }
                    j14 = j10 & 129;
                    if (j14 != 0) {
                        zIsEmpty2 = TextUtils.isEmpty(str);
                        if (j14 != 0) {
                            if (zIsEmpty2) {
                                j15 = 8388608;
                            } else {
                                j15 = 4194304;
                            }
                            j10 |= j15;
                        }
                        if (zIsEmpty2) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        spannableName = spannableName;
                        str4 = str4;
                        i14 = i14;
                        charSequence = spannableTitle;
                        i15 = i18;
                    } else {
                        charSequence = spannableTitle;
                    }
                    i10 = i17;
                    str2 = nameIntial;
                    j11 = 0;
                } else {
                    str = null;
                    charSequence = null;
                }
                i15 = 0;
                i10 = i17;
                str2 = nameIntial;
                j11 = 0;
            } else {
                spannableName = null;
                str4 = null;
            }
            i11 = 0;
            j13 = j10 & 129;
            if (j13 != 0) {
                if (item != null) {
                    str5 = item.getmImageUrl();
                    cta = item.getCta();
                    str6 = item.getmImageUrl();
                    itemSubtitle = item.getItemSubtitle();
                } else {
                    str5 = null;
                    cta = null;
                    str6 = null;
                    itemSubtitle = null;
                }
                zIsEmpty = TextUtils.isEmpty(str5);
                zIsEmpty3 = TextUtils.isEmpty(str6);
                zIsEmpty4 = TextUtils.isEmpty(itemSubtitle);
                if (j13 != 0) {
                    if (zIsEmpty) {
                        j10 |= 524288;
                    } else {
                        j10 |= 262144;
                    }
                }
                if (cta != null) {
                    label = cta.getLabel();
                } else {
                    label = null;
                }
                z10 = !zIsEmpty4;
                zIsEmpty5 = TextUtils.isEmpty(label);
                if ((j10 & 129) != 0) {
                    if (zIsEmpty3) {
                        j18 = 2048;
                    } else {
                        j18 = 1024;
                    }
                    j10 |= j18;
                }
                if ((j10 & 129) != 0) {
                    if (zIsEmpty4) {
                        j17 = 33587200;
                    } else {
                        j17 = 16793600;
                    }
                    j10 |= j17;
                }
                if (zIsEmpty3) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                if (zIsEmpty4) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                if ((j10 & 129) != 0) {
                    if (zIsEmpty5) {
                        j16 = 8192;
                    } else {
                        j16 = 4096;
                    }
                    j10 |= j16;
                }
                if (zIsEmpty5) {
                    i14 = 0;
                } else {
                    i14 = 8;
                }
            } else {
                label = null;
                itemSubtitle = null;
                zIsEmpty = false;
                z10 = false;
                i12 = 0;
                i13 = 0;
                i14 = 0;
            }
            if ((j10 & 193) != 0) {
                if (item != null) {
                    spannableTitle = item.getSpannableTitle();
                    str = item.getmTitle();
                } else {
                    str = null;
                    spannableTitle = null;
                }
                j14 = j10 & 129;
                if (j14 != 0) {
                    zIsEmpty2 = TextUtils.isEmpty(str);
                    if (j14 != 0) {
                        if (zIsEmpty2) {
                            j15 = 8388608;
                        } else {
                            j15 = 4194304;
                        }
                        j10 |= j15;
                    }
                    if (zIsEmpty2) {
                        i18 = 0;
                    } else {
                        i18 = 8;
                    }
                    spannableName = spannableName;
                    str4 = str4;
                    i14 = i14;
                    charSequence = spannableTitle;
                    i15 = i18;
                } else {
                    charSequence = spannableTitle;
                }
                i10 = i17;
                str2 = nameIntial;
                j11 = 0;
            } else {
                str = null;
                charSequence = null;
            }
            i15 = 0;
            i10 = i17;
            str2 = nameIntial;
            j11 = 0;
        } else {
            j11 = 0;
            j21 = 524288;
            j22 = 145;
            j23 = 129;
            str = null;
            str2 = null;
            str3 = null;
            label = null;
            itemSubtitle = null;
            spannableName = null;
            str4 = null;
            charSequence = null;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            zIsEmpty = false;
            z10 = false;
        }
        Context context = ((j10 & 137) == j11 || clickableRVChildViewHolder == null) ? null : clickableRVChildViewHolder.getContext();
        long j25 = j10 & j23;
        if (j25 != j11) {
            str7 = z10 ? itemSubtitle : "";
        }
        long j26 = j10;
        String str8 = str7;
        boolean z11 = (j26 & j21) != j11 ? !TextUtils.isEmpty(str2) : false;
        if (j25 != j11) {
            if (!zIsEmpty) {
                z11 = false;
            }
            if (j25 != j11) {
                j12 = j26 | (z11 ? 131072L : 65536L);
            } else {
                j12 = j26;
            }
            j26 = j12;
            i16 = z11 ? 0 : 8;
        } else {
            i16 = 0;
        }
        if ((j26 & j23) != j11) {
            this.imgAltIcon.setVisibility(i10);
            this.imgIcon.setVisibility(i12);
            this.popularSearchItemText.setVisibility(i11);
            cozkde5.XbU7b.osx7Pl0E(this.searchItemSubtitle, str8);
            this.searchItemSubtitle.setVisibility(i13);
            this.searchItemTitle.setVisibility(i15);
            this.textView.setVisibility(i16);
            cozkde5.XbU7b.osx7Pl0E(this.tvCta, label);
            this.tvCta.setVisibility(i14);
        }
        if ((j26 & j22) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.imgAltIcon, str3, 0, false, false, 0, null, false, customAction, false);
        }
        if ((j26 & 144) != j11) {
            CommonTextBindings.setTitleTextTheme(this.popularSearchItemText, customAction);
            CommonTextBindings.setSubtitleTextTheme(this.searchItemSubtitle, customAction);
            CommonTextBindings.setTitleTextTheme(this.searchItemTitle, customAction);
            CommonTextBindings.setCtaTextTheme(this.tvCta, customAction);
        }
        if ((j26 & 161) != j11) {
            CommonTextBindings.setSfHighlightText(this.popularSearchItemText, spannableName, str4);
        }
        if ((j26 & 128) != j11) {
            this.rlCta.setOnClickListener(this.mCallback38);
            this.searchItemTextContainer.setOnClickListener(this.mCallback37);
        }
        if ((j26 & 193) != j11) {
            CommonTextBindings.setSfHighlightText(this.searchItemTitle, charSequence, str);
        }
        if ((j26 & 137) != j11) {
            RecoWidgetViewBindings.setUserInitalBG(this.textView, str2, context);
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

    @Override // net.one97.storefront.databinding.LayoutLineLinkDisplayItemBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutLineLinkDisplayItemBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutLineLinkDisplayItemBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LayoutLineLinkDisplayItemBinding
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
        if (BR.view == i10) {
            setView((net.one97.storefront.modal.sfcommon.View) obj);
            return true;
        }
        if (BR.position == i10) {
            setPosition((Integer) obj);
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

    @Override // net.one97.storefront.databinding.LayoutLineLinkDisplayItemBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.mView = view;
    }

    private LayoutLineLinkDisplayItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SFBaseImageView) objArr[12], (SFBaseImageView) objArr[11], (SFBaseImageView) objArr[5], (SFBaseImageView) objArr[1], (FrameLayout) objArr[9], (SFRobotoTextView) objArr[3], (RelativeLayout) objArr[7], (RelativeLayout) objArr[10], (TextView) objArr[6], (RelativeLayout) objArr[0], (TextView) objArr[4], (TextView) objArr[2], (AppCompatTextView) objArr[8]);
        this.mDirtyFlags = -1L;
        this.imgAltIcon.setTag(null);
        this.imgIcon.setTag(null);
        this.popularSearchItemText.setTag(null);
        this.rlCta.setTag(null);
        this.searchItemSubtitle.setTag(null);
        this.searchItemTextContainer.setTag(null);
        this.searchItemTitle.setTag(null);
        this.textView.setTag(null);
        this.tvCta.setTag(null);
        setRootTag(view);
        this.mCallback37 = new OnClickListener(this, 1);
        this.mCallback38 = new OnClickListener(this, 2);
        invalidateAll();
    }
}
