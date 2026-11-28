package net.one97.paytm.pluginupi.common.utils;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ECK8f {
    public static final ECK8f eszJ2B0a = new ECK8f();

    public final boolean aXYSYCVY(int i10, String str) {
        String string = StringsKt.trim((CharSequence) str).toString();
        if (string.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) string, new char[]{'-'}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            O0DWnU.aXYSYCVY("UPI_Rollout", "V2 malformed rollout range:: " + str);
            return false;
        }
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) listSplit$default.get(0)).toString());
        Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) listSplit$default.get(1)).toString());
        if (intOrNull == null || intOrNull2 == null) {
            O0DWnU.aXYSYCVY("UPI_Rollout", "V2 non-numeric rollout range:: " + str);
            return false;
        }
        if (intOrNull.intValue() <= intOrNull2.intValue() && intOrNull.intValue() >= 0 && intOrNull2.intValue() <= 99) {
            return intOrNull.intValue() <= i10 && i10 <= intOrNull2.intValue();
        }
        O0DWnU.aXYSYCVY("UPI_Rollout", "V2 out-of-domain rollout range:: " + str);
        return false;
    }

    public final Integer dUI84(String str) {
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.takeLast(str, 2));
        if (intOrNull == null || intOrNull.intValue() < 0 || intOrNull.intValue() > 99) {
            O0DWnU.eszJ2B0a("UPI_Rollout", "V2 unable to derive bucket from customerID");
            return null;
        }
        O0DWnU.eszJ2B0a("UPI_Rollout", "V2 customerID bucket:: " + intOrNull);
        return intOrNull;
    }

    public final boolean eLbhX59K(int i10, String str) {
        try {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 2, (Object) null)) {
                List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{'-'}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                }
                int iIntValue = ((Number) arrayList.get(0)).intValue();
                int iIntValue2 = ((Number) arrayList.get(1)).intValue();
                if (iIntValue <= i10 && i10 <= iIntValue2) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("Exception >>>", e10.getMessage());
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.String] */
    public final boolean eszJ2B0a(Integer num, int i10, String str) {
        String str2;
        boolean z10 = false;
        if (num == 0) {
            str2 = "NO_BUCKET";
        } else {
            if (i10 >= 100) {
                str2 = "FULL_ROLLOUT";
            } else if (i10 > 0 && num.intValue() < i10) {
                str2 = "PERCENTAGE";
            } else if (aXYSYCVY(num.intValue(), str)) {
                str2 = "RANGE";
            } else {
                str2 = "NONE";
            }
            z10 = true;
        }
        if (num == 0) {
            num = "NA";
        }
        if (str.length() == 0) {
            str = "NONE";
        }
        O0DWnU.eszJ2B0a("UPI_RolloutV2", "bucket=" + num + " pct=" + i10 + " range=" + ((Object) str) + " matchedBy=" + str2 + " applicable=" + z10);
        return z10;
    }

    public final boolean ivfTYNl(Context context, String featureName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        O0DWnU.eszJ2B0a("UPI_Rollout", "RolloutV2::[featureName: " + ((Object) (featureName.length() == 0 ? "EMPTY" : featureName)) + "]");
        if (featureName.length() == 0) {
            return false;
        }
        List listGWHlGdCk = UpiGTMLoader.pv6OM().gWHlGdCk("UpiWhiteListedUserFor_" + featureName);
        int iROicYIrx = UpiGTMLoader.pv6OM().rOicYIrx("UpiRolloutPercentageFor_" + featureName);
        String strDQccS3 = UpiGTMLoader.pv6OM().dQccS3("UpiRolloutPercentageRangeFor_" + featureName);
        O0DWnU.eszJ2B0a("UPI_Rollout", "V2 whitelistedUsers:: " + listGWHlGdCk + " \n rolloutPercentage:: " + iROicYIrx + " \n rolloutRange:: " + strDQccS3);
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        if (strGOqrBax == null || strGOqrBax.length() == 0) {
            O0DWnU.eszJ2B0a("UPI_Rollout", "V2 customerID unavailable, feature off");
            return false;
        }
        if (listGWHlGdCk.contains(strGOqrBax)) {
            O0DWnU.eszJ2B0a("UPI_Rollout", "V2 isUserApplicable:: true (whitelisted)");
            return true;
        }
        Integer numDUI84 = dUI84(strGOqrBax);
        Intrinsics.checkNotNull(strDQccS3);
        boolean zEszJ2B0a = eszJ2B0a(numDUI84, iROicYIrx, strDQccS3);
        O0DWnU.eszJ2B0a("UPI_Rollout", "V2 isUserApplicable:: " + zEszJ2B0a);
        return zEszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    public final boolean osx7Pl0E(Context context, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(context, "context");
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        O0DWnU.eszJ2B0a("UPI_Rollout", "customerID:: " + strGOqrBax);
        boolean z10 = false;
        if (strGOqrBax != null && strGOqrBax.length() != 0 && i10 != -1) {
            if (i10 > 99) {
                z10 = true;
            } else if (strGOqrBax != null) {
                try {
                    String strTakeLast = StringsKt.takeLast(strGOqrBax, 2);
                    if (strTakeLast != null) {
                        i11 = Integer.parseInt(strTakeLast);
                    } else {
                        i11 = 0;
                    }
                    O0DWnU.eszJ2B0a("UPI_Rollout", "customerID last 2 digits:: " + i11);
                    if (i10 >= 0 && i11 <= i10) {
                        z10 = true;
                    }
                } catch (Exception e10) {
                    O0DWnU.eLbhX59K("UPI_Rollout", "Exception:", e10);
                }
            } else {
                i11 = 0;
                O0DWnU.eszJ2B0a("UPI_Rollout", "customerID last 2 digits:: " + i11);
                if (i10 >= 0) {
                    z10 = true;
                }
            }
        }
        O0DWnU.eszJ2B0a("UPI_Rollout", "isUserApplicable:: " + z10);
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:34:0x0102 A[Catch: Exception -> 0x00e7, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e7, blocks: (B:25:0x00dc, B:27:0x00e2, B:31:0x00ea, B:34:0x0102), top: B:40:0x00dc }] */
    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    public final boolean zDWsfFRp(Context context, String featureName) {
        int i10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        O0DWnU.eszJ2B0a("UPI_Rollout", "Rollout::[featureName: " + ((Object) (featureName.length() == 0 ? "EMPTY" : featureName)) + "]");
        boolean z10 = false;
        if (featureName.length() == 0) {
            return false;
        }
        List listGWHlGdCk = UpiGTMLoader.pv6OM().gWHlGdCk("UpiWhiteListedUserFor_" + featureName);
        int iROicYIrx = UpiGTMLoader.pv6OM().rOicYIrx("UpiRolloutPercentageFor_" + featureName);
        String strDQccS3 = UpiGTMLoader.pv6OM().dQccS3("UpiRolloutPercentageRangeFor_" + featureName);
        O0DWnU.eszJ2B0a("UPI_Rollout", "whitelistedUsers:: " + listGWHlGdCk + " \n rolloutPercentage:: " + iROicYIrx + " \n rolloutPercentageRange:: " + strDQccS3);
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("customerID:: ");
        sb2.append(strGOqrBax);
        O0DWnU.eszJ2B0a("UPI_Rollout", sb2.toString());
        if (strGOqrBax != null && strGOqrBax.length() != 0) {
            if (listGWHlGdCk.contains(strGOqrBax)) {
                z10 = true;
            } else if (iROicYIrx != -1) {
                if (iROicYIrx > 99) {
                    z10 = true;
                } else if (strGOqrBax != null) {
                    try {
                        String strTakeLast = StringsKt.takeLast(strGOqrBax, 2);
                        if (strTakeLast != null) {
                            i10 = Integer.parseInt(strTakeLast);
                        } else {
                            i10 = 0;
                        }
                        O0DWnU.eszJ2B0a("UPI_Rollout", "customerID last 2 digits:: " + i10);
                        if (iROicYIrx >= 0 || i10 > iROicYIrx) {
                            Intrinsics.checkNotNull(strDQccS3);
                            if (eLbhX59K(i10, strDQccS3)) {
                                z10 = true;
                            }
                        } else {
                            z10 = true;
                        }
                    } catch (Exception e10) {
                        O0DWnU.eLbhX59K("UPI_Rollout", "Exception:", e10);
                    }
                } else {
                    i10 = 0;
                    O0DWnU.eszJ2B0a("UPI_Rollout", "customerID last 2 digits:: " + i10);
                    if (iROicYIrx >= 0) {
                        Intrinsics.checkNotNull(strDQccS3);
                        if (eLbhX59K(i10, strDQccS3)) {
                            z10 = true;
                        }
                    } else {
                        Intrinsics.checkNotNull(strDQccS3);
                        if (eLbhX59K(i10, strDQccS3)) {
                            z10 = true;
                        }
                    }
                }
            }
        }
        O0DWnU.eszJ2B0a("UPI_Rollout", "isUserApplicable:: " + z10);
        return z10;
    }
}
