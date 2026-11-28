package com.paytm.android.chat.usecase.groups;

import com.paytm.android.chat.data.models.channels.membersdata.ChannelMemberState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements com.paytm.android.chat.usecase.groups.MY3jR {
    public p672w2.U080F aXYSYCVY;
    public final Map eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.jAM6dcNA(null, null, this);
        }
    }

    public AAnYcst(com.paytm.android.chat.data.repository.RFQ3AA8 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
        this.eLbhX59K = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.paytm.android.chat.usecase.groups.MY3jR
    public Object jAM6dcNA(String str, List list, Continuation continuation) {
        MY3jR mY3jR;
        p672w2.U080F u080f;
        List list2;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        ArrayList arrayList2;
        com.paytm.android.chat.contact.LNd998w lNd998w;
        String strE13FQ6;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objR5PETn = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objR5PETn);
            u080f = this.aXYSYCVY;
            if (u080f == null) {
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                mY3jR.L$0 = list;
                mY3jR.label = 1;
                objR5PETn = rfq3aa8.r5PETn(str, mY3jR);
                if (objR5PETn == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
            } else {
                list2 = list;
            }
            arrayList = new ArrayList();
            if (u080f != null) {
                List<G2.VI3TfJlk> listOqgjooY = u080f.oqgjooY();
                linkedHashSet = new LinkedHashSet();
                for (G2.VI3TfJlk vI3TfJlk : listOqgjooY) {
                    ChannelMemberState channelMemberStateANB31q = vI3TfJlk.aNB31q();
                    strE13FQ6 = vI3TfJlk.e13FQ6();
                    if (strE13FQ6 == null && channelMemberStateANB31q != ChannelMemberState.NONE) {
                        linkedHashSet.add(strE13FQ6);
                    }
                }
                this.eLbhX59K.clear();
                List<com.paytm.android.chat.contact.XbU7b> list3 = list2;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (com.paytm.android.chat.contact.XbU7b xbU7b : list3) {
                    lNd998w = new com.paytm.android.chat.contact.LNd998w(Boxing.boxBoolean(linkedHashSet.contains(xbU7b.getPhnNo())), xbU7b.getPhotoUri(), Boxing.boxBoolean(xbU7b.isSelected()), xbU7b.getName(), xbU7b.getUserId(), xbU7b.getPhnNo(), xbU7b.getFeatureJson(), com.paytm.android.chat.utils.GU39Hcg.osx7Pl0E(null, xbU7b.getPhnNo()), xbU7b.isDividerVisible(), false);
                    if (lNd998w.osx7Pl0E() == null && !this.eLbhX59K.containsKey(lNd998w.osx7Pl0E())) {
                        this.eLbhX59K.put(lNd998w.osx7Pl0E(), lNd998w);
                    }
                    arrayList2.add(lNd998w);
                }
                arrayList.addAll(arrayList2);
            }
            return arrayList;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list2 = (List) mY3jR.L$0;
        ResultKt.throwOnFailure(objR5PETn);
        u080f = (p672w2.U080F) objR5PETn;
        arrayList = new ArrayList();
        if (u080f != null) {
            List<G2.VI3TfJlk> listOqgjooY2 = u080f.oqgjooY();
            linkedHashSet = new LinkedHashSet();
            while (r1.hasNext()) {
                ChannelMemberState channelMemberStateANB31q2 = vI3TfJlk.aNB31q();
                strE13FQ6 = vI3TfJlk.e13FQ6();
                if (strE13FQ6 == null) {
                }
            }
            this.eLbhX59K.clear();
            List<com.paytm.android.chat.contact.XbU7b> list4 = list2;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            while (r2.hasNext()) {
                lNd998w = new com.paytm.android.chat.contact.LNd998w(Boxing.boxBoolean(linkedHashSet.contains(xbU7b.getPhnNo())), xbU7b.getPhotoUri(), Boxing.boxBoolean(xbU7b.isSelected()), xbU7b.getName(), xbU7b.getUserId(), xbU7b.getPhnNo(), xbU7b.getFeatureJson(), com.paytm.android.chat.utils.GU39Hcg.osx7Pl0E(null, xbU7b.getPhnNo()), xbU7b.isDividerVisible(), false);
                if (lNd998w.osx7Pl0E() == null) {
                }
                arrayList2.add(lNd998w);
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    @Override // com.paytm.android.chat.usecase.groups.MY3jR
    public List rJCQt16(com.paytm.android.chat.contact.LNd998w model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Boolean boolZPJpxWz = model.zPJpxWz();
        com.paytm.android.chat.contact.LNd998w lNd998wAXYSYCVY = com.paytm.android.chat.contact.LNd998w.aXYSYCVY(model, null, null, Boolean.valueOf(!(boolZPJpxWz != null ? boolZPJpxWz.booleanValue() : false)), null, null, null, null, null, false, false, 1019, null);
        if (lNd998wAXYSYCVY.osx7Pl0E() != null) {
            this.eLbhX59K.put(lNd998wAXYSYCVY.osx7Pl0E(), lNd998wAXYSYCVY);
        }
        return CollectionsKt.toList(this.eLbhX59K.values());
    }
}
