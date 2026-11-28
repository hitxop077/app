package Mq;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class XbU7b {
    public static final p090cr.GU39Hcg aXYSYCVY;
    public static final p090cr.GU39Hcg eszJ2B0a;

    static {
        cr.GU39Hcg.MY3jR mY3jR = p090cr.GU39Hcg.Companion;
        eszJ2B0a = mY3jR.zDWsfFRp("\"\\");
        aXYSYCVY = mY3jR.zDWsfFRp("\t ,=");
    }

    public static final boolean aXYSYCVY(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        if (Intrinsics.areEqual(response.request().method(), "HEAD")) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && Hq.Lx1jI.q1ORKN(response) == -1 && !StringsKt.equals("chunked", Response.header$default(response, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    public static final boolean dUI84(p090cr.N1vNRFSd n1vNRFSd) throws EOFException {
        boolean z10 = false;
        while (!n1vNRFSd.d3penA()) {
            byte bUYRSwDm = n1vNRFSd.uYRSwDm(0L);
            if (bUYRSwDm != 44) {
                if (bUYRSwDm != 32 && bUYRSwDm != 9) {
                    break;
                }
                n1vNRFSd.readByte();
            } else {
                n1vNRFSd.readByte();
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd A[EDGE_INSN: B:59:0x00bd->B:48:0x00bd BREAK  A[LOOP:2: B:22:0x0074->B:47:0x00bb], SYNTHETIC] */
    public static final void eLbhX59K(p090cr.N1vNRFSd n1vNRFSd, List list) throws EOFException {
        String strIvfTYNl;
        while (true) {
            String strIvfTYNl2 = null;
            while (true) {
                if (strIvfTYNl2 == null) {
                    dUI84(n1vNRFSd);
                    strIvfTYNl2 = ivfTYNl(n1vNRFSd);
                    if (strIvfTYNl2 == null) {
                        return;
                    }
                }
                boolean zDUI84 = dUI84(n1vNRFSd);
                String strIvfTYNl3 = ivfTYNl(n1vNRFSd);
                if (strIvfTYNl3 == null) {
                    if (n1vNRFSd.d3penA()) {
                        list.add(new Challenge(strIvfTYNl2, (Map<String, String>) MapsKt.emptyMap()));
                        return;
                    }
                    return;
                }
                int iNyeBEo = Hq.GU39Hcg.nyeBEo(n1vNRFSd, Base64.padSymbol);
                boolean zDUI85 = dUI84(n1vNRFSd);
                if (zDUI84 || !(zDUI85 || n1vNRFSd.d3penA())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iNyeBEo2 = iNyeBEo + Hq.GU39Hcg.nyeBEo(n1vNRFSd, Base64.padSymbol);
                    while (true) {
                        if (strIvfTYNl3 != null) {
                            if (iNyeBEo2 != 0) {
                                break;
                                break;
                            }
                            if (iNyeBEo2 <= 1) {
                                return;
                            }
                            if (oZ7qYn(n1vNRFSd, (byte) 34)) {
                                strIvfTYNl = zDWsfFRp(n1vNRFSd);
                            } else {
                                strIvfTYNl = ivfTYNl(n1vNRFSd);
                            }
                            if (strIvfTYNl != null) {
                                return;
                            }
                            if (dUI84(n1vNRFSd)) {
                            }
                            strIvfTYNl3 = null;
                        } else {
                            strIvfTYNl3 = ivfTYNl(n1vNRFSd);
                            if (!dUI84(n1vNRFSd)) {
                                iNyeBEo2 = Hq.GU39Hcg.nyeBEo(n1vNRFSd, Base64.padSymbol);
                                if (iNyeBEo2 != 0) {
                                    break;
                                }
                                if (iNyeBEo2 <= 1 || dUI84(n1vNRFSd)) {
                                    return;
                                }
                                if (oZ7qYn(n1vNRFSd, (byte) 34)) {
                                    strIvfTYNl = zDWsfFRp(n1vNRFSd);
                                } else {
                                    strIvfTYNl = ivfTYNl(n1vNRFSd);
                                }
                                if (strIvfTYNl != null || ((String) linkedHashMap.put(strIvfTYNl3, strIvfTYNl)) != null) {
                                    return;
                                }
                                if (dUI84(n1vNRFSd) && !n1vNRFSd.d3penA()) {
                                    return;
                                } else {
                                    strIvfTYNl3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new Challenge(strIvfTYNl2, linkedHashMap));
                    strIvfTYNl2 = strIvfTYNl3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strIvfTYNl3 + StringsKt.repeat(SFMiYa.EQUAL_TO, iNyeBEo));
                    Intrinsics.checkNotNullExpressionValue(mapSingletonMap, "singletonMap(...)");
                    list.add(new Challenge(strIvfTYNl2, (Map<String, String>) mapSingletonMap));
                }
            }
        }
    }

    public static final List eszJ2B0a(Headers headers, String headerName) {
        Intrinsics.checkNotNullParameter(headers, "<this>");
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (StringsKt.equals(headerName, headers.name(i10), true)) {
                try {
                    eLbhX59K(new p090cr.N1vNRFSd().p5ixf7A(headers.value(i10)), arrayList);
                } catch (EOFException e10) {
                    okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().q1ORKN("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final String ivfTYNl(p090cr.N1vNRFSd n1vNRFSd) {
        long jMbqfW = n1vNRFSd.mbqfW(aXYSYCVY);
        if (jMbqfW == -1) {
            jMbqfW = n1vNRFSd.size();
        }
        if (jMbqfW != 0) {
            return n1vNRFSd.sgCXktTD(jMbqfW);
        }
        return null;
    }

    public static final boolean oZ7qYn(p090cr.N1vNRFSd n1vNRFSd, byte b10) {
        return !n1vNRFSd.d3penA() && n1vNRFSd.uYRSwDm(0L) == b10;
    }

    public static final void osx7Pl0E(CookieJar cookieJar, HttpUrl url, Headers headers) {
        Intrinsics.checkNotNullParameter(cookieJar, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (cookieJar == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.INSTANCE.parseAll(url, headers);
        if (all.isEmpty()) {
            return;
        }
        cookieJar.saveFromResponse(url, all);
    }

    public static final String zDWsfFRp(p090cr.N1vNRFSd n1vNRFSd) throws EOFException {
        if (n1vNRFSd.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        p090cr.N1vNRFSd n1vNRFSd2 = new p090cr.N1vNRFSd();
        while (true) {
            long jMbqfW = n1vNRFSd.mbqfW(eszJ2B0a);
            if (jMbqfW == -1) {
                return null;
            }
            if (n1vNRFSd.uYRSwDm(jMbqfW) == 34) {
                n1vNRFSd2.write(n1vNRFSd, jMbqfW);
                n1vNRFSd.readByte();
                return n1vNRFSd2.jdF33N();
            }
            if (n1vNRFSd.size() == jMbqfW + 1) {
                return null;
            }
            n1vNRFSd2.write(n1vNRFSd, jMbqfW);
            n1vNRFSd.readByte();
            n1vNRFSd2.write(n1vNRFSd, 1L);
        }
    }
}
