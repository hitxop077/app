package p013aa;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a(Integer num) {
            if (num != null && num.intValue() == 13) {
                return "insurance_type_2w";
            }
            if (num != null && num.intValue() == 9) {
                return "insurance_type_4w";
            }
            if (num != null && num.intValue() == 14) {
                return "insurance_type_health";
            }
            if (num != null && num.intValue() == 15) {
                return "insurance_type_life";
            }
            if (num != null && num.intValue() == 17) {
                return "insurance_type_new_vehicle";
            }
            return (num != null && num.intValue() == 18) ? "insurance_type_cycle" : " ";
        }

        public MY3jR() {
        }
    }
}
