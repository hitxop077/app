package com.paytm.android.pd.scanner.usecase;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XR9Xco implements Jg4Z0Io9 {
    public final O3.RFQ3AA8 aXYSYCVY;
    public final int eLbhX59K;
    public final H3.MY3jR eszJ2B0a;

    public XR9Xco(H3.MY3jR configStore, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = configStore;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = 24;
    }

    public final boolean aXYSYCVY(String str) {
        try {
            JSONArray jSONArray = new JSONArray(this.eszJ2B0a.eImdmIyv());
            if (jSONArray.length() > 0) {
                jSONArray.length();
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (Pattern.compile(jSONArray.getString(i10), 2).matcher(str).find()) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean eLbhX59K(String str) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(new Regex(this.eszJ2B0a.rrOpSI()).matches(str));
        } catch (Exception e10) {
            e10.getMessage();
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.paytm.android.pd.scanner.usecase.Jg4Z0Io9
    public Object eszJ2B0a(String str, Continuation continuation) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(this.aXYSYCVY.sgXstV(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        String str2 = (String) objM429constructorimpl;
        if (StringsKt.isBlank(str)) {
            return new U080F.MY3jR(str);
        }
        if (p497q7.Lx1jI.o8XBpFs(str)) {
            return new U080F.RFQ3AA8.XbU7b(str);
        }
        if (p497q7.Lx1jI.jcL6PiUV(str)) {
            return new U080F.RFQ3AA8.GU39Hcg(str);
        }
        if (p497q7.Lx1jI.zqwV0(str) && StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) {
            return StringsKt.contains$default((CharSequence) str, (CharSequence) "edcpos", false, 2, (Object) null) ? new U080F.RFQ3AA8.C1097RFQ3AA8(str) : new U080F.RFQ3AA8.W7Cnq5(str);
        }
        if (p497q7.Lx1jI.xtQACAHT(str)) {
            return new U080F.RFQ3AA8.VVpVRy(str);
        }
        if (StringsKt.startsWith$default(str, "https://qr.paytmbank.com", false, 2, (Object) null)) {
            return new U080F.RFQ3AA8.MY3jR(str);
        }
        if (p497q7.Lx1jI.mbqfW(str)) {
            return new U080F.RFQ3AA8.JQAVH(str);
        }
        if (p497q7.Lx1jI.mnnFu(str)) {
            return new U080F.RFQ3AA8.HicDZW(str);
        }
        if (this.aXYSYCVY.isInStoreUrl(str)) {
            return new U080F.RFQ3AA8.LNd998w(str);
        }
        if (this.aXYSYCVY.ax4dV(str)) {
            return new U080F.RFQ3AA8.N1vNRFSd(str);
        }
        if (p497q7.Lx1jI.yFlnvGrD(str)) {
            return new U080F.RFQ3AA8.SFMiYa(str);
        }
        if (aXYSYCVY(str)) {
            return new U080F.RFQ3AA8.Lx1jI(str);
        }
        if (str2 != null) {
            return new U080F.RFQ3AA8.AAnYcst(str2, str);
        }
        if (str.length() == this.eLbhX59K) {
            return new U080F.AAnYcst(str);
        }
        if (zDWsfFRp(str)) {
            return new U080F.LNd998w(str);
        }
        return eLbhX59K(str) ? new U080F.RFQ3AA8.C1098U080F(str) : new U080F.RFQ3AA8.Bv3FS(str);
    }

    public final boolean zDWsfFRp(String str) {
        Matcher matcher = Pattern.compile("BEGIN:VCARD", 2).matcher(str);
        return matcher.find() && matcher.start() == 0;
    }
}
