package dwu4u;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void eszJ2B0a(String str);
    }

    public static final void zDWsfFRp(MY3jR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        VVpVRy vVpVRy = eszJ2B0a;
        if (vVpVRy.aXYSYCVY()) {
            return;
        }
        vVpVRy.eLbhX59K(callback);
    }

    public final boolean aXYSYCVY() {
        return ui8rywy.O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    public final void eLbhX59K(MY3jR mY3jR) {
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(ui8rywy.O5Z56VT6.q1ORKN()).build();
        try {
            installReferrerClientBuild.startConnection(new AAnYcst(installReferrerClientBuild, mY3jR));
        } catch (Exception unused) {
        }
    }

    public final void ivfTYNl() {
        ui8rywy.O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements InstallReferrerStateListener {
        public final /* synthetic */ MY3jR aXYSYCVY;
        public final /* synthetic */ InstallReferrerClient eszJ2B0a;

        public AAnYcst(InstallReferrerClient installReferrerClient, MY3jR mY3jR) {
            this.eszJ2B0a = installReferrerClient;
            this.aXYSYCVY = mY3jR;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i10) {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return;
            }
            try {
                if (i10 == 0) {
                    try {
                        ReferrerDetails installReferrer = this.eszJ2B0a.getInstallReferrer();
                        Intrinsics.checkNotNullExpressionValue(installReferrer, "{\n                      referrerClient.installReferrer\n                    }");
                        String installReferrer2 = installReferrer.getInstallReferrer();
                        if (installReferrer2 != null && (StringsKt.contains$default((CharSequence) installReferrer2, (CharSequence) "fb", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) installReferrer2, (CharSequence) p497q7.SFMiYa.FACEBOOK, false, 2, (Object) null))) {
                            this.aXYSYCVY.eszJ2B0a(installReferrer2);
                        }
                        VVpVRy.eszJ2B0a.ivfTYNl();
                    } catch (RemoteException | Exception unused) {
                        return;
                    }
                } else if (i10 == 2) {
                    VVpVRy.eszJ2B0a.ivfTYNl();
                }
                this.eszJ2B0a.endConnection();
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
        }
    }
}
