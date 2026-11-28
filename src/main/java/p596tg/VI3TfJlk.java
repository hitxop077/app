package p596tg;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class VI3TfJlk {
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();

    public static /* synthetic */ U080F eLbhX59K(VI3TfJlk vI3TfJlk, String str, W7Cnq5 w7Cnq5, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = OauthModule.q1ORKN().oyaOvpOs();
        }
        if ((i10 & 8) != 0) {
            z11 = OauthModule.q1ORKN().bsO5Vo();
        }
        return vI3TfJlk.aXYSYCVY(str, w7Cnq5, z10, z11);
    }

    public final U080F aXYSYCVY(String rawDigits, W7Cnq5 country, boolean z10, boolean z11) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(rawDigits, "rawDigits");
        Intrinsics.checkNotNullParameter(country, "country");
        if (z10 && rawDigits.length() > 0) {
            return U080F.AAnYcst.eszJ2B0a;
        }
        if (rawDigits.length() == 0) {
            return new U080F.MY3jR("lbl_login_mobile_empty");
        }
        int iIvfTYNl = country.ivfTYNl();
        if (!(country.osx7Pl0E().length == 0) && rawDigits.length() < iIvfTYNl) {
            return new U080F.MY3jR("lbl_login_mobile_incomplete");
        }
        String strEszJ2B0a = eszJ2B0a(country, z11, z10);
        if (StringsKt.isBlank(strEszJ2B0a)) {
            return rawDigits.length() <= iIvfTYNl ? U080F.AAnYcst.eszJ2B0a : new U080F.MY3jR("lbl_login_mobile_incomplete");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(new Regex(strEszJ2B0a).matches(rawDigits)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        if (((Boolean) objM429constructorimpl).booleanValue()) {
            return U080F.AAnYcst.eszJ2B0a;
        }
        return new U080F.MY3jR(StringsKt.equals(country.zDWsfFRp(), "IN", true) ? "lbl_login_mobile_incomplete" : "enter_valid_mobile_international");
    }

    public final String eszJ2B0a(W7Cnq5 country, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(country, "country");
        return (StringsKt.equals(country.zDWsfFRp(), "IN", true) && z10 && !z11) ? SFMiYa.MOB_NO_REG_EX_FOR_STAGING : country.dUI84();
    }
}
