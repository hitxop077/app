package net.one97.paytm.utils;

import com.google.firebase.perf.metrics.Trace;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.storefront.client.SFEventPriority;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Db8eU7XV {
    public static Trace aXYSYCVY;
    public static Trace dUI84;
    public static D7.RFQ3AA8 eLbhX59K;
    public static String oZ7qYn;
    public static Trace osx7Pl0E;
    public static Trace rjljd6i;
    public static Trace zDWsfFRp;
    public static D7.RFQ3AA8 zPJpxWz;
    public static final Db8eU7XV eszJ2B0a = new Db8eU7XV();
    public static String ivfTYNl = "success";
    public static final int qLLw0g = 8;

    public final String aXYSYCVY(int i10) {
        switch (i10) {
            case -16:
                return "UNSAFE_RESOURCE";
            case -15:
                return "TOO_MANY_REQUESTS";
            case -14:
                return "FILE_NOT_FOUND";
            case -13:
                return "FILE";
            case -12:
                return "BAD_URL";
            case -11:
                return "FAILED_SSL_HANDSHAKE";
            case SFEventPriority.LOW /* -10 */:
                return "UNSUPPORTED_SCHEME";
            case -9:
                return "REDIRECT_LOOP";
            case -8:
                return "TIMEOUT";
            case -7:
                return "IO";
            case -6:
                return "CONNECT";
            case -5:
                return "PROXY_AUTHENTICATION";
            case -4:
                return "AUTHENTICATION";
            case -3:
                return "UNSUPPORTED_AUTH_SCHEME";
            case -2:
                return "HOST_LOOKUP";
            case -1:
                return "UNKNOWN";
            default:
                switch (i10) {
                    case 400:
                        return "HTTP_BAD_REQUEST";
                    case 401:
                        return "HTTP_UNAUTHORIZED";
                    case 402:
                        return "HTTP_PAYMENT REQUIRED";
                    case 403:
                        return "HTTP_FORBIDDEN";
                    case 404:
                        return "HTTP_NOT_FOUND";
                    case 405:
                        return "HTTP_METHOD_NOT_ALLOWED";
                    case p497q7.SFMiYa.ERROR_CODE_406 /* 406 */:
                        return "HTTP_NOT_ACCEPTABLE";
                    case 407:
                        return "HTTP_PROXY_AUTHENTICATION_REQUIRED";
                    case 408:
                        return "HTTP_REQUEST TIME-OUT";
                    case p497q7.SFMiYa.ERROR_CODE_409 /* 409 */:
                        return "HTTP_CONFLICT";
                    case 410:
                        return "HTTP_GONE";
                    case 411:
                        return "HTTP_LENGTH_REQUIRED";
                    case 412:
                        return "HTTP_PRECONDITION_FAILED";
                    case 413:
                        return "HTTP_REQUEST_ENTITY_TOO_LARGE";
                    case 414:
                        return "HTTP_REQUEST_URI_TOO_LARGE";
                    case 415:
                        return "HTTP_UNSUPPORTED_MEDIA_TYPE";
                    case 416:
                        return "HTTP_REQUESTED_RANGE_NOT_SATISFIABLE";
                    case 417:
                        return "HTTP_EXPECTATION_FAILED";
                    default:
                        switch (i10) {
                            case 500:
                                return "HTTP_INTERNAL_SERVER_ERROR";
                            case p497q7.SFMiYa.NO_COST_EMI_REQUEST /* 501 */:
                                return "HTTP_NOT_IMPLEMENTED";
                            case 502:
                                return "HTTP_BAD_GATEWAY";
                            case 503:
                                return "HTTP_SERVICE_UNAVAILABLE";
                            case 504:
                                return "HTTP_GATEWAY_TIME_OUT";
                            case p497q7.SFMiYa.ERROR_CODE_505 /* 505 */:
                                return "HTTP_VERSION_NOT_SUPPORTED";
                            default:
                                return String.valueOf(i10);
                        }
                }
        }
    }

    public final void dUI84() {
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg("phoenix_trace", "phoenix_webPage_trace", CollectionsKt.listOf(D7.MY3jR.FIREBASE), "vertical_name"));
        zPJpxWz = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("phoenix_onPageStartedToOnPageFinish_trace");
        }
    }

    public final void eLbhX59K(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            Trace trace = zDWsfFRp;
            if (trace != null) {
                trace.putAttribute("errorName", eszJ2B0a.aXYSYCVY(iIntValue));
            }
            ivfTYNl = "fail";
        }
        uTIfLNK0();
    }

    public final void eszJ2B0a() {
        aXYSYCVY = null;
    }

    public final void ivfTYNl() {
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg("deeplink_trace", "deeplink_handle_trace", CollectionsKt.listOf(D7.MY3jR.FIREBASE), "/"));
        eLbhX59K = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("deepLinkEngine_handleDeepLink_trace");
        }
    }

    public final void jAM6dcNA(String str, String str2) {
        Trace trace = aXYSYCVY;
        if (trace != null) {
            String str3 = oZ7qYn;
            if (str3 == null) {
                str3 = "";
            }
            trace.putAttribute("v2AppDetailsApi_status", str3);
        }
        Trace trace2 = aXYSYCVY;
        if (trace2 != null) {
            if (str2 == null) {
                str2 = "";
            }
            trace2.putAttribute("appType", str2);
        }
        Trace trace3 = aXYSYCVY;
        if (trace3 != null) {
            trace3.stop();
        }
        aXYSYCVY = null;
    }

    public final void mTWLV() {
        Trace trace = dUI84;
        if (trace != null) {
            trace.stop();
        }
        dUI84 = null;
    }

    public final void oZ7qYn() {
        Trace traceIvfTYNl = Y.N1vNRFSd.eLbhX59K().ivfTYNl("phoenix_activity_onCreate_trace");
        osx7Pl0E = traceIvfTYNl;
        if (traceIvfTYNl != null) {
            traceIvfTYNl.start();
        }
    }

    public final void osx7Pl0E() {
        ivfTYNl = "success";
        Trace traceIvfTYNl = Y.N1vNRFSd.eLbhX59K().ivfTYNl("h5_page");
        zDWsfFRp = traceIvfTYNl;
        if (traceIvfTYNl != null) {
            traceIvfTYNl.start();
        }
    }

    public final void q1ORKN(String str, String str2) {
        D7.RFQ3AA8 rfq3aa8;
        if (str != null && str.length() != 0) {
            String strRtsRj = rtsRj(str);
            D7.RFQ3AA8 rfq3aa9 = eLbhX59K;
            if (rfq3aa9 != null) {
                rfq3aa9.aXYSYCVY("webLink", strRtsRj);
            }
        }
        if (str2 != null && str2.length() != 0 && (rfq3aa8 = eLbhX59K) != null) {
            rfq3aa8.aXYSYCVY(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, str2);
        }
        D7.RFQ3AA8 rfq3aa10 = eLbhX59K;
        if (rfq3aa10 != null) {
            rfq3aa10.eszJ2B0a(true);
        }
        eLbhX59K = null;
    }

    public final void qLLw0g(String str) {
        Trace trace;
        if (aXYSYCVY == null) {
            oZ7qYn = null;
            Trace traceIvfTYNl = Y.N1vNRFSd.eLbhX59K().ivfTYNl("phoenix_start_activity_webPageStart_trace");
            aXYSYCVY = traceIvfTYNl;
            if (traceIvfTYNl != null) {
                traceIvfTYNl.start();
            }
            osx7Pl0E();
        }
        if (str == null || str.length() == 0 || (trace = aXYSYCVY) == null) {
            return;
        }
        trace.putAttribute("aId", str);
    }

    public final void rJCQt16() {
        Trace trace = rjljd6i;
        if (trace != null) {
            trace.stop();
        }
        rjljd6i = null;
    }

    public final void rjljd6i() {
        Trace traceIvfTYNl = Y.N1vNRFSd.eLbhX59K().ivfTYNl("phoenix_activity_setContentView_trace");
        dUI84 = traceIvfTYNl;
        if (traceIvfTYNl != null) {
            traceIvfTYNl.start();
        }
    }

    public final String rtsRj(String str) {
        if (str.length() <= 100) {
            return str;
        }
        String strSubstring = str.substring(0, 100);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void uTIfLNK0() {
        Trace trace = zDWsfFRp;
        if (trace != null) {
            trace.putAttribute("status", ivfTYNl);
        }
        Trace trace2 = zDWsfFRp;
        if (trace2 != null) {
            trace2.stop();
        }
        zDWsfFRp = null;
    }

    public final void uYRSwDm(String str) {
        D7.RFQ3AA8 rfq3aa8;
        if (str != null && str.length() != 0 && (rfq3aa8 = zPJpxWz) != null) {
            rfq3aa8.aXYSYCVY("aId", str);
        }
        D7.RFQ3AA8 rfq3aa9 = eLbhX59K;
        if (rfq3aa9 != null) {
            rfq3aa9.eszJ2B0a(true);
        }
        eLbhX59K = null;
    }

    public final void yxejkub() {
        Trace trace = osx7Pl0E;
        if (trace != null) {
            trace.stop();
        }
        osx7Pl0E = null;
    }

    public final void zDWsfFRp(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (oZ7qYn == null) {
            oZ7qYn = status;
        }
    }

    public final void zPJpxWz() {
        Trace traceIvfTYNl = Y.N1vNRFSd.eLbhX59K().ivfTYNl("phoenix_layoutInflation_trace");
        rjljd6i = traceIvfTYNl;
        if (traceIvfTYNl != null) {
            traceIvfTYNl.start();
        }
    }
}
