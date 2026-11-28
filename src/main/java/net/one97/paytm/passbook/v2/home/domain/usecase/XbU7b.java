package net.one97.paytm.passbook.v2.home.domain.usecase;

import android.net.Uri;
import com.paytm.network.model.NetworkCustomError;
import easypay.manager.Constants;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.v2.home.ui.PNhZ1c;
import net.one97.paytm.scannpay.BR;
import p537ri.Info;
import p537ri.Instrument;
import p537ri.Meta;
import p537ri.PassbookAccountsV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b implements N1vNRFSd {
    public final W7Cnq5 eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static final Set zDWsfFRp = SetsKt.setOf((Object[]) new String[]{"1", "2", "4", "6"});
    public static final float ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(BR.view);
    public static final float osx7Pl0E = fxz8mb.GU39Hcg.qLLw0g(108);
    public static final float dUI84 = fxz8mb.GU39Hcg.qLLw0g(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
    public static final float oZ7qYn = fxz8mb.GU39Hcg.qLLw0g(133);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p597th.XbU7b.values().length];
            try {
                iArr[p597th.XbU7b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p597th.XbU7b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        float F$0;
        float F$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.mTWLV(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float aXYSYCVY(String str) {
            return CollectionsKt.contains(XbU7b.zDWsfFRp, str) ? XbU7b.ivfTYNl : XbU7b.dUI84;
        }

        public final float eszJ2B0a(String str) {
            return CollectionsKt.contains(XbU7b.zDWsfFRp, str) ? XbU7b.osx7Pl0E : XbU7b.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.eszJ2B0a(null, this);
        }
    }

    public XbU7b(W7Cnq5 gtmValueUseCase) {
        Intrinsics.checkNotNullParameter(gtmValueUseCase, "gtmValueUseCase");
        this.eszJ2B0a = gtmValueUseCase;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.paytm.passbook.v2.home.domain.usecase.N1vNRFSd
    public Object eszJ2B0a(p597th.AAnYcst aAnYcst, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        XbU7b xbU7b;
        XbU7b xbU7b2;
        NetworkCustomError networkCustomErrorAXYSYCVY;
        List list;
        PassbookAccountsV2 lx1jI;
        Instrument topWidget;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objUTIfLNK0 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        String alertMessage = null;
        alertMessage = null;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objUTIfLNK0);
            rfq3aa8.L$0 = this;
            rfq3aa8.L$1 = aAnYcst;
            rfq3aa8.label = 1;
            objUTIfLNK0 = uTIfLNK0(rfq3aa8);
            if (objUTIfLNK0 != coroutine_suspended) {
                xbU7b = this;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            aAnYcst = (p597th.AAnYcst) rfq3aa8.L$1;
            xbU7b = (XbU7b) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objUTIfLNK0);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (p597th.AAnYcst) rfq3aa8.L$1;
            xbU7b2 = (XbU7b) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objUTIfLNK0);
        }
        list = (List) objUTIfLNK0;
        if (list != null) {
            return new vi.N1vNRFSd.MY3jR(new p658vi.LNd998w(null, 0, 1, null));
        }
        lx1jI = (PassbookAccountsV2) aAnYcst.eszJ2B0a();
        if (lx1jI != null) {
            topWidget = lx1jI.getTopWidget();
        } else {
            topWidget = null;
        }
        p658vi.RFQ3AA8 rfq3aa8Q1ORKN = xbU7b2.q1ORKN(topWidget);
        PassbookAccountsV2 lx1jI2 = (PassbookAccountsV2) aAnYcst.eszJ2B0a();
        return new vi.N1vNRFSd.AAnYcst(list, rfq3aa8Q1ORKN, lx1jI2 != null ? lx1jI2.getBottomSheet() : null);
        String str = (String) objUTIfLNK0;
        int i12 = AAnYcst.eszJ2B0a[aAnYcst.eLbhX59K().ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            p597th.MY3jR mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
            if (mY3jRAXYSYCVY != null && (networkCustomErrorAXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY()) != null) {
                alertMessage = networkCustomErrorAXYSYCVY.getAlertMessage();
            }
            p597th.MY3jR mY3jRAXYSYCVY2 = aAnYcst.aXYSYCVY();
            return new vi.N1vNRFSd.MY3jR(new p658vi.LNd998w(alertMessage, mY3jRAXYSYCVY2 != null ? mY3jRAXYSYCVY2.eLbhX59K() : 0));
        }
        PassbookAccountsV2 lx1jI3 = (PassbookAccountsV2) aAnYcst.eszJ2B0a();
        rfq3aa8.L$0 = xbU7b;
        rfq3aa8.L$1 = aAnYcst;
        rfq3aa8.label = 2;
        objUTIfLNK0 = xbU7b.mTWLV(lx1jI3, str, rfq3aa8);
        if (objUTIfLNK0 != coroutine_suspended) {
            xbU7b2 = xbU7b;
            list = (List) objUTIfLNK0;
            if (list != null) {
                return new vi.N1vNRFSd.MY3jR(new p658vi.LNd998w(null, 0, 1, null));
            }
            lx1jI = (PassbookAccountsV2) aAnYcst.eszJ2B0a();
            if (lx1jI != null) {
                topWidget = lx1jI.getTopWidget();
            } else {
                topWidget = null;
            }
            p658vi.RFQ3AA8 rfq3aa8Q1ORKN2 = xbU7b2.q1ORKN(topWidget);
            PassbookAccountsV2 lx1jI4 = (PassbookAccountsV2) aAnYcst.eszJ2B0a();
            return new vi.N1vNRFSd.AAnYcst(list, rfq3aa8Q1ORKN2, lx1jI4 != null ? lx1jI4.getBottomSheet() : null);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:42:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x015f  */
    /* JADX WARN: Code duplicated, block: B:49:0x016f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Code duplicated, block: B:52:0x017a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0182  */
    /* JADX WARN: Code duplicated, block: B:56:0x0185  */
    /* JADX WARN: Code duplicated, block: B:59:0x018c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0191  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v3, types: [T, net.one97.paytm.passbook.v2.home.ui.MY3jR$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v10, types: [T, net.one97.paytm.passbook.v2.home.ui.MY3jR$LNd998w] */
    /* JADX WARN: Type inference failed for: r9v18, types: [T, net.one97.paytm.passbook.v2.home.ui.MY3jR$MY3jR] */
    /* JADX WARN: Type inference failed for: r9v9, types: [T, net.one97.paytm.passbook.v2.home.ui.MY3jR] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01d2 -> B:65:0x01e9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object mTWLV(p537ri.PassbookAccountsV2 r28, java.lang.String r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instruction units count: 827
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.v2.home.domain.usecase.XbU7b.mTWLV(ri.Lx1jI, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object oZ7qYn(Instrument instrument, Continuation continuation) {
        return this.eszJ2B0a.eszJ2B0a(instrument, continuation);
    }

    public final p658vi.RFQ3AA8 q1ORKN(Instrument instrument) {
        if (instrument == null) {
            return null;
        }
        Info info = instrument.getInfo();
        return new p658vi.RFQ3AA8(null, instrument, uYRSwDm(info != null ? info.getWidget() : null), 0.0f, 0.0f, null, null, 120, null);
    }

    public final Uri qLLw0g() {
        String strAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        if (strAXYSYCVY != null) {
            return Uri.parse(strAXYSYCVY);
        }
        return null;
    }

    public final net.one97.paytm.passbook.v2.home.ui.MY3jR rJCQt16(Instrument instrument) {
        Info info;
        String text;
        Meta meta = instrument.getMeta();
        if (meta != null && meta.getTotalBalFactor() == PNhZ1c.TOTAL_BALANCE.getValue()) {
            Info info2 = instrument.getInfo();
            if (!Intrinsics.areEqual(info2 != null ? info2.getWidget() : null, Ac.RFQ3AA8.GTM_KEY_AMOUNT) || (info = instrument.getInfo()) == null || (text = info.getText()) == null || StringsKt.toDoubleOrNull(text) == null) {
                return null;
            }
            return new net.one97.paytm.passbook.v2.home.ui.MY3jR.C1798MY3jR(text, null, true, 2, null);
        }
        return null;
    }

    public final float rjljd6i(String str) {
        return aXYSYCVY.eszJ2B0a(str);
    }

    public final Object uTIfLNK0(Continuation continuation) {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().upiLiteBalance(continuation);
    }

    public final p506qh.AAnYcst uYRSwDm(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1981034679) {
                if (iHashCode != 1934443608) {
                    if (iHashCode == 1970608946 && str.equals("BUTTON")) {
                        return p506qh.AAnYcst.BUTTON;
                    }
                } else if (str.equals(Ac.RFQ3AA8.GTM_KEY_AMOUNT)) {
                    return p506qh.AAnYcst.AMOUNT;
                }
            } else if (str.equals("NUMBER")) {
                return p506qh.AAnYcst.NUMBER;
            }
        }
        return p506qh.AAnYcst.TEXT;
    }

    public final boolean yxejkub(Instrument instrument) {
        if (!Intrinsics.areEqual(instrument.getCardType(), "UPI_CREDIT_LINE_POSTPAID")) {
            return false;
        }
        Info info = instrument.getInfo();
        if (!net.one97.paytm.passbook.v2.util.JQAVH.rjljd6i(info != null ? info.getAction() : null)) {
            return false;
        }
        Meta meta = instrument.getMeta();
        String accRefId = meta != null ? meta.getAccRefId() : null;
        return (accRefId == null || StringsKt.isBlank(accRefId)) ? false : true;
    }

    public final float zPJpxWz(String str) {
        return aXYSYCVY.aXYSYCVY(str);
    }
}
