package com.paytmbank.walletnew;

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.walletnew.utilitycommon.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class U0 extends T0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3133x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SparseIntArray f3134y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f3135w;

    static {
        androidx.databinding.VI3TfJlk.HicDZW hicDZW = new androidx.databinding.VI3TfJlk.HicDZW(21);
        f3133x = hicDZW;
        hicDZW.eszJ2B0a(1, new String[]{"am_freeze_type_card"}, new int[]{8}, new int[]{UpCEL.am_freeze_type_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3134y = sparseIntArray;
        sparseIntArray.put(IN53Wicu.layout_dummy_shiffer, 5);
        sparseIntArray.put(IN53Wicu.expanded_balance, 6);
        sparseIntArray.put(IN53Wicu.vpa_detail_banner, 7);
        sparseIntArray.put(IN53Wicu.head_container_card_inner, 9);
        sparseIntArray.put(IN53Wicu.expiry_strip, 10);
        sparseIntArray.put(IN53Wicu.head_container, 11);
        sparseIntArray.put(IN53Wicu.tv_addmoney, 12);
        sparseIntArray.put(IN53Wicu.freeze_type_text, 13);
        sparseIntArray.put(IN53Wicu.low_balance_tag_text, 14);
        sparseIntArray.put(IN53Wicu.tv_total_balance, 15);
        sparseIntArray.put(IN53Wicu.wallet_bal_layout, 16);
        sparseIntArray.put(IN53Wicu.wallet_image, 17);
        sparseIntArray.put(IN53Wicu.bal_barier, 18);
        sparseIntArray.put(IN53Wicu.top_ctas_container, 19);
        sparseIntArray.put(IN53Wicu.shadow_overlay_one, 20);
    }

    public U0(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 21, f3133x, f3134y));
    }

    @Override // com.paytmbank.walletnew.T0
    public void a(x0 x0Var) {
        this.f3054v = x0Var;
        synchronized (this) {
            this.f3135w |= 16;
        }
        notifyPropertyChanged(W6mYC.eLbhX59K);
        super.requestRebind();
    }

    public final boolean b(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3135w |= 2;
        }
        return true;
    }

    public final boolean c(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3135w |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00cc A[PHI: r2
  0x00cc: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:55:0x00b9, B:64:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        SpannableStringBuilder spannableStringBuilder;
        int iSafeUnbox;
        int iSafeUnbox2;
        boolean z10;
        boolean z11;
        int i10;
        synchronized (this) {
            j10 = this.f3135w;
            this.f3135w = 0L;
        }
        x0 x0Var = this.f3054v;
        if ((59 & j10) != 0) {
            if ((j10 & 49) != 0) {
                androidx.databinding.JQAVH jqavhSgsBv = x0Var != null ? x0Var.sgsBv() : null;
                updateRegistration(0, jqavhSgsBv);
                iSafeUnbox2 = androidx.databinding.VI3TfJlk.safeUnbox(jqavhSgsBv != null ? (Integer) jqavhSgsBv.get() : null);
            } else {
                iSafeUnbox2 = 0;
            }
            long j11 = j10 & 50;
            if (j11 != 0) {
                androidx.databinding.JQAVH jqavhRJf1uA1G = x0Var != null ? x0Var.rJf1uA1G() : null;
                updateRegistration(1, jqavhRJf1uA1G);
                spannableStringBuilder = jqavhRJf1uA1G != null ? (SpannableStringBuilder) jqavhRJf1uA1G.get() : null;
                z10 = spannableStringBuilder != null;
                if (j11 != 0) {
                    j10 = z10 ? j10 | 512 : j10 | 256;
                }
            } else {
                spannableStringBuilder = null;
                z10 = false;
            }
            if ((j10 & 56) != 0) {
                androidx.databinding.JQAVH jqavhLRish = x0Var != null ? x0Var.lRish() : null;
                updateRegistration(3, jqavhLRish);
                iSafeUnbox = androidx.databinding.VI3TfJlk.safeUnbox(jqavhLRish != null ? (Integer) jqavhLRish.get() : null);
            } else {
                iSafeUnbox = 0;
            }
        } else {
            spannableStringBuilder = null;
            iSafeUnbox = 0;
            iSafeUnbox2 = 0;
            z10 = false;
        }
        if ((512 & j10) != 0) {
            z11 = !(spannableStringBuilder != null ? spannableStringBuilder.equals("") : false);
        } else {
            z11 = false;
        }
        long j12 = j10 & 50;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (!z10) {
                z11 = false;
            }
            if (j12 != 0) {
                j10 |= z11 ? 128L : 64L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        if ((56 & j10) != 0) {
            this.f3034b.setVisibility(iSafeUnbox);
        }
        if ((j10 & 49) != 0 && androidx.databinding.VI3TfJlk.getBuildSdkInt() >= 11) {
            this.f3041i.setRotation(iSafeUnbox2);
        }
        if ((j10 & 50) != 0) {
            this.f3041i.setVisibility(i10);
            cozkde5.XbU7b.osx7Pl0E(this.f3049q, spannableStringBuilder);
            this.f3049q.setVisibility(i10);
        }
        androidx.databinding.VI3TfJlk.executeBindingsOn(this.f3036d);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.f3135w != 0) {
                    return true;
                }
                return this.f3036d.hasPendingBindings();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3135w = 32L;
        }
        this.f3036d.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return c((androidx.databinding.JQAVH) obj, i11);
        }
        if (i10 == 1) {
            return b((androidx.databinding.JQAVH) obj, i11);
        }
        if (i10 == 2) {
            return a((H0) obj, i11);
        }
        if (i10 != 3) {
            return false;
        }
        return a((androidx.databinding.JQAVH) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public void setLifecycleOwner(androidx.lifecycle.RkdvoZ rkdvoZ) {
        super.setLifecycleOwner(rkdvoZ);
        this.f3036d.setLifecycleOwner(rkdvoZ);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (W6mYC.eLbhX59K != i10) {
            return false;
        }
        a((x0) obj);
        return true;
    }

    public U0(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 4, (Barrier) objArr[18], (View) objArr[6], (TextView) objArr[10], (H0) objArr[8], (TextView) objArr[13], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[9], (ImageView) objArr[4], (View) objArr[5], (TextView) objArr[14], (ConstraintLayout) objArr[1], (View) objArr[20], (LinearLayout) objArr[19], (TextView) objArr[12], (TextView) objArr[15], (TextView) objArr[3], (View) objArr[7], (ConstraintLayout) objArr[16], (ShimmerFrameLayout) objArr[2], (ImageView) objArr[17]);
        this.f3135w = -1L;
        setContainedBinding(this.f3036d);
        this.f3039g.setTag(null);
        this.f3041i.setTag(null);
        this.f3044l.setTag(null);
        this.f3049q.setTag(null);
        this.f3052t.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(H0 h10, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3135w |= 4;
        }
        return true;
    }

    public final boolean a(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3135w |= 8;
        }
        return true;
    }
}
