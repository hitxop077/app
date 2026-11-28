package p409na;

import com.paytm.network.HttpStatusCodes;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PGzD6265 implements Comparable {
    public static final Map pJRO5;
    public static final List v89owQ;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final PGzD6265 zYD7SXW6 = new PGzD6265(100, "Continue");
    public static final PGzD6265 xINpNt2d = new PGzD6265(101, "Switching Protocols");
    public static final PGzD6265 fdmP9GD = new PGzD6265(102, PostPaymentConstants.RIVE_STATE_MACHINE);
    public static final PGzD6265 vskcqLTQ = new PGzD6265(200, "OK");
    public static final PGzD6265 pz7TsV = new PGzD6265(201, "Created");
    public static final PGzD6265 dNE3s = new PGzD6265(202, "Accepted");
    public static final PGzD6265 i2VlO = new PGzD6265(203, "Non-Authoritative Information");
    public static final PGzD6265 zigsCJW = new PGzD6265(204, "No Content");
    public static final PGzD6265 ca3iT = new PGzD6265(205, "Reset Content");
    public static final PGzD6265 bBHqyf = new PGzD6265(206, "Partial Content");
    public static final PGzD6265 xnFvJEz = new PGzD6265(207, "Multi-Status");
    public static final PGzD6265 cOkM2 = new PGzD6265(300, "Multiple Choices");
    public static final PGzD6265 sRtu3PUY = new PGzD6265(301, "Moved Permanently");
    public static final PGzD6265 ytgMq = new PGzD6265(302, "Found");
    public static final PGzD6265 lw3QOa = new PGzD6265(HttpStatusCodes.STATUS_CODE_SEE_OTHER, "See Other");
    public static final PGzD6265 qLTwSRg = new PGzD6265(304, "Not Modified");
    public static final PGzD6265 kEFka3 = new PGzD6265(305, "Use Proxy");
    public static final PGzD6265 nhkrxQ = new PGzD6265(306, "Switch Proxy");
    public static final PGzD6265 gzG2nSGx = new PGzD6265(HttpStatusCodes.STATUS_CODE_TEMPORARY_REDIRECT, "Temporary Redirect");
    public static final PGzD6265 aunfN = new PGzD6265(308, "Permanent Redirect");
    public static final PGzD6265 lxTJQA = new PGzD6265(400, "Bad Request");
    public static final PGzD6265 c7YX1WU9 = new PGzD6265(401, "Unauthorized");
    public static final PGzD6265 unpHX = new PGzD6265(402, "Payment Required");
    public static final PGzD6265 jac3rpKK = new PGzD6265(403, "Forbidden");
    public static final PGzD6265 egwiL = new PGzD6265(404, "Not Found");
    public static final PGzD6265 hPPIn = new PGzD6265(405, "Method Not Allowed");
    public static final PGzD6265 tEbMphw = new PGzD6265(SFMiYa.ERROR_CODE_406, "Not Acceptable");
    public static final PGzD6265 vzUOf = new PGzD6265(407, "Proxy Authentication Required");
    public static final PGzD6265 tsE7SX = new PGzD6265(408, "Request Timeout");
    public static final PGzD6265 rNBr2J6 = new PGzD6265(SFMiYa.ERROR_CODE_409, "Conflict");
    public static final PGzD6265 gWHlGdCk = new PGzD6265(410, "Gone");
    public static final PGzD6265 mmRtg = new PGzD6265(411, "Length Required");
    public static final PGzD6265 iAc5tE = new PGzD6265(412, "Precondition Failed");
    public static final PGzD6265 jjhZYMmG = new PGzD6265(413, "Payload Too Large");
    public static final PGzD6265 xDFeab8G = new PGzD6265(414, "Request-URI Too Long");
    public static final PGzD6265 kTQyJgB = new PGzD6265(415, "Unsupported Media Type");
    public static final PGzD6265 qfNLGfG = new PGzD6265(416, "Requested Range Not Satisfiable");
    public static final PGzD6265 iKLSkMU1 = new PGzD6265(417, "Expectation Failed");
    public static final PGzD6265 pl7gz = new PGzD6265(422, "Unprocessable Entity");
    public static final PGzD6265 dUMDR3 = new PGzD6265(423, "Locked");
    public static final PGzD6265 utI2b6 = new PGzD6265(SFMiYa.ERROR_CODE_424, "Failed Dependency");
    public static final PGzD6265 qIFPdAS = new PGzD6265(425, "Too Early");
    public static final PGzD6265 rIHX3 = new PGzD6265(426, "Upgrade Required");
    public static final PGzD6265 rVVCuD = new PGzD6265(429, "Too Many Requests");
    public static final PGzD6265 jG3Kcwxd = new PGzD6265(431, "Request Header Fields Too Large");
    public static final PGzD6265 pLwVUFgf = new PGzD6265(500, "Internal Server Error");
    public static final PGzD6265 x7Pg0Y = new PGzD6265(SFMiYa.NO_COST_EMI_REQUEST, "Not Implemented");
    public static final PGzD6265 lMYBjm1Z = new PGzD6265(502, "Bad Gateway");
    public static final PGzD6265 fhDfH = new PGzD6265(503, "Service Unavailable");
    public static final PGzD6265 xKNXp = new PGzD6265(504, "Gateway Timeout");
    public static final PGzD6265 w8CBmK = new PGzD6265(SFMiYa.ERROR_CODE_505, "HTTP Version Not Supported");
    public static final PGzD6265 yTL1Gt = new PGzD6265(506, "Variant Also Negotiates");
    public static final PGzD6265 cYUiV = new PGzD6265(507, "Insufficient Storage");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PGzD6265 aNB31q() {
            return PGzD6265.lw3QOa;
        }

        public final PGzD6265 aXYSYCVY() {
            return PGzD6265.dNE3s;
        }

        public final PGzD6265 akPTh9t() {
            return PGzD6265.yTL1Gt;
        }

        public final PGzD6265 bsO5Vo() {
            return PGzD6265.zigsCJW;
        }

        public final PGzD6265 bzHsCEa() {
            return PGzD6265.pl7gz;
        }

        public final PGzD6265 c1pvtY() {
            return PGzD6265.tEbMphw;
        }

        public final PGzD6265 ceTXybVl() {
            return PGzD6265.vzUOf;
        }

        public final PGzD6265 d3penA() {
            return PGzD6265.jG3Kcwxd;
        }

        public final PGzD6265 dUI84() {
            return PGzD6265.pz7TsV;
        }

        public final PGzD6265 eImdmIyv() {
            return PGzD6265.egwiL;
        }

        public final PGzD6265 eLbhX59K() {
            return PGzD6265.lMYBjm1Z;
        }

        public final PGzD6265 eTQUrp() {
            return PGzD6265.qLTwSRg;
        }

        public final PGzD6265 egsKh() {
            return PGzD6265.fdmP9GD;
        }

        public final PGzD6265 eszJ2B0a(int i10) {
            PGzD6265 pGzD6265 = (PGzD6265) PGzD6265.pJRO5.get(Integer.valueOf(i10));
            return pGzD6265 == null ? new PGzD6265(i10, "Unknown Status Code") : pGzD6265;
        }

        public final PGzD6265 f4bPf() {
            return PGzD6265.tsE7SX;
        }

        public final PGzD6265 fIz14cTt() {
            return PGzD6265.fhDfH;
        }

        public final PGzD6265 fk0tr() {
            return PGzD6265.aunfN;
        }

        public final PGzD6265 gA0EO() {
            return PGzD6265.unpHX;
        }

        public final PGzD6265 gOqrBax() {
            return PGzD6265.c7YX1WU9;
        }

        public final PGzD6265 hOK23P5() {
            return PGzD6265.qIFPdAS;
        }

        public final PGzD6265 ivfTYNl() {
            return PGzD6265.rNBr2J6;
        }

        public final PGzD6265 jAM6dcNA() {
            return PGzD6265.hPPIn;
        }

        public final PGzD6265 jNLC3lHE() {
            return PGzD6265.kTQyJgB;
        }

        public final PGzD6265 jdF33N() {
            return PGzD6265.jjhZYMmG;
        }

        public final PGzD6265 kOOHmYh() {
            return PGzD6265.rIHX3;
        }

        public final PGzD6265 m7KrVcu() {
            return PGzD6265.xINpNt2d;
        }

        public final PGzD6265 mK94T() {
            return PGzD6265.x7Pg0Y;
        }

        public final PGzD6265 mTWLV() {
            return PGzD6265.mmRtg;
        }

        public final PGzD6265 myMyVU() {
            return PGzD6265.xDFeab8G;
        }

        public final PGzD6265 n84TFkA9() {
            return PGzD6265.cOkM2;
        }

        public final PGzD6265 nyeBEo() {
            return PGzD6265.vskcqLTQ;
        }

        public final PGzD6265 oZ7qYn() {
            return PGzD6265.iKLSkMU1;
        }

        public final PGzD6265 oqgjooY() {
            return PGzD6265.w8CBmK;
        }

        public final PGzD6265 osx7Pl0E() {
            return PGzD6265.zYD7SXW6;
        }

        public final PGzD6265 oyaOvpOs() {
            return PGzD6265.xnFvJEz;
        }

        public final PGzD6265 q1ORKN() {
            return PGzD6265.xKNXp;
        }

        public final PGzD6265 qLLw0g() {
            return PGzD6265.ytgMq;
        }

        public final PGzD6265 rJCQt16() {
            return PGzD6265.dUMDR3;
        }

        public final PGzD6265 rjljd6i() {
            return PGzD6265.utI2b6;
        }

        public final PGzD6265 rrOpSI() {
            return PGzD6265.gzG2nSGx;
        }

        public final PGzD6265 rtsRj() {
            return PGzD6265.sRtu3PUY;
        }

        public final PGzD6265 sMxPLer() {
            return PGzD6265.i2VlO;
        }

        public final PGzD6265 sVizei() {
            return PGzD6265.nhkrxQ;
        }

        public final PGzD6265 sgXstV() {
            return PGzD6265.qfNLGfG;
        }

        public final PGzD6265 uTIfLNK0() {
            return PGzD6265.gWHlGdCk;
        }

        public final PGzD6265 uYRSwDm() {
            return PGzD6265.cYUiV;
        }

        public final PGzD6265 wZvYQ() {
            return PGzD6265.kEFka3;
        }

        public final PGzD6265 wtGiK9b() {
            return PGzD6265.bBHqyf;
        }

        public final PGzD6265 ydGaB1bU() {
            return PGzD6265.ca3iT;
        }

        public final PGzD6265 yiLiUsMh() {
            return PGzD6265.rVVCuD;
        }

        public final PGzD6265 yxejkub() {
            return PGzD6265.pLwVUFgf;
        }

        public final PGzD6265 z3luKc() {
            return PGzD6265.iAc5tE;
        }

        public final PGzD6265 zDWsfFRp() {
            return PGzD6265.lxTJQA;
        }

        public final PGzD6265 zPJpxWz() {
            return PGzD6265.jac3rpKK;
        }

        public MY3jR() {
        }
    }

    static {
        List listEszJ2B0a = AliKj1I.eszJ2B0a();
        v89owQ = listEszJ2B0a;
        List list = listEszJ2B0a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((PGzD6265) obj).njNibPNp), obj);
        }
        pJRO5 = linkedHashMap;
    }

    public PGzD6265(int i10, String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.njNibPNp = i10;
        this.vo5p9AUA = description;
    }

    public final int cn2fu() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        return (obj instanceof PGzD6265) && ((PGzD6265) obj).njNibPNp == this.njNibPNp;
    }

    public int hashCode() {
        return Integer.hashCode(this.njNibPNp);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: supclA, reason: merged with bridge method [inline-methods] */
    public int compareTo(PGzD6265 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.njNibPNp - other.njNibPNp;
    }

    public String toString() {
        return this.njNibPNp + ' ' + this.vo5p9AUA;
    }
}
