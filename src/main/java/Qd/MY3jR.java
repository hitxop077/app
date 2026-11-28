package Qd;

import android.content.Context;
import android.content.Intent;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.utils.Q5YIo;
import net.one97.paytm.utils.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static void eszJ2B0a(Context context) {
        CJRHomePageItem cJRHomePageItemEszJ2B0a = Q5YIo.eszJ2B0a(context, "paytmmp://hotel-booking");
        Intent intentQLLw0g = Wl27nX2.qLLw0g(context);
        intentQLLw0g.putExtra("extra_home_data", cJRHomePageItemEszJ2B0a);
        intentQLLw0g.putExtra("origin", "deeplinking");
        context.startActivity(intentQLLw0g);
    }
}
