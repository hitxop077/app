package net.one97.paytm.scanner.utils;

import android.content.Context;
import android.net.Uri;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Jg4Z0Io9 {
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p763z6.AAnYcst.values().length];
            try {
                iArr[p763z6.AAnYcst.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p763z6.AAnYcst.AVERAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p763z6.AAnYcst.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[p763z6.MY3jR.values().length];
            try {
                iArr2[p763z6.MY3jR.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[p763z6.MY3jR.AVERAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[p763z6.MY3jR.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public final String aXYSYCVY(Context context, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strEszJ2B0a = eszJ2B0a(context, z10);
        if (str == null || str.length() == 0) {
            return strEszJ2B0a;
        }
        return str + "_" + strEszJ2B0a;
    }

    public final String eLbhX59K() {
        int i10 = MY3jR.eszJ2B0a[p763z6.AAnYcst.Provider.eszJ2B0a().ordinal()];
        if (i10 != 1) {
            return (i10 == 2 || i10 != 3) ? "M" : "L";
        }
        return "H";
    }

    public final String eszJ2B0a(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ivfTYNl()) {
            return "";
        }
        return (z10 ? "30000" : "30001") + eLbhX59K() + zDWsfFRp(context);
    }

    public final boolean ivfTYNl() {
        return true;
    }

    public final boolean osx7Pl0E(String regex, String qrCode) {
        Object objM429constructorimpl;
        String queryParameter;
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Uri.parse(qrCode));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        Uri uri = (Uri) objM429constructorimpl;
        if (uri == null || (queryParameter = uri.getQueryParameter("pa")) == null) {
            return false;
        }
        return Pattern.compile(regex, 2).matcher(queryParameter).find();
    }

    public final String zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            int i10 = MY3jR.aXYSYCVY[p763z6.MY3jR.C2392MY3jR.eLbhX59K(p763z6.MY3jR.Companion, context, false, 2, null).ordinal()];
            if (i10 != 1) {
                return (i10 == 2 || i10 != 3) ? "M" : "L";
            }
            return "H";
        } catch (Exception e10) {
            e10.getMessage();
            return "M";
        }
    }
}
