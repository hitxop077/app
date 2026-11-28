package Q3;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static /* synthetic */ Object rjljd6i(MY3jR mY3jR, String str, String str2, Continuation continuation) {
        String str3;
        switch (str) {
            case "Suggestion":
                str3 = "recPayId = '" + str2 + "'";
                break;
            case "VPA":
                str3 = "payeeVpa = '" + str2 + "'";
                break;
            case "BANK":
                str3 = "payeeAccountRefId = '" + str2 + "'";
                break;
            case "MERCHANT":
                str3 = "payeeMid = '" + str2 + "'";
                break;
            case "CUSTOMER":
                str3 = "payeeUserId = '" + str2 + "'";
                break;
            case "MOBILE_NUMBER":
                str3 = "payeeMobileNo = '" + str2 + "'";
                break;
            default:
                str3 = null;
                break;
        }
        if (str3 == null) {
            return null;
        }
        return mY3jR.zPJpxWz(new pg42gf77.MY3jR("SELECT * FROM TBL_REMINDERS WHERE " + str3), continuation);
    }

    public abstract Object aXYSYCVY(long j10, Continuation continuation);

    public abstract List dUI84();

    public abstract Object eLbhX59K(String str, Continuation continuation);

    public abstract Object eszJ2B0a(Continuation continuation);

    public abstract Object ivfTYNl(Continuation continuation);

    public Object oZ7qYn(String str, String str2, Continuation continuation) {
        return rjljd6i(this, str, str2, continuation);
    }

    public abstract kotlinx.coroutines.flow.HicDZW osx7Pl0E();

    public abstract Object qLLw0g(List list, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW zDWsfFRp();

    public abstract Object zPJpxWz(pg42gf77.MY3jR mY3jR, Continuation continuation);
}
