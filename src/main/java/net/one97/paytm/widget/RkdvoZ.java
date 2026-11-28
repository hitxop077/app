package net.one97.paytm.widget;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.SFCallbackListener;
import net.one97.storefront.utils.SFInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RkdvoZ {
    public static final RkdvoZ eszJ2B0a = new RkdvoZ();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SFCallbackListener {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        public AAnYcst(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // net.one97.storefront.network.SFCallbackListener
        public final void onSuccess(SanitizedResponseModel sanitizedResponseModel) {
            if (this.eszJ2B0a.yxejkub()) {
                return;
            }
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(sanitizedResponseModel));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$url, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            List<View> rvWidgets;
            List<Item> items;
            ScannerGrowthModel scannerGrowthModel;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str2 = this.$url;
                    Result.Companion companion = Result.INSTANCE;
                    System.currentTimeMillis();
                    RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                    this.label = 1;
                    obj = RkdvoZ.eLbhX59K(rkdvoZ, str2, null, this, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SanitizedResponseModel sanitizedResponseModel = (SanitizedResponseModel) obj;
                if (sanitizedResponseModel != null && (rvWidgets = sanitizedResponseModel.getRvWidgets()) != null) {
                    Iterator<T> it2 = rvWidgets.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        Object next = it2.next();
                        View view = (View) next;
                        if (Intrinsics.areEqual(view.getType(), "custom") && Intrinsics.areEqual(view.getmViewTag(), "scanAndPayGrowth") && (items = view.getItems()) != null && !items.isEmpty()) {
                            List<Item> items2 = ((View) next).getItems();
                            Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
                            Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) items2);
                            Item item = (Item) objFirstOrNull;
                            if (item == null || (str = item.getmImageUrl()) == null || str.length() == 0) {
                                objFirstOrNull = null;
                            }
                            Item item2 = (Item) objFirstOrNull;
                            if (item2 != null) {
                                String str3 = item2.getmImageUrl();
                                Intrinsics.checkNotNullExpressionValue(str3, "getmImageUrl(...)");
                                scannerGrowthModel = new ScannerGrowthModel(str3, item2, sanitizedResponseModel.getGaListener(), item2.getCta().getUrl());
                            } else {
                                scannerGrowthModel = null;
                            }
                            objM429constructorimpl = Result.m429constructorimpl(scannerGrowthModel);
                            break;
                        }
                    }
                    if (Result.m435isFailureimpl(objM429constructorimpl)) {
                        return null;
                    }
                    return objM429constructorimpl;
                }
                return null;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ScannerGrowthModel> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ Object eLbhX59K(RkdvoZ rkdvoZ, String str, HashMap map, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = new HashMap();
        }
        return rkdvoZ.aXYSYCVY(str, map, continuation);
    }

    public final Object aXYSYCVY(String str, HashMap map, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        SFInterface.INSTANCE.getStoreFrontReponse(str, map, CJRCommonNetworkCall.VerticalId.WALLET, new AAnYcst(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final Object eszJ2B0a(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new MY3jR(str, null), continuation);
    }
}
