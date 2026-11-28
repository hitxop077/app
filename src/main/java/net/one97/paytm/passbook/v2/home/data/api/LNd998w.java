package net.one97.paytm.passbook.v2.home.data.api;

import android.content.Context;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.Gyx10a;
import p537ri.PassbookAccountsV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements net.one97.paytm.passbook.v2.home.data.api.RFQ3AA8 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final Context aXYSYCVY;
    public final net.one97.paytm.passbook.v2.util.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.eszJ2B0a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return "?pbVersion=8.0";
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        public RFQ3AA8(Continuation continuation, LNd998w lNd998w) {
            this.njNibPNp = continuation;
            this.vo5p9AUA = lNd998w;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Continuation continuation = this.njNibPNp;
            th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
            if ((networkCustomError != null ? networkCustomError.getErrorType() : null) == NetworkCustomError.ErrorType.NoConnectionError) {
                networkCustomError = new NetworkCustomError();
                networkCustomError.setAlertMessage(this.vo5p9AUA.eszJ2B0a.getString(Gyx10a.passbook_no_internet_msg));
                Unit unit = Unit.INSTANCE;
            } else if (networkCustomError == null) {
                networkCustomError = new NetworkCustomError();
            }
            continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, null, networkCustomError)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            PassbookAccountsV2 lx1jI = iJRPaytmDataModel instanceof PassbookAccountsV2 ? (PassbookAccountsV2) iJRPaytmDataModel : null;
            if (lx1jI != null) {
                Continuation continuation = this.njNibPNp;
                if (StringsKt.equals("SUCCESS", lx1jI.getStatus(), true)) {
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(lx1jI)));
                    return;
                }
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                NetworkCustomError networkCustomError = new NetworkCustomError();
                networkCustomError.setmAlertTitle(lx1jI.getStatus());
                networkCustomError.setAlertMessage(lx1jI.getRespMessage());
                Unit unit = Unit.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(200, null, networkCustomError)));
            }
        }
    }

    public LNd998w(net.one97.paytm.passbook.v2.util.RFQ3AA8 stringProvider, Context appContext) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = stringProvider;
        this.aXYSYCVY = appContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01a9, code lost:
    
        if (r1 == r3) goto L46;
     */
    @Override // net.one97.paytm.passbook.v2.home.data.api.RFQ3AA8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object eszJ2B0a(java.lang.String r25, java.lang.String r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.v2.home.data.api.LNd998w.eszJ2B0a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
