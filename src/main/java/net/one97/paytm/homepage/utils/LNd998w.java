package net.one97.paytm.homepage.utils;

import android.content.Context;
import java.util.Objects;
import net.one97.paytm.homepage.helper.ItX6BnZf;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFGsonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LNd998w {
    public static /* synthetic */ void aXYSYCVY(Context context) {
        ItX6BnZf itX6BnZfF4bPf = Jg4Z0Io9.eszJ2B0a.f4bPf();
        Objects.toString(itX6BnZfF4bPf);
        if (itX6BnZfF4bPf != null) {
            itX6BnZfF4bPf.q1ORKN();
            MY3jR.eLbhX59K().osx7Pl0E(itX6BnZfF4bPf.rjljd6i().c1pvtY(context));
            MY3jR.eLbhX59K().dUI84(false);
        }
    }

    public void eLbhX59K(final Context context) {
        if (MY3jR.eLbhX59K().aXYSYCVY() == null) {
            MY3jR.eLbhX59K().dUI84(true);
            Lx1jI.q1ORKN("loadHomeData >> homeResponse is null", false);
            GU39Hcg.aXYSYCVY(new Runnable() { // from class: net.one97.paytm.homepage.utils.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.aXYSYCVY(context);
                }
            }, true);
        }
    }

    public void zDWsfFRp() {
        GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.homepage.utils.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                SFGsonUtils.INSTANCE.getPojo("{}", Item.class, false);
            }
        });
    }
}
