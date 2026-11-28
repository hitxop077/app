package net.one97.paytm.passbook.search;

import Jg.UthFilterValue;
import Tm.Ulw.WLAGPlVMjw;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.beans.searchFilterV2.DateRange;
import net.one97.paytm.passbook.beans.searchFilterV2.FilterValidation;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p477pi.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SearchFilterMapHandler {
    public final MY3jR aXYSYCVY;
    public HashMap eLbhX59K;
    public final String eszJ2B0a;
    public final QLaNltKD ivfTYNl;
    public final String osx7Pl0E;
    public HashMap zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ List<UthFilter> $filterList;
        final /* synthetic */ boolean $isFromToggle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List<UthFilter> list, boolean z10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$filterList = list;
            this.$isFromToggle = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFilterMapHandler.this.new AAnYcst(this.$filterList, this.$isFromToggle, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14, types: [T, java.util.HashMap] */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.HashMap] */
        /* JADX WARN: Type inference failed for: r0v9, types: [T, java.util.HashMap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UthFilter uthFilter;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SearchFilterMapHandler searchFilterMapHandler = SearchFilterMapHandler.this;
                this.label = 1;
                if (searchFilterMapHandler.jdF33N(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            SearchFilterMapHandler searchFilterMapHandler2 = SearchFilterMapHandler.this;
            objectRef.element = searchFilterMapHandler2.egsKh(searchFilterMapHandler2.bsO5Vo());
            Iterator<T> it2 = this.$filterList.iterator();
            do {
                uthFilter = null;
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((UthFilter) next).getDateRange() == null);
            UthFilter uthFilter2 = (UthFilter) next;
            if (uthFilter2 != null) {
                SearchFilterMapHandler searchFilterMapHandler3 = SearchFilterMapHandler.this;
                DateRange dateRange = uthFilter2.getDateRange();
                String startDate = dateRange != null ? dateRange.getStartDate() : null;
                if (startDate != null && startDate.length() != 0) {
                    DateRange dateRange2 = uthFilter2.getDateRange();
                    String endDate = dateRange2 != null ? dateRange2.getEndDate() : null;
                    if (endDate != null && endDate.length() != 0) {
                        net.one97.paytm.passbook.search.N1vNRFSd.aXYSYCVY(uthFilter2);
                        objectRef.element = searchFilterMapHandler3.jAM6dcNA((HashMap) objectRef.element, uthFilter2);
                    }
                }
            }
            List<UthFilter> list = this.$filterList;
            ListIterator<UthFilter> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                UthFilter uthFilterPrevious = listIterator.previous();
                if (Intrinsics.areEqual(uthFilterPrevious.getRequestParam(), "amountRange")) {
                    uthFilter = uthFilterPrevious;
                    break;
                }
            }
            UthFilter uthFilter3 = uthFilter;
            if (uthFilter3 != null) {
                SearchFilterMapHandler.this.uTIfLNK0((HashMap) objectRef.element, uthFilter3);
            }
            objectRef.element = Lx1jI.eszJ2B0a.eLbhX59K((HashMap) objectRef.element, this.$filterList);
            SearchFilterMapHandler.this.aXYSYCVY.eszJ2B0a((HashMap) objectRef.element, this.$filterList, this.$isFromToggle);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFilterMapHandler.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SearchFilterMapHandler searchFilterMapHandler = SearchFilterMapHandler.this;
            return searchFilterMapHandler.fk0tr(searchFilterMapHandler.gA0EO(searchFilterMapHandler.sMxPLer()));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HashMap<String, HashMap<String, ArrayList<String>>>> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.passbook.search.SearchFilterMapHandler$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1754MY3jR {
            public static /* synthetic */ void eszJ2B0a(MY3jR mY3jR, HashMap map, List list, boolean z10, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearFilterCallback");
                }
                if ((i10 & 1) != 0) {
                    map = null;
                }
                if ((i10 & 2) != 0) {
                    list = null;
                }
                if ((i10 & 4) != 0) {
                    z10 = false;
                }
                mY3jR.aXYSYCVY(map, list, z10);
            }
        }

        void aXYSYCVY(HashMap map, List list, boolean z10);

        void eszJ2B0a(HashMap map, List list, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Fh.LNd998w $chipData;
        final /* synthetic */ List<UthFilter> $filterList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Fh.LNd998w lNd998w, List<UthFilter> list, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$chipData = lNd998w;
            this.$filterList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFilterMapHandler.this.new N1vNRFSd(this.$chipData, this.$filterList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SearchFilterMapHandler searchFilterMapHandler = SearchFilterMapHandler.this;
            searchFilterMapHandler.sgXstV(searchFilterMapHandler.fk0tr(searchFilterMapHandler.gA0EO(searchFilterMapHandler.bsO5Vo())));
            SearchFilterMapHandler.this.ceTXybVl(this.$chipData.rjljd6i(), this.$chipData.zPJpxWz());
            List<UthFilter> list = this.$filterList;
            SearchFilterMapHandler searchFilterMapHandler2 = SearchFilterMapHandler.this;
            Fh.LNd998w lNd998w = this.$chipData;
            for (UthFilter uthFilter : list) {
                boolean zD3penA = searchFilterMapHandler2.d3penA(uthFilter, lNd998w);
                List<UthFilterValue> values = uthFilter.getValues();
                if (values != null) {
                    for (UthFilterValue uthFilterValue : values) {
                        if (zD3penA && lNd998w.oZ7qYn() == Fh.XbU7b.AMOUNT) {
                            uthFilterValue.setAmountValue(null);
                            uthFilterValue.setSelected(false);
                        } else if (Intrinsics.areEqual(uthFilterValue.getDisplayName(), lNd998w.zPJpxWz().getDisplayName())) {
                            uthFilterValue.setSelected(false);
                        }
                    }
                }
                if (uthFilter.getDateRangeSelected() || lNd998w.eLbhX59K() != null) {
                    if (lNd998w.oZ7qYn() == Fh.XbU7b.DATE_RANGE) {
                        uthFilter.setSelected(lNd998w.osx7Pl0E());
                        uthFilter.setDateRange(null);
                        uthFilter.setDateRangeSelected(false);
                        net.one97.paytm.passbook.search.N1vNRFSd.aXYSYCVY(null);
                    }
                }
            }
            SearchFilterMapHandler.this.qLLw0g(this.$filterList, true);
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
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SearchFilterMapHandler.this.jdF33N(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Fh.LNd998w $chipData;
        final /* synthetic */ List<UthFilter> $filterList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Fh.LNd998w lNd998w, List<UthFilter> list, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$chipData = lNd998w;
            this.$filterList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchFilterMapHandler.this.new XbU7b(this.$chipData, this.$filterList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SearchFilterMapHandler searchFilterMapHandler = SearchFilterMapHandler.this;
                searchFilterMapHandler.sgXstV(searchFilterMapHandler.fk0tr(searchFilterMapHandler.gA0EO(searchFilterMapHandler.bsO5Vo())));
                SearchFilterMapHandler.this.ceTXybVl(this.$chipData.rjljd6i(), this.$chipData.zPJpxWz());
                List<UthFilter> list = this.$filterList;
                SearchFilterMapHandler searchFilterMapHandler2 = SearchFilterMapHandler.this;
                Fh.LNd998w lNd998w = this.$chipData;
                for (UthFilter uthFilter : list) {
                    boolean zD3penA = searchFilterMapHandler2.d3penA(uthFilter, lNd998w);
                    List<UthFilterValue> values = uthFilter.getValues();
                    if (values != null) {
                        for (UthFilterValue uthFilterValue : values) {
                            if (zD3penA && lNd998w.oZ7qYn() == Fh.XbU7b.AMOUNT) {
                                if (!lNd998w.osx7Pl0E()) {
                                    uthFilterValue.setAmountValue(null);
                                    uthFilterValue.setSelected(false);
                                } else if (Intrinsics.areEqual(uthFilterValue.getRequestParamValue(), DxFIWmn.maOFzCBpnzZd)) {
                                    uthFilterValue.setAmountValue(lNd998w.ivfTYNl());
                                } else {
                                    uthFilterValue.setAmountValue(lNd998w.zDWsfFRp());
                                }
                                uthFilterValue.setSelected(lNd998w.osx7Pl0E());
                                uthFilter.setSelected(lNd998w.osx7Pl0E());
                            } else if (Intrinsics.areEqual(uthFilterValue.getDisplayName(), lNd998w.zPJpxWz().getDisplayName())) {
                                uthFilterValue.setSelected(lNd998w.osx7Pl0E());
                            }
                        }
                    }
                    if (Intrinsics.areEqual(uthFilter.getRequestParam(), "date") && (uthFilter.getDateRangeSelected() || lNd998w.eLbhX59K() != null)) {
                        if (lNd998w.oZ7qYn() == Fh.XbU7b.DATE_RANGE) {
                            if (!lNd998w.osx7Pl0E()) {
                                uthFilter.setDateRange(null);
                                uthFilter.setDateRangeSelected(false);
                                net.one97.paytm.passbook.search.N1vNRFSd.aXYSYCVY(null);
                            } else {
                                uthFilter.setDateRange(lNd998w.eLbhX59K());
                                uthFilter.setDateRangeSelected(true);
                            }
                            uthFilter.setSelected(lNd998w.osx7Pl0E());
                        }
                    }
                }
                SearchFilterMapHandler.this.qLLw0g(this.$filterList, true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public SearchFilterMapHandler(String pulseCategory, MY3jR callbackHandlingParam) {
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(callbackHandlingParam, "callbackHandlingParam");
        this.eszJ2B0a = pulseCategory;
        this.aXYSYCVY = callbackHandlingParam;
        this.eLbhX59K = new HashMap();
        this.zDWsfFRp = new HashMap();
        this.ivfTYNl = YcaGN.eszJ2B0a(Q5YIo.eLbhX59K());
        this.osx7Pl0E = pulseCategory;
    }

    public static /* synthetic */ void mK94T(SearchFilterMapHandler searchFilterMapHandler, List list, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        searchFilterMapHandler.eImdmIyv(list, z10, z11);
    }

    public static final boolean mTWLV(Map.Entry it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getKey(), "amountRange");
    }

    public static /* synthetic */ void q1ORKN(SearchFilterMapHandler searchFilterMapHandler, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        searchFilterMapHandler.qLLw0g(list, z10);
    }

    public static final boolean rJCQt16(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean uYRSwDm(Map.Entry it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getKey(), "amountRange");
    }

    public static final boolean yxejkub(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final HashMap bsO5Vo() {
        return this.eLbhX59K;
    }

    public final ArrayList c1pvtY(UthFilterValue uthFilterValue) {
        String identifierValue = uthFilterValue.getIdentifierValue();
        return (identifierValue == null || identifierValue.length() == 0) ? new ArrayList() : CollectionsKt.arrayListOf(uthFilterValue.getIdentifierValue());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:5:0x001a, B:7:0x0022, B:11:0x002e, B:13:0x003e, B:15:0x0048, B:17:0x0054, B:20:0x005c, B:22:0x006e, B:26:0x0078, B:29:0x007f, B:31:0x0085, B:34:0x008c, B:36:0x0096, B:38:0x00a3, B:40:0x00ac, B:49:0x00da, B:42:0x00ba, B:44:0x00c0, B:46:0x00c6, B:48:0x00cf, B:50:0x00df, B:54:0x00e9, B:55:0x00f0, B:56:0x00f5, B:58:0x00fb, B:60:0x0107, B:62:0x0113, B:64:0x0119, B:65:0x011f, B:67:0x0125, B:69:0x0137, B:71:0x0144, B:72:0x014c, B:73:0x0158, B:75:0x015f, B:76:0x0165, B:78:0x016b, B:81:0x017f, B:83:0x0183, B:85:0x018d, B:86:0x0194, B:87:0x0197, B:88:0x01a3, B:89:0x01af, B:91:0x01b5, B:92:0x01cc, B:93:0x01d0, B:95:0x01d6, B:97:0x01dc, B:98:0x01f3, B:100:0x01f9, B:101:0x01ff, B:103:0x0205, B:104:0x020f, B:105:0x0213, B:107:0x021c, B:108:0x0222, B:10:0x002a), top: B:113:0x0001 }] */
    public final synchronized void ceTXybVl(UthFilter uthFilter, UthFilterValue filterData) {
        String requestParamValue;
        String identifierValue;
        String identifierValue2;
        try {
            Intrinsics.checkNotNullParameter(uthFilter, "uthFilter");
            Intrinsics.checkNotNullParameter(filterData, "filterData");
            z3luKc(uthFilter, filterData);
            if (Intrinsics.areEqual(uthFilter.getRequestParam(), "accountFilter")) {
                Lx1jI lx1jI = Lx1jI.eszJ2B0a;
                if (lx1jI.zPJpxWz(filterData)) {
                    requestParamValue = lx1jI.eszJ2B0a(filterData);
                } else {
                    requestParamValue = filterData.getRequestParamValue();
                }
            } else {
                requestParamValue = filterData.getRequestParamValue();
            }
            HashMap map = this.zDWsfFRp;
            if (Intrinsics.areEqual(uthFilter.getMultiValueSelect(), Boolean.TRUE)) {
                if (map.containsKey(uthFilter.getRequestParam())) {
                    HashMap map2 = (HashMap) map.get(uthFilter.getRequestParam());
                    if (map2 != null && !map2.isEmpty()) {
                        boolean zContainsKey = map2.containsKey(requestParamValue);
                        ArrayList arrayList = (ArrayList) map2.get(requestParamValue);
                        boolean zZPJpxWz = Lx1jI.eszJ2B0a.zPJpxWz(filterData);
                        if (zContainsKey) {
                            if (filterData.getSelected()) {
                                if (!zZPJpxWz && arrayList != null && !arrayList.isEmpty() && (identifierValue2 = filterData.getIdentifierValue()) != null && identifierValue2.length() != 0 && arrayList.contains(filterData.getIdentifierValue())) {
                                    arrayList.remove(filterData.getIdentifierValue());
                                    if (arrayList.isEmpty()) {
                                        map2.remove(requestParamValue);
                                        if (map2.isEmpty()) {
                                            TypeIntrinsics.asMutableMap(map).remove(uthFilter.getRequestParam());
                                        }
                                    }
                                } else if (zZPJpxWz || (identifierValue = filterData.getIdentifierValue()) == null || identifierValue.length() == 0) {
                                    map2.remove(requestParamValue);
                                    if (map2.isEmpty()) {
                                        TypeIntrinsics.asMutableMap(map).remove(uthFilter.getRequestParam());
                                    }
                                }
                                filterData.setSelected(false);
                            } else if (!filterData.getSelected()) {
                                if (!zZPJpxWz && arrayList != null) {
                                    arrayList.add(filterData.getIdentifierValue());
                                }
                                filterData.setSelected(true);
                            }
                        } else if (!filterData.getSelected()) {
                            if (!Intrinsics.areEqual(uthFilter.getRequestParam(), "date")) {
                                map2.put(requestParamValue, c1pvtY(filterData));
                                filterData.setSelected(true);
                            } else if (Intrinsics.areEqual(filterData.getRequestParamValue(), "dateRange")) {
                                List<UthFilterValue> values = uthFilter.getValues();
                                if (values != null) {
                                    for (UthFilterValue uthFilterValue : values) {
                                        if (!Intrinsics.areEqual(uthFilterValue.getRequestParamValue(), "dateRange")) {
                                            uthFilterValue.setSelected(false);
                                            if (map2.containsKey(uthFilterValue.getRequestParamValue())) {
                                                map2.remove(uthFilterValue.getRequestParamValue());
                                            }
                                        }
                                    }
                                }
                                map2.put(requestParamValue, c1pvtY(filterData));
                                filterData.setSelected(true);
                            } else {
                                List<UthFilterValue> values2 = uthFilter.getValues();
                                UthFilterValue uthFilterValue2 = null;
                                Object obj = null;
                                if (values2 != null) {
                                    for (Object obj2 : values2) {
                                        if (Intrinsics.areEqual(((UthFilterValue) obj2).getRequestParamValue(), "dateRange")) {
                                            obj = obj2;
                                            break;
                                        }
                                    }
                                    uthFilterValue2 = (UthFilterValue) obj;
                                }
                                if (uthFilterValue2 != null) {
                                    if (map2.containsKey(uthFilterValue2.getRequestParamValue())) {
                                        map2.remove(uthFilterValue2.getRequestParamValue());
                                    }
                                    uthFilterValue2.setSelected(false);
                                }
                                map2.put(requestParamValue, c1pvtY(filterData));
                                filterData.setSelected(true);
                            }
                        }
                    }
                } else {
                    String requestParam = uthFilter.getRequestParam();
                    if (requestParam != null) {
                    }
                    filterData.setSelected(true);
                }
            } else if (filterData.getSelected()) {
                filterData.getRequestParamValue();
                String requestParam2 = uthFilter.getRequestParam();
                if (requestParam2 != null) {
                }
                filterData.setSelected(false);
            } else {
                String requestParam3 = uthFilter.getRequestParam();
                if (requestParam3 != null) {
                }
                List<UthFilterValue> values3 = uthFilter.getValues();
                if (values3 != null) {
                    Iterator<T> it2 = values3.iterator();
                    while (it2.hasNext()) {
                        ((UthFilterValue) it2.next()).setSelected(false);
                    }
                }
                filterData.setSelected(true);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    public final boolean d3penA(UthFilter uthFilter, Fh.LNd998w lNd998w) {
        boolean z10;
        int i10;
        if (!Intrinsics.areEqual(uthFilter.getRequestParam(), "amountRange")) {
            return false;
        }
        List<UthFilterValue> values = uthFilter.getValues();
        if (values != null) {
            List<UthFilterValue> list = values;
            if ((list instanceof Collection) && list.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it2 = list.iterator();
                i10 = 0;
                while (it2.hasNext()) {
                    if (((UthFilterValue) it2.next()).getAmountValue() != null && (i10 = i10 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i10 == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return (!z10 && lNd998w.ivfTYNl() == null && lNd998w.zDWsfFRp() == null) ? false : true;
    }

    public final void eImdmIyv(List filterList, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        if (z10) {
            nyeBEo();
        }
        Iterator it2 = filterList.iterator();
        while (it2.hasNext()) {
            UthFilter uthFilter = (UthFilter) it2.next();
            List<UthFilterValue> values = uthFilter.getValues();
            if (values != null) {
                for (UthFilterValue uthFilterValue : values) {
                    uthFilterValue.setSelected(false);
                    uthFilterValue.setAmountValue(null);
                    FilterValidation validation = uthFilterValue.getValidation();
                    if (validation != null) {
                        validation.setShowError(false);
                    }
                }
            }
            uthFilter.setDateRange(null);
            uthFilter.setSelected(false);
            uthFilter.setDateRangeSelected(false);
        }
        net.one97.paytm.passbook.search.N1vNRFSd.aXYSYCVY(null);
        if (z10) {
            MY3jR.C1754MY3jR.eszJ2B0a(this.aXYSYCVY, null, null, z11, 3, null);
        } else {
            this.aXYSYCVY.aXYSYCVY(rtsRj(filterList), filterList, z11);
        }
    }

    public final void eTQUrp(List filterList) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        nyeBEo();
        Iterator it2 = filterList.iterator();
        while (it2.hasNext()) {
            UthFilter uthFilter = (UthFilter) it2.next();
            List<UthFilterValue> values = uthFilter.getValues();
            if (values != null) {
                for (UthFilterValue uthFilterValue : values) {
                    uthFilterValue.setSelected(false);
                    uthFilterValue.setAmountValue(null);
                    FilterValidation validation = uthFilterValue.getValidation();
                    if (validation != null) {
                        validation.setShowError(false);
                    }
                }
            }
            uthFilter.setDateRange(null);
        }
    }

    public final HashMap egsKh(HashMap map) {
        CharSequence charSequence;
        HashMap map2 = new HashMap();
        Iterator it2 = map.entrySet().iterator();
        while (true) {
            int i10 = 0;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            HashMap map3 = (HashMap) entry.getValue();
            if (!Intrinsics.areEqual(str, "accountFilter") && !map3.isEmpty()) {
                map2.put(str, "");
                Set setEntrySet = map3.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                for (Object obj : setEntrySet) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Map.Entry entry2 = (Map.Entry) obj;
                    map2.put(str, map2.get(str) + (i10 == 0 ? (String) entry2.getKey() : "," + entry2.getKey()));
                    i10 = i11;
                }
            }
        }
        for (Map.Entry entry3 : map.entrySet()) {
            String str2 = (String) entry3.getKey();
            HashMap map4 = (HashMap) entry3.getValue();
            if (!Intrinsics.areEqual(str2, "accountFilter") && !map4.isEmpty()) {
                Set<Map.Entry> setEntrySet2 = map4.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                for (Map.Entry entry4 : setEntrySet2) {
                    Collection collection = (Collection) entry4.getValue();
                    if (collection != null && !collection.isEmpty()) {
                        Object key = entry4.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        String strOyaOvpOs = oyaOvpOs((String) key);
                        if (strOyaOvpOs != null) {
                            CharSequence charSequence2 = (CharSequence) map2.get(strOyaOvpOs);
                            if (charSequence2 == null || charSequence2.length() == 0) {
                                map2.put(strOyaOvpOs, "");
                            }
                            ArrayList arrayList = (ArrayList) entry4.getValue();
                            if (arrayList != null) {
                                int i12 = 0;
                                for (Object obj2 : arrayList) {
                                    int i13 = i12 + 1;
                                    if (i12 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    String str3 = (String) obj2;
                                    Object obj3 = map2.get(strOyaOvpOs);
                                    if (i12 != 0 || ((charSequence = (CharSequence) map2.get(strOyaOvpOs)) != null && charSequence.length() != 0)) {
                                        str3 = "," + str3;
                                    } else if (str3 == null) {
                                        str3 = "";
                                    }
                                    map2.put(strOyaOvpOs, obj3 + str3);
                                    i12 = i13;
                                }
                            }
                        }
                    }
                }
            }
        }
        return map2;
    }

    public final HashMap fk0tr(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        Object objFromJson = new Gson().fromJson(string, new TypeToken<HashMap<String, HashMap<String, ArrayList<String>>>>() { // from class: net.one97.paytm.passbook.search.SearchFilterMapHandler$handleConvertStringToMap$itemType$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HashMap) objFromJson;
    }

    public final String gA0EO(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String json = new Gson().toJson(map, new TypeToken<HashMap<String, HashMap<String, ArrayList<String>>>>() { // from class: net.one97.paytm.passbook.search.SearchFilterMapHandler$handleConvertMapToString$type$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final HashMap jAM6dcNA(HashMap map, UthFilter uthFilter) {
        String startDate;
        String endDate;
        DateRange dateRange = uthFilter.getDateRange();
        if (dateRange != null && (startDate = dateRange.getStartDate()) != null && startDate.length() != 0 && (endDate = dateRange.getEndDate()) != null && endDate.length() != 0) {
            map.put("date", "dateRange");
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            map.put("dateRangeValue", rNKsLmd.zlPyDfl(dateRange.getStartDate() + " 00:00:00") + "," + rNKsLmd.zlPyDfl(dateRange.getEndDate() + " 23:59:59"));
            this.eLbhX59K.put("date", MapsKt.hashMapOf(new Pair("dateRange", new ArrayList())));
            this.eLbhX59K.put("dateRangeValue", MapsKt.hashMapOf(new Pair(rNKsLmd.zlPyDfl(dateRange.getStartDate() + " 00:00:00") + "," + rNKsLmd.zlPyDfl(dateRange.getEndDate() + " 23:59:59"), new ArrayList())));
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object jdF33N(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        SearchFilterMapHandler searchFilterMapHandler;
        SearchFilterMapHandler searchFilterMapHandler2;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objDUI84 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
            LNd998w lNd998w = new LNd998w(null);
            rfq3aa8.L$0 = this;
            rfq3aa8.L$1 = this;
            rfq3aa8.label = 1;
            objDUI84 = HicDZW.dUI84(ujGBKKwAXYSYCVY, lNd998w, rfq3aa8);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
            searchFilterMapHandler = this;
            searchFilterMapHandler2 = searchFilterMapHandler;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            searchFilterMapHandler2 = (SearchFilterMapHandler) rfq3aa8.L$1;
            searchFilterMapHandler = (SearchFilterMapHandler) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objDUI84);
        }
        searchFilterMapHandler2.eLbhX59K = (HashMap) objDUI84;
        searchFilterMapHandler.wtGiK9b(new String[0]);
        return Unit.INSTANCE;
    }

    public final void myMyVU(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eLbhX59K = map;
    }

    public final String n84TFkA9() {
        return this.osx7Pl0E;
    }

    public final void nyeBEo() {
        this.eLbhX59K.clear();
    }

    public final String oyaOvpOs(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -2128880438) {
            if (str.equals("paytm_postpaid")) {
                return "paytm_postpaidIdentifier";
            }
            return null;
        }
        if (iHashCode == 3262) {
            if (str.equals("fd")) {
                return "fdIdentifier";
            }
            return null;
        }
        if (iHashCode == 116014) {
            if (str.equals("upi")) {
                return "upiIdentifier";
            }
            return null;
        }
        if (iHashCode == 2128497413 && str.equals("upi_credit_card")) {
            return "upiIdentifier";
        }
        return null;
    }

    public final void qLLw0g(List filterList, boolean z10) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.ivfTYNl, null, null, new AAnYcst(filterList, z10, null), 3, null);
    }

    public final HashMap rtsRj(List list) {
        HashMap map = this.eLbhX59K;
        List list2 = list;
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            UthFilter uthFilter = (UthFilter) it2.next();
            if (map.containsKey(uthFilter != null ? uthFilter.getRequestParam() : null)) {
                TypeIntrinsics.asMutableMap(map).remove(uthFilter != null ? uthFilter.getRequestParam() : null);
            }
            if (Intrinsics.areEqual(uthFilter != null ? uthFilter.getRequestParam() : null, "dateRange") && map.containsKey("dateRangeValue")) {
                map.remove("dateRangeValue");
            }
        }
        HashMap mapEgsKh = egsKh(this.eLbhX59K);
        UthFilter uthFilterEszJ2B0a = net.one97.paytm.passbook.search.N1vNRFSd.eszJ2B0a();
        if (uthFilterEszJ2B0a != null && uthFilterEszJ2B0a.getDateRange() != null) {
            DateRange dateRange = uthFilterEszJ2B0a.getDateRange();
            String startDate = dateRange != null ? dateRange.getStartDate() : null;
            if (startDate != null && startDate.length() != 0) {
                DateRange dateRange2 = uthFilterEszJ2B0a.getDateRange();
                String endDate = dateRange2 != null ? dateRange2.getEndDate() : null;
                if (endDate != null && endDate.length() != 0) {
                    mapEgsKh = jAM6dcNA(mapEgsKh, uthFilterEszJ2B0a);
                }
            }
        }
        return Lx1jI.eszJ2B0a.eLbhX59K(mapEgsKh, CollectionsKt.filterNotNull(list2));
    }

    public final HashMap sMxPLer() {
        return this.zDWsfFRp;
    }

    public final void sgXstV(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.zDWsfFRp = map;
    }

    public final void uTIfLNK0(HashMap map, UthFilter uthFilter) {
        if (Intrinsics.areEqual(uthFilter.getRequestParam(), "amountRange")) {
            ArrayList arrayList = new ArrayList();
            List<UthFilterValue> values = uthFilter.getValues();
            if (values != null) {
                Iterator<T> it2 = values.iterator();
                while (it2.hasNext()) {
                    Double amountValue = ((UthFilterValue) it2.next()).getAmountValue();
                    if (amountValue != null) {
                        arrayList.add(String.valueOf(amountValue.doubleValue()));
                    }
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() > 0) {
                map.put("amountRange", strJoinToString$default);
                this.eLbhX59K.put("amountRange", MapsKt.hashMapOf(new Pair(strJoinToString$default, new ArrayList())));
                return;
            }
            Set setEntrySet = map.entrySet();
            final Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.search.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SearchFilterMapHandler.uYRSwDm((Map.Entry) obj));
                }
            };
            setEntrySet.removeIf(new Predicate() { // from class: net.one97.paytm.passbook.search.AAnYcst
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return SearchFilterMapHandler.yxejkub(function1, obj);
                }
            });
            Set setEntrySet2 = this.eLbhX59K.entrySet();
            final Function1 function2 = new Function1() { // from class: net.one97.paytm.passbook.search.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SearchFilterMapHandler.mTWLV((Map.Entry) obj));
                }
            };
            setEntrySet2.removeIf(new Predicate() { // from class: net.one97.paytm.passbook.search.LNd998w
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return SearchFilterMapHandler.rJCQt16(function2, obj);
                }
            });
        }
    }

    public final void wtGiK9b(String... key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length == 0) {
            this.zDWsfFRp.clear();
            return;
        }
        for (String str : key) {
            this.zDWsfFRp.remove(str);
        }
    }

    public final void ydGaB1bU(Fh.LNd998w chipData, List filterList) {
        Intrinsics.checkNotNullParameter(chipData, "chipData");
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.ivfTYNl, Q5YIo.aXYSYCVY(), null, new XbU7b(chipData, filterList, null), 2, null);
    }

    public final void z3luKc(UthFilter uthFilter, UthFilterValue uthFilterValue) {
        RNKsLmd rNKsLmd;
        Pair pairTV9jQB5;
        if (!Intrinsics.areEqual(uthFilterValue.getType(), "dynamic") || uthFilterValue.getSelected() || !Intrinsics.areEqual(uthFilter.getRequestParam(), "date") || (pairTV9jQB5 = (rNKsLmd = RNKsLmd.eszJ2B0a).tV9jQB5(uthFilterValue.getRequestParamValue())) == null) {
            return;
        }
        RNKsLmd.AAnYcst aAnYcst = (RNKsLmd.AAnYcst) pairTV9jQB5.getFirst();
        Pair pair = (Pair) pairTV9jQB5.getSecond();
        Integer num = pair != null ? (Integer) pair.getFirst() : null;
        Pair pair2 = (Pair) pairTV9jQB5.getSecond();
        uthFilterValue.setRequestParamValue(rNKsLmd.sVizei(aAnYcst, num, pair2 != null ? (Integer) pair2.getSecond() : null));
    }

    public final void f4bPf(Fh.LNd998w chipData, List list) {
        Intrinsics.checkNotNullParameter(chipData, "chipData");
        Intrinsics.checkNotNullParameter(list, WLAGPlVMjw.lhL);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.ivfTYNl, Q5YIo.aXYSYCVY(), null, new N1vNRFSd(chipData, list, null), 2, null);
    }
}
