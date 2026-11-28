package net.one97.paytm.vipcashback.kmp;

import Sp.W7Cnq5;
import Tp.N1vNRFSd;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.referral.utility.AAnYcst;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.referral.utility.MY3jR;
import net.one97.paytm.vipcashback.utils.H8UuVVi;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class KMPJourneyWidgetDelegateImpl implements W7Cnq5, AAnYcst {
    public final /* synthetic */ MY3jR njNibPNp;
    public final Context vo5p9AUA;

    public KMPJourneyWidgetDelegateImpl(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.njNibPNp = new MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));
        this.vo5p9AUA = appContext;
    }

    @Override // Sp.W7Cnq5
    public boolean aXYSYCVY() {
        return LNd998w.iQPti(this.vo5p9AUA);
    }

    @Override // Sp.W7Cnq5
    public void dUI84(String str, String str2, List list, String str3, String str4) {
        mnnFu(this.vo5p9AUA, str, str2, list != null ? new ArrayList(list) : null, str3, str4);
    }

    @Override // Sp.W7Cnq5
    public boolean eLbhX59K() {
        return CommonUtility.eszJ2B0a.dhljW();
    }

    @Override // Sp.W7Cnq5
    public String eszJ2B0a(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        return (String) CommonUtility.eszJ2B0a.bsO5Vo().get(offerTag);
    }

    @Override // Sp.W7Cnq5
    public void ivfTYNl(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        uTIfLNK0(offerTag);
        C6.AAnYcst homeLaunchPreference = CashbackPreferenceUtility.INSTANCE.getHomeLaunchPreference(this.vo5p9AUA);
        HashMap map = (HashMap) new Gson().fromJson(C6.AAnYcst.sMxPLer(homeLaunchPreference, "cb_redcarpet_tags", "", false, 4, null), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.vipcashback.kmp.KMPJourneyWidgetDelegateImpl$resetLocalDataForTag$expiryMap$1
        }.getType());
        if (map != null && map.containsKey(offerTag)) {
            map.put(offerTag, 0L);
            homeLaunchPreference.wtGiK9b("cb_redcarpet_tags", new Gson().toJson(map), false);
        }
        HashMap map2 = (HashMap) new Gson().fromJson(C6.AAnYcst.sMxPLer(homeLaunchPreference, "cb_redcarpet_activate_tags", "", false, 4, null), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.vipcashback.kmp.KMPJourneyWidgetDelegateImpl$resetLocalDataForTag$activationMap$1
        }.getType());
        if (map2 == null || !map2.containsKey(offerTag)) {
            return;
        }
        map2.put(offerTag, Boolean.FALSE);
        homeLaunchPreference.wtGiK9b("cb_redcarpet_activate_tags", new Gson().toJson(map2), false);
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.njNibPNp.mnnFu(context, str, str2, arrayList, str3, str4);
    }

    @Override // Sp.W7Cnq5
    public void oZ7qYn(boolean z10) {
        CommonUtility.eszJ2B0a.pIeOLUO0(z10);
    }

    @Override // Sp.W7Cnq5
    public boolean osx7Pl0E(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        Long l10 = (Long) commonUtility.sMxPLer().get(offerTag);
        if (l10 != null) {
            long jIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl() - l10.longValue();
            if (commonUtility.bsO5Vo().containsKey(offerTag) && jIvfTYNl < N1vNRFSd.eszJ2B0a.rxiMtKDl()) {
                return true;
            }
        }
        return false;
    }

    @Override // Sp.W7Cnq5
    public boolean q1ORKN() {
        return CommonUtility.eszJ2B0a.kOOHmYh();
    }

    @Override // Sp.W7Cnq5
    public void qLLw0g(String offerTag, String bulkTagDataJson) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        Intrinsics.checkNotNullParameter(bulkTagDataJson, "bulkTagDataJson");
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        commonUtility.bsO5Vo().put(offerTag, bulkTagDataJson);
        commonUtility.sMxPLer().put(offerTag, Long.valueOf(ZQB7k.eszJ2B0a.ivfTYNl()));
    }

    @Override // Sp.W7Cnq5
    public void rjljd6i() {
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        commonUtility.rjljd6i();
        commonUtility.bsO5Vo().clear();
        commonUtility.sMxPLer().clear();
        C6.AAnYcst homeLaunchPreference = CashbackPreferenceUtility.INSTANCE.getHomeLaunchPreference(this.vo5p9AUA);
        homeLaunchPreference.wtGiK9b("cb_redcarpet_tags", "{}", false);
        homeLaunchPreference.wtGiK9b("cb_redcarpet_activate_tags", "{}", false);
    }

    public final void uTIfLNK0(String str) {
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        commonUtility.bsO5Vo().remove(str);
        commonUtility.sMxPLer().remove(str);
    }

    public final HashMap uYRSwDm(String str) {
        if (StringsKt.isBlank(str)) {
            return new HashMap();
        }
        try {
            HashMap map = (HashMap) new Gson().fromJson(str, new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.vipcashback.kmp.KMPJourneyWidgetDelegateImpl$parseRedCarpetJsonMap$1
            }.getType());
            return map == null ? new HashMap() : map;
        } catch (Exception unused) {
            return new HashMap();
        }
    }

    public final void yxejkub(String str) {
        C6.AAnYcst homeLaunchPreference = CashbackPreferenceUtility.INSTANCE.getHomeLaunchPreference(this.vo5p9AUA);
        Gson gson = new Gson();
        String strSMxPLer = C6.AAnYcst.sMxPLer(homeLaunchPreference, "cb_redcarpet_tags", "", false, 4, null);
        if (strSMxPLer == null) {
            strSMxPLer = "";
        }
        HashMap mapUYRSwDm = uYRSwDm(strSMxPLer);
        if (mapUYRSwDm.containsKey(str)) {
            mapUYRSwDm.remove(str);
            homeLaunchPreference.wtGiK9b("cb_redcarpet_tags", gson.toJson(mapUYRSwDm), false);
        }
        String strSMxPLer2 = C6.AAnYcst.sMxPLer(homeLaunchPreference, "cb_redcarpet_activate_tags", "", false, 4, null);
        HashMap mapUYRSwDm2 = uYRSwDm(strSMxPLer2 != null ? strSMxPLer2 : "");
        if (mapUYRSwDm2.containsKey(str)) {
            mapUYRSwDm2.remove(str);
            homeLaunchPreference.wtGiK9b("cb_redcarpet_activate_tags", gson.toJson(mapUYRSwDm2), false);
        }
    }

    @Override // Sp.W7Cnq5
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
                H8UuVVi.eszJ2B0a("KMPJourneyWidgetDelegateImpl", "getFirstNameOfUser: failed to parse name", e10);
            }
        }
        return null;
    }

    @Override // Sp.W7Cnq5
    public void zPJpxWz(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        uTIfLNK0(offerTag);
        yxejkub(offerTag);
    }
}
