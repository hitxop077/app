package net.one97.paytm.utils;

import Bd.HawkEyeMaskRegex;
import Pj.HawkeyeEventMetaData;
import android.content.Context;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.PaytmNetworkConstants;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.models.QrData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class PI2oT3rO {
    public static final ExecutorService eszJ2B0a = Executors.newSingleThreadExecutor();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {

        @SerializedName("gtmKey")
        private String aXYSYCVY;

        @SerializedName("exceptionType")
        private String dUI84;

        @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE)
        private String eLbhX59K;

        @SerializedName(p497q7.SFMiYa.DEEP_LINK_URL)
        private String eszJ2B0a;

        @SerializedName("resId")
        private String ivfTYNl;

        @SerializedName("value")
        private String osx7Pl0E;

        @SerializedName("isComingFromNotification")
        private boolean zDWsfFRp;

        public void aXYSYCVY(String str) {
            this.eszJ2B0a = str;
        }

        public void dUI84(String str) {
            this.osx7Pl0E = str;
        }

        public void eLbhX59K(String str) {
            this.dUI84 = str;
        }

        public void ivfTYNl(String str) {
            this.ivfTYNl = str;
        }

        public void osx7Pl0E(String str) {
            this.eLbhX59K = str;
        }

        public void zDWsfFRp(boolean z10) {
            this.zDWsfFRp = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {

        @SerializedName("lon")
        private float aXYSYCVY;

        @SerializedName(SDKConstants.LATITUDE)
        private float eszJ2B0a;

        public LNd998w(float f10, float f11) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {

        @SerializedName("moduleSize")
        private String aXYSYCVY;

        @SerializedName("availableInternalMemory")
        private float dUI84;

        @SerializedName("statusCode")
        private String eLbhX59K;

        @SerializedName("moduleName")
        private String eszJ2B0a;

        @SerializedName("downloadTime")
        private String ivfTYNl;

        @SerializedName("exception")
        private String osx7Pl0E;

        @SerializedName("ec")
        private String zDWsfFRp;

        public void aXYSYCVY(String str) {
            this.ivfTYNl = str;
        }

        public void dUI84(String str) {
            this.eLbhX59K = str;
        }

        public void eLbhX59K(String str) {
            this.zDWsfFRp = str;
        }

        public void eszJ2B0a(float f10) {
            this.dUI84 = f10;
        }

        public void ivfTYNl(String str) {
            this.eszJ2B0a = str;
        }

        public void osx7Pl0E(String str) {
            this.aXYSYCVY = str;
        }

        public void zDWsfFRp(String str) {
            this.osx7Pl0E = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {

        @SerializedName("ir")
        @Expose
        public boolean aB0u11;

        @SerializedName("errorCode")
        @Expose
        private int aNB31q;

        @SerializedName("qrData")
        private QrData aXYSYCVY;

        @SerializedName("lout")
        @Expose
        public String ajI4U;

        @SerializedName("cdr")
        @Expose
        private String akPTh9t;

        @SerializedName("ads")
        @Expose
        public Double asrpyB;

        @SerializedName("cs")
        @Expose
        public Double ax4dV;

        @Expose
        public String bJd1xA;

        @SerializedName("mct")
        @Expose
        private double baBvqf;

        @SerializedName("loc")
        @Expose
        LNd998w bsO5Vo;

        @SerializedName("cm1")
        @Expose
        private String bzHsCEa;

        @SerializedName("nt")
        @Expose
        private String c1pvtY;

        @SerializedName("ho")
        @Expose
        public boolean cNOKsX;

        @Expose
        public String cSo0B;

        @SerializedName("rs")
        @Expose
        private int ceTXybVl;

        @SerializedName("mtt")
        @Expose
        private double cn2fu;

        @SerializedName("rc")
        @Expose
        private int d3penA;

        @SerializedName("saf")
        private Boolean dUI84;

        @SerializedName("ci")
        @Expose
        private String dhljW;

        @SerializedName("rfs")
        @Expose
        public String e13FQ6;

        @SerializedName("nsd")
        @Expose
        private String eImdmIyv;

        @SerializedName("lt")
        private String eLbhX59K;

        @SerializedName("sfp")
        @Expose
        private int eTQUrp;

        @SerializedName("uri")
        @Expose
        private String egsKh;

        @SerializedName("e2eDecMs")
        @Expose
        private Long elpzZmY;

        @SerializedName("MTData")
        private HawkeyeEventMetaData eszJ2B0a;

        @SerializedName("rtm")
        @Expose
        private long f4bPf;

        @SerializedName("em")
        @Expose
        private String fIz14cTt;

        @SerializedName("sn")
        @Expose
        private String fk0tr;

        @SerializedName("vn")
        @Expose
        private String gA0EO;

        @SerializedName("asi")
        @Expose
        public String gGesuy64;

        @SerializedName("cm")
        @Expose
        private String gOqrBax;

        @SerializedName("mrst")
        @Expose
        private double gbFHS2;

        @SerializedName("ae")
        @Expose
        private String h50zL1N;

        @SerializedName("e2eEncMs")
        @Expose
        private Long hFmLjv;

        @SerializedName("deepLinkLogData")
        @Expose
        private AAnYcst hOK23P5;

        @SerializedName("cv1")
        @Expose
        private int htsFy;

        @SerializedName("ssc")
        @Expose
        public int iQPti;

        @SerializedName("lkr")
        private String ivfTYNl;

        @SerializedName("beTm")
        @Expose
        public int ixFdeR;

        @SerializedName("eventDescription")
        @Expose
        private String jAM6dcNA;

        @SerializedName("cm2")
        @Expose
        private String jNLC3lHE;

        @SerializedName("gpuCls")
        @Expose
        public String jQ1un5PA;

        @SerializedName("bp")
        @Expose
        private int jdF33N;

        @SerializedName("ch")
        @Expose
        public boolean jwHWK;

        @SerializedName("noc")
        @Expose
        public int k1RnCK1W;

        @SerializedName("cip")
        @Expose
        public String k85yoboL;

        @SerializedName("cm3")
        @Expose
        private String kOOHmYh;

        @SerializedName("transactionId")
        @Expose
        private String m7KrVcu;

        @SerializedName("ns")
        @Expose
        private double mK94T = -1.0d;

        @SerializedName("eventAction")
        @Expose
        private String mTWLV;

        @SerializedName("rsz")
        @Expose
        private int myMyVU;

        @SerializedName("eventTime")
        @Expose
        private String n84TFkA9;

        @SerializedName("trtt")
        @Expose
        public long nZaGFW;

        @SerializedName("vpn")
        @Expose
        private int nyeBEo;

        @SerializedName("tt")
        @Expose
        public boolean o2Yc6s8;

        @SerializedName("mrqt")
        @Expose
        private double oFBLnx7;

        @SerializedName(PaytmNetworkConstants.PREVIOUS_ERROR_CODE)
        @Expose
        public int oG3PNj;

        @SerializedName("cr")
        private Boolean oZ7qYn;

        @SerializedName("rcnt")
        @Expose
        public int oZuW0;

        @SerializedName("cv")
        @Expose
        private int oqgjooY;

        @SerializedName("bgl")
        private Boolean osx7Pl0E;

        @SerializedName("eventIdentifier")
        @Expose
        private String oyaOvpOs;

        @SerializedName("ps")
        @Expose
        public String pGHyP;

        @SerializedName("nsw")
        @Expose
        public String pIeOLUO0;

        @SerializedName("PID")
        @Expose
        private String pXVfQS;

        @SerializedName("tv")
        @Expose
        public String pfHToxF;

        @SerializedName("cdTm")
        @Expose
        public int pjLCAo;

        @SerializedName("rwt")
        @Expose
        public long pv6OM;

        @SerializedName("ce")
        @Expose
        private String pwNLHN6;

        @SerializedName("avc")
        @Expose
        private String q1ORKN;

        @SerializedName("rfp")
        @Expose
        public String qCP0O;

        @SerializedName("sbb")
        @Expose
        private int qLLw0g;

        @SerializedName("ap")
        @Expose
        public String r5PETn;

        @SerializedName("Debug")
        @Expose
        public boolean rCZ0V;

        @SerializedName("cfRay")
        @Expose
        private String rD35B;

        @SerializedName("nst")
        @Expose
        public String rE2D9ww;

        @SerializedName("eventScreenName")
        @Expose
        private String rJCQt16;

        @SerializedName("perfData")
        private D7.AAnYcst rjljd6i;

        @SerializedName("dfmData")
        @Expose
        private MY3jR rrOpSI;

        @SerializedName("eventMeta")
        @Expose
        private String rtsRj;

        @SerializedName("dc")
        @Expose
        public String rxiMtKDl;

        @SerializedName("nc")
        @Expose
        private String sMxPLer;

        @SerializedName("mid")
        @Expose
        private String sVizei;

        @SerializedName("nsc")
        @Expose
        public int sgCXktTD;

        @SerializedName("rty")
        @Expose
        private String sgXstV;

        @SerializedName("msct")
        @Expose
        private double supclA;

        @SerializedName(p497q7.SFMiYa.KYC_DL)
        @Expose
        private long sxIF4R1;

        @SerializedName("dt")
        @Expose
        private long tV9jQB5;

        @SerializedName(p497q7.SFMiYa.KEY_TC)
        @Expose
        public int u4hrVG5i;

        @SerializedName("ts")
        @Expose
        private String uTIfLNK0;

        @SerializedName("et")
        @Expose
        private String uYRSwDm;

        @SerializedName("cm4")
        @Expose
        private String wZvYQ;

        @SerializedName("tm")
        @Expose
        private String wtGiK9b;

        @SerializedName("preCon")
        @Expose
        private Integer xAepMXB;

        @SerializedName("sc")
        @Expose
        public int yRhi0ouT;

        @SerializedName("uf")
        @Expose
        private String ydGaB1bU;

        @SerializedName("xar")
        @Expose
        public String yiLiUsMh;

        @SerializedName("eventName")
        @Expose
        private String yxejkub;

        @SerializedName("fn")
        @Expose
        private String z3luKc;

        @SerializedName("tn")
        private String zDWsfFRp;

        @SerializedName("appVersion")
        @Expose
        private String zPJpxWz;

        @SerializedName("isz")
        @Expose
        public Double zgyCN88q;

        @SerializedName("mdlt")
        @Expose
        private double zlPyDfl;

        public void aB0u11(int i10) {
            this.oqgjooY = i10;
        }

        public void ajI4U(int i10) {
            this.ixFdeR = i10;
        }

        public String akPTh9t() {
            return this.uYRSwDm;
        }

        public void asrpyB(String str) {
            this.pwNLHN6 = str;
        }

        public void ax4dV(String str) {
            this.wZvYQ = str;
        }

        public void bJd1xA(String str) {
            this.oyaOvpOs = str;
        }

        public void bYzRfh(String str) {
            this.sVizei = str;
        }

        public String baBvqf() {
            return this.zDWsfFRp;
        }

        public Boolean bzHsCEa() {
            return this.osx7Pl0E;
        }

        public void cNOKsX(String str) {
            this.bzHsCEa = str;
        }

        public void cSo0B(String str) {
            this.jAM6dcNA = str;
        }

        public void cn2fu(String str) {
            this.q1ORKN = str;
        }

        public void dSqtT(String str) {
            this.uTIfLNK0 = str;
        }

        public String dhljW() {
            return this.eLbhX59K;
        }

        public void e0iijGfH(double d10) {
            this.mK94T = d10;
        }

        public void e13FQ6(int i10) {
            this.jdF33N = i10;
        }

        public void eS7gMnr(Boolean bool) {
            this.dUI84 = bool;
        }

        public void elpzZmY(String str) {
            this.ivfTYNl = str;
        }

        public void fDw2PHn(String str) {
            this.sMxPLer = str;
        }

        public void fJF5ikJ(String str) {
            this.c1pvtY = str;
        }

        public void g6RGH0(double d10) {
            this.cn2fu = d10;
        }

        public void gGesuy64(long j10) {
            this.elpzZmY = Long.valueOf(j10);
        }

        public String gOqrBax() {
            return this.r5PETn;
        }

        public void gbFHS2(String str) {
            this.r5PETn = str;
        }

        public void h50zL1N(String str) {
            this.n84TFkA9 = str;
        }

        public void hFmLjv(boolean z10) {
            this.o2Yc6s8 = z10;
        }

        public void hdY4U1I(int i10) {
            this.nyeBEo = i10;
        }

        public String htsFy() {
            return this.ivfTYNl;
        }

        public void hykDcAq(String str) {
            this.egsKh = str;
        }

        public void iH2Sq1o7(String str) {
            this.m7KrVcu = str;
        }

        public void iQJlO(String str) {
            this.qCP0O = str;
        }

        public void iQPti(String str) {
            this.dhljW = str;
        }

        public void iqeJCB(int i10) {
            this.d3penA = i10;
        }

        public void ixFdeR(double d10) {
            this.zlPyDfl = d10;
        }

        public void jAMNa31d(String str) {
            this.zDWsfFRp = str;
        }

        public Boolean jNLC3lHE() {
            return this.oZ7qYn;
        }

        public void jQ1un5PA(LNd998w lNd998w) {
            this.bsO5Vo = lNd998w;
        }

        public void jwHWK(long j10) {
            this.hFmLjv = Long.valueOf(j10);
        }

        public void k1RnCK1W(String str) {
            this.akPTh9t = str;
        }

        public void k3b39g5(String str) {
            this.pXVfQS = str;
        }

        public void k85yoboL(HawkeyeEventMetaData mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        public Integer kOOHmYh() {
            return Integer.valueOf(this.oqgjooY);
        }

        public void ksKCnVS(String str) {
            this.ydGaB1bU = str;
        }

        public void kuaYnerb(D7.AAnYcst aAnYcst) {
            this.rjljd6i = aAnYcst;
        }

        public void leZeY(String str) {
            this.sgXstV = str;
        }

        public void nCkWf(double d10) {
            this.gbFHS2 = d10;
        }

        public void nZaGFW(long j10) {
            this.tV9jQB5 = j10;
        }

        public void o2Yc6s8(String str) {
            this.mTWLV = str;
        }

        public void oFBLnx7(String str) {
            this.h50zL1N = str;
        }

        public void oG3PNj(MY3jR mY3jR) {
            this.rrOpSI = mY3jR;
        }

        public void oZuW0(String str) {
            this.rtsRj = str;
        }

        public String oqgjooY() {
            return this.z3luKc;
        }

        public void owktvLvb(String str) {
            this.pfHToxF = str;
        }

        public void pCNha(int i10) {
            this.qLLw0g = i10;
        }

        public void pGHyP(String str) {
            this.rD35B = str;
        }

        public void pIeOLUO0(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.gOqrBax = str.substring(0, Math.min(str.length(), 1023));
        }

        public Boolean pXVfQS() {
            return this.dUI84;
        }

        public void pe41HzYS(int i10) {
            this.ceTXybVl = i10;
        }

        public void pfHToxF(String str) {
            this.fIz14cTt = str;
        }

        public void pjLCAo(double d10) {
            this.baBvqf = d10;
        }

        public void pv6OM(long j10) {
            this.sxIF4R1 = j10;
        }

        public void pwNLHN6(String str) {
            this.rJCQt16 = str;
        }

        public void q621agW(String str) {
            this.yiLiUsMh = str;
        }

        public void qCP0O(Boolean bool) {
            this.osx7Pl0E = bool;
        }

        public void qTUhfZ(String str) {
            this.fk0tr = str;
        }

        public void r1Qlf(QrData qrData) {
            this.aXYSYCVY = qrData;
        }

        public void r5PETn(int i10) {
            this.aNB31q = i10;
        }

        public void rCZ0V(int i10) {
            this.pjLCAo = i10;
        }

        public void rD35B(String str) {
            this.yxejkub = str;
        }

        public void rE2D9ww(AAnYcst aAnYcst) {
            this.hOK23P5 = aAnYcst;
        }

        public void rxiMtKDl(String str) {
            this.eLbhX59K = str;
        }

        public void sgCXktTD(int i10) {
            this.htsFy = i10;
        }

        public void supclA(String str) {
            this.zPJpxWz = str;
        }

        public void sxIF4R1(boolean z10) {
            this.cNOKsX = z10;
        }

        public void tF6en9aP(long j10) {
            this.f4bPf = j10;
        }

        public void tLvuDX9(String str) {
            this.wtGiK9b = str;
        }

        public void tV9jQB5(String str) {
            this.z3luKc = str;
        }

        public String toString() {
            return "Payload{mtData=" + this.eszJ2B0a + ", qrData=" + this.aXYSYCVY + ", trace=" + this.rjljd6i + ", uri='" + this.egsKh + "', deepLinkLogData=" + this.hOK23P5 + ", customMessage='" + this.gOqrBax + "', customMessage1='" + this.bzHsCEa + "', customMessage2='" + this.jNLC3lHE + "', customValue=" + this.oqgjooY + ", customValue1=" + this.htsFy + '}';
        }

        public void u4hrVG5i(String str) {
            this.jNLC3lHE = str;
        }

        public void vBYu1(String str) {
            this.gA0EO = str;
        }

        public Integer wZvYQ() {
            return Integer.valueOf(this.htsFy);
        }

        public void wzitIAJ8(double d10) {
            this.supclA = d10;
        }

        public void xAepMXB(String str) {
            this.uYRSwDm = str;
        }

        public void xtDvlagA(int i10) {
            this.xAepMXB = Integer.valueOf(i10);
        }

        public void yRR2N(int i10) {
            this.myMyVU = i10;
        }

        public void yRhi0ouT(boolean z10) {
            this.jwHWK = z10;
        }

        public void yeAakhkZ(double d10) {
            this.oFBLnx7 = d10;
        }

        public void yiLiUsMh(Boolean bool) {
            this.oZ7qYn = bool;
        }

        public void zgyCN88q(String str) {
            this.kOOHmYh = str;
        }

        public String zlPyDfl() {
            return this.gA0EO;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        ApiError(SDKConstants.EventType.ApiError),
        LocalError(SDKConstants.EventType.LocalError),
        ApiLog(SDKConstants.EventType.ApiLog),
        DeepLinkLog("deepLinkLog"),
        DFMLog("dfmLog"),
        ImgLog("imgLog"),
        ImgLogNew("imgLogNew"),
        PushExtraLog("pushExtraLog"),
        PerformanceLog(PBHawkeyeErrorHandler.PERF_LOG),
        HealthLog("healthLog");

        public final String stringValue;

        RFQ3AA8(String str) {
            this.stringValue = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public enum XbU7b {
        NONE("None"),
        USER_FACING("true"),
        SILENT(SDKConstants.FALSE);

        private final String stringValue;

        XbU7b(String str) {
            this.stringValue = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.stringValue;
        }
    }

    public static void dUI84(N1vNRFSd n1vNRFSd) {
        HawkEyeMaskRegex xbU7b = new HawkEyeMaskRegex(PBHawkeyeErrorHandler.VAL_HAWKEYE_PII_MASK_REGEX, 80);
        n1vNRFSd.toString();
        if (!TextUtils.isEmpty(n1vNRFSd.gOqrBax)) {
            String strRtsRj = Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj(n1vNRFSd.gOqrBax, xbU7b);
            if (!TextUtils.isEmpty(strRtsRj)) {
                n1vNRFSd.pIeOLUO0(strRtsRj);
            }
        }
        if (!TextUtils.isEmpty(n1vNRFSd.bzHsCEa)) {
            String strRtsRj2 = Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj(n1vNRFSd.bzHsCEa, xbU7b);
            if (!TextUtils.isEmpty(strRtsRj2)) {
                n1vNRFSd.cNOKsX(strRtsRj2);
            }
        }
        if (!TextUtils.isEmpty(n1vNRFSd.jNLC3lHE)) {
            String strRtsRj3 = Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj(n1vNRFSd.jNLC3lHE, xbU7b);
            if (!TextUtils.isEmpty(strRtsRj3)) {
                n1vNRFSd.u4hrVG5i(strRtsRj3);
            }
        }
        if (!TextUtils.isEmpty(n1vNRFSd.egsKh)) {
            String strRtsRj4 = Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj(n1vNRFSd.egsKh, xbU7b);
            if (!TextUtils.isEmpty(strRtsRj4)) {
                n1vNRFSd.hykDcAq(strRtsRj4);
            }
        }
        if (n1vNRFSd.hOK23P5 != null && !TextUtils.isEmpty(n1vNRFSd.hOK23P5.eszJ2B0a)) {
            String strRtsRj5 = Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj(n1vNRFSd.hOK23P5.eszJ2B0a, xbU7b);
            if (!TextUtils.isEmpty(strRtsRj5)) {
                n1vNRFSd.hOK23P5.aXYSYCVY(strRtsRj5);
            }
        }
        if (n1vNRFSd.aXYSYCVY != null && !TextUtils.isEmpty(n1vNRFSd.aXYSYCVY.getQrPayload())) {
            String strRtsRj6 = Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj(n1vNRFSd.aXYSYCVY.getQrPayload(), xbU7b);
            if (!TextUtils.isEmpty(strRtsRj6)) {
                n1vNRFSd.aXYSYCVY.setQrPayload(strRtsRj6);
            }
        }
        if (n1vNRFSd.rjljd6i != null) {
            HashMap<String, String> traceDynamicAttributes = n1vNRFSd.rjljd6i.getTraceDynamicAttributes();
            if (traceDynamicAttributes.isEmpty() || TextUtils.isEmpty(traceDynamicAttributes.get("webLink"))) {
                return;
            }
            String strRtsRj7 = Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj(traceDynamicAttributes.get("webLink"), xbU7b);
            if (TextUtils.isEmpty(strRtsRj7)) {
                return;
            }
            n1vNRFSd.rjljd6i.putAttribute("webLink", strRtsRj7);
        }
    }

    public static void eLbhX59K() {
        try {
            W4.XbU7b.eLbhX59K().aXYSYCVY().aXYSYCVY();
        } catch (p159f5.MY3jR unused) {
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static boolean ivfTYNl() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void oZ7qYn(Context context, N1vNRFSd n1vNRFSd) {
        p497q7.CWlPQz9u cWlPQz9u = p497q7.CWlPQz9u.eszJ2B0a;
        n1vNRFSd.e13FQ6 = String.valueOf(cWlPQz9u.ivfTYNl(context));
        n1vNRFSd.rCZ0V = p480pl.MY3jR.uTIfLNK0();
        n1vNRFSd.pGHyP = cWlPQz9u.zPJpxWz(context);
        List listOZ7qYn = cWlPQz9u.oZ7qYn(context);
        if (listOZ7qYn.size() == 3) {
            Double d10 = (Double) listOZ7qYn.get(0);
            Double d11 = (Double) listOZ7qYn.get(1);
            Double d12 = (Double) listOZ7qYn.get(2);
            n1vNRFSd.zgyCN88q = d10;
            n1vNRFSd.asrpyB = d11;
            n1vNRFSd.ax4dV = d12;
        }
        n1vNRFSd.k1RnCK1W = Runtime.getRuntime().availableProcessors();
        int iELbhX59K = cWlPQz9u.eLbhX59K(context);
        if (iELbhX59K != -1) {
            n1vNRFSd.yRhi0ouT = iELbhX59K;
        }
        n1vNRFSd.ajI4U = cWlPQz9u.osx7Pl0E();
        int iUTIfLNK0 = cWlPQz9u.uTIfLNK0(context);
        if (iUTIfLNK0 != -1) {
            n1vNRFSd.iQPti = iUTIfLNK0;
        }
        n1vNRFSd.aB0u11 = net.one97.paytm.integrity.Bv3FS.eszJ2B0a.uYRSwDm(context);
        n1vNRFSd.rxiMtKDl = p763z6.AAnYcst.get().toString();
        n1vNRFSd.jQ1un5PA = p763z6.MY3jR.get(context).toString();
        n1vNRFSd.gGesuy64 = p497q7.Lx1jI.dhljW(context) + "" + CJRJarvisApplication.getAppContext().getAppSessionTime();
        n1vNRFSd.u4hrVG5i = cWlPQz9u.q1ORKN();
    }

    public static boolean osx7Pl0E(String str, Set set) {
        if (str == null) {
            return false;
        }
        return set.contains(str.toLowerCase());
    }

    public static void q1ORKN(String str, Context context, String str2) {
        W4.XbU7b xbU7bELbhX59K;
        try {
            try {
                xbU7bELbhX59K = W4.XbU7b.eLbhX59K();
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        } catch (IllegalStateException unused) {
            xbU7bELbhX59K = null;
        }
        try {
            xbU7bELbhX59K.aXYSYCVY().eszJ2B0a(new j5.AAnYcst.MY3jR(str2).q1ORKN(Boolean.TRUE).qLLw0g(str).zPJpxWz());
        } catch (p159f5.MY3jR unused2) {
        }
    }

    public static void qLLw0g(final Object obj, final String str, final Context context) {
        if (ivfTYNl()) {
            eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.IvVqPzQ
                @Override // java.lang.Runnable
                public final void run() {
                    PI2oT3rO.zPJpxWz(obj, str, context);
                }
            });
        } else {
            zPJpxWz(obj, str, context);
        }
    }

    public static void rjljd6i(N1vNRFSd n1vNRFSd, Context context) {
        Objects.toString(n1vNRFSd);
        PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
        if (n1vNRFSd.zlPyDfl() != null) {
            pBHawkEyePayload.setVerticalName(n1vNRFSd.zlPyDfl());
        }
        if (n1vNRFSd.oqgjooY() != null) {
            pBHawkEyePayload.setFlownName(n1vNRFSd.oqgjooY());
        }
        if (n1vNRFSd.akPTh9t() != null) {
            pBHawkEyePayload.setEventType(n1vNRFSd.akPTh9t());
        }
        if (n1vNRFSd.kOOHmYh() != null) {
            pBHawkEyePayload.setCustomValue(n1vNRFSd.kOOHmYh().intValue());
        }
        if (n1vNRFSd.wZvYQ() != null) {
            pBHawkEyePayload.setCustomValue1(n1vNRFSd.wZvYQ().intValue());
        }
        if (n1vNRFSd.gOqrBax() != null) {
            pBHawkEyePayload.setApiPriority(n1vNRFSd.gOqrBax());
        }
        if (n1vNRFSd.fk0tr != null) {
            pBHawkEyePayload.setScreenName(n1vNRFSd.fk0tr);
        }
        if (n1vNRFSd.egsKh != null) {
            pBHawkEyePayload.setUri(n1vNRFSd.egsKh);
        }
        if (n1vNRFSd.gOqrBax != null) {
            pBHawkEyePayload.setCustomMessage(n1vNRFSd.gOqrBax);
        }
        if (n1vNRFSd.bzHsCEa != null) {
            pBHawkEyePayload.setCustomMessage1(n1vNRFSd.bzHsCEa);
        }
        if (n1vNRFSd.fIz14cTt != null) {
            pBHawkEyePayload.setErrorMsg(n1vNRFSd.fIz14cTt);
        }
        if (n1vNRFSd.yxejkub != null) {
            pBHawkEyePayload.setEventName(n1vNRFSd.yxejkub);
        }
        if (n1vNRFSd.mTWLV != null) {
            pBHawkEyePayload.setEventAction(n1vNRFSd.mTWLV);
        }
        if (n1vNRFSd.rJCQt16 != null) {
            pBHawkEyePayload.setEventScreenName(n1vNRFSd.rJCQt16);
        }
        if (n1vNRFSd.jAM6dcNA != null) {
            pBHawkEyePayload.setEventDescription(n1vNRFSd.jAM6dcNA);
        }
        if (n1vNRFSd.rtsRj != null) {
            pBHawkEyePayload.setEventMeta(n1vNRFSd.rtsRj);
        }
        if (n1vNRFSd.oyaOvpOs != null) {
            pBHawkEyePayload.setEventIdentifier(n1vNRFSd.oyaOvpOs);
        }
        if (n1vNRFSd.n84TFkA9 != null) {
            pBHawkEyePayload.setEventTime(n1vNRFSd.n84TFkA9);
        }
        if (n1vNRFSd.sVizei != null) {
            pBHawkEyePayload.setMid(n1vNRFSd.sVizei);
        }
        if (n1vNRFSd.m7KrVcu != null) {
            pBHawkEyePayload.setTransactionId(n1vNRFSd.m7KrVcu);
        }
        if (n1vNRFSd.dhljW != null) {
            pBHawkEyePayload.setCategoryId(n1vNRFSd.dhljW);
        }
        if (n1vNRFSd.pXVfQS != null) {
            pBHawkEyePayload.setProductId(n1vNRFSd.pXVfQS);
        }
        if (n1vNRFSd.zPJpxWz != null) {
            pBHawkEyePayload.setAppVersion(n1vNRFSd.zPJpxWz);
        }
        if (n1vNRFSd.q1ORKN != null) {
            pBHawkEyePayload.setAppVersionCode(n1vNRFSd.q1ORKN);
        }
        if (n1vNRFSd.uTIfLNK0 != null) {
            pBHawkEyePayload.setTimestamp(n1vNRFSd.uTIfLNK0);
        }
        if (n1vNRFSd.sMxPLer != null) {
            pBHawkEyePayload.setNetworkCarrier(n1vNRFSd.sMxPLer);
        }
        if (n1vNRFSd.c1pvtY != null) {
            pBHawkEyePayload.setNetworkType(n1vNRFSd.c1pvtY);
        }
        if (n1vNRFSd.eImdmIyv != null) {
            pBHawkEyePayload.setNetworkSpeed(n1vNRFSd.eImdmIyv);
        }
        if (n1vNRFSd.mK94T != -1.0d) {
            pBHawkEyePayload.setNetworkStrength(n1vNRFSd.mK94T);
        }
        if (n1vNRFSd.ydGaB1bU != null) {
            pBHawkEyePayload.setUserFacing(n1vNRFSd.ydGaB1bU);
        }
        if (n1vNRFSd.d3penA != 0) {
            pBHawkEyePayload.setResponseCode(n1vNRFSd.d3penA);
        }
        if (n1vNRFSd.f4bPf != 0) {
            pBHawkEyePayload.setResponseTime(n1vNRFSd.f4bPf);
        }
        if (n1vNRFSd.ceTXybVl != 0) {
            pBHawkEyePayload.setRequestSize(n1vNRFSd.ceTXybVl);
        }
        if (n1vNRFSd.myMyVU != 0) {
            pBHawkEyePayload.setResponseSize(n1vNRFSd.myMyVU);
        }
        if (n1vNRFSd.sgXstV != null) {
            pBHawkEyePayload.setResponseType(n1vNRFSd.sgXstV);
        }
        if (n1vNRFSd.aNB31q != 0) {
            pBHawkEyePayload.setErrorCode(n1vNRFSd.aNB31q);
        }
        if (n1vNRFSd.jdF33N != 0) {
            pBHawkEyePayload.setBatteryPercentage(n1vNRFSd.jdF33N);
        }
        if (n1vNRFSd.eTQUrp != 0) {
            pBHawkEyePayload.setStorageFreePercentage(n1vNRFSd.eTQUrp);
        }
        boolean z10 = n1vNRFSd.aB0u11;
        if (z10) {
            pBHawkEyePayload.setRooted(z10);
        }
        pBHawkEyePayload.setDebug(n1vNRFSd.rCZ0V);
        pBHawkEyePayload.setCacheHit(n1vNRFSd.jwHWK);
        int i10 = n1vNRFSd.oZuW0;
        if (i10 != 0) {
            pBHawkEyePayload.setRetryCount(i10);
        }
        int i11 = n1vNRFSd.yRhi0ouT;
        if (i11 != 0) {
            pBHawkEyePayload.setSimCount(i11);
        }
        int i12 = n1vNRFSd.iQPti;
        if (i12 != 0) {
            pBHawkEyePayload.setSimSlotCount(i12);
        }
        int i13 = n1vNRFSd.k1RnCK1W;
        if (i13 != 0) {
            pBHawkEyePayload.setNumOfCore(i13);
        }
        String str = n1vNRFSd.qCP0O;
        if (str != null) {
            pBHawkEyePayload.setRamFreePercentage(str);
        }
        String str2 = n1vNRFSd.e13FQ6;
        if (str2 != null) {
            pBHawkEyePayload.setRamFreeSize(str2);
        }
        String str3 = n1vNRFSd.ajI4U;
        if (str3 != null) {
            pBHawkEyePayload.setLastOSUpdateTime(str3);
        }
        String str4 = n1vNRFSd.rxiMtKDl;
        if (str4 != null) {
            pBHawkEyePayload.setDeviceClass(str4);
        }
        String str5 = n1vNRFSd.k85yoboL;
        if (str5 != null) {
            pBHawkEyePayload.setClientIP(str5);
        }
        if (n1vNRFSd.baBvqf != 0.0d) {
            pBHawkEyePayload.setMetricConnectionTime(n1vNRFSd.baBvqf);
        }
        if (n1vNRFSd.zlPyDfl != 0.0d) {
            pBHawkEyePayload.setMetricDomainLookupTime(n1vNRFSd.zlPyDfl);
        }
        if (n1vNRFSd.oFBLnx7 != 0.0d) {
            pBHawkEyePayload.setMetricRequestTime(n1vNRFSd.oFBLnx7);
        }
        if (n1vNRFSd.gbFHS2 != 0.0d) {
            pBHawkEyePayload.setMetricResponseTime(n1vNRFSd.gbFHS2);
        }
        if (n1vNRFSd.supclA != 0.0d) {
            pBHawkEyePayload.setMetricSecureConnectionTime(n1vNRFSd.supclA);
        }
        if (n1vNRFSd.cn2fu != 0.0d) {
            pBHawkEyePayload.setMetricTotalTime(n1vNRFSd.cn2fu);
        }
        String str6 = n1vNRFSd.gGesuy64;
        if (str6 != null) {
            pBHawkEyePayload.setAppSessionId(str6);
        }
        Double d10 = n1vNRFSd.asrpyB;
        if (d10 != null) {
            pBHawkEyePayload.setAppDataSize(d10);
        }
        Double d11 = n1vNRFSd.ax4dV;
        if (d11 != null) {
            pBHawkEyePayload.setCacheSize(d11);
        }
        Double d12 = n1vNRFSd.zgyCN88q;
        if (d12 != null) {
            pBHawkEyePayload.setInstallSize(d12);
        }
        long j10 = n1vNRFSd.pv6OM;
        if (j10 != 0) {
            pBHawkEyePayload.setRequestWaitTime(j10);
        }
        if (n1vNRFSd.tV9jQB5 != 0) {
            pBHawkEyePayload.setDeCompTime(n1vNRFSd.tV9jQB5);
        }
        if (n1vNRFSd.sxIF4R1 != 0) {
            pBHawkEyePayload.setDeCompSize(n1vNRFSd.sxIF4R1);
        }
        String str7 = n1vNRFSd.pIeOLUO0;
        if (str7 != null) {
            pBHawkEyePayload.setNetworkSwitch(str7);
        }
        int i14 = n1vNRFSd.sgCXktTD;
        if (i14 != 0) {
            pBHawkEyePayload.setNetworkSwitchCount(i14);
        }
        String str8 = n1vNRFSd.rE2D9ww;
        if (str8 != null) {
            pBHawkEyePayload.setNetworkSubType(str8);
        }
        String str9 = n1vNRFSd.pGHyP;
        if (str9 != null) {
            pBHawkEyePayload.setProcessState(str9);
        }
        if (n1vNRFSd.h50zL1N != null) {
            pBHawkEyePayload.setAcceptEncoding(n1vNRFSd.h50zL1N);
        }
        if (n1vNRFSd.pwNLHN6 != null) {
            pBHawkEyePayload.setContentEncoding(n1vNRFSd.pwNLHN6);
        }
        pBHawkEyePayload.toString();
        PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, PBHawkeyeErrorHandler.EventType.LocalError.toString(), context);
    }

    public static void uTIfLNK0(final String str, final Context context, final String str2) {
        if (ivfTYNl()) {
            eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.IDClkQ0
                @Override // java.lang.Runnable
                public final void run() {
                    PI2oT3rO.q1ORKN(str, context, str2);
                }
            });
        } else {
            q1ORKN(str, context, str2);
        }
    }

    public static N1vNRFSd uYRSwDm(N1vNRFSd n1vNRFSd, Context context, String str) {
        String strMK94T = p497q7.LNd998w.mK94T(context);
        String strGA0EO = p497q7.LNd998w.gA0EO(context);
        n1vNRFSd.supclA("10.86.13");
        n1vNRFSd.cn2fu(String.valueOf(722046));
        n1vNRFSd.xAepMXB(str);
        n1vNRFSd.tLvuDX9(net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a.hOK23P5());
        n1vNRFSd.e13FQ6(p189g5.AAnYcst.aXYSYCVY(context));
        q7.RkdvoZ.MY3jR mY3jRIvfTYNl = p497q7.RkdvoZ.ivfTYNl(context);
        n1vNRFSd.fJF5ikJ(mY3jRIvfTYNl.aXYSYCVY());
        n1vNRFSd.rE2D9ww = mY3jRIvfTYNl.eszJ2B0a();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        p497q7.ZQB7k zQB7k = p497q7.ZQB7k.eszJ2B0a;
        n1vNRFSd.dSqtT(simpleDateFormat.format(zQB7k.zDWsfFRp()));
        n1vNRFSd.hFmLjv(zQB7k.uYRSwDm());
        n1vNRFSd.fDw2PHn(zDWsfFRp(context));
        n1vNRFSd.pCNha(p497q7.LNd998w.sVizei(context));
        oZ7qYn(context, n1vNRFSd);
        dUI84(n1vNRFSd);
        if (strMK94T != null && strGA0EO != null && !strMK94T.isEmpty() && !strGA0EO.isEmpty()) {
            n1vNRFSd.jQ1un5PA(new LNd998w(Float.parseFloat(strMK94T), Float.parseFloat(strGA0EO)));
        }
        return n1vNRFSd;
    }

    public static String zDWsfFRp(Context context) {
        List<SubscriptionInfo> activeSubscriptionInfoList;
        try {
            SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context);
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0 || subscriptionManagerFrom == null || (activeSubscriptionInfoList = subscriptionManagerFrom.getActiveSubscriptionInfoList()) == null) {
                return "";
            }
            for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                if (subscriptionInfo.getSimSlotIndex() == 0) {
                    return subscriptionInfo.getCarrierName().toString();
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return "";
    }

    public static void zPJpxWz(Object obj, String str, Context context) {
        W4.XbU7b xbU7bELbhX59K;
        try {
            try {
                Set setDUI84 = Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().dUI84();
                Objects.toString(setDUI84);
                N1vNRFSd n1vNRFSdUYRSwDm = uYRSwDm((N1vNRFSd) obj, context, str);
                n1vNRFSdUYRSwDm.zlPyDfl();
                if (osx7Pl0E(n1vNRFSdUYRSwDm.zlPyDfl(), setDUI84)) {
                    n1vNRFSdUYRSwDm.toString();
                    rjljd6i(n1vNRFSdUYRSwDm, context);
                    return;
                }
                try {
                    xbU7bELbhX59K = W4.XbU7b.eLbhX59K();
                } catch (IllegalStateException unused) {
                    xbU7bELbhX59K = null;
                }
                if (Bd.N1vNRFSd.osx7Pl0E.aXYSYCVY().n84TFkA9(n1vNRFSdUYRSwDm)) {
                    xbU7bELbhX59K.aXYSYCVY().eszJ2B0a(new j5.AAnYcst.MY3jR(str).qLLw0g(n1vNRFSdUYRSwDm).zPJpxWz());
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        } catch (p159f5.MY3jR unused2) {
        }
    }
}
