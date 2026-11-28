package net.one97.paytm.vipcashback.pps.utils;

import androidx.appcompat.app.AppCompatActivity;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.vipcashback.pps.viewModel.V4PostTxnCashbackViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w {
    public WeakReference aXYSYCVY;
    public WeakReference eLbhX59K;
    public String eszJ2B0a = "AwardScratchCardOnEventHelper";
    public final ConcurrentHashMap ivfTYNl = new ConcurrentHashMap();
    public final ConcurrentHashMap osx7Pl0E = new ConcurrentHashMap();
    public V4PostTxnCashbackViewModel zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ long $safeDelay;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $source;
        final /* synthetic */ String $txnId;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, LNd998w lNd998w, String str, String str2, String str3, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$safeDelay = j10;
            this.this$0 = lNd998w;
            this.$txnId = str;
            this.$source = str2;
            this.$screenName = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$safeDelay, this.this$0, this.$txnId, this.$source, this.$screenName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.$safeDelay;
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = this.this$0.zDWsfFRp;
            if (v4PostTxnCashbackViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                v4PostTxnCashbackViewModel = null;
            }
            v4PostTxnCashbackViewModel.wsnPLH(this.$txnId, this.$source, this.$screenName, this.this$0.osx7Pl0E);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(LNd998w lNd998w, Triple triple) {
        Object next;
        Object next2;
        WeakReference weakReference;
        Object next3;
        WeakReference weakReference2;
        int iIntValue = ((Number) triple.getFirst()).intValue();
        WeakReference weakReference3 = null;
        if (iIntValue == 1) {
            ArrayList arrayList = (ArrayList) triple.getSecond();
            String str = (String) triple.getThird();
            Set setEntrySet = lNd998w.osx7Pl0E.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator it2 = setEntrySet.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((Map.Entry) next).getKey(), str));
            Map.Entry entry = (Map.Entry) next;
            String str2 = entry != null ? (String) entry.getValue() : null;
            lNd998w.oZ7qYn("STATUS_SUCCESS observed for txnId : " + str2 + " , networkRequestId : " + str);
            if (str2 != null && str2.length() != 0) {
                lNd998w.ivfTYNl.put(str2, CollectionsKt.toList(arrayList));
                WeakReference weakReference4 = lNd998w.eLbhX59K;
                if (weakReference4 != null) {
                    if (weakReference4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("helperRef");
                    } else {
                        weakReference3 = weakReference4;
                    }
                    N1vNRFSd n1vNRFSd = (N1vNRFSd) weakReference3.get();
                    if (n1vNRFSd != null) {
                        n1vNRFSd.scratchCardUpdate(str2, !arrayList.isEmpty());
                    }
                }
            }
        } else if (iIntValue == 2) {
            String str3 = (String) triple.getThird();
            Set setEntrySet2 = lNd998w.osx7Pl0E.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            Iterator it3 = setEntrySet2.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!Intrinsics.areEqual(((Map.Entry) next2).getKey(), str3));
            Map.Entry entry2 = (Map.Entry) next2;
            String str4 = entry2 != null ? (String) entry2.getValue() : null;
            lNd998w.oZ7qYn("STATUS_SUCCESS_WITH_NO_DATA observed for txnId : " + str4 + " , networkRequestId : " + str3);
            if (str4 != null && str4.length() != 0 && (weakReference = lNd998w.eLbhX59K) != null) {
                if (weakReference == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("helperRef");
                } else {
                    weakReference3 = weakReference;
                }
                N1vNRFSd n1vNRFSd2 = (N1vNRFSd) weakReference3.get();
                if (n1vNRFSd2 != null) {
                    n1vNRFSd2.scratchCardUpdate(str4, false);
                }
            }
        } else if (iIntValue == 3) {
            String str5 = (String) triple.getThird();
            Set setEntrySet3 = lNd998w.osx7Pl0E.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet3, "<get-entries>(...)");
            Iterator it4 = setEntrySet3.iterator();
            do {
                if (!it4.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it4.next();
            } while (!Intrinsics.areEqual(((Map.Entry) next3).getKey(), str5));
            Map.Entry entry3 = (Map.Entry) next3;
            String str6 = entry3 != null ? (String) entry3.getValue() : null;
            lNd998w.oZ7qYn("STATUS_ERROR observed for txnId : " + str6 + " , networkRequestId : " + str5);
            if (str6 != null && str6.length() != 0 && (weakReference2 = lNd998w.eLbhX59K) != null) {
                if (weakReference2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("helperRef");
                } else {
                    weakReference3 = weakReference2;
                }
                N1vNRFSd n1vNRFSd3 = (N1vNRFSd) weakReference3.get();
                if (n1vNRFSd3 != null) {
                    n1vNRFSd3.scratchCardUpdate(str6, false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final CharSequence q1ORKN(ScratchCardData it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String scratchCardId = it2.scratchCardId;
        Intrinsics.checkNotNullExpressionValue(scratchCardId, "scratchCardId");
        return scratchCardId;
    }

    public static final Unit rJCQt16(LNd998w lNd998w, String scratchCardIdsList) {
        Intrinsics.checkNotNullParameter(scratchCardIdsList, "scratchCardIdsList");
        lNd998w.oZ7qYn("AwardScratchCardOnEventHelper -> listenScratchCardIdSubscriber event received -> scratchCardIdsList received  : " + scratchCardIdsList);
        List listSplit$default = StringsKt.split$default((CharSequence) scratchCardIdsList, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        Set set = CollectionsKt.toSet(arrayList2);
        lNd998w.oZ7qYn("Parsed scratch card IDs to remove: " + set);
        if (set.isEmpty()) {
            lNd998w.oZ7qYn("No valid scratch card IDs to remove");
            return Unit.INSTANCE;
        }
        Set<Map.Entry> setEntrySet = lNd998w.ivfTYNl.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            String str = (String) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            List list = (List) value;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                ScratchCardData scratchCardData = (ScratchCardData) obj2;
                boolean zContains = set.contains(scratchCardData.scratchCardId);
                if (zContains) {
                    lNd998w.oZ7qYn("Removing scratch card: " + scratchCardData.scratchCardId + " from txnId: " + str);
                }
                if (!zContains) {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList3.size() != list.size()) {
                lNd998w.ivfTYNl.put(str, arrayList3);
                lNd998w.oZ7qYn("Updated txnId: " + str + ", removed " + (list.size() - arrayList3.size()) + " scratch cards, " + arrayList3.size() + " remaining");
                int iZPJpxWz = lNd998w.zPJpxWz();
                WeakReference weakReference = lNd998w.eLbhX59K;
                if (weakReference != null) {
                    if (weakReference == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("helperRef");
                        weakReference = null;
                    }
                    N1vNRFSd n1vNRFSd = (N1vNRFSd) weakReference.get();
                    if (n1vNRFSd != null) {
                        n1vNRFSd.updateScratchCardCountValue(iZPJpxWz);
                    }
                }
                lNd998w.oZ7qYn("Updated Local counter value after removal: " + iZPJpxWz);
            }
        }
        return Unit.INSTANCE;
    }

    public final void jAM6dcNA() {
        oZ7qYn("onDestroy called");
        WeakReference weakReference = null;
        if (this.zDWsfFRp != null) {
            WeakReference weakReference2 = this.aXYSYCVY;
            if (weakReference2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityRef");
                weakReference2 = null;
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) weakReference2.get();
            if (appCompatActivity != null) {
                V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = this.zDWsfFRp;
                if (v4PostTxnCashbackViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                    v4PostTxnCashbackViewModel = null;
                }
                v4PostTxnCashbackViewModel.getV6SupercashGratificaiton().removeObservers(appCompatActivity);
            }
        }
        this.ivfTYNl.clear();
        this.osx7Pl0E.clear();
        JQAVH.njNibPNp.osx7Pl0E();
        WeakReference weakReference3 = this.aXYSYCVY;
        if (weakReference3 != null) {
            if (weakReference3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityRef");
                weakReference3 = null;
            }
            weakReference3.clear();
        }
        WeakReference weakReference4 = this.eLbhX59K;
        if (weakReference4 != null) {
            if (weakReference4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("helperRef");
            } else {
                weakReference = weakReference4;
            }
            weakReference.clear();
        }
    }

    public final void mTWLV() {
        JQAVH.njNibPNp.eLbhX59K(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LNd998w.rJCQt16(this.njNibPNp, (String) obj);
            }
        });
    }

    public final void oZ7qYn(String str) {
        String str2;
        String buildType = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
        if (buildType != null) {
            int iHashCode = buildType.hashCode();
            if (iHashCode == -1897523141) {
                buildType.equals(SDKConstants.KEY_STAGING_API);
                return;
            }
            if (iHashCode == 95458899) {
                str2 = "debug";
            } else if (iHashCode != 547382528) {
                return;
            } else {
                str2 = "launchtime";
            }
            buildType.equals(str2);
        }
    }

    public final String qLLw0g() {
        Collection collectionValues = this.ivfTYNl.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.flatten(collectionValues), ",", null, null, 0, null, new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LNd998w.q1ORKN((ScratchCardData) obj);
            }
        }, 30, null);
        oZ7qYn("getReceivedScratchedCardIds returned: " + strJoinToString$default);
        return strJoinToString$default;
    }

    public final void rjljd6i(String source, String txnId, String screenName, long j10) {
        androidx.lifecycle.O5Z56VT6 o5z56vt6EszJ2B0a;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        oZ7qYn("fetchScratchCards called with source : " + source + " , txnId : " + txnId);
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = this.zDWsfFRp;
        if (v4PostTxnCashbackViewModel != null) {
            long j11 = j10 <= 0 ? 0L : j10;
            WeakReference weakReference = null;
            if (j11 <= 0) {
                if (v4PostTxnCashbackViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
                    v4PostTxnCashbackViewModel = null;
                }
                v4PostTxnCashbackViewModel.wsnPLH(txnId, source, screenName, this.osx7Pl0E);
                return;
            }
            WeakReference weakReference2 = this.aXYSYCVY;
            if (weakReference2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityRef");
            } else {
                weakReference = weakReference2;
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) weakReference.get();
            if (appCompatActivity == null || (o5z56vt6EszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(appCompatActivity)) == null) {
                return;
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new MY3jR(j11, this, txnId, source, screenName, null), 3, null);
        }
    }

    public final void rtsRj() {
        WeakReference weakReference = this.aXYSYCVY;
        if (weakReference == null) {
            oZ7qYn("activityRef is not initialized");
            return;
        }
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityRef");
            weakReference = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) weakReference.get();
        if (appCompatActivity == null) {
            oZ7qYn("tapOnScratchCard failed: Activity reference is null");
            return;
        }
        String strQLLw0g = qLLw0g();
        String str = Tp.N1vNRFSd.eszJ2B0a.fk0tr() + "&scIds=" + strQLLw0g;
        oZ7qYn("tapOnScratchCard called with deeplink: " + str);
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(appCompatActivity, str);
    }

    public final Triple uTIfLNK0(String txnId) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        ArrayList arrayList = new ArrayList();
        List list = (List) this.ivfTYNl.get(txnId);
        if (list != null) {
            oZ7qYn("getScratchCardData called for txnId : " + txnId);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((ScratchCardData) it2.next()).scratch_card_image);
            }
        }
        return new Triple(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder), arrayList, Integer.valueOf(zPJpxWz()));
    }

    public final void uYRSwDm(AppCompatActivity appCompactActivity, N1vNRFSd awardScratchCardOnEventInterface) {
        Intrinsics.checkNotNullParameter(appCompactActivity, "appCompactActivity");
        Intrinsics.checkNotNullParameter(awardScratchCardOnEventInterface, "awardScratchCardOnEventInterface");
        oZ7qYn("AwardScratchCardOnEventHelper init called");
        this.aXYSYCVY = new WeakReference(appCompactActivity);
        this.eLbhX59K = new WeakReference(awardScratchCardOnEventInterface);
        WeakReference weakReference = this.aXYSYCVY;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityRef");
            weakReference = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) weakReference.get();
        if (appCompatActivity != null) {
            net.one97.paytm.vipcashback.utils.GMtmhHQ.eszJ2B0a.aXYSYCVY(appCompatActivity, true);
        }
        yxejkub();
        osx7Pl0E();
        mTWLV();
    }

    public final void yxejkub() {
        WeakReference weakReference = this.aXYSYCVY;
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityRef");
            weakReference = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) weakReference.get();
        if (appCompatActivity == null) {
            oZ7qYn("invokeDaggerObject failed: Activity reference is null");
            return;
        }
        p059bq.RFQ3AA8 rfq3aa8EszJ2B0a = p059bq.MY3jR.eszJ2B0a().aXYSYCVY(new p752yp.JQAVH(appCompatActivity)).eLbhX59K(new p089cq.LNd998w(appCompatActivity)).eszJ2B0a();
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModelEszJ2B0a = rfq3aa8EszJ2B0a.eszJ2B0a();
        this.zDWsfFRp = v4PostTxnCashbackViewModelEszJ2B0a;
        if (v4PostTxnCashbackViewModelEszJ2B0a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
        }
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = this.zDWsfFRp;
        if (v4PostTxnCashbackViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
            v4PostTxnCashbackViewModel2 = null;
        }
        rfq3aa8EszJ2B0a.aXYSYCVY(v4PostTxnCashbackViewModel2);
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel3 = this.zDWsfFRp;
        if (v4PostTxnCashbackViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
        } else {
            v4PostTxnCashbackViewModel = v4PostTxnCashbackViewModel3;
        }
        oZ7qYn("AwardScratchCardOnEventHelper -> invokeDaggerObject() called : v4PostTxnCashbackViewModel : " + v4PostTxnCashbackViewModel);
    }

    public final int zPJpxWz() {
        int size = 0;
        if (this.ivfTYNl.isEmpty()) {
            return 0;
        }
        Collection collectionValues = this.ivfTYNl.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            size += ((List) it2.next()).size();
        }
        return size;
    }

    public final void osx7Pl0E() {
        oZ7qYn(lLImZ.tgwVUoXeuJyuBRQ);
        WeakReference weakReference = this.aXYSYCVY;
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityRef");
            weakReference = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) weakReference.get();
        if (appCompatActivity == null) {
            oZ7qYn("attachObserver failed: Activity reference is null");
            return;
        }
        if (this.zDWsfFRp == null) {
            oZ7qYn("attachObserver called - > v4PostTxnCashbackViewModel.isInitialized is not initialized");
            return;
        }
        oZ7qYn("attachObserver called - > v4PostTxnCashbackViewModel.isInitialized");
        V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel2 = this.zDWsfFRp;
        if (v4PostTxnCashbackViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v4PostTxnCashbackViewModel");
        } else {
            v4PostTxnCashbackViewModel = v4PostTxnCashbackViewModel2;
        }
        v4PostTxnCashbackViewModel.getV6SupercashGratificaiton().observe(appCompatActivity, new AAnYcst(new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LNd998w.dUI84(this.njNibPNp, (Triple) obj);
            }
        }));
    }
}
