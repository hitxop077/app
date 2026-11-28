package Qp;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.H8UuVVi;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b implements Sp.XbU7b, net.one97.paytm.referral.utility.AAnYcst {
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp;
    public final Context vo5p9AUA;

    public XbU7b(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.njNibPNp = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));
        this.vo5p9AUA = appContext;
    }

    @Override // Sp.XbU7b
    public boolean aXYSYCVY() {
        return p497q7.LNd998w.iQPti(this.vo5p9AUA);
    }

    @Override // Sp.XbU7b
    public long dUI84() {
        return Tp.N1vNRFSd.eszJ2B0a.rxiMtKDl();
    }

    @Override // Sp.XbU7b
    public boolean eLbhX59K() {
        return CommonUtility.eszJ2B0a.dhljW();
    }

    public final void eszJ2B0a(C6.AAnYcst aAnYcst, String str, String str2) {
        String strSMxPLer = C6.AAnYcst.sMxPLer(aAnYcst, str, "", false, 4, null);
        if (strSMxPLer == null) {
            strSMxPLer = "";
        }
        aAnYcst.wtGiK9b(str, str2, false);
        String strSMxPLer2 = C6.AAnYcst.sMxPLer(aAnYcst, str, "", false, 4, null);
        oZ7qYn("clearAllGmvStreakWidgetData: key=" + str + " previous=" + strSMxPLer + " updated=" + (strSMxPLer2 != null ? strSMxPLer2 : ""));
    }

    @Override // Sp.XbU7b
    public void ivfTYNl(String str, String str2, List list, String str3, String str4) {
        mnnFu(this.vo5p9AUA, str, str2, list != null ? new ArrayList(list) : null, str3, str4);
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.njNibPNp.mnnFu(context, str, str2, arrayList, str3, str4);
    }

    @Override // Sp.XbU7b
    public void osx7Pl0E() {
        C6.AAnYcst homeLaunchPreference = CashbackPreferenceUtility.INSTANCE.getHomeLaunchPreference(this.vo5p9AUA);
        oZ7qYn("clearAllGmvStreakWidgetData: start");
        eszJ2B0a(homeLaunchPreference, "cb_gmv_tags", "{}");
        eszJ2B0a(homeLaunchPreference, "cb_gmv_activate_tags", "{}");
        eszJ2B0a(homeLaunchPreference, "gmv_bonus_time", "{}");
        oZ7qYn("clearAllGmvStreakWidgetData: complete");
    }

    @Override // Sp.XbU7b
    public String zDWsfFRp() {
        String strAx4dV = Lx1jI.ax4dV(this.vo5p9AUA);
        if (strAx4dV != null && !StringsKt.isBlank(strAx4dV)) {
            try {
                String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) strAx4dV, new String[]{" "}, false, 0, 6, (Object) null));
                if (str != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        if (StringsKt.toDoubleOrNull(lowerCase) != null) {
                            lowerCase = null;
                        }
                        if (lowerCase != null) {
                            if (lowerCase.length() > 0) {
                                StringBuilder sb2 = new StringBuilder();
                                String strValueOf = String.valueOf(lowerCase.charAt(0));
                                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                String upperCase = strValueOf.toUpperCase(locale);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                sb2.append((Object) upperCase);
                                String strSubstring = lowerCase.substring(1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                sb2.append(strSubstring);
                                lowerCase = sb2.toString();
                            }
                            if (lowerCase != null && lowerCase.length() > 0) {
                                return lowerCase;
                            }
                        }
                    }
                }
                return null;
            } catch (Exception e10) {
                H8UuVVi.eszJ2B0a("GmvStreakWidgetDelegateImpl", "getFirstNameOfUser: failed to parse name", e10);
            }
        }
        return null;
    }

    public final void oZ7qYn(String str) {
    }
}
