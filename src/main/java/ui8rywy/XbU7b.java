package ui8rywy;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.AccessToken;
import com.facebook.CurrentAccessTokenExpirationBroadcastReceiver;
import com.facebook.GraphRequest;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static XbU7b dUI84;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final ui8rywy.MY3jR aXYSYCVY;
    public AccessToken eLbhX59K;
    public final aedbszp.MY3jR eszJ2B0a;
    public Date ivfTYNl;
    public final AtomicBoolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst implements N1vNRFSd {
        public final String eszJ2B0a = "oauth/access_token";
        public final String aXYSYCVY = "fb_extend_sso_token";

        @Override // ui8rywy.XbU7b.N1vNRFSd
        public String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // ui8rywy.XbU7b.N1vNRFSd
        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class LNd998w {
        public int aXYSYCVY;
        public int eLbhX59K;
        public String eszJ2B0a;
        public String ivfTYNl;
        public Long zDWsfFRp;

        public final Long aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final void dUI84(Long l10) {
            this.zDWsfFRp = l10;
        }

        public final int eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final String ivfTYNl() {
            return this.ivfTYNl;
        }

        public final void oZ7qYn(int i10) {
            this.aXYSYCVY = i10;
        }

        public final void osx7Pl0E(String str) {
            this.eszJ2B0a = str;
        }

        public final void rjljd6i(int i10) {
            this.eLbhX59K = i10;
        }

        public final int zDWsfFRp() {
            return this.eLbhX59K;
        }

        public final void zPJpxWz(String str) {
            this.ivfTYNl = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GraphRequest eLbhX59K(AccessToken accessToken, GraphRequest.AAnYcst aAnYcst) {
            N1vNRFSd n1vNRFSdOsx7Pl0E = osx7Pl0E(accessToken);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", n1vNRFSdOsx7Pl0E.eszJ2B0a());
            bundle.putString("client_id", accessToken.getApplicationId());
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            GraphRequest graphRequestC1pvtY = GraphRequest.uYRSwDm.c1pvtY(accessToken, n1vNRFSdOsx7Pl0E.aXYSYCVY(), aAnYcst);
            graphRequestC1pvtY.egsKh(bundle);
            graphRequestC1pvtY.z3luKc(PGzD6265.GET);
            return graphRequestC1pvtY;
        }

        public final XbU7b ivfTYNl() {
            XbU7b xbU7b;
            XbU7b xbU7b2 = XbU7b.dUI84;
            if (xbU7b2 != null) {
                return xbU7b2;
            }
            synchronized (this) {
                xbU7b = XbU7b.dUI84;
                if (xbU7b == null) {
                    aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(O5Z56VT6.q1ORKN());
                    Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(applicationContext)");
                    XbU7b xbU7b3 = new XbU7b(mY3jRAXYSYCVY, new ui8rywy.MY3jR());
                    XbU7b.dUI84 = xbU7b3;
                    xbU7b = xbU7b3;
                }
            }
            return xbU7b;
        }

        public final N1vNRFSd osx7Pl0E(AccessToken accessToken) {
            String graphDomain = accessToken.getGraphDomain();
            if (graphDomain == null) {
                graphDomain = p497q7.SFMiYa.FACEBOOK;
            }
            return Intrinsics.areEqual(graphDomain, "instagram") ? new RFQ3AA8() : new AAnYcst();
        }

        public final GraphRequest zDWsfFRp(AccessToken accessToken, GraphRequest.AAnYcst aAnYcst) {
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            GraphRequest graphRequestC1pvtY = GraphRequest.uYRSwDm.c1pvtY(accessToken, "me/permissions", aAnYcst);
            graphRequestC1pvtY.egsKh(bundle);
            graphRequestC1pvtY.z3luKc(PGzD6265.GET);
            return graphRequestC1pvtY;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface N1vNRFSd {
        String aXYSYCVY();

        String eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RFQ3AA8 implements N1vNRFSd {
        public final String eszJ2B0a = "refresh_access_token";
        public final String aXYSYCVY = "ig_refresh_token";

        @Override // ui8rywy.XbU7b.N1vNRFSd
        public String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // ui8rywy.XbU7b.N1vNRFSd
        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public XbU7b(aedbszp.MY3jR localBroadcastManager, ui8rywy.MY3jR accessTokenCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(accessTokenCache, "accessTokenCache");
        this.eszJ2B0a = localBroadcastManager;
        this.aXYSYCVY = accessTokenCache;
        this.zDWsfFRp = new AtomicBoolean(false);
        this.ivfTYNl = new Date(0L);
    }

    public static final void mTWLV(LNd998w refreshResult, AccessToken accessToken, AccessToken.MY3jR mY3jR, AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set set, XbU7b this$0, RkdvoZ it2) throws Throwable {
        AccessToken accessToken2;
        MY3jR mY3jR2;
        Intrinsics.checkNotNullParameter(refreshResult, "$refreshResult");
        Intrinsics.checkNotNullParameter(permissionsCallSucceeded, "$permissionsCallSucceeded");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(declinedPermissions, "$declinedPermissions");
        Set expiredPermissions = set;
        Intrinsics.checkNotNullParameter(expiredPermissions, "$expiredPermissions");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it2, "it");
        String strEszJ2B0a = refreshResult.eszJ2B0a();
        int iELbhX59K = refreshResult.eLbhX59K();
        Long lAXYSYCVY = refreshResult.aXYSYCVY();
        String strIvfTYNl = refreshResult.ivfTYNl();
        try {
            MY3jR mY3jR3 = osx7Pl0E;
            if (mY3jR3.ivfTYNl().rjljd6i() != null) {
                AccessToken accessTokenRjljd6i = mY3jR3.ivfTYNl().rjljd6i();
                if ((accessTokenRjljd6i == null ? null : accessTokenRjljd6i.getUserId()) == accessToken.getUserId()) {
                    if (!permissionsCallSucceeded.get() && strEszJ2B0a == null && iELbhX59K == 0) {
                        if (mY3jR != null) {
                            mY3jR.eszJ2B0a(new HicDZW("Failed to refresh access token"));
                        }
                        this$0.zDWsfFRp.set(false);
                        return;
                    }
                    Date expires = accessToken.getExpires();
                    if (refreshResult.eLbhX59K() != 0) {
                        mY3jR2 = mY3jR3;
                        expires = new Date(((long) refreshResult.eLbhX59K()) * 1000);
                    } else {
                        mY3jR2 = mY3jR3;
                        if (refreshResult.zDWsfFRp() != 0) {
                            expires = new Date((((long) refreshResult.zDWsfFRp()) * 1000) + new Date().getTime());
                        }
                    }
                    Date date = expires;
                    if (strEszJ2B0a == null) {
                        strEszJ2B0a = accessToken.getToken();
                    }
                    String str = strEszJ2B0a;
                    String applicationId = accessToken.getApplicationId();
                    String userId = accessToken.getUserId();
                    Set permissions2 = permissionsCallSucceeded.get() ? permissions : accessToken.getPermissions();
                    Set declinedPermissions2 = permissionsCallSucceeded.get() ? declinedPermissions : accessToken.getDeclinedPermissions();
                    if (!permissionsCallSucceeded.get()) {
                        expiredPermissions = accessToken.getExpiredPermissions();
                    }
                    Set set2 = expiredPermissions;
                    W7Cnq5 source = accessToken.getSource();
                    Date date2 = new Date();
                    Date date3 = lAXYSYCVY != null ? new Date(lAXYSYCVY.longValue() * 1000) : accessToken.getDataAccessExpirationTime();
                    if (strIvfTYNl == null) {
                        strIvfTYNl = accessToken.getGraphDomain();
                    }
                    accessToken2 = new AccessToken(str, applicationId, userId, permissions2, declinedPermissions2, set2, source, date, date2, date3, strIvfTYNl);
                    try {
                        mY3jR2.ivfTYNl().jAM6dcNA(accessToken2);
                        this$0.zDWsfFRp.set(false);
                        if (mY3jR != null) {
                            mY3jR.aXYSYCVY(accessToken2);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        this$0.zDWsfFRp.set(false);
                        if (mY3jR != null && accessToken2 != null) {
                            mY3jR.aXYSYCVY(accessToken2);
                        }
                        throw th;
                    }
                }
            }
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(new HicDZW("No current access token to refresh"));
            }
            this$0.zDWsfFRp.set(false);
        } catch (Throwable th3) {
            th = th3;
            accessToken2 = null;
        }
    }

    public static final void q1ORKN(XbU7b this$0, AccessToken.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.uTIfLNK0(mY3jR);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    public static final void uYRSwDm(AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set expiredPermissions, IMpOqqn response) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(permissionsCallSucceeded, "$permissionsCallSucceeded");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(declinedPermissions, "$declinedPermissions");
        Intrinsics.checkNotNullParameter(expiredPermissions, "$expiredPermissions");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObjectZDWsfFRp = response.zDWsfFRp();
        if (jSONObjectZDWsfFRp == null || (jSONArrayOptJSONArray = jSONObjectZDWsfFRp.optJSONArray("data")) == null) {
            return;
        }
        permissionsCallSucceeded.set(true);
        int length = jSONArrayOptJSONArray.length();
        if (length <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("permission");
                String status = jSONObjectOptJSONObject.optString("status");
                if (!dwu4u.RkdvoZ.bzHsCEa(strOptString) && !dwu4u.RkdvoZ.bzHsCEa(status)) {
                    Intrinsics.checkNotNullExpressionValue(status, "status");
                    Locale US = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(US, "US");
                    String status2 = status.toLowerCase(US);
                    Intrinsics.checkNotNullExpressionValue(status2, "(this as java.lang.String).toLowerCase(locale)");
                    Intrinsics.checkNotNullExpressionValue(status2, "status");
                    int iHashCode = status2.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && status2.equals("declined")) {
                                declinedPermissions.add(strOptString);
                            } else {
                                Intrinsics.stringPlus("Unexpected status: ", status2);
                            }
                        } else if (status2.equals("granted")) {
                            permissions.add(strOptString);
                        } else {
                            Intrinsics.stringPlus("Unexpected status: ", status2);
                        }
                    } else if (status2.equals("expired")) {
                        expiredPermissions.add(strOptString);
                    } else {
                        Intrinsics.stringPlus("Unexpected status: ", status2);
                    }
                }
            }
            if (i11 >= length) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    public static final void yxejkub(LNd998w refreshResult, IMpOqqn response) {
        Intrinsics.checkNotNullParameter(refreshResult, "$refreshResult");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObjectZDWsfFRp = response.zDWsfFRp();
        if (jSONObjectZDWsfFRp == null) {
            return;
        }
        refreshResult.osx7Pl0E(jSONObjectZDWsfFRp.optString(p497q7.SFMiYa.ACCESS_TOKEN_EXTRA));
        refreshResult.oZ7qYn(jSONObjectZDWsfFRp.optInt("expires_at"));
        refreshResult.rjljd6i(jSONObjectZDWsfFRp.optInt("expires_in"));
        refreshResult.dUI84(Long.valueOf(jSONObjectZDWsfFRp.optLong("data_access_expiration_time")));
        refreshResult.zPJpxWz(jSONObjectZDWsfFRp.optString("graph_domain", null));
    }

    public final void dUI84() {
        rJCQt16(rjljd6i(), rjljd6i());
    }

    public final void jAM6dcNA(AccessToken accessToken) {
        rtsRj(accessToken, true);
    }

    public final boolean n84TFkA9() {
        AccessToken accessTokenRjljd6i = rjljd6i();
        if (accessTokenRjljd6i == null) {
            return false;
        }
        long time = new Date().getTime();
        return accessTokenRjljd6i.getSource().canExtendToken() && time - this.ivfTYNl.getTime() > BonusExtensionDefaults.MILLIS_PER_HOUR && time - accessTokenRjljd6i.getLastRefresh().getTime() > BonusExtensionDefaults.MILLIS_PER_DAY;
    }

    public final void oZ7qYn() {
        if (n84TFkA9()) {
            qLLw0g(null);
        }
    }

    public final void oyaOvpOs() {
        Context contextQ1ORKN = O5Z56VT6.q1ORKN();
        AccessToken.Companion companion = AccessToken.INSTANCE;
        AccessToken accessTokenIvfTYNl = companion.ivfTYNl();
        AlarmManager alarmManager = (AlarmManager) contextQ1ORKN.getSystemService("alarm");
        if (companion.dUI84()) {
            if ((accessTokenIvfTYNl == null ? null : accessTokenIvfTYNl.getExpires()) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextQ1ORKN, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, accessTokenIvfTYNl.getExpires().getTime(), PendingIntent.getBroadcast(contextQ1ORKN, 0, intent, 67108864));
            } catch (Exception unused) {
            }
        }
    }

    public final void qLLw0g(final AccessToken.MY3jR mY3jR) {
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            uTIfLNK0(mY3jR);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable(mY3jR) { // from class: ui8rywy.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.q1ORKN(this.njNibPNp, null);
                }
            });
        }
    }

    public final void rJCQt16(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(O5Z56VT6.q1ORKN(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.eszJ2B0a.zDWsfFRp(intent);
    }

    public final AccessToken rjljd6i() {
        return this.eLbhX59K;
    }

    public final void rtsRj(AccessToken accessToken, boolean z10) {
        AccessToken accessToken2 = this.eLbhX59K;
        this.eLbhX59K = accessToken;
        this.zDWsfFRp.set(false);
        this.ivfTYNl = new Date(0L);
        if (z10) {
            if (accessToken != null) {
                this.aXYSYCVY.dUI84(accessToken);
            } else {
                this.aXYSYCVY.eszJ2B0a();
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                dwu4u.RkdvoZ.oZ7qYn(O5Z56VT6.q1ORKN());
            }
        }
        if (dwu4u.RkdvoZ.ivfTYNl(accessToken2, accessToken)) {
            return;
        }
        rJCQt16(accessToken2, accessToken);
        oyaOvpOs();
    }

    public final void uTIfLNK0(final AccessToken.MY3jR mY3jR) {
        final AccessToken accessTokenRjljd6i = rjljd6i();
        if (accessTokenRjljd6i == null) {
            if (mY3jR == null) {
                return;
            }
            mY3jR.eszJ2B0a(new HicDZW("No current access token to refresh"));
            return;
        }
        if (!this.zDWsfFRp.compareAndSet(false, true)) {
            if (mY3jR == null) {
                return;
            }
            mY3jR.eszJ2B0a(new HicDZW("Refresh already in progress"));
            return;
        }
        this.ivfTYNl = new Date();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final LNd998w lNd998w = new LNd998w();
        MY3jR mY3jR2 = osx7Pl0E;
        RkdvoZ rkdvoZ = new RkdvoZ(mY3jR2.zDWsfFRp(accessTokenRjljd6i, new GraphRequest.AAnYcst() { // from class: ui8rywy.RFQ3AA8
            @Override // com.facebook.GraphRequest.AAnYcst
            public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                XbU7b.uYRSwDm(atomicBoolean, hashSet, hashSet2, hashSet3, iMpOqqn);
            }
        }), mY3jR2.eLbhX59K(accessTokenRjljd6i, new GraphRequest.AAnYcst() { // from class: ui8rywy.LNd998w
            @Override // com.facebook.GraphRequest.AAnYcst
            public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                XbU7b.yxejkub(lNd998w, iMpOqqn);
            }
        }));
        rkdvoZ.zDWsfFRp(new RkdvoZ.MY3jR(accessTokenRjljd6i, mY3jR, atomicBoolean, hashSet, hashSet2, hashSet3, this) { // from class: ui8rywy.N1vNRFSd
            public final /* synthetic */ AccessToken aXYSYCVY;
            public final /* synthetic */ XbU7b dUI84;
            public final /* synthetic */ AtomicBoolean eLbhX59K;
            public final /* synthetic */ Set ivfTYNl;
            public final /* synthetic */ Set osx7Pl0E;
            public final /* synthetic */ Set zDWsfFRp;

            {
                this.eLbhX59K = atomicBoolean;
                this.zDWsfFRp = hashSet;
                this.ivfTYNl = hashSet2;
                this.osx7Pl0E = hashSet3;
                this.dUI84 = this;
            }

            @Override // ui8rywy.RkdvoZ.MY3jR
            public final void eszJ2B0a(RkdvoZ rkdvoZ2) throws Throwable {
                XbU7b.mTWLV(this.eszJ2B0a, this.aXYSYCVY, null, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, rkdvoZ2);
            }
        });
        rkdvoZ.q1ORKN();
    }

    public final boolean zPJpxWz() {
        AccessToken accessTokenOsx7Pl0E = this.aXYSYCVY.osx7Pl0E();
        if (accessTokenOsx7Pl0E == null) {
            return false;
        }
        rtsRj(accessTokenOsx7Pl0E, false);
        return true;
    }
}
