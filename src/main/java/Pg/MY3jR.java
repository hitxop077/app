package Pg;

import C6.AAnYcst;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt;
import net.one97.paytm.passbook.utility.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: Pg.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC0157MY3jR {
        UNKNOWN,
        NO_BUDGET,
        SET;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC0157MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public final void aXYSYCVY() {
        ivfTYNl().nyeBEo("pb_overall_budget_amount_paise", 0L, true);
        ivfTYNl().nyeBEo("pb_budget_state", 1L, true);
    }

    public final void eLbhX59K(double d10) {
        ivfTYNl().nyeBEo("pb_overall_budget_amount_paise", (long) (RangesKt.coerceAtLeast(d10, 0.0d) * ((double) 100)), true);
        ivfTYNl().nyeBEo("pb_budget_state", 2L, true);
    }

    public final void eszJ2B0a() {
        ivfTYNl().oZ7qYn("pb_budget_state", true);
        ivfTYNl().oZ7qYn("pb_overall_budget_amount_paise", true);
    }

    public final AAnYcst ivfTYNl() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext());
    }

    public final EnumC0157MY3jR osx7Pl0E() {
        long jRtsRj = ivfTYNl().rtsRj("pb_budget_state", 0L, true);
        if (jRtsRj == 1) {
            return EnumC0157MY3jR.NO_BUDGET;
        }
        return jRtsRj == 2 ? EnumC0157MY3jR.SET : EnumC0157MY3jR.UNKNOWN;
    }

    public final double zDWsfFRp() {
        return ivfTYNl().rtsRj("pb_overall_budget_amount_paise", 0L, true) / 100.0d;
    }
}
