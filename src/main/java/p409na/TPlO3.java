package p409na;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import p269io.ktor.utils.io.LksRT6;
import p739yb.AAnYcst;
import p739yb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@SFMiYa(with = KpPYc30.class)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b=\b\u0007\u0018\u0000 P2\u00060\u0001j\u0002`\u0002:\u0001QBe\b\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b&\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b'\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010,\u0012\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.R!\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010.R\u0019\u00107\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b;\u0010:R\u001b\u0010>\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b=\u0010\u0019R\u001b\u0010A\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u0010\u0019R\u001b\u0010D\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u00104\u001a\u0004\bC\u0010\u0019R\u001d\u0010G\u001a\u0004\u0018\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u00104\u001a\u0004\bF\u0010\u0019R\u001d\u0010J\u001a\u0004\u0018\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u00104\u001a\u0004\bI\u0010\u0019R\u001b\u0010M\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u00104\u001a\u0004\bL\u0010\u0019R\u0011\u0010O\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bN\u0010\u001e¨\u0006R"}, d2 = {"Lna/TPlO3;", "Ljava/io/Serializable;", "Lio/ktor/utils/io/JvmSerializable;", "Lna/BgOcqi;", "protocol", "", "host", "", "specifiedPort", "", "pathSegments", "Lna/ZKBAd;", "parameters", "fragment", PaytmDbTables$ContactLogColumns.USER, "password", "", "trailingQuery", "urlString", "<init>", "(Lna/BgOcqi;Ljava/lang/String;ILjava/util/List;Lna/ZKBAd;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "", "writeReplace", "()Ljava/lang/Object;", "toString", "()Ljava/lang/String;", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", "getHost", "I", "getSpecifiedPort", "Lna/ZKBAd;", "getParameters", "()Lna/ZKBAd;", "getFragment", "getUser", "getPassword", "Z", "getTrailingQuery", "()Z", "Ljava/util/List;", "getPathSegments", "()Ljava/util/List;", "getPathSegments$annotations", "()V", "rawSegments", "getRawSegments", "segments$delegate", "Lkotlin/Lazy;", "getSegments", "segments", "protocolOrNull", "Lna/BgOcqi;", "getProtocolOrNull", "()Lna/BgOcqi;", "getProtocol", "encodedPath$delegate", "getEncodedPath", "encodedPath", "encodedQuery$delegate", "getEncodedQuery", "encodedQuery", "encodedPathAndQuery$delegate", "getEncodedPathAndQuery", "encodedPathAndQuery", "encodedUser$delegate", "getEncodedUser", "encodedUser", "encodedPassword$delegate", "getEncodedPassword", "encodedPassword", "encodedFragment$delegate", "getEncodedFragment", "encodedFragment", "getPort", "port", "Companion", "MY3jR", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TPlO3 implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: encodedFragment$delegate, reason: from kotlin metadata */
    private final Lazy encodedFragment;

    /* JADX INFO: renamed from: encodedPassword$delegate, reason: from kotlin metadata */
    private final Lazy encodedPassword;

    /* JADX INFO: renamed from: encodedPath$delegate, reason: from kotlin metadata */
    private final Lazy encodedPath;

    /* JADX INFO: renamed from: encodedPathAndQuery$delegate, reason: from kotlin metadata */
    private final Lazy encodedPathAndQuery;

    /* JADX INFO: renamed from: encodedQuery$delegate, reason: from kotlin metadata */
    private final Lazy encodedQuery;

    /* JADX INFO: renamed from: encodedUser$delegate, reason: from kotlin metadata */
    private final Lazy encodedUser;
    private final String fragment;
    private final String host;
    private final ZKBAd parameters;
    private final String password;
    private final List<String> pathSegments;
    private final BgOcqi protocol;
    private final BgOcqi protocolOrNull;
    private final List<String> rawSegments;

    /* JADX INFO: renamed from: segments$delegate, reason: from kotlin metadata */
    private final Lazy segments;
    private final int specifiedPort;
    private final boolean trailingQuery;
    private final String urlString;
    private final String user;

    /* JADX INFO: renamed from: na.TPlO3$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst serializer() {
            return KpPYc30.eszJ2B0a;
        }

        public Companion() {
        }
    }

    public TPlO3(BgOcqi bgOcqi, String host, int i10, final List<String> pathSegments, ZKBAd parameters, String fragment, String str, String str2, boolean z10, String urlString) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        this.host = host;
        this.specifiedPort = i10;
        this.parameters = parameters;
        this.fragment = fragment;
        this.user = str;
        this.password = str2;
        this.trailingQuery = z10;
        this.urlString = urlString;
        if (i10 < 0 || i10 >= 65536) {
            throw new IllegalArgumentException(("Port must be between 0 and 65535, or 0 if not set. Provided: " + i10).toString());
        }
        this.pathSegments = pathSegments;
        this.rawSegments = pathSegments;
        this.segments = LazyKt.lazy(new Function0() { // from class: na.ZQB7k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.segments_delegate$lambda$1(pathSegments);
            }
        });
        this.protocolOrNull = bgOcqi;
        this.protocol = bgOcqi == null ? BgOcqi.Companion.eLbhX59K() : bgOcqi;
        this.encodedPath = LazyKt.lazy(new Function0() { // from class: na.AL02fFI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.encodedPath_delegate$lambda$3(pathSegments, this);
            }
        });
        this.encodedQuery = LazyKt.lazy(new Function0() { // from class: na.VX4rr
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.encodedQuery_delegate$lambda$4(this.njNibPNp);
            }
        });
        this.encodedPathAndQuery = LazyKt.lazy(new Function0() { // from class: na.ZnYtB8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.encodedPathAndQuery_delegate$lambda$5(this.njNibPNp);
            }
        });
        this.encodedUser = LazyKt.lazy(new Function0() { // from class: na.DrXCNOo9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.encodedUser_delegate$lambda$6(this.njNibPNp);
            }
        });
        this.encodedPassword = LazyKt.lazy(new Function0() { // from class: na.B7egvu
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.encodedPassword_delegate$lambda$7(this.njNibPNp);
            }
        });
        this.encodedFragment = LazyKt.lazy(new Function0() { // from class: na.Db8eU7XV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TPlO3.encodedFragment_delegate$lambda$8(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedFragment_delegate$lambda$8(TPlO3 tPlO3) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) tPlO3.urlString, '#', 0, false, 6, (Object) null) + 1;
        if (iIndexOf$default == 0) {
            return "";
        }
        String strSubstring = tPlO3.urlString.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPassword_delegate$lambda$7(TPlO3 tPlO3) {
        String str = tPlO3.password;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        String strSubstring = tPlO3.urlString.substring(StringsKt.indexOf$default((CharSequence) tPlO3.urlString, ':', tPlO3.protocol.getName().length() + 3, false, 4, (Object) null) + 1, StringsKt.indexOf$default((CharSequence) tPlO3.urlString, '@', 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPathAndQuery_delegate$lambda$5(TPlO3 tPlO3) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) tPlO3.urlString, '/', tPlO3.protocol.getName().length() + 3, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            return "";
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) tPlO3.urlString, '#', iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            String strSubstring = tPlO3.urlString.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = tPlO3.urlString.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPath_delegate$lambda$3(List list, TPlO3 tPlO3) {
        int iIndexOf$default;
        if (list.isEmpty() || (iIndexOf$default = StringsKt.indexOf$default((CharSequence) tPlO3.urlString, '/', tPlO3.protocol.getName().length() + 3, false, 4, (Object) null)) == -1) {
            return "";
        }
        int iIndexOfAny$default = StringsKt.indexOfAny$default((CharSequence) tPlO3.urlString, new char[]{'?', '#'}, iIndexOf$default, false, 4, (Object) null);
        if (iIndexOfAny$default == -1) {
            String strSubstring = tPlO3.urlString.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = tPlO3.urlString.substring(iIndexOf$default, iIndexOfAny$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedQuery_delegate$lambda$4(TPlO3 tPlO3) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) tPlO3.urlString, '?', 0, false, 6, (Object) null) + 1;
        if (iIndexOf$default == 0) {
            return "";
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) tPlO3.urlString, '#', iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            String strSubstring = tPlO3.urlString.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = tPlO3.urlString.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedUser_delegate$lambda$6(TPlO3 tPlO3) {
        String str = tPlO3.user;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        int length = tPlO3.protocol.getName().length() + 3;
        String strSubstring = tPlO3.urlString.substring(length, StringsKt.indexOfAny$default((CharSequence) tPlO3.urlString, new char[]{':', '@'}, length, false, 4, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List segments_delegate$lambda$1(List list) {
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        return list.subList((((CharSequence) CollectionsKt.first(list)).length() != 0 || list.size() <= 1) ? 0 : 1, ((CharSequence) CollectionsKt.last(list)).length() == 0 ? CollectionsKt.getLastIndex(list) : 1 + CollectionsKt.getLastIndex(list));
    }

    private final Object writeReplace() {
        return LksRT6.eszJ2B0a(IJQvNt.INSTANCE, this);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || TPlO3.class != other.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.urlString, ((TPlO3) other).urlString);
    }

    public final String getEncodedFragment() {
        return (String) this.encodedFragment.getValue();
    }

    public final String getEncodedPassword() {
        return (String) this.encodedPassword.getValue();
    }

    public final String getEncodedPath() {
        return (String) this.encodedPath.getValue();
    }

    public final String getEncodedPathAndQuery() {
        return (String) this.encodedPathAndQuery.getValue();
    }

    public final String getEncodedQuery() {
        return (String) this.encodedQuery.getValue();
    }

    public final String getEncodedUser() {
        return (String) this.encodedUser.getValue();
    }

    public final String getFragment() {
        return this.fragment;
    }

    public final String getHost() {
        return this.host;
    }

    public final ZKBAd getParameters() {
        return this.parameters;
    }

    public final String getPassword() {
        return this.password;
    }

    public final List<String> getPathSegments() {
        return this.pathSegments;
    }

    public final int getPort() {
        Integer numValueOf = Integer.valueOf(this.specifiedPort);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.protocol.getDefaultPort();
    }

    public final BgOcqi getProtocol() {
        return this.protocol;
    }

    public final BgOcqi getProtocolOrNull() {
        return this.protocolOrNull;
    }

    public final List<String> getRawSegments() {
        return this.rawSegments;
    }

    public final List<String> getSegments() {
        return (List) this.segments.getValue();
    }

    public final int getSpecifiedPort() {
        return this.specifiedPort;
    }

    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    public final String getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.urlString.hashCode();
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getUrlString() {
        return this.urlString;
    }

    @Deprecated(message = "\n        `pathSegments` is deprecated.\n\n        This property will contain an empty path segment at the beginning for URLs with a hostname,\n        and an empty path segment at the end for the URLs with a trailing slash. If you need to keep this behaviour please\n        use [rawSegments]. If you only need to access the meaningful parts of the path, consider using [segments] instead.\n             \n        Please decide if you need [rawSegments] or [segments] explicitly.\n        ", replaceWith = @ReplaceWith(expression = "rawSegments", imports = {}))
    public static /* synthetic */ void getPathSegments$annotations() {
    }
}
