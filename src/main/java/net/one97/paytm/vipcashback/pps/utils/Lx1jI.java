package net.one97.paytm.vipcashback.pps.utils;

import androidx.viewpager2.widget.ViewPager2;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public interface Lx1jI {
    void dSqtT(RequestType requestType, Throwable th2);

    ViewPager2 getMainViewPager();

    void pe41HzYS(net.one97.paytm.vipcashback.helper.XbU7b xbU7b);

    void setAdapter(p029aq.RFQ3AA8 rfq3aa8);

    void setCashbackPoint(Zp.AAnYcst aAnYcst, Boolean bool);

    void setCashbackVoucher(Zp.AAnYcst aAnYcst, Boolean bool);

    void setCashbackWon(Zp.AAnYcst aAnYcst, Boolean bool);

    void setSnapMovementsInCards(ViewPager2.Lx1jI lx1jI);

    void xtDvlagA(RequestType requestType, SanitizedResponseModel sanitizedResponseModel);
}
