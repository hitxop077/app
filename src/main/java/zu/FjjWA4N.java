package zu;

import Z9.Ic4QO;
import Z9.KeEzd6Yp;
import Z9.Ncz6mJ;
import android.app.Activity;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import klo.yui.bnm.NativeInteractor;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceRecognitionVerdict;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DoAffirmationResponse;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class FjjWA4N extends SuspendLambda implements Function2 {
    public final /* synthetic */ AL02fFI ihueSqAL;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FjjWA4N(String str, Continuation continuation, AL02fFI aL02fFI) {
        super(2, continuation);
        this.ihueSqAL = aL02fFI;
        this.zhrt = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.util.ArrayList] */
    public static final void ihueSqAL(AL02fFI aL02fFI, CommonRequest commonRequest, Ref.BooleanRef booleanRef, String str, String protecttBioId, DoAffirmationResponse doAffirmationResponse) {
        List listEmptyList;
        ?? EmptyList;
        AppProtecttInteractorContract.PlayIntegrity playIntegrity;
        N5ObrQe.zEOlKnWY = true;
        if (doAffirmationResponse != null) {
            if (StringsKt.equals$default(doAffirmationResponse.getStatus(), cGjUweLtXwkulA.qTWC, false, 2, null)) {
                String str2 = N5ObrQe.ocNj + "|Do-R" + Ncz6mJ.aNB31q();
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                N5ObrQe.ocNj = str2;
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                nativeInteractor.setGetNetworkAddress(doAffirmationResponse.getNetworkAddress());
                vu.U080F.dUI84(new ArrayList());
                Intrinsics.checkNotNull("online");
                vu.U080F.uTIfLNK0("online", "app_protectt_threatDetectedFlag");
                String sessionId = doAffirmationResponse.getSessionId();
                Intrinsics.checkNotNull(sessionId);
                nativeInteractor.setSessionToken(sessionId);
                N5ObrQe.m4aa5ctU = doAffirmationResponse.getServerCurrentTimestamp();
                aL02fFI.getClass();
                try {
                    N5ObrQe.hqct5 = doAffirmationResponse.getValidateDeviceRetryRequired();
                    Rule ruleGA0EO = N5ObrQe.b21f != null ? Ic4QO.gA0EO(1004) : null;
                    if (doAffirmationResponse.getCloudProjectNum().length() > 0 && ruleGA0EO != null) {
                        String cloudProjectNum = doAffirmationResponse.getCloudProjectNum();
                        Intrinsics.checkNotNullParameter(cloudProjectNum, "<set-?>");
                        N5ObrQe.uNh1 = cloudProjectNum;
                        DeviceRecognitionVerdict deviceRecognitionVerdict = doAffirmationResponse.getDeviceRecognitionVerdict();
                        vu.U080F.uTIfLNK0(Boolean.valueOf(doAffirmationResponse.getValidateDeviceRetryRequired()), "device_validation_retry");
                        if (doAffirmationResponse.getValidateDeviceRetryRequired()) {
                            Intrinsics.checkNotNullParameter("", "devInfo");
                            if (!Intrinsics.areEqual("", p497q7.SFMiYa.SMS_CONSENT_LIST_V2)) {
                                vu.U080F.uTIfLNK0("", "app_protectt_Device_Info");
                            }
                            AppProtecttInteractorContract.PlayIntegrity playIntegrity2 = AL02fFI.eLbhX59K;
                            if (playIntegrity2 != null) {
                                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity);
                                playIntegrity2.showIntegrityRetry(true, currentActivity);
                            }
                        } else if (deviceRecognitionVerdict == null || deviceRecognitionVerdict.isEmpty()) {
                            Intrinsics.checkNotNullParameter("", "devInfo");
                            if (!Intrinsics.areEqual("", p497q7.SFMiYa.SMS_CONSENT_LIST_V2)) {
                                vu.U080F.uTIfLNK0("", "app_protectt_Device_Info");
                            }
                            Z9.ANa7XE.bsO5Vo(2);
                        } else {
                            String string = vu.U080F.aXYSYCVY("", "app_protectt_Device_Info").toString();
                            if ((string == null || string.length() == 0) && doAffirmationResponse.getDeviceRecognitionVerdict() != null) {
                                DeviceRecognitionVerdict deviceRecognitionVerdict2 = doAffirmationResponse.getDeviceRecognitionVerdict();
                                ArrayList arrayList = new ArrayList();
                                String basicIntegrity = deviceRecognitionVerdict2 != null ? deviceRecognitionVerdict2.getBasicIntegrity() : null;
                                if (basicIntegrity != null && basicIntegrity.length() != 0) {
                                    arrayList.add(StringsKt.trim((CharSequence) basicIntegrity).toString());
                                }
                                String deviceIntegrity = deviceRecognitionVerdict2 != null ? deviceRecognitionVerdict2.getDeviceIntegrity() : null;
                                if (deviceIntegrity != null && deviceIntegrity.length() != 0) {
                                    arrayList.add(StringsKt.trim((CharSequence) deviceIntegrity).toString());
                                }
                                String strongIntegrity = deviceRecognitionVerdict2 != null ? deviceRecognitionVerdict2.getStrongIntegrity() : null;
                                if (strongIntegrity != null && strongIntegrity.length() != 0) {
                                    arrayList.add(StringsKt.trim((CharSequence) strongIntegrity).toString());
                                }
                                String devInfo = arrayList.toString();
                                Intrinsics.checkNotNullParameter(devInfo, "devInfo");
                                if (!Intrinsics.areEqual(devInfo, p497q7.SFMiYa.SMS_CONSENT_LIST_V2)) {
                                    vu.U080F.uTIfLNK0(devInfo, "app_protectt_Device_Info");
                                }
                            }
                            String string2 = vu.U080F.aXYSYCVY("", "app_protectt_Device_Info").toString();
                            if (string2.toString().length() > 0 && (playIntegrity = AL02fFI.eLbhX59K) != null) {
                                playIntegrity.getIntegrityStatus(string2.toString());
                            }
                        }
                    }
                } catch (Exception e10) {
                    LogUtil logUtil = LogUtil.INSTANCE;
                    String TAG = aL02fFI.aXYSYCVY;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    logUtil.error(TAG, e10.toString(), e10);
                }
                try {
                    String langCode = doAffirmationResponse.getLangCode();
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
                    DeviceDetails deviceDetails = commonRequest.getDeviceDetails();
                    Intrinsics.checkNotNull(deviceDetails);
                    deviceDetails.getRootStatus();
                    doAffirmationResponse.getRootStatus();
                    doAffirmationResponse.getIsblacklisting();
                    logUtil2.getClass();
                    String string3 = vu.U080F.aXYSYCVY("", "app_protectt_Language_List").toString();
                    if (langCode.length() == 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        JSONArray jSONArray = new JSONArray(langCode);
                        int length = jSONArray.length();
                        ArrayList arrayList2 = new ArrayList(length);
                        for (int i10 = 0; i10 < length; i10++) {
                            arrayList2.add(jSONArray.getString(i10));
                        }
                        listEmptyList = arrayList2;
                    }
                    if (string3 == null || string3.length() == 0) {
                        EmptyList = CollectionsKt.emptyList();
                    } else {
                        JSONArray jSONArray2 = new JSONArray(string3);
                        int length2 = jSONArray2.length();
                        EmptyList = new ArrayList(length2);
                        for (int i11 = 0; i11 < length2; i11++) {
                            EmptyList.add(jSONArray2.getString(i11));
                        }
                    }
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    Objects.toString(listEmptyList);
                    logUtil3.getClass();
                    Objects.toString(EmptyList);
                    if (!Intrinsics.areEqual(CollectionsKt.toSet(listEmptyList), CollectionsKt.toSet(EmptyList)) && !listEmptyList.isEmpty()) {
                        Intrinsics.checkNotNull("27-02-1970 12:00:00");
                        vu.U080F.uTIfLNK0("27-02-1970 12:00:00", "app_protectt_dateTimeForRuleConfigAPI");
                        Intrinsics.checkNotNull(langCode);
                        vu.U080F.uTIfLNK0(langCode, "app_protectt_Language_List");
                        booleanRef.element = true;
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new IDClkQ0(aL02fFI, null), 2, null);
                    }
                } catch (Exception e11) {
                    LogUtil.error$default(LogUtil.INSTANCE, "MLanaguage", "Failed to compare language lists: " + e11.getMessage(), null, 4, null);
                }
                if (Intrinsics.areEqual(str, "Y") && protecttBioId != null) {
                    Intrinsics.checkNotNullParameter(protecttBioId, "protecttBioId");
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new B7egvu(protecttBioId, null, aL02fFI), 2, null);
                }
                kotlinx.coroutines.OhhnIqrf ohhnIqrf = kotlinx.coroutines.OhhnIqrf.njNibPNp;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new PNhZ1c(aL02fFI, commonRequest, doAffirmationResponse, null), 2, null);
                LogUtil logUtil4 = LogUtil.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
                doAffirmationResponse.getHarmfulListLastRuleModify();
                logUtil4.getClass();
                kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MNBnd(aL02fFI, null), 2, null);
                try {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new VX4rr(aL02fFI, null), 2, null);
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new OhhnIqrf(aL02fFI, null), 2, null);
                    aL02fFI.eszJ2B0a.zhrt();
                    boolean z10 = KeEzd6Yp.eszJ2B0a;
                    Boolean ruleUpdateFlag = doAffirmationResponse.getRuleUpdateFlag();
                    Intrinsics.checkNotNull(ruleUpdateFlag);
                    KeEzd6Yp.qLLw0g = ruleUpdateFlag;
                    try {
                        Boolean ruleUpdateFlag2 = doAffirmationResponse.getRuleUpdateFlag();
                        Intrinsics.checkNotNull(ruleUpdateFlag2);
                        if (!ruleUpdateFlag2.booleanValue() || booleanRef.element) {
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Bu.JQAVH(aL02fFI.eszJ2B0a, null), 2, null);
                        } else {
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new IDClkQ0(aL02fFI, null), 2, null);
                        }
                        return;
                    } catch (Exception e12) {
                        LogUtil logUtil5 = LogUtil.INSTANCE;
                        String str3 = aL02fFI.aXYSYCVY;
                        Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                        logUtil5.error(str3, e12.toString(), e12);
                        return;
                    }
                } catch (Exception e13) {
                    LogUtil logUtil6 = LogUtil.INSTANCE;
                    String str4 = aL02fFI.aXYSYCVY;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                    logUtil6.error(str4, "Error: callDoAffirmation==>> " + e13.getMessage(), e13);
                    return;
                }
            }
        }
        if (doAffirmationResponse != null) {
            aL02fFI.eszJ2B0a.yDLVZ(new Response(-8, doAffirmationResponse.getStatus(), "callDoAffirmation Trust else" + doAffirmationResponse.getStatusDesc() + " --- Error code: 503"));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FjjWA4N(this.zhrt, continuation, this.ihueSqAL);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AL02fFI aL02fFI = this.ihueSqAL;
        return new FjjWA4N(this.zhrt, (Continuation) obj2, aL02fFI).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:3:0x0008, B:5:0x0019, B:7:0x001f, B:12:0x002e, B:14:0x003e, B:19:0x0049, B:23:0x005e, B:26:0x0084, B:27:0x0087, B:29:0x008e, B:31:0x0094, B:33:0x00a0, B:35:0x00aa, B:37:0x0139, B:38:0x013d, B:22:0x005a), top: B:43:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        List listSplit$default;
        List listEszJ2B0a;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            this.ihueSqAL.qLLw0g(this.zhrt);
            kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2J = N5ObrQe.hSmIs;
            String str = (qq2TyU2J == null || (listEszJ2B0a = qq2TyU2J.eszJ2B0a()) == null) ? null : (String) CollectionsKt.lastOrNull(listEszJ2B0a);
            if (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null)) == null) {
                pair = TuplesKt.to(null, null);
            } else {
                if (listSplit$default.size() < 2) {
                    listSplit$default = null;
                }
                if (listSplit$default == null || (pair = TuplesKt.to(listSplit$default.get(0), listSplit$default.get(1))) == null) {
                    pair = TuplesKt.to(null, null);
                }
            }
            final String str2 = (String) pair.component1();
            final String str3 = (String) pair.component2();
            final CommonRequest commonRequest = new CommonRequest();
            MkXy0K3 mkXy0K3 = MkXy0K3.eLbhX59K;
            Intrinsics.checkNotNull(mkXy0K3);
            DeviceDetails deviceDetailsIvfTYNl = mkXy0K3.ivfTYNl();
            if (Intrinsics.areEqual(str3, "N") && str2 != null) {
                deviceDetailsIvfTYNl.setPbid(str2);
            }
            commonRequest.setDeviceDetails(deviceDetailsIvfTYNl);
            commonRequest.setRequestInfo(MkXy0K3.eLbhX59K != null ? MkXy0K3.zDWsfFRp() : null);
            commonRequest.setClientInfoHandshake(N5ObrQe.tJtGp6b);
            ClientInfo clientInfo = N5ObrQe.tJtGp6b;
            Integer numBoxInt = clientInfo != null ? Boxing.boxInt(clientInfo.getChannelId()) : null;
            Intrinsics.checkNotNull(numBoxInt);
            commonRequest.setChannelId(numBoxInt.intValue());
            commonRequest.setAppVersionCode(Integer.parseInt(vu.U080F.aXYSYCVY(13, "app_protectt_appversioncode").toString()));
            String str4 = N5ObrQe.ocNj + "|Do-C" + Ncz6mJ.aNB31q();
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            N5ObrQe.ocNj = str4;
            Intrinsics.checkNotNull("online");
            vu.U080F.uTIfLNK0("online", "app_protectt_threatDetectedFlag");
            Intrinsics.checkNotNull("this is online flow");
            vu.U080F.uTIfLNK0("this is online flow", "app_protectt_threatDetectedReasion");
            commonRequest.setMobileSessionDetails(Ncz6mJ.asrpyB());
            commonRequest.setLastRuleModify(vu.U080F.aXYSYCVY("", "app_protectt_dateTimeForRuleConfigAPI").toString());
            commonRequest.setLastCommit("efc9c1fa4bfdaeea018609018128bcf34a82b0fd");
            commonRequest.setBuildTime("2026-10-21 07:12:18");
            commonRequest.setSdkVersion("4.29(3)");
            commonRequest.setHashTrust("");
            MkXy0K3 mkXy0K4 = MkXy0K3.eLbhX59K;
            Intrinsics.checkNotNull(mkXy0K4);
            commonRequest.setInstallationDetails(mkXy0K4.aXYSYCVY());
            commonRequest.setTestTrust("");
            ClientInfo clientInfo2 = N5ObrQe.tJtGp6b;
            String appVersionName = clientInfo2 != null ? clientInfo2.getAppVersionName() : null;
            Intrinsics.checkNotNull(appVersionName);
            commonRequest.setAppVersion(appVersionName);
            commonRequest.setArchitecture((String) KPH7ZX6.eLbhX59K.getValue());
            commonRequest.setVbsFlag(Z9.ANa7XE.qTUhfZ());
            commonRequest.setHarmfulListLastRuleModify(vu.U080F.aXYSYCVY("", "app_protectt_harmfulListLastRuleModify").toString());
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            final AL02fFI aL02fFI = this.ihueSqAL;
            com.android.volley.Response.Listener listener = new com.android.volley.Response.Listener() { // from class: zu.AjKBk
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj2) {
                    FjjWA4N.ihueSqAL(aL02fFI, commonRequest, booleanRef, str3, str2, (DoAffirmationResponse) obj2);
                }
            };
            final AL02fFI aL02fFI2 = this.ihueSqAL;
            final String str5 = this.zhrt;
            Jg4Z0Io9.osx7Pl0E(commonRequest, listener, new com.android.volley.Response.ErrorListener() { // from class: zu.Wg91SLQ
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    FjjWA4N.ihueSqAL(aL02fFI2, str5, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String str6 = this.ihueSqAL.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p(...)");
            logUtil.error(str6, "DoAffirmation ===>>>: " + e10, e10);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(final AL02fFI aL02fFI, final String str, VolleyError volleyError) {
        String str2;
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        if (volleyError != null) {
            volleyError.toString();
        }
        logUtil.getClass();
        int iEszJ2B0a = F2eIDhA8.eszJ2B0a(volleyError);
        if (iEszJ2B0a == 401) {
            if (Ncz6mJ.ivfTYNl) {
                return;
            }
            FsJiNjAN authListener = new FsJiNjAN(aL02fFI, str);
            Intrinsics.checkNotNullParameter(authListener, "authListener");
            Intrinsics.checkNotNullParameter("ID9", "from");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(iEszJ2B0a, "ID9", authListener, null), 2, null);
            return;
        }
        if (volleyError != null) {
            String message = volleyError.getMessage();
            String localizedMessage = volleyError.getLocalizedMessage();
            String string = localizedMessage != null ? localizedMessage.toString() : null;
            NetworkResponse networkResponse = volleyError.networkResponse;
            str2 = volleyError + "|" + message + "|" + string + "|" + (networkResponse != null ? Integer.valueOf(networkResponse.statusCode).toString() : null);
            Z9.ANa7XE.egsKh(new Runnable() { // from class: zu.ZIAa4n
                @Override // java.lang.Runnable
                public final void run() {
                    FjjWA4N.ihueSqAL(aL02fFI, str);
                }
            }, volleyError);
        } else {
            str2 = "";
        }
        N5ObrQe n5ObrQe = aL02fFI.eszJ2B0a;
        if (str2.length() == 0) {
            str2 = "error msg is null";
        }
        n5ObrQe.yDLVZ(new Response(-9, "F", "callDoAffirmation errorcode else  Error code: " + iEszJ2B0a + "||" + ((Object) str2)));
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, String publicKey) {
        int i10 = KPH7ZX6.oZ7qYn;
        if (i10 < 2) {
            KPH7ZX6.oZ7qYn = i10 + 1;
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = KPH7ZX6.eszJ2B0a;
            logUtil.getClass();
            aL02fFI.getClass();
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FjjWA4N(publicKey, null, aL02fFI), 2, null);
        }
    }
}
