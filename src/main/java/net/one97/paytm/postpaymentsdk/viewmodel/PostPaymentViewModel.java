package net.one97.paytm.postpaymentsdk.viewmodel;

import Sk.GU39Hcg;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.share.model.ShareMediaFlowModel;
import net.one97.paytm.postpaymentsdk.share.model.ShareReceipt;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0018H\u0014¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020,008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u001d0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010.R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001d008\u0006¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b9\u00104¨\u0006="}, d2 = {"Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lel/MY3jR;", "whatsAppShareUseCase", "<init>", "(Lel/MY3jR;)V", "Landroid/content/Context;", "context", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "model", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/View;", "Lkotlin/collections/ArrayList;", "mdZSo", "(Landroid/content/Context;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)Ljava/util/ArrayList;", "Landroidx/fragment/app/FragmentActivity;", "activity", "data", "Landroid/view/View;", SFConstants.VIEW, "Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;", "shareReceipt", "Lnet/one97/paytm/postpaymentsdk/share/model/ShareMediaFlowModel;", "shareMediaFlowModel", "", "vY04b", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Landroid/view/View;Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;Lnet/one97/paytm/postpaymentsdk/share/model/ShareMediaFlowModel;)V", "wsnPLH", "(Lnet/one97/paytm/postpaymentsdk/share/model/ShareMediaFlowModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "sanitizedResponseModel", "updateStoreFrontResponse", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "onCleared", "()V", "njNibPNp", "Lel/MY3jR;", "vo5p9AUA", "Lnet/one97/paytm/postpaymentsdk/share/model/ShareMediaFlowModel;", "n40GqHTQ", "()Lnet/one97/paytm/postpaymentsdk/share/model/ShareMediaFlowModel;", "ueK9oLv", "(Lnet/one97/paytm/postpaymentsdk/share/model/ShareMediaFlowModel;)V", "Lkotlinx/coroutines/flow/AliKj1I;", "Lbl/MY3jR;", "gmzPK", "Lkotlinx/coroutines/flow/AliKj1I;", "_shareMediaFlowHelper", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "zYD7SXW6", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "pRC4y", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "shareMediaFlowHelper", "xINpNt2d", "_storeFrontResponse", "fdmP9GD", "getStoreFrontResponse", "storeFrontResponse", "vskcqLTQ", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PostPaymentViewModel extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Qq2TyU2J storeFrontResponse;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AliKj1I _shareMediaFlowHelper;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final p144el.MY3jR whatsAppShareUseCase;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ShareMediaFlowModel shareMediaFlowModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final AliKj1I _storeFrontResponse;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Qq2TyU2J shareMediaFlowHelper;
    public static final int pz7TsV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PostPaymentSDKUITheme.values().length];
            try {
                iArr[PostPaymentSDKUITheme.MINIMILISTIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PostPaymentSDKUITheme.UNIFIEDCARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PostPaymentSDKUITheme.UNIFIEDSHEET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ ShareMediaFlowModel $shareMediaFlowModel;
        int label;
        final /* synthetic */ PostPaymentViewModel this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ ShareMediaFlowModel $model;
            int label;
            final /* synthetic */ PostPaymentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(PostPaymentViewModel postPaymentViewModel, ShareMediaFlowModel shareMediaFlowModel, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = postPaymentViewModel;
                this.$model = shareMediaFlowModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$model, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    PostPaymentViewModel postPaymentViewModel = this.this$0;
                    ShareMediaFlowModel shareMediaFlowModel = this.$model;
                    this.label = 1;
                    if (postPaymentViewModel.wsnPLH(shareMediaFlowModel, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ ShareMediaFlowModel $shareMediaFlowModel;
            int label;
            final /* synthetic */ PostPaymentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PostPaymentViewModel postPaymentViewModel, ShareMediaFlowModel shareMediaFlowModel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = postPaymentViewModel;
                this.$shareMediaFlowModel = shareMediaFlowModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$shareMediaFlowModel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AliKj1I aliKj1I = this.this$0._shareMediaFlowHelper;
                    p054bl.MY3jR.C0768MY3jR c0768MY3jR = new p054bl.MY3jR.C0768MY3jR(this.$shareMediaFlowModel);
                    this.label = 1;
                    if (aliKj1I.emit(c0768MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ShareMediaFlowModel shareMediaFlowModel, FragmentActivity fragmentActivity, PostPaymentViewModel postPaymentViewModel, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$shareMediaFlowModel = shareMediaFlowModel;
            this.$activity = fragmentActivity;
            this.this$0 = postPaymentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$shareMediaFlowModel, this.$activity, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ShareMediaFlowModel shareMediaFlowModel = this.$shareMediaFlowModel;
            if (shareMediaFlowModel != null) {
                FragmentActivity fragmentActivity = this.$activity;
                PostPaymentViewModel postPaymentViewModel = this.this$0;
                if (shareMediaFlowModel.getShareBitmapUri() == null) {
                    p236hl.MY3jR.yxejkub(p236hl.MY3jR.eszJ2B0a, fragmentActivity, GU39Hcg.error_something_went_wrong, 0, 2, null);
                    return Unit.INSTANCE;
                }
                if (p054bl.AAnYcst.eszJ2B0a.eszJ2B0a(shareMediaFlowModel, fragmentActivity)) {
                    Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(postPaymentViewModel), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new AAnYcst(postPaymentViewModel, shareMediaFlowModel, null), 2, null);
                } else {
                    Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(postPaymentViewModel), null, null, new MY3jR(postPaymentViewModel, shareMediaFlowModel, null), 3, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ SanitizedResponseModel $sanitizedResponseModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(SanitizedResponseModel sanitizedResponseModel, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$sanitizedResponseModel = sanitizedResponseModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentViewModel.this.new N1vNRFSd(this.$sanitizedResponseModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = PostPaymentViewModel.this._storeFrontResponse;
                SanitizedResponseModel sanitizedResponseModel = this.$sanitizedResponseModel;
                this.label = 1;
                if (aliKj1I.emit(sanitizedResponseModel, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostPaymentViewModel.this.wsnPLH(null, this);
        }
    }

    public PostPaymentViewModel(p144el.MY3jR whatsAppShareUseCase) {
        Intrinsics.checkNotNullParameter(whatsAppShareUseCase, "whatsAppShareUseCase");
        this.whatsAppShareUseCase = whatsAppShareUseCase;
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._shareMediaFlowHelper = aliKj1IAXYSYCVY;
        this.shareMediaFlowHelper = aliKj1IAXYSYCVY;
        AliKj1I aliKj1IAXYSYCVY2 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._storeFrontResponse = aliKj1IAXYSYCVY2;
        this.storeFrontResponse = aliKj1IAXYSYCVY2;
    }

    public final Qq2TyU2J getStoreFrontResponse() {
        return this.storeFrontResponse;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0115  */
    /* JADX WARN: Code duplicated, block: B:78:0x011d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0121  */
    /* JADX WARN: Code duplicated, block: B:81:0x0127  */
    /* JADX WARN: Code duplicated, block: B:82:0x012b  */
    public final ArrayList mdZSo(Context context, PostPaymentTransactionUIDataModel model) {
        PostPaymentMandateInfoDataModel mandateInfo;
        O5Z56VT6 o5z56vt6;
        PostPaymentMandateInfoDataModel mandateInfo2;
        O5Z56VT6 o5z56vt7;
        ArrayList<CTA> ctaList;
        PostPaymentMandateInfoDataModel mandateInfo3;
        ArrayList<TxnMeta> txnMeta;
        TxnMeta txnMeta2;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        Integer numValueOf = null;
        PostPaymentSDKUITheme uiTheme = (model == null || (txnMeta = model.getTxnMeta()) == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta)) == null) ? null : txnMeta2.getUiTheme();
        int i10 = uiTheme == null ? -1 : AAnYcst.eszJ2B0a[uiTheme.ordinal()];
        if (i10 == 1) {
            View view = new View("custom");
            SFJsonObject sFJsonObject = new SFJsonObject();
            sFJsonObject.put("custom_type", "custom-fail-primary-card");
            view.setProperties(new Properties(sFJsonObject));
            view.getStateMap().put("TXNSTATUS", model.getTxnStatus());
            HashMap<Object, Object> stateMap = view.getStateMap();
            ArrayList<CTA> ctaList2 = model.getCtaList();
            stateMap.put(PostPaymentConstants.KEY_CTASIZE, ctaList2 != null ? Integer.valueOf(ctaList2.size()) : null);
            arrayList.add(view);
            return arrayList;
        }
        if (i10 == 2) {
            View view2 = new View("custom");
            SFJsonObject sFJsonObject2 = new SFJsonObject();
            if ((model != null ? model.getMandateInfo() : null) == null) {
                sFJsonObject2.put("custom_type", "custom-primary-card");
            } else {
                ArrayList itemList = (model == null || (mandateInfo = model.getMandateInfo()) == null) ? null : mandateInfo.getItemList();
                if (itemList == null || itemList.isEmpty() || O5Z56VT6.eszJ2B0a.pCNha(model)) {
                    sFJsonObject2.put("custom_type", "custom-primary-card");
                } else {
                    sFJsonObject2.put("custom_type", "mandate-primary-card");
                }
            }
            view2.setProperties(new Properties(sFJsonObject2));
            view2.getStateMap().put("TXNSTATUS", model.getTxnStatus());
            HashMap<Object, Object> stateMap2 = view2.getStateMap();
            ArrayList<CTA> ctaList3 = model.getCtaList();
            stateMap2.put(PostPaymentConstants.KEY_CTASIZE, ctaList3 != null ? Integer.valueOf(ctaList3.size()) : null);
            View view3 = new View("custom");
            SFJsonObject sFJsonObject3 = new SFJsonObject();
            sFJsonObject3.put("custom_type", "custom-secondary-card");
            view3.setProperties(new Properties(sFJsonObject3));
            view3.getStateMap().put("TXNSTATUS", model.getTxnStatus());
            arrayList.add(view2);
            arrayList.add(view3);
            return arrayList;
        }
        if (i10 != 3) {
            View view4 = new View("custom");
            SFJsonObject sFJsonObject4 = new SFJsonObject();
            if ((model != null ? model.getMandateInfo() : null) == null) {
                o5z56vt7 = O5Z56VT6.eszJ2B0a;
                if (o5z56vt7.isPrimaryCardRevampEnabled(context, model)) {
                    sFJsonObject4.put("custom_type", PostPaymentConstants.PRIMARY_CARD_REVAMP_TYPE);
                } else if (o5z56vt7.isSuccessScreenRevampEnabled(context, model)) {
                    sFJsonObject4.put("custom_type", PostPaymentConstants.PRIMARY_CARD_V2_TYPE);
                } else {
                    sFJsonObject4.put("custom_type", "custom-primary-card");
                }
            } else {
                ArrayList itemList2 = (model == null || (mandateInfo3 = model.getMandateInfo()) == null) ? null : mandateInfo3.getItemList();
                if (itemList2 == null || itemList2.isEmpty()) {
                    o5z56vt7 = O5Z56VT6.eszJ2B0a;
                    if (o5z56vt7.isPrimaryCardRevampEnabled(context, model)) {
                        sFJsonObject4.put("custom_type", PostPaymentConstants.PRIMARY_CARD_REVAMP_TYPE);
                    } else if (o5z56vt7.isSuccessScreenRevampEnabled(context, model)) {
                        sFJsonObject4.put("custom_type", PostPaymentConstants.PRIMARY_CARD_V2_TYPE);
                    } else {
                        sFJsonObject4.put("custom_type", "custom-primary-card");
                    }
                } else if (O5Z56VT6.eszJ2B0a.pCNha(model)) {
                    sFJsonObject4.put("custom_type", "custom-primary-card");
                } else {
                    sFJsonObject4.put("custom_type", "mandate-primary-card");
                }
            }
            view4.setProperties(new Properties(sFJsonObject4));
            view4.getStateMap().put("TXNSTATUS", model != null ? model.getTxnStatus() : null);
            HashMap<Object, Object> stateMap3 = view4.getStateMap();
            if (model != null && (ctaList = model.getCtaList()) != null) {
                numValueOf = Integer.valueOf(ctaList.size());
            }
            stateMap3.put(PostPaymentConstants.KEY_CTASIZE, numValueOf);
            arrayList.add(view4);
            return arrayList;
        }
        View view5 = new View("custom");
        SFJsonObject sFJsonObject5 = new SFJsonObject();
        if ((model != null ? model.getMandateInfo() : null) == null) {
            o5z56vt6 = O5Z56VT6.eszJ2B0a;
            if (o5z56vt6.isPrimaryCardRevampEnabled(context, model)) {
                sFJsonObject5.put("custom_type", PostPaymentConstants.PRIMARY_CARD_REVAMP_TYPE);
            } else if (o5z56vt6.isSuccessScreenRevampEnabled(context, model)) {
                sFJsonObject5.put("custom_type", PostPaymentConstants.PRIMARY_CARD_V2_TYPE);
            } else {
                sFJsonObject5.put("custom_type", "custom-primary-card");
            }
        } else {
            ArrayList itemList3 = (model == null || (mandateInfo2 = model.getMandateInfo()) == null) ? null : mandateInfo2.getItemList();
            if (itemList3 == null || itemList3.isEmpty()) {
                o5z56vt6 = O5Z56VT6.eszJ2B0a;
                if (o5z56vt6.isPrimaryCardRevampEnabled(context, model)) {
                    sFJsonObject5.put("custom_type", PostPaymentConstants.PRIMARY_CARD_REVAMP_TYPE);
                } else if (o5z56vt6.isSuccessScreenRevampEnabled(context, model)) {
                    sFJsonObject5.put("custom_type", PostPaymentConstants.PRIMARY_CARD_V2_TYPE);
                } else {
                    sFJsonObject5.put("custom_type", "custom-primary-card");
                }
            } else {
                O5Z56VT6 o5z56vt8 = O5Z56VT6.eszJ2B0a;
                if (o5z56vt8.pCNha(model)) {
                    sFJsonObject5.put("custom_type", "custom-primary-card");
                } else if (o5z56vt8.iQJlO(model)) {
                    sFJsonObject5.put("custom_type", PostPaymentConstants.PRIMARY_CARD_REVAMP_TYPE);
                } else {
                    sFJsonObject5.put("custom_type", "mandate-primary-card");
                }
            }
        }
        view5.setProperties(new Properties(sFJsonObject5));
        view5.getStateMap().put("TXNSTATUS", model.getTxnStatus());
        HashMap<Object, Object> stateMap4 = view5.getStateMap();
        ArrayList<CTA> ctaList4 = model.getCtaList();
        stateMap4.put(PostPaymentConstants.KEY_CTASIZE, ctaList4 != null ? Integer.valueOf(ctaList4.size()) : null);
        arrayList.add(view5);
        if (O5Z56VT6.eszJ2B0a.vBYu1(context, model)) {
            View view6 = new View("custom");
            SFJsonObject sFJsonObject6 = new SFJsonObject();
            sFJsonObject6.put("custom_type", PostPaymentConstants.CASHBACK_CARD_TYPE);
            view6.setProperties(new Properties(sFJsonObject6));
            view6.getStateMap().put("TXNSTATUS", model.getTxnStatus());
            arrayList.add(view6);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final ShareMediaFlowModel getShareMediaFlowModel() {
        return this.shareMediaFlowModel;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8 rfq3aa8 = net.one97.paytm.postpaymentsdk.share.util.RFQ3AA8.eszJ2B0a;
        ShareMediaFlowModel shareMediaFlowModel = this.shareMediaFlowModel;
        rfq3aa8.oZ7qYn(shareMediaFlowModel != null ? shareMediaFlowModel.getOriginalBitmapUri() : null);
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final Qq2TyU2J getShareMediaFlowHelper() {
        return this.shareMediaFlowHelper;
    }

    public final void ueK9oLv(ShareMediaFlowModel shareMediaFlowModel) {
        this.shareMediaFlowModel = shareMediaFlowModel;
    }

    public final void updateStoreFrontResponse(SanitizedResponseModel sanitizedResponseModel) {
        Intrinsics.checkNotNullParameter(sanitizedResponseModel, "sanitizedResponseModel");
        sanitizedResponseModel.getRvWidgets().size();
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(sanitizedResponseModel, null), 3, null);
    }

    public final void vY04b(FragmentActivity activity, PostPaymentTransactionUIDataModel data, android.view.View view, ShareReceipt shareReceipt, ShareMediaFlowModel shareMediaFlowModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(shareMediaFlowModel, activity, this, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r8.emit(r3, r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if (r8.emit(r4, r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object wsnPLH(net.one97.paytm.postpaymentsdk.share.model.ShareMediaFlowModel r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r8
            net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel$RFQ3AA8 r0 = (net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel$RFQ3AA8 r0 = new net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel$RFQ3AA8
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            goto L34
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L88
        L38:
            java.lang.Object r7 = r0.L$0
            net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel r7 = (net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L57
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r7 = r7.getUserPhone()
            if (r7 == 0) goto L88
            el.MY3jR r8 = r6.whatsAppShareUseCase
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r8 = r8.eszJ2B0a(r7, r0)
            if (r8 != r1) goto L56
            goto L87
        L56:
            r7 = r6
        L57:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r2 = 0
            if (r8 == 0) goto L74
            kotlinx.coroutines.flow.AliKj1I r8 = r7._shareMediaFlowHelper
            bl.MY3jR$AAnYcst r3 = new bl.MY3jR$AAnYcst
            net.one97.paytm.postpaymentsdk.share.model.ShareMediaFlowModel r7 = r7.shareMediaFlowModel
            r3.<init>(r7)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r8.emit(r3, r0)
            if (r7 != r1) goto L88
            goto L87
        L74:
            kotlinx.coroutines.flow.AliKj1I r8 = r7._shareMediaFlowHelper
            bl.MY3jR$MY3jR r4 = new bl.MY3jR$MY3jR
            net.one97.paytm.postpaymentsdk.share.model.ShareMediaFlowModel r7 = r7.shareMediaFlowModel
            r4.<init>(r7)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r7 = r8.emit(r4, r0)
            if (r7 != r1) goto L88
        L87:
            return r1
        L88:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentViewModel.wsnPLH(net.one97.paytm.postpaymentsdk.share.model.ShareMediaFlowModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
