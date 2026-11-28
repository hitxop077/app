package Z0;

import S0.XR9Xco;
import android.app.Activity;
import java.text.DateFormat;
import java.util.Date;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p065c1.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends W7Cnq5 {
    public static final int[] qLLw0g = {XR9Xco.button_add_calendar};

    public AAnYcst(Activity activity, Gyx10a gyx10a) {
        super(activity, gyx10a);
    }

    public static String uYRSwDm(boolean z10, Date date) {
        if (date == null) {
            return null;
        }
        return (z10 ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(date);
    }

    @Override // Z0.W7Cnq5
    public CharSequence zDWsfFRp() {
        p065c1.W7Cnq5 w7Cnq5 = (p065c1.W7Cnq5) osx7Pl0E();
        StringBuilder sb2 = new StringBuilder(100);
        Gyx10a.eLbhX59K(w7Cnq5.q1ORKN(), sb2);
        Date dateQLLw0g = w7Cnq5.qLLw0g();
        Gyx10a.eLbhX59K(uYRSwDm(w7Cnq5.uYRSwDm(), dateQLLw0g), sb2);
        Date dateOZ7qYn = w7Cnq5.oZ7qYn();
        if (dateOZ7qYn != null) {
            if (w7Cnq5.uTIfLNK0() && !dateQLLw0g.equals(dateOZ7qYn)) {
                dateOZ7qYn = new Date(dateOZ7qYn.getTime() - BonusExtensionDefaults.MILLIS_PER_DAY);
            }
            Gyx10a.eLbhX59K(uYRSwDm(w7Cnq5.uTIfLNK0(), dateOZ7qYn), sb2);
        }
        Gyx10a.eLbhX59K(w7Cnq5.rjljd6i(), sb2);
        Gyx10a.eLbhX59K(w7Cnq5.zPJpxWz(), sb2);
        Gyx10a.zDWsfFRp(w7Cnq5.osx7Pl0E(), sb2);
        Gyx10a.eLbhX59K(w7Cnq5.dUI84(), sb2);
        return sb2.toString();
    }
}
