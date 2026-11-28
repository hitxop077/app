package net.one97.paytm.network;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.NetworkModuleErrorInterface;
import com.paytm.network.model.ConnectionMatrices;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.networkstate.NetworkStateConstants;
import com.paytm.network.utils.CommonUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.PaytmNetworkConstants;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfig;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.MCUSO;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.PNhZ1c;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class NetworkModuleErrorHandler implements NetworkModuleErrorInterface {
    public static volatile Set aXYSYCVY;
    public static volatile String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ CJRCommonNetworkCall.UserFacing fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context i2VlO;
        public final /* synthetic */ HashMap njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ int vo5p9AUA;
        public final /* synthetic */ ConnectionMatrices vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ long zYD7SXW6;
        public final /* synthetic */ Map zigsCJW;

        public AAnYcst(HashMap map, int i10, String str, long j10, String str2, CJRCommonNetworkCall.UserFacing userFacing, ConnectionMatrices connectionMatrices, String str3, String str4, Context context, Map map2) {
            this.njNibPNp = map;
            this.vo5p9AUA = i10;
            this.gmzPK = str;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = str2;
            this.fdmP9GD = userFacing;
            this.vskcqLTQ = connectionMatrices;
            this.pz7TsV = str3;
            this.dNE3s = str4;
            this.i2VlO = context;
            this.zigsCJW = map2;
        }

        @Override // java.lang.Runnable
        public void run() {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            NetworkModuleErrorHandler.this.rjljd6i(n1vNRFSd, this.njNibPNp);
            n1vNRFSd.iqeJCB(this.vo5p9AUA);
            n1vNRFSd.hykDcAq(p497q7.Lx1jI.sgsBv(this.gmzPK));
            PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.ApiError;
            n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
            n1vNRFSd.tF6en9aP(this.zYD7SXW6);
            String str = this.xINpNt2d;
            if (str != null) {
                n1vNRFSd.pe41HzYS(str.getBytes().length);
            }
            int i10 = this.vo5p9AUA;
            if (i10 != 401 && i10 != 403 && i10 != 410) {
                CJRCommonNetworkCall.UserFacing userFacing = this.fdmP9GD;
                if (userFacing != null) {
                    n1vNRFSd.ksKCnVS(userFacing.toString());
                } else {
                    n1vNRFSd.ksKCnVS("None");
                }
            }
            ConnectionMatrices connectionMatrices = this.vskcqLTQ;
            if (connectionMatrices != null) {
                n1vNRFSd.pjLCAo(connectionMatrices.getMetricConnectionTime());
                n1vNRFSd.ixFdeR(this.vskcqLTQ.getMetricDomainLookupTime());
                n1vNRFSd.yeAakhkZ(this.vskcqLTQ.getMetricRequestTime());
                n1vNRFSd.nCkWf(this.vskcqLTQ.getMetricResponseTime());
                n1vNRFSd.wzitIAJ8(this.vskcqLTQ.getMetricSecureConnectionTime());
                n1vNRFSd.g6RGH0(this.vskcqLTQ.getMetricTotalTime());
                n1vNRFSd.pv6OM = this.vskcqLTQ.getRequestWaitTime();
                n1vNRFSd.nZaGFW = this.vskcqLTQ.getTotalRoundTripTime();
                n1vNRFSd.sgCXktTD(this.vskcqLTQ.getThreadCount());
                HashMap map = this.njNibPNp;
                if (map != null && map.get("currentBandwidth") != null) {
                    n1vNRFSd.e0iijGfH(Double.parseDouble((String) this.njNibPNp.get("currentBandwidth")));
                }
                n1vNRFSd.gbFHS2(NetworkModuleErrorHandler.this.osx7Pl0E(this.vskcqLTQ.getVolleyApiPriority()));
                n1vNRFSd.owktvLvb(NetworkModuleErrorHandler.this.dUI84(this.vskcqLTQ));
                n1vNRFSd.sgCXktTD = GTMLoader.pGHyP().rFPiQv6() ? 1 : 0;
                n1vNRFSd.pIeOLUO0 = this.vskcqLTQ.getDnsPrefetchStatus();
                NetworkModuleErrorHandler.this.ivfTYNl(n1vNRFSd, this.vskcqLTQ);
            }
            HashMap map2 = this.njNibPNp;
            if (map2 != null) {
                if (map2.containsKey("protocol")) {
                    n1vNRFSd.cNOKsX(((String) this.njNibPNp.get("protocol")).toString());
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.CUSTOM_DNS_RESOLVER)) {
                    n1vNRFSd.k1RnCK1W((String) this.njNibPNp.get(PaytmNetworkConstants.CUSTOM_DNS_RESOLVER));
                }
                if (this.njNibPNp.containsKey("network_library_name")) {
                    n1vNRFSd.sgCXktTD(((NetworkModule.isCronetEnabled() ? 1 : 0) * 100) + ((NetworkModule.isHttp3Enabled() ? 1 : 0) * 10) + (((String) this.njNibPNp.get("network_library_name")).toString().contentEquals("Cronet") ? 1 : 0));
                }
                n1vNRFSd.qTUhfZ((String) this.njNibPNp.get("screen_name"));
                n1vNRFSd.q621agW((String) this.njNibPNp.get("x-app-rid"));
                String str2 = (String) this.njNibPNp.get("flowName");
                if (str2 != null) {
                    n1vNRFSd.tV9jQB5(str2);
                }
                if (this.njNibPNp.containsKey(p497q7.Lx1jI.aXYSYCVY)) {
                    n1vNRFSd.bYzRfh((String) this.njNibPNp.get(p497q7.Lx1jI.aXYSYCVY));
                }
                String str3 = this.pz7TsV;
                if (str3 != null && str3.equalsIgnoreCase(NetworkStateConstants.ERROR_MSG_NO_NETWORK) && this.njNibPNp.containsKey("nwBnrType")) {
                    n1vNRFSd.u4hrVG5i((String) this.njNibPNp.get("nwBnrType"));
                }
                HashMap map3 = this.njNibPNp;
                String str4 = DxFIWmn.hFurGRCmpEFJVK;
                if (map3.containsKey(str4)) {
                    n1vNRFSd.u4hrVG5i((String) this.njNibPNp.get(str4));
                }
                if (this.njNibPNp.containsKey("sslPins")) {
                    n1vNRFSd.u4hrVG5i((String) this.njNibPNp.get("sslPins"));
                    n1vNRFSd.pIeOLUO0("[ { \"domain\": \"*.paytm.com\", \"value\": \"sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E=\", \"isEnabled\": true }, { \"domain\": \"*.paytmbank.com\", \"value\": \"sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E=\", \"isEnabled\": true }, { \"domain\": \"*.paytm.com\", \"value\": \"sha256/JSMzqOOrtyOT1kmau6zKhgT676hGgczD5VMdRMyJZFA=\", \"isEnabled\": true }, { \"domain\": \"*.paytm.com\", \"value\": \"sha256/++MBgDH5WGvL9Bcn5Be30cRcL0f5O+NyoXuWtQdX1aI=\", \"isEnabled\": true }, { \"domain\": \"*.paytm.com\", \"value\": \"sha256/KwccWaCgrnaw6tsrrSO61FgLacNgG2MMLq8GE6+oP5I=\", \"isEnabled\": true }, { \"domain\": \"*.paytm.com\", \"value\": \"sha256/jQJTbIh0grw0/1TkHSumWb+Fs0Ggogr621gT3PvPKG0=\", \"isEnabled\": true } ]");
                }
                if (this.njNibPNp.containsKey("akamai-custom_error_code")) {
                    n1vNRFSd.r5PETn(Integer.parseInt((String) this.njNibPNp.get("akamai-custom_error_code")));
                }
                if (this.njNibPNp.containsKey("retryCount")) {
                    n1vNRFSd.oZuW0 = Integer.parseInt((String) this.njNibPNp.get("retryCount"));
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.PREVIOUS_ERROR_CODE)) {
                    n1vNRFSd.oG3PNj = Integer.parseInt((String) this.njNibPNp.get(PaytmNetworkConstants.PREVIOUS_ERROR_CODE));
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.IS_REQUEST_SENT)) {
                    n1vNRFSd.pv6OM(Boolean.parseBoolean((String) this.njNibPNp.get(PaytmNetworkConstants.IS_REQUEST_SENT)) ? 1L : 0L);
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.WAS_REQUEST_SENT_EVER_TRUE)) {
                    n1vNRFSd.nZaGFW(Boolean.parseBoolean((String) this.njNibPNp.get(PaytmNetworkConstants.WAS_REQUEST_SENT_EVER_TRUE)) ? 1L : 0L);
                }
            }
            String str5 = this.dNE3s;
            if (str5 != null) {
                n1vNRFSd.vBYu1(str5);
            } else {
                n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.HOME.toString());
            }
            n1vNRFSd.pfHToxF(this.pz7TsV);
            HashMap map4 = this.njNibPNp;
            String str6 = map4 != null ? (String) map4.get(PaytmNetworkConstants.REDIRECT_CHAIN) : null;
            if (NetworkModuleErrorHandler.qLLw0g(str6)) {
                n1vNRFSd.zgyCN88q(str6);
            }
            HashMap map5 = this.njNibPNp;
            if (map5 == null || !map5.containsKey(PaytmNetworkConstants.EXTRA_LOGGING_ENABLED)) {
                PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, this.i2VlO);
            } else {
                net.one97.paytm.network.AAnYcst.eszJ2B0a.eLbhX59K(n1vNRFSd, rfq3aa8.stringValue, this.i2VlO);
            }
            if (this.vskcqLTQ == null || !p480pl.MY3jR.oZ7qYn()) {
                return;
            }
            MCUSO.eszJ2B0a(this.vskcqLTQ, this.vo5p9AUA, this.gmzPK, this.njNibPNp, this.zYD7SXW6);
            long j10 = this.zYD7SXW6;
            String str7 = this.gmzPK;
            String str8 = (String) this.zigsCJW.getOrDefault("Accept-Encoding", "none");
            HashMap map6 = this.njNibPNp;
            String str9 = map6 != null ? (String) map6.getOrDefault("decompressionTime", "-1") : "-1";
            HashMap map7 = this.njNibPNp;
            MCUSO.aXYSYCVY(j10, 0, str7, str8, "none", str9, map7 != null ? (String) map7.getOrDefault("protocol", "none") : "none", NetworkModuleErrorHandler.this.osx7Pl0E(this.vskcqLTQ.getVolleyApiPriority()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class LNd998w implements Runnable {
        public final /* synthetic */ HashMap fdmP9GD;
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ long zYD7SXW6;

        public LNd998w(String str, String str2, int i10, long j10, String str3, HashMap map, Context context) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = i10;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = str3;
            this.fdmP9GD = map;
            this.vskcqLTQ = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
                n1vNRFSd.hykDcAq(p497q7.Lx1jI.sgsBv(this.njNibPNp));
                n1vNRFSd.tV9jQB5(this.vo5p9AUA);
                n1vNRFSd.iqeJCB(this.gmzPK);
                n1vNRFSd.tF6en9aP(this.zYD7SXW6);
                n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.NETWORK_INTERNAL.name());
                if (!TextUtils.isEmpty(this.xINpNt2d)) {
                    n1vNRFSd.pfHToxF(this.xINpNt2d);
                }
                HashMap map = this.fdmP9GD;
                if (map != null) {
                    String str = (String) map.get("sseErrorClass");
                    if (!TextUtils.isEmpty(str)) {
                        n1vNRFSd.pIeOLUO0(str);
                    }
                    String str2 = (String) this.fdmP9GD.get("sseDowntimeMs");
                    if (!TextUtils.isEmpty(str2)) {
                        n1vNRFSd.u4hrVG5i(str2);
                    }
                    String str3 = (String) this.fdmP9GD.get("sseOccurrences");
                    if (TextUtils.isEmpty(str3)) {
                        str3 = (String) this.fdmP9GD.get("sseReconnectCount");
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            n1vNRFSd.aB0u11(Integer.parseInt(str3));
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                String str4 = ("SSE-error".equals(this.vo5p9AUA) || "SSE-break".equals(this.vo5p9AUA)) ? PI2oT3rO.RFQ3AA8.ApiError.stringValue : PI2oT3rO.RFQ3AA8.ApiLog.stringValue;
                n1vNRFSd.xAepMXB(str4);
                PI2oT3rO.qLLw0g(n1vNRFSd, str4, this.vskcqLTQ);
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ Context dNE3s;
        public final /* synthetic */ long fdmP9GD;
        public final /* synthetic */ Map gmzPK;
        public final /* synthetic */ CJRCommonNetworkCall.UserFacing i2VlO;
        public final /* synthetic */ HashMap njNibPNp;
        public final /* synthetic */ ConnectionMatrices pz7TsV;
        public final /* synthetic */ NetworkResponse vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ int zYD7SXW6;
        public final /* synthetic */ String zigsCJW;

        public MY3jR(HashMap map, NetworkResponse networkResponse, Map map2, int i10, String str, long j10, String str2, ConnectionMatrices connectionMatrices, Context context, CJRCommonNetworkCall.UserFacing userFacing, String str3) {
            this.njNibPNp = map;
            this.vo5p9AUA = networkResponse;
            this.gmzPK = map2;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = str;
            this.fdmP9GD = j10;
            this.vskcqLTQ = str2;
            this.pz7TsV = connectionMatrices;
            this.dNE3s = context;
            this.i2VlO = userFacing;
            this.zigsCJW = str3;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            byte[] bArr;
            Map<String, String> map;
            String str;
            byte[] bArr2;
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            NetworkModuleErrorHandler.this.rjljd6i(n1vNRFSd, this.njNibPNp);
            String str2 = this.vo5p9AUA.headers.get("cf-ray");
            if (str2 != null) {
                n1vNRFSd.pGHyP(str2);
            }
            n1vNRFSd.oFBLnx7((String) this.gmzPK.getOrDefault("Accept-Encoding", "None"));
            n1vNRFSd.asrpyB(this.vo5p9AUA.headers.getOrDefault("Content-Encoding", "None"));
            NetworkResponse networkResponse = this.vo5p9AUA;
            if (networkResponse != null && (bArr2 = networkResponse.data) != null) {
                n1vNRFSd.yRR2N(bArr2.length);
                n1vNRFSd.pv6OM(this.vo5p9AUA.data.length);
            }
            n1vNRFSd.iqeJCB(this.zYD7SXW6);
            n1vNRFSd.hykDcAq(p497q7.Lx1jI.sgsBv(this.xINpNt2d));
            n1vNRFSd.xAepMXB(PI2oT3rO.RFQ3AA8.ApiLog.stringValue);
            n1vNRFSd.tF6en9aP(this.fdmP9GD);
            String str3 = this.vskcqLTQ;
            if (str3 != null) {
                n1vNRFSd.pe41HzYS(str3.getBytes().length);
            }
            ConnectionMatrices connectionMatrices = this.pz7TsV;
            int length = 0;
            if (connectionMatrices != null) {
                n1vNRFSd.pjLCAo(connectionMatrices.getMetricConnectionTime());
                n1vNRFSd.ixFdeR(this.pz7TsV.getMetricDomainLookupTime());
                n1vNRFSd.yeAakhkZ(this.pz7TsV.getMetricRequestTime());
                n1vNRFSd.nCkWf(this.pz7TsV.getMetricResponseTime());
                n1vNRFSd.wzitIAJ8(this.pz7TsV.getMetricSecureConnectionTime());
                n1vNRFSd.g6RGH0(this.pz7TsV.getMetricTotalTime());
                n1vNRFSd.pv6OM = this.pz7TsV.getRequestWaitTime();
                n1vNRFSd.nZaGFW = this.pz7TsV.getTotalRoundTripTime();
                n1vNRFSd.sgCXktTD(this.pz7TsV.getThreadCount());
                n1vNRFSd.yRhi0ouT(this.pz7TsV.getCacheMatrices().isCacheServed());
                n1vNRFSd.gbFHS2(NetworkModuleErrorHandler.this.osx7Pl0E(this.pz7TsV.getVolleyApiPriority()));
                n1vNRFSd.owktvLvb(NetworkModuleErrorHandler.this.dUI84(this.pz7TsV));
                n1vNRFSd.sgCXktTD = GTMLoader.pGHyP().rFPiQv6() ? 1 : 0;
                n1vNRFSd.pIeOLUO0 = this.pz7TsV.getDnsPrefetchStatus();
                HashMap map2 = this.njNibPNp;
                if (map2 != null && map2.get("currentBandwidth") != null) {
                    n1vNRFSd.e0iijGfH(Double.parseDouble((String) this.njNibPNp.get("currentBandwidth")));
                }
                NetworkModuleErrorHandler.this.ivfTYNl(n1vNRFSd, this.pz7TsV);
                n1vNRFSd.sxIF4R1(com.paytm.utility.permission.VVpVRy.eLbhX59K(this.dNE3s, "android.permission.ACCESS_LOCATION") || com.paytm.utility.permission.VVpVRy.eLbhX59K(this.dNE3s, "android.permission.ACCESS_COARSE_LOCATION") || com.paytm.utility.permission.VVpVRy.eLbhX59K(this.dNE3s, "android.permission.ACCESS_FINE_LOCATION"));
                n1vNRFSd.iQJlO(String.valueOf(p497q7.LNd998w.eImdmIyv(this.dNE3s)));
                n1vNRFSd.hdY4U1I(CommonUtils.INSTANCE.checkVPN(this.dNE3s) ? 1 : 0);
                String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(SFConstants.KEY_NEW_HOME_URL, "https://storefront.paytm.com/v2/h/paytm-homepage");
                if (strKHUok5hr != null && (str = this.xINpNt2d) != null && str.contains(strKHUok5hr)) {
                    SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
                    if (sFMiYa.eszJ2B0a()) {
                        n1vNRFSd.xtDvlagA(2);
                    } else if (GTMLoader.pGHyP().mK94T("isPreconnectEnabled", true)) {
                        n1vNRFSd.xtDvlagA(1);
                    } else {
                        n1vNRFSd.xtDvlagA(0);
                    }
                    sFMiYa.eszJ2B0a();
                }
            }
            int i10 = this.zYD7SXW6;
            if (i10 != 401 && i10 != 403 && i10 != 410) {
                CJRCommonNetworkCall.UserFacing userFacing = this.i2VlO;
                if (userFacing != null) {
                    n1vNRFSd.ksKCnVS(userFacing.toString());
                } else {
                    n1vNRFSd.ksKCnVS("None");
                }
            }
            HashMap map3 = this.njNibPNp;
            if (map3 != null) {
                if (map3.containsKey("protocol")) {
                    n1vNRFSd.cNOKsX(((String) this.njNibPNp.get("protocol")).toString());
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.CUSTOM_DNS_RESOLVER)) {
                    n1vNRFSd.k1RnCK1W((String) this.njNibPNp.get(PaytmNetworkConstants.CUSTOM_DNS_RESOLVER));
                }
                if (this.njNibPNp.containsKey("network_library_name")) {
                    boolean zContentEquals = ((String) this.njNibPNp.get("network_library_name")).toString().contentEquals("Cronet");
                    n1vNRFSd.sgCXktTD(((NetworkModule.isCronetEnabled() ? 1 : 0) * 100) + ((NetworkModule.isHttp3Enabled() ? 1 : 0) * 10) + (zContentEquals ? 1 : 0));
                    if (zContentEquals) {
                        NetworkResponse networkResponse2 = this.vo5p9AUA;
                        if (networkResponse2 != null && (map = networkResponse2.headers) != null) {
                            try {
                                if (map.containsKey("Content-Length")) {
                                    n1vNRFSd.yRR2N(Integer.parseInt(this.vo5p9AUA.headers.get("Content-Length")));
                                } else if (this.vo5p9AUA.headers.containsKey("Content-Length".toLowerCase())) {
                                    n1vNRFSd.yRR2N(Integer.parseInt(this.vo5p9AUA.headers.get("Content-Length".toLowerCase())));
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (this.njNibPNp.containsKey("Content-Encoding")) {
                            n1vNRFSd.asrpyB((String) this.njNibPNp.get("Content-Encoding"));
                        }
                    }
                }
                n1vNRFSd.qTUhfZ((String) this.njNibPNp.get("screen_name"));
                n1vNRFSd.q621agW((String) this.njNibPNp.get("x-app-rid"));
                String str4 = (String) this.njNibPNp.get("flowName");
                if (str4 != null) {
                    n1vNRFSd.tV9jQB5(str4);
                }
                if (this.njNibPNp.containsKey(p497q7.Lx1jI.aXYSYCVY)) {
                    n1vNRFSd.bYzRfh((String) this.njNibPNp.get(p497q7.Lx1jI.aXYSYCVY));
                }
                if (this.njNibPNp.containsKey("retryCount")) {
                    n1vNRFSd.oZuW0 = Integer.parseInt((String) this.njNibPNp.get("retryCount"));
                }
                if (this.njNibPNp.containsKey("homeSettled")) {
                    n1vNRFSd.pfHToxF("pre-home-settle");
                }
                if (this.njNibPNp.containsKey("decompressionTime")) {
                    n1vNRFSd.nZaGFW(Long.parseLong((String) this.njNibPNp.get("decompressionTime")));
                }
                if (this.njNibPNp.containsKey("decompressedSize")) {
                    n1vNRFSd.pv6OM(Long.parseLong((String) this.njNibPNp.get("decompressedSize")));
                }
            }
            String str5 = this.zigsCJW;
            if (str5 != null) {
                n1vNRFSd.vBYu1(str5);
            } else {
                n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.HOME.toString());
            }
            HashMap map4 = this.njNibPNp;
            String str6 = map4 != null ? (String) map4.get(PaytmNetworkConstants.REDIRECT_CHAIN) : null;
            if (NetworkModuleErrorHandler.qLLw0g(str6)) {
                n1vNRFSd.zgyCN88q(str6);
            }
            HashMap map5 = this.njNibPNp;
            if (map5 == null || !map5.containsKey(PaytmNetworkConstants.EXTRA_LOGGING_ENABLED)) {
                PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiLog.stringValue, this.dNE3s);
            } else {
                net.one97.paytm.network.AAnYcst.eszJ2B0a.eLbhX59K(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiLog.stringValue, this.dNE3s);
            }
            if (this.pz7TsV == null || !p480pl.MY3jR.oZ7qYn()) {
                return;
            }
            MCUSO.eszJ2B0a(this.pz7TsV, this.zYD7SXW6, this.xINpNt2d, this.njNibPNp, this.fdmP9GD);
            long j10 = this.fdmP9GD;
            NetworkResponse networkResponse3 = this.vo5p9AUA;
            if (networkResponse3 != null && (bArr = networkResponse3.data) != null) {
                length = bArr.length;
            }
            int i11 = length;
            String str7 = this.xINpNt2d;
            String str8 = (String) this.gmzPK.getOrDefault("Accept-Encoding", "none");
            String orDefault = this.vo5p9AUA.headers.getOrDefault("Content-Encoding", "none");
            HashMap map6 = this.njNibPNp;
            String str9 = map6 != null ? (String) map6.getOrDefault("decompressionTime", "-1") : "-1";
            HashMap map7 = this.njNibPNp;
            MCUSO.aXYSYCVY(j10, i11, str7, str8, orDefault, str9, map7 != null ? (String) map7.getOrDefault("protocol", "none") : "none", NetworkModuleErrorHandler.this.osx7Pl0E(this.pz7TsV.getVolleyApiPriority()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ Map ca3iT;
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ CJRCommonNetworkCall.UserFacing fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String i2VlO;
        public final /* synthetic */ HashMap njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ int vo5p9AUA;
        public final /* synthetic */ ConnectionMatrices vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ long zYD7SXW6;
        public final /* synthetic */ Context zigsCJW;

        public RFQ3AA8(HashMap map, int i10, String str, long j10, String str2, CJRCommonNetworkCall.UserFacing userFacing, ConnectionMatrices connectionMatrices, String str3, String str4, String str5, Context context, Map map2) {
            this.njNibPNp = map;
            this.vo5p9AUA = i10;
            this.gmzPK = str;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = str2;
            this.fdmP9GD = userFacing;
            this.vskcqLTQ = connectionMatrices;
            this.pz7TsV = str3;
            this.dNE3s = str4;
            this.i2VlO = str5;
            this.zigsCJW = context;
            this.ca3iT = map2;
        }

        @Override // java.lang.Runnable
        public void run() {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            NetworkModuleErrorHandler.this.rjljd6i(n1vNRFSd, this.njNibPNp);
            n1vNRFSd.iqeJCB(this.vo5p9AUA);
            n1vNRFSd.hykDcAq(p497q7.Lx1jI.sgsBv(this.gmzPK));
            PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.ApiError;
            n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
            n1vNRFSd.tF6en9aP(this.zYD7SXW6);
            String str = this.xINpNt2d;
            if (str != null) {
                n1vNRFSd.pe41HzYS(str.getBytes().length);
            }
            int i10 = this.vo5p9AUA;
            if (i10 != 401 && i10 != 403 && i10 != 410) {
                CJRCommonNetworkCall.UserFacing userFacing = this.fdmP9GD;
                if (userFacing != null) {
                    n1vNRFSd.ksKCnVS(userFacing.toString());
                } else {
                    n1vNRFSd.ksKCnVS("None");
                }
            }
            ConnectionMatrices connectionMatrices = this.vskcqLTQ;
            if (connectionMatrices != null) {
                n1vNRFSd.pjLCAo(connectionMatrices.getMetricConnectionTime());
                n1vNRFSd.ixFdeR(this.vskcqLTQ.getMetricDomainLookupTime());
                n1vNRFSd.yeAakhkZ(this.vskcqLTQ.getMetricRequestTime());
                n1vNRFSd.nCkWf(this.vskcqLTQ.getMetricResponseTime());
                n1vNRFSd.wzitIAJ8(this.vskcqLTQ.getMetricSecureConnectionTime());
                n1vNRFSd.g6RGH0(this.vskcqLTQ.getMetricTotalTime());
                n1vNRFSd.pv6OM = this.vskcqLTQ.getRequestWaitTime();
                n1vNRFSd.nZaGFW = this.vskcqLTQ.getTotalRoundTripTime();
                n1vNRFSd.sgCXktTD(this.vskcqLTQ.getThreadCount());
                HashMap map = this.njNibPNp;
                if (map != null && map.get("currentBandwidth") != null) {
                    n1vNRFSd.e0iijGfH(Double.parseDouble((String) this.njNibPNp.get("currentBandwidth")));
                }
                n1vNRFSd.gbFHS2(NetworkModuleErrorHandler.this.osx7Pl0E(this.vskcqLTQ.getVolleyApiPriority()));
                n1vNRFSd.owktvLvb(NetworkModuleErrorHandler.this.dUI84(this.vskcqLTQ));
                n1vNRFSd.sgCXktTD = GTMLoader.pGHyP().rFPiQv6() ? 1 : 0;
                n1vNRFSd.pIeOLUO0 = this.vskcqLTQ.getDnsPrefetchStatus();
                NetworkModuleErrorHandler.this.ivfTYNl(n1vNRFSd, this.vskcqLTQ);
            }
            n1vNRFSd.pIeOLUO0(this.pz7TsV);
            HashMap map2 = this.njNibPNp;
            if (map2 != null) {
                if (map2.containsKey("protocol")) {
                    n1vNRFSd.cNOKsX(((String) this.njNibPNp.get("protocol")).toString());
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.CUSTOM_DNS_RESOLVER)) {
                    n1vNRFSd.k1RnCK1W((String) this.njNibPNp.get(PaytmNetworkConstants.CUSTOM_DNS_RESOLVER));
                }
                if (this.njNibPNp.containsKey("network_library_name")) {
                    n1vNRFSd.sgCXktTD(((NetworkModule.isCronetEnabled() ? 1 : 0) * 100) + ((NetworkModule.isHttp3Enabled() ? 1 : 0) * 10) + (((String) this.njNibPNp.get("network_library_name")).toString().contentEquals("Cronet") ? 1 : 0));
                }
                n1vNRFSd.qTUhfZ((String) this.njNibPNp.get("screen_name"));
                n1vNRFSd.q621agW((String) this.njNibPNp.get("x-app-rid"));
                String str2 = (String) this.njNibPNp.get("flowName");
                if (str2 != null) {
                    n1vNRFSd.tV9jQB5(str2);
                }
                if (this.njNibPNp.containsKey(p497q7.Lx1jI.aXYSYCVY)) {
                    n1vNRFSd.bYzRfh((String) this.njNibPNp.get(p497q7.Lx1jI.aXYSYCVY));
                }
                String str3 = this.dNE3s;
                if (str3 != null && str3.equalsIgnoreCase(NetworkStateConstants.ERROR_MSG_NO_NETWORK) && this.njNibPNp.containsKey("nwBnrType")) {
                    n1vNRFSd.u4hrVG5i((String) this.njNibPNp.get("nwBnrType"));
                }
                if (this.njNibPNp.containsKey("akamai-corelationId")) {
                    n1vNRFSd.u4hrVG5i((String) this.njNibPNp.get("akamai-corelationId"));
                }
                if (this.njNibPNp.containsKey("sslPins")) {
                    n1vNRFSd.u4hrVG5i((String) this.njNibPNp.get("sslPins"));
                    n1vNRFSd.pIeOLUO0("[ { \"domain\": \"*.paytm.com\", \"value\": \"sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E=\", \"isEnabled\": true }, { \"domain\": \"*.paytmbank.com\", \"value\": \"sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E=\", \"isEnabled\": true }, { \"domain\": \"*.paytm.com\", \"value\": \"sha256/JSMzqOOrtyOT1kmau6zKhgT676hGgczD5VMdRMyJZFA=\", \"isEnabled\": true }, { \"domain\": \"*.paytm.com\", \"value\": \"sha256/++MBgDH5WGvL9Bcn5Be30cRcL0f5O+NyoXuWtQdX1aI=\", \"isEnabled\": true }, { \"domain\": \"*.paytm.com\", \"value\": \"sha256/KwccWaCgrnaw6tsrrSO61FgLacNgG2MMLq8GE6+oP5I=\", \"isEnabled\": true }, { \"domain\": \"*.paytm.com\", \"value\": \"sha256/jQJTbIh0grw0/1TkHSumWb+Fs0Ggogr621gT3PvPKG0=\", \"isEnabled\": true } ]");
                }
                if (this.njNibPNp.containsKey("akamai-custom_error_code")) {
                    n1vNRFSd.r5PETn(Integer.parseInt((String) this.njNibPNp.get("akamai-custom_error_code")));
                }
                if (this.njNibPNp.containsKey("retryCount")) {
                    n1vNRFSd.oZuW0 = Integer.parseInt((String) this.njNibPNp.get("retryCount"));
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.PREVIOUS_ERROR_CODE)) {
                    n1vNRFSd.oG3PNj = Integer.parseInt((String) this.njNibPNp.get(PaytmNetworkConstants.PREVIOUS_ERROR_CODE));
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.IS_REQUEST_SENT)) {
                    n1vNRFSd.pv6OM(Boolean.parseBoolean((String) this.njNibPNp.get(PaytmNetworkConstants.IS_REQUEST_SENT)) ? 1L : 0L);
                }
                if (this.njNibPNp.containsKey(PaytmNetworkConstants.WAS_REQUEST_SENT_EVER_TRUE)) {
                    n1vNRFSd.nZaGFW(Boolean.parseBoolean((String) this.njNibPNp.get(PaytmNetworkConstants.WAS_REQUEST_SENT_EVER_TRUE)) ? 1L : 0L);
                }
            }
            String str4 = this.i2VlO;
            if (str4 != null) {
                n1vNRFSd.vBYu1(str4);
            } else {
                n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.HOME.toString());
            }
            n1vNRFSd.pfHToxF(this.dNE3s);
            HashMap map3 = this.njNibPNp;
            String str5 = map3 != null ? (String) map3.get(PaytmNetworkConstants.REDIRECT_CHAIN) : null;
            if (NetworkModuleErrorHandler.qLLw0g(str5)) {
                n1vNRFSd.zgyCN88q(str5);
            }
            HashMap map4 = this.njNibPNp;
            if (map4 == null || !map4.containsKey(PaytmNetworkConstants.EXTRA_LOGGING_ENABLED)) {
                PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, this.zigsCJW);
            } else {
                net.one97.paytm.network.AAnYcst.eszJ2B0a.eLbhX59K(n1vNRFSd, rfq3aa8.stringValue, this.zigsCJW);
            }
            if (this.vskcqLTQ == null || !p480pl.MY3jR.oZ7qYn()) {
                return;
            }
            MCUSO.eszJ2B0a(this.vskcqLTQ, this.vo5p9AUA, this.gmzPK, this.njNibPNp, this.zYD7SXW6);
            long j10 = this.zYD7SXW6;
            String str6 = this.gmzPK;
            String str7 = (String) this.ca3iT.getOrDefault("Accept-Encoding", "none");
            HashMap map5 = this.njNibPNp;
            String str8 = map5 != null ? (String) map5.getOrDefault("decompressionTime", "-1") : "-1";
            HashMap map6 = this.njNibPNp;
            MCUSO.aXYSYCVY(j10, 0, str6, str7, "none", str8, map6 != null ? (String) map6.getOrDefault("protocol", "none") : "none", NetworkModuleErrorHandler.this.osx7Pl0E(this.vskcqLTQ.getVolleyApiPriority()));
        }
    }

    public static /* synthetic */ void eszJ2B0a(String str, String str2, String str3) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(str2);
        n1vNRFSd.pfHToxF(str);
        if (str3 != null) {
            n1vNRFSd.qTUhfZ(str3);
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.getAppContext());
    }

    public static String oZ7qYn(String str) {
        int iIndexOf;
        char cCharAt;
        if (str == null || (iIndexOf = str.indexOf("://")) < 0) {
            return null;
        }
        int i10 = iIndexOf + 3;
        int i11 = i10;
        while (i11 < str.length() && (cCharAt = str.charAt(i11)) != '/' && cCharAt != ':') {
            i11++;
        }
        if (i11 > i10) {
            return str.substring(i10, i11);
        }
        return null;
    }

    public static boolean qLLw0g(String str) {
        String strKHUok5hr;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("redirect_telemetry_hosts", "[\"*.jio.com\",\"*.airtel.in\",\"*.ipification.com\",\"sna.otpless.app\",\"api.bureau.id\"]");
        } catch (Exception unused) {
            strKHUok5hr = "[\"*.jio.com\",\"*.airtel.in\",\"*.ipification.com\",\"sna.otpless.app\",\"api.bureau.id\"]";
        }
        String str2 = TextUtils.isEmpty(strKHUok5hr) ? "[\"*.jio.com\",\"*.airtel.in\",\"*.ipification.com\",\"sna.otpless.app\",\"api.bureau.id\"]" : strKHUok5hr;
        Set hashSet = aXYSYCVY;
        if (hashSet == null || !str2.equals(eszJ2B0a)) {
            hashSet = new HashSet();
            try {
                List<String> list = (List) new Gson().fromJson(str2, new TypeToken<List<String>>() { // from class: net.one97.paytm.network.NetworkModuleErrorHandler.1
                }.getType());
                if (list != null) {
                    for (String str3 : list) {
                        if (!TextUtils.isEmpty(str3)) {
                            hashSet.add(str3.trim().toLowerCase());
                        }
                    }
                }
            } catch (Exception unused2) {
                hashSet.add("*.jio.com");
                hashSet.add("*.airtel.in");
                hashSet.add("*.ipification.com");
                hashSet.add("sna.otpless.app");
                hashSet.add("api.bureau.id");
            }
            aXYSYCVY = hashSet;
            eszJ2B0a = str2;
        }
        if (hashSet.isEmpty()) {
            return false;
        }
        for (String strSubstring : str.split(">")) {
            int iIndexOf = strSubstring.indexOf(124);
            if (iIndexOf >= 0) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            String lowerCase = strSubstring.toLowerCase();
            String strOZ7qYn = oZ7qYn(lowerCase);
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                if (zPJpxWz((String) it2.next(), strOZ7qYn, lowerCase)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean zPJpxWz(String str, String str2, String str3) {
        if (str.startsWith("*.")) {
            if (str2 == null) {
                return false;
            }
            return str2.equals(str.substring(2)) || str2.endsWith(str.substring(1));
        }
        if (str.indexOf(47) >= 0) {
            return str3 != null && str3.contains(str);
        }
        return str2 != null && str2.equals(str);
    }

    public String dUI84(ConnectionMatrices connectionMatrices) {
        if (connectionMatrices.getTlsVersion() == null || connectionMatrices.getCipherSuite() == null) {
            return null;
        }
        return connectionMatrices.getTlsVersion() + "|" + connectionMatrices.getCipherSuite();
    }

    public final void ivfTYNl(PI2oT3rO.N1vNRFSd n1vNRFSd, ConnectionMatrices connectionMatrices) {
        if (connectionMatrices.isXAkaDataReceived()) {
            n1vNRFSd.rCZ0V(connectionMatrices.getCdTm());
            n1vNRFSd.ajI4U(connectionMatrices.getBeTm());
        } else {
            n1vNRFSd.aB0u11(connectionMatrices.getServerResponseTime());
        }
        if (connectionMatrices.getGrn() != null) {
            String grn = connectionMatrices.getGrn();
            if (com.paytm.network.MY3jR.eszJ2B0a(grn)) {
                return;
            }
            n1vNRFSd.k85yoboL = grn;
        }
    }

    @Override // com.paytm.network.NetworkModuleErrorInterface
    public void onApiError(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap map, String str4, ConnectionMatrices connectionMatrices, Map map2) {
        if (map == null || map.get("exception_name") == null || !((String) map.get("exception_name")).equals("out_of_memory_exception")) {
            PNhZ1c.eszJ2B0a.execute(new AAnYcst(map, i10, str, j10, str2, userFacing, connectionMatrices, str3, str4, context, map2));
            return;
        }
        Ac.HicDZW.eLbhX59K("url" + p497q7.SFMiYa.COLON + Uri.parse(str).buildUpon().clearQuery().toString() + PBHawkeyeErrorHandler.FABRIC_ATTR_BODY + p497q7.SFMiYa.COLON + str2);
    }

    @Override // com.paytm.network.NetworkModuleErrorInterface
    public void onApiSuccess(Context context, int i10, String str, String str2, long j10, NetworkResponse networkResponse, CJRCommonNetworkCall.UserFacing userFacing, HashMap map, String str3, ConnectionMatrices connectionMatrices, double d10, Map map2) {
        PNhZ1c.eszJ2B0a.execute(new MY3jR(map, networkResponse, map2, i10, str, j10, str2, connectionMatrices, context, userFacing, str3));
    }

    @Override // com.paytm.network.NetworkModuleErrorInterface
    public void onError(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, ConnectionMatrices connectionMatrices, Map map2) {
        onApiError(context, i10, str, str2, str3, j10, userFacing, map, q1ORKN(verticalId), connectionMatrices, map2);
    }

    @Override // com.paytm.network.NetworkModuleErrorInterface
    public void onLowInternet(final String str, final String str2, final String str3) {
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.network.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                NetworkModuleErrorHandler.eszJ2B0a(str2, str, str3);
            }
        });
    }

    @Override // com.paytm.network.NetworkModuleErrorInterface
    public void onSseEvent(Context context, String str, int i10, long j10, String str2, HashMap map, String str3, Map map2) {
        PNhZ1c.eszJ2B0a.execute(new LNd998w(str3, str, i10, j10, str2, map, context));
    }

    @Override // com.paytm.network.NetworkModuleErrorInterface
    public void onSuccess(Context context, int i10, String str, String str2, long j10, NetworkResponse networkResponse, CJRCommonNetworkCall.UserFacing userFacing, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, ConnectionMatrices connectionMatrices, double d10, Map map2) {
        onApiSuccess(context, i10, str, str2, j10, networkResponse, userFacing, map, q1ORKN(verticalId), connectionMatrices, d10, map2);
    }

    public String osx7Pl0E(int i10) {
        if (i10 == 0) {
            return "low";
        }
        if (i10 == 1) {
            return "normal";
        }
        if (i10 == 2) {
            return "high";
        }
        if (i10 != 3) {
            return null;
        }
        return DataProviderConfig.RENDER_MODE_IMMEDIATE;
    }

    public String q1ORKN(CJRCommonNetworkCall.VerticalId verticalId) {
        if (verticalId != null) {
            return verticalId.toString();
        }
        return null;
    }

    public final void rjljd6i(PI2oT3rO.N1vNRFSd n1vNRFSd, HashMap map) {
        if (n1vNRFSd == null || map == null) {
            return;
        }
        if (map.containsKey("e2eEncMs") || map.containsKey("e2eDecMs")) {
            String str = (String) map.get("e2eEncMs");
            String str2 = (String) map.get("e2eDecMs");
            if (str != null) {
                n1vNRFSd.jwHWK(Long.parseLong(str));
            }
            if (str2 != null) {
                n1vNRFSd.gGesuy64(Long.parseLong(str2));
            }
        }
    }

    @Override // com.paytm.network.NetworkModuleErrorInterface
    public void onError(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, ConnectionMatrices connectionMatrices, String str4, Map map2) {
        onApiError(context, i10, str, str2, str3, j10, userFacing, map, q1ORKN(verticalId), connectionMatrices, str4, map2);
    }

    @Override // com.paytm.network.NetworkModuleErrorInterface
    public void onApiError(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap map, String str4, ConnectionMatrices connectionMatrices, String str5, Map map2) {
        if (map != null && map.get("exception_name") != null && ((String) map.get("exception_name")).equals("out_of_memory_exception")) {
            Ac.HicDZW.eLbhX59K("url" + p497q7.SFMiYa.COLON + Uri.parse(str).buildUpon().clearQuery().toString() + PBHawkeyeErrorHandler.FABRIC_ATTR_BODY + p497q7.SFMiYa.COLON + str2);
            return;
        }
        PNhZ1c.eszJ2B0a.execute(new RFQ3AA8(map, i10, str, j10, str2, userFacing, connectionMatrices, str5, str3, str4, context, map2));
    }
}
