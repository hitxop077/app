package com.facebook;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import dwu4u.IMpOqqn;
import dwu4u.RkdvoZ;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import ui8rywy.AliKj1I;
import ui8rywy.HicDZW;
import ui8rywy.ItX6BnZf;
import ui8rywy.O5Z56VT6;
import ui8rywy.W7Cnq5;
import ui8rywy.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b#\u0018\u0000 W2\u00020\u0001:\u0002XYB\u008b\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\u0017J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010)J\u001f\u00100\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020'H\u0016¢\u0006\u0004\b0\u00101R\u0017\u00106\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002078\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002078\u0006¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010;R\u0017\u0010C\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\u0017R\u0017\u0010H\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010K\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bI\u00103\u001a\u0004\bJ\u00105R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010A\u001a\u0004\bM\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010A\u001a\u0004\bO\u0010\u0017R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bP\u00103\u001a\u0004\bQ\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bR\u0010A\u001a\u0004\bS\u0010\u0017R\u0011\u0010V\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006Z"}, d2 = {"Lcom/facebook/AccessToken;", "Landroid/os/Parcelable;", "", "accessToken", "applicationId", "userId", "", "permissions", "declinedPermissions", "expiredPermissions", "Lui8rywy/W7Cnq5;", "accessTokenSource", "Ljava/util/Date;", "expirationTime", "lastRefreshTime", "dataAccessExpirationTime", "graphDomain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lui8rywy/W7Cnq5;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "mTWLV", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "", "eszJ2B0a", "(Ljava/lang/StringBuilder;)V", "tokenSource", "aXYSYCVY", "(Lui8rywy/W7Cnq5;Ljava/lang/String;)Lui8rywy/W7Cnq5;", "toString", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lorg/json/JSONObject;", "yxejkub", "()Lorg/json/JSONObject;", "describeContents", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "njNibPNp", "Ljava/util/Date;", "dUI84", "()Ljava/util/Date;", "expires", "", "vo5p9AUA", "Ljava/util/Set;", "zPJpxWz", "()Ljava/util/Set;", "gmzPK", "ivfTYNl", "zYD7SXW6", "osx7Pl0E", "xINpNt2d", "Ljava/lang/String;", "q1ORKN", "token", "fdmP9GD", "Lui8rywy/W7Cnq5;", "qLLw0g", "()Lui8rywy/W7Cnq5;", "source", "vskcqLTQ", "rjljd6i", "lastRefresh", "pz7TsV", "eLbhX59K", "dNE3s", "uTIfLNK0", "i2VlO", "zDWsfFRp", "zigsCJW", "oZ7qYn", "uYRSwDm", "()Z", "isExpired", "ca3iT", "MY3jR", "RFQ3AA8", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AccessToken implements Parcelable {
    public static final Parcelable.Creator<AccessToken> CREATOR;
    public static final Date bBHqyf;
    public static final Date cOkM2;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final W7Cnq5 sRtu3PUY;
    public static final Date xnFvJEz;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final String userId;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final W7Cnq5 source;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Set declinedPermissions;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Date dataAccessExpirationTime;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Date expires;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final String applicationId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Set permissions;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Date lastRefresh;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String token;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Set expiredPermissions;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final String graphDomain;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public AccessToken[] newArray(int i10) {
            return new AccessToken[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public AccessToken createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new AccessToken(source);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.valuesCustom().length];
            iArr[W7Cnq5.FACEBOOK_APPLICATION_WEB.ordinal()] = 1;
            iArr[W7Cnq5.CHROME_CUSTOM_TAB.ordinal()] = 2;
            iArr[W7Cnq5.WEB_VIEW.ordinal()] = 3;
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void aXYSYCVY(AccessToken accessToken);

        void eszJ2B0a(HicDZW hicDZW);
    }

    /* JADX INFO: renamed from: com.facebook.AccessToken$RFQ3AA8, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccessToken aXYSYCVY(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            if (jsonObject.getInt("version") > 1) {
                throw new HicDZW("Unknown AccessToken serialization format.");
            }
            String token = jsonObject.getString("token");
            Date date = new Date(jsonObject.getLong("expires_at"));
            JSONArray permissionsArray = jsonObject.getJSONArray("permissions");
            JSONArray declinedPermissionsArray = jsonObject.getJSONArray("declined_permissions");
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("expired_permissions");
            Date date2 = new Date(jsonObject.getLong("last_refresh"));
            String string = jsonObject.getString("source");
            Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(SOURCE_KEY)");
            W7Cnq5 w7Cnq5ValueOf = W7Cnq5.valueOf(string);
            String applicationId = jsonObject.getString("application_id");
            String userId = jsonObject.getString("user_id");
            Date date3 = new Date(jsonObject.optLong("data_access_expiration_time", 0L));
            String strOptString = jsonObject.optString("graph_domain", null);
            Intrinsics.checkNotNullExpressionValue(token, "token");
            Intrinsics.checkNotNullExpressionValue(applicationId, "applicationId");
            Intrinsics.checkNotNullExpressionValue(userId, "userId");
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            Intrinsics.checkNotNullExpressionValue(permissionsArray, "permissionsArray");
            List listJNLC3lHE = RkdvoZ.jNLC3lHE(permissionsArray);
            Intrinsics.checkNotNullExpressionValue(declinedPermissionsArray, "declinedPermissionsArray");
            return new AccessToken(token, applicationId, userId, listJNLC3lHE, RkdvoZ.jNLC3lHE(declinedPermissionsArray), jSONArrayOptJSONArray == null ? new ArrayList() : RkdvoZ.jNLC3lHE(jSONArrayOptJSONArray), w7Cnq5ValueOf, date, date2, date3, strOptString);
        }

        public final boolean dUI84() {
            AccessToken accessTokenRjljd6i = XbU7b.osx7Pl0E.ivfTYNl().rjljd6i();
            return (accessTokenRjljd6i == null || accessTokenRjljd6i.uYRSwDm()) ? false : true;
        }

        public final AccessToken eLbhX59K(Bundle bundle) throws JSONException {
            String string;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            List listOsx7Pl0E = osx7Pl0E(bundle, "com.facebook.TokenCachingStrategy.Permissions");
            List listOsx7Pl0E2 = osx7Pl0E(bundle, "com.facebook.TokenCachingStrategy.DeclinedPermissions");
            List listOsx7Pl0E3 = osx7Pl0E(bundle, "com.facebook.TokenCachingStrategy.ExpiredPermissions");
            AliKj1I.MY3jR mY3jR = AliKj1I.eLbhX59K;
            String strEszJ2B0a = mY3jR.eszJ2B0a(bundle);
            if (RkdvoZ.bzHsCEa(strEszJ2B0a)) {
                strEszJ2B0a = O5Z56VT6.uTIfLNK0();
            }
            String str = strEszJ2B0a;
            String strOsx7Pl0E = mY3jR.osx7Pl0E(bundle);
            if (strOsx7Pl0E == null) {
                return null;
            }
            JSONObject jSONObjectOsx7Pl0E = RkdvoZ.osx7Pl0E(strOsx7Pl0E);
            if (jSONObjectOsx7Pl0E == null) {
                string = null;
            } else {
                try {
                    string = jSONObjectOsx7Pl0E.getString("id");
                } catch (JSONException unused) {
                    return null;
                }
            }
            if (str == null || string == null) {
                return null;
            }
            return new AccessToken(strOsx7Pl0E, str, string, listOsx7Pl0E, listOsx7Pl0E2, listOsx7Pl0E3, mY3jR.ivfTYNl(bundle), mY3jR.eLbhX59K(bundle), mY3jR.zDWsfFRp(bundle), null, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
        }

        public final AccessToken eszJ2B0a(AccessToken current) {
            Intrinsics.checkNotNullParameter(current, "current");
            return new AccessToken(current.getToken(), current.getApplicationId(), current.getUserId(), current.getPermissions(), current.getDeclinedPermissions(), current.getExpiredPermissions(), current.getSource(), new Date(), new Date(), current.getDataAccessExpirationTime(), null, RedirectTrail.MAX_SERIALIZED_LEN, null);
        }

        public final AccessToken ivfTYNl() {
            return XbU7b.osx7Pl0E.ivfTYNl().rjljd6i();
        }

        public final void oZ7qYn(AccessToken accessToken) {
            XbU7b.osx7Pl0E.ivfTYNl().jAM6dcNA(accessToken);
        }

        public final List osx7Pl0E(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
            if (stringArrayList == null) {
                return CollectionsKt.emptyList();
            }
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(stringArrayList));
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "{\n            Collections.unmodifiableList(ArrayList(originalPermissions))\n          }");
            return listUnmodifiableList;
        }

        public final void zDWsfFRp() {
            AccessToken accessTokenRjljd6i = XbU7b.osx7Pl0E.ivfTYNl().rjljd6i();
            if (accessTokenRjljd6i != null) {
                oZ7qYn(eszJ2B0a(accessTokenRjljd6i));
            }
        }

        public Companion() {
        }
    }

    static {
        Date date = new Date(LongCompanionObject.MAX_VALUE);
        bBHqyf = date;
        xnFvJEz = date;
        cOkM2 = new Date();
        sRtu3PUY = W7Cnq5.FACEBOOK_APPLICATION_WEB;
        CREATOR = new AAnYcst();
    }

    public /* synthetic */ AccessToken(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, W7Cnq5 w7Cnq5, Date date, Date date2, Date date3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, collection, collection2, collection3, w7Cnq5, date, date2, date3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? SFMiYa.FACEBOOK : str4);
    }

    public final W7Cnq5 aXYSYCVY(W7Cnq5 tokenSource, String graphDomain) {
        if (graphDomain == null || !graphDomain.equals("instagram")) {
            return tokenSource;
        }
        int i10 = LNd998w.eszJ2B0a[tokenSource.ordinal()];
        if (i10 == 1) {
            return W7Cnq5.INSTAGRAM_APPLICATION_WEB;
        }
        if (i10 != 2) {
            return i10 != 3 ? tokenSource : W7Cnq5.INSTAGRAM_WEB_VIEW;
        }
        return W7Cnq5.INSTAGRAM_CUSTOM_CHROME_TAB;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Date getExpires() {
        return this.expires;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    public boolean equals(Object other) {
        boolean zAreEqual;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) other;
        if (Intrinsics.areEqual(this.expires, accessToken.expires) && Intrinsics.areEqual(this.permissions, accessToken.permissions) && Intrinsics.areEqual(this.declinedPermissions, accessToken.declinedPermissions) && Intrinsics.areEqual(this.expiredPermissions, accessToken.expiredPermissions) && Intrinsics.areEqual(this.token, accessToken.token) && this.source == accessToken.source && Intrinsics.areEqual(this.lastRefresh, accessToken.lastRefresh) && Intrinsics.areEqual(this.applicationId, accessToken.applicationId) && Intrinsics.areEqual(this.userId, accessToken.userId) && Intrinsics.areEqual(this.dataAccessExpirationTime, accessToken.dataAccessExpirationTime)) {
            String str = this.graphDomain;
            String str2 = accessToken.graphDomain;
            if (str == null) {
                zAreEqual = str2 == null;
            } else {
                zAreEqual = Intrinsics.areEqual(str, str2);
            }
            if (zAreEqual) {
                return true;
            }
        }
        return false;
    }

    public final void eszJ2B0a(StringBuilder builder) {
        builder.append(" permissions:");
        builder.append("[");
        builder.append(TextUtils.join(", ", this.permissions));
        builder.append("]");
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((((((527 + this.expires.hashCode()) * 31) + this.permissions.hashCode()) * 31) + this.declinedPermissions.hashCode()) * 31) + this.expiredPermissions.hashCode()) * 31) + this.token.hashCode()) * 31) + this.source.hashCode()) * 31) + this.lastRefresh.hashCode()) * 31) + this.applicationId.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.dataAccessExpirationTime.hashCode()) * 31;
        String str = this.graphDomain;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Set getDeclinedPermissions() {
        return this.declinedPermissions;
    }

    public final String mTWLV() {
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        return O5Z56VT6.gA0EO(ItX6BnZf.INCLUDE_ACCESS_TOKENS) ? this.token : "ACCESS_TOKEN_REMOVED";
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getGraphDomain() {
        return this.graphDomain;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Set getExpiredPermissions() {
        return this.expiredPermissions;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final W7Cnq5 getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final Date getLastRefresh() {
        return this.lastRefresh;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{AccessToken");
        sb2.append(" token:");
        sb2.append(mTWLV());
        eszJ2B0a(sb2);
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final boolean uYRSwDm() {
        return new Date().after(this.expires);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.expires.getTime());
        dest.writeStringList(new ArrayList(this.permissions));
        dest.writeStringList(new ArrayList(this.declinedPermissions));
        dest.writeStringList(new ArrayList(this.expiredPermissions));
        dest.writeString(this.token);
        dest.writeString(this.source.name());
        dest.writeLong(this.lastRefresh.getTime());
        dest.writeString(this.applicationId);
        dest.writeString(this.userId);
        dest.writeLong(this.dataAccessExpirationTime.getTime());
        dest.writeString(this.graphDomain);
    }

    public final JSONObject yxejkub() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.token);
        jSONObject.put("expires_at", this.expires.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.permissions));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.declinedPermissions));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.expiredPermissions));
        jSONObject.put("last_refresh", this.lastRefresh.getTime());
        jSONObject.put("source", this.source.name());
        jSONObject.put("application_id", this.applicationId);
        jSONObject.put("user_id", this.userId);
        jSONObject.put("data_access_expiration_time", this.dataAccessExpirationTime.getTime());
        String str = this.graphDomain;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Date getDataAccessExpirationTime() {
        return this.dataAccessExpirationTime;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final Set getPermissions() {
        return this.permissions;
    }

    public AccessToken(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, W7Cnq5 w7Cnq5, Date date, Date date2, Date date3, String str) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        IMpOqqn.zDWsfFRp(accessToken, "accessToken");
        IMpOqqn.zDWsfFRp(applicationId, "applicationId");
        IMpOqqn.zDWsfFRp(userId, "userId");
        this.expires = date == null ? xnFvJEz : date;
        Set setUnmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(if (permissions != null) HashSet(permissions) else HashSet())");
        this.permissions = setUnmodifiableSet;
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet2, "unmodifiableSet(\n            if (declinedPermissions != null) HashSet(declinedPermissions) else HashSet())");
        this.declinedPermissions = setUnmodifiableSet2;
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet3, "unmodifiableSet(\n            if (expiredPermissions != null) HashSet(expiredPermissions) else HashSet())");
        this.expiredPermissions = setUnmodifiableSet3;
        this.token = accessToken;
        this.source = aXYSYCVY(w7Cnq5 == null ? sRtu3PUY : w7Cnq5, str);
        this.lastRefresh = date2 == null ? cOkM2 : date2;
        this.applicationId = applicationId;
        this.userId = userId;
        this.dataAccessExpirationTime = (date3 == null || date3.getTime() == 0) ? xnFvJEz : date3;
        this.graphDomain = str == null ? SFMiYa.FACEBOOK : str;
    }

    public AccessToken(Parcel parcel) {
        W7Cnq5 w7Cnq5ValueOf;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.expires = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.permissions = setUnmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.declinedPermissions = setUnmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.expiredPermissions = setUnmodifiableSet3;
        this.token = IMpOqqn.oZ7qYn(parcel.readString(), "token");
        String string = parcel.readString();
        if (string != null) {
            w7Cnq5ValueOf = W7Cnq5.valueOf(string);
        } else {
            w7Cnq5ValueOf = sRtu3PUY;
        }
        this.source = w7Cnq5ValueOf;
        this.lastRefresh = new Date(parcel.readLong());
        this.applicationId = IMpOqqn.oZ7qYn(parcel.readString(), "applicationId");
        this.userId = IMpOqqn.oZ7qYn(parcel.readString(), "userId");
        this.dataAccessExpirationTime = new Date(parcel.readLong());
        this.graphDomain = parcel.readString();
    }
}
