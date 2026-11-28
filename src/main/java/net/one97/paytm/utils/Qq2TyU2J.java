package net.one97.paytm.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.upgradeKyc.manager.KYCDataManager;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Qq2TyU2J {
    public static boolean aXYSYCVY;
    public static final Qq2TyU2J eszJ2B0a = new Qq2TyU2J();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements KYCDataManager.UpgradedNameInitailizeListner {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ IVerticalCallbackListener eszJ2B0a;

        public MY3jR(IVerticalCallbackListener iVerticalCallbackListener, Context context) {
            this.eszJ2B0a = iVerticalCallbackListener;
            this.aXYSYCVY = context;
        }

        @Override // com.paytmbank.upgradeKyc.manager.KYCDataManager.UpgradedNameInitailizeListner
        public void onNameInitialize(String str) {
            if (str != null && !TextUtils.isEmpty(str)) {
                this.eszJ2B0a.onSuccess(new Pair(Integer.valueOf(yc.AAnYcst.W7Cnq5.KYC_NAME.getValue()), p497q7.Lx1jI.dPwO8aR(str)));
                return;
            }
            String strIvfTYNl = net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.ivfTYNl(this.aXYSYCVY);
            String strFk0tr = p497q7.LNd998w.fk0tr(this.aXYSYCVY);
            if (strIvfTYNl != null && !TextUtils.isEmpty(strIvfTYNl)) {
                this.eszJ2B0a.onSuccess(new Pair(Integer.valueOf(yc.AAnYcst.W7Cnq5.BANK_ACCOUNT_NAME.getValue()), p497q7.Lx1jI.dPwO8aR(strIvfTYNl)));
            } else if (strFk0tr == null || TextUtils.isEmpty(strFk0tr)) {
                this.eszJ2B0a.onError(new SFVerticalErrorModel(null, null, null, null, 15, null));
            } else {
                this.eszJ2B0a.onSuccess(new Pair(Integer.valueOf(yc.AAnYcst.W7Cnq5.ACCOUNT_PHONE_NUMBER.getValue()), strFk0tr));
            }
        }
    }

    public static final void q1ORKN(Context context) {
        net.one97.paytm.profilecard.viewmodel.MY3jR.zPJpxWz.eszJ2B0a(context).mTWLV();
    }

    public static final void uYRSwDm(Context context) {
        net.one97.paytm.profilecard.viewmodel.MY3jR.zPJpxWz.eszJ2B0a(context).mTWLV();
    }

    public final void dUI84(Context context, IVerticalCallbackListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            KYCDataManager.INSTANCE.getInstance().getUpgradedKycName(context, new MY3jR(listener, context));
        } catch (Exception e10) {
            e10.getMessage();
            listener.onError(new SFVerticalErrorModel(null, null, null, null, 15, null));
        }
    }

    public final boolean eLbhX59K(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        companion.ivfTYNl();
        return companion.ivfTYNl();
    }

    public final String ivfTYNl(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length() < 4) {
            return input;
        }
        String strSubstring = input.substring(input.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean oZ7qYn(long j10) {
        return j10 != 0 && System.currentTimeMillis() - j10 < BonusExtensionDefaults.MILLIS_PER_DAY;
    }

    public final long osx7Pl0E(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rtsRj(key, 0L, false);
    }

    public final void qLLw0g(boolean z10, final Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (!(mContext instanceof FragmentActivity) || aXYSYCVY) {
            return;
        }
        Ac.HicDZW.ivfTYNl("isChangingUiMode", "true");
        aXYSYCVY = true;
        if (eLbhX59K(mContext) != z10) {
            p497q7.LNd998w.aB0u11(Boolean.valueOf(z10));
            Objects.toString(mContext);
            HomeUtils.INSTANCE.resetLiveData();
            net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
            jg4Z0Io9.uYRSwDm();
            Objects.toString(jg4Z0Io9.n84TFkA9().getValue());
            jg4Z0Io9.n84TFkA9().oZ7qYn();
            net.one97.paytm.homepage.helper.Jg4Z0Io9.akPTh9t(jg4Z0Io9, false, "setDarkModeValue", 1, null);
            Objects.toString(jg4Z0Io9.n84TFkA9().getValue());
            net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().eszJ2B0a();
            new p502qd.N1vNRFSd().bsO5Vo();
            Runnable runnable = new Runnable() { // from class: net.one97.paytm.utils.ZKBAd
                @Override // java.lang.Runnable
                public final void run() {
                    Qq2TyU2J.q1ORKN(mContext);
                }
            };
            if (z10) {
                runnable.run();
                Intent intent = new Intent();
                intent.setAction(SFConstants.UI_TYPE_DARK);
                aedbszp.MY3jR.aXYSYCVY(mContext).zDWsfFRp(intent);
            } else {
                runnable.run();
                Intent intent2 = new Intent();
                intent2.setAction(SFConstants.UI_TYPE_DARK);
                aedbszp.MY3jR.aXYSYCVY(mContext).zDWsfFRp(intent2);
            }
        }
        net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a.osx7Pl0E();
        aXYSYCVY = false;
    }

    public final void rjljd6i(Context context, String key, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eTQUrp(key, i10, false);
    }

    public final void uTIfLNK0(boolean z10, final Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (!(mContext instanceof AJRMainActivity) || aXYSYCVY) {
            return;
        }
        aXYSYCVY = true;
        HomeUtils.INSTANCE.resetLiveData();
        net.one97.paytm.homepage.helper.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.homepage.helper.Jg4Z0Io9.eszJ2B0a;
        jg4Z0Io9.uYRSwDm();
        Objects.toString(jg4Z0Io9.n84TFkA9().getValue());
        jg4Z0Io9.n84TFkA9().oZ7qYn();
        net.one97.paytm.homepage.helper.Jg4Z0Io9.akPTh9t(jg4Z0Io9, false, "setDarkModeValue", 1, null);
        Objects.toString(jg4Z0Io9.n84TFkA9().getValue());
        net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().eszJ2B0a();
        new p502qd.N1vNRFSd().bsO5Vo();
        new Runnable() { // from class: net.one97.paytm.utils.EY5bX
            @Override // java.lang.Runnable
            public final void run() {
                Qq2TyU2J.uYRSwDm(mContext);
            }
        }.run();
        ((AJRMainActivity) mContext).zYSqZs0r(false, true);
        net.one97.paytm.scanner.utils.O5Z56VT6.eszJ2B0a.osx7Pl0E();
        aXYSYCVY = false;
    }

    public final int zDWsfFRp(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rJCQt16(key, 0, false);
    }

    public final void zPJpxWz(Context context, String key, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).nyeBEo(key, j10, false);
    }
}
