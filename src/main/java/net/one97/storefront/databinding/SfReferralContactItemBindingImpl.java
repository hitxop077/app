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
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.generated.callback.OnClickListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.RecoWidgetViewBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SfReferralContactItemBindingImpl extends SfReferralContactItemBinding implements OnClickListener.Listener {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback61;
    private final View.OnClickListener mCallback62;
    private final View.OnClickListener mCallback63;
    private final View.OnClickListener mCallback64;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.iv_referred, 5);
    }

    public SfReferralContactItemBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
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
        if (i10 == 2) {
            ClickableRVChildViewHolder clickableRVChildViewHolder2 = this.mHandler;
            Item item2 = this.mItem;
            Integer num2 = this.mPosition;
            if (clickableRVChildViewHolder2 != null) {
                clickableRVChildViewHolder2.handleDeepLink(item2, num2.intValue());
                return;
            }
            return;
        }
        if (i10 == 3) {
            ClickableRVChildViewHolder clickableRVChildViewHolder3 = this.mHandler;
            Item item3 = this.mItem;
            Integer num3 = this.mPosition;
            if (clickableRVChildViewHolder3 != null) {
                clickableRVChildViewHolder3.handleDeepLink(item3, num3.intValue());
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        ClickableRVChildViewHolder clickableRVChildViewHolder4 = this.mHandler;
        Item item4 = this.mItem;
        Integer num4 = this.mPosition;
        if (clickableRVChildViewHolder4 != null) {
            clickableRVChildViewHolder4.handleDeepLink(item4, num4.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0157  */
    /* JADX WARN: Code duplicated, block: B:105:0x0167  */
    /* JADX WARN: Code duplicated, block: B:107:0x016d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0181  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0100  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105 A[PHI: r2 r17
  0x0105: PHI (r2v3 long) = (r2v2 long), (r2v10 long) binds: [B:67:0x00e4, B:79:0x00fe] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r17v1 java.lang.String) = (r17v0 java.lang.String), (r17v11 java.lang.String) binds: [B:67:0x00e4, B:79:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0111  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0117  */
    /* JADX WARN: Code duplicated, block: B:92:0x011d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:98:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x014f  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String nameIntial;
        String str;
        int i10;
        boolean zIsEmpty;
        boolean z10;
        boolean zIsEmpty2;
        Context context;
        String str2;
        boolean zIsEmpty3;
        boolean z11;
        long j11;
        int i11;
        String str3;
        long j12;
        int i12;
        long j13;
        long j14;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Item item = this.mItem;
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.mHandler;
        String str4 = null;
        int i13 = 0;
        if ((105 & j10) != 0) {
            long j15 = j10 & 65;
            if (j15 != 0) {
                zIsEmpty = TextUtils.isEmpty(item != null ? item.getmImageUrl() : null);
                if (j15 != 0) {
                    j10 |= zIsEmpty ? 20480L : 10240L;
                }
                i10 = zIsEmpty ? 4 : 0;
            } else {
                i10 = 0;
                zIsEmpty = false;
            }
            nameIntial = ((j10 & 73) == 0 || item == null) ? null : item.getNameIntial();
            long j16 = j10 & 97;
            if (j16 != 0) {
                str = item != null ? item.getmName() : null;
                zIsEmpty2 = TextUtils.isEmpty(str);
                if (j16 != 0) {
                    j10 = zIsEmpty2 ? j10 | 65536 : j10 | 32768;
                }
                z10 = !zIsEmpty2;
                if ((j10 & 97) != 0) {
                    j10 |= !zIsEmpty2 ? 256L : 128L;
                }
            } else {
                str = null;
                z10 = false;
            }
            if ((j10 & 73) != 0 || clickableRVChildViewHolder == null) {
                context = null;
            } else {
                context = clickableRVChildViewHolder.getContext();
            }
            if ((j10 & 65664) != 0) {
                if (item != null) {
                    str2 = item.getmTitle();
                } else {
                    str2 = null;
                }
                if ((65536 & j10) != 0) {
                    zIsEmpty3 = TextUtils.isEmpty(str2);
                }
                if ((j10 & 4096) != 0) {
                    z11 = !TextUtils.isEmpty(nameIntial);
                } else {
                    z11 = false;
                }
                j11 = j10 & 97;
                if (j11 == 0) {
                    i11 = 0;
                } else {
                    if (z10) {
                        str4 = str;
                    } else {
                        str4 = str2;
                    }
                    if (!zIsEmpty2) {
                        zIsEmpty3 = false;
                    }
                    if (j11 != 0) {
                        if (zIsEmpty3) {
                            j14 = 1024;
                        } else {
                            j14 = 512;
                        }
                        j10 |= j14;
                    }
                    if (zIsEmpty3) {
                        i11 = 8;
                    } else {
                        i11 = 0;
                    }
                }
                str3 = str4;
                j12 = j10 & 65;
                if (j12 != 0) {
                    if (!zIsEmpty) {
                        z11 = false;
                    }
                    if (j12 != 0) {
                        if (z11) {
                            j13 = 262144;
                        } else {
                            j13 = 131072;
                        }
                        j10 |= j13;
                    }
                    if (!z11) {
                        i13 = 4;
                    }
                }
                i12 = i13;
                if ((j10 & 64) != 0) {
                    this.ctaTv.setOnClickListener(this.mCallback64);
                    this.ivImage.setOnClickListener(this.mCallback62);
                    this.mboundView0.setOnClickListener(this.mCallback61);
                    this.tvUserInital.setOnClickListener(this.mCallback63);
                }
                if ((j10 & 65) != r4) {
                    this.ivImage.setVisibility(i10);
                    this.tvUserInital.setVisibility(i12);
                }
                if ((j10 & 97) != r4) {
                    if (VI3TfJlk.getBuildSdkInt() >= 4) {
                        this.mboundView0.setContentDescription(str3);
                    }
                    cozkde5.XbU7b.osx7Pl0E(this.tvName, str3);
                    this.tvName.setVisibility(i11);
                }
                if ((j10 & 73) != 0) {
                    RecoWidgetViewBindings.setUserInitalBG(this.tvUserInital, nameIntial, context);
                }
            }
            str2 = null;
            zIsEmpty3 = false;
            if ((j10 & 4096) != 0) {
                z11 = !TextUtils.isEmpty(nameIntial);
            } else {
                z11 = false;
            }
            j11 = j10 & 97;
            if (j11 == 0) {
                i11 = 0;
            } else {
                if (z10) {
                    str4 = str;
                } else {
                    str4 = str2;
                }
                if (!zIsEmpty2) {
                    zIsEmpty3 = false;
                }
                if (j11 != 0) {
                    if (zIsEmpty3) {
                        j14 = 1024;
                    } else {
                        j14 = 512;
                    }
                    j10 |= j14;
                }
                if (zIsEmpty3) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
            }
            str3 = str4;
            j12 = j10 & 65;
            if (j12 != 0) {
                if (!zIsEmpty) {
                    z11 = false;
                }
                if (j12 != 0) {
                    if (z11) {
                        j13 = 262144;
                    } else {
                        j13 = 131072;
                    }
                    j10 |= j13;
                }
                if (!z11) {
                    i13 = 4;
                }
            }
            i12 = i13;
            if ((j10 & 64) != 0) {
                this.ctaTv.setOnClickListener(this.mCallback64);
                this.ivImage.setOnClickListener(this.mCallback62);
                this.mboundView0.setOnClickListener(this.mCallback61);
                this.tvUserInital.setOnClickListener(this.mCallback63);
            }
            if ((j10 & 65) != r4) {
                this.ivImage.setVisibility(i10);
                this.tvUserInital.setVisibility(i12);
            }
            if ((j10 & 97) != r4) {
                if (VI3TfJlk.getBuildSdkInt() >= 4) {
                    this.mboundView0.setContentDescription(str3);
                }
                cozkde5.XbU7b.osx7Pl0E(this.tvName, str3);
                this.tvName.setVisibility(i11);
            }
            if ((j10 & 73) != 0) {
                RecoWidgetViewBindings.setUserInitalBG(this.tvUserInital, nameIntial, context);
            }
        }
        nameIntial = null;
        str = null;
        i10 = 0;
        zIsEmpty = false;
        z10 = false;
        zIsEmpty2 = z10;
        if ((j10 & 73) != 0) {
            context = null;
        } else {
            context = null;
        }
        if ((j10 & 65664) != 0) {
            if (item != null) {
                str2 = item.getmTitle();
            } else {
                str2 = null;
            }
            if ((65536 & j10) != 0) {
                zIsEmpty3 = TextUtils.isEmpty(str2);
            }
            if ((j10 & 4096) != 0) {
                z11 = !TextUtils.isEmpty(nameIntial);
            } else {
                z11 = false;
            }
            j11 = j10 & 97;
            if (j11 == 0) {
                i11 = 0;
            } else {
                if (z10) {
                    str4 = str;
                } else {
                    str4 = str2;
                }
                if (!zIsEmpty2) {
                    zIsEmpty3 = false;
                }
                if (j11 != 0) {
                    if (zIsEmpty3) {
                        j14 = 1024;
                    } else {
                        j14 = 512;
                    }
                    j10 |= j14;
                }
                if (zIsEmpty3) {
                    i11 = 8;
                } else {
                    i11 = 0;
                }
            }
            str3 = str4;
            j12 = j10 & 65;
            if (j12 != 0) {
                if (!zIsEmpty) {
                    z11 = false;
                }
                if (j12 != 0) {
                    if (z11) {
                        j13 = 262144;
                    } else {
                        j13 = 131072;
                    }
                    j10 |= j13;
                }
                if (!z11) {
                    i13 = 4;
                }
            }
            i12 = i13;
            if ((j10 & 64) != 0) {
                this.ctaTv.setOnClickListener(this.mCallback64);
                this.ivImage.setOnClickListener(this.mCallback62);
                this.mboundView0.setOnClickListener(this.mCallback61);
                this.tvUserInital.setOnClickListener(this.mCallback63);
            }
            if ((j10 & 65) != r4) {
                this.ivImage.setVisibility(i10);
                this.tvUserInital.setVisibility(i12);
            }
            if ((j10 & 97) != r4) {
                if (VI3TfJlk.getBuildSdkInt() >= 4) {
                    this.mboundView0.setContentDescription(str3);
                }
                cozkde5.XbU7b.osx7Pl0E(this.tvName, str3);
                this.tvName.setVisibility(i11);
            }
            if ((j10 & 73) != 0) {
                RecoWidgetViewBindings.setUserInitalBG(this.tvUserInital, nameIntial, context);
            }
        }
        str2 = null;
        zIsEmpty3 = false;
        if ((j10 & 4096) != 0) {
            z11 = !TextUtils.isEmpty(nameIntial);
        } else {
            z11 = false;
        }
        j11 = j10 & 97;
        if (j11 == 0) {
            i11 = 0;
        } else {
            if (z10) {
                str4 = str;
            } else {
                str4 = str2;
            }
            if (!zIsEmpty2) {
                zIsEmpty3 = false;
            }
            if (j11 != 0) {
                if (zIsEmpty3) {
                    j14 = 1024;
                } else {
                    j14 = 512;
                }
                j10 |= j14;
            }
            if (zIsEmpty3) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        }
        str3 = str4;
        j12 = j10 & 65;
        if (j12 != 0) {
            if (!zIsEmpty) {
                z11 = false;
            }
            if (j12 != 0) {
                if (z11) {
                    j13 = 262144;
                } else {
                    j13 = 131072;
                }
                j10 |= j13;
            }
            if (!z11) {
                i13 = 4;
            }
        }
        i12 = i13;
        if ((j10 & 64) != 0) {
            this.ctaTv.setOnClickListener(this.mCallback64);
            this.ivImage.setOnClickListener(this.mCallback62);
            this.mboundView0.setOnClickListener(this.mCallback61);
            this.tvUserInital.setOnClickListener(this.mCallback63);
        }
        if ((j10 & 65) != r4) {
            this.ivImage.setVisibility(i10);
            this.tvUserInital.setVisibility(i12);
        }
        if ((j10 & 97) != r4) {
            if (VI3TfJlk.getBuildSdkInt() >= 4) {
                this.mboundView0.setContentDescription(str3);
            }
            cozkde5.XbU7b.osx7Pl0E(this.tvName, str3);
            this.tvName.setVisibility(i11);
        }
        if ((j10 & 73) != 0) {
            RecoWidgetViewBindings.setUserInitalBG(this.tvUserInital, nameIntial, context);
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
        if (i10 == 0) {
            return onChangeItem((Item) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.SfReferralContactItemBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
    }

    @Override // net.one97.storefront.databinding.SfReferralContactItemBinding
    public void setHandler(ClickableRVChildViewHolder clickableRVChildViewHolder) {
        this.mHandler = clickableRVChildViewHolder;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfReferralContactItemBinding
    public void setItem(Item item) {
        updateRegistration(0, item);
        this.mItem = item;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.SfReferralContactItemBinding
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
        if (BR.position == i10) {
            setPosition((Integer) obj);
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
        if (BR.view != i10) {
            return false;
        }
        setView((net.one97.storefront.modal.sfcommon.View) obj);
        return true;
    }

    @Override // net.one97.storefront.databinding.SfReferralContactItemBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        this.mView = view;
    }

    private SfReferralContactItemBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (SFRobotoTextView) objArr[4], (SFBaseImageView) objArr[1], (SFBaseImageView) objArr[5], (SFRobotoTextView) objArr[3], (AppCompatTextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.ctaTv.setTag(null);
        this.ivImage.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvName.setTag(null);
        this.tvUserInital.setTag(null);
        setRootTag(view);
        this.mCallback64 = new OnClickListener(this, 4);
        this.mCallback62 = new OnClickListener(this, 2);
        this.mCallback63 = new OnClickListener(this, 3);
        this.mCallback61 = new OnClickListener(this, 1);
        invalidateAll();
    }
}
