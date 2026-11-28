package besgcl9a;

import com.facebook.AccessToken;
import java.io.ObjectStreamException;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements Serializable {
    public static final C0763MY3jR Companion = new C0763MY3jR(null);
    private static final long serialVersionUID = 1;
    private final String accessTokenString;
    private final String applicationId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Serializable {
        public static final C0762MY3jR Companion = new C0762MY3jR(null);
        private static final long serialVersionUID = -2488473066578201069L;
        private final String accessTokenString;
        private final String appId;

        /* JADX INFO: renamed from: besgcl9a.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0762MY3jR {
            public /* synthetic */ C0762MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0762MY3jR() {
            }
        }

        public AAnYcst(String str, String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.accessTokenString = str;
            this.appId = appId;
        }

        private final Object readResolve() throws ObjectStreamException {
            return new MY3jR(this.accessTokenString, this.appId);
        }
    }

    /* JADX INFO: renamed from: besgcl9a.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0763MY3jR {
        public /* synthetic */ C0763MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0763MY3jR() {
        }
    }

    public MY3jR(String str, String applicationId) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        this.applicationId = applicationId;
        this.accessTokenString = dwu4u.RkdvoZ.bzHsCEa(str) ? null : str;
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new AAnYcst(this.accessTokenString, this.applicationId);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
        MY3jR mY3jR = (MY3jR) obj;
        return dwu4u.RkdvoZ.ivfTYNl(mY3jR.accessTokenString, this.accessTokenString) && dwu4u.RkdvoZ.ivfTYNl(mY3jR.applicationId, this.applicationId);
    }

    public final String getAccessTokenString() {
        return this.accessTokenString;
    }

    public final String getApplicationId() {
        return this.applicationId;
    }

    public int hashCode() {
        String str = this.accessTokenString;
        return (str == null ? 0 : str.hashCode()) ^ this.applicationId.hashCode();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MY3jR(AccessToken accessToken) {
        this(accessToken.getToken(), ui8rywy.O5Z56VT6.uTIfLNK0());
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
    }
}
