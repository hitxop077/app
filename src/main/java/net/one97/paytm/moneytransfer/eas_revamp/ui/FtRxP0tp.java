package net.one97.paytm.moneytransfer.eas_revamp.ui;

import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas_revamp.components.HUx1xD;
import net.one97.paytm.moneytransfer.eas_revamp.components.IY86dI;
import net.one97.paytm.moneytransfer.eas_revamp.models.ui.EduWidgetUIModel;
import net.one97.paytm.moneytransfer.eas_revamp.viewmodel.EasComposeVM;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentSheetLabel;
import net.one97.paytm.pluginupi.common.model.transaction.PromoOfferInfo;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.storefront.utils.SFConstants;
import p028ap.ScreenLogoConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R2\u00107\u001a\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 03j\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 `48\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010@\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006C²\u0006\f\u0010B\u001a\u00020A8\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas_revamp/ui/FtRxP0tp;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onResume", "zECWbFJ", "", "oBgel", "()Ljava/lang/String;", "LUe/AAnYcst;", "njNibPNp", "LUe/AAnYcst;", "tGEOvI2", "()LUe/AAnYcst;", "setMtViewModelFactory", "(LUe/AAnYcst;)V", "mtViewModelFactory", "Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/EasComposeVM;", "vo5p9AUA", "Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/EasComposeVM;", "zQo6G", "()Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/EasComposeVM;", "ncaY0ovd", "(Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/EasComposeVM;)V", "viewModel", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "gmzPK", "Ljava/util/HashMap;", "offersPromoFiredMap", "LJe/RFQ3AA8;", "zYD7SXW6", "LJe/RFQ3AA8;", "shimmerTimer", "xINpNt2d", "bottomSheetSettledTimer", "fdmP9GD", "Landroid/view/View;", "composeView", "Lkf/MY3jR$LNd998w;", "easState", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FtRxP0tp extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public View composeView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Ue.AAnYcst mtViewModelFactory;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public EasComposeVM viewModel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public HashMap offersPromoFiredMap = new HashMap();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Je.RFQ3AA8 shimmerTimer = new Je.RFQ3AA8();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Je.RFQ3AA8 bottomSheetSettledTimer = new Je.RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ ComposeView vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.ui.FtRxP0tp$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1664MY3jR implements Function2 {
            public final /* synthetic */ FtRxP0tp njNibPNp;
            public final /* synthetic */ ComposeView vo5p9AUA;

            /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.ui.FtRxP0tp$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1665MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ QwG7ExJ $easState$delegate;
                int label;
                final /* synthetic */ FtRxP0tp this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1665MY3jR(FtRxP0tp ftRxP0tp, QwG7ExJ qwG7ExJ, Continuation<? super C1665MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = ftRxP0tp;
                    this.$easState$delegate = qwG7ExJ;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1665MY3jR(this.this$0, this.$easState$delegate, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (!C1664MY3jR.mTWLV(this.$easState$delegate).jAM6dcNA().isEmpty()) {
                        this.this$0.zQo6G().ovlLw(C1664MY3jR.mTWLV(this.$easState$delegate).uYRSwDm());
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1665MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public C1664MY3jR(FtRxP0tp ftRxP0tp, ComposeView composeView) {
                this.njNibPNp = ftRxP0tp;
                this.vo5p9AUA = composeView;
            }

            public static final Unit bsO5Vo(FtRxP0tp ftRxP0tp, p291jf.HicDZW instrumentItem) {
                Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
                ftRxP0tp.zQo6G().mMP995(instrumentItem);
                return Unit.INSTANCE;
            }

            public static final Unit c1pvtY(FtRxP0tp ftRxP0tp) {
                ftRxP0tp.zQo6G().vOPeUOp(net.one97.paytm.moneytransfer.eas_revamp.autoclick.MY3jR.STOP_CTA);
                return Unit.INSTANCE;
            }

            public static final Unit eImdmIyv(FtRxP0tp ftRxP0tp) {
                ftRxP0tp.zQo6G().vOPeUOp(net.one97.paytm.moneytransfer.eas_revamp.autoclick.MY3jR.SHEET_TAPPED);
                return Unit.INSTANCE;
            }

            public static final Unit eTQUrp(FtRxP0tp ftRxP0tp, p291jf.VI3TfJlk uiStyle, p291jf.HicDZW instrumentItem) {
                Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
                Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
                ftRxP0tp.zQo6G().cVvgdo(uiStyle, instrumentItem);
                return Unit.INSTANCE;
            }

            public static final Unit jAM6dcNA(FtRxP0tp ftRxP0tp, boolean z10) {
                ftRxP0tp.zQo6G().x1WJE9FH(z10);
                return Unit.INSTANCE;
            }

            public static final kf.MY3jR.LNd998w mTWLV(QwG7ExJ qwG7ExJ) {
                return (kf.MY3jR.LNd998w) qwG7ExJ.getValue();
            }

            public static final Unit n84TFkA9(FtRxP0tp ftRxP0tp, p291jf.HicDZW instrumentItem) {
                Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
                ftRxP0tp.zQo6G().jLPNJQ(instrumentItem);
                return Unit.INSTANCE;
            }

            public static final Unit nyeBEo(FtRxP0tp ftRxP0tp) {
                p138ef.LNd998w analytics = ftRxP0tp.zQo6G().getAnalytics();
                if (analytics != null) {
                    analytics.eTQUrp(ftRxP0tp.zQo6G().pz7TsV(), ftRxP0tp.oBgel());
                }
                ftRxP0tp.zQo6G().ueK9oLv(p322kf.MY3jR.AbstractC1491MY3jR.GU39Hcg.eszJ2B0a);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
            public static final Unit oyaOvpOs(FtRxP0tp ftRxP0tp, p291jf.HicDZW instrumentItem) {
                Map sourceInstruments;
                PaymentInstrumentItem paymentInstrumentItem;
                net.one97.paytm.pluginupi.common.model.transaction.Gyx10a gyx10aAXYSYCVY;
                String statusLabel;
                String strELbhX59K;
                String statusLabel2;
                String displayText;
                LinkedHashMap promoOfferInfo;
                net.one97.paytm.pluginupi.common.model.transaction.Gyx10a gyx10aAXYSYCVY2;
                net.one97.paytm.pluginupi.common.model.transaction.Gyx10a gyx10aAXYSYCVY3;
                Intrinsics.checkNotNullParameter(instrumentItem, "instrumentItem");
                InstrumentData instrumentData = ftRxP0tp.zQo6G().pz7TsV().getInstrumentData();
                if (instrumentData != null && (sourceInstruments = instrumentData.getSourceInstruments()) != null && (paymentInstrumentItem = (PaymentInstrumentItem) sourceInstruments.get(instrumentItem.osx7Pl0E())) != null) {
                    Object obj = ftRxP0tp.offersPromoFiredMap.get(instrumentItem.osx7Pl0E());
                    p291jf.Bv3FS bv3FSQ1ORKN = instrumentItem.q1ORKN();
                    if (!Intrinsics.areEqual(obj, (bv3FSQ1ORKN == null || (gyx10aAXYSYCVY3 = bv3FSQ1ORKN.aXYSYCVY()) == null) ? null : gyx10aAXYSYCVY3.getStatusLabel(true))) {
                        p138ef.LNd998w analytics = ftRxP0tp.zQo6G().getAnalytics();
                        String str = "";
                        if (analytics != null) {
                            p291jf.Bv3FS bv3FSQ1ORKN2 = instrumentItem.q1ORKN();
                            if (bv3FSQ1ORKN2 == null || (strELbhX59K = bv3FSQ1ORKN2.eLbhX59K()) == null) {
                                strELbhX59K = "";
                            }
                            p291jf.Bv3FS bv3FSQ1ORKN3 = instrumentItem.q1ORKN();
                            if (bv3FSQ1ORKN3 == null || (gyx10aAXYSYCVY2 = bv3FSQ1ORKN3.aXYSYCVY()) == null || (statusLabel2 = gyx10aAXYSYCVY2.getStatusLabel(true)) == null) {
                                statusLabel2 = "";
                            }
                            p291jf.Bv3FS bv3FSQ1ORKN4 = instrumentItem.q1ORKN();
                            String strEszJ2B0a = bv3FSQ1ORKN4 != null ? bv3FSQ1ORKN4.eszJ2B0a() : null;
                            p291jf.Bv3FS bv3FSQ1ORKN5 = instrumentItem.q1ORKN();
                            String strELbhX59K2 = bv3FSQ1ORKN5 != null ? bv3FSQ1ORKN5.eLbhX59K() : null;
                            PaymentData paymentData = ftRxP0tp.zQo6G().pz7TsV().getPaymentData();
                            if (paymentData == null || (promoOfferInfo = paymentData.getPromoOfferInfo()) == null) {
                                displayText = null;
                            } else {
                                p291jf.Bv3FS bv3FSQ1ORKN6 = instrumentItem.q1ORKN();
                                PromoOfferInfo promoOfferInfo2 = (PromoOfferInfo) promoOfferInfo.get(bv3FSQ1ORKN6 != null ? bv3FSQ1ORKN6.eszJ2B0a() : null);
                                if (promoOfferInfo2 != null) {
                                    displayText = promoOfferInfo2.getDisplayText();
                                } else {
                                    displayText = null;
                                }
                            }
                            analytics.aB0u11(paymentInstrumentItem, strELbhX59K, statusLabel2, strEszJ2B0a, StringsKt.equals$default(strELbhX59K2, displayText, false, 2, null));
                        }
                        HashMap map = ftRxP0tp.offersPromoFiredMap;
                        String strOsx7Pl0E = instrumentItem.osx7Pl0E();
                        p291jf.Bv3FS bv3FSQ1ORKN7 = instrumentItem.q1ORKN();
                        if (bv3FSQ1ORKN7 != null && (gyx10aAXYSYCVY = bv3FSQ1ORKN7.aXYSYCVY()) != null && (statusLabel = gyx10aAXYSYCVY.getStatusLabel(true)) != null) {
                            str = statusLabel;
                        }
                        map.put(strOsx7Pl0E, str);
                    }
                }
                return Unit.INSTANCE;
            }

            public static final Unit rJCQt16(FtRxP0tp ftRxP0tp, p291jf.HicDZW it2) {
                Map sourceInstruments;
                PaymentInstrumentItem paymentInstrumentItem;
                p138ef.LNd998w analytics;
                Intrinsics.checkNotNullParameter(it2, "it");
                InstrumentData instrumentData = ftRxP0tp.zQo6G().pz7TsV().getInstrumentData();
                if (instrumentData != null && (sourceInstruments = instrumentData.getSourceInstruments()) != null && (paymentInstrumentItem = (PaymentInstrumentItem) sourceInstruments.get(it2.osx7Pl0E())) != null && (analytics = ftRxP0tp.zQo6G().getAnalytics()) != null) {
                    analytics.oyaOvpOs(paymentInstrumentItem);
                }
                net.one97.paytm.upi.GMtmhHQ gMtmhHQIvfTYNl = net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl();
                FragmentActivity activity = ftRxP0tp.getActivity();
                p291jf.Lx1jI lx1jIRjljd6i = it2.rjljd6i();
                gMtmhHQIvfTYNl.egsKh(activity, lx1jIRjljd6i != null ? lx1jIRjljd6i.aXYSYCVY() : null);
                return Unit.INSTANCE;
            }

            public static final EduWidgetUIModel rtsRj(FtRxP0tp ftRxP0tp, InstrumentSheetLabel instrumentSheetLabel, Pair icon, Pair background) {
                Intrinsics.checkNotNullParameter(instrumentSheetLabel, "instrumentSheetLabel");
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(background, "background");
                return EasComposeVM.c7h0nDNJ(ftRxP0tp.zQo6G(), true, instrumentSheetLabel, icon, background, null, 16, null);
            }

            public static final Unit sMxPLer(FtRxP0tp ftRxP0tp) {
                ftRxP0tp.shimmerTimer.zDWsfFRp();
                p138ef.LNd998w analytics = ftRxP0tp.zQo6G().getAnalytics();
                if (analytics != null) {
                    analytics.xAepMXB(ftRxP0tp.zQo6G().pz7TsV(), ftRxP0tp.oBgel());
                }
                return Unit.INSTANCE;
            }

            public static final Unit wtGiK9b(FtRxP0tp ftRxP0tp, ComposeView composeView, p291jf.HicDZW clickedItem, List disabledItems) {
                Intrinsics.checkNotNullParameter(clickedItem, "clickedItem");
                Intrinsics.checkNotNullParameter(disabledItems, "disabledItems");
                EasComposeVM easComposeVMZQo6G = ftRxP0tp.zQo6G();
                Context context = composeView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                easComposeVMZQo6G.xcLzV(context, clickedItem, disabledItems);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                yxejkub((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:71:0x02a1  */
            /* JADX WARN: Code duplicated, block: B:74:0x02ac  */
            /* JADX WARN: Code duplicated, block: B:78:0x02d1  */
            /* JADX WARN: Code duplicated, block: B:80:0x02d9  */
            /* JADX WARN: Code duplicated, block: B:83:0x02fa  */
            /* JADX WARN: Code duplicated, block: B:85:0x0302  */
            /* JADX WARN: Code duplicated, block: B:88:0x032e  */
            /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
            public final void yxejkub(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Function1 function1;
                boolean zANB31q;
                Object objSgXstV;
                Function2 function2;
                boolean zANB31q2;
                final FtRxP0tp ftRxP0tp;
                Object objSgXstV2;
                boolean zANB31q3;
                final FtRxP0tp ftRxP0tp2;
                Object objSgXstV3;
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-716652959, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.ui.InstrumentComposeBSFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (InstrumentComposeBSFragment.kt:103)");
                }
                QwG7ExJ qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(this.njNibPNp.zQo6G().mdZSo(), null, null, null, sFMiYa, 0, 7);
                Integer numValueOf = Integer.valueOf(mTWLV(qwG7ExJELbhX59K).jAM6dcNA().size());
                Boolean boolValueOf = Boolean.valueOf(mTWLV(qwG7ExJELbhX59K).uYRSwDm());
                sFMiYa.rJCQt16(801666083);
                boolean zMTWLV = sFMiYa.mTWLV(qwG7ExJELbhX59K) | sFMiYa.aNB31q(this.njNibPNp);
                FtRxP0tp ftRxP0tp3 = this.njNibPNp;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new C1665MY3jR(ftRxP0tp3, qwG7ExJELbhX59K, null);
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(numValueOf, boolValueOf, (Function2) objSgXstV4, sFMiYa, 0);
                kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uMdZSo = this.njNibPNp.zQo6G().mdZSo();
                UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
                Pair pair = new Pair(Boolean.valueOf(mY3jR.q1ORKN().mC2esWGU()), p078cf.GU39Hcg.eszJ2B0a.oZ7qYn(mY3jR.q1ORKN().s7zrvy2V()));
                boolean zFhuc3 = mY3jR.q1ORKN().fhuc3();
                net.one97.paytm.upi.common.util.U080F u080f = net.one97.paytm.upi.common.util.U080F.eszJ2B0a;
                Context context = this.vo5p9AUA.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ScreenLogoConfig screenLogoConfigOZ7qYn = u080f.oZ7qYn("eas_bottomsheet", context);
                kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uQuq9gmL = this.njNibPNp.zQo6G().quq9gmL();
                sFMiYa.rJCQt16(801687662);
                boolean zANB31q4 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp4 = this.njNibPNp;
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.ZQB7k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.MY3jR.C1664MY3jR.mK94T(ftRxP0tp4, (p291jf.HicDZW) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV5);
                }
                Function1 function3 = (Function1) objSgXstV5;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801708482);
                boolean zANB31q5 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp5 = this.njNibPNp;
                Object objSgXstV6 = sFMiYa.sgXstV();
                if (zANB31q5 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.TPlO3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FtRxP0tp.MY3jR.C1664MY3jR.eTQUrp(ftRxP0tp5, (p291jf.VI3TfJlk) obj, (p291jf.HicDZW) obj2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV6);
                }
                Function2 function4 = (Function2) objSgXstV6;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801718280);
                boolean zANB31q6 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp6 = this.njNibPNp;
                Object objSgXstV7 = sFMiYa.sgXstV();
                if (zANB31q6 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Q5YIo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FtRxP0tp.MY3jR.C1664MY3jR.nyeBEo(ftRxP0tp6);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV7);
                }
                Function0 function0 = (Function0) objSgXstV7;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801736053);
                boolean zANB31q7 = sFMiYa.aNB31q(this.njNibPNp) | sFMiYa.aNB31q(this.vo5p9AUA);
                final FtRxP0tp ftRxP0tp7 = this.njNibPNp;
                final ComposeView composeView = this.vo5p9AUA;
                Object objSgXstV8 = sFMiYa.sgXstV();
                if (zANB31q7 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV8 = new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.CuakH3s9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FtRxP0tp.MY3jR.C1664MY3jR.wtGiK9b(ftRxP0tp7, composeView, (p291jf.HicDZW) obj, (List) obj2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV8);
                }
                Function2 function5 = (Function2) objSgXstV8;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801742562);
                boolean zANB31q8 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp8 = this.njNibPNp;
                Object objSgXstV9 = sFMiYa.sgXstV();
                if (zANB31q8 || objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.MY3jR.C1664MY3jR.rJCQt16(ftRxP0tp8, (p291jf.HicDZW) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV9);
                }
                Function1 function6 = (Function1) objSgXstV9;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801759193);
                boolean zANB31q9 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp9 = this.njNibPNp;
                Object objSgXstV10 = sFMiYa.sgXstV();
                if (zANB31q9 || objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.MY3jR.C1664MY3jR.jAM6dcNA(ftRxP0tp9, ((Boolean) obj).booleanValue());
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV10);
                }
                Function1 function7 = (Function1) objSgXstV10;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801763846);
                boolean zANB31q10 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp10 = this.njNibPNp;
                Object objSgXstV11 = sFMiYa.sgXstV();
                if (zANB31q10 || objSgXstV11 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV11 = new Function3() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.KpPYc30
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return FtRxP0tp.MY3jR.C1664MY3jR.rtsRj(ftRxP0tp10, (InstrumentSheetLabel) obj, (Pair) obj2, (Pair) obj3);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV11);
                }
                Function3 function8 = (Function3) objSgXstV11;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801790746);
                boolean zANB31q11 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp11 = this.njNibPNp;
                Object objSgXstV12 = sFMiYa.sgXstV();
                if (zANB31q11 || objSgXstV12 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV12 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.AL02fFI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.MY3jR.C1664MY3jR.oyaOvpOs(ftRxP0tp11, (p291jf.HicDZW) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV12);
                }
                Function1 function9 = (Function1) objSgXstV12;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801777727);
                boolean zANB31q12 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp12 = this.njNibPNp;
                Object objSgXstV13 = sFMiYa.sgXstV();
                if (zANB31q12 || objSgXstV13 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV13 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.VX4rr
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.MY3jR.C1664MY3jR.n84TFkA9(ftRxP0tp12, (p291jf.HicDZW) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV13);
                }
                Function1 function10 = (Function1) objSgXstV13;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801783553);
                boolean zANB31q13 = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp13 = this.njNibPNp;
                Object objSgXstV14 = sFMiYa.sgXstV();
                if (!zANB31q13) {
                    function1 = function3;
                    if (objSgXstV14 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    }
                    Function1 function11 = (Function1) objSgXstV14;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(801850209);
                    zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                    final FtRxP0tp ftRxP0tp14 = this.njNibPNp;
                    objSgXstV = sFMiYa.sgXstV();
                    if (!zANB31q) {
                        function2 = function4;
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        }
                        Function0 function12 = (Function0) objSgXstV;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(801888176);
                        zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                        ftRxP0tp = this.njNibPNp;
                        objSgXstV2 = sFMiYa.sgXstV();
                        if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.B7egvu
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.MY3jR.C1664MY3jR.c1pvtY(ftRxP0tp);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV2);
                        }
                        Function0 function13 = (Function0) objSgXstV2;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(801893332);
                        zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                        ftRxP0tp2 = this.njNibPNp;
                        objSgXstV3 = sFMiYa.sgXstV();
                        if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Db8eU7XV
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.MY3jR.C1664MY3jR.eImdmIyv(ftRxP0tp2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV3);
                        }
                        sFMiYa.uYRSwDm();
                        IY86dI.zPJpxWz(cWlPQz9uMdZSo, function1, function2, function0, function5, function6, function7, function8, function9, function10, function11, function12, pair, zFhuc3, screenLogoConfigOZ7qYn, cWlPQz9uQuq9gmL, function13, (Function0) objSgXstV3, sFMiYa, 0, 0, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    function2 = function4;
                    objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.DrXCNOo9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FtRxP0tp.MY3jR.C1664MY3jR.sMxPLer(ftRxP0tp14);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                    Function0 function14 = (Function0) objSgXstV;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(801888176);
                    zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                    ftRxP0tp = this.njNibPNp;
                    objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.B7egvu
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.MY3jR.C1664MY3jR.c1pvtY(ftRxP0tp);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.B7egvu
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.MY3jR.C1664MY3jR.c1pvtY(ftRxP0tp);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    Function0 function15 = (Function0) objSgXstV2;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(801893332);
                    zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                    ftRxP0tp2 = this.njNibPNp;
                    objSgXstV3 = sFMiYa.sgXstV();
                    if (zANB31q3) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Db8eU7XV
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.MY3jR.C1664MY3jR.eImdmIyv(ftRxP0tp2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Db8eU7XV
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.MY3jR.C1664MY3jR.eImdmIyv(ftRxP0tp2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    sFMiYa.uYRSwDm();
                    IY86dI.zPJpxWz(cWlPQz9uMdZSo, function1, function2, function0, function5, function6, function7, function8, function9, function10, function11, function14, pair, zFhuc3, screenLogoConfigOZ7qYn, cWlPQz9uQuq9gmL, function15, (Function0) objSgXstV3, sFMiYa, 0, 0, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                function1 = function3;
                objSgXstV14 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.MY3jR.C1664MY3jR.bsO5Vo(ftRxP0tp13, (p291jf.HicDZW) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV14);
                Function1 function16 = (Function1) objSgXstV14;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801850209);
                zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final FtRxP0tp ftRxP0tp15 = this.njNibPNp;
                objSgXstV = sFMiYa.sgXstV();
                if (!zANB31q) {
                    function2 = function4;
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    }
                    Function0 function17 = (Function0) objSgXstV;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(801888176);
                    zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                    ftRxP0tp = this.njNibPNp;
                    objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.B7egvu
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.MY3jR.C1664MY3jR.c1pvtY(ftRxP0tp);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.B7egvu
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.MY3jR.C1664MY3jR.c1pvtY(ftRxP0tp);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    Function0 function18 = (Function0) objSgXstV2;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(801893332);
                    zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                    ftRxP0tp2 = this.njNibPNp;
                    objSgXstV3 = sFMiYa.sgXstV();
                    if (zANB31q3) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Db8eU7XV
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.MY3jR.C1664MY3jR.eImdmIyv(ftRxP0tp2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Db8eU7XV
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.MY3jR.C1664MY3jR.eImdmIyv(ftRxP0tp2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    sFMiYa.uYRSwDm();
                    IY86dI.zPJpxWz(cWlPQz9uMdZSo, function1, function2, function0, function5, function6, function7, function8, function9, function10, function16, function17, pair, zFhuc3, screenLogoConfigOZ7qYn, cWlPQz9uQuq9gmL, function18, (Function0) objSgXstV3, sFMiYa, 0, 0, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                function2 = function4;
                objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.DrXCNOo9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FtRxP0tp.MY3jR.C1664MY3jR.sMxPLer(ftRxP0tp15);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
                Function0 function19 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801888176);
                zANB31q2 = sFMiYa.aNB31q(this.njNibPNp);
                ftRxP0tp = this.njNibPNp;
                objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.B7egvu
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FtRxP0tp.MY3jR.C1664MY3jR.c1pvtY(ftRxP0tp);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.B7egvu
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FtRxP0tp.MY3jR.C1664MY3jR.c1pvtY(ftRxP0tp);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function110 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(801893332);
                zANB31q3 = sFMiYa.aNB31q(this.njNibPNp);
                ftRxP0tp2 = this.njNibPNp;
                objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Db8eU7XV
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FtRxP0tp.MY3jR.C1664MY3jR.eImdmIyv(ftRxP0tp2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Db8eU7XV
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FtRxP0tp.MY3jR.C1664MY3jR.eImdmIyv(ftRxP0tp2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                sFMiYa.uYRSwDm();
                IY86dI.zPJpxWz(cWlPQz9uMdZSo, function1, function2, function0, function5, function6, function7, function8, function9, function10, function16, function19, pair, zFhuc3, screenLogoConfigOZ7qYn, cWlPQz9uQuq9gmL, function110, (Function0) objSgXstV3, sFMiYa, 0, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            public static final Unit mK94T(FtRxP0tp ftRxP0tp, p291jf.HicDZW hicDZW) {
                Intrinsics.checkNotNullParameter(hicDZW, lOwuPvixBgDWa.XJVeMlQWoNE);
                ftRxP0tp.zQo6G().jMJwZ(hicDZW);
                p138ef.LNd998w analytics = ftRxP0tp.zQo6G().getAnalytics();
                if (analytics != null) {
                    analytics.xAepMXB(ftRxP0tp.zQo6G().pz7TsV(), ftRxP0tp.oBgel());
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(ComposeView composeView) {
            this.vo5p9AUA = composeView;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1516242674, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.ui.InstrumentComposeBSFragment.onCreateView.<anonymous>.<anonymous> (InstrumentComposeBSFragment.kt:102)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            HUx1xD.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-716652959, true, new C1664MY3jR(FtRxP0tp.this, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void yhZm6(FtRxP0tp ftRxP0tp, DialogInterface dialogInterface) {
        if (ftRxP0tp.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
            FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                frameLayout.setBackgroundColor(ftRxP0tp.getResources().getColor(net.one97.paytm.moneytransfer.VI3TfJlk.transparent));
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
            }
            Window window = bottomSheetDialog.getWindow();
            if (window != null) {
                PNhZ1c.eszJ2B0a(window);
            }
            ftRxP0tp.zQo6G().cb8NZGY();
        }
    }

    public final void ncaY0ovd(EasComposeVM easComposeVM) {
        Intrinsics.checkNotNullParameter(easComposeVM, "<set-?>");
        this.viewModel = easComposeVM;
    }

    public final String oBgel() {
        return ((Boolean) ((kf.MY3jR.LNd998w) zQo6G().mdZSo().getValue()).gA0EO().getFirst()).booleanValue() ? PYiNAdIe.eszJ2B0a.zCzt2G4r() : PYiNAdIe.eszJ2B0a.rFyye7kf();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Je.LNd998w.aXYSYCVY().zDWsfFRp(this);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.bottomSheetSettledTimer.eLbhX59K();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.ZTkvew3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                FtRxP0tp.yhZm6(this.eszJ2B0a, dialogInterface);
            }
        });
        UpiUtilsKT.ivfTYNl(requireContext(), "mt_enter_amount");
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Map sourceInstruments;
        Collection collectionValues;
        List mutableList;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Fragment fragmentRequireParentFragment = requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        Ue.AAnYcst aAnYcstTGEOvI2 = tGEOvI2();
        Fragment fragmentRequireParentFragment2 = requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment2, "requireParentFragment(...)");
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        ncaY0ovd((EasComposeVM) new androidx.lifecycle.KpPYc30(fragmentRequireParentFragment, new Ue.RFQ3AA8(aAnYcstTGEOvI2, fragmentRequireParentFragment2, application, null, 8, null)).eszJ2B0a(EasComposeVM.class));
        p138ef.LNd998w analytics = zQo6G().getAnalytics();
        if (analytics != null) {
            analytics.oZ7qYn(zQo6G().pz7TsV());
        }
        InstrumentData instrumentData = zQo6G().pz7TsV().getInstrumentData();
        if (instrumentData != null && (sourceInstruments = instrumentData.getSourceInstruments()) != null && (collectionValues = sourceInstruments.values()) != null && (mutableList = CollectionsKt.toMutableList(collectionValues)) != null) {
            p138ef.LNd998w analytics2 = zQo6G().getAnalytics();
            if (analytics2 != null) {
                analytics2.rE2D9ww(mutableList);
            }
            p138ef.LNd998w analytics3 = zQo6G().getAnalytics();
            if (analytics3 != null) {
                analytics3.pv6OM(mutableList);
            }
        }
        this.shimmerTimer.eLbhX59K();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1516242674, true, new MY3jR(composeView)));
        this.composeView = composeView;
        Intrinsics.checkNotNull(composeView);
        return composeView;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.shimmerTimer.zDWsfFRp();
        p138ef.LNd998w analytics = zQo6G().getAnalytics();
        if (analytics != null) {
            analytics.qLLw0g(zQo6G().pz7TsV(), this.shimmerTimer.eszJ2B0a(), !((kf.MY3jR.LNd998w) zQo6G().mdZSo().getValue()).jAM6dcNA().isEmpty());
        }
        this.shimmerTimer.aXYSYCVY();
        this.bottomSheetSettledTimer.aXYSYCVY();
        zQo6G().vOPeUOp(net.one97.paytm.moneytransfer.eas_revamp.autoclick.MY3jR.SHEET_DISMISSED);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.bottomSheetSettledTimer.zDWsfFRp();
        try {
            Context context = getContext();
            if (context == null || !net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, UhFXwfhx.pOWyalWZ.aXYSYCVY())) {
                return;
            }
            SvaBAkIt.aXYSYCVY.eLbhX59K().rjljd6i(context, p138ef.GU39Hcg.qLLw0g.eszJ2B0a().aXYSYCVY("Bottomsheet render time").zPJpxWz(GlDZha1l.eszJ2B0a.m7KrVcu()).oZ7qYn(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS).zDWsfFRp(Integer.valueOf((int) this.bottomSheetSettledTimer.eszJ2B0a())).qLLw0g("TPAP_MONEYTRANSFER").eszJ2B0a());
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String strIvfTYNl;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        p138ef.LNd998w analytics = zQo6G().getAnalytics();
        if (analytics != null) {
            p291jf.O5Z56VT6 o5z56vt6ZPJpxWz = ((kf.MY3jR.LNd998w) zQo6G().mdZSo().getValue()).zPJpxWz();
            boolean z10 = false;
            if (o5z56vt6ZPJpxWz != null && o5z56vt6ZPJpxWz.osx7Pl0E()) {
                z10 = true;
            }
            p291jf.O5Z56VT6 o5z56vt6ZPJpxWz2 = ((kf.MY3jR.LNd998w) zQo6G().mdZSo().getValue()).zPJpxWz();
            if (o5z56vt6ZPJpxWz2 == null || (strIvfTYNl = o5z56vt6ZPJpxWz2.ivfTYNl()) == null) {
                strIvfTYNl = "";
            }
            analytics.oFBLnx7(z10, strIvfTYNl);
        }
    }

    public final Ue.AAnYcst tGEOvI2() {
        Ue.AAnYcst aAnYcst = this.mtViewModelFactory;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mtViewModelFactory");
        return null;
    }

    public final void zECWbFJ() {
        View view = this.composeView;
        ComposeView composeView = view instanceof ComposeView ? (ComposeView) view : null;
        if (composeView != null) {
            composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
        }
        View view2 = this.composeView;
        ComposeView composeView2 = view2 instanceof ComposeView ? (ComposeView) view2 : null;
        if (composeView2 != null) {
            composeView2.setContent(AAnYcst.eszJ2B0a.eszJ2B0a());
        }
        this.composeView = null;
    }

    public final EasComposeVM zQo6G() {
        EasComposeVM easComposeVM = this.viewModel;
        if (easComposeVM != null) {
            return easComposeVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }
}
