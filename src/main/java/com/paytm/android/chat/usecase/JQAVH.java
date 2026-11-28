package com.paytm.android.chat.usecase;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import p217h2.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH implements HicDZW {
    public final p672w2.U080F aXYSYCVY;
    public final List dUI84;
    public final String eLbhX59K;
    public final List eszJ2B0a;
    public List ivfTYNl;
    public final List osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new MY3jR(this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strOyaOvpOs;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef = new Ref.IntRef();
            List list = JQAVH.this.ivfTYNl;
            String str = this.$query;
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                TPlO3 tPlO3 = (TPlO3) next;
                if (tPlO3.d3penA()) {
                    intRef.element++;
                }
                String strBsO5Vo = tPlO3.bsO5Vo();
                if ((strBsO5Vo != null && StringsKt.contains((CharSequence) strBsO5Vo, (CharSequence) str, true)) || ((strOyaOvpOs = tPlO3.oyaOvpOs()) != null && StringsKt.contains((CharSequence) strOyaOvpOs, (CharSequence) str, true))) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList2.add(TPlO3.dUI84((TPlO3) it3.next(), null, false, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, false, false, false, false, null, false, null, null, null, null, null, null, IntCompanionObject.MAX_VALUE, null));
            }
            return new GU39Hcg(intRef.element == JQAVH.this.oZ7qYn().size(), arrayList2, intRef.element, JQAVH.this.ivfTYNl.size());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super GU39Hcg> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public JQAVH(List groupMembers, p672w2.U080F u080f, String currentUserPhoneNumber, String str) {
        Intrinsics.checkNotNullParameter(groupMembers, "groupMembers");
        Intrinsics.checkNotNullParameter(currentUserPhoneNumber, "currentUserPhoneNumber");
        this.eszJ2B0a = groupMembers;
        this.aXYSYCVY = u080f;
        this.eLbhX59K = currentUserPhoneNumber;
        this.zDWsfFRp = str;
        List listRjljd6i = rjljd6i();
        this.ivfTYNl = listRjljd6i;
        this.osx7Pl0E = listRjljd6i;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listRjljd6i) {
            if (Intrinsics.areEqual(((TPlO3) obj).f4bPf(), Boolean.FALSE)) {
                arrayList.add(obj);
            }
        }
        this.dUI84 = arrayList;
    }

    @Override // com.paytm.android.chat.usecase.HicDZW
    public GU39Hcg aXYSYCVY(TPlO3 user) {
        Intrinsics.checkNotNullParameter(user, "user");
        List<TPlO3> list = this.ivfTYNl;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i10 = 0;
        for (TPlO3 tPlO3DUI84 : list) {
            if (Intrinsics.areEqual(user.rJCQt16(), tPlO3DUI84.rJCQt16())) {
                tPlO3DUI84 = TPlO3.dUI84(tPlO3DUI84, null, false, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, false, false, false, !tPlO3DUI84.d3penA(), null, false, null, null, null, null, null, null, 2143289343, null);
            }
            if (tPlO3DUI84.d3penA()) {
                i10++;
            }
            arrayList.add(tPlO3DUI84);
        }
        this.ivfTYNl = arrayList;
        return new GU39Hcg(i10 == this.dUI84.size(), CollectionsKt.toList(this.ivfTYNl), i10, this.ivfTYNl.size());
    }

    @Override // com.paytm.android.chat.usecase.HicDZW
    public GU39Hcg eLbhX59K() {
        List list = this.ivfTYNl;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(TPlO3.dUI84((TPlO3) it2.next(), null, false, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, false, false, false, true, null, false, null, null, null, null, null, null, 2143289343, null));
        }
        this.ivfTYNl = arrayList;
        return new GU39Hcg(true, this.ivfTYNl, this.dUI84.size(), this.ivfTYNl.size());
    }

    @Override // com.paytm.android.chat.usecase.HicDZW
    public List eszJ2B0a(String currentSenderBirdId, p701x2.AAnYcst aAnYcst) {
        String strZPJpxWz;
        Intrinsics.checkNotNullParameter(currentSenderBirdId, "currentSenderBirdId");
        List list = this.ivfTYNl;
        ArrayList<TPlO3> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((TPlO3) obj).d3penA()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (TPlO3 tPlO3 : arrayList) {
            String strRJCQt16 = tPlO3.rJCQt16();
            if (strRJCQt16 == null) {
                strRJCQt16 = "";
            }
            String strRJCQt17 = tPlO3.rJCQt16();
            if (strRJCQt17 == null) {
                strRJCQt17 = "";
            }
            String strOyaOvpOs = tPlO3.oyaOvpOs();
            if (strOyaOvpOs == null) {
                strOyaOvpOs = "";
            }
            String strBsO5Vo = tPlO3.bsO5Vo();
            if (strBsO5Vo == null) {
                strBsO5Vo = "";
            }
            if (aAnYcst == null || (strZPJpxWz = aAnYcst.zPJpxWz(tPlO3.rJCQt16())) == null) {
                strZPJpxWz = "";
            }
            String strEImdmIyv = tPlO3.eImdmIyv();
            String str = strEImdmIyv != null ? strEImdmIyv : "";
            boolean zAreEqual = Intrinsics.areEqual(currentSenderBirdId, tPlO3.rJCQt16());
            Boolean boolF4bPf = tPlO3.f4bPf();
            arrayList2.add(new B2.XbU7b(strRJCQt16, strRJCQt17, strOyaOvpOs, strBsO5Vo, strZPJpxWz, str, 0.0d, null, false, false, false, false, false, zAreEqual, false, null, false, false, null, boolF4bPf != null ? boolF4bPf.booleanValue() : false, tPlO3.yxejkub(), 516032, null));
        }
        return arrayList2;
    }

    @Override // com.paytm.android.chat.usecase.HicDZW
    public Object ivfTYNl(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p310k3.MY3jR.eszJ2B0a(), new MY3jR(str, null), continuation);
    }

    public final List oZ7qYn() {
        return this.dUI84;
    }

    @Override // com.paytm.android.chat.usecase.HicDZW
    public List osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final List rjljd6i() {
        String strZPJpxWz;
        p701x2.LNd998w lNd998wOG3PNj;
        ArrayList arrayList = new ArrayList();
        CollectionsKt.getLastIndex(this.eszJ2B0a);
        for (B2.XbU7b xbU7b : this.eszJ2B0a) {
            String strZPJpxWz2 = xbU7b.zPJpxWz();
            String strQLLw0g = xbU7b.qLLw0g();
            String strUYRSwDm = xbU7b.uYRSwDm();
            boolean zOyaOvpOs = xbU7b.oyaOvpOs();
            boolean zMK94T = xbU7b.mK94T();
            String strYxejkub = xbU7b.yxejkub();
            boolean z10 = !xbU7b.eTQUrp();
            boolean zETQUrp = xbU7b.eTQUrp();
            if (xbU7b.eTQUrp()) {
                strZPJpxWz = com.paytm.android.chat.utils.GU39Hcg.osx7Pl0E(this.zDWsfFRp, this.eLbhX59K);
            } else {
                p672w2.U080F u080f = this.aXYSYCVY;
                strZPJpxWz = (u080f == null || (lNd998wOG3PNj = u080f.oG3PNj()) == null) ? null : lNd998wOG3PNj.zPJpxWz(xbU7b.zPJpxWz());
            }
            arrayList.add(new TPlO3(strZPJpxWz2, zMK94T, null, strUYRSwDm, null, null, null, null, false, null, false, false, null, strQLLw0g, strYxejkub, null, null, null, null, zOyaOvpOs, zETQUrp, z10, true, strZPJpxWz, false, null, null, Boolean.valueOf(xbU7b.jdF33N()), null, xbU7b.q1ORKN(), null, 1460117492, null));
        }
        return arrayList;
    }

    @Override // com.paytm.android.chat.usecase.HicDZW
    public GU39Hcg zDWsfFRp(String currentSenderBirdId) {
        Intrinsics.checkNotNullParameter(currentSenderBirdId, "currentSenderBirdId");
        List<TPlO3> list = this.ivfTYNl;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TPlO3 tPlO3DUI84 : list) {
            if (!Intrinsics.areEqual(currentSenderBirdId, tPlO3DUI84.rJCQt16())) {
                tPlO3DUI84 = TPlO3.dUI84(tPlO3DUI84, null, false, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, false, false, false, false, null, false, null, null, null, null, null, null, 2143289343, null);
            }
            arrayList.add(tPlO3DUI84);
        }
        this.ivfTYNl = arrayList;
        List list2 = this.ivfTYNl;
        return new GU39Hcg(false, list2, 1, list2.size());
    }
}
