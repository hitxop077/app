package ui8rywy;

import android.content.Intent;
import com.facebook.Profile;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZKBAd {
    public static volatile ZKBAd ivfTYNl;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final GMtmhHQ aXYSYCVY;
    public Profile eLbhX59K;
    public final aedbszp.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized ZKBAd eszJ2B0a() {
            ZKBAd zKBAd;
            try {
                if (ZKBAd.ivfTYNl == null) {
                    aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(O5Z56VT6.q1ORKN());
                    Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(applicationContext)");
                    ZKBAd.ivfTYNl = new ZKBAd(mY3jRAXYSYCVY, new GMtmhHQ());
                }
                zKBAd = ZKBAd.ivfTYNl;
                if (zKBAd == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("instance");
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return zKBAd;
        }

        public MY3jR() {
        }
    }

    public ZKBAd(aedbszp.MY3jR localBroadcastManager, GMtmhHQ profileCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(profileCache, "profileCache");
        this.eszJ2B0a = localBroadcastManager;
        this.aXYSYCVY = profileCache;
    }

    public final void dUI84(Profile profile, boolean z10) {
        Profile profile2 = this.eLbhX59K;
        this.eLbhX59K = profile;
        if (z10) {
            if (profile != null) {
                this.aXYSYCVY.eLbhX59K(profile);
            } else {
                this.aXYSYCVY.eszJ2B0a();
            }
        }
        if (dwu4u.RkdvoZ.ivfTYNl(profile2, profile)) {
            return;
        }
        ivfTYNl(profile2, profile);
    }

    public final Profile eLbhX59K() {
        return this.eLbhX59K;
    }

    public final void ivfTYNl(Profile profile, Profile profile2) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile2);
        this.eszJ2B0a.zDWsfFRp(intent);
    }

    public final void osx7Pl0E(Profile profile) {
        dUI84(profile, true);
    }

    public final boolean zDWsfFRp() {
        Profile profileAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
        if (profileAXYSYCVY == null) {
            return false;
        }
        dUI84(profileAXYSYCVY, false);
        return true;
    }
}
