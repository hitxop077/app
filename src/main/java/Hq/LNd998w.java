package Hq;

import com.paytm.network.utils.CommonRequestUtils;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.CacheControl;
import okhttp3.Headers;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LNd998w {
    public static final int aXYSYCVY(long j10) {
        return j10 > 2147483647L ? IntCompanionObject.MAX_VALUE : (int) j10;
    }

    public static final CacheControl.Builder dUI84(CacheControl.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setNoStore$okhttp(true);
        return builder;
    }

    public static final CacheControl eLbhX59K(CacheControl.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        CacheControl.Builder builderOnlyIfCached = new CacheControl.Builder().onlyIfCached();
        Duration.Companion companion2 = Duration.INSTANCE;
        return builderOnlyIfCached.m2140maxStaleLRDsOJo(DurationKt.toDuration(IntCompanionObject.MAX_VALUE, DurationUnit.SECONDS)).build();
    }

    public static final CacheControl eszJ2B0a(CacheControl.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return new CacheControl(builder.getNoCache(), builder.getNoStore(), builder.getMaxAgeSeconds(), -1, false, false, false, builder.getMaxStaleSeconds(), builder.getMinFreshSeconds(), builder.getOnlyIfCached(), builder.getNoTransform(), builder.getImmutable(), null);
    }

    public static final CacheControl.Builder ivfTYNl(CacheControl.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setImmutable$okhttp(true);
        return builder;
    }

    public static final CacheControl.Builder oZ7qYn(CacheControl.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setNoTransform$okhttp(true);
        return builder;
    }

    public static final CacheControl.Builder osx7Pl0E(CacheControl.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setNoCache$okhttp(true);
        return builder;
    }

    public static final int q1ORKN(String str, String str2, int i10) {
        int length = str.length();
        while (i10 < length) {
            if (StringsKt.contains$default((CharSequence) str2, str.charAt(i10), false, 2, (Object) null)) {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static final String qLLw0g(CacheControl cacheControl) {
        Intrinsics.checkNotNullParameter(cacheControl, "<this>");
        String headerValue = cacheControl.getHeaderValue();
        if (headerValue != null) {
            return headerValue;
        }
        StringBuilder sb2 = new StringBuilder();
        if (cacheControl.noCache()) {
            sb2.append("no-cache, ");
        }
        if (cacheControl.noStore()) {
            sb2.append("no-store, ");
        }
        if (cacheControl.maxAgeSeconds() != -1) {
            sb2.append("max-age=");
            sb2.append(cacheControl.maxAgeSeconds());
            sb2.append(", ");
        }
        if (cacheControl.sMaxAgeSeconds() != -1) {
            sb2.append("s-maxage=");
            sb2.append(cacheControl.sMaxAgeSeconds());
            sb2.append(", ");
        }
        if (cacheControl.getIsPrivate()) {
            sb2.append("private, ");
        }
        if (cacheControl.getIsPublic()) {
            sb2.append("public, ");
        }
        if (cacheControl.mustRevalidate()) {
            sb2.append("must-revalidate, ");
        }
        if (cacheControl.maxStaleSeconds() != -1) {
            sb2.append("max-stale=");
            sb2.append(cacheControl.maxStaleSeconds());
            sb2.append(", ");
        }
        if (cacheControl.minFreshSeconds() != -1) {
            sb2.append("min-fresh=");
            sb2.append(cacheControl.minFreshSeconds());
            sb2.append(", ");
        }
        if (cacheControl.onlyIfCached()) {
            sb2.append("only-if-cached, ");
        }
        if (cacheControl.noTransform()) {
            sb2.append("no-transform, ");
        }
        if (cacheControl.immutable()) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        Intrinsics.checkNotNullExpressionValue(sb2.delete(sb2.length() - 2, sb2.length()), "delete(...)");
        String string = sb2.toString();
        cacheControl.setHeaderValue$okhttp(string);
        return string;
    }

    public static final CacheControl.Builder rjljd6i(CacheControl.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setOnlyIfCached$okhttp(true);
        return builder;
    }

    public static final CacheControl zDWsfFRp(CacheControl.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return new CacheControl.Builder().noCache().build();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:39:0x0104  */
    /* JADX WARN: Code duplicated, block: B:41:0x010e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0126  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0135  */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0144  */
    /* JADX WARN: Code duplicated, block: B:53:0x014a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0153  */
    /* JADX WARN: Code duplicated, block: B:56:0x015b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0164  */
    /* JADX WARN: Code duplicated, block: B:59:0x016a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174  */
    /* JADX WARN: Code duplicated, block: B:62:0x017c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0185  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0195  */
    public static final CacheControl zPJpxWz(CacheControl.Companion companion, Headers headers) {
        int iQ1ORKN;
        int iQ1ORKN2;
        boolean z10;
        String string;
        int i10;
        String str;
        String string2;
        Headers headers2 = headers;
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(headers2, "headers");
        int size = headers2.size();
        boolean z11 = true;
        boolean z12 = true;
        int i11 = 0;
        String str2 = null;
        boolean z13 = false;
        boolean z14 = false;
        int iJdF33N = -1;
        int iJdF33N2 = -1;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        int iJdF33N3 = -1;
        int iJdF33N4 = -1;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        while (i11 < size) {
            String strName = headers2.name(i11);
            String strValue = headers2.value(i11);
            if (StringsKt.equals(strName, CommonRequestUtils.CACHE_CONTROL_HEADER, z11)) {
                if (str2 == null) {
                    str2 = strValue;
                }
                iQ1ORKN = 0;
                while (iQ1ORKN < strValue.length()) {
                    iQ1ORKN2 = q1ORKN(strValue, "=,;", iQ1ORKN);
                    String strSubstring = strValue.substring(iQ1ORKN, iQ1ORKN2);
                    z10 = z11;
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    string = StringsKt.trim((CharSequence) strSubstring).toString();
                    if (iQ1ORKN2 != strValue.length()) {
                        i10 = size;
                        if (strValue.charAt(iQ1ORKN2) == ',' && strValue.charAt(iQ1ORKN2) != ';') {
                            int iN84TFkA9 = GU39Hcg.n84TFkA9(strValue, iQ1ORKN2 + 1);
                            if (iN84TFkA9 >= strValue.length() || strValue.charAt(iN84TFkA9) != '\"') {
                                str = strValue;
                                iQ1ORKN = q1ORKN(str, ",;", iN84TFkA9);
                                String strSubstring2 = str.substring(iN84TFkA9, iQ1ORKN);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                string2 = StringsKt.trim((CharSequence) strSubstring2).toString();
                            } else {
                                int i12 = iN84TFkA9 + 1;
                                String str3 = strValue;
                                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, Typography.quote, i12, false, 4, (Object) null);
                                str = str3;
                                String strSubstring3 = str.substring(i12, iIndexOf$default);
                                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                iQ1ORKN = iIndexOf$default + 1;
                                string2 = strSubstring3;
                            }
                        }
                        if (StringsKt.equals("no-cache", string, z10)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (StringsKt.equals("no-store", string, z10)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if (StringsKt.equals("max-age", string, z10)) {
                                iJdF33N = GU39Hcg.jdF33N(string2, -1);
                            } else if (StringsKt.equals("s-maxage", string, z10)) {
                                iJdF33N2 = GU39Hcg.jdF33N(string2, -1);
                            } else if (StringsKt.equals("private", string, z10)) {
                                z11 = z10;
                                z15 = z11;
                            } else if (StringsKt.equals("public", string, z10)) {
                                z11 = z10;
                                z16 = z11;
                            } else if (StringsKt.equals("must-revalidate", string, z10)) {
                                z11 = z10;
                                z17 = z11;
                            } else if (StringsKt.equals("max-stale", string, z10)) {
                                iJdF33N3 = GU39Hcg.jdF33N(string2, IntCompanionObject.MAX_VALUE);
                            } else if (StringsKt.equals("min-fresh", string, z10)) {
                                iJdF33N4 = GU39Hcg.jdF33N(string2, -1);
                            } else if (StringsKt.equals("only-if-cached", string, z10)) {
                                z11 = z10;
                                z18 = z11;
                            } else if (StringsKt.equals("no-transform", string, z10)) {
                                z11 = z10;
                                z19 = z11;
                            } else if (StringsKt.equals("immutable", string, z10)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        strValue = str;
                        size = i10;
                    } else {
                        i10 = size;
                    }
                    str = strValue;
                    iQ1ORKN = iQ1ORKN2 + 1;
                    string2 = null;
                    if (StringsKt.equals("no-cache", string, z10)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (StringsKt.equals("no-store", string, z10)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if (StringsKt.equals("max-age", string, z10)) {
                            iJdF33N = GU39Hcg.jdF33N(string2, -1);
                        } else if (StringsKt.equals("s-maxage", string, z10)) {
                            iJdF33N2 = GU39Hcg.jdF33N(string2, -1);
                        } else if (StringsKt.equals("private", string, z10)) {
                            z11 = z10;
                            z15 = z11;
                        } else if (StringsKt.equals("public", string, z10)) {
                            z11 = z10;
                            z16 = z11;
                        } else if (StringsKt.equals("must-revalidate", string, z10)) {
                            z11 = z10;
                            z17 = z11;
                        } else if (StringsKt.equals("max-stale", string, z10)) {
                            iJdF33N3 = GU39Hcg.jdF33N(string2, IntCompanionObject.MAX_VALUE);
                        } else if (StringsKt.equals("min-fresh", string, z10)) {
                            iJdF33N4 = GU39Hcg.jdF33N(string2, -1);
                        } else if (StringsKt.equals("only-if-cached", string, z10)) {
                            z11 = z10;
                            z18 = z11;
                        } else if (StringsKt.equals("no-transform", string, z10)) {
                            z11 = z10;
                            z19 = z11;
                        } else if (StringsKt.equals("immutable", string, z10)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    strValue = str;
                    size = i10;
                }
                i11++;
                headers2 = headers;
                z11 = z11;
                size = size;
            } else {
                if (StringsKt.equals(strName, "Pragma", z11)) {
                }
                i11++;
                headers2 = headers;
                z11 = z11;
                size = size;
            }
            z12 = false;
            iQ1ORKN = 0;
            while (iQ1ORKN < strValue.length()) {
                iQ1ORKN2 = q1ORKN(strValue, "=,;", iQ1ORKN);
                String strSubstring4 = strValue.substring(iQ1ORKN, iQ1ORKN2);
                z10 = z11;
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                string = StringsKt.trim((CharSequence) strSubstring4).toString();
                if (iQ1ORKN2 != strValue.length()) {
                    i10 = size;
                    if (strValue.charAt(iQ1ORKN2) == ',') {
                    }
                    if (StringsKt.equals("no-cache", string, z10)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (StringsKt.equals("no-store", string, z10)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if (StringsKt.equals("max-age", string, z10)) {
                            iJdF33N = GU39Hcg.jdF33N(string2, -1);
                        } else if (StringsKt.equals("s-maxage", string, z10)) {
                            iJdF33N2 = GU39Hcg.jdF33N(string2, -1);
                        } else if (StringsKt.equals("private", string, z10)) {
                            z11 = z10;
                            z15 = z11;
                        } else if (StringsKt.equals("public", string, z10)) {
                            z11 = z10;
                            z16 = z11;
                        } else if (StringsKt.equals("must-revalidate", string, z10)) {
                            z11 = z10;
                            z17 = z11;
                        } else if (StringsKt.equals("max-stale", string, z10)) {
                            iJdF33N3 = GU39Hcg.jdF33N(string2, IntCompanionObject.MAX_VALUE);
                        } else if (StringsKt.equals("min-fresh", string, z10)) {
                            iJdF33N4 = GU39Hcg.jdF33N(string2, -1);
                        } else if (StringsKt.equals("only-if-cached", string, z10)) {
                            z11 = z10;
                            z18 = z11;
                        } else if (StringsKt.equals("no-transform", string, z10)) {
                            z11 = z10;
                            z19 = z11;
                        } else if (StringsKt.equals("immutable", string, z10)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    strValue = str;
                    size = i10;
                } else {
                    i10 = size;
                }
                str = strValue;
                iQ1ORKN = iQ1ORKN2 + 1;
                string2 = null;
                if (StringsKt.equals("no-cache", string, z10)) {
                    z11 = z10;
                    z13 = z11;
                } else if (StringsKt.equals("no-store", string, z10)) {
                    z11 = z10;
                    z14 = z11;
                } else {
                    if (StringsKt.equals("max-age", string, z10)) {
                        iJdF33N = GU39Hcg.jdF33N(string2, -1);
                    } else if (StringsKt.equals("s-maxage", string, z10)) {
                        iJdF33N2 = GU39Hcg.jdF33N(string2, -1);
                    } else if (StringsKt.equals("private", string, z10)) {
                        z11 = z10;
                        z15 = z11;
                    } else if (StringsKt.equals("public", string, z10)) {
                        z11 = z10;
                        z16 = z11;
                    } else if (StringsKt.equals("must-revalidate", string, z10)) {
                        z11 = z10;
                        z17 = z11;
                    } else if (StringsKt.equals("max-stale", string, z10)) {
                        iJdF33N3 = GU39Hcg.jdF33N(string2, IntCompanionObject.MAX_VALUE);
                    } else if (StringsKt.equals("min-fresh", string, z10)) {
                        iJdF33N4 = GU39Hcg.jdF33N(string2, -1);
                    } else if (StringsKt.equals("only-if-cached", string, z10)) {
                        z11 = z10;
                        z18 = z11;
                    } else if (StringsKt.equals("no-transform", string, z10)) {
                        z11 = z10;
                        z19 = z11;
                    } else if (StringsKt.equals("immutable", string, z10)) {
                        z11 = z10;
                        z20 = z11;
                    }
                    z11 = z10;
                }
                strValue = str;
                size = i10;
            }
            i11++;
            headers2 = headers;
            z11 = z11;
            size = size;
        }
        return new CacheControl(z13, z14, iJdF33N, iJdF33N2, z15, z16, z17, iJdF33N3, iJdF33N4, z18, z19, z20, !z12 ? null : str2);
    }
}
