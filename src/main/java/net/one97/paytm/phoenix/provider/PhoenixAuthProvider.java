package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Intent;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0010J@\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052*\u0010\u0006\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007j\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\tH&J>\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052*\u0010\u0006\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007j\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\tH&J>\u0010\f\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052*\u0010\u0006\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007j\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\tH&J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J>\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052*\u0010\u0006\u001a&\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007j\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\tH&¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAuthProvider;", "", "login", "Landroid/content/Intent;", "activity", "Landroid/app/Activity;", p497q7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", p497q7.SFMiYa.OAUTH_LOGOUT, "", "sessionExpired", "provideAuthToken", "Lnet/one97/paytm/phoenix/provider/PhoenixAuthProvider$AuthData;", "logoutAllDevices", "AuthData", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixAuthProvider {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAuthProvider$AuthData;", "", SDKConstants.POSTPAID_AUTH_TOKEN, "", "authorizationValue", "walletToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthToken", "()Ljava/lang/String;", "getAuthorizationValue", "getWalletToken", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AuthData {
        public static final int $stable = 0;
        private final String authToken;
        private final String authorizationValue;
        private final String walletToken;

        public AuthData(String str, String str2, String str3) {
            this.authToken = str;
            this.authorizationValue = str2;
            this.walletToken = str3;
        }

        public static /* synthetic */ AuthData copy$default(AuthData authData, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = authData.authToken;
            }
            if ((i10 & 2) != 0) {
                str2 = authData.authorizationValue;
            }
            if ((i10 & 4) != 0) {
                str3 = authData.walletToken;
            }
            return authData.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAuthToken() {
            return this.authToken;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAuthorizationValue() {
            return this.authorizationValue;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getWalletToken() {
            return this.walletToken;
        }

        public final AuthData copy(String authToken, String authorizationValue, String walletToken) {
            return new AuthData(authToken, authorizationValue, walletToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AuthData)) {
                return false;
            }
            AuthData authData = (AuthData) other;
            return Intrinsics.areEqual(this.authToken, authData.authToken) && Intrinsics.areEqual(this.authorizationValue, authData.authorizationValue) && Intrinsics.areEqual(this.walletToken, authData.walletToken);
        }

        public final String getAuthToken() {
            return this.authToken;
        }

        public final String getAuthorizationValue() {
            return this.authorizationValue;
        }

        public final String getWalletToken() {
            return this.walletToken;
        }

        public int hashCode() {
            String str = this.authToken;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.authorizationValue;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.walletToken;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "AuthData(authToken=" + this.authToken + ", authorizationValue=" + this.authorizationValue + ", walletToken=" + this.walletToken + ")";
        }
    }

    Intent login(Activity activity, HashMap<String, Object> extraData);

    boolean logout(Activity activity, HashMap<String, Object> extraData);

    boolean logoutAllDevices(Activity activity, HashMap<String, Object> extraData);

    AuthData provideAuthToken(Activity activity);

    boolean sessionExpired(Activity activity, HashMap<String, Object> extraData);
}
