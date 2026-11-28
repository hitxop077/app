package com.paytmbank.walletnew;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GOAYge extends androidx.fragment.app.AfGFIA {
    public final Context gmzPK;
    public final Mck3C6 njNibPNp;
    public final TL9Sj vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Mck3C6.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Mck3C6.NON_AMEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Mck3C6.AMEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public GOAYge(Context context, FragmentManager fragmentManager, Mck3C6 mck3C6, TL9Sj tL9Sj) {
        super(fragmentManager);
        this.gmzPK = context;
        this.njNibPNp = mck3C6;
        this.vo5p9AUA = tL9Sj;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        return this.njNibPNp == Mck3C6.ALL ? 2 : 1;
    }

    @Override // androidx.fragment.app.AfGFIA
    public Fragment getItem(int i10) {
        Mck3C6 mck3C6 = this.njNibPNp;
        if (mck3C6 == Mck3C6.ALL) {
            if (i10 == 0) {
                return U7YhE89I.ekiPo(new HhNhs(this.gmzPK.getString(KOcix7AQ.uam_what_cvv), this.gmzPK.getString(KOcix7AQ.uam_cvv_desc), Boolean.FALSE), this.vo5p9AUA);
            }
            if (i10 != 1) {
                return null;
            }
            return U7YhE89I.ekiPo(new HhNhs(this.gmzPK.getString(KOcix7AQ.uam_what_cvv), this.gmzPK.getString(KOcix7AQ.uam_amex_cvv_desc), Boolean.TRUE), this.vo5p9AUA);
        }
        int i11 = MY3jR.eszJ2B0a[mck3C6.ordinal()];
        if (i11 == 1) {
            return U7YhE89I.ekiPo(new HhNhs(this.gmzPK.getString(KOcix7AQ.uam_what_cvv), this.gmzPK.getString(KOcix7AQ.uam_cvv_desc), Boolean.FALSE), this.vo5p9AUA);
        }
        if (i11 != 2) {
            return null;
        }
        return U7YhE89I.ekiPo(new HhNhs(this.gmzPK.getString(KOcix7AQ.uam_what_cvv), this.gmzPK.getString(KOcix7AQ.uam_amex_cvv_desc), Boolean.TRUE), this.vo5p9AUA);
    }
}
