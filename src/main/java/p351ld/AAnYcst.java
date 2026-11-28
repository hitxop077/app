package p351ld;

import Ac.HicDZW;
import Mm.LNd998w;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.scanner.QRHandler.XbU7b;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.fastscan.LksRT6;
import net.one97.paytm.scanner.models.AttributeModel;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.models.UserSpecific;
import net.one97.paytm.scanner.utils.GU39Hcg;
import net.one97.paytm.scanner.utils.Gyx10a;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import p454op.MY3jR;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static /* synthetic */ void eLbhX59K(AAnYcst aAnYcst, String str, boolean z10, Long l10, boolean z11, boolean z12, XbU7b xbU7b, Activity activity, BaseScanViewModel baseScanViewModel, boolean z13, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        aAnYcst.aXYSYCVY(str, z10, l10, z11, z12, xbU7b, activity, baseScanViewModel, z13, str2);
    }

    public static final Unit osx7Pl0E(LNd998w lNd998w, AttributeModel attributeModel, UserSpecific userSpecific, Long l10, XbU7b xbU7b, Activity activity, BaseScanViewModel baseScanViewModel, boolean z10, String str, Activity it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        eLbhX59K(eszJ2B0a, lNd998w.eLbhX59K(), false, l10, attributeModel.getIsScanOnly(), userSpecific.getIsFragmentEnable(), xbU7b, activity, baseScanViewModel, z10, str, 2, null);
        if (baseScanViewModel != null) {
            baseScanViewModel.pRC4y();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void zDWsfFRp(Activity activity, BaseScanViewModel baseScanViewModel, XbU7b qrOperation, AttributeModel attributeModel, UserSpecific userSpecific, String qrData, String str) {
        BaseScanViewModel baseScanViewModel2 = baseScanViewModel;
        Intrinsics.checkNotNullParameter(qrOperation, "qrOperation");
        Intrinsics.checkNotNullParameter(attributeModel, "attributeModel");
        Intrinsics.checkNotNullParameter(userSpecific, "userSpecific");
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        if (baseScanViewModel2 != null) {
            baseScanViewModel2.pYrsb();
            attributeModel.getIsH5();
            Objects.toString(qrOperation);
            if (attributeModel.getIsH5()) {
                Intent intent = new Intent();
                intent.putExtra("barCodeResult", qrData);
                if (activity != null) {
                    activity.setResult(-1, intent);
                }
                if (activity != null) {
                    activity.finish();
                }
            } else if (baseScanViewModel2.i8UtiT()) {
                if (qrOperation instanceof XbU7b.LNd998w) {
                    if (GTMLoader.pGHyP().mK94T("24DigitQrEnabled", true)) {
                        QrScanSessionLogger.getInstance().setTcacheTBackendStartTime();
                        baseScanViewModel.mdZSo(qrOperation);
                    } else if (activity != null) {
                        try {
                            String string = activity.getString(R.string.invalid_qr_legacy);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            baseScanViewModel2.rJZoEBN(null, string, activity instanceof FragmentActivity ? (FragmentActivity) activity : null);
                            Unit unit = Unit.INSTANCE;
                        } catch (Exception unused) {
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                } else if (qrOperation instanceof XbU7b.N1vNRFSd) {
                    baseScanViewModel2.gUh8W(activity instanceof FragmentActivity ? (FragmentActivity) activity : null);
                } else if (qrOperation instanceof XbU7b.RFQ3AA8) {
                    XbU7b.RFQ3AA8 rfq3aa8 = (XbU7b.RFQ3AA8) qrOperation;
                    rfq3aa8.ivfTYNl().aXYSYCVY();
                    rfq3aa8.ivfTYNl().eLbhX59K();
                    rfq3aa8.ivfTYNl().eszJ2B0a();
                    int iAXYSYCVY = rfq3aa8.ivfTYNl().aXYSYCVY();
                    if (iAXYSYCVY == 1) {
                        net.one97.paytm.scanner.QRHandler.AAnYcst aAnYcst = net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a;
                        boolean zEszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
                        long scannerOpenTime = net.one97.paytm.common.utils.LNd998w.getScannerOpenTime(activity);
                        String strCeTXybVl = MY3jR.ceTXybVl(MY3jR.uYRSwDm(rfq3aa8.ivfTYNl().eLbhX59K()));
                        Intrinsics.checkNotNullExpressionValue(strCeTXybVl, "retrieveHandler(...)");
                        aAnYcst.zDWsfFRp(zEszJ2B0a, "paytm_QR", scannerOpenTime, strCeTXybVl);
                        RiskInformationController.aXYSYCVY().ivfTYNl().setRequestType("QR All in One");
                        QrScanSessionLogger.getInstance().setTcacheTBackendStartTime();
                        eszJ2B0a.ivfTYNl(rfq3aa8.ivfTYNl(), rfq3aa8, qrOperation.eszJ2B0a(), attributeModel, userSpecific, userSpecific.getIsFragmentEnable(), activity, baseScanViewModel, true, str);
                    } else if (iAXYSYCVY == 2) {
                        boolean zMK94T = GTMLoader.pGHyP().mK94T(ScanPayGtmKeys.KEY_BFF_ENABLE, false);
                        boolean zMK94T2 = GTMLoader.pGHyP().mK94T(ScanPayGtmKeys.KEY_NON_ACC_POS_ENABLE, false);
                        if (zMK94T && zMK94T2) {
                            net.one97.paytm.scanner.QRHandler.AAnYcst aAnYcst2 = net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a;
                            boolean zEszJ2B0a2 = LksRT6.eszJ2B0a.eszJ2B0a();
                            long scannerOpenTime2 = net.one97.paytm.common.utils.LNd998w.getScannerOpenTime(activity);
                            String strCeTXybVl2 = MY3jR.ceTXybVl(MY3jR.uYRSwDm(rfq3aa8.ivfTYNl().eLbhX59K()));
                            Intrinsics.checkNotNullExpressionValue(strCeTXybVl2, "retrieveHandler(...)");
                            aAnYcst2.zDWsfFRp(zEszJ2B0a2, "Non_Acc_Paytm_QR", scannerOpenTime2, strCeTXybVl2);
                            QrScanSessionLogger.getInstance().setTcacheTBackendStartTime();
                            eszJ2B0a.ivfTYNl(rfq3aa8.ivfTYNl(), rfq3aa8, qrOperation.eszJ2B0a(), attributeModel, userSpecific, userSpecific.getIsFragmentEnable(), activity, baseScanViewModel, true, str);
                        } else {
                            baseScanViewModel2 = baseScanViewModel;
                            eszJ2B0a.dUI84(activity, baseScanViewModel2, rfq3aa8.ivfTYNl().eLbhX59K(), qrOperation.eszJ2B0a(), qrOperation.aXYSYCVY(), userSpecific, attributeModel, rfq3aa8, str);
                        }
                    } else if (iAXYSYCVY != 3) {
                        eszJ2B0a.dUI84(activity, baseScanViewModel2, rfq3aa8.ivfTYNl().eLbhX59K(), qrOperation.eszJ2B0a(), qrOperation.aXYSYCVY(), userSpecific, attributeModel, rfq3aa8, str);
                    } else {
                        baseScanViewModel2 = baseScanViewModel;
                        eszJ2B0a.dUI84(activity, baseScanViewModel2, rfq3aa8.ivfTYNl().eLbhX59K(), qrOperation.eszJ2B0a(), qrOperation.aXYSYCVY(), userSpecific, attributeModel, rfq3aa8, str);
                    }
                    baseScanViewModel2 = baseScanViewModel;
                } else {
                    if (qrOperation instanceof XbU7b.W7Cnq5) {
                        AfGFIA afGFIAVY04b = baseScanViewModel.vY04b();
                        if (afGFIAVY04b != null) {
                            afGFIAVY04b.postValue(new Pair(Boolean.TRUE, qrOperation));
                        }
                    } else if (qrOperation instanceof XbU7b.C1967XbU7b) {
                        AfGFIA afGFIAVY04b2 = baseScanViewModel.vY04b();
                        if (afGFIAVY04b2 != null) {
                            afGFIAVY04b2.postValue(new Pair(Boolean.TRUE, qrOperation));
                        }
                    } else if (qrOperation instanceof XbU7b.MY3jR) {
                        AAnYcst aAnYcst3 = eszJ2B0a;
                        XbU7b.MY3jR mY3jR = (XbU7b.MY3jR) qrOperation;
                        String strIvfTYNl = mY3jR.ivfTYNl();
                        if (strIvfTYNl == null) {
                            strIvfTYNl = "";
                        }
                        baseScanViewModel2 = baseScanViewModel;
                        aAnYcst3.dUI84(activity, baseScanViewModel2, strIvfTYNl, qrOperation.eszJ2B0a(), qrOperation.aXYSYCVY(), userSpecific, attributeModel, mY3jR, str);
                    }
                    baseScanViewModel2 = baseScanViewModel;
                }
            }
            baseScanViewModel2.aaT6EaG(false);
        }
    }

    public final void aXYSYCVY(String str, boolean z10, Long l10, boolean z11, boolean z12, XbU7b xbU7b, Activity activity, BaseScanViewModel baseScanViewModel, boolean z13, String str2) {
        BaseScanViewModel baseScanViewModel2;
        if (Ec.MY3jR.eszJ2B0a().openEAS(activity, str, baseScanViewModel != null ? baseScanViewModel.xaBTL6e() : false, Gyx10a.eszJ2B0a().eszJ2B0a(), z11, Gyx10a.eszJ2B0a().aXYSYCVY(), z10, z12, l10, z13, str2)) {
            baseScanViewModel2 = baseScanViewModel;
            if (baseScanViewModel2 != null) {
                baseScanViewModel2.zY0gbzI(xbU7b);
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", str);
            bundle.putBoolean("isGalleryScan", baseScanViewModel != null ? baseScanViewModel.xaBTL6e() : false);
            bundle.putBoolean("isProsperityQR", z10);
            Long lEszJ2B0a = Gyx10a.eszJ2B0a().eszJ2B0a();
            bundle.putLong("payClickTimeStamp", lEszJ2B0a != null ? lEszJ2B0a.longValue() : 0L);
            Long lAXYSYCVY = Gyx10a.eszJ2B0a().aXYSYCVY();
            bundle.putLong("scanSessionTime", lAXYSYCVY != null ? lAXYSYCVY.longValue() : 0L);
            bundle.putBoolean("isMidScan", z11);
            if (l10 != null) {
                bundle.putLong("scanTime", l10.longValue());
            }
            if (baseScanViewModel != null) {
                baseScanViewModel2 = baseScanViewModel;
                baseScanViewModel2.wsnPLH(activity instanceof FragmentActivity ? (FragmentActivity) activity : null, bundle, xbU7b, z13, str2);
            } else {
                baseScanViewModel2 = baseScanViewModel;
            }
        }
        if (baseScanViewModel2 != null) {
            baseScanViewModel2.pRC4y();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    public final void dUI84(Activity activity, BaseScanViewModel baseScanViewModel, String qrData, Long l10, boolean z10, UserSpecific userSpecific, AttributeModel attributeModel, XbU7b qrOperation, String str) {
        Object objM429constructorimpl;
        AfGFIA afGFIAUeK9oLv;
        AfGFIA afGFIAUeK9oLv2;
        AfGFIA afGFIAUeK9oLv3;
        String str2;
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        Intrinsics.checkNotNullParameter(userSpecific, "userSpecific");
        Intrinsics.checkNotNullParameter(attributeModel, "attributeModel");
        Intrinsics.checkNotNullParameter(qrOperation, "qrOperation");
        if (attributeModel.getIsH5()) {
            Intent intent = new Intent();
            intent.putExtra("barCodeResult", qrData);
            if (activity != null) {
                activity.setResult(-1, intent);
            }
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (attributeModel.getIsDeviceIdValidateOnly()) {
            Intent intent2 = new Intent();
            intent2.putExtra("BarCodeResult", qrData);
            if (activity != null) {
                activity.setResult(-1, intent2);
            }
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        net.one97.paytm.scanner.utils.MY3jR.oZ7qYn = true;
        String strCeTXybVl = MY3jR.ceTXybVl(MY3jR.uYRSwDm(qrData));
        if (Lx1jI.xtQACAHT(qrData)) {
            boolean zOyaOvpOs = MY3jR.oyaOvpOs(qrData);
            net.one97.paytm.scanner.QRHandler.AAnYcst aAnYcst = net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a;
            boolean zXaBTL6e = baseScanViewModel != null ? baseScanViewModel.xaBTL6e() : false;
            String strQLLw0g = MY3jR.qLLw0g(qrData, Boolean.valueOf(baseScanViewModel != null ? baseScanViewModel.lAA5v0F() : false));
            Intrinsics.checkNotNullExpressionValue(strQLLw0g, "getPulseLabelForPaytmQR(...)");
            long scannerOpenTime = net.one97.paytm.common.utils.LNd998w.getScannerOpenTime(activity);
            Intrinsics.checkNotNull(strCeTXybVl);
            aAnYcst.zDWsfFRp(zXaBTL6e, strQLLw0g, scannerOpenTime, strCeTXybVl);
            RiskInformationController.aXYSYCVY().ivfTYNl().setRequestType("QR 3rd party");
            boolean zN84TFkA9 = qrData.length() == 0 ? false : MY3jR.n84TFkA9(Uri.parse(qrData).getQueryParameter("pa"));
            boolean isScanOnly = attributeModel.getIsScanOnly();
            boolean z11 = false;
            boolean isFragmentEnable = userSpecific.getIsFragmentEnable();
            if (zOyaOvpOs) {
                z11 = true;
            } else {
                if ((baseScanViewModel != null ? baseScanViewModel.lAA5v0F() : false) && zN84TFkA9) {
                    z11 = true;
                }
            }
            eLbhX59K(this, qrData, false, l10, isScanOnly, isFragmentEnable, qrOperation, activity, baseScanViewModel, z11, str, 2, null);
            return;
        }
        QrScanSessionLogger.getInstance().recordTraceOnHawkeye(QrScanSessionLogger.ACTION_OTHERS);
        if (MY3jR.mK94T(qrData)) {
            Uri uri = Uri.parse(qrData);
            String path = uri.getPath();
            if (path != null) {
                String strSubstring = path.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                str2 = strSubstring;
            } else {
                str2 = null;
            }
            Ec.MY3jR.eszJ2B0a().handleDeepLink(activity, Ec.MY3jR.eszJ2B0a().getPayDeeplink(null, null, null, str2, null, null, null, true, true, null, uri.getQueryParameter("source"), true), null);
            return;
        }
        if (MY3jR.bsO5Vo(qrData)) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isGalleryScan", baseScanViewModel != null ? baseScanViewModel.xaBTL6e() : false);
            bundle.putBoolean("isFromScan", true);
            bundle.putBoolean(SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
            if (net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, activity, qrData, bundle, null, 8, null) || baseScanViewModel == null) {
                return;
            }
            baseScanViewModel.n40GqHTQ(qrData, activity);
            return;
        }
        if (Lx1jI.jcL6PiUV(qrData)) {
            if (baseScanViewModel != null) {
                String strDUI84 = MY3jR.dUI84(qrData);
                Intrinsics.checkNotNullExpressionValue(strDUI84, "getEmbedUrlDeeplink(...)");
                baseScanViewModel.n40GqHTQ(strDUI84, activity);
                return;
            }
            return;
        }
        if (Lx1jI.zqwV0(qrData) && !MY3jR.rJCQt16(qrData)) {
            if (!StringsKt.contains$default((CharSequence) qrData, (CharSequence) "edcpos", false, 2, (Object) null)) {
                MY3jR.gA0EO(qrData, activity);
                return;
            } else {
                if (activity != null) {
                    GU39Hcg.eszJ2B0a.zDWsfFRp(activity, qrData);
                    return;
                }
                return;
            }
        }
        if (MY3jR.jAM6dcNA(qrData)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(p454op.AAnYcst.zDWsfFRp().handleDeepLink(activity, MY3jR.z3luKc(qrData).toString(), new Bundle())));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
                HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
            }
            Result.m428boximpl(objM429constructorimpl);
            return;
        }
        if (Lx1jI.mbqfW(qrData)) {
            String strXtDvlagA = Lx1jI.xtDvlagA(qrData);
            Intrinsics.checkNotNullExpressionValue(strXtDvlagA, "getPlayStorePrefix(...)");
            String strReplace$default = StringsKt.replace$default(qrData, strXtDvlagA, "market://", false, 4, (Object) null);
            if (activity != null) {
                try {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strReplace$default)));
                    Unit unit = Unit.INSTANCE;
                    return;
                } catch (ActivityNotFoundException unused) {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(qrData)));
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
            }
            return;
        }
        if (Lx1jI.mnnFu(qrData)) {
            if (activity != null) {
                try {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(qrData)));
                    Unit unit3 = Unit.INSTANCE;
                    return;
                } catch (ActivityNotFoundException unused2) {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(StringsKt.replace$default(qrData, "market://", "https://play.google.com/store/apps/", false, 4, (Object) null))));
                    Unit unit4 = Unit.INSTANCE;
                    return;
                }
            }
            return;
        }
        if (p513qo.LNd998w.dUI84(qrData)) {
            if (baseScanViewModel != null && (afGFIAUeK9oLv3 = baseScanViewModel.ueK9oLv()) != null) {
                afGFIAUeK9oLv3.postValue(new Pair(2, qrData));
            }
            try {
                Ec.MY3jR.eszJ2B0a().isValidBharatQRCode(activity, qrData, baseScanViewModel != null ? baseScanViewModel.xaBTL6e() : false, Gyx10a.eszJ2B0a().eszJ2B0a(), attributeModel.getIsScanOnly(), Gyx10a.eszJ2B0a().aXYSYCVY(), 123, str);
                Unit unit5 = Unit.INSTANCE;
                return;
            } catch (Exception e10) {
                e10.toString();
                if (activity == null || baseScanViewModel == null) {
                    return;
                }
                String string = activity.getString(R.string.bhart_invalid_qr);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                baseScanViewModel.lJEvO((FragmentActivity) activity, string);
                Unit unit6 = Unit.INSTANCE;
                return;
            }
        }
        if (Ec.MY3jR.eszJ2B0a().isInStoreUrl(qrData)) {
            net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, activity, qrData, null, null, 8, null);
            return;
        }
        if (MY3jR.c1pvtY(qrData, attributeModel.getUpiInternationRegex())) {
            if (baseScanViewModel != null && (afGFIAUeK9oLv2 = baseScanViewModel.ueK9oLv()) != null) {
                afGFIAUeK9oLv2.postValue(new Pair(3, qrData));
            }
            aXYSYCVY(qrData, true, l10, attributeModel.getIsScanOnly(), userSpecific.getIsFragmentEnable(), qrOperation, activity, baseScanViewModel, false, str);
            return;
        }
        if (baseScanViewModel != null && (afGFIAUeK9oLv = baseScanViewModel.ueK9oLv()) != null) {
            afGFIAUeK9oLv.postValue(new Pair(2, qrData));
        }
        if (baseScanViewModel != null) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            baseScanViewModel.nTsRtF9(qrData, (FragmentActivity) activity, attributeModel.getIsScanOnly());
        }
    }

    public final void ivfTYNl(final LNd998w lNd998w, final XbU7b xbU7b, final Long l10, final AttributeModel attributeModel, final UserSpecific userSpecific, boolean z10, final Activity activity, final BaseScanViewModel baseScanViewModel, final boolean z11, final String str) {
        if (baseScanViewModel != null) {
            baseScanViewModel.lRish(lNd998w.eLbhX59K());
        }
        p454op.AAnYcst.uYRSwDm(activity, new Function1() { // from class: ld.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AAnYcst.osx7Pl0E(lNd998w, attributeModel, userSpecific, l10, xbU7b, activity, baseScanViewModel, z11, str, (Activity) obj);
            }
        });
    }
}
