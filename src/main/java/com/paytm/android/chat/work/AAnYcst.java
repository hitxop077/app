package com.paytm.android.chat.work;

import X9.JQAVH;
import com.paytm.android.chat.contact.GU39Hcg;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH eszJ2B0a;

    public AAnYcst(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = jqavh2;
        this.eLbhX59K = jqavh3;
    }

    public static MY3jR eLbhX59K(Map map, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, GU39Hcg gU39Hcg) {
        return new MY3jR(map, rfq3aa8, mY3jR, gU39Hcg);
    }

    public static AAnYcst eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        return new AAnYcst(jqavh, jqavh2, jqavh3);
    }

    public MY3jR aXYSYCVY(Map map) {
        return eLbhX59K(map, (com.paytm.android.chat.data.repository.RFQ3AA8) this.eszJ2B0a.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.aXYSYCVY.get(), (GU39Hcg) this.eLbhX59K.get());
    }
}
