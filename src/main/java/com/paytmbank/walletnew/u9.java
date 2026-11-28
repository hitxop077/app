package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class u9 extends t9 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3729i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseIntArray f3730j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RelativeLayout f3731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3732h;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3730j = sparseIntArray;
        sparseIntArray.put(IN53Wicu.crossIV, 3);
        sparseIntArray.put(IN53Wicu.iv_card_logo, 4);
        sparseIntArray.put(IN53Wicu.btn_proceed, 5);
    }

    public u9(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 6, f3729i, f3730j));
    }

    @Override // com.paytmbank.walletnew.t9
    public void a(Q2 q10) {
        this.f3728f = q10;
        synchronized (this) {
            this.f3732h |= 4;
        }
        notifyPropertyChanged(W6mYC.aXYSYCVY);
        super.requestRebind();
    }

    public final boolean b(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3732h |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.f3732h;
            this.f3732h = 0L;
        }
        Q2 q10 = this.f3728f;
        String str3 = null;
        if ((15 & j10) != 0) {
            if ((j10 & 13) == 0) {
                str2 = null;
            } else {
                androidx.databinding.JQAVH jqavh = q10 != null ? q10.njNibPNp : null;
                updateRegistration(0, jqavh);
                if (jqavh != null) {
                    str2 = (String) jqavh.get();
                } else {
                    str2 = null;
                }
            }
            if ((j10 & 14) != 0) {
                androidx.databinding.JQAVH jqavh2 = q10 != null ? q10.vo5p9AUA : null;
                updateRegistration(1, jqavh2);
                if (jqavh2 != null) {
                    str3 = (String) jqavh2.get();
                }
            }
            str = str3;
            str3 = str2;
        } else {
            str = null;
        }
        if ((13 & j10) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.f3726d, str3);
        }
        if ((j10 & 14) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.f3727e, str);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3732h != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3732h = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return b((androidx.databinding.JQAVH) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return a((androidx.databinding.JQAVH) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (W6mYC.aXYSYCVY != i10) {
            return false;
        }
        a((Q2) obj);
        return true;
    }

    public u9(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (Button) objArr[5], (AppCompatImageView) objArr[3], (ImageView) objArr[4], (TextView) objArr[1], (WalletRoboTextView) objArr[2]);
        this.f3732h = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f3731g = relativeLayout;
        relativeLayout.setTag(null);
        this.f3726d.setTag(null);
        this.f3727e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3732h |= 2;
        }
        return true;
    }
}
