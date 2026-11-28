package zu;

import Z9.GAJbYy;
import Z9.Ncz6mJ;
import Z9.Rdh1Vb;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DoAffirmationResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.HandShakeResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.PlayIntegrityDTO;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.PlayIntegrityResponse;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AL02fFI {
    public static AppProtecttInteractorContract.PlayIntegrity eLbhX59K;
    public final String aXYSYCVY;
    public final N5ObrQe eszJ2B0a;

    public AL02fFI(N5ObrQe view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.eszJ2B0a = view;
        kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, null, 6, null));
        this.aXYSYCVY = AL02fFI.class.getSimpleName();
    }

    public static final void aXYSYCVY(PlayIntegrityResponse playIntegrityResponse) {
        AppProtecttInteractorContract.PlayIntegrity playIntegrity;
        N5ObrQe.cCFdJ = false;
        N5ObrQe.vmuH++;
        if (playIntegrityResponse != null) {
            if (playIntegrityResponse.getSafetyNetResp() != null) {
                JSONObject jSONObject = new JSONObject(playIntegrityResponse.getSafetyNetResp());
                if (!jSONObject.isNull("deviceRecognitionVerdict")) {
                    String devInfo = jSONObject.get("deviceRecognitionVerdict").toString();
                    LogUtil.INSTANCE.getClass();
                    Intrinsics.checkNotNullParameter(devInfo, "devInfo");
                    if (!Intrinsics.areEqual(devInfo, p497q7.SFMiYa.SMS_CONSENT_LIST_V2)) {
                        vu.U080F.uTIfLNK0(devInfo, "app_protectt_Device_Info");
                    }
                    Z9.ANa7XE.ceTXybVl(devInfo, null);
                    AppProtecttInteractorContract.PlayIntegrity playIntegrity2 = eLbhX59K;
                    if (playIntegrity2 != null) {
                        Intrinsics.checkNotNull(playIntegrity2);
                        playIntegrity2.getIntegrityStatus(devInfo);
                    }
                } else if (jSONObject.isNull("deviceRecognitionVerdict") && !jSONObject.isNull("timestampMillis")) {
                    LogUtil.INSTANCE.getClass();
                    Z9.ANa7XE aNa7XE = Z9.ANa7XE.eszJ2B0a;
                    Z9.ANa7XE.ceTXybVl(null, playIntegrityResponse.getSafetyNetResp());
                    AppProtecttInteractorContract.PlayIntegrity playIntegrity3 = eLbhX59K;
                    if (playIntegrity3 != null) {
                        Intrinsics.checkNotNull(playIntegrity3);
                        playIntegrity3.getIntegrityStatus(playIntegrityResponse.getSafetyNetResp());
                    }
                }
            }
            String playIntegrityRawResponse = playIntegrityResponse.getPlayIntegrityRawResponse();
            if (playIntegrityRawResponse == null || (playIntegrity = eLbhX59K) == null) {
                return;
            }
            Intrinsics.checkNotNull(playIntegrity);
            playIntegrity.getIntegrityFullResponse(playIntegrityRawResponse);
        }
    }

    public static final void dUI84(AL02fFI this$0, HandShakeResponse handShakeResponse) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (handShakeResponse != null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String TAG = this$0.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            handShakeResponse.getStatus();
            logUtil.getClass();
        }
    }

    public static final void oZ7qYn(AL02fFI this$0, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (volleyError == null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String TAG = this$0.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            logUtil.getClass();
            return;
        }
        LogUtil logUtil2 = LogUtil.INSTANCE;
        String TAG2 = this$0.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        volleyError.toString();
        logUtil2.getClass();
        if (StringsKt.contains$default((CharSequence) volleyError.toString(), (CharSequence) "checkServerTrusted None of the TrustManagers trust this certificate chain", false, 2, (Object) null)) {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Context context = NVYHbAY.yDLVZ();
            String info = "NewApi" + volleyError;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(info, "info");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new SFMiYa(context, info, null), 2, null);
        }
        if (StringsKt.contains$default((CharSequence) volleyError.toString(), (CharSequence) "com.android.volley.TimeoutError", false, 2, (Object) null)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MY3jR(this$0, null), 2, null);
        }
    }

    public static final void osx7Pl0E(AL02fFI aL02fFI, CommonRequest commonRequest, DoAffirmationResponse doAffirmationResponse) {
        String rootStatus;
        DeviceDetails deviceDetails = commonRequest.getDeviceDetails();
        Intrinsics.checkNotNull(deviceDetails);
        String rootStatus2 = deviceDetails.getRootStatus();
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (Intrinsics.areEqual(rootStatus2, nativeInteractor.strRSafe()) && (rootStatus = doAffirmationResponse.getRootStatus()) != null && rootStatus.length() != 0 && !Intrinsics.areEqual(doAffirmationResponse.getRootStatus(), nativeInteractor.strRSafe())) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String TAG = aL02fFI.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            logUtil.getClass();
            Z9.ANa7XE aNa7XE = Z9.ANa7XE.eszJ2B0a;
            String res = doAffirmationResponse.getRootStatus();
            Intrinsics.checkNotNull(res);
            Intrinsics.checkNotNullParameter(res, "res");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Rdh1Vb(res, null), 2, null);
        }
        if (Intrinsics.areEqual(doAffirmationResponse.getIsblacklisting(), "Y")) {
            kotlinx.coroutines.OhhnIqrf ohhnIqrf = kotlinx.coroutines.OhhnIqrf.njNibPNp;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new GU39Hcg(doAffirmationResponse, null), 2, null);
            LogUtil logUtil2 = LogUtil.INSTANCE;
            String TAG2 = aL02fFI.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            logUtil2.getClass();
            Z9.ANa7XE aNa7XE2 = Z9.ANa7XE.eszJ2B0a;
            String res2 = doAffirmationResponse.getIsblacklisting();
            Intrinsics.checkNotNull(res2);
            Intrinsics.checkNotNullParameter(res2, "res");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(ohhnIqrf, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Rdh1Vb(res2, null), 2, null);
            Z9.ANa7XE.k1RnCK1W();
        } else {
            Ncz6mJ.oyaOvpOs(232, null);
        }
        if (Z9.ANa7XE.zDWsfFRp) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new GAJbYy(null), 2, null);
            return;
        }
        LogUtil logUtil3 = LogUtil.INSTANCE;
        String TAG3 = aL02fFI.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        logUtil3.getClass();
    }

    public static final void rjljd6i(AL02fFI this$0, String integrityToken, VolleyError volleyError) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(integrityToken, "$integrityToken");
        N5ObrQe.cCFdJ = false;
        N5ObrQe.vmuH++;
        int iEszJ2B0a = F2eIDhA8.eszJ2B0a(volleyError);
        if (iEszJ2B0a != 401) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String TAG = this$0.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            LogUtil.error$default(logUtil, TAG, volleyError.toString(), null, 4, null);
            return;
        }
        if (Ncz6mJ.ivfTYNl) {
            return;
        }
        W7Cnq5 authListener = new W7Cnq5(this$0, integrityToken);
        Intrinsics.checkNotNullParameter(authListener, "authListener");
        Intrinsics.checkNotNullParameter("ID5", "from");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(iEszJ2B0a, "ID5", authListener, null), 2, null);
    }

    public final void eLbhX59K(final String integrityToken) {
        String strCn2fu;
        Intrinsics.checkNotNullParameter(integrityToken, "integrityToken");
        try {
            CommonRequest commonRequest = new CommonRequest();
            PlayIntegrityDTO playIntegrityDTO = new PlayIntegrityDTO();
            String str = N5ObrQe.dCfMKJGh;
            if (str != null) {
                byte[] bytes = (str + "\n").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                strCn2fu = Base64.encodeToString(bytes, 2);
            } else {
                Z9.ANa7XE aNa7XE = Z9.ANa7XE.eszJ2B0a;
                strCn2fu = Z9.ANa7XE.cn2fu(NVYHbAY.yDLVZ());
            }
            playIntegrityDTO.setPayLoad(integrityToken + "||" + strCn2fu + "||" + NVYHbAY.yDLVZ().getPackageName());
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            playIntegrityDTO.setAttestationstate(String.valueOf(attestationResponse != null ? attestationResponse.getAttestationResInfo() : null));
            MkXy0K3 mkXy0K3 = MkXy0K3.eLbhX59K;
            Intrinsics.checkNotNull(mkXy0K3);
            commonRequest.setDeviceDetails(mkXy0K3.ivfTYNl());
            commonRequest.setClientInfoHandshake(N5ObrQe.tJtGp6b);
            commonRequest.setSafetyNetDTO(playIntegrityDTO);
            ClientInfo clientInfo = N5ObrQe.tJtGp6b;
            Integer numValueOf = clientInfo != null ? Integer.valueOf(clientInfo.getChannelId()) : null;
            Intrinsics.checkNotNull(numValueOf);
            commonRequest.setChannelId(numValueOf.intValue());
            N5ObrQe.cCFdJ = true;
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            Jg4Z0Io9.zDWsfFRp(commonRequest, new Response.Listener() { // from class: zu.Kuh1mAB7
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    AL02fFI.aXYSYCVY((PlayIntegrityResponse) obj);
                }
            }, new Response.ErrorListener() { // from class: zu.ECK8f
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    AL02fFI.rjljd6i(this.njNibPNp, integrityToken, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String TAG = this.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            logUtil.error(TAG, "callPlayIntegrity API: Error: ===>:: " + e10, e10);
        }
    }

    public final void eszJ2B0a() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new ANa7XE(this, null), 2, null);
    }

    public final void ivfTYNl(List dataHaveToSend, boolean z10) {
        Intrinsics.checkNotNullParameter(dataHaveToSend, "dataHaveToSend");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new JmXmcSi(dataHaveToSend, this, z10, null), 2, null);
    }

    public final void qLLw0g(String publicKey) {
        try {
            String strEszJ2B0a = p164fa.AAnYcst.eszJ2B0a();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            nativeInteractor.setAESKey(strEszJ2B0a);
            nativeInteractor.setEncryptedAESKey(p164fa.AAnYcst.eLbhX59K(strEszJ2B0a, p164fa.AAnYcst.osx7Pl0E(publicKey)));
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(this.aXYSYCVY, "TAG");
            logUtil.getClass();
            if (!TextUtils.isEmpty(publicKey)) {
                Intrinsics.checkNotNullExpressionValue(this.aXYSYCVY, "TAG");
            } else {
                Intrinsics.checkNotNullParameter(publicKey, "publicKey");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FjjWA4N(publicKey, null, this), 2, null);
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            String TAG = this.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            logUtil2.error(TAG, "#### generateAndEncryptKey exception: " + e10, e10);
        }
    }

    public final void zDWsfFRp(String publicKey, String flowFrom) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(flowFrom, "flow");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(flowFrom, "flowFrom");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new BcXKTU(flowFrom, this, publicKey, null), 2, null);
    }

    public final void zPJpxWz() {
        try {
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            Jg4Z0Io9.eLbhX59K(new Response.Listener() { // from class: zu.ZTkvew3
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    AL02fFI.dUI84(this.njNibPNp, (HandShakeResponse) obj);
                }
            }, new Response.ErrorListener() { // from class: zu.ZQB7k
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    AL02fFI.oZ7qYn(this.njNibPNp, volleyError);
                }
            });
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            String TAG = this.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            logUtil.error(TAG, "isSSLPinningIdentify: =======>:: Error: " + e10, e10);
        }
    }
}
