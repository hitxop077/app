package net.one97.paytm.vipcashback.adapter;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Bv3FS extends androidx.fragment.app.UjGBKKw {
    public final boolean gmzPK;
    public final Context njNibPNp;
    public final boolean vo5p9AUA;
    public ArrayList xINpNt2d;
    public final String zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(Context context, FragmentManager fm2, boolean z10, boolean z11, String str) {
        super(fm2);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        this.njNibPNp = context;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        this.zYD7SXW6 = str;
        this.xINpNt2d = new ArrayList();
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.UjGBKKw
    public Fragment getItem(int i10) {
        if (i10 != 1) {
            net.one97.paytm.vipcashback.fragment.U080F u080fEszJ2B0a = net.one97.paytm.vipcashback.fragment.U080F.INSTANCE.eszJ2B0a(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
            this.xINpNt2d.add(u080fEszJ2B0a);
            return u080fEszJ2B0a;
        }
        Intent intent = new Intent();
        intent.putExtra("offer_type_card", Zp.RFQ3AA8.AAnYcst.eszJ2B0a.zDWsfFRp());
        intent.putExtra("status_type", 1);
        net.one97.paytm.v2.features.cashbackoffers.ui.Qq2TyU2J qq2TyU2JEszJ2B0a = net.one97.paytm.v2.features.cashbackoffers.ui.Qq2TyU2J.INSTANCE.eszJ2B0a(intent);
        this.xINpNt2d.add(qq2TyU2JEszJ2B0a);
        return qq2TyU2JEszJ2B0a;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public CharSequence getPageTitle(int i10) {
        Context context;
        if (i10 != 0) {
            if (i10 == 1 && (context = this.njNibPNp) != null) {
                return context.getString(Mp.HicDZW.your_vouchers_deals);
            }
            return null;
        }
        Context context2 = this.njNibPNp;
        if (context2 != null) {
            return context2.getString(Mp.HicDZW.your_vouchers_deals);
        }
        return null;
    }

    public final ArrayList ivfTYNl() {
        return this.xINpNt2d;
    }
}
