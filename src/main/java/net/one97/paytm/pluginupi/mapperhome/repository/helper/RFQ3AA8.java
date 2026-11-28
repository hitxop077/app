package net.one97.paytm.pluginupi.mapperhome.repository.helper;

import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiVpaDetails;
import android.app.Activity;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.storefront.utils.SFConstants;
import p235hk.CreateMapperStatusModel;
import p235hk.StatusRespDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static volatile boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static long ivfTYNl;
    public static String osx7Pl0E;
    public static IDClkQ0 zDWsfFRp;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function1 aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;
        public final /* synthetic */ ArrayList zDWsfFRp;

        public AAnYcst(Activity activity, Function1 function1, String str, ArrayList arrayList) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = function1;
            this.eLbhX59K = str;
            this.zDWsfFRp = arrayList;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            RFQ3AA8.eszJ2B0a.qLLw0g(sFMiYa, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            LNd998w lNd998w = LNd998w.eszJ2B0a;
            Activity activity = this.eszJ2B0a;
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            LNd998w.aXYSYCVY(lNd998w, activity, "mapper_api_response", "failure", null, str, null, rfq3aa8.mTWLV(), rfq3aa8.yxejkub(this.eLbhX59K, this.zDWsfFRp) ? SFConstants.UPI_LITE_PRIMARY_VPA : "nonprimary_vpa", this.eLbhX59K, null, null, 1576, null);
            Function1 function1 = this.aXYSYCVY;
            if (n1vNRFSd == null) {
                n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            }
            function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<GMtmhHQ, Unit> $callback;
        final /* synthetic */ net.one97.paytm.pluginupi.common.repository.N1vNRFSd $commonRepository;
        final /* synthetic */ Activity $context;
        final /* synthetic */ net.one97.paytm.pluginupi.AAnYcst $metaInfo;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
            public final /* synthetic */ net.one97.paytm.pluginupi.AAnYcst aXYSYCVY;
            public final /* synthetic */ Function1 eLbhX59K;
            public final /* synthetic */ Activity eszJ2B0a;

            public AAnYcst(Activity activity, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 function1) {
                this.eszJ2B0a = activity;
                this.aXYSYCVY = aAnYcst;
                this.eLbhX59K = function1;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(SFMiYa sFMiYa) {
                RFQ3AA8.eszJ2B0a.q1ORKN(sFMiYa, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, this.eszJ2B0a, "upi_user_check", "profile_error", null, null, null, RFQ3AA8.eszJ2B0a.mTWLV(), null, null, null, null, 1976, null);
                Function1 function1 = this.eLbhX59K;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                function1.invoke(new GMtmhHQ.MY3jR(n1vNRFSd));
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.mapperhome.repository.helper.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1887MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Activity $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1887MY3jR(Activity activity, Continuation<? super C1887MY3jR> continuation) {
                super(2, continuation);
                this.$context = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1887MY3jR(this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    int iDhljW = UpiGTMLoader.pv6OM().dhljW();
                    net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.aXYSYCVY(net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.eszJ2B0a, this.$context, "defaultCreateMapperTimeOut " + iDhljW, null, 4, null);
                    if (iDhljW > 0) {
                        this.label = 1;
                        if (VX4rr.aXYSYCVY(iDhljW, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!RFQ3AA8.eLbhX59K) {
                    LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, this.$context, "interstitial_timed_out", null, null, null, null, RFQ3AA8.eszJ2B0a.mTWLV(), null, null, null, null, 1980, null);
                }
                RFQ3AA8.eszJ2B0a.rtsRj(true);
                IDClkQ0 iDClkQ0 = RFQ3AA8.zDWsfFRp;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1887MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Activity activity, net.one97.paytm.pluginupi.AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, Function1<? super GMtmhHQ, Unit> function1, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = activity;
            this.$metaInfo = aAnYcst;
            this.$commonRepository = n1vNRFSd;
            this.$callback = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Activity activity, net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd, Function1 function1, net.one97.paytm.pluginupi.AAnYcst aAnYcst, GMtmhHQ gMtmhHQ) {
            if (!(gMtmhHQ instanceof GMtmhHQ.AAnYcst)) {
                LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, activity, "upi_user_check", "profile_error", null, null, null, RFQ3AA8.eszJ2B0a.mTWLV(), null, null, null, null, 1976, null);
                function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            } else if (((p023ak.MY3jR) ((GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K()).qLLw0g()) {
                LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, activity, "upi_user_check", "success", null, null, null, RFQ3AA8.eszJ2B0a.mTWLV(), null, null, null, null, 1976, null);
                n1vNRFSd.oZ7qYn(new AAnYcst(activity, aAnYcst, function1), "", "");
            } else {
                LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, activity, "upi_user_check", "failure", null, null, null, RFQ3AA8.eszJ2B0a.mTWLV(), null, null, null, null, 1976, null);
                function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$context, this.$metaInfo, this.$commonRepository, this.$callback, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Lx1jI.zDWsfFRp((QLaNltKD) this.L$0, Q5YIo.aXYSYCVY(), null, new C1887MY3jR(this.$context, null), 2, null);
            net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
            final Activity activity = this.$context;
            final net.one97.paytm.pluginupi.AAnYcst aAnYcst = this.$metaInfo;
            final net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = this.$commonRepository;
            final Function1<GMtmhHQ, Unit> function1 = this.$callback;
            net.one97.paytm.pluginupi.RFQ3AA8.eLbhX59K(gU39Hcg, activity, aAnYcst, false, new Function1() { // from class: net.one97.paytm.pluginupi.mapperhome.repository.helper.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RFQ3AA8.MY3jR.invokeSuspend$lambda$0(activity, n1vNRFSd, function1, aAnYcst, (GMtmhHQ) obj2);
                }
            }, 4, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final String dUI84(ArrayList arrayList) {
        Object next;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((UpiVpaDetails) next).isPrimary(), Boolean.TRUE));
            UpiVpaDetails upiVpaDetails = (UpiVpaDetails) next;
            if (upiVpaDetails != null) {
                return upiVpaDetails.getPspName();
            }
        }
        return null;
    }

    public final void eLbhX59K(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdZDWsfFRp = Vj.MY3jR.zDWsfFRp(context, null);
        osx7Pl0E = str;
        ivfTYNl = System.currentTimeMillis();
        LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, context, "popup_checks_started", null, null, null, null, mTWLV(), null, null, null, null, 1980, null);
        zDWsfFRp = Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new MY3jR(context, aAnYcst, n1vNRFSdZDWsfFRp, callback, null), 3, null);
    }

    public final String ivfTYNl(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return Base64.encodeToString(bytes, 2);
    }

    public final long jAM6dcNA(long j10) {
        long j11 = 100;
        return ((j10 + ((long) 99)) / j11) * j11;
    }

    public final String mTWLV() {
        return String.valueOf(jAM6dcNA(System.currentTimeMillis() - ivfTYNl));
    }

    public final String oZ7qYn(String str, ArrayList arrayList) {
        Object next;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((UpiVpaDetails) next).getPspName(), str));
            UpiVpaDetails upiVpaDetails = (UpiVpaDetails) next;
            if (upiVpaDetails != null) {
                return upiVpaDetails.getName();
            }
        }
        return null;
    }

    public final String osx7Pl0E(String str, boolean z10, String str2) {
        if (str2 == null || str2.length() == 0) {
            str2 = UpiGTMLoader.pv6OM().vZ7b2();
        }
        if (str2 == null || str2.length() == 0) {
            return "";
        }
        return str2 + "&vpa=" + str + "&isNewMapperFlow=" + z10;
    }

    public final void q1ORKN(SFMiYa sFMiYa, Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        List listEmptyList;
        UpiProfileDetail upiProfileDetail;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
            net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.aXYSYCVY(net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.eszJ2B0a, context, "Profile error model mis-match", null, 4, null);
            callback.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            return;
        }
        UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
        ArrayList<UpiVpaDetails> upiVpaDetails = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiVpaDetails();
        if (upiVpaDetails != null) {
            listEmptyList = new ArrayList();
            Iterator<T> it2 = upiVpaDetails.iterator();
            while (it2.hasNext()) {
                String pspName = ((UpiVpaDetails) it2.next()).getPspName();
                if (pspName != null) {
                    listEmptyList.add(pspName);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        if (upiVpaDetails == null || upiVpaDetails.isEmpty()) {
            LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, context, "device_binding_check", "failure", null, null, null, mTWLV(), null, null, "upiVpaDetails is empty", null, 1464, null);
            callback.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
        }
        Map mapOZ7qYn = Zj.LNd998w.eszJ2B0a.oZ7qYn(list, "createCMIDForMapper", "UpiSDKInteractor");
        if (mapOZ7qYn == null) {
            LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, context, "device_binding_check", "failure", null, null, null, mTWLV(), null, null, "debMap is null", null, 1464, null);
            callback.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapOZ7qYn.entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, context, "device_binding_check", "failure", null, null, null, eszJ2B0a.mTWLV(), null, null, "debExistMap is empty", null, 1464, null);
            callback.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            return;
        }
        ArrayList<UpiVpaDetails> arrayList = upiVpaDetails;
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        List listRjljd6i = rfq3aa8.rjljd6i(UpiGTMLoader.pv6OM().iH2Sq1o7());
        net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.aXYSYCVY(net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.eszJ2B0a, context, "pspPriorityList " + listRjljd6i, null, 4, null);
        rfq3aa8.uTIfLNK0(listRjljd6i, list, context, aAnYcst, callback, arrayList);
    }

    public final void qLLw0g(SFMiYa sFMiYa, Activity context, Function1 callback, String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!(sFMiYa instanceof CreateMapperStatusModel)) {
            callback.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            return;
        }
        CreateMapperStatusModel createMapperStatusModel = (CreateMapperStatusModel) sFMiYa;
        if (!Intrinsics.areEqual(createMapperStatusModel.getRespCode(), "INT-1758")) {
            LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, context, "mapper_api_response", "failure", null, createMapperStatusModel.getRespCode(), null, mTWLV(), yxejkub(str, arrayList) ? SFConstants.UPI_LITE_PRIMARY_VPA : "nonprimary_vpa", str, null, null, 1576, null);
            callback.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            return;
        }
        LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, context, "mapper_api_response", "success", null, createMapperStatusModel.getRespCode(), null, mTWLV(), yxejkub(str, arrayList) ? SFConstants.UPI_LITE_PRIMARY_VPA : "nonprimary_vpa", str, null, null, 1576, null);
        if (!uYRSwDm(context)) {
            callback.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            return;
        }
        StatusRespDetails respDetails = createMapperStatusModel.getRespDetails();
        rJCQt16(context, ivfTYNl(respDetails != null ? respDetails.getPspVpa() : null), false, osx7Pl0E);
        callback.invoke(new GMtmhHQ.AAnYcst(createMapperStatusModel.getRespDetails()));
    }

    public final void rJCQt16(Activity context, String str, boolean z10, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY) {
            return;
        }
        LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, context, "interstitial_triggered", null, null, null, null, mTWLV(), null, null, null, null, 1980, null);
        String strOsx7Pl0E = osx7Pl0E(str, z10, str2);
        eLbhX59K = true;
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(context, strOsx7Pl0E);
    }

    public final List rjljd6i(String str) {
        return (str == null || str.length() == 0) ? CollectionsKt.emptyList() : StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
    }

    public final void rtsRj(boolean z10) {
        aXYSYCVY = z10;
    }

    public final void uTIfLNK0(List pspPriorityList, List pspNames, Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback, ArrayList arrayList) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(pspPriorityList, "pspPriorityList");
        Intrinsics.checkNotNullParameter(pspNames, "pspNames");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (pspPriorityList.isEmpty()) {
            zPJpxWz(context, arrayList, aAnYcst, callback);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : pspPriorityList) {
            if (pspNames.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Map mapOZ7qYn = Zj.LNd998w.eszJ2B0a.oZ7qYn(arrayList2, "createCMIDForMapper", "UpiSDKInteractor");
        if (mapOZ7qYn != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapOZ7qYn.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap == null || !(!linkedHashMap.isEmpty())) {
            zPJpxWz(context, arrayList, aAnYcst, callback);
        } else {
            zDWsfFRp(context, (String) CollectionsKt.firstOrNull(linkedHashMap.keySet()), aAnYcst, callback, arrayList);
        }
    }

    public final boolean uYRSwDm(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean zJAM6dcNA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().jAM6dcNA(activity);
        LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, activity, "home_page_active", zJAM6dcNA ? "active" : "inactive", null, null, null, mTWLV(), null, null, null, null, 1976, null);
        return zJAM6dcNA;
    }

    public final boolean yxejkub(String str, ArrayList arrayList) {
        dUI84(arrayList);
        return Intrinsics.areEqual(str, dUI84(arrayList));
    }

    public final void zDWsfFRp(Activity activity, String str, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 function1, ArrayList arrayList) {
        if (str == null) {
            net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.aXYSYCVY(net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.eszJ2B0a, activity, "primaryPsp is null", null, 4, null);
            function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            return;
        }
        String strOZ7qYn = oZ7qYn(str, arrayList);
        if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
            net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.aXYSYCVY(net.one97.paytm.pluginupi.mapperhome.repository.helper.MY3jR.eszJ2B0a, activity, "primaryVPA is null", null, 4, null);
            function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            return;
        }
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        LNd998w.aXYSYCVY(lNd998w, activity, "device_binding_check", "success", null, null, null, mTWLV(), yxejkub(str, arrayList) ? SFConstants.UPI_LITE_PRIMARY_VPA : "nonprimary_vpa", str, null, null, 1592, null);
        LNd998w.aXYSYCVY(lNd998w, activity, "mapper_api_fired", null, null, null, null, mTWLV(), yxejkub(str, arrayList) ? SFConstants.UPI_LITE_PRIMARY_VPA : "nonprimary_vpa", str, null, null, 1596, null);
        p173fk.MY3jR mY3jROsx7Pl0E = Vj.MY3jR.osx7Pl0E(activity);
        if (mY3jROsx7Pl0E != null) {
            p173fk.MY3jR.zDWsfFRp(mY3jROsx7Pl0E, strOZ7qYn, aAnYcst != null ? aAnYcst.ivfTYNl() : null, aAnYcst != null ? aAnYcst.zDWsfFRp() : null, new AAnYcst(activity, function1, str, arrayList), null, 16, null);
        }
    }

    public final void zPJpxWz(Activity activity, ArrayList arrayList, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 function1) {
        List listEmptyList;
        if (arrayList != null) {
            listEmptyList = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String pspName = ((UpiVpaDetails) it2.next()).getPspName();
                if (pspName != null) {
                    listEmptyList.add(pspName);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        String strDUI84 = dUI84(arrayList);
        Map mapOZ7qYn = Zj.LNd998w.eszJ2B0a.oZ7qYn(listEmptyList, "createCMIDForMapper", "UpiSDKInteractor");
        if (mapOZ7qYn == null) {
            function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, activity, "device_binding_check", "failure", null, null, null, mTWLV(), null, null, "debMap is null", null, 1464, null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapOZ7qYn.entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
            LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, activity, "device_binding_check", "failure", null, null, null, eszJ2B0a.mTWLV(), null, null, "debExistMap is empty", null, 1464, null);
        } else {
            if (((Boolean) linkedHashMap.getOrDefault(strDUI84, Boolean.FALSE)).booleanValue()) {
                eszJ2B0a.zDWsfFRp(activity, strDUI84, aAnYcst, function1, arrayList);
                return;
            }
            String str = (String) CollectionsKt.firstOrNull(linkedHashMap.keySet());
            if (str != null) {
                eszJ2B0a.zDWsfFRp(activity, str, aAnYcst, function1, arrayList);
            } else {
                function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                LNd998w.aXYSYCVY(LNd998w.eszJ2B0a, activity, "device_binding_check", "failure", null, null, null, eszJ2B0a.mTWLV(), null, null, null, null, 1976, null);
            }
        }
    }
}
