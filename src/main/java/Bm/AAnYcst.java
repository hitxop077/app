package Bm;

import Sm.W7Cnq5;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AfGFIA;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.scanner.activity.PaySendInfoActivity;
import net.one97.paytm.scanner.fastscan.AXWzg4r;
import net.one97.paytm.scanner.utils.JQAVH;
import net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel;
import net.one97.paytm.scannpay.R;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public final PaySendActivityV2 eszJ2B0a;

    public AAnYcst(PaySendActivityV2 activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eszJ2B0a = activity;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bc  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void aXYSYCVY(Intent intent) {
        String strMTWLV;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.hasExtra("extra_home_data")) {
            this.eszJ2B0a.xnFvJEz().wbdsoq((CJRHomePageItem) intent.getSerializableExtra("extra_home_data"));
            new Bundle().putSerializable("extra_home_data", this.eszJ2B0a.xnFvJEz().getHomePageItem());
            if (this.eszJ2B0a.xnFvJEz().getHomePageItem() != null) {
                this.eszJ2B0a.xnFvJEz().mpAwBV(this.eszJ2B0a.xnFvJEz().getHomePageItem());
                PaySendWalletViewModel paySendWalletViewModelXnFvJEz = this.eszJ2B0a.xnFvJEz();
                CJRHomePageItem cJRHomePageItemZY0gbzI = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                String deeplink = cJRHomePageItemZY0gbzI != null ? cJRHomePageItemZY0gbzI.getDeeplink() : null;
                CJRHomePageItem cJRHomePageItemZY0gbzI2 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                paySendWalletViewModelXnFvJEz.vY04b(deeplink, cJRHomePageItemZY0gbzI2 != null ? cJRHomePageItemZY0gbzI2.getURLType() : null);
                CJRHomePageItem cJRHomePageItemZY0gbzI3 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                if (cJRHomePageItemZY0gbzI3 != null) {
                    cJRHomePageItemZY0gbzI3.getQrid();
                }
            }
            CJRHomePageItem cJRHomePageItemZY0gbzI4 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
            String pushFeatureType = cJRHomePageItemZY0gbzI4 != null ? cJRHomePageItemZY0gbzI4.getPushFeatureType() : null;
            if (pushFeatureType == null || pushFeatureType.length() == 0) {
                strMTWLV = null;
            } else {
                CJRHomePageItem cJRHomePageItemZY0gbzI5 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                strMTWLV = p454op.MY3jR.mTWLV(cJRHomePageItemZY0gbzI5 != null ? cJRHomePageItemZY0gbzI5.getPushFeatureType() : null);
            }
        } else {
            strMTWLV = null;
        }
        if (strMTWLV != null && strMTWLV.length() != 0 && strMTWLV != null) {
            switch (strMTWLV.hashCode()) {
                case -2065922135:
                    if (strMTWLV.equals("wallet_type_pay")) {
                        Ec.MY3jR.eszJ2B0a().handleDeepLink(this.eszJ2B0a, "paytmmp://cash_wallet?featuretype=cash_ledger", null);
                        this.eszJ2B0a.finish();
                    }
                    break;
                case -1744309939:
                    if (strMTWLV.equals("scanner_only")) {
                        eLbhX59K();
                    }
                    break;
                case -1152004902:
                    if (strMTWLV.equals("sendmoneymobile")) {
                        ivfTYNl(intent.getBooleanExtra("isFromDeeplink", false), intent.getBooleanExtra("isFromScan", false));
                    }
                    break;
                case -619964558:
                    if (strMTWLV.equals("send_money_bank")) {
                        Ec.MY3jR.eszJ2B0a().handleDeepLink(this.eszJ2B0a, "paytmmp://cash_wallet?featuretype=cash_ledger", null);
                        this.eszJ2B0a.finish();
                        return;
                    }
                    break;
                case 704464919:
                    if (strMTWLV.equals("request_money_dl")) {
                        this.eszJ2B0a.finish();
                        return;
                    }
                    break;
            }
        }
        if (intent.getIntExtra("From", 0) == 100) {
            Ec.MY3jR.eszJ2B0a().sendGTMOpenScreenWithDeviceInfo(this.eszJ2B0a, "/bank/pay-send", "pay_send");
        } else {
            Ec.MY3jR.eszJ2B0a().sendGTMOpenScreenWithDeviceInfo(this.eszJ2B0a, "/wallet/pay-send", "pay_send");
        }
        Serializable serializableExtra = intent.getSerializableExtra("extra_home_data");
        CJRHomePageItem cJRHomePageItem = serializableExtra instanceof CJRHomePageItem ? (CJRHomePageItem) serializableExtra : null;
        if (cJRHomePageItem != null) {
            String uRLType = cJRHomePageItem.getURLType();
            Uri uri = Uri.parse(cJRHomePageItem.getDeeplink());
            if (!TextUtils.isEmpty(cJRHomePageItem.getDeeplink()) && ((!TextUtils.isEmpty(uRLType) && StringsKt.equals(uRLType, "scan_pay", true)) || p454op.MY3jR.eImdmIyv(uri.toString()))) {
                AfGFIA afGFIAMO2eijT = this.eszJ2B0a.xnFvJEz().getHandleDeeplinkOperation();
                Context context = Ec.MY3jR.eszJ2B0a().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                net.one97.paytm.scanner.QRHandler.RFQ3AA8 rfq3aa8 = new net.one97.paytm.scanner.QRHandler.RFQ3AA8(context, Ec.MY3jR.eszJ2B0a());
                String deeplink2 = cJRHomePageItem.getDeeplink();
                Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
                afGFIAMO2eijT.postValue(rfq3aa8.eszJ2B0a(StringsKt.replace$default(deeplink2, Typography.dollar, Typography.amp, false, 4, (Object) null), false, null, uRLType));
                return;
            }
            if (intent.hasExtra("qr_code_id")) {
                RiskInformationController.aXYSYCVY().ivfTYNl().setScanType("active");
                String stringExtra = intent.getStringExtra("qr_code_id");
                if (stringExtra == null) {
                    JQAVH.eLbhX59K(new JQAVH(p454op.AAnYcst.zDWsfFRp()), "scan_detection", "PaySendActivityV2", "handle deeplink flowqrcodeif is not found", null, null, null, 56, null);
                    return;
                }
                AfGFIA afGFIAMO2eijT2 = this.eszJ2B0a.xnFvJEz().getHandleDeeplinkOperation();
                Context context2 = Ec.MY3jR.eszJ2B0a().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                afGFIAMO2eijT2.postValue(new net.one97.paytm.scanner.QRHandler.RFQ3AA8(context2, Ec.MY3jR.eszJ2B0a()).eszJ2B0a(stringExtra, false, null, null));
            }
        }
    }

    public final void eLbhX59K() {
        Intent mainActivityClass = Ec.MY3jR.eszJ2B0a().getMainActivityClass(this.eszJ2B0a);
        mainActivityClass.addFlags(67108864);
        mainActivityClass.addFlags(268435456);
        mainActivityClass.setFlags(536870912);
        mainActivityClass.putExtra(SFMiYa.CLEAR_MOBILE_DATA, true);
        mainActivityClass.putExtra("resultant fragment type", SFMiYa.URL_TYPE_SCAN);
        this.eszJ2B0a.startActivity(mainActivityClass);
        this.eszJ2B0a.finish();
    }

    public final void eszJ2B0a() {
        if (this.eszJ2B0a.getSupportFragmentManager().cNOKsX() == 1) {
            this.eszJ2B0a.finish();
            return;
        }
        this.eszJ2B0a.c7YX1WU9();
        Lx1jI.pYrsb(this.eszJ2B0a, Lx1jI.AAnYcst.Allowed);
        this.eszJ2B0a.xnFvJEz().m9CVKvQy(true);
        net.one97.paytm.upi.transaction.mandate.utils.JQAVH onEASBackClickedFlow = Ec.MY3jR.eszJ2B0a().getOnEASBackClickedFlow();
        if (onEASBackClickedFlow != null) {
            onEASBackClickedFlow.setValue(new Pair(Boolean.TRUE, CJRCommonNetworkCall.VerticalId.SCAN_AND_PAY));
        }
        if (this.eszJ2B0a.xnFvJEz().getIsFromH5()) {
            Fragment fragmentXINpNt2d = this.eszJ2B0a.xINpNt2d();
            AXWzg4r aXWzg4r = fragmentXINpNt2d instanceof AXWzg4r ? (AXWzg4r) fragmentXINpNt2d : null;
            if (aXWzg4r != null) {
                aXWzg4r.veWbWp();
            }
        } else if (W7Cnq5.qLLw0g()) {
            Fragment fragmentXINpNt2d2 = this.eszJ2B0a.xINpNt2d();
            net.one97.paytm.scannerV2.fastscan.LNd998w lNd998w = fragmentXINpNt2d2 instanceof net.one97.paytm.scannerV2.fastscan.LNd998w ? (net.one97.paytm.scannerV2.fastscan.LNd998w) fragmentXINpNt2d2 : null;
            if (lNd998w != null) {
                lNd998w.o5jRF();
            }
        } else {
            Fragment fragmentXINpNt2d3 = this.eszJ2B0a.xINpNt2d();
            AXWzg4r aXWzg4r2 = fragmentXINpNt2d3 instanceof AXWzg4r ? (AXWzg4r) fragmentXINpNt2d3 : null;
            if (aXWzg4r2 != null) {
                aXWzg4r2.veWbWp();
            }
        }
        this.eszJ2B0a.getSupportFragmentManager().fJF5ikJ();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:84:0x0164  */
    public final void ivfTYNl(boolean z10, boolean z11) {
        String bankUserName;
        String str;
        boolean z12;
        boolean z13;
        String str2;
        try {
            if (!Lx1jI.ywA25jds(this.eszJ2B0a)) {
                Intent intent = new Intent(this.eszJ2B0a, (Class<?>) PaySendInfoActivity.class);
                if (this.eszJ2B0a.xnFvJEz().getHomePageItem() != null) {
                    intent.putExtra("extra_home_data", this.eszJ2B0a.xnFvJEz().getHomePageItem());
                }
                CJRHomePageItem cJRHomePageItemZY0gbzI = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                String p2pmobilenumber = cJRHomePageItemZY0gbzI != null ? cJRHomePageItemZY0gbzI.getP2pmobilenumber() : null;
                if (p2pmobilenumber != null && p2pmobilenumber.length() != 0) {
                    intent.putExtra("dest", SFMiYa.P2P_SCREEN);
                    this.eszJ2B0a.startActivity(intent);
                    this.eszJ2B0a.finish();
                    return;
                }
                return;
            }
            Ec.AAnYcst aAnYcstZDWsfFRp = p454op.AAnYcst.zDWsfFRp();
            CJRHomePageItem cJRHomePageItemZY0gbzI2 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
            String p2pmobilenumber2 = cJRHomePageItemZY0gbzI2 != null ? cJRHomePageItemZY0gbzI2.getP2pmobilenumber() : null;
            CJRHomePageItem cJRHomePageItemZY0gbzI3 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
            String name = cJRHomePageItemZY0gbzI3 != null ? cJRHomePageItemZY0gbzI3.getName() : null;
            if (name == null || name.length() == 0) {
                CJRHomePageItem cJRHomePageItemZY0gbzI4 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                if (cJRHomePageItemZY0gbzI4 != null) {
                    bankUserName = cJRHomePageItemZY0gbzI4.getBankUserName();
                    str = bankUserName;
                } else {
                    str = null;
                }
            } else {
                CJRHomePageItem cJRHomePageItemZY0gbzI5 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                String name2 = cJRHomePageItemZY0gbzI5 != null ? cJRHomePageItemZY0gbzI5.getName() : null;
                if (name2 == null || name2.length() == 0) {
                    str = "";
                } else {
                    CJRHomePageItem cJRHomePageItemZY0gbzI6 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                    if (cJRHomePageItemZY0gbzI6 != null) {
                        bankUserName = cJRHomePageItemZY0gbzI6.getName();
                        str = bankUserName;
                    } else {
                        str = null;
                    }
                }
            }
            CJRHomePageItem cJRHomePageItemZY0gbzI7 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
            String str3 = cJRHomePageItemZY0gbzI7 != null ? cJRHomePageItemZY0gbzI7.getmAmount() : null;
            CJRHomePageItem cJRHomePageItemZY0gbzI8 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
            String p2pcomment = cJRHomePageItemZY0gbzI8 != null ? cJRHomePageItemZY0gbzI8.getP2pcomment() : null;
            CJRHomePageItem cJRHomePageItemZY0gbzI9 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
            if (!StringsKt.equals(cJRHomePageItemZY0gbzI9 != null ? cJRHomePageItemZY0gbzI9.getP2mIsAmountEnable() : null, "1", true)) {
                CJRHomePageItem cJRHomePageItemZY0gbzI10 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                z12 = StringsKt.equals(cJRHomePageItemZY0gbzI10 != null ? cJRHomePageItemZY0gbzI10.getP2mIsAmountEnable() : null, "true", true);
            }
            CJRHomePageItem cJRHomePageItemZY0gbzI11 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
            if (!StringsKt.equals(cJRHomePageItemZY0gbzI11 != null ? cJRHomePageItemZY0gbzI11.getP2mIsCommentEnable() : null, "1", true)) {
                CJRHomePageItem cJRHomePageItemZY0gbzI12 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
                z13 = StringsKt.equals(cJRHomePageItemZY0gbzI12 != null ? cJRHomePageItemZY0gbzI12.getP2mIsCommentEnable() : null, "true", true);
            }
            CJRHomePageItem cJRHomePageItemZY0gbzI13 = this.eszJ2B0a.xnFvJEz().getHomePageItem();
            p454op.AAnYcst.zDWsfFRp().handleDeepLink(this.eszJ2B0a, aAnYcstZDWsfFRp.getPayDeeplink(p2pmobilenumber2, "", "", null, str, str3, p2pcomment, z12, z13, (cJRHomePageItemZY0gbzI13 == null || (str2 = cJRHomePageItemZY0gbzI13.mImageUrl) == null) ? "" : str2, null, false), null);
        } catch (Exception unused) {
        }
    }

    public final void zDWsfFRp(int i10, int i11, Intent intent) {
        Bundle extras;
        Bundle extras2;
        if (i10 == 301) {
            if (!Lx1jI.ywA25jds(this.eszJ2B0a) || intent == null || (extras2 = intent.getExtras()) == null) {
                return;
            }
            String string = extras2.containsKey("QR_result") ? extras2.getString("QR_result") : "";
            if (string != null) {
                net.one97.paytm.scanner.utils.MY3jR.rjljd6i = true;
                AfGFIA afGFIAMO2eijT = this.eszJ2B0a.xnFvJEz().getHandleDeeplinkOperation();
                Context context = Ec.MY3jR.eszJ2B0a().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                afGFIAMO2eijT.postValue(new net.one97.paytm.scanner.QRHandler.RFQ3AA8(context, Ec.MY3jR.eszJ2B0a()).eszJ2B0a(string, this.eszJ2B0a.xnFvJEz().getIsScanOnly(), null, null));
                return;
            }
            return;
        }
        if (i10 == 3116) {
            Fragment fragmentYRhi0ouT = this.eszJ2B0a.getSupportFragmentManager().yRhi0ouT(R.id.scan_only_frag_container_ll);
            if (fragmentYRhi0ouT != null) {
                fragmentYRhi0ouT.onActivityResult(i10, i11, intent);
                return;
            }
            return;
        }
        if (i10 == 123 && i11 == 0) {
            return;
        }
        if (i10 == 2002 && i11 == -1) {
            this.eszJ2B0a.setResult(-1, intent);
            this.eszJ2B0a.finish();
            return;
        }
        if (i10 == 1701) {
            Fragment fragmentYRhi0ouT2 = this.eszJ2B0a.getSupportFragmentManager().yRhi0ouT(R.id.scan_only_frag_container_ll);
            if (fragmentYRhi0ouT2 != null) {
                fragmentYRhi0ouT2.onActivityResult(i10, i11, intent);
                return;
            }
            return;
        }
        if (i10 == 1801) {
            Fragment fragmentYRhi0ouT3 = this.eszJ2B0a.getSupportFragmentManager().yRhi0ouT(R.id.scan_only_frag_container_ll);
            if (fragmentYRhi0ouT3 != null) {
                fragmentYRhi0ouT3.onActivityResult(i10, i11, intent);
                return;
            }
            return;
        }
        if (i10 == 5011) {
            Fragment fragmentYRhi0ouT4 = this.eszJ2B0a.getSupportFragmentManager().yRhi0ouT(R.id.scan_only_frag_container_ll);
            if (fragmentYRhi0ouT4 != null) {
                fragmentYRhi0ouT4.onActivityResult(i10, i11, intent);
                return;
            }
            return;
        }
        if (i10 == 3) {
            Fragment fragmentYRhi0ouT5 = this.eszJ2B0a.getSupportFragmentManager().yRhi0ouT(R.id.scan_only_frag_container_ll);
            if (fragmentYRhi0ouT5 != null) {
                fragmentYRhi0ouT5.onActivityResult(i10, i11, intent);
                return;
            }
            return;
        }
        if (i10 == 104 && i11 == -1) {
            Fragment fragmentYRhi0ouT6 = this.eszJ2B0a.getSupportFragmentManager().yRhi0ouT(R.id.scan_only_frag_container_ll);
            if (fragmentYRhi0ouT6 != null) {
                fragmentYRhi0ouT6.onActivityResult(i10, i11, intent);
                return;
            }
            return;
        }
        if (i10 == 1074) {
            Fragment fragmentYRhi0ouT7 = this.eszJ2B0a.getSupportFragmentManager().yRhi0ouT(R.id.scan_only_frag_container_ll);
            if (fragmentYRhi0ouT7 != null) {
                fragmentYRhi0ouT7.onActivityResult(i10, i11, intent);
                return;
            }
            return;
        }
        if (i11 == -1) {
            if (i10 == 3) {
                if (intent == null || (extras = intent.getExtras()) == null) {
                    return;
                }
                String string2 = extras.getString("qrCodeId", "");
                if (TextUtils.isEmpty(string2) || this.eszJ2B0a.isFinishing()) {
                    return;
                }
                this.eszJ2B0a.unpHX(true, string2, extras.getBoolean("shouldInvokeRecentFlow"));
                return;
            }
            if (i10 == 1802) {
                net.one97.paytm.common.utils.LNd998w.resetScannerOpenTime(this.eszJ2B0a);
                this.eszJ2B0a.xnFvJEz().rjEcYLh(false);
            } else if (i10 != 3010) {
                if (i10 != 3113) {
                    return;
                }
                this.eszJ2B0a.finish();
            } else if (intent != null) {
                this.eszJ2B0a.setResult(-1, intent);
                this.eszJ2B0a.finish();
            }
        }
    }
}
