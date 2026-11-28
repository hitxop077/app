package com.paytmbank.erroranalytics;

import com.google.gson.Gson;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.erroranalytics.MY3jR;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import ku.XbU7b;
import p254i8.PBHawkEyeEngineRule;
import p254i8.PBHawkEyeMaskRegex;
import p254i8.PBHawkEyeRule;
import p497q7.FtRxP0tp;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: i8.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MY3jR.eszJ2B0a();
        }
    });
    public final HashSet eszJ2B0a = new HashSet();
    public final HashMap aXYSYCVY = new HashMap();
    public final HashMap eLbhX59K = new HashMap();

    public MY3jR() {
        BankAppManager.Companion companion = BankAppManager.INSTANCE;
        String string = companion.aXYSYCVY().getString("bankErrorSdkEngineRule", "{{\"whiteListedUsers\":[],\"rules\":[{\"eventType\":\"apiLog\",\"verticalName\":\"SIGNAL_SDK\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"appmanager_keys_fetch_time\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"localisation_keys_fetch_time\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"firebase-config-fetch\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"true_time_difference\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"TrueTimeApiLog\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"TrueTimeApiError\",\"block\":true},{\"eventType\":\"performanceLog\",\"clientId\":\"androidapp\"},{\"eventType\":\"localError\",\"flowName\":\"fb-realtime\",\"block\":true},{\"verticalName\":\"COMS\",\"eventType\":\"localError\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"common_sms_listener_work_start\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"sms_sdk_work_upload\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"sms_sdk_work_wake_up\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"common_sms_work_timeout\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"diff_from_msg_received\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"Task-Logging\"},{\"eventType\":\"apiLog\",\"flowName\":\"Task-Logging\"},{\"eventType\":\"localError\",\"flowName\":\"Task-Enqueue\"},{\"eventType\":\"apiLog\",\"flowName\":\"Task-Enqueue\"},{\"eventType\":\"localError\",\"flowName\":\"common_sms_listener_work\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"APP_LAUNCH\",\"block\":true},{\"eventType\":\"localError\",\"flowName\":\"common_sms_worker_start\"},{\"eventType\":\"localError\",\"flowName\":\"common_sms_worker_end\"},{\"eventType\":\"localError\",\"flowName\":\"Sms-Task-Summary\"},{\"eventType\":\"localError\",\"flowName\":\"Summary-SmsUploadTask\"},{\"eventType\":\"localError\",\"flowName\":\"Summary-FraudSmsTask\"}]}");
        if (string != null) {
            try {
                PBHawkEyeEngineRule pBHawkEyeEngineRule = (PBHawkEyeEngineRule) new Gson().fromJson(string, PBHawkEyeEngineRule.class);
                if (pBHawkEyeEngineRule != null) {
                    Intrinsics.checkNotNull(pBHawkEyeEngineRule);
                    ivfTYNl(pBHawkEyeEngineRule);
                    companion.aXYSYCVY().getBoolean("bankErrorSdkIsFilterEnabled", false);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static final CharSequence aXYSYCVY(PBHawkEyeMaskRegex pBHawkEyeMaskRegex, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        String value = matchResult.getValue();
        int bodyMaskPercent = (int) ((((double) pBHawkEyeMaskRegex.getBodyMaskPercent()) / ((double) 100)) * ((double) value.length()));
        String strRepeat = StringsKt.repeat(XbU7b.ANY_MARKER, bodyMaskPercent);
        String strSubstring = value.substring(bodyMaskPercent);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strRepeat + strSubstring;
    }

    public static String eLbhX59K(String piiDataBody, final PBHawkEyeMaskRegex maskRegex) {
        Intrinsics.checkNotNullParameter(piiDataBody, "piiDataBody");
        Intrinsics.checkNotNullParameter(maskRegex, "maskRegex");
        String bodyMaskRegex = maskRegex.getBodyMaskRegex();
        if (bodyMaskRegex == null) {
            return piiDataBody;
        }
        if (bodyMaskRegex.length() <= 0) {
            bodyMaskRegex = null;
        }
        if (bodyMaskRegex == null) {
            return piiDataBody;
        }
        Regex regex = new Regex(bodyMaskRegex);
        maskRegex.getBodyMaskPercent();
        maskRegex.getBodyMaskRegex();
        return regex.replace(piiDataBody, new Function1() { // from class: i8.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MY3jR.aXYSYCVY(maskRegex, (MatchResult) obj);
            }
        });
    }

    public static final MY3jR eszJ2B0a() {
        return new MY3jR();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0139  */
    /* JADX WARN: Code duplicated, block: B:63:0x014e  */
    public final void ivfTYNl(PBHawkEyeEngineRule pBHawkEyeEngineRule) {
        ArrayList rules;
        String loggingKey;
        String loggingValue;
        String loggingKey2;
        int size;
        int i10;
        String str;
        String str2;
        ArrayList rules2;
        ArrayList whiteListedUsers;
        if (pBHawkEyeEngineRule != null && (whiteListedUsers = pBHawkEyeEngineRule.getWhiteListedUsers()) != null) {
            int size2 = whiteListedUsers.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj = whiteListedUsers.get(i11);
                i11++;
                this.eszJ2B0a.add((String) obj);
            }
        }
        if (pBHawkEyeEngineRule != null && (rules2 = pBHawkEyeEngineRule.getRules()) != null) {
            rules2.toString();
        }
        if (pBHawkEyeEngineRule == null || (rules = pBHawkEyeEngineRule.getRules()) == null) {
            return;
        }
        int size3 = rules.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj2 = rules.get(i12);
            i12++;
            PBHawkEyeRule pBHawkEyeRule = (PBHawkEyeRule) obj2;
            StringBuilder sb2 = new StringBuilder();
            if (pBHawkEyeRule.getEventType() != null) {
                String eventType = pBHawkEyeRule.getEventType();
                Intrinsics.checkNotNull(eventType);
                String lowerCase = eventType.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                sb2.append(lowerCase);
            }
            if (pBHawkEyeRule.getFlowName() != null) {
                String flowName = pBHawkEyeRule.getFlowName();
                Intrinsics.checkNotNull(flowName);
                String lowerCase2 = flowName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                sb2.append(lowerCase2);
            }
            if (pBHawkEyeRule.getVerticalName() != null) {
                String verticalName = pBHawkEyeRule.getVerticalName();
                Intrinsics.checkNotNull(verticalName);
                String lowerCase3 = verticalName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                sb2.append(lowerCase3);
            }
            if (pBHawkEyeRule.getLoggingKey() == null || (loggingKey2 = pBHawkEyeRule.getLoggingKey()) == null) {
                loggingKey = pBHawkEyeRule.getLoggingKey();
                if (loggingKey != null && (loggingValue = pBHawkEyeRule.getLoggingValue()) != null) {
                    StringsKt.clear(sb2);
                    if (pBHawkEyeRule.getIsFromBankInternalModules() != null) {
                        sb2.append(pBHawkEyeRule.getIsFromBankInternalModules());
                    }
                    sb2.append(loggingKey);
                    String lowerCase4 = loggingValue.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    sb2.append(lowerCase4);
                    this.eLbhX59K.put(loggingKey, pBHawkEyeRule.getIsFromBankInternalModules());
                }
            } else {
                if (StringsKt.contains$default((CharSequence) loggingKey2, (CharSequence) ",", false, 2, (Object) null)) {
                    String loggingKey3 = pBHawkEyeRule.getLoggingKey();
                    List listSplit$default = loggingKey3 != null ? StringsKt.split$default((CharSequence) loggingKey3, new String[]{","}, false, 0, 6, (Object) null) : null;
                    String loggingValue2 = pBHawkEyeRule.getLoggingValue();
                    List listSplit$default2 = loggingValue2 != null ? StringsKt.split$default((CharSequence) loggingValue2, new String[]{","}, false, 0, 6, (Object) null) : null;
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder();
                    if (listSplit$default != null) {
                        size = listSplit$default.size();
                        i10 = 0;
                    } else {
                        size = 0;
                        i10 = 0;
                    }
                    while (i10 < size) {
                        if (listSplit$default != null && (str = (String) listSplit$default.get(i10)) != null && listSplit$default2 != null && (str2 = (String) listSplit$default2.get(i10)) != null) {
                            sb3.append(str);
                            String lowerCase5 = str2.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                            sb4.append(lowerCase5);
                        }
                        i10++;
                    }
                    StringsKt.clear(sb2);
                    if (pBHawkEyeRule.getIsFromBankInternalModules() != null) {
                        sb2.append(pBHawkEyeRule.getIsFromBankInternalModules());
                    }
                    sb2.append((CharSequence) sb3);
                    sb2.append((CharSequence) sb4);
                    HashMap map = this.eLbhX59K;
                    String loggingKey4 = pBHawkEyeRule.getLoggingKey();
                    Intrinsics.checkNotNull(loggingKey4);
                    map.put(loggingKey4, pBHawkEyeRule.getIsFromBankInternalModules());
                } else {
                    loggingKey = pBHawkEyeRule.getLoggingKey();
                    if (loggingKey != null) {
                        StringsKt.clear(sb2);
                        if (pBHawkEyeRule.getIsFromBankInternalModules() != null) {
                            sb2.append(pBHawkEyeRule.getIsFromBankInternalModules());
                        }
                        sb2.append(loggingKey);
                        String lowerCase6 = loggingValue.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                        sb2.append(lowerCase6);
                        this.eLbhX59K.put(loggingKey, pBHawkEyeRule.getIsFromBankInternalModules());
                    }
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() > 0) {
                HashMap map2 = this.aXYSYCVY;
                Boolean block = pBHawkEyeRule.getBlock();
                map2.put(string, Boolean.valueOf(block != null ? block.booleanValue() : false));
            }
            Objects.toString(this.aXYSYCVY.keySet());
        }
    }

    public final boolean osx7Pl0E(PBHawkeyeErrorHandler.PBHawkEyePayload payload, boolean z10) {
        PBHawkEyeUploadManager hawkEyeUploadManager;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ArrayList arrayListZDWsfFRp = zDWsfFRp(payload, z10);
        if (FtRxP0tp.dUI84()) {
            return true;
        }
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        PBHawkEyeUploadManager hawkEyeUploadManager2 = companion.getInstance().getHawkEyeUploadManager();
        if (hawkEyeUploadManager2 != null && hawkEyeUploadManager2.isBuildTypeLaunchTime() && ((hawkEyeUploadManager = companion.getInstance().getHawkEyeUploadManager()) == null || !hawkEyeUploadManager.isFilterEnabledFromDebugSetting())) {
            return true;
        }
        HashSet hashSet = this.eszJ2B0a;
        PBHawkEyeUploadManager hawkEyeUploadManager3 = companion.getInstance().getHawkEyeUploadManager();
        if (!hashSet.contains(Lx1jI.mdZSo(hawkEyeUploadManager3 != null ? hawkEyeUploadManager3.getAppContext() : null)) && !arrayListZDWsfFRp.isEmpty()) {
            int size = arrayListZDWsfFRp.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayListZDWsfFRp.get(i10);
                i10++;
                if (this.aXYSYCVY.containsKey((String) obj)) {
                    if (!arrayListZDWsfFRp.isEmpty()) {
                        int size2 = arrayListZDWsfFRp.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj2 = arrayListZDWsfFRp.get(i11);
                            i11++;
                            Object orDefault = this.aXYSYCVY.getOrDefault((String) obj2, Boolean.FALSE);
                            Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
                            if (((Boolean) orDefault).booleanValue()) {
                                return false;
                            }
                        }
                    }
                    return BankAppManager.INSTANCE.aXYSYCVY().getBoolean("bankErrorSdkIsFilterEnabled", false);
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0187  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:132:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:143:0x0201  */
    /* JADX WARN: Code duplicated, block: B:157:0x022b  */
    /* JADX WARN: Code duplicated, block: B:168:0x024f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:82:0x013f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0163  */
    public final ArrayList zDWsfFRp(PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload, boolean z10) {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        String lowerCase4;
        String lowerCase5;
        String lowerCase6;
        String lowerCase7;
        String lowerCase8;
        String lowerCase9;
        String lowerCase10;
        String lowerCase11;
        String lowerCase12;
        String lowerCase13;
        ArrayList arrayList = new ArrayList();
        String eventType = pBHawkEyePayload.getEventType();
        if (eventType == null || eventType.length() == 0) {
            lowerCase = null;
        } else {
            String eventType2 = pBHawkEyePayload.getEventType();
            if (eventType2 != null) {
                lowerCase = eventType2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } else {
                lowerCase = "";
            }
            arrayList.add(lowerCase);
        }
        String flownName = pBHawkEyePayload.getFlownName();
        if (flownName == null || flownName.length() == 0) {
            lowerCase2 = null;
        } else {
            String flownName2 = pBHawkEyePayload.getFlownName();
            if (flownName2 != null) {
                lowerCase2 = flownName2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 == null) {
                    lowerCase2 = "";
                }
            } else {
                lowerCase2 = "";
            }
            arrayList.add(lowerCase2);
        }
        String verticalName = pBHawkEyePayload.getVerticalName();
        if (verticalName == null || verticalName.length() == 0) {
            lowerCase3 = null;
        } else {
            String verticalName2 = pBHawkEyePayload.getVerticalName();
            if (verticalName2 != null) {
                lowerCase3 = verticalName2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (lowerCase3 == null) {
                    lowerCase3 = "";
                }
            } else {
                lowerCase3 = "";
            }
            arrayList.add(lowerCase3);
        }
        if (lowerCase2 != null && lowerCase3 != null) {
            arrayList.add(lowerCase2 + lowerCase3);
        }
        if (lowerCase != null && lowerCase3 != null) {
            arrayList.add(lowerCase + lowerCase3);
        }
        if (lowerCase != null && lowerCase2 != null) {
            arrayList.add(lowerCase + lowerCase2);
        }
        if (lowerCase != null && lowerCase2 != null && lowerCase3 != null) {
            arrayList.add(lowerCase + lowerCase2 + lowerCase3);
        }
        HashMap map = new HashMap();
        String customMessage = pBHawkEyePayload.getCustomMessage();
        if (customMessage != null && customMessage.length() != 0) {
            String customMessage2 = pBHawkEyePayload.getCustomMessage();
            if (customMessage2 != null) {
                lowerCase13 = customMessage2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase13, "toLowerCase(...)");
                if (lowerCase13 == null) {
                    lowerCase13 = "";
                }
            } else {
                lowerCase13 = "";
            }
            map.put("customMessage", lowerCase13);
        }
        String customMessage1 = pBHawkEyePayload.getCustomMessage1();
        if (customMessage1 != null && customMessage1.length() != 0) {
            String customMessage3 = pBHawkEyePayload.getCustomMessage1();
            if (customMessage3 != null) {
                lowerCase12 = customMessage3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase12, "toLowerCase(...)");
                if (lowerCase12 == null) {
                    lowerCase12 = "";
                }
            } else {
                lowerCase12 = "";
            }
            map.put("customMessage1", lowerCase12);
        }
        String customMessage4 = pBHawkEyePayload.getCustomMessage2();
        if (customMessage4 != null && customMessage4.length() != 0) {
            String customMessage5 = pBHawkEyePayload.getCustomMessage2();
            if (customMessage5 != null) {
                lowerCase11 = customMessage5.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase11, "toLowerCase(...)");
                if (lowerCase11 == null) {
                    lowerCase11 = "";
                }
            } else {
                lowerCase11 = "";
            }
            map.put("customMessage2", lowerCase11);
        }
        String flownName3 = pBHawkEyePayload.getFlownName();
        if (flownName3 != null && flownName3.length() != 0) {
            String flownName4 = pBHawkEyePayload.getFlownName();
            if (flownName4 != null) {
                lowerCase10 = flownName4.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
                if (lowerCase10 == null) {
                    lowerCase10 = "";
                }
            } else {
                lowerCase10 = "";
            }
            map.put("flowName", lowerCase10);
        }
        String verticalName3 = pBHawkEyePayload.getVerticalName();
        if (verticalName3 != null && verticalName3.length() != 0) {
            String verticalName4 = pBHawkEyePayload.getVerticalName();
            if (verticalName4 != null) {
                lowerCase9 = verticalName4.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                if (lowerCase9 == null) {
                    lowerCase9 = "";
                }
            } else {
                lowerCase9 = "";
            }
            map.put("verticalName", lowerCase9);
        }
        String screenName = pBHawkEyePayload.getScreenName();
        if (screenName != null) {
            if (!(screenName.length() == 0)) {
                String screenName2 = pBHawkEyePayload.getScreenName();
                if (screenName2 != null) {
                    lowerCase8 = screenName2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                    if (lowerCase8 == null) {
                        lowerCase8 = "";
                    }
                } else {
                    lowerCase8 = "";
                }
                map.put("screenName", lowerCase8);
            }
        }
        String errorMsg = pBHawkEyePayload.getErrorMsg();
        if (errorMsg != null) {
            if (!(errorMsg.length() == 0)) {
                String errorMsg2 = pBHawkEyePayload.getErrorMsg();
                if (errorMsg2 != null) {
                    lowerCase7 = errorMsg2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                    if (lowerCase7 == null) {
                        lowerCase7 = "";
                    }
                } else {
                    lowerCase7 = "";
                }
                map.put("errorMsg", lowerCase7);
            }
        }
        String uri = pBHawkEyePayload.getUri();
        if (uri != null && uri.length() != 0) {
            String uri2 = pBHawkEyePayload.getUri();
            if (uri2 != null) {
                lowerCase6 = uri2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                if (lowerCase6 == null) {
                    lowerCase6 = "";
                }
            } else {
                lowerCase6 = "";
            }
            map.put("uri", lowerCase6);
        }
        String appVersionCode = pBHawkEyePayload.getAppVersionCode();
        if (appVersionCode != null) {
            if (!(appVersionCode.length() == 0)) {
                String appVersionCode2 = pBHawkEyePayload.getAppVersionCode();
                if (appVersionCode2 != null) {
                    lowerCase5 = appVersionCode2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                    if (lowerCase5 == null) {
                        lowerCase5 = "";
                    }
                } else {
                    lowerCase5 = "";
                }
                map.put("appVersionCode", lowerCase5);
            }
        }
        String eventType3 = pBHawkEyePayload.getEventType();
        if (eventType3 != null && eventType3.length() != 0) {
            String eventType4 = pBHawkEyePayload.getEventType();
            if (eventType4 != null) {
                lowerCase4 = eventType4.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                if (lowerCase4 == null) {
                    lowerCase4 = "";
                }
            } else {
                lowerCase4 = "";
            }
            map.put("eventType", lowerCase4);
        }
        for (Map.Entry entry : this.eLbhX59K.entrySet()) {
            String str = (String) entry.getKey();
            String strValueOf = ((Boolean) entry.getValue()) != null ? String.valueOf(z10) : "";
            StringBuilder sb2 = new StringBuilder();
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) ",", false, 2, (Object) null)) {
                Iterator it2 = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).iterator();
                while (it2.hasNext()) {
                    sb2.append((String) map.getOrDefault((String) it2.next(), ""));
                }
                arrayList.add(strValueOf + StringsKt.replace$default(str, ",", "", false, 4, (Object) null) + ((Object) sb2));
            } else {
                arrayList.add(strValueOf + str + map.getOrDefault(str, ""));
            }
        }
        arrayList.toString();
        Objects.toString(this.aXYSYCVY.keySet());
        return arrayList;
    }
}
