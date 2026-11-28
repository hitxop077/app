package net.one97.storefront.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import cozkde5.W7Cnq5;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFTextColor;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SfItemTiBindingImpl extends SfItemTiBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback14;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.dividerView, 8);
    }

    public SfItemTiBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 9, sIncludes, sViewsWithIds));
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
        if (i10 != BR.itemSubtitle) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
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

    /* JADX WARN: Code duplicated, block: B:101:0x014c  */
    /* JADX WARN: Code duplicated, block: B:102:0x014f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:105:0x0155  */
    /* JADX WARN: Code duplicated, block: B:108:0x0163  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x0107  */
    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0116  */
    /* JADX WARN: Code duplicated, block: B:85:0x011f  */
    /* JADX WARN: Code duplicated, block: B:88:0x012a  */
    /* JADX WARN: Code duplicated, block: B:89:0x012d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0133  */
    /* JADX WARN: Code duplicated, block: B:94:0x0138  */
    /* JADX WARN: Code duplicated, block: B:97:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0143  */
    /* JADX WARN: Code duplicated, block: B:99:0x0148  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        String str;
        int i10;
        String itemSubtitle;
        String str2;
        int i11;
        String str3;
        int i12;
        String parentImageUrl;
        boolean zIsEmpty;
        boolean z10;
        boolean z11;
        String str4;
        String mUrl;
        SFTextColor sFTextColor;
        SFTextColor sFTextColorCreateSfTextColorXML;
        Context context;
        boolean z12;
        int i13;
        long j13;
        int i14;
        int i15;
        int i16;
        String str5;
        int i17;
        Context context2;
        String str6;
        boolean z13;
        long j14;
        String str7;
        long j15;
        Item.LayoutData layoutData;
        String str8;
        boolean zIsEmpty2;
        long j16;
        boolean zIsEmpty3;
        long j17;
        long j18;
        boolean zIsEmpty4;
        boolean zIsEmpty5;
        long j19;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        Integer num = this.mPosition;
        SFItemRVViewHolder sFItemRVViewHolder = this.mHandler;
        CustomAction customAction = this.mCustomAction;
        long j20 = 16777216;
        float dimension = 0.0f;
        if ((127 & j10) != 0) {
            if ((j10 & 93) != 0) {
                str = item != null ? item.getmAltImageUrl() : null;
                long j21 = j10 & 81;
                if (j21 != 0) {
                    zIsEmpty = TextUtils.isEmpty(str);
                    if (j21 != 0) {
                        j10 |= zIsEmpty ? 65536L : 32768L;
                    }
                    if ((j10 & 65) != 0) {
                        j10 |= zIsEmpty ? 1048576L : 524288L;
                    }
                    j11 = 128;
                    if ((j10 & 65) != 0) {
                        dimension = this.title.getResources().getDimension(zIsEmpty ? R.dimen.dimen_0dp : R.dimen.dimen_6dp);
                    }
                } else {
                    j11 = 128;
                }
                j14 = j10 & 97;
                if (j14 != 0) {
                    if (item != null) {
                        itemSubtitle = item.getItemSubtitle();
                    } else {
                        itemSubtitle = null;
                    }
                    zIsEmpty5 = TextUtils.isEmpty(itemSubtitle);
                    if (j14 != 0) {
                        if (zIsEmpty5) {
                            j19 = 4194304;
                        } else {
                            j19 = 2097152;
                        }
                        j10 |= j19;
                    }
                    if (zIsEmpty5) {
                        i10 = 8;
                    } else {
                        i10 = 0;
                    }
                } else {
                    i10 = 0;
                    itemSubtitle = null;
                }
                if ((j10 & 77) != 0) {
                    if (item != null) {
                        parentImageUrl = item.getParentImageUrl();
                    } else {
                        parentImageUrl = null;
                    }
                    j18 = j10 & 65;
                    if (j18 != 0) {
                        zIsEmpty4 = TextUtils.isEmpty(parentImageUrl);
                        z10 = !zIsEmpty4;
                        if (j18 != 0) {
                            if (zIsEmpty4) {
                                j10 |= 8388608;
                            } else {
                                j10 |= 16777216;
                            }
                        }
                    }
                    if ((j10 & 81) != 0) {
                        if (item != null) {
                            str7 = item.getmTitle();
                        } else {
                            str7 = null;
                        }
                        zIsEmpty3 = TextUtils.isEmpty(str7);
                        if ((j10 & 32849) != 0) {
                            if (zIsEmpty3) {
                                j17 = 4096;
                            } else {
                                j17 = 2048;
                            }
                            j10 |= j17;
                        }
                        int i18 = zIsEmpty3 ? 8 : 0;
                        j15 = j10 & 65;
                        if (j15 != 0) {
                            if (item != null) {
                                str8 = item.getmName();
                                layoutData = item.mLayout;
                            } else {
                                layoutData = null;
                                str8 = null;
                            }
                            zIsEmpty2 = TextUtils.isEmpty(str8);
                            if (layoutData == null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (j15 != 0) {
                                if (zIsEmpty2) {
                                    j16 = 1024;
                                } else {
                                    j16 = 512;
                                }
                                j10 |= j16;
                            }
                            if ((j10 & 65) != 0) {
                                if (z11) {
                                    j10 |= 256;
                                } else {
                                    j10 |= j11;
                                }
                            }
                            if (layoutData != null) {
                                str2 = layoutData.mLabel;
                            } else {
                                str2 = null;
                            }
                            if (zIsEmpty2) {
                                i11 = 8;
                            } else {
                                i11 = 0;
                            }
                            str4 = str8;
                        } else {
                            j20 = 16777216;
                            str2 = null;
                            i11 = 0;
                            z11 = false;
                            str4 = null;
                        }
                        str3 = str7;
                        i12 = i18;
                        j12 = 77;
                    } else {
                        str7 = null;
                    }
                    j15 = j10 & 65;
                    if (j15 != 0) {
                        if (item != null) {
                            str8 = item.getmName();
                            layoutData = item.mLayout;
                        } else {
                            layoutData = null;
                            str8 = null;
                        }
                        zIsEmpty2 = TextUtils.isEmpty(str8);
                        if (layoutData == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (j15 != 0) {
                            if (zIsEmpty2) {
                                j16 = 1024;
                            } else {
                                j16 = 512;
                            }
                            j10 |= j16;
                        }
                        if ((j10 & 65) != 0) {
                            if (z11) {
                                j10 |= 256;
                            } else {
                                j10 |= j11;
                            }
                        }
                        if (layoutData != null) {
                            str2 = layoutData.mLabel;
                        } else {
                            str2 = null;
                        }
                        if (zIsEmpty2) {
                            i11 = 8;
                        } else {
                            i11 = 0;
                        }
                        str4 = str8;
                    } else {
                        j20 = 16777216;
                        str2 = null;
                        i11 = 0;
                        z11 = false;
                        str4 = null;
                    }
                    str3 = str7;
                    i12 = i18;
                    j12 = 77;
                } else {
                    parentImageUrl = null;
                }
                z10 = false;
                if ((j10 & 81) != 0) {
                    if (item != null) {
                        str7 = item.getmTitle();
                    } else {
                        str7 = null;
                    }
                    zIsEmpty3 = TextUtils.isEmpty(str7);
                    if ((j10 & 32849) != 0) {
                        if (zIsEmpty3) {
                            j17 = 4096;
                        } else {
                            j17 = 2048;
                        }
                        j10 |= j17;
                    }
                    if (zIsEmpty3) {
                    }
                    j15 = j10 & 65;
                    if (j15 != 0) {
                        if (item != null) {
                            str8 = item.getmName();
                            layoutData = item.mLayout;
                        } else {
                            layoutData = null;
                            str8 = null;
                        }
                        zIsEmpty2 = TextUtils.isEmpty(str8);
                        if (layoutData == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (j15 != 0) {
                            if (zIsEmpty2) {
                                j16 = 1024;
                            } else {
                                j16 = 512;
                            }
                            j10 |= j16;
                        }
                        if ((j10 & 65) != 0) {
                            if (z11) {
                                j10 |= 256;
                            } else {
                                j10 |= j11;
                            }
                        }
                        if (layoutData != null) {
                            str2 = layoutData.mLabel;
                        } else {
                            str2 = null;
                        }
                        if (zIsEmpty2) {
                            i11 = 8;
                        } else {
                            i11 = 0;
                        }
                        str4 = str8;
                    } else {
                        j20 = 16777216;
                        str2 = null;
                        i11 = 0;
                        z11 = false;
                        str4 = null;
                    }
                    str3 = str7;
                    i12 = i18;
                    j12 = 77;
                } else {
                    str7 = null;
                }
                j15 = j10 & 65;
                if (j15 != 0) {
                    if (item != null) {
                        str8 = item.getmName();
                        layoutData = item.mLayout;
                    } else {
                        layoutData = null;
                        str8 = null;
                    }
                    zIsEmpty2 = TextUtils.isEmpty(str8);
                    if (layoutData == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (j15 != 0) {
                        if (zIsEmpty2) {
                            j16 = 1024;
                        } else {
                            j16 = 512;
                        }
                        j10 |= j16;
                    }
                    if ((j10 & 65) != 0) {
                        if (z11) {
                            j10 |= 256;
                        } else {
                            j10 |= j11;
                        }
                    }
                    if (layoutData != null) {
                        str2 = layoutData.mLabel;
                    } else {
                        str2 = null;
                    }
                    if (zIsEmpty2) {
                        i11 = 8;
                    } else {
                        i11 = 0;
                    }
                    str4 = str8;
                } else {
                    j20 = 16777216;
                    str2 = null;
                    i11 = 0;
                    z11 = false;
                    str4 = null;
                }
                str3 = str7;
                i12 = i18;
                j12 = 77;
            } else {
                j11 = 128;
                str = null;
            }
            zIsEmpty = false;
            j14 = j10 & 97;
            if (j14 != 0) {
                if (item != null) {
                    itemSubtitle = item.getItemSubtitle();
                } else {
                    itemSubtitle = null;
                }
                zIsEmpty5 = TextUtils.isEmpty(itemSubtitle);
                if (j14 != 0) {
                    if (zIsEmpty5) {
                        j19 = 4194304;
                    } else {
                        j19 = 2097152;
                    }
                    j10 |= j19;
                }
                if (zIsEmpty5) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            } else {
                i10 = 0;
                itemSubtitle = null;
            }
            if ((j10 & 77) != 0) {
                if (item != null) {
                    parentImageUrl = item.getParentImageUrl();
                } else {
                    parentImageUrl = null;
                }
                j18 = j10 & 65;
                if (j18 != 0) {
                    zIsEmpty4 = TextUtils.isEmpty(parentImageUrl);
                    z10 = !zIsEmpty4;
                    if (j18 != 0) {
                        if (zIsEmpty4) {
                            j10 |= 16777216;
                        } else {
                            j10 |= 8388608;
                        }
                    }
                }
                if ((j10 & 81) != 0) {
                    if (item != null) {
                        str7 = item.getmTitle();
                    } else {
                        str7 = null;
                    }
                    zIsEmpty3 = TextUtils.isEmpty(str7);
                    if ((j10 & 32849) != 0) {
                        if (zIsEmpty3) {
                            j17 = 4096;
                        } else {
                            j17 = 2048;
                        }
                        j10 |= j17;
                    }
                    if (zIsEmpty3) {
                    }
                    j15 = j10 & 65;
                    if (j15 != 0) {
                        if (item != null) {
                            str8 = item.getmName();
                            layoutData = item.mLayout;
                        } else {
                            layoutData = null;
                            str8 = null;
                        }
                        zIsEmpty2 = TextUtils.isEmpty(str8);
                        if (layoutData == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (j15 != 0) {
                            if (zIsEmpty2) {
                                j16 = 1024;
                            } else {
                                j16 = 512;
                            }
                            j10 |= j16;
                        }
                        if ((j10 & 65) != 0) {
                            if (z11) {
                                j10 |= 256;
                            } else {
                                j10 |= j11;
                            }
                        }
                        if (layoutData != null) {
                            str2 = layoutData.mLabel;
                        } else {
                            str2 = null;
                        }
                        if (zIsEmpty2) {
                            i11 = 8;
                        } else {
                            i11 = 0;
                        }
                        str4 = str8;
                    } else {
                        j20 = 16777216;
                        str2 = null;
                        i11 = 0;
                        z11 = false;
                        str4 = null;
                    }
                    str3 = str7;
                    i12 = i18;
                    j12 = 77;
                } else {
                    str7 = null;
                }
                j15 = j10 & 65;
                if (j15 != 0) {
                    if (item != null) {
                        str8 = item.getmName();
                        layoutData = item.mLayout;
                    } else {
                        layoutData = null;
                        str8 = null;
                    }
                    zIsEmpty2 = TextUtils.isEmpty(str8);
                    if (layoutData == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (j15 != 0) {
                        if (zIsEmpty2) {
                            j16 = 1024;
                        } else {
                            j16 = 512;
                        }
                        j10 |= j16;
                    }
                    if ((j10 & 65) != 0) {
                        if (z11) {
                            j10 |= 256;
                        } else {
                            j10 |= j11;
                        }
                    }
                    if (layoutData != null) {
                        str2 = layoutData.mLabel;
                    } else {
                        str2 = null;
                    }
                    if (zIsEmpty2) {
                        i11 = 8;
                    } else {
                        i11 = 0;
                    }
                    str4 = str8;
                } else {
                    j20 = 16777216;
                    str2 = null;
                    i11 = 0;
                    z11 = false;
                    str4 = null;
                }
                str3 = str7;
                i12 = i18;
                j12 = 77;
            } else {
                parentImageUrl = null;
            }
            z10 = false;
            if ((j10 & 81) != 0) {
                if (item != null) {
                    str7 = item.getmTitle();
                } else {
                    str7 = null;
                }
                zIsEmpty3 = TextUtils.isEmpty(str7);
                if ((j10 & 32849) != 0) {
                    if (zIsEmpty3) {
                        j17 = 4096;
                    } else {
                        j17 = 2048;
                    }
                    j10 |= j17;
                }
                if (zIsEmpty3) {
                }
                j15 = j10 & 65;
                if (j15 != 0) {
                    if (item != null) {
                        str8 = item.getmName();
                        layoutData = item.mLayout;
                    } else {
                        layoutData = null;
                        str8 = null;
                    }
                    zIsEmpty2 = TextUtils.isEmpty(str8);
                    if (layoutData == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (j15 != 0) {
                        if (zIsEmpty2) {
                            j16 = 1024;
                        } else {
                            j16 = 512;
                        }
                        j10 |= j16;
                    }
                    if ((j10 & 65) != 0) {
                        if (z11) {
                            j10 |= 256;
                        } else {
                            j10 |= j11;
                        }
                    }
                    if (layoutData != null) {
                        str2 = layoutData.mLabel;
                    } else {
                        str2 = null;
                    }
                    if (zIsEmpty2) {
                        i11 = 8;
                    } else {
                        i11 = 0;
                    }
                    str4 = str8;
                } else {
                    j20 = 16777216;
                    str2 = null;
                    i11 = 0;
                    z11 = false;
                    str4 = null;
                }
                str3 = str7;
                i12 = i18;
                j12 = 77;
            } else {
                str7 = null;
            }
            j15 = j10 & 65;
            if (j15 != 0) {
                if (item != null) {
                    str8 = item.getmName();
                    layoutData = item.mLayout;
                } else {
                    layoutData = null;
                    str8 = null;
                }
                zIsEmpty2 = TextUtils.isEmpty(str8);
                if (layoutData == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (j15 != 0) {
                    if (zIsEmpty2) {
                        j16 = 1024;
                    } else {
                        j16 = 512;
                    }
                    j10 |= j16;
                }
                if ((j10 & 65) != 0) {
                    if (z11) {
                        j10 |= 256;
                    } else {
                        j10 |= j11;
                    }
                }
                if (layoutData != null) {
                    str2 = layoutData.mLabel;
                } else {
                    str2 = null;
                }
                if (zIsEmpty2) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
                str4 = str8;
            } else {
                j20 = 16777216;
                str2 = null;
                i11 = 0;
                z11 = false;
                str4 = null;
            }
            str3 = str7;
            i12 = i18;
            j12 = 77;
        } else {
            j20 = 16777216;
            j11 = 128;
            j12 = 77;
            dimension = 0.0f;
            str = null;
            i10 = 0;
            itemSubtitle = null;
            str2 = null;
            i11 = 0;
            str3 = null;
            i12 = 0;
            parentImageUrl = null;
            zIsEmpty = false;
            z10 = false;
            z11 = false;
            str4 = null;
        }
        int iSafeUnbox = (j10 & 67) != 0 ? VI3TfJlk.safeUnbox(num) : 0;
        if ((j10 & j12) != 0) {
            context = sFItemRVViewHolder != null ? sFItemRVViewHolder.getContext() : null;
            if ((j10 & 72) != 0) {
                SFTextColor sFTextColorCreateSfTextColorXML2 = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, VI3TfJlk.getColorFromResource(this.title, R.color.title_color_regular), null, customAction);
                mUrl = null;
                sFTextColorCreateSfTextColorXML = SFPaletteUtility.createSfTextColorXML(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, VI3TfJlk.getColorFromResource(this.subTitle, R.color.color_8A101010), null, customAction);
                sFTextColor = sFTextColorCreateSfTextColorXML2;
            } else {
                mUrl = null;
                sFTextColor = null;
                sFTextColorCreateSfTextColorXML = null;
            }
        } else {
            mUrl = null;
            sFTextColor = null;
            sFTextColorCreateSfTextColorXML = null;
            context = null;
        }
        boolean zIsEmpty6 = (j10 & j11) != 0 ? TextUtils.isEmpty(str2) : false;
        if ((j10 & j20) != 0) {
            if (item != null) {
                mUrl = item.getMUrl();
            }
            z12 = !TextUtils.isEmpty(mUrl);
        } else {
            z12 = false;
        }
        if ((j10 & 81) != 0) {
            i13 = zIsEmpty ? 8 : i12;
        } else {
            i13 = 0;
        }
        long j22 = j10 & 65;
        if (j22 != 0) {
            if (z11) {
                zIsEmpty6 = true;
            }
            if (!z10) {
                z12 = false;
            }
            if (j22 != 0) {
                j13 = j10 | (zIsEmpty6 ? 262144L : 131072L);
            } else {
                j13 = j10;
            }
            if ((j13 & 65) != 0) {
                j13 |= z12 ? 16384L : 8192L;
            }
            i14 = zIsEmpty6 ? 8 : 0;
            i15 = z12 ? 0 : 4;
        } else {
            j13 = j10;
            i14 = 0;
            i15 = 0;
        }
        if ((j13 & 64) != 0) {
            this.accRootLayout.setOnClickListener(this.mCallback14);
        }
        if ((j13 & 81) != 0) {
            this.altIcon.setVisibility(i13);
            cozkde5.XbU7b.osx7Pl0E(this.title, str3);
            this.title.setVisibility(i12);
        }
        if ((j13 & j12) != 0) {
            Context context3 = context;
            str6 = itemSubtitle;
            i17 = i11;
            i16 = i10;
            str5 = str2;
            context2 = context3;
            ClickableRVChildViewHolder.setImageUrl(this.altIcon, str, 0, false, false, 0, context2, false, customAction, false);
            ClickableRVChildViewHolder.setImageUrl(this.backArrow, parentImageUrl, 0, false, false, 0, context2, false, customAction, true);
        } else {
            i16 = i10;
            str5 = str2;
            i17 = i11;
            context2 = context;
            str6 = itemSubtitle;
        }
        if ((j13 & 65) != 0) {
            this.backArrow.setVisibility(i15);
            cozkde5.XbU7b.osx7Pl0E(this.name, str4);
            this.name.setVisibility(i17);
            W7Cnq5.ivfTYNl(this.title, dimension);
            cozkde5.XbU7b.osx7Pl0E(this.tvLabel, str5);
            this.tvLabel.setVisibility(i14);
        }
        if ((j13 & 69) != 0) {
            z13 = false;
            ClickableRVChildViewHolder.setImagePostMeasure(this.icon, item, 0, false, context2);
        } else {
            z13 = false;
        }
        if ((j13 & 67) != 0) {
            CommonAccessibilityBindings.setListContet(this.name, item, iSafeUnbox, z13);
            CommonAccessibilityBindings.setListContet(this.subTitle, item, iSafeUnbox, true);
        }
        if ((j13 & 97) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.subTitle, str6);
            this.subTitle.setVisibility(i16);
        }
        if ((j13 & 72) != 0) {
            SFPaletteUtility.setSfTextColorOnDataBinding(this.subTitle, sFTextColorCreateSfTextColorXML);
            SFPaletteUtility.setSfTextColorOnDataBinding(this.title, sFTextColor);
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

    @Override // net.one97.storefront.databinding.SfItemTiBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfItemTiBinding
    public void setHandler(SFItemRVViewHolder sFItemRVViewHolder) {
        this.mHandler = sFItemRVViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfItemTiBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfItemTiBinding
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
            setHandler((SFItemRVViewHolder) obj);
            return true;
        }
        if (BR.customAction != i10) {
            return false;
        }
        setCustomAction((CustomAction) obj);
        return true;
    }

    private SfItemTiBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (ConstraintLayout) objArr[0], (SFBaseImageView) objArr[4], (SFBaseImageView) objArr[7], (View) objArr[8], (SFBaseImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.accRootLayout.setTag(null);
        this.altIcon.setTag(null);
        this.backArrow.setTag(null);
        this.icon.setTag(null);
        this.name.setTag(null);
        this.subTitle.setTag(null);
        this.title.setTag(null);
        this.tvLabel.setTag(null);
        setRootTag(view);
        this.mCallback14 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
