package net.one97.paytm.scanner.fastscan.delegates;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scanner.models.AttributeModel;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.models.UserSpecific;
import net.one97.paytm.scannpay.R;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class SFMiYa {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Z0.W7Cnq5 {
        public AAnYcst(p065c1.LNd998w lNd998w, FragmentActivity fragmentActivity) {
            super(fragmentActivity, lNd998w);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFMiYa.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseScanViewModel baseScanViewModelYx4qN1St = SFMiYa.this.eszJ2B0a.yx4qN1St();
            if (baseScanViewModelYx4qN1St != null) {
                baseScanViewModelYx4qN1St.resetAndCleanupOldScannerData();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SFMiYa(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    public static final Unit bsO5Vo(SFMiYa sFMiYa) {
        BaseScanViewModel baseScanViewModelYx4qN1St = sFMiYa.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null) {
            baseScanViewModelYx4qN1St.resetAndCleanupOldScannerData();
        }
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(SFMiYa sFMiYa) {
        BaseScanViewModel baseScanViewModelYx4qN1St = sFMiYa.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null) {
            baseScanViewModelYx4qN1St.resetScanner();
        }
        return Unit.INSTANCE;
    }

    public static final void oyaOvpOs(SFMiYa sFMiYa, p065c1.LNd998w lNd998w, Z0.W7Cnq5 w7Cnq5, Lc.RFQ3AA8 rfq3aa8, View view) {
        Intrinsics.checkNotNull(lNd998w);
        sFMiYa.rjljd6i(lNd998w, w7Cnq5);
        rfq3aa8.dismiss();
    }

    public static final void qLLw0g(SFMiYa sFMiYa) {
        TextView textViewEImdmIyv;
        ScanViewDelegate scanViewDelegateZLvhw = sFMiYa.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw == null || (textViewEImdmIyv = scanViewDelegateZLvhw.eImdmIyv()) == null) {
            return;
        }
        textViewEImdmIyv.setVisibility(8);
    }

    public static final void rtsRj(SFMiYa sFMiYa, Z0.W7Cnq5 w7Cnq5, String str, Lc.RFQ3AA8 rfq3aa8, View view) {
        net.one97.paytm.scanner.fastscan.AXWzg4r aXWzg4r = sFMiYa.eszJ2B0a;
        String strIvfTYNl = w7Cnq5.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getMobileNumber(...)");
        aXWzg4r.uwVTjyq(strIvfTYNl, str);
        rfq3aa8.dismiss();
    }

    public static final void uTIfLNK0(SFMiYa sFMiYa) {
        TextView textViewEImdmIyv;
        ScanViewDelegate scanViewDelegateZLvhw = sFMiYa.eszJ2B0a.zLvhw();
        if (scanViewDelegateZLvhw != null && (textViewEImdmIyv = scanViewDelegateZLvhw.eImdmIyv()) != null) {
            textViewEImdmIyv.setVisibility(0);
        }
        QrScanSessionLogger.setIsAlignTextShown(true);
        net.one97.paytm.scanner.fastscan.AXWzg4r aXWzg4r = sFMiYa.eszJ2B0a;
        aXWzg4r.dxmdhl6("offline_payments_1", "align_qr_text_shown", "", "", aXWzg4r.catQJwg(), "scanning_QR");
        if (sFMiYa.eszJ2B0a.pI1P8L2()) {
            QrScanSessionLogger.getInstance().sendErrorCaseHawkeye();
        }
    }

    public final void eImdmIyv() {
        try {
            Result.Companion companion = Result.INSTANCE;
            androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.eszJ2B0a.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            Result.m429constructorimpl(kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void jAM6dcNA(com.google.zxing.VI3TfJlk result) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(result, "result");
        final p065c1.LNd998w lNd998wRjljd6i = new p065c1.ZKBAd().rjljd6i(result);
        final String str = (lNd998wRjljd6i.q1ORKN() == null || lNd998wRjljd6i.q1ORKN().length <= 0) ? "" : lNd998wRjljd6i.q1ORKN()[0];
        try {
            Intrinsics.checkNotNull(lNd998wRjljd6i);
            final Z0.W7Cnq5 w7Cnq5UYRSwDm = uYRSwDm(lNd998wRjljd6i);
            if (w7Cnq5UYRSwDm == null) {
                return;
            }
            String strIvfTYNl = w7Cnq5UYRSwDm.ivfTYNl();
            final Lc.RFQ3AA8 rfq3aa8 = new Lc.RFQ3AA8();
            rfq3aa8.kizXFy("");
            rfq3aa8.mEx3H();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.eszJ2B0a.getString(R.string.v_card_received);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            rfq3aa8.oBgel(str2);
            rfq3aa8.setCancelable(true);
            if (!TextUtils.isEmpty(strIvfTYNl) && p497q7.Lx1jI.xh7Miikf(strIvfTYNl, this.eszJ2B0a.getActivity(), false)) {
                String string2 = this.eszJ2B0a.getResources().getString(R.string.send_money);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                rfq3aa8.ncaY0ovd(string2, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.JQAVH
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SFMiYa.rtsRj(this.njNibPNp, w7Cnq5UYRSwDm, str, rfq3aa8, view);
                    }
                });
            }
            String string3 = this.eszJ2B0a.getResources().getString(R.string.button_add_contact);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            rfq3aa8.tGEOvI2(string3, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFMiYa.oyaOvpOs(this.njNibPNp, lNd998wRjljd6i, w7Cnq5UYRSwDm, rfq3aa8, view);
                }
            });
            rfq3aa8.zQo6G(new Function0() { // from class: net.one97.paytm.scanner.fastscan.delegates.Bv3FS
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SFMiYa.n84TFkA9(this.njNibPNp);
                }
            });
            p454op.AAnYcst.zPJpxWz(rfq3aa8, new Function0() { // from class: net.one97.paytm.scanner.fastscan.delegates.VVpVRy
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SFMiYa.bsO5Vo(this.njNibPNp);
                }
            });
            FragmentActivity activity = this.eszJ2B0a.getActivity();
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
                return;
            }
            rfq3aa8.show(supportFragmentManager, "vCardDialog");
        } catch (Exception unused) {
        }
    }

    public final M6.LNd998w.RFQ3AA8 mTWLV() {
        if (!this.eszJ2B0a.k3ZBqHt3()) {
            return M6.LNd998w.RFQ3AA8.QR_CODE;
        }
        int iO5jRF = this.eszJ2B0a.o5jRF();
        if (iO5jRF == 1) {
            return M6.LNd998w.RFQ3AA8.QR_CODE;
        }
        if (iO5jRF == 2) {
            return M6.LNd998w.RFQ3AA8.BARCODE_1D;
        }
        if (iO5jRF != 3) {
            return iO5jRF != 4 ? M6.LNd998w.RFQ3AA8.QR_CODE : M6.LNd998w.RFQ3AA8.ALL;
        }
        return M6.LNd998w.RFQ3AA8.BARCODE_2D;
    }

    public final Runnable q1ORKN() {
        return new Runnable() { // from class: net.one97.paytm.scanner.fastscan.delegates.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                SFMiYa.uTIfLNK0(this.njNibPNp);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    public final void rJCQt16(net.one97.paytm.scanner.QRHandler.XbU7b it2, String qrCode, boolean z10) {
        boolean z11;
        Context applicationContext;
        BaseScanViewModel baseScanViewModelYx4qN1St;
        Intrinsics.checkNotNullParameter(it2, "it");
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        BaseScanViewModel baseScanViewModelYx4qN1St2 = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St2 != null) {
            baseScanViewModelYx4qN1St2.m8rcW6(qrCode);
        }
        if (this.eszJ2B0a.gPR8wSDL().getIsFragmentEnable()) {
            z11 = true;
            if (!it2.aXYSYCVY() && ((baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St()) == null || !baseScanViewModelYx4qN1St.xaBTL6e())) {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        AttributeModel attributeModel = new AttributeModel(this.eszJ2B0a.gPR8wSDL().getHomePageItem(), this.eszJ2B0a.gPR8wSDL().getIsDeviceIdValidateOnly(), this.eszJ2B0a.gPR8wSDL().getIsFromH5(), this.eszJ2B0a.gPR8wSDL().getIsScanOnly(), this.eszJ2B0a.gPR8wSDL().getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.DISMISS_KEYBOARD_ON_PAY java.lang.String(), this.eszJ2B0a.gqSXcI(), this.eszJ2B0a.gPR8wSDL().getUpiInternationalRegex());
        UserSpecific userSpecific = new UserSpecific(z11, this.eszJ2B0a.gPR8wSDL().getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.IS_UPI_ONLY_USER java.lang.String());
        FragmentActivity activity = this.eszJ2B0a.getActivity();
        if (activity == null || (applicationContext = activity.getApplicationContext()) == null) {
            return;
        }
        Ec.MY3jR.eszJ2B0a().invokeController(this.eszJ2B0a.getActivity(), this.eszJ2B0a.yx4qN1St(), it2, attributeModel, userSpecific, qrCode, yxejkub(applicationContext, this.eszJ2B0a.gPR8wSDL().getUthMedium(), qrCode));
    }

    public final void rjljd6i(p065c1.LNd998w vCard, Z0.W7Cnq5 resultHandler) {
        Intrinsics.checkNotNullParameter(vCard, "vCard");
        Intrinsics.checkNotNullParameter(resultHandler, "resultHandler");
        String[] strArrOsx7Pl0E = vCard.osx7Pl0E();
        String str = (strArrOsx7Pl0E == null || strArrOsx7Pl0E.length < 1) ? null : strArrOsx7Pl0E[0];
        String[] strArrIvfTYNl = vCard.ivfTYNl();
        String str2 = (strArrIvfTYNl == null || strArrIvfTYNl.length < 1) ? null : strArrIvfTYNl[0];
        String[] strArrZPJpxWz = vCard.zPJpxWz();
        try {
            resultHandler.eszJ2B0a(vCard.q1ORKN(), vCard.uTIfLNK0(), vCard.jAM6dcNA(), vCard.mTWLV(), vCard.rJCQt16(), vCard.rjljd6i(), vCard.oZ7qYn(), vCard.uYRSwDm(), vCard.qLLw0g(), str, str2, vCard.yxejkub(), vCard.rtsRj(), vCard.oyaOvpOs(), vCard.dUI84(), (strArrZPJpxWz == null || strArrZPJpxWz.length >= 2) ? strArrZPJpxWz : null);
        } catch (Exception unused) {
        }
    }

    public final void sMxPLer() {
        androidx.lifecycle.AfGFIA afGFIAVY04b;
        BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St == null || (afGFIAVY04b = baseScanViewModelYx4qN1St.vY04b()) == null) {
            return;
        }
        afGFIAVY04b.observe(this.eszJ2B0a.getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.scanner.fastscan.delegates.HicDZW
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SFMiYa.c1pvtY(this.njNibPNp, (Pair) obj);
            }
        });
    }

    public final Z0.W7Cnq5 uYRSwDm(p065c1.LNd998w vCard) {
        Intrinsics.checkNotNullParameter(vCard, "vCard");
        return new AAnYcst(vCard, this.eszJ2B0a.requireActivity());
    }

    public final String yxejkub(Context context, String str, String qrData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        try {
            String stringFromGTM = Ec.MY3jR.eszJ2B0a().getStringFromGTM("isPaytmQRForScanKey4_5");
            if (stringFromGTM == null) {
                stringFromGTM = "(.+@pty|ptys|ptyes|ptaxis|pthdfc|ptsbi)$";
            }
            net.one97.paytm.scanner.utils.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.scanner.utils.Jg4Z0Io9.eszJ2B0a;
            return jg4Z0Io9.aXYSYCVY(context, str, jg4Z0Io9.osx7Pl0E(stringFromGTM, qrData));
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    public final Runnable zPJpxWz() {
        return new Runnable() { // from class: net.one97.paytm.scanner.fastscan.delegates.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                SFMiYa.qLLw0g(this.njNibPNp);
            }
        };
    }

    public static final void c1pvtY(SFMiYa sFMiYa, Pair pair) {
        BaseScanViewModel baseScanViewModelYx4qN1St;
        net.one97.paytm.scanner.QRHandler.XbU7b xbU7b = (net.one97.paytm.scanner.QRHandler.XbU7b) pair.getSecond();
        if (xbU7b instanceof net.one97.paytm.scanner.QRHandler.XbU7b.RFQ3AA8) {
            if (sFMiYa.eszJ2B0a.gPR8wSDL().getIsFragmentEnable() && (((net.one97.paytm.scanner.QRHandler.XbU7b) pair.getSecond()).aXYSYCVY() || ((baseScanViewModelYx4qN1St = sFMiYa.eszJ2B0a.yx4qN1St()) != null && baseScanViewModelYx4qN1St.xaBTL6e()))) {
                sFMiYa.eszJ2B0a.gPR8wSDL().m9CVKvQy(false);
            }
            sFMiYa.eszJ2B0a.gPR8wSDL().wbdsoq(null);
            return;
        }
        if (xbU7b instanceof net.one97.paytm.scanner.QRHandler.XbU7b.LNd998w) {
            Object second = pair.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type net.one97.paytm.scanner.QRHandler.QROperation.RequestQrInfoOperation");
            net.one97.paytm.scanner.QRHandler.XbU7b.LNd998w lNd998w = (net.one97.paytm.scanner.QRHandler.XbU7b.LNd998w) second;
            BaseScanViewModel baseScanViewModelYx4qN1St2 = sFMiYa.eszJ2B0a.yx4qN1St();
            if (baseScanViewModelYx4qN1St2 != null) {
                baseScanViewModelYx4qN1St2.dQccS3(lNd998w.ivfTYNl(), sFMiYa.eszJ2B0a.qxaeMne0(), lNd998w.aXYSYCVY(), lNd998w.osx7Pl0E(), lNd998w.eszJ2B0a(), sFMiYa.eszJ2B0a.getActivity(), sFMiYa.eszJ2B0a.gPR8wSDL().getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.IS_UPI_ONLY_USER java.lang.String(), sFMiYa.eszJ2B0a.gPR8wSDL().getNet.one97.paytm.scanner.utils.ScanNPayPaymentsConstants.DISMISS_KEYBOARD_ON_PAY java.lang.String(), sFMiYa.eszJ2B0a.oUtADv(), sFMiYa.eszJ2B0a.gqSXcI(), sFMiYa.eszJ2B0a.gPR8wSDL().getHomePageItem(), sFMiYa.eszJ2B0a.gPR8wSDL().getIsFragmentEnable(), sFMiYa.eszJ2B0a.l9JoL());
                return;
            }
            return;
        }
        if (xbU7b instanceof net.one97.paytm.scanner.QRHandler.XbU7b.W7Cnq5) {
            net.one97.paytm.scanner.fastscan.AXWzg4r aXWzg4r = sFMiYa.eszJ2B0a;
            Object second2 = pair.getSecond();
            Intrinsics.checkNotNull(second2, unxpZGuGQEiNMG.QwckDgFZFYrlxUf);
            aXWzg4r.gQPRgpV(((net.one97.paytm.scanner.QRHandler.XbU7b.W7Cnq5) second2).ivfTYNl());
            return;
        }
        if (xbU7b instanceof net.one97.paytm.scanner.QRHandler.XbU7b.C1967XbU7b) {
            RiskInformationController.aXYSYCVY().ivfTYNl().setMode(p497q7.SFMiYa.NON_PAYTM_CODE);
            Object second3 = pair.getSecond();
            Intrinsics.checkNotNull(second3, "null cannot be cast to non-null type net.one97.paytm.scanner.QRHandler.QROperation.VCardDetectedOperation");
            sFMiYa.jAM6dcNA(((net.one97.paytm.scanner.QRHandler.XbU7b.C1967XbU7b) second3).ivfTYNl());
        }
    }
}
