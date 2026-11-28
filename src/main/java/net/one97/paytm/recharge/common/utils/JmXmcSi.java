package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.ErrorUtility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRBillDetails;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderProduct;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JmXmcSi {
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public final /* synthetic */ p451om.AAnYcst njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(kotlinx.coroutines.QChIE25g.MY3jR mY3jR, p451om.AAnYcst aAnYcst) {
            super(mY3jR);
            this.njNibPNp = aAnYcst;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            CJRRechargeUtilities.INSTANCE.debugLog(JmXmcSi.eszJ2B0a.getClass().getName() + " refreshRecentsInBg() CoroutineExceptionHandler");
            th2.printStackTrace();
            p451om.AAnYcst aAnYcst = this.njNibPNp;
            if (aAnYcst != null) {
                ZQB7k.eszJ2B0a.eImdmIyv(aAnYcst, th2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ p451om.AAnYcst $hawkEyeModel;
        final /* synthetic */ Dl.MY3jR $rechargeRepo;
        final /* synthetic */ String $tag;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Ml.JQAVH {

            /* JADX INFO: renamed from: net.one97.paytm.recharge.common.utils.JmXmcSi$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1955MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[NetworkCustomError.ErrorType.values().length];
                    try {
                        iArr[NetworkCustomError.ErrorType.NoConnectionError.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[NetworkCustomError.ErrorType.NetworkError.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[NetworkCustomError.ErrorType.AuthFailureError.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            @Override // Ml.JQAVH
            public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
                String str2;
                CJRRechargeUtilities.INSTANCE.debugLog(JmXmcSi.eszJ2B0a.getClass().getName() + " refreshRecentsInBg() FAILED");
                if (obj instanceof p451om.AAnYcst) {
                    p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                    p451om.LNd998w lNd998wRjljd6i = aAnYcst.rjljd6i();
                    if (lNd998wRjljd6i != null) {
                        NetworkCustomError.ErrorType errorType = networkCustomError != null ? networkCustomError.getErrorType() : null;
                        int i11 = errorType == null ? -1 : C1955MY3jR.eszJ2B0a[errorType.ordinal()];
                        if (i11 == 1 || i11 == 2) {
                            str2 = "NO_CONNECTION";
                        } else {
                            str2 = i11 != 3 ? "UNDEFINED" : ErrorUtility.AUTH;
                        }
                        lNd998wRjljd6i.q1ORKN(str2);
                    }
                    p451om.LNd998w lNd998wRjljd6i2 = aAnYcst.rjljd6i();
                    if (lNd998wRjljd6i2 != null) {
                        lNd998wRjljd6i2.zPJpxWz("FETCH_RECENTS");
                    }
                    aAnYcst.eImdmIyv(CJRCommonNetworkCall.UserFacing.SILENT);
                    aAnYcst.rJCQt16(networkCustomError != null ? Integer.valueOf(networkCustomError.getStatusCode()).toString() : null);
                    aAnYcst.c1pvtY(networkCustomError != null ? networkCustomError.getUrl() : null);
                    ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
                }
            }

            @Override // Ml.JQAVH
            public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
                if (iJRPaytmDataModel instanceof CJRFrequentOrderList) {
                    CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                    cJRRechargeUtilities.debugLog(JmXmcSi.eszJ2B0a.getClass().getName() + " refreshRecentsInBg() SUCCESS");
                    cJRRechargeUtilities.setFrequentOrderList((CJRFrequentOrderList) iJRPaytmDataModel);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Dl.MY3jR mY3jR, String str, p451om.AAnYcst aAnYcst, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$rechargeRepo = mY3jR;
            this.$tag = str;
            this.$hawkEyeModel = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$rechargeRepo, this.$tag, this.$hawkEyeModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$rechargeRepo.eLbhX59K(this.$tag, new MY3jR(), this.$hawkEyeModel);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.recharge.common.utils.JmXmcSi$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1956MY3jR {
            public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, String str, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendAuthError");
                }
                if ((i10 & 1) != 0) {
                    str = "{\"errorCode\":\"GE_OA_4000\",\"code\":401,\"error\":\"Local Auth Error\",\"status\":{\"message\":{\"message\":\"Auth token missing\",\"title\":\"Login Required\"},\"result\":\"failure\"}}";
                }
                mY3jR.aXYSYCVY(str);
            }

            public static void eLbhX59K(MY3jR mY3jR) {
                CJRFrequentOrderList cJRFrequentOrderList = new CJRFrequentOrderList();
                cJRFrequentOrderList.setOrderList(CollectionsKt.emptyList());
                mY3jR.eszJ2B0a(cJRFrequentOrderList);
            }

            public static void eszJ2B0a(MY3jR mY3jR, List list) {
                Intrinsics.checkNotNullParameter(list, "list");
                CJRFrequentOrderList cJRFrequentOrderList = new CJRFrequentOrderList();
                cJRFrequentOrderList.setOrderList(list);
                mY3jR.eszJ2B0a(cJRFrequentOrderList);
            }
        }

        void aXYSYCVY(String str);

        void eLbhX59K();

        void eszJ2B0a(CJRFrequentOrderList cJRFrequentOrderList);

        void zDWsfFRp(List list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ml.JQAVH {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Ref.BooleanRef njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[NetworkCustomError.ErrorType.values().length];
                try {
                    iArr[NetworkCustomError.ErrorType.NoConnectionError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[NetworkCustomError.ErrorType.NetworkError.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[NetworkCustomError.ErrorType.AuthFailureError.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        public RFQ3AA8(Ref.BooleanRef booleanRef, MY3jR mY3jR, String str, String str2, String str3) {
            this.njNibPNp = booleanRef;
            this.vo5p9AUA = mY3jR;
            this.gmzPK = str;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = str3;
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Unit unit;
            if (iJRPaytmDataModel instanceof CJRFrequentOrderList) {
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
                cJRRechargeUtilities.debugLog(jmXmcSi.getClass().getName() + " getRecentsFromNetwork() SUCCESS");
                CJRFrequentOrderList cJRFrequentOrderList = (CJRFrequentOrderList) iJRPaytmDataModel;
                cJRRechargeUtilities.setFrequentOrderList(cJRFrequentOrderList);
                if (this.njNibPNp.element) {
                    MY3jR mY3jR = this.vo5p9AUA;
                    if (mY3jR != null) {
                        mY3jR.eszJ2B0a(cJRFrequentOrderList);
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    return;
                }
                List listAXYSYCVY = jmXmcSi.aXYSYCVY(cJRFrequentOrderList, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
                if (listAXYSYCVY != null) {
                    MY3jR mY3jR2 = this.vo5p9AUA;
                    if (mY3jR2 != null) {
                        mY3jR2.zDWsfFRp(listAXYSYCVY);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit != null) {
                        return;
                    }
                }
                MY3jR mY3jR3 = this.vo5p9AUA;
                if (mY3jR3 != null) {
                    mY3jR3.eLbhX59K();
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            NetworkResponse networkResponse;
            byte[] bArr;
            Unit unit;
            String str2;
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            cJRRechargeUtilities.debugLog(JmXmcSi.eszJ2B0a.getClass().getName() + " getRecentsFromNetwork() FAILED");
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                p451om.LNd998w lNd998wRjljd6i = aAnYcst.rjljd6i();
                if (lNd998wRjljd6i != null) {
                    NetworkCustomError.ErrorType errorType = networkCustomError != null ? networkCustomError.getErrorType() : null;
                    int i11 = errorType == null ? -1 : MY3jR.eszJ2B0a[errorType.ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        str2 = "NO_CONNECTION";
                    } else {
                        str2 = i11 != 3 ? lLImZ.yrGSTSkCgFoCElQ : ErrorUtility.AUTH;
                    }
                    lNd998wRjljd6i.q1ORKN(str2);
                }
                p451om.LNd998w lNd998wRjljd6i2 = aAnYcst.rjljd6i();
                if (lNd998wRjljd6i2 != null) {
                    lNd998wRjljd6i2.zPJpxWz("FETCH_RECENTS");
                }
                aAnYcst.eImdmIyv(CJRCommonNetworkCall.UserFacing.SILENT);
                aAnYcst.rJCQt16(networkCustomError != null ? Integer.valueOf(networkCustomError.getStatusCode()).toString() : null);
                aAnYcst.c1pvtY(networkCustomError != null ? networkCustomError.getUrl() : null);
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
            if (!cJRRechargeUtilities.isAuthError(networkCustomError)) {
                MY3jR mY3jR = this.vo5p9AUA;
                if (mY3jR != null) {
                    mY3jR.eLbhX59K();
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
                return;
            }
            if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null && (bArr = networkResponse.data) != null) {
                MY3jR mY3jR2 = this.vo5p9AUA;
                if (mY3jR2 != null) {
                    mY3jR2.aXYSYCVY(new String(bArr, Charsets.UTF_8));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            MY3jR mY3jR3 = this.vo5p9AUA;
            if (mY3jR3 != null) {
                MY3jR.C1956MY3jR.aXYSYCVY(mY3jR3, null, 1, null);
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    public static final void q1ORKN(String str, String str2, String str3, MY3jR mY3jR, boolean z10) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = z10;
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog(eszJ2B0a.getClass().getName() + " getRecentsFromNetwork() started");
        if (TextUtils.isEmpty(str)) {
            booleanRef.element = true;
        }
        Context applicationContext = cJRRechargeUtilities.getApplicationContext();
        if (applicationContext == null) {
            if (mY3jR != null) {
                mY3jR.eLbhX59K();
                return;
            }
            return;
        }
        Dl.MY3jR mY3jRAXYSYCVY = Dl.AAnYcst.aXYSYCVY(applicationContext);
        if (!mY3jRAXYSYCVY.osx7Pl0E()) {
            if (mY3jR != null) {
                MY3jR.C1956MY3jR.aXYSYCVY(mY3jR, null, 1, null);
                return;
            }
            return;
        }
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i == null) {
            lNd998wRjljd6i = new p451om.LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        }
        aAnYcstRtsRj.n84TFkA9(lNd998wRjljd6i);
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.oyaOvpOs("frequent_api");
        }
        p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i3 != null) {
            lNd998wRjljd6i3.q1ORKN("UNDEFINED");
        }
        p451om.LNd998w lNd998wRjljd6i4 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i4 != null) {
            lNd998wRjljd6i4.zPJpxWz("FETCH_RECENTS");
        }
        mY3jRAXYSYCVY.eLbhX59K("frequent_api", new RFQ3AA8(booleanRef, mY3jR, str, str3, str2), aAnYcstRtsRj);
    }

    public static final void qLLw0g(String str, String str2, MY3jR mY3jR, boolean z10) {
        zPJpxWz(str, null, str2, mY3jR, z10);
    }

    public static final void rtsRj() {
        Context applicationContext = CJRRechargeUtilities.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        Dl.MY3jR mY3jRAXYSYCVY = Dl.AAnYcst.aXYSYCVY(applicationContext);
        if (mY3jRAXYSYCVY.osx7Pl0E()) {
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i == null) {
                lNd998wRjljd6i = new p451om.LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
            }
            aAnYcstRtsRj.n84TFkA9(lNd998wRjljd6i);
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.oyaOvpOs("frequent_api");
            }
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.q1ORKN("UNDEFINED");
            }
            p451om.LNd998w lNd998wRjljd6i4 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i4 != null) {
                lNd998wRjljd6i4.zPJpxWz("FETCH_RECENTS");
            }
            p451om.LNd998w lNd998wRjljd6i5 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i5 != null) {
                lNd998wRjljd6i5.yxejkub("refreshRecentsInBg()");
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY().plus(eszJ2B0a.ivfTYNl(aAnYcstRtsRj))), null, null, new LNd998w(mY3jRAXYSYCVY, "frequent_api", aAnYcstRtsRj, null), 3, null);
        }
    }

    public static final void uTIfLNK0(String str, String str2, MY3jR mY3jR, boolean z10) {
        q1ORKN(str, null, str2, mY3jR, z10);
    }

    public static /* synthetic */ void uYRSwDm(String str, String str2, String str3, MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            mY3jR = null;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        q1ORKN(str, str2, str3, mY3jR, z10);
    }

    public static final void zPJpxWz(String str, String str2, String str3, MY3jR mY3jR, boolean z10) {
        JmXmcSi jmXmcSi = eszJ2B0a;
        List listOsx7Pl0E = jmXmcSi.osx7Pl0E(str, str2, str3, z10);
        if (listOsx7Pl0E == null || !(!listOsx7Pl0E.isEmpty()) || jmXmcSi.jAM6dcNA()) {
            uYRSwDm(str, str2, str3, mY3jR, false, 16, null);
        } else if (mY3jR != null) {
            mY3jR.zDWsfFRp(listOsx7Pl0E);
        }
    }

    public final List aXYSYCVY(CJRFrequentOrderList cJRFrequentOrderList, String str, String str2, String str3) {
        if (cJRFrequentOrderList == null) {
            return null;
        }
        JmXmcSi jmXmcSi = eszJ2B0a;
        Intrinsics.checkNotNull(str);
        List listRjljd6i = jmXmcSi.rjljd6i(cJRFrequentOrderList, str, str2);
        if (!TextUtils.isEmpty(str3)) {
            Intrinsics.checkNotNull(str3);
            List listOZ7qYn = jmXmcSi.oZ7qYn(cJRFrequentOrderList, str3);
            Intrinsics.checkNotNull(listRjljd6i, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.recharge.CJRFrequentOrder>");
            Intrinsics.checkNotNull(listOZ7qYn, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.recharge.CJRFrequentOrder>");
            ((ArrayList) listRjljd6i).addAll((ArrayList) listOZ7qYn);
        }
        return jmXmcSi.eLbhX59K(listRjljd6i);
    }

    public final List dUI84(String str, String str2, boolean z10) {
        return osx7Pl0E(str, null, str2, z10);
    }

    public final List eLbhX59K(List list) {
        if (list != null) {
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CJRFrequentOrder cJRFrequentOrder = (CJRFrequentOrder) obj;
                List<CJRBillDetails> list2 = cJRFrequentOrder.getmBillDetails();
                if ((list2 != null ? list2.size() : 0) > 0) {
                    CJRBillDetails cJRBillDetails = list2.get(0);
                    if (cJRBillDetails != null) {
                        try {
                            AL02fFI.hOK23P5(cJRBillDetails, CJRRechargeUtilities.INSTANCE.getApplicationContext());
                            cJRFrequentOrder.setCjrBillDetails(cJRBillDetails);
                            Unit unit = Unit.INSTANCE;
                        } catch (CloneNotSupportedException e10) {
                            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                            String message = e10.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            cJRRechargeUtilities.debugLog(message);
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                } else {
                    cJRFrequentOrder.setCjrBillDetails(null);
                }
                i10 = i11;
            }
        }
        return list;
    }

    public final kotlinx.coroutines.QChIE25g ivfTYNl(p451om.AAnYcst aAnYcst) {
        return new AAnYcst(kotlinx.coroutines.QChIE25g.mK94T, aAnYcst);
    }

    public final boolean jAM6dcNA() {
        return System.currentTimeMillis() - CJRRechargeUtilities.INSTANCE.getFrequentOrderListLastUpdatedTime() > GTMLoader.eszJ2B0a.c1pvtY();
    }

    public final List mTWLV(List list, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CJRFrequentOrder cJRFrequentOrder = (CJRFrequentOrder) it2.next();
                if (TextUtils.isEmpty(str2)) {
                    if (StringsKt.equals(str, cJRFrequentOrder.getFrequentOrderProduct().getService(), true)) {
                        arrayList.add(cJRFrequentOrder);
                    }
                } else if (StringsKt.equals(str2, cJRFrequentOrder.getPayType(), true)) {
                    CJRFrequentOrderProduct frequentOrderProduct = cJRFrequentOrder.getFrequentOrderProduct();
                    if (StringsKt.equals(str, frequentOrderProduct != null ? frequentOrderProduct.getService() : null, true)) {
                        arrayList.add(cJRFrequentOrder);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sort(arrayList);
        }
        return arrayList;
    }

    public final List oZ7qYn(CJRFrequentOrderList cJRFrequentOrderList, String str) {
        return rjljd6i(cJRFrequentOrderList, str, null);
    }

    public final List osx7Pl0E(String str, String str2, String str3, boolean z10) {
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        if (cJRRechargeUtilities.getApplicationContext() != null) {
            if (!z10 && !TextUtils.isEmpty(str)) {
                return eszJ2B0a.aXYSYCVY(cJRRechargeUtilities.getFrequentOrderList(), str, str3, str2);
            }
            CJRFrequentOrderList frequentOrderList = cJRRechargeUtilities.getFrequentOrderList();
            if (frequentOrderList != null) {
                return frequentOrderList.getOrderList();
            }
        }
        return null;
    }

    public final String rJCQt16(CJRFrequentOrder frequentOrder) {
        Intrinsics.checkNotNullParameter(frequentOrder, "frequentOrder");
        Map<String, Object> operatorDataNew = frequentOrder.getOperatorDataNew();
        return (operatorDataNew == null || !operatorDataNew.containsKey("creditCardId") || !(operatorDataNew.get("creditCardId") instanceof String) || TextUtils.isEmpty(String.valueOf(operatorDataNew.get("creditCardId")))) ? "" : String.valueOf(operatorDataNew.get("creditCardId"));
    }

    public final List rjljd6i(CJRFrequentOrderList cJRFrequentOrderList, String str, String str2) {
        if (cJRFrequentOrderList == null || TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        Intrinsics.checkNotNull(str);
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) p497q7.SFMiYa.UTILITY_LOAN_PROVIDER, false, 2, (Object) null)) {
            String lowerCase2 = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) p497q7.SFMiYa.URL_TYPE_INSURANCE, false, 2, (Object) null)) {
                if (str2 == null || !StringsKt.equals(str2, "Credit card", true)) {
                    List listYxejkub = yxejkub(cJRFrequentOrderList.getOrderList(), str);
                    Intrinsics.checkNotNull(listYxejkub);
                    return listYxejkub;
                }
                List listMTWLV = mTWLV(cJRFrequentOrderList.getOrderList(), str, str2);
                Intrinsics.checkNotNull(listMTWLV);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMTWLV) {
                    if (!TextUtils.isEmpty(eszJ2B0a.rJCQt16((CJRFrequentOrder) obj))) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }
        List listZDWsfFRp = zDWsfFRp(cJRFrequentOrderList.getOrderList(), str);
        Intrinsics.checkNotNull(listZDWsfFRp);
        return listZDWsfFRp;
    }

    public final List yxejkub(List list, String str) {
        return mTWLV(list, str, null);
    }

    public final List zDWsfFRp(List list, String str) {
        if (TextUtils.isEmpty(str)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CJRFrequentOrder cJRFrequentOrder = (CJRFrequentOrder) it2.next();
                CJRFrequentOrderProduct frequentOrderProduct = cJRFrequentOrder.getFrequentOrderProduct();
                String paytype = frequentOrderProduct != null ? frequentOrderProduct.getPaytype() : null;
                if (!TextUtils.isEmpty(paytype)) {
                    Intrinsics.checkNotNull(str);
                    String lowerCase = str.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    Intrinsics.checkNotNull(paytype);
                    String lowerCase2 = paytype.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                        arrayList.add(cJRFrequentOrder);
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sort(arrayList);
        }
        return arrayList;
    }
}
