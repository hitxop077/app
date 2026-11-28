package net.one97.storefront.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.recyclerview.widget.RecyclerView;
import cozkde5.W7Cnq5;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewbindings.CommonAccessibilityBindings;
import net.one97.storefront.view.viewbindings.CommonTextBindings;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LytComboTiBindingImpl extends LytComboTiBinding {
    private static final VI3TfJlk.HicDZW sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.recyclerview, 5);
    }

    public LytComboTiBindingImpl(XbU7b xbU7b, View view) {
        this(xbU7b, view, VI3TfJlk.mapBindings(xbU7b, view, 6, sIncludes, sViewsWithIds));
    }

    private boolean onChangeView(net.one97.storefront.modal.sfcommon.View view, int i10) {
        if (i10 == BR._all) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i10 != BR.title) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00b0 A[PHI: r2
  0x00b0: PHI (r2v15 long) = (r2v14 long), (r2v16 long) binds: [B:48:0x009b, B:54:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        String str;
        String imageUrl;
        int i10;
        int i11;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        boolean z10;
        boolean zIsEmpty3;
        boolean z11;
        long j12;
        int i12;
        ViewTab viewTab;
        synchronized (this) {
            j10 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CustomAction customAction = this.mCustomAction;
        net.one97.storefront.modal.sfcommon.View view = this.mView;
        String title = null;
        int i13 = 0;
        float dimension = 0.0f;
        if ((29 & j10) != 0) {
            if (view != null) {
                viewTab = view.getViewTab();
                imageUrl = view.getImageUrl();
            } else {
                viewTab = null;
                imageUrl = null;
            }
            String imageUrl2 = viewTab != null ? viewTab.getImageUrl() : null;
            long j13 = j10 & 25;
            if (j13 != 0) {
                zIsEmpty2 = TextUtils.isEmpty(imageUrl2);
                if (j13 != 0) {
                    j10 |= zIsEmpty2 ? 256L : 128L;
                }
                long j14 = j10 & 17;
                if (j14 != 0) {
                    if (j14 != 0) {
                        j10 |= !zIsEmpty2 ? 16448L : 8224L;
                    }
                    j11 = 0;
                    dimension = this.title.getResources().getDimension(!zIsEmpty2 ? R.dimen.dimen_58dp : R.dimen.dimen_8dp);
                    if (zIsEmpty2) {
                        i10 = 8;
                    }
                } else {
                    j11 = 0;
                }
                i10 = 0;
            } else {
                j11 = 0;
                i10 = 0;
                zIsEmpty2 = false;
            }
            long j15 = j10 & 25;
            if (j15 != j11) {
                zIsEmpty = TextUtils.isEmpty(imageUrl);
                if (j15 != j11) {
                    j10 = zIsEmpty ? j10 | 4096 : j10 | 2048;
                }
                long j16 = j10 & 17;
                if (j16 == j11) {
                    i11 = 0;
                } else {
                    if (j16 != j11) {
                        j10 |= !zIsEmpty ? 262144L : 131072L;
                    }
                    if (zIsEmpty) {
                        i11 = 8;
                    } else {
                        i11 = 0;
                    }
                }
            } else {
                i11 = 0;
                zIsEmpty = false;
            }
            if ((j10 & 25) != j11 && view != null) {
                title = view.getTitle();
            }
            str = imageUrl2;
        } else {
            j11 = 0;
            str = null;
            imageUrl = null;
            i10 = 0;
            i11 = 0;
            zIsEmpty = false;
            zIsEmpty2 = false;
        }
        float f10 = dimension;
        long j17 = j10 & 25;
        if (j17 != j11) {
            z10 = zIsEmpty2 ? zIsEmpty : false;
            if (j17 != j11) {
                j10 = z10 ? j10 | 65536 : j10 | 32768;
            }
        } else {
            z10 = false;
        }
        if ((j10 & 4096) != j11) {
            zIsEmpty3 = TextUtils.isEmpty(title);
            z11 = !zIsEmpty3;
        } else {
            zIsEmpty3 = false;
            z11 = false;
        }
        long j18 = j10 & 25;
        if (j18 != j11) {
            if (!zIsEmpty) {
                z11 = false;
            }
            if (j18 != j11) {
                j10 |= z11 ? 1048576L : 524288L;
            }
            i12 = z11 ? 0 : 8;
            j12 = 17;
        } else {
            j12 = 17;
            i12 = 0;
        }
        if ((j10 & 65536) != j11) {
            zIsEmpty3 = TextUtils.isEmpty(title);
        }
        long j19 = j10 & 25;
        if (j19 != j11) {
            if (!z10) {
                zIsEmpty3 = false;
            }
            if (j19 != j11) {
                j10 |= zIsEmpty3 ? 1024L : 512L;
            }
            i13 = zIsEmpty3 ? 8 : 0;
        }
        if ((j10 & 25) != j11) {
            this.helperView.setVisibility(i13);
            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(this.mboundView0, view, title);
            cozkde5.XbU7b.osx7Pl0E(this.title, title);
            this.title.setVisibility(i12);
        }
        if ((j10 & j12) != j11) {
            this.subtitleImage.setVisibility(i10);
            W7Cnq5.zDWsfFRp(this.title, f10);
            this.titleImage.setVisibility(i11);
        }
        if ((21 & j10) != j11) {
            ClickableRVChildViewHolder.setImageUrl(this.subtitleImage, str, 0, false, false, 0, null, false, customAction, true);
            ClickableRVChildViewHolder.setImageUrl(this.titleImage, imageUrl, 0, false, false, 0, null, false, customAction, true);
        }
        if ((j10 & 20) != j11) {
            CommonTextBindings.setTitleTextTheme(this.title, customAction);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 != 0) {
            return false;
        }
        return onChangeView((net.one97.storefront.modal.sfcommon.View) obj, i11);
    }

    @Override // net.one97.storefront.databinding.LytComboTiBinding
    public void setCustomAction(CustomAction customAction) {
        this.mCustomAction = customAction;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.customAction);
        super.requestRebind();
    }

    @Override // net.one97.storefront.databinding.LytComboTiBinding
    public void setPosition(Integer num) {
        this.mPosition = num;
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (BR.position == i10) {
            setPosition((Integer) obj);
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

    @Override // net.one97.storefront.databinding.LytComboTiBinding
    public void setView(net.one97.storefront.modal.sfcommon.View view) {
        updateRegistration(0, view);
        this.mView = view;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.view);
        super.requestRebind();
    }

    private LytComboTiBindingImpl(XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 1, (View) objArr[4], (RecyclerView) objArr[5], (SFBaseImageView) objArr[3], (TextView) objArr[2], (SFBaseImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.helperView.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        this.subtitleImage.setTag(null);
        this.title.setTag(null);
        this.titleImage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
