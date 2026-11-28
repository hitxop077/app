package net.one97.paytm.landingpage.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.EmailMobileActivity;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.appwidgets.qrwidget.QRWidgetProvider;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.landingpage.activity.HomeBaseActivity;
import net.one97.paytm.pluginupi.common.model.ZKBAd;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.CpUzy;
import net.one97.paytm.utils.ECK8f;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.Qq2TyU2J;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Bv3FS implements p740yc.LNd998w {
    public net.one97.paytm.home.XbU7b eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AAnYcst implements dp.MY3jR.LNd998w {
        final /* synthetic */ IVerticalCallbackListener val$listener;

        public AAnYcst(IVerticalCallbackListener iVerticalCallbackListener) {
            this.val$listener = iVerticalCallbackListener;
        }

        @Override // dp.MY3jR.LNd998w
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            IVerticalCallbackListener iVerticalCallbackListener = this.val$listener;
            if (iVerticalCallbackListener != null) {
                iVerticalCallbackListener.onError(new SFVerticalErrorModel(n1vNRFSd.getAlertMessage(), "", "", n1vNRFSd));
            }
        }

        @Override // dp.MY3jR.LNd998w
        public void onSuccess() {
            IVerticalCallbackListener iVerticalCallbackListener = this.val$listener;
            if (iVerticalCallbackListener != null) {
                iVerticalCallbackListener.onSuccess(new Object());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class MY3jR implements Runnable {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(Context context, String str) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.njNibPNp;
            if (context != null) {
                CPitRVD.aXYSYCVY(context.getApplicationContext()).wtGiK9b("selected_user_profile_type", this.vo5p9AUA, true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.profilecard.entity.XbU7b.values().length];
            eLbhX59K = iArr;
            try {
                iArr[net.one97.paytm.profilecard.entity.XbU7b.MT_PROFILE_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[p740yc.AAnYcst.EnumC2360AAnYcst.values().length];
            aXYSYCVY = iArr2;
            try {
                iArr2[p740yc.AAnYcst.EnumC2360AAnYcst.PAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[p740yc.AAnYcst.EnumC2360AAnYcst.DECLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[p740yc.AAnYcst.EnumC2360AAnYcst.BLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[yc.AAnYcst.RFQ3AA8.values().length];
            eszJ2B0a = iArr3;
            try {
                iArr3[yc.AAnYcst.RFQ3AA8.ONRESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[yc.AAnYcst.RFQ3AA8.HOMESETTLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[yc.AAnYcst.RFQ3AA8.ONEVENTFLUX.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static /* synthetic */ void c1pvtY(ZKBAd zKBAd, boolean z10, Context context, p472pd.MY3jR mY3jR) {
        Bitmap bitmapELbhX59K;
        new Gson().toJson(zKBAd);
        try {
            String primaryBankLogo = "";
            String primaryBankName = (zKBAd.getPrimaryBankName() == null || zKBAd.getPrimaryBankName().isEmpty()) ? "" : zKBAd.getPrimaryBankName();
            boolean zBooleanValue = zKBAd.isLinkBankAccount() != null ? zKBAd.isLinkBankAccount().booleanValue() : false;
            boolean zBooleanValue2 = zKBAd.isRetry() != null ? zKBAd.isRetry().booleanValue() : false;
            boolean zBooleanValue3 = zKBAd.isUpiUser() != null ? zKBAd.isUpiUser().booleanValue() : false;
            if (zKBAd.getPrimaryVpaQrCodeImage() == null) {
                bitmapELbhX59K = null;
            } else if (CJRJarvisApplication.isPaytmDarkModeEnabled()) {
                bitmapELbhX59K = z10 ? net.one97.paytm.upi.common.util.U080F.eszJ2B0a.eLbhX59K(zKBAd.getPrimaryVpaQrCodeImage(), context, 250, 250, false, fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_E0E0E0), fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_282828), net.one97.paytm.upi.common.util.U080F.MY3jR.valueOf(GTMLoader.pGHyP().kHUok5hr("qrOsLevel", "L"))) : net.one97.paytm.upi.common.util.U080F.eszJ2B0a.aXYSYCVY(zKBAd.getPrimaryVpaQrCodeImage(), context, 400, 400, false, fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_E0E0E0), fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_282828));
            } else {
                bitmapELbhX59K = z10 ? net.one97.paytm.upi.common.util.U080F.eszJ2B0a.eLbhX59K(zKBAd.getPrimaryVpaQrCodeImage(), context, 250, 250, false, fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_414244), -1, net.one97.paytm.upi.common.util.U080F.MY3jR.valueOf(GTMLoader.pGHyP().kHUok5hr("qrOsLevel", "L"))) : net.one97.paytm.upi.common.util.U080F.eszJ2B0a.aXYSYCVY(zKBAd.getPrimaryVpaQrCodeImage(), context, 400, 400, false, fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_414244), -1);
            }
            Bitmap bitmap = bitmapELbhX59K;
            String primaryVpa = (zKBAd.getPrimaryVpa() == null || zKBAd.getPrimaryVpa().isEmpty()) ? "" : zKBAd.getPrimaryVpa();
            String strIvfTYNl = (zKBAd.getPrimaryBankMaskedAccountNumber() == null || zKBAd.getPrimaryBankMaskedAccountNumber().isEmpty()) ? "" : Qq2TyU2J.eszJ2B0a.ivfTYNl(zKBAd.getPrimaryBankMaskedAccountNumber());
            String cmID = (zKBAd.getCmID() == null || zKBAd.getCmID().isEmpty()) ? "" : zKBAd.getCmID();
            if (zKBAd.getPrimaryBankLogo() != null && !zKBAd.getPrimaryBankLogo().isEmpty()) {
                primaryBankLogo = zKBAd.getPrimaryBankLogo();
            }
            mY3jR.eszJ2B0a(new net.one97.paytm.profilecard.entity.GU39Hcg(primaryBankName, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue3, bitmap, primaryVpa, strIvfTYNl, cmID, primaryBankLogo));
        } catch (Exception unused) {
        }
    }

    public static String nyeBEo(Context context) {
        return p497q7.LNd998w.d3penA(context) != null ? p497q7.LNd998w.gOqrBax(context) : "";
    }

    @Override // p740yc.LNd998w
    public Long aXYSYCVY(Context context, String str, Long l10) {
        return Long.valueOf(GTMLoader.pGHyP().r5PETn(str, l10.longValue()));
    }

    @Override // p740yc.LNd998w
    public void bsO5Vo(Context context, boolean z10, yc.AAnYcst.RFQ3AA8 rfq3aa8, IVerticalCallbackListener iVerticalCallbackListener) {
        ECK8f.zDWsfFRp(iVerticalCallbackListener);
        if (context instanceof AJRMainActivity) {
            Objects.toString(rfq3aa8);
            int i10 = RFQ3AA8.eszJ2B0a[rfq3aa8.ordinal()];
            if (i10 == 1 || i10 == 2) {
                if (context != null) {
                    AJRMainActivity aJRMainActivity = (AJRMainActivity) context;
                    Objects.requireNonNull(aJRMainActivity);
                    aJRMainActivity.kizXFy(Boolean.valueOf(z10), Boolean.FALSE, Boolean.TRUE);
                    return;
                }
                return;
            }
            if (i10 == 3 && context != null) {
                CJRJarvisApplication.getAppContext().getShowCollectPopup();
                CJRJarvisApplication.getAppContext().setShowCollectPopup(false);
                AJRMainActivity aJRMainActivity2 = (AJRMainActivity) context;
                Objects.requireNonNull(aJRMainActivity2);
                aJRMainActivity2.kizXFy(Boolean.valueOf(z10), Boolean.TRUE, Boolean.FALSE);
            }
        }
    }

    @Override // p740yc.LNd998w
    public String dUI84() {
        return "net.one97.paytm.action.APP_LOCK_DISCARD";
    }

    @Override // p740yc.LNd998w
    public void eLbhX59K() {
        this.eszJ2B0a = null;
    }

    @Override // p740yc.LNd998w
    public void eszJ2B0a(Vm.RFQ3AA8 rfq3aa8, Context context, String str, HashMap map, String str2) {
        if (this.eszJ2B0a == null) {
            long jLongValue = (map == null || !map.containsKey("timeout")) ? 0L : ((Long) map.get("timeout")).longValue();
            int iIntValue = 0;
            int iIntValue2 = (map == null || !map.containsKey("max_items_recent")) ? 0 : ((Long) map.get("max_items_recent")).intValue();
            if (map != null && map.containsKey("max_items_contact")) {
                iIntValue = ((Long) map.get("max_items_contact")).intValue();
            }
            this.eszJ2B0a = new net.one97.paytm.home.XbU7b(context, str2, jLongValue, iIntValue2, iIntValue);
        }
        this.eszJ2B0a.q1ORKN(rfq3aa8);
        this.eszJ2B0a.zPJpxWz(str);
    }

    @Override // p740yc.LNd998w
    public String getSSOToken(Context context) {
        return O0DWnU.oZ7qYn(context);
    }

    @Override // p740yc.LNd998w
    public String getVersionCode() {
        return String.valueOf(722046);
    }

    @Override // p740yc.LNd998w
    public void ivfTYNl(Context context) {
        CpUzy.eszJ2B0a.eLbhX59K(context);
    }

    @Override // p740yc.LNd998w
    public void jAM6dcNA(Context context, String str, String str2, String str3, String str4, String str5) {
        net.one97.paytm.gtm.LNd998w.t6NhO2(context, str, str2, str3, str4, str5);
    }

    @Override // p740yc.LNd998w
    public void mTWLV(Context context, String str) {
        new Handler().post(new MY3jR(context, str));
    }

    @Override // p740yc.LNd998w
    public void n84TFkA9(Context context, String str, String str2, String str3, String str4) {
        net.one97.paytm.gtm.LNd998w.kHUok5hr(context, str, str2, str3, str4);
    }

    @Override // p740yc.LNd998w
    public DrawerLayout oZ7qYn(FragmentActivity fragmentActivity) {
        if (fragmentActivity instanceof HomeBaseActivity) {
            return ((HomeBaseActivity) fragmentActivity).njNibPNp();
        }
        return null;
    }

    @Override // p740yc.LNd998w
    public void osx7Pl0E(Context context, Function1 function1) {
        ChatDeepLinkHandler.eszJ2B0a.jAM6dcNA(context, function1);
    }

    @Override // p740yc.LNd998w
    public Object oyaOvpOs(Context context) {
        return nyeBEo(context);
    }

    @Override // p740yc.LNd998w
    public void q1ORKN(Context context) {
        PaytmActivity paytmActivity = (PaytmActivity) context;
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.fk0tr(paytmActivity, null, "", "", paytmActivity.registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.landingpage.utils.Lx1jI
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                Bv3FS.mK94T((ActivityResult) obj);
            }
        }));
    }

    @Override // p740yc.LNd998w
    public void qLLw0g(final Context context, final p472pd.MY3jR mY3jR, net.one97.paytm.profilecard.entity.XbU7b xbU7b, String str, final boolean z10) {
        if (RFQ3AA8.eLbhX59K[xbU7b.ordinal()] != 1) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.landingpage.utils.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                net.one97.paytm.upi.common.util.VI3TfJlk.eLbhX59K.aXYSYCVY(context2).yxejkub("", new net.one97.paytm.upi.common.util.VI3TfJlk.MY3jR() { // from class: net.one97.paytm.landingpage.utils.HicDZW
                    @Override // net.one97.paytm.upi.common.util.VI3TfJlk.MY3jR
                    public final void eszJ2B0a(ZKBAd zKBAd) {
                        net.one97.paytm.homepage.utils.GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.landingpage.utils.JQAVH
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bv3FS.c1pvtY(zKBAd, z, context, mY3jR);
                            }
                        });
                    }
                });
            }
        });
    }

    @Override // p740yc.LNd998w
    public boolean rJCQt16() {
        return false;
    }

    @Override // p740yc.LNd998w
    public boolean rjljd6i() {
        return p480pl.MY3jR.oZ7qYn() || p480pl.MY3jR.rjljd6i();
    }

    @Override // p740yc.LNd998w
    public void rtsRj(Context context, Map map, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        net.one97.paytm.gtm.LNd998w.fJF5ikJ(context, map, str, z10, z11, z12, z13);
    }

    @Override // p740yc.LNd998w
    public FrameLayout sMxPLer(Activity activity) {
        if (activity instanceof HomeBaseActivity) {
            return ((HomeBaseActivity) activity).gmzPK();
        }
        return null;
    }

    @Override // p740yc.LNd998w
    public Intent uTIfLNK0(Context context) {
        return new Intent(context.getApplicationContext(), (Class<?>) EmailMobileActivity.class);
    }

    @Override // p740yc.LNd998w
    public void uYRSwDm(Context context, String str, p740yc.AAnYcst.EnumC2360AAnYcst enumC2360AAnYcst, IVerticalCallbackListener iVerticalCallbackListener) {
        Objects.toString(context);
        Objects.toString(enumC2360AAnYcst);
        if (context == null || str == null || str.isEmpty() || enumC2360AAnYcst == null) {
            return;
        }
        AAnYcst aAnYcst = new AAnYcst(iVerticalCallbackListener);
        int i10 = RFQ3AA8.aXYSYCVY[enumC2360AAnYcst.ordinal()];
        if (i10 == 1) {
            QChIE25g.zDWsfFRp().ivfTYNl().bzHsCEa(context, str, dp.MY3jR.RFQ3AA8.PAY, aAnYcst);
        } else if (i10 == 2) {
            QChIE25g.zDWsfFRp().ivfTYNl().bzHsCEa(context, str, dp.MY3jR.RFQ3AA8.DISMISS, aAnYcst);
        } else {
            if (i10 != 3) {
                return;
            }
            QChIE25g.zDWsfFRp().ivfTYNl().bzHsCEa(context, str, dp.MY3jR.RFQ3AA8.BLOCK, aAnYcst);
        }
    }

    public String wtGiK9b(Context context) {
        return context != null ? CPitRVD.aXYSYCVY(context.getApplicationContext()).bsO5Vo("selected_user_profile_type", q7.SFMiYa.RFQ3AA8.CONSUMER.name(), true) : q7.SFMiYa.RFQ3AA8.CONSUMER.name();
    }

    @Override // p740yc.LNd998w
    public Intent yxejkub(Activity activity) {
        return new Intent(activity, (Class<?>) AJRAuthActivity.class);
    }

    @Override // p740yc.LNd998w
    public void zDWsfFRp(Context context, String str, String str2, Map map) {
        net.one97.paytm.gtm.LNd998w.bbHLTg0(context, str, str2, map);
    }

    @Override // p740yc.LNd998w
    public void zPJpxWz(Context context, String str, String str2) {
        net.one97.paytm.profilecard.entity.W7Cnq5 w7Cnq5 = new net.one97.paytm.profilecard.entity.W7Cnq5();
        w7Cnq5.setCtaText(str);
        w7Cnq5.setCtaUrl(str2);
        Intent intent = new Intent(context, (Class<?>) QRWidgetProvider.class);
        intent.putExtra("qr_data", w7Cnq5);
        intent.setAction("qrWidget");
        context.sendBroadcast(intent);
    }

    public static /* synthetic */ void mK94T(ActivityResult activityResult) {
    }
}
