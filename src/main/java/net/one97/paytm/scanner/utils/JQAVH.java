package net.one97.paytm.scanner.utils;

import com.paytm.network.CJRCommonNetworkCall;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final Ec.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[JmXmcSi.values().length];
            try {
                iArr[JmXmcSi.EXCEPTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JmXmcSi.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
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

    public JQAVH(Ec.AAnYcst walletCommunicator) {
        Intrinsics.checkNotNullParameter(walletCommunicator, "walletCommunicator");
        this.eszJ2B0a = walletCommunicator;
    }

    public static /* synthetic */ void eLbhX59K(JQAVH jqavh, String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "CashierSheet";
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            verticalId = CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS;
        }
        jqavh.eszJ2B0a(str, str6, str3, verticalId, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5);
    }

    public final void aXYSYCVY(JmXmcSi scanPayFlowType, LNd998w errorLog) {
        String str;
        Intrinsics.checkNotNullParameter(scanPayFlowType, "scanPayFlowType");
        Intrinsics.checkNotNullParameter(errorLog, "errorLog");
        int i10 = AAnYcst.eszJ2B0a[scanPayFlowType.ordinal()];
        if (i10 == 1) {
            str = "ScanPay_Exception";
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "ScanPay_Error";
        }
        Bv3FS bv3FS = new Bv3FS(str, "CashierSheet");
        bv3FS.dUI84(MapsKt.hashMapOf(TuplesKt.to("CustomMessage", errorLog.eszJ2B0a())));
        Ec.AAnYcst aAnYcst = this.eszJ2B0a;
        aAnYcst.sendHawkeyeCustomMessage(aAnYcst.getContext(), bv3FS, CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS);
    }

    public final void eszJ2B0a(String flowName, String screenName, String message, CJRCommonNetworkCall.VerticalId verticalId, String mid, String orderId) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Bv3FS bv3FS = new Bv3FS(flowName, screenName);
        bv3FS.oZ7qYn(mid);
        bv3FS.rjljd6i(orderId);
        bv3FS.dUI84(MapsKt.hashMapOf(TuplesKt.to("CustomMessage", message)));
        Ec.AAnYcst aAnYcst = this.eszJ2B0a;
        aAnYcst.sendHawkeyeCustomMessage(aAnYcst.getContext(), bv3FS, verticalId);
    }
}
