package p436o6;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.paicommon.Jg4Z0Io9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.storefront.utils.GAUtil;
import p282j6.Bv3FS;
import p405n6.AAnYcst;
import p466p6.LNd998w;
import p466p6.Lx1jI;
import p466p6.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Gson aXYSYCVY = new Gson();
    public static ArrayList eLbhX59K = new ArrayList();

    public final void aXYSYCVY(Object obj, String str) {
        if (obj == null) {
            eLbhX59K.add(str);
            return;
        }
        if ((obj instanceof Long) && Intrinsics.compare(((Number) obj).longValue(), 0L) == 0) {
            eLbhX59K.add(str);
        } else if ((obj instanceof Integer) && Intrinsics.compare(((Number) obj).intValue(), 0) == 0) {
            eLbhX59K.add(str);
        }
    }

    public final boolean eLbhX59K(String str) {
        switch (str.hashCode()) {
            case -1962630338:
                return str.equals("sdkVersion");
            case -1864942109:
                return str.equals("lastAppOpenDate");
            case -1008304322:
                return str.equals("osType");
            case -243078034:
                return str.equals("uploadTime");
            case 93997959:
                return str.equals("brand");
            case 104069929:
                return str.equals("model");
            case 908408390:
                return str.equals("clientId");
            case 1109191185:
                return str.equals("deviceId");
            case 1208676049:
                return str.equals("messageVersion");
            case 1245169361:
                return str.equals("releaseVersion");
            case 1478491153:
                return str.equals("deviceDateTime");
            case 1484112759:
                return str.equals("appVersion");
            case 1812004436:
                return str.equals("osVersion");
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0361  */
    /* JADX WARN: Code duplicated, block: B:124:0x0380  */
    /* JADX WARN: Code duplicated, block: B:153:0x0455  */
    /* JADX WARN: Code duplicated, block: B:154:0x045a  */
    /* JADX WARN: Code duplicated, block: B:157:0x047c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0487  */
    /* JADX WARN: Code duplicated, block: B:160:0x048a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x0494  */
    public final Map eszJ2B0a(List list, RFQ3AA8 config, LNd998w.MY3jR sdkType) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it2;
        boolean z10;
        Boolean isBankPushEnabled;
        boolean zAreEqual;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String lowerCase;
        String lowerCase2;
        Boolean boolValueOf;
        boolean z11;
        List bankVerticalList;
        List bankVerticalList2;
        String lowerCase3;
        List bankVerticalList3;
        String lowerCase4;
        List bankVerticalList4;
        String lowerCase5;
        List bankVerticalList5;
        String str = "notificationClient";
        String str2 = GAUtil.VERTICAL_DATA;
        String str3 = "vertical_name";
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            Lx1jI lx1jIAXYSYCVY = Lx1jI.aXYSYCVY((Lx1jI) it3.next(), null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -1, 63, null);
            try {
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                LNd998w.MY3jR mY3jR = LNd998w.MY3jR.SIGNAL;
                AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(mY3jR);
                StringBuilder sb2 = new StringBuilder();
                it2 = it3;
                try {
                    sb2.append("tempEvent only - >>>>>>");
                    sb2.append(lx1jIAXYSYCVY);
                    arrayList = arrayList5;
                    try {
                        c1573AAnYcstZDWsfFRp.oZ7qYn(sb2.toString(), new Object[0]);
                        bv3FS.zDWsfFRp(mY3jR).oZ7qYn("tempEvent.payload - >>>>>>" + lx1jIAXYSYCVY.getPayload(), new Object[0]);
                        JsonObject asJsonObject = JsonParser.parseString(String.valueOf(lx1jIAXYSYCVY.getPayload())).getAsJsonObject();
                        arrayList2 = arrayList6;
                        try {
                            bv3FS.zDWsfFRp(mY3jR).oZ7qYn("jsonObject - >>>>>>" + sdkType, new Object[0]);
                            bv3FS.zDWsfFRp(mY3jR).oZ7qYn("tempEvent.is_encrypted - >>>>>>" + lx1jIAXYSYCVY.getIs_encrypted(), new Object[0]);
                            bv3FS.zDWsfFRp(mY3jR).oZ7qYn("tempEvent.customerId - >>>>>>" + lx1jIAXYSYCVY.getQ7.SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID java.lang.String(), new Object[0]);
                            if (asJsonObject.has(str2)) {
                                asJsonObject.remove(str2);
                            }
                            String asString = asJsonObject.has(str) ? asJsonObject.get(str).getAsString() : null;
                            LNd998w.MY3jR mY3jR2 = LNd998w.MY3jR.PUSH_SIGNAL;
                            str = str;
                            str2 = str2;
                            try {
                                bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("pushClient>>>> - >>>>>>" + asString, new Object[0]);
                                bv3FS.zDWsfFRp(mY3jR).oZ7qYn("config?.bankVerticalList>>>> - >>>>>>" + (config != null ? config.getBankVerticalList() : null), new Object[0]);
                                bv3FS.zDWsfFRp(mY3jR).oZ7qYn("oclSignalOnVertical>>>> - >>>>>>" + (config != null ? config.getOclSignalOnVertical() : null), new Object[0]);
                                bv3FS.zDWsfFRp(mY3jR).oZ7qYn("oclSignalOnSf>>>> - >>>>>>" + (config != null ? config.getOclSignalOnSf() : null), new Object[0]);
                                bv3FS.zDWsfFRp(mY3jR).oZ7qYn("bankVerticalList>>>> - >>>>>>" + (config != null ? config.getBankVerticalList() : null), new Object[0]);
                                bv3FS.zDWsfFRp(mY3jR).oZ7qYn("bankSignalOnSf>>>> - >>>>>>" + (config != null ? config.getBankSignalOnSf() : null), new Object[0]);
                                try {
                                    if (sdkType == mY3jR && (asJsonObject.has(str3) || asJsonObject.has("VERTICAL_NAME"))) {
                                        String asString2 = asJsonObject.has(str3) ? asJsonObject.get(str3).getAsString() : null;
                                        String asString3 = asJsonObject.has("VERTICAL_NAME") ? asJsonObject.get("VERTICAL_NAME").getAsString() : null;
                                        AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp2 = bv3FS.zDWsfFRp(mY3jR);
                                        if (asString2 != null) {
                                            lowerCase = asString2.toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                        } else {
                                            lowerCase = null;
                                        }
                                        StringBuilder sb3 = new StringBuilder();
                                        str3 = str3;
                                        try {
                                            sb3.append("verticalName1>>>> - >>>>>>");
                                            sb3.append(lowerCase);
                                            c1573AAnYcstZDWsfFRp2.oZ7qYn(sb3.toString(), new Object[0]);
                                            AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp3 = bv3FS.zDWsfFRp(mY3jR);
                                            if (asString3 != null) {
                                                lowerCase2 = asString3.toLowerCase(Locale.ROOT);
                                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                            } else {
                                                lowerCase2 = null;
                                            }
                                            c1573AAnYcstZDWsfFRp3.oZ7qYn("verticalName2>>>> - >>>>>>" + lowerCase2, new Object[0]);
                                            bv3FS.zDWsfFRp(mY3jR).oZ7qYn("config?.bankVerticalList>>>> - >>>>>>" + ((config == null || (bankVerticalList5 = config.getBankVerticalList()) == null) ? null : Boolean.valueOf(bankVerticalList5.isEmpty())), new Object[0]);
                                            AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp4 = bv3FS.zDWsfFRp(mY3jR);
                                            if (config == null || (bankVerticalList4 = config.getBankVerticalList()) == null) {
                                                boolValueOf = null;
                                            } else {
                                                List list3 = bankVerticalList4;
                                                if (asString2 != null) {
                                                    lowerCase5 = asString2.toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                                                } else {
                                                    lowerCase5 = null;
                                                }
                                                boolValueOf = Boolean.valueOf(CollectionsKt.contains(list3, lowerCase5));
                                            }
                                            c1573AAnYcstZDWsfFRp4.oZ7qYn("config?.bankVerticalList?.contains(verticalName1?.lowercase()>>>> - >>>>>>" + boolValueOf, new Object[0]);
                                            if (config == null || (bankVerticalList = config.getBankVerticalList()) == null || bankVerticalList.isEmpty()) {
                                                z11 = false;
                                            } else if (config != null && (bankVerticalList3 = config.getBankVerticalList()) != null) {
                                                List list4 = bankVerticalList3;
                                                if (asString2 != null) {
                                                    lowerCase4 = asString2.toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                                } else {
                                                    lowerCase4 = null;
                                                }
                                                boolean zContains = CollectionsKt.contains(list4, lowerCase4);
                                                z11 = true;
                                                if (!zContains) {
                                                    if (config != null) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                }
                                            } else if (config != null || (bankVerticalList2 = config.getBankVerticalList()) == null) {
                                                z11 = false;
                                            } else {
                                                List list5 = bankVerticalList2;
                                                if (asString3 != null) {
                                                    lowerCase3 = asString3.toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                                } else {
                                                    lowerCase3 = null;
                                                }
                                                boolean zContains2 = CollectionsKt.contains(list5, lowerCase3);
                                                z11 = true;
                                                if (!zContains2) {
                                                    z11 = false;
                                                }
                                            }
                                            bv3FS.zDWsfFRp(mY3jR).oZ7qYn("isBankVerticalContains>>>> - >>>>>>" + z11, new Object[0]);
                                            if (z11) {
                                                if (asJsonObject.has(GAUtil.CUSTOMER_ID)) {
                                                    asJsonObject.remove(GAUtil.CUSTOMER_ID);
                                                }
                                                if (asJsonObject.has("user_id")) {
                                                    asJsonObject.remove("user_id");
                                                }
                                                lx1jIAXYSYCVY.f4bPf(null);
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            z10 = false;
                                            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(e, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
                                            AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp5 = Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL);
                                            if (config != null) {
                                                isBankPushEnabled = config.getIsBankPushEnabled();
                                            } else {
                                                isBankPushEnabled = null;
                                            }
                                            c1573AAnYcstZDWsfFRp5.oZ7qYn("isBankPush >>>> - >>>>>>" + z10 + ">>>config?.isBankPushEnabled" + isBankPushEnabled, new Object[0]);
                                            if (config != null) {
                                                zAreEqual = Intrinsics.areEqual(config.getIsBankPushEnabled(), Boolean.TRUE);
                                            } else {
                                                zAreEqual = false;
                                            }
                                            if (zAreEqual) {
                                                arrayList3 = arrayList2;
                                                arrayList4 = arrayList;
                                                arrayList4.add(lx1jIAXYSYCVY);
                                            } else {
                                                arrayList3 = arrayList2;
                                                arrayList4 = arrayList;
                                                arrayList4.add(lx1jIAXYSYCVY);
                                            }
                                            arrayList6 = arrayList3;
                                            arrayList5 = arrayList4;
                                            it3 = it2;
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                        }
                                    } else {
                                        str3 = str3;
                                        z10 = true;
                                        if (sdkType == mY3jR2 && Intrinsics.areEqual(asString, "ppbl")) {
                                            bv3FS.zDWsfFRp(mY3jR2).oZ7qYn("pushClient>>>> - >>>>>>" + asString, new Object[0]);
                                        }
                                        lx1jIAXYSYCVY.dhljW(asJsonObject);
                                        bv3FS.zDWsfFRp(mY3jR).oZ7qYn("tempEvent.payload  after removal- >>>>>>" + lx1jIAXYSYCVY.getPayload(), new Object[0]);
                                        AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp6 = Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL);
                                        if (config != null) {
                                            isBankPushEnabled = config.getIsBankPushEnabled();
                                        } else {
                                            isBankPushEnabled = null;
                                        }
                                        c1573AAnYcstZDWsfFRp6.oZ7qYn("isBankPush >>>> - >>>>>>" + z10 + ">>>config?.isBankPushEnabled" + isBankPushEnabled, new Object[0]);
                                        if (config != null) {
                                            zAreEqual = Intrinsics.areEqual(config.getIsBankPushEnabled(), Boolean.TRUE);
                                        } else {
                                            zAreEqual = false;
                                        }
                                        if (zAreEqual || !z10) {
                                            arrayList3 = arrayList2;
                                            arrayList4 = arrayList;
                                            arrayList4.add(lx1jIAXYSYCVY);
                                        } else {
                                            arrayList3 = arrayList2;
                                            arrayList3.add(lx1jIAXYSYCVY);
                                            arrayList4 = arrayList;
                                        }
                                        arrayList6 = arrayList3;
                                        arrayList5 = arrayList4;
                                        it3 = it2;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                    }
                                    lx1jIAXYSYCVY.dhljW(asJsonObject);
                                    bv3FS.zDWsfFRp(mY3jR).oZ7qYn("tempEvent.payload  after removal- >>>>>>" + lx1jIAXYSYCVY.getPayload(), new Object[0]);
                                } catch (Exception e11) {
                                    e = e11;
                                    Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(e, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
                                }
                                z10 = false;
                            } catch (Exception e12) {
                                e = e12;
                                str3 = str3;
                                z10 = false;
                                Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(e, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
                                AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp7 = Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL);
                                if (config != null) {
                                    isBankPushEnabled = config.getIsBankPushEnabled();
                                } else {
                                    isBankPushEnabled = null;
                                }
                                c1573AAnYcstZDWsfFRp7.oZ7qYn("isBankPush >>>> - >>>>>>" + z10 + ">>>config?.isBankPushEnabled" + isBankPushEnabled, new Object[0]);
                                if (config != null) {
                                    zAreEqual = Intrinsics.areEqual(config.getIsBankPushEnabled(), Boolean.TRUE);
                                } else {
                                    zAreEqual = false;
                                }
                                if (zAreEqual) {
                                    arrayList3 = arrayList2;
                                    arrayList4 = arrayList;
                                    arrayList4.add(lx1jIAXYSYCVY);
                                } else {
                                    arrayList3 = arrayList2;
                                    arrayList4 = arrayList;
                                    arrayList4.add(lx1jIAXYSYCVY);
                                }
                                arrayList6 = arrayList3;
                                arrayList5 = arrayList4;
                                it3 = it2;
                                str = str;
                                str2 = str2;
                                str3 = str3;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            str = str;
                            str2 = str2;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        arrayList2 = arrayList6;
                        z10 = false;
                        Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(e, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
                        AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp8 = Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL);
                        if (config != null) {
                            isBankPushEnabled = config.getIsBankPushEnabled();
                        } else {
                            isBankPushEnabled = null;
                        }
                        c1573AAnYcstZDWsfFRp8.oZ7qYn("isBankPush >>>> - >>>>>>" + z10 + ">>>config?.isBankPushEnabled" + isBankPushEnabled, new Object[0]);
                        if (config != null) {
                            zAreEqual = Intrinsics.areEqual(config.getIsBankPushEnabled(), Boolean.TRUE);
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            arrayList3 = arrayList2;
                            arrayList4 = arrayList;
                            arrayList4.add(lx1jIAXYSYCVY);
                        } else {
                            arrayList3 = arrayList2;
                            arrayList4 = arrayList;
                            arrayList4.add(lx1jIAXYSYCVY);
                        }
                        arrayList6 = arrayList3;
                        arrayList5 = arrayList4;
                        it3 = it2;
                        str = str;
                        str2 = str2;
                        str3 = str3;
                    }
                } catch (Exception e15) {
                    e = e15;
                    arrayList = arrayList5;
                }
            } catch (Exception e16) {
                e = e16;
                str = str;
                str2 = str2;
                str3 = str3;
                arrayList = arrayList5;
                arrayList2 = arrayList6;
                it2 = it3;
            }
            AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp9 = Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL);
            if (config != null) {
                isBankPushEnabled = config.getIsBankPushEnabled();
            } else {
                isBankPushEnabled = null;
            }
            c1573AAnYcstZDWsfFRp9.oZ7qYn("isBankPush >>>> - >>>>>>" + z10 + ">>>config?.isBankPushEnabled" + isBankPushEnabled, new Object[0]);
            if (config != null) {
                zAreEqual = Intrinsics.areEqual(config.getIsBankPushEnabled(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                arrayList3 = arrayList2;
                arrayList4 = arrayList;
                arrayList4.add(lx1jIAXYSYCVY);
            } else {
                arrayList3 = arrayList2;
                arrayList4 = arrayList;
                arrayList4.add(lx1jIAXYSYCVY);
            }
            arrayList6 = arrayList3;
            arrayList5 = arrayList4;
            it3 = it2;
            str = str;
            str2 = str2;
            str3 = str3;
        }
        ArrayList arrayList7 = arrayList5;
        ArrayList arrayList8 = arrayList6;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bv3FS bv3FS2 = Bv3FS.eszJ2B0a;
        LNd998w.MY3jR mY3jR3 = LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS2.zDWsfFRp(mY3jR3).oZ7qYn(">>>>normal event " + arrayList7, new Object[0]);
        bv3FS2.zDWsfFRp(mY3jR3).oZ7qYn(">>>>>>bankPsuhTemplist event " + arrayList8, new Object[0]);
        linkedHashMap.put("normalEventList", arrayList7);
        linkedHashMap.put("bankPushEventList", arrayList8);
        return linkedHashMap;
    }

    public final void ivfTYNl(List list, RFQ3AA8 config, LNd998w.MY3jR sdkType) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Lx1jI lx1jI = (Lx1jI) it2.next();
            eLbhX59K = new ArrayList();
            aXYSYCVY(lx1jI.getDeviceId(), "deviceId");
            aXYSYCVY(lx1jI.getQ7.SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID java.lang.String(), SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID);
            aXYSYCVY(Long.valueOf(lx1jI.getDeviceDateTime()), "deviceDateTime");
            aXYSYCVY(lx1jI.getClientId(), "clientId");
            aXYSYCVY(lx1jI.getMessageVersion(), "messageVersion");
            aXYSYCVY(lx1jI.getUploadTime(), "uploadTime");
            aXYSYCVY(lx1jI.getAppVersion(), "appVersion");
            aXYSYCVY(lx1jI.getAppLanguage(), "appLanguage");
            aXYSYCVY(lx1jI.getLastAppOpenDate(), "lastAppOpenDate");
            aXYSYCVY(lx1jI.getOsType(), "osType");
            aXYSYCVY(lx1jI.getOsVersion(), "osVersion");
            aXYSYCVY(lx1jI.getModel(), "model");
            aXYSYCVY(lx1jI.getBrand(), "brand");
            if (Intrinsics.areEqual(config.getIsLocationEnable(), Boolean.TRUE)) {
                aXYSYCVY(lx1jI.getLongitude(), "longitude");
                aXYSYCVY(lx1jI.getLatitude(), "latitude");
            }
            aXYSYCVY(lx1jI.getAdvertisementId(), "advertisementId");
            aXYSYCVY(lx1jI.getCom.paytm.contactsSdk.constant.ContactsConstant.IP java.lang.String(), ContactsConstant.IP);
            aXYSYCVY(lx1jI.getCarrier(), "carrier");
            aXYSYCVY(lx1jI.getConnectionType(), "connectionType");
            aXYSYCVY(lx1jI.getSdkVersion(), "sdkVersion");
            if (eLbhX59K.size() > 0) {
                Iterator it3 = eLbhX59K.iterator();
                int i10 = 0;
                String str3 = "";
                String str4 = str3;
                while (it3.hasNext()) {
                    int i11 = i10 + 1;
                    it3.next();
                    Object obj = eLbhX59K.get(i10);
                    if (i10 == 0) {
                        str = (String) obj;
                    } else {
                        str = ", " + obj;
                    }
                    str3 = str3 + str;
                    Object obj2 = eLbhX59K.get(i10);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    if (eLbhX59K((String) obj2)) {
                        if (Intrinsics.areEqual(str4, "")) {
                            str2 = (String) eLbhX59K.get(i10);
                        } else {
                            str2 = ", " + eLbhX59K.get(i10);
                        }
                        str4 = str4 + str2;
                    }
                    i10 = i11;
                }
                LNd998w lNd998w = LNd998w.eszJ2B0a;
                String str5 = "(" + lNd998w.eLbhX59K(sdkType) + ") SignalSDKLog - Event[" + lx1jI.getEventType() + "] is missing the following OPTIONAL fields - " + str3;
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                bv3FS.zDWsfFRp(sdkType).uTIfLNK0(str5, new Object[0]);
                if (!Intrinsics.areEqual(str4, "")) {
                    bv3FS.zDWsfFRp(sdkType).aXYSYCVY("(" + lNd998w.eLbhX59K(sdkType) + ") SignalSDKLog - (During upload)  Event[" + lx1jI.getEventType() + "] is missing the following REQUIRED fields - " + str4, new Object[0]);
                }
            }
        }
    }

    public final String zDWsfFRp(List list, RFQ3AA8 config, int i10, LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Lx1jI lx1jI = (Lx1jI) it2.next();
            Lx1jI lx1jIAXYSYCVY = Lx1jI.aXYSYCVY(lx1jI, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -1, 63, null);
            try {
                lx1jIAXYSYCVY.dhljW(JsonParser.parseString(String.valueOf(lx1jIAXYSYCVY.getPayload())).getAsJsonObject());
            } catch (Exception e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
            }
            lx1jIAXYSYCVY.oFBLnx7(Long.valueOf(Jg4Z0Io9.eszJ2B0a.eszJ2B0a()));
            lx1jI.oFBLnx7(lx1jIAXYSYCVY.getUploadTime());
            lx1jIAXYSYCVY.zlPyDfl(lx1jI.getDeviceId() + "_" + lx1jIAXYSYCVY.getUploadTime() + "_" + i10);
            lx1jIAXYSYCVY.m7KrVcu(null);
            AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.SIGNAL);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("tempEvent - >>>>>>");
            sb2.append(lx1jIAXYSYCVY);
            c1573AAnYcstZDWsfFRp.oZ7qYn(sb2.toString(), new Object[0]);
            arrayList.add(lx1jIAXYSYCVY);
        }
        ivfTYNl(arrayList, config, sdkType);
        return aXYSYCVY.toJson(arrayList);
    }

    public final void osx7Pl0E(String str, RFQ3AA8 config, LNd998w.MY3jR sdkType) {
        String str2;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        eLbhX59K = new ArrayList();
        aXYSYCVY(config.getDeviceId(), "deviceId");
        aXYSYCVY(config.getClientName(), "clientId");
        aXYSYCVY(config.getMessageVersion(), "messageVersion");
        aXYSYCVY(config.getAppVersion(), "appVersion");
        aXYSYCVY(config.getLastAppOpenDate(), "lastAppOpenDate");
        aXYSYCVY(config.getOsType(), vCeOCsg.UoOmfnVg);
        aXYSYCVY(config.getOsVersion(), "osVersion");
        aXYSYCVY(config.getModel(), "model");
        aXYSYCVY(config.getBrand(), "brand");
        if (eLbhX59K.size() > 0) {
            Iterator it2 = eLbhX59K.iterator();
            int i10 = 0;
            String str3 = "";
            while (it2.hasNext()) {
                int i11 = i10 + 1;
                it2.next();
                Object obj = eLbhX59K.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (eLbhX59K((String) obj)) {
                    if (Intrinsics.areEqual(str3, "")) {
                        str2 = (String) eLbhX59K.get(i10);
                    } else {
                        str2 = ", " + eLbhX59K.get(i10);
                    }
                    str3 = str3 + str2;
                }
                i10 = i11;
            }
            if (Intrinsics.areEqual(str3, "")) {
                return;
            }
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).aXYSYCVY("SignalSDKLog - (During save to DB) Config for [" + str + "] is missing the following REQUIRED fields - " + str3 + " payload: " + config, new Object[0]);
        }
    }
}
