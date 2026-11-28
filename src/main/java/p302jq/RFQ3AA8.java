package p302jq;

import Ad.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.utils.Bv3FS;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;
import net.one97.paytm.upi.ppsmapper.PPSMetaInfoModel;
import net.one97.paytm.upi.transaction.deeplink.UPIQRScanDeeplinkActivity;
import net.one97.paytm.utils.PI2oT3rO;
import p136ed.MY3jR;
import p136ed.XbU7b;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p513qo.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class RFQ3AA8 {
    public MY3jR eszJ2B0a = XbU7b.eLbhX59K();

    public final void dUI84(String str, String str2, String str3) {
        Bv3FS bv3FS = new Bv3FS(str, str2);
        HashMap map = new HashMap();
        map.put("CustomMessage", str3);
        bv3FS.dUI84(map);
        uYRSwDm(CJRJarvisApplication.getAppContext(), bv3FS, CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS);
    }

    public void eLbhX59K(FragmentManager fragmentManager, int i10) {
        if (GTMLoader.pGHyP().mK94T("ps_key_gtm_add_money_refund_visibility", false)) {
            fragmentManager.rtsRj().n84TFkA9(i10, new p333kq.MY3jR(), p333kq.MY3jR.class.getSimpleName()).qLLw0g();
        }
    }

    public void ivfTYNl(Context context, String str, boolean z10, Long l10, boolean z11, Long l11, int i10, String str2) {
        new LNd998w().osx7Pl0E(context, str, z10, l10, z11, l11, str2);
    }

    public void mTWLV(Activity activity) {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = XbU7b.eLbhX59K();
        }
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(activity);
        }
    }

    public boolean oZ7qYn(final Activity activity, String str, boolean z10, Long l10, boolean z11, Long l11, Boolean bool, boolean z12, boolean z13, String str2) {
        if (!p497q7.LNd998w.iQPti(activity)) {
            final Intent intent = new Intent(activity, (Class<?>) AJRAuthActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("QR_result", str);
            bundle.putBoolean("isGalleryScan", z10);
            if (l10 != null) {
                bundle.putLong("payClickTime", l10.longValue());
            }
            bundle.putBoolean("isMidScan", z11);
            if (l11 != null) {
                bundle.putLong("tScanTime", l11.longValue());
            }
            bundle.putBoolean("isProprietaryQrScan", bool.booleanValue());
            bundle.putBoolean("isFromFragment", z12);
            bundle.putBoolean("isPaytmMerchant", z13);
            intent.putExtra("utm_medium", str2);
            intent.putExtra("resultant activity_bundle", bundle);
            intent.putExtra(SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, !p497q7.LNd998w.e13FQ6().booleanValue());
            activity.runOnUiThread(new Runnable() { // from class: jq.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    activity.startActivityForResult(intent, 3116);
                }
            });
            return true;
        }
        boolean zE13FQ6 = UpiUtilsKT.eszJ2B0a.e13FQ6(Uri.parse(str));
        boolean zE13FQ7 = MoneyTransferImplProvider.INSTANCE.eszJ2B0a().e13FQ6(Uri.parse(str), bool.booleanValue());
        dUI84("FRAGMENT_TRANSITION", "EAS", "isFragment =" + z12 + " isEASFragmentTransitionEligible : " + zE13FQ7);
        if (!zE13FQ6 && z12 && zE13FQ7) {
            return false;
        }
        final Intent intent2 = new Intent(activity, (Class<?>) UPIQRScanDeeplinkActivity.class);
        intent2.putExtra("money_transfer_header", activity.getResources().getString(R.string.send_money));
        intent2.setData(Uri.parse(str));
        intent2.addFlags(67108864);
        intent2.addFlags(536870912);
        intent2.putExtra("upi_source", 1);
        intent2.putExtra(SFMiYa.IS_FROM_SCAN, true);
        intent2.putExtra("isGalleryScan", z10);
        intent2.putExtra("eventStartTime", l11);
        intent2.putExtra("eventScanTime", l11);
        intent2.putExtra("isMidScan", z11);
        intent2.putExtra("isPaytmMerchant", z13);
        intent2.putExtra("utm_medium", str2);
        intent2.putExtra("isProprietaryQr", bool);
        activity.runOnUiThread(new Runnable() { // from class: jq.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                activity.startActivityForResult(intent2, 3116);
            }
        });
        return true;
    }

    public Fragment osx7Pl0E(CommonPayDataModel commonPayDataModel, LitePayModel litePayModel, MPCChatSourceTracker mPCChatSourceTracker, PPSMetaInfoModel pPSMetaInfoModel) {
        return null;
    }

    public void q1ORKN(Context context, QrData qrData) {
        new PI2oT3rO.N1vNRFSd().r1Qlf(qrData);
        HashMap mapEszJ2B0a = Ad.RFQ3AA8.eszJ2B0a.eszJ2B0a(qrData);
        HashMap map = new HashMap();
        map.put("qrData", mapEszJ2B0a);
        AAnYcst.eszJ2B0a.osx7Pl0E(new Ad.MY3jR().eszJ2B0a(map).aXYSYCVY(Ad.RFQ3AA8.eLbhX59K(), context).eLbhX59K(context, PBHawkeyeErrorHandler.QR_LOG), CJRJarvisApplication.getAppContext(), PBHawkeyeErrorHandler.QR_LOG);
    }

    public void qLLw0g(Context context, QrData qrData) {
        new PI2oT3rO.N1vNRFSd().r1Qlf(qrData);
        HashMap mapEszJ2B0a = Ad.RFQ3AA8.eszJ2B0a.eszJ2B0a(qrData);
        HashMap map = new HashMap();
        map.put("qrData", mapEszJ2B0a);
        AAnYcst.eszJ2B0a.osx7Pl0E(new Ad.MY3jR().eszJ2B0a(map).aXYSYCVY(Ad.RFQ3AA8.eLbhX59K(), context).eLbhX59K(context, PBHawkeyeErrorHandler.QR_LOG), CJRJarvisApplication.getAppContext(), PBHawkeyeErrorHandler.QR_LOG);
    }

    public void rjljd6i(Context context, String str, long j10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(str);
        n1vNRFSd.pIeOLUO0(String.valueOf(j10));
        PI2oT3rO.qLLw0g(n1vNRFSd, "pay_button_clicked", context);
    }

    public void uTIfLNK0(Context context, String str, Map map) {
        if (map != null) {
            net.one97.paytm.gtm.LNd998w.jwHWK(str, map, context);
        } else {
            net.one97.paytm.gtm.LNd998w.rD35B(str, context);
        }
    }

    public void uYRSwDm(Context context, Bv3FS bv3FS, CJRCommonNetworkCall.VerticalId verticalId) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(verticalId.toString());
        n1vNRFSd.qTUhfZ(bv3FS.osx7Pl0E());
        n1vNRFSd.tV9jQB5(bv3FS.zDWsfFRp());
        n1vNRFSd.bYzRfh(bv3FS.ivfTYNl());
        n1vNRFSd.pIeOLUO0(bv3FS.aXYSYCVY());
        n1vNRFSd.pfHToxF("Exception");
        bv3FS.zDWsfFRp();
        bv3FS.aXYSYCVY();
        bv3FS.osx7Pl0E();
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    public void yxejkub(Context context, QrData qrData) {
        new PI2oT3rO.N1vNRFSd().r1Qlf(qrData);
        HashMap mapEszJ2B0a = Ad.RFQ3AA8.eszJ2B0a.eszJ2B0a(qrData);
        HashMap map = new HashMap();
        map.put("qrData", mapEszJ2B0a);
        AAnYcst.eszJ2B0a.osx7Pl0E(new Ad.MY3jR().eszJ2B0a(map).aXYSYCVY(Ad.RFQ3AA8.eLbhX59K(), context).eLbhX59K(context, PBHawkeyeErrorHandler.QR_LOG), CJRJarvisApplication.getAppContext(), PBHawkeyeErrorHandler.QR_LOG);
    }

    public boolean zDWsfFRp(Context context, String str) {
        System.currentTimeMillis();
        boolean zIvfTYNl = UjGBKKw.qLLw0g().ivfTYNl(context, str);
        System.currentTimeMillis();
        System.currentTimeMillis();
        return zIvfTYNl;
    }

    public void zPJpxWz(Context context, int i10, String str, String str2, String str3, long j10, CJRCommonNetworkCall.UserFacing userFacing, HashMap map, CJRCommonNetworkCall.VerticalId verticalId) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.hykDcAq(Lx1jI.sgsBv(str));
        PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.LocalError;
        n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
        if (i10 != 401 && i10 != 403 && i10 != 410) {
            if (userFacing != null) {
                n1vNRFSd.ksKCnVS(userFacing.toString());
            } else {
                n1vNRFSd.ksKCnVS("None");
            }
        }
        if (map != null) {
            n1vNRFSd.qTUhfZ((String) map.get("screen_name"));
            if (!TextUtils.isEmpty((CharSequence) map.get("flowName"))) {
                n1vNRFSd.tV9jQB5((String) map.get("flowName"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("mid"))) {
                n1vNRFSd.bYzRfh((String) map.get("mid"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("transactionId"))) {
                n1vNRFSd.iH2Sq1o7((String) map.get("transactionId"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("scan_capture_time"))) {
                n1vNRFSd.pIeOLUO0("scan_capture_time " + ((String) map.get("scan_capture_time")));
            }
        }
        if (verticalId != null) {
            n1vNRFSd.vBYu1(verticalId.toString());
        } else {
            n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.P2P.toString());
        }
        if (i10 != 401 && i10 != 403 && i10 != 410) {
            if (userFacing != null) {
                n1vNRFSd.ksKCnVS(userFacing.toString());
            } else {
                n1vNRFSd.ksKCnVS("None");
            }
        }
        n1vNRFSd.pfHToxF(str3);
        PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, context);
        n1vNRFSd.toString();
    }
}
