package net.one97.paytm.vipcashback.helper;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.common.entity.vipcashback.CashbackMergeCardBase;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public static final C2097MY3jR zDWsfFRp = new C2097MY3jR(null);
    public static final int ivfTYNl = 8;
    public final ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();
    public final List aXYSYCVY = CollectionsKt.listOf(EventType.STOREFRONT_EVENT);
    public final RFQ3AA8 eLbhX59K = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p720xm.AAnYcst.values().length];
            try {
                iArr[p720xm.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Context context, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new Bv3FS(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                    if (commonUtility.m7KrVcu() != null) {
                        ArrayList arrayListM7KrVcu = commonUtility.m7KrVcu();
                        return arrayListM7KrVcu != null ? arrayListM7KrVcu : new ArrayList();
                    }
                    MY3jR mY3jR = MY3jR.this;
                    Context context = this.$context;
                    this.label = 1;
                    obj = mY3jR.zPJpxWz(context, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                MY3jR.this.eszJ2B0a.remove("referral");
                return list;
            } catch (Exception e10) {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("ActiveOfferWidgetImpl", "getReferralItemsOrCache: API call failed", e10);
                return new ArrayList();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<? extends Item>> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Context context, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new GU39Hcg(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                    if (commonUtility.rJCQt16() != null) {
                        ArrayList arrayListRJCQt16 = commonUtility.rJCQt16();
                        return arrayListRJCQt16 != null ? arrayListRJCQt16 : new ArrayList();
                    }
                    MY3jR mY3jR = MY3jR.this;
                    Context context = this.$context;
                    this.label = 1;
                    obj = mY3jR.oZ7qYn(context, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                MY3jR.this.eszJ2B0a.remove("active");
                return list;
            } catch (Exception e10) {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("ActiveOfferWidgetImpl", "getActiveOfferDataOnly: API call failed", e10);
                return new ArrayList();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super List<? extends Item>> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.zPJpxWz(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                ((Throwable) this.L$1).getMessage();
                ArrayList arrayList = new ArrayList();
                this.L$0 = null;
                this.label = 1;
                if (jqavh.emit(arrayList, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            JQAVH jqavh2 = new JQAVH(continuation);
            jqavh2.L$0 = jqavh;
            jqavh2.L$1 = th2;
            return jqavh2.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.dUI84(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.helper.MY3jR$Lx1jI$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2095MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.vipcashback.helper.MY3jR$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C2096MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C2096MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C2095MY3jR.this.emit(null, this);
                }
            }

            public C2095MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C2096MY3jR c2096MY3jR;
                ArrayList arrayList;
                net.one97.paytm.referral.model.VI3TfJlk data;
                ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals;
                String referralRewardRemaining;
                String reminderText;
                String statusImageUrl;
                ArrayList<net.one97.paytm.referral.model.Bv3FS> collectibleList;
                ArrayList<net.one97.paytm.referral.model.Bv3FS> collectibleList2;
                String deeplinkUrl;
                if (continuation instanceof C2096MY3jR) {
                    c2096MY3jR = (C2096MY3jR) continuation;
                    int i10 = c2096MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c2096MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c2096MY3jR = new C2096MY3jR(continuation);
                    }
                } else {
                    c2096MY3jR = new C2096MY3jR(continuation);
                }
                Object obj2 = c2096MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c2096MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    p720xm.MY3jR mY3jR = (p720xm.MY3jR) obj;
                    if (AAnYcst.eszJ2B0a[mY3jR.zDWsfFRp().ordinal()] == 1) {
                        arrayList = new ArrayList();
                        net.one97.paytm.referral.model.Gyx10a gyx10a = (net.one97.paytm.referral.model.Gyx10a) mY3jR.eszJ2B0a();
                        if (gyx10a != null && (data = gyx10a.getData()) != null && (referrals = data.getReferrals()) != null) {
                            for (net.one97.paytm.referral.model.SFMiYa sFMiYa : referrals) {
                                Item item = new Item();
                                item.setmId(String.valueOf(p497q7.ZQB7k.eszJ2B0a.ivfTYNl()));
                                String str = "";
                                if (sFMiYa == null || (referralRewardRemaining = sFMiYa.getReferralRewardRemaining()) == null) {
                                    referralRewardRemaining = "";
                                }
                                item.setmName(referralRewardRemaining);
                                if (sFMiYa == null || (reminderText = sFMiYa.getReminderText()) == null) {
                                    reminderText = "";
                                }
                                item.setItemSubtitle(reminderText);
                                if (sFMiYa == null || (statusImageUrl = sFMiYa.getStatusImageUrl()) == null) {
                                    statusImageUrl = "";
                                }
                                item.setmImageUrl(statusImageUrl);
                                if (sFMiYa != null && (deeplinkUrl = sFMiYa.getDeeplinkUrl()) != null) {
                                    str = deeplinkUrl;
                                }
                                item.setUrl(str);
                                int redeemed = 0;
                                if (sFMiYa != null && (collectibleList2 = sFMiYa.getCollectibleList()) != null) {
                                    Iterator<T> it2 = collectibleList2.iterator();
                                    while (it2.hasNext()) {
                                        redeemed += ((net.one97.paytm.referral.model.Bv3FS) it2.next()).getRedeemed();
                                    }
                                }
                                item.setmMinQuantity(redeemed);
                                Ref.IntRef intRef = new Ref.IntRef();
                                if (sFMiYa != null && (collectibleList = sFMiYa.getCollectibleList()) != null) {
                                    Iterator<T> it3 = collectibleList.iterator();
                                    while (it3.hasNext()) {
                                        intRef.element += ((net.one97.paytm.referral.model.Bv3FS) it3.next()).getMaxCount();
                                    }
                                }
                                int i12 = intRef.element;
                                if (i12 == 0) {
                                    i12 = 1;
                                }
                                item.setmMaxQuantity(i12);
                                arrayList.add(item);
                            }
                        }
                        CommonUtility.eszJ2B0a.oG3PNj(arrayList);
                    } else {
                        Objects.toString(mY3jR.zDWsfFRp());
                        arrayList = new ArrayList();
                    }
                    c2096MY3jR.label = 1;
                    if (jqavh.emit(arrayList, c2096MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public Lx1jI(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C2095MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.helper.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2097MY3jR {
        public /* synthetic */ C2097MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2097MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.oZ7qYn(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements com.paytm.eventflux.sdk.JQAVH {
        @Override // com.paytm.eventflux.sdk.JQAVH
        public String getPublisherName() {
            return "JarvisCashbackHelper";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.helper.MY3jR$W7Cnq5$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2098MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.vipcashback.helper.MY3jR$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C2099MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C2099MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C2098MY3jR.this.emit(null, this);
                }
            }

            public C2098MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C2099MY3jR c2099MY3jR;
                ArrayList arrayList;
                p411nc.MY3jR newOfferData;
                String newOffersImageUrl;
                String strValueOf;
                String offerTextOverride;
                p411nc.NUIvmoc info;
                p411nc.MY3jR campaign;
                String campaignDetailDeeplink;
                p411nc.NUIvmoc info2;
                ArrayList<p411nc.RFQ3AA8> transactions;
                p411nc.NUIvmoc info3;
                ArrayList<p411nc.RFQ3AA8> transactions2;
                p411nc.NUIvmoc info4;
                p411nc.MY3jR campaign2;
                p411nc.Jg4Z0Io9 activeOfferData;
                p411nc.NUIvmoc info5;
                p411nc.MY3jR campaign3;
                if (continuation instanceof C2099MY3jR) {
                    c2099MY3jR = (C2099MY3jR) continuation;
                    int i10 = c2099MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c2099MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c2099MY3jR = new C2099MY3jR(continuation);
                    }
                } else {
                    c2099MY3jR = new C2099MY3jR(continuation);
                }
                Object obj2 = c2099MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c2099MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    net.one97.paytm.vipcashback.helper.XbU7b xbU7b = (net.one97.paytm.vipcashback.helper.XbU7b) obj;
                    if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                        net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8 rfq3aa8 = (net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b;
                        if (rfq3aa8.eszJ2B0a() instanceof CashbackMergeCardBase) {
                            net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data = ((CashbackMergeCardBase) rfq3aa8.eszJ2B0a()).getData();
                            ArrayList<net.one97.paytm.v2.features.cashbacklanding.model.MY3jR> cardOfferDataList = data != null ? data.getCardOfferDataList() : null;
                            arrayList = new ArrayList();
                            if (cardOfferDataList != null) {
                                for (net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jR : cardOfferDataList) {
                                    Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.model.CardOfferData");
                                    Item item = new Item();
                                    String str = "";
                                    if (!"ACTIVE_OFFER".equals(mY3jR.getCardType()) ? (newOfferData = mY3jR.getNewOfferData()) == null || (newOffersImageUrl = newOfferData.getNewOffersImageUrl()) == null : (activeOfferData = mY3jR.getActiveOfferData()) == null || (info5 = activeOfferData.getInfo()) == null || (campaign3 = info5.getCampaign()) == null || (newOffersImageUrl = campaign3.getNewOffersImageUrl()) == null) {
                                        newOffersImageUrl = "";
                                    }
                                    item.setmImageUrl(newOffersImageUrl);
                                    if ("ACTIVE_OFFER".equals(mY3jR.getCardType())) {
                                        p411nc.Jg4Z0Io9 activeOfferData2 = mY3jR.getActiveOfferData();
                                        if (activeOfferData2 == null || (strValueOf = activeOfferData2.getId()) == null) {
                                            strValueOf = "";
                                        }
                                    } else {
                                        p411nc.MY3jR newOfferData2 = mY3jR.getNewOfferData();
                                        strValueOf = String.valueOf(newOfferData2 != null ? Boxing.boxInt(newOfferData2.getId()) : null);
                                    }
                                    item.setmId(strValueOf);
                                    p411nc.Jg4Z0Io9 activeOfferData3 = mY3jR.getActiveOfferData();
                                    if (activeOfferData3 == null || (info4 = activeOfferData3.getInfo()) == null || (campaign2 = info4.getCampaign()) == null || (offerTextOverride = campaign2.getOfferTextOverride()) == null) {
                                        offerTextOverride = "";
                                    }
                                    item.setmName(offerTextOverride);
                                    String message = mY3jR.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    item.setItemSubtitle(message);
                                    p411nc.Jg4Z0Io9 activeOfferData4 = mY3jR.getActiveOfferData();
                                    int i12 = 0;
                                    int size = (activeOfferData4 == null || (info3 = activeOfferData4.getInfo()) == null || (transactions2 = info3.getTransactions()) == null) ? 0 : transactions2.size();
                                    if (size == 0) {
                                        size = 1;
                                    }
                                    p411nc.Jg4Z0Io9 activeOfferData5 = mY3jR.getActiveOfferData();
                                    if (activeOfferData5 != null && (info2 = activeOfferData5.getInfo()) != null && (transactions = info2.getTransactions()) != null) {
                                        Iterator<T> it2 = transactions.iterator();
                                        while (it2.hasNext()) {
                                            if (Intrinsics.areEqual(((p411nc.RFQ3AA8) it2.next()).getStatus(), Zp.RFQ3AA8.Bv3FS.eszJ2B0a.aXYSYCVY()) && i12 <= size) {
                                                i12++;
                                            }
                                        }
                                    }
                                    item.setmMinQuantity(i12);
                                    item.setmMaxQuantity(size);
                                    p411nc.Jg4Z0Io9 activeOfferData6 = mY3jR.getActiveOfferData();
                                    if (activeOfferData6 != null && (info = activeOfferData6.getInfo()) != null && (campaign = info.getCampaign()) != null && (campaignDetailDeeplink = campaign.getCampaignDetailDeeplink()) != null) {
                                        str = campaignDetailDeeplink;
                                    }
                                    item.setmUrl(str);
                                    arrayList.add(item);
                                }
                            }
                            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                            ArrayList arrayListRJCQt16 = commonUtility.rJCQt16();
                            if (arrayListRJCQt16 != null) {
                                arrayListRJCQt16.clear();
                            }
                            commonUtility.cn2fu(arrayList);
                        } else {
                            arrayList = new ArrayList();
                        }
                    } else if ((xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) || (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd)) {
                        arrayList = new ArrayList();
                    } else {
                        Objects.toString(xbU7b);
                        arrayList = new ArrayList();
                    }
                    c2099MY3jR.label = 1;
                    if (jqavh.emit(arrayList, c2099MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public W7Cnq5(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C2098MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                ((Throwable) this.L$1).getMessage();
                ArrayList arrayList = new ArrayList();
                this.L$0 = null;
                this.label = 1;
                if (jqavh.emit(arrayList, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            XbU7b xbU7b = new XbU7b(continuation);
            xbU7b.L$0 = jqavh;
            xbU7b.L$1 = th2;
            return xbU7b.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object dUI84(String str, View view, IVerticalCallbackListener iVerticalCallbackListener, Context context, Continuation continuation) {
        LNd998w lNd998w;
        String str2;
        MY3jR mY3jR;
        String str3;
        MY3jR mY3jR2;
        String str4;
        boolean z10;
        Context context2;
        MY3jR mY3jR3;
        SFJsonObject propertiesMap;
        Object orDefault;
        List list;
        Object objQLLw0g;
        List list2;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (context == null) {
                return Unit.INSTANCE;
            }
            String strQ1ORKN = q1ORKN(view);
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            Object obj2 = "";
            if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (orDefault = propertiesMap.getOrDefault("referralAtLast", "")) != null) {
                obj2 = orDefault;
            }
            boolean zZlPyDfl = commonUtility.zlPyDfl(obj2);
            if (iVerticalCallbackListener == null) {
                if (str != null && str.length() != 0) {
                    commonUtility.cn2fu(null);
                    ivfTYNl(str);
                }
                return Unit.INSTANCE;
            }
            commonUtility.eszJ2B0a(strQ1ORKN, iVerticalCallbackListener);
            if (Intrinsics.areEqual(strQ1ORKN, p497q7.SFMiYa.KYC_BOTH)) {
                lNd998w.L$0 = this;
                lNd998w.L$1 = context;
                lNd998w.L$2 = strQ1ORKN;
                lNd998w.Z$0 = zZlPyDfl;
                lNd998w.label = 1;
                Object objRjljd6i = rjljd6i(context, lNd998w);
                if (objRjljd6i != coroutine_suspended) {
                    str4 = strQ1ORKN;
                    obj = objRjljd6i;
                    z10 = zZlPyDfl;
                    context2 = context;
                    mY3jR3 = this;
                    list = (List) obj;
                    lNd998w.L$0 = mY3jR3;
                    lNd998w.L$1 = str4;
                    lNd998w.L$2 = list;
                    lNd998w.Z$0 = z10;
                    lNd998w.label = 2;
                    objQLLw0g = mY3jR3.qLLw0g(context2, lNd998w);
                    if (objQLLw0g != coroutine_suspended) {
                        obj = objQLLw0g;
                        list2 = list;
                        ArrayList arrayListOsx7Pl0E = mY3jR3.osx7Pl0E(list2, (List) obj, z10);
                        mY3jR3.zDWsfFRp(arrayListOsx7Pl0E);
                        mY3jR3.uYRSwDm(str4, arrayListOsx7Pl0E);
                    }
                }
            } else if (Intrinsics.areEqual(strQ1ORKN, "referral")) {
                lNd998w.L$0 = this;
                lNd998w.L$1 = strQ1ORKN;
                lNd998w.label = 3;
                Object objQLLw0g2 = qLLw0g(context, lNd998w);
                if (objQLLw0g2 != coroutine_suspended) {
                    obj = objQLLw0g2;
                    str3 = strQ1ORKN;
                    mY3jR2 = this;
                    mY3jR2.uYRSwDm(str3, (List) obj);
                }
            } else {
                lNd998w.L$0 = this;
                lNd998w.L$1 = strQ1ORKN;
                lNd998w.label = 4;
                Object objRjljd6i2 = rjljd6i(context, lNd998w);
                if (objRjljd6i2 != coroutine_suspended) {
                    obj = objRjljd6i2;
                    str2 = strQ1ORKN;
                    mY3jR = this;
                    List list3 = (List) obj;
                    mY3jR.zDWsfFRp(list3);
                    mY3jR.uYRSwDm(str2, list3);
                }
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            z10 = lNd998w.Z$0;
            String str5 = (String) lNd998w.L$2;
            Context context3 = (Context) lNd998w.L$1;
            MY3jR mY3jR4 = (MY3jR) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            str4 = str5;
            context2 = context3;
            mY3jR3 = mY3jR4;
            list = (List) obj;
            lNd998w.L$0 = mY3jR3;
            lNd998w.L$1 = str4;
            lNd998w.L$2 = list;
            lNd998w.Z$0 = z10;
            lNd998w.label = 2;
            objQLLw0g = mY3jR3.qLLw0g(context2, lNd998w);
            if (objQLLw0g != coroutine_suspended) {
                obj = objQLLw0g;
                list2 = list;
            }
            return coroutine_suspended;
        }
        if (i11 == 2) {
            z10 = lNd998w.Z$0;
            list2 = (List) lNd998w.L$2;
            str4 = (String) lNd998w.L$1;
            mY3jR3 = (MY3jR) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i11 == 3) {
            str3 = (String) lNd998w.L$1;
            mY3jR2 = (MY3jR) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR2.uYRSwDm(str3, (List) obj);
        } else {
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) lNd998w.L$1;
            mY3jR = (MY3jR) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            List list4 = (List) obj;
            mY3jR.zDWsfFRp(list4);
            mY3jR.uYRSwDm(str2, list4);
        }
        ArrayList arrayListOsx7Pl0E2 = mY3jR3.osx7Pl0E(list2, (List) obj, z10);
        mY3jR3.zDWsfFRp(arrayListOsx7Pl0E2);
        mY3jR3.uYRSwDm(str4, arrayListOsx7Pl0E2);
        return Unit.INSTANCE;
    }

    public final void ivfTYNl(String str) {
        yxejkub();
        SFEventType.SF_WIDGET_LOCAL_REFRESH sf_widget_local_refresh = SFEventType.SF_WIDGET_LOCAL_REFRESH.INSTANCE;
        LogUtils.d("pmlevent", "postEvent : eventType = " + sf_widget_local_refresh + " , tag: " + str);
        com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        EventType eventType = EventType.STOREFRONT_EVENT;
        if (str == null) {
            str = "";
        }
        n1vNRFSd.uTIfLNK0(rfq3aa8, eventType, new SFEventModel(sf_widget_local_refresh, "", null, null, str, null, 44, null));
        mTWLV();
    }

    public final void mTWLV() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this.eLbhX59K);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object oZ7qYn(Context context, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        Object obj;
        ConcurrentMap concurrentMap;
        String str;
        ConcurrentMap concurrentMap2;
        List list;
        Object objPutIfAbsent;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        Object objMK94T = n1vNRFSd2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                str = (String) n1vNRFSd2.L$1;
                concurrentMap = (ConcurrentMap) n1vNRFSd2.L$0;
                ResultKt.throwOnFailure(objMK94T);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) n1vNRFSd2.L$1;
                concurrentMap2 = (ConcurrentMap) n1vNRFSd2.L$0;
                ResultKt.throwOnFailure(objMK94T);
            }
            list = (List) objMK94T;
            objPutIfAbsent = concurrentMap2.putIfAbsent(str, list);
            if (objPutIfAbsent == null) {
                obj = list;
            } else {
                obj = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
            return obj;
        }
        ResultKt.throwOnFailure(objMK94T);
        net.one97.paytm.v2.features.cashbackoffers.repo.HicDZW hicDZW = new net.one97.paytm.v2.features.cashbackoffers.repo.HicDZW(context);
        ConcurrentHashMap concurrentHashMap = this.eszJ2B0a;
        obj = concurrentHashMap.get("active");
        if (obj == null) {
            String str2 = Np.MY3jR.eszJ2B0a;
            String str3 = Np.MY3jR.aXYSYCVY;
            HashMap map = new HashMap();
            n1vNRFSd2.L$0 = concurrentHashMap;
            n1vNRFSd2.L$1 = "active";
            n1vNRFSd2.label = 1;
            Object objAXYSYCVY = hicDZW.aXYSYCVY(str2, str3, "ACTIVE_OFFER,NEW_OFFER", map, n1vNRFSd2);
            if (objAXYSYCVY != coroutine_suspended) {
                concurrentMap = concurrentHashMap;
                str = "active";
                objMK94T = objAXYSYCVY;
            }
            return coroutine_suspended;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return obj;
        kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(new W7Cnq5((kotlinx.coroutines.flow.HicDZW) objMK94T), new XbU7b(null));
        n1vNRFSd2.L$0 = concurrentMap;
        n1vNRFSd2.L$1 = str;
        n1vNRFSd2.label = 2;
        objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZWDUI84, n1vNRFSd2);
        if (objMK94T != coroutine_suspended) {
            concurrentMap2 = concurrentMap;
            list = (List) objMK94T;
            objPutIfAbsent = concurrentMap2.putIfAbsent(str, list);
            if (objPutIfAbsent == null) {
                obj = list;
            } else {
                obj = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
            return obj;
        }
        return coroutine_suspended;
    }

    public final ArrayList osx7Pl0E(List list, List secondList, boolean z10) {
        Intrinsics.checkNotNullParameter(secondList, "secondList");
        ArrayList arrayList = new ArrayList();
        if (z10) {
            if (list != null) {
                arrayList.addAll(list);
            }
            Item item = (Item) CollectionsKt.firstOrNull(secondList);
            if (item != null) {
                arrayList.add(item);
                return arrayList;
            }
        } else {
            Item item2 = (Item) CollectionsKt.firstOrNull(secondList);
            if (item2 != null) {
                arrayList.add(item2);
            }
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        return arrayList;
    }

    public final String q1ORKN(View view) {
        SFJsonObject propertiesMap;
        Object orDefault;
        Object obj = "";
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (orDefault = propertiesMap.getOrDefault("offer_type", "")) != null) {
            obj = orDefault;
        }
        return obj.toString();
    }

    public final Object qLLw0g(Context context, Continuation continuation) {
        return kotlinx.coroutines.YcaGN.dUI84(new Bv3FS(context, null), continuation);
    }

    public final Object rjljd6i(Context context, Continuation continuation) {
        return kotlinx.coroutines.YcaGN.dUI84(new GU39Hcg(context, null), continuation);
    }

    public final void uTIfLNK0(IVerticalCallbackListener iVerticalCallbackListener, List list) {
        if (list.isEmpty()) {
            if (iVerticalCallbackListener != null) {
                iVerticalCallbackListener.onError(new SFVerticalErrorModel("iVerticalCallbackInvocation: no active offer items to display", null, null, null, 14, null));
            }
        } else if (iVerticalCallbackListener != null) {
            iVerticalCallbackListener.onSuccess(list);
        }
    }

    public final void uYRSwDm(String str, List list) {
        IVerticalCallbackListener iVerticalCallbackListener;
        Object orDefault = CommonUtility.eszJ2B0a.jAM6dcNA().getOrDefault(str, new ArrayList());
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        for (WeakReference weakReference : (Iterable) orDefault) {
            if (weakReference != null && (iVerticalCallbackListener = (IVerticalCallbackListener) weakReference.get()) != null) {
                uTIfLNK0(iVerticalCallbackListener, list);
            }
        }
        CommonUtility.eszJ2B0a.jAM6dcNA().put(str, new ArrayList());
    }

    public final void yxejkub() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this.eLbhX59K, this.aXYSYCVY);
    }

    public final void zDWsfFRp(List result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isEmpty()) {
            new Item().setmItemId(-1L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zPJpxWz(Context context, Continuation continuation) {
        HicDZW hicDZW;
        Object obj;
        ConcurrentMap concurrentMap;
        String str;
        ConcurrentMap concurrentMap2;
        List list;
        Object objPutIfAbsent;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        HicDZW hicDZW2 = hicDZW;
        Object objMK94T = hicDZW2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hicDZW2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                str = (String) hicDZW2.L$1;
                concurrentMap = (ConcurrentMap) hicDZW2.L$0;
                ResultKt.throwOnFailure(objMK94T);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) hicDZW2.L$1;
                concurrentMap2 = (ConcurrentMap) hicDZW2.L$0;
                ResultKt.throwOnFailure(objMK94T);
            }
            list = (List) objMK94T;
            objPutIfAbsent = concurrentMap2.putIfAbsent(str, list);
            if (objPutIfAbsent == null) {
                obj = list;
            } else {
                obj = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
            return obj;
        }
        ResultKt.throwOnFailure(objMK94T);
        net.one97.paytm.v2.features.cashbackoffers.repo.HicDZW hicDZW3 = new net.one97.paytm.v2.features.cashbackoffers.repo.HicDZW(context);
        ConcurrentHashMap concurrentHashMap = this.eszJ2B0a;
        obj = concurrentHashMap.get("referral");
        if (obj == null) {
            String strIxFdeR = Tp.N1vNRFSd.eszJ2B0a.ixFdeR();
            hicDZW2.L$0 = concurrentHashMap;
            hicDZW2.L$1 = "referral";
            hicDZW2.label = 1;
            Object objELbhX59K = hicDZW3.eLbhX59K(strIxFdeR, "ACTIVE", "", "", "?pageSize=1", hicDZW2);
            if (objELbhX59K != coroutine_suspended) {
                concurrentMap = concurrentHashMap;
                str = "referral";
                objMK94T = objELbhX59K;
            }
            return coroutine_suspended;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return obj;
        kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(new Lx1jI((kotlinx.coroutines.flow.HicDZW) objMK94T), new JQAVH(null));
        hicDZW2.L$0 = concurrentMap;
        hicDZW2.L$1 = str;
        hicDZW2.label = 2;
        objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZWDUI84, hicDZW2);
        if (objMK94T != coroutine_suspended) {
            concurrentMap2 = concurrentMap;
            list = (List) objMK94T;
            objPutIfAbsent = concurrentMap2.putIfAbsent(str, list);
            if (objPutIfAbsent == null) {
                obj = list;
            } else {
                obj = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
            return obj;
        }
        return coroutine_suspended;
    }
}
