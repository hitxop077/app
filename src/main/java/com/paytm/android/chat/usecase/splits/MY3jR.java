package com.paytm.android.chat.usecase.splits;

import B2.XbU7b;
import G2.VI3TfJlk;
import com.paytm.android.chat.data.models.channels.membersdata.ChannelMemberState;
import com.paytm.android.chat.data.models.messages.Jg4Z0Io9;
import com.paytm.android.chat.data.models.messages.SplitDataBean;
import com.paytm.android.chat.data.models.messages.SplitStatus;
import com.paytm.android.chat.utils.GU39Hcg;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import p126e3.LNd998w;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements RFQ3AA8 {
    public final LNd998w aXYSYCVY;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eLbhX59K;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eszJ2B0a;
    public final UjGBKKw zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.android.chat.usecase.splits.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1033MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ U080F $channel;
        final /* synthetic */ boolean $isMarkAsPaidEnabled;
        final /* synthetic */ Set<String> $selectedMembersForMarkingAsPaid;
        final /* synthetic */ Jg4Z0Io9 $splitData;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1033MY3jR(Jg4Z0Io9 jg4Z0Io9, U080F u080f, MY3jR mY3jR, boolean z10, Set<String> set, Continuation<? super C1033MY3jR> continuation) {
            super(2, continuation);
            this.$splitData = jg4Z0Io9;
            this.$channel = u080f;
            this.this$0 = mY3jR;
            this.$isMarkAsPaidEnabled = z10;
            this.$selectedMembersForMarkingAsPaid = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1033MY3jR(this.$splitData, this.$channel, this.this$0, this.$isMarkAsPaidEnabled, this.$selectedMembersForMarkingAsPaid, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List arrayList;
            boolean z10;
            Object objZDWsfFRp;
            HashMap map;
            p701x2.LNd998w lNd998w;
            Object obj2;
            boolean z11;
            SplitStatus splitStatusELbhX59K;
            XbU7b xbU7b;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                SplitDataBean splitDataBeanOZ7qYn = this.$splitData.oZ7qYn();
                String s_data = splitDataBeanOZ7qYn != null ? splitDataBeanOZ7qYn.getS_data() : null;
                if (s_data != null) {
                    p701x2.LNd998w lNd998wOG3PNj = this.$channel.oG3PNj();
                    HashMap mapEszJ2B0a = SplitDataBean.MY3jR.zDWsfFRp.eszJ2B0a(s_data);
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.eLbhX59K;
                    String strMyMyVU = this.$channel.myMyVU();
                    this.L$0 = arrayList;
                    this.L$1 = lNd998wOG3PNj;
                    this.L$2 = mapEszJ2B0a;
                    this.label = 1;
                    objZDWsfFRp = rfq3aa8.zDWsfFRp(strMyMyVU, this);
                    if (objZDWsfFRp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map = mapEszJ2B0a;
                    lNd998w = lNd998wOG3PNj;
                } else {
                    z10 = false;
                }
                return CollectionsKt.sorted(this.this$0.osx7Pl0E(arrayList, z10, this.$isMarkAsPaidEnabled, this.$selectedMembersForMarkingAsPaid));
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (HashMap) this.L$2;
            lNd998w = (p701x2.LNd998w) this.L$1;
            arrayList = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            objZDWsfFRp = obj;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : (Iterable) objZDWsfFRp) {
                if (((p552s2.LNd998w) obj3).aXYSYCVY() == ChannelMemberState.LEFT) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((p552s2.LNd998w) it2.next()).eLbhX59K());
            }
            Collection collectionValues = map.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            U080F u080f = this.$channel;
            ArrayList<SplitDataBean.MY3jR> arrayList4 = new ArrayList();
            for (Object obj4 : collectionValues) {
                SplitDataBean.MY3jR mY3jR = (SplitDataBean.MY3jR) obj4;
                List<VI3TfJlk> listOqgjooY = u080f.oqgjooY();
                if (!(listOqgjooY instanceof Collection) || !listOqgjooY.isEmpty()) {
                    for (VI3TfJlk vI3TfJlk : listOqgjooY) {
                        if (CollectionsKt.contains(arrayList3, vI3TfJlk.aXYSYCVY()) && Intrinsics.areEqual(vI3TfJlk.aXYSYCVY(), mY3jR.aXYSYCVY())) {
                            arrayList4.add(obj4);
                            break;
                        }
                    }
                }
            }
            List listOqgjooY2 = this.$channel.oqgjooY();
            Jg4Z0Io9 jg4Z0Io9 = this.$splitData;
            MY3jR mY3jR2 = this.this$0;
            Iterator it3 = listOqgjooY2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj2 = null;
                    break;
                }
                Object next = it3.next();
                VI3TfJlk vI3TfJlk2 = (VI3TfJlk) next;
                if (Intrinsics.areEqual(vI3TfJlk2.aXYSYCVY(), jg4Z0Io9.sendId) && Intrinsics.areEqual(vI3TfJlk2.aXYSYCVY(), mY3jR2.eszJ2B0a.getUserId())) {
                    obj2 = next;
                    break;
                }
            }
            boolean z12 = obj2 != null;
            List<VI3TfJlk> listOqgjooY3 = this.$channel.oqgjooY();
            Jg4Z0Io9 jg4Z0Io10 = this.$splitData;
            MY3jR mY3jR3 = this.this$0;
            U080F u080f2 = this.$channel;
            for (VI3TfJlk vI3TfJlk3 : listOqgjooY3) {
                if (!CollectionsKt.contains(arrayList3, vI3TfJlk3.aXYSYCVY())) {
                    String strAXYSYCVY = vI3TfJlk3.aXYSYCVY();
                    boolean zAreEqual = Intrinsics.areEqual(strAXYSYCVY, jg4Z0Io10.sendId);
                    SplitDataBean.MY3jR mY3jR4 = (SplitDataBean.MY3jR) map.get(strAXYSYCVY);
                    double dEszJ2B0a = mY3jR4 != null ? mY3jR4.eszJ2B0a() : 0.0d;
                    if (dEszJ2B0a > 0.0d || zAreEqual) {
                        if (dEszJ2B0a == 0.0d || zAreEqual) {
                            splitStatusELbhX59K = SplitStatus.PAID;
                        } else if (mY3jR4 == null || (splitStatusELbhX59K = mY3jR4.eLbhX59K()) == null) {
                            splitStatusELbhX59K = SplitStatus.PENDING;
                        }
                        SplitStatus splitStatus = splitStatusELbhX59K;
                        if (Intrinsics.areEqual(strAXYSYCVY, mY3jR3.eszJ2B0a.getUserId())) {
                            String mobileNumber = mY3jR3.eszJ2B0a.getMobileNumber();
                            String strOsx7Pl0E = GU39Hcg.osx7Pl0E(mY3jR3.aXYSYCVY.dUI84(), mY3jR3.eszJ2B0a.getMobileNumber());
                            String strAjI4U = vI3TfJlk3.ajI4U(u080f2.fIz14cTt(), vI3TfJlk3.ydGaB1bU());
                            if (strAjI4U == null) {
                                strAjI4U = mY3jR3.aXYSYCVY.yxejkub();
                            }
                            xbU7b = new XbU7b(null, strAXYSYCVY, "You", mobileNumber, strOsx7Pl0E, strAjI4U, dEszJ2B0a, splitStatus, false, false, false, false, zAreEqual, true, false, null, false, false, vI3TfJlk3.iQPti(), vI3TfJlk3.rE2D9ww(), null, 1298177, null);
                        } else {
                            String str = strAXYSYCVY == null ? "" : strAXYSYCVY;
                            String strOZ7qYn = lNd998w.oZ7qYn(strAXYSYCVY);
                            String str2 = strOZ7qYn == null ? "" : strOZ7qYn;
                            String strELbhX59K = lNd998w.eLbhX59K(strAXYSYCVY);
                            String str3 = strELbhX59K == null ? "" : strELbhX59K;
                            String strZPJpxWz = u080f2.oG3PNj().zPJpxWz(strAXYSYCVY);
                            String str4 = strZPJpxWz == null ? "" : strZPJpxWz;
                            String strJAM6dcNA = lNd998w.jAM6dcNA(strAXYSYCVY);
                            xbU7b = new XbU7b(null, str, str2, str3, str4, strJAM6dcNA == null ? "" : strJAM6dcNA, dEszJ2B0a, splitStatus, false, false, false, false, zAreEqual, false, false, null, false, false, vI3TfJlk3.iQPti(), vI3TfJlk3.rE2D9ww(), null, 1306369, null);
                        }
                        arrayList.add(xbU7b);
                    }
                }
            }
            U080F u080f3 = this.$channel;
            Jg4Z0Io9 jg4Z0Io11 = this.$splitData;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            for (SplitDataBean.MY3jR mY3jR5 : arrayList4) {
                List listOqgjooY4 = u080f3.oqgjooY();
                if (!(listOqgjooY4 instanceof Collection) || !listOqgjooY4.isEmpty()) {
                    Iterator it4 = listOqgjooY4.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z11 = false;
                            break;
                        }
                        VI3TfJlk vI3TfJlk4 = (VI3TfJlk) it4.next();
                        if (Intrinsics.areEqual(vI3TfJlk4.aXYSYCVY(), mY3jR5.aXYSYCVY()) && vI3TfJlk4.rE2D9ww()) {
                            z11 = true;
                            break;
                        }
                    }
                } else {
                    z11 = false;
                    break;
                }
                String strAXYSYCVY2 = mY3jR5.aXYSYCVY();
                String strOZ7qYn2 = lNd998w.oZ7qYn(mY3jR5.aXYSYCVY());
                arrayList5.add(new XbU7b(null, strAXYSYCVY2, strOZ7qYn2 == null ? "" : strOZ7qYn2, "", "", "", mY3jR5.eszJ2B0a(), mY3jR5.eLbhX59K(), false, false, false, false, Intrinsics.areEqual(mY3jR5.aXYSYCVY(), jg4Z0Io11.sendId), false, false, null, false, false, "", z11, null, 1306113, null));
            }
            arrayList.addAll(arrayList5);
            z10 = z12;
            return CollectionsKt.sorted(this.this$0.osx7Pl0E(arrayList, z10, this.$isMarkAsPaidEnabled, this.$selectedMembersForMarkingAsPaid));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<XbU7b>> continuation) {
            return ((C1033MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefUtil, LNd998w utilityUseCase, com.paytm.android.chat.data.repository.RFQ3AA8 repo, UjGBKKw defaultDispatcher) {
        Intrinsics.checkNotNullParameter(sharedPrefUtil, "sharedPrefUtil");
        Intrinsics.checkNotNullParameter(utilityUseCase, "utilityUseCase");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.eszJ2B0a = sharedPrefUtil;
        this.aXYSYCVY = utilityUseCase;
        this.eLbhX59K = repo;
        this.zDWsfFRp = defaultDispatcher;
    }

    @Override // com.paytm.android.chat.usecase.splits.RFQ3AA8
    public Object eszJ2B0a(U080F u080f, Jg4Z0Io9 jg4Z0Io9, boolean z10, Set set, Continuation continuation) {
        return HicDZW.dUI84(this.zDWsfFRp, new C1033MY3jR(jg4Z0Io9, u080f, this, z10, set, null), continuation);
    }

    public final List osx7Pl0E(List list, boolean z10, boolean z11, Set set) {
        if (!z11 || !z10) {
            return list;
        }
        List<XbU7b> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (XbU7b xbU7b : list2) {
            boolean z12 = false;
            xbU7b.z3luKc((xbU7b.nyeBEo() || xbU7b.jdF33N()) ? false : true);
            if (!xbU7b.nyeBEo() && set.contains(xbU7b.zPJpxWz())) {
                z12 = true;
            }
            xbU7b.egsKh(z12);
            arrayList.add(xbU7b);
        }
        return arrayList;
    }
}
