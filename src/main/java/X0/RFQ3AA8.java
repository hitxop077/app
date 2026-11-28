package X0;

import android.telephony.PhoneNumberUtils;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends X0.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements X0.AAnYcst {
        public static final Pattern eszJ2B0a = Pattern.compile(",");

        @Override // X0.AAnYcst
        public CharSequence eszJ2B0a(CharSequence charSequence, int i10) {
            return eszJ2B0a.matcher(charSequence).replaceAll("");
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements X0.AAnYcst {
        public static final Pattern eszJ2B0a = Pattern.compile("([\\\\:;])");
        public static final Pattern aXYSYCVY = Pattern.compile("\\n");

        @Override // X0.AAnYcst
        public CharSequence eszJ2B0a(CharSequence charSequence, int i10) {
            return ':' + aXYSYCVY.matcher(eszJ2B0a.matcher(charSequence).replaceAll("\\\\$1")).replaceAll("");
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: X0.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0228RFQ3AA8 implements X0.AAnYcst {
        public static final Pattern eszJ2B0a = Pattern.compile("[^0-9]+");

        @Override // X0.AAnYcst
        public CharSequence eszJ2B0a(CharSequence charSequence, int i10) {
            return eszJ2B0a.matcher(PhoneNumberUtils.formatNumber(charSequence.toString())).replaceAll("");
        }

        public C0228RFQ3AA8() {
        }
    }

    @Override // X0.MY3jR
    public String[] eLbhX59K(List list, String str, List list2, List list3, List list4, List list5, List list6, String str2) {
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("MECARD:");
        StringBuilder sb3 = new StringBuilder(100);
        MY3jR mY3jR = new MY3jR();
        X0.MY3jR.aXYSYCVY(sb2, sb3, "N", list, 1, new AAnYcst(), mY3jR, ';');
        X0.MY3jR.eszJ2B0a(sb2, sb3, "ORG", str, mY3jR, ';');
        X0.MY3jR.aXYSYCVY(sb2, sb3, "ADR", list2, 1, null, mY3jR, ';');
        X0.MY3jR.aXYSYCVY(sb2, sb3, "TEL", list3, IntCompanionObject.MAX_VALUE, new C0228RFQ3AA8(), mY3jR, ';');
        X0.MY3jR.aXYSYCVY(sb2, sb3, "EMAIL", list5, IntCompanionObject.MAX_VALUE, null, mY3jR, ';');
        X0.MY3jR.aXYSYCVY(sb2, sb3, PassbookAppUtils.TYPE_URL, list6, IntCompanionObject.MAX_VALUE, null, mY3jR, ';');
        X0.MY3jR.eszJ2B0a(sb2, sb3, "NOTE", str2, mY3jR, ';');
        sb2.append(';');
        return new String[]{sb2.toString(), sb3.toString()};
    }
}
