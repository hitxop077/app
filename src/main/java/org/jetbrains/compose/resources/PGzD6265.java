package org.jetbrains.compose.resources;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class PGzD6265 {
    public static final Regex eszJ2B0a = new Regex("%(\\d)\\$[ds]");
    public static final AAnYcst aXYSYCVY = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function1 {
        final /* synthetic */ NUIvmoc $resourceItem;
        final /* synthetic */ O5Z56VT6 $resourceReader;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(O5Z56VT6 o5z56vt6, NUIvmoc nUIvmoc, Continuation<? super MY3jR> continuation) {
            super(1, continuation);
            this.$resourceReader = o5z56vt6;
            this.$resourceItem = nUIvmoc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new MY3jR(this.$resourceReader, this.$resourceItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                O5Z56VT6 o5z56vt6 = this.$resourceReader;
                String strAXYSYCVY = this.$resourceItem.aXYSYCVY();
                long jEszJ2B0a = this.$resourceItem.eszJ2B0a();
                long jZDWsfFRp = this.$resourceItem.zDWsfFRp();
                this.label = 1;
                obj = o5z56vt6.eszJ2B0a(strAXYSYCVY, jEszJ2B0a, jZDWsfFRp, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.decodeToString((byte[]) obj), new char[]{'|'}, false, 0, 6, (Object) null);
            String str = (String) CollectionsKt.first(listSplit$default);
            String str2 = (String) CollectionsKt.last(listSplit$default);
            if (Intrinsics.areEqual(str, "plurals")) {
                return PGzD6265.ivfTYNl(str2);
            }
            return Intrinsics.areEqual(str, "string-array") ? PGzD6265.zDWsfFRp(str2) : PGzD6265.osx7Pl0E(str2);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<Object> continuation) {
            return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Object dUI84(NUIvmoc nUIvmoc, O5Z56VT6 o5z56vt6, Continuation continuation) {
        return aXYSYCVY.eLbhX59K(nUIvmoc.aXYSYCVY() + "/" + nUIvmoc.eszJ2B0a() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + nUIvmoc.zDWsfFRp(), new MY3jR(o5z56vt6, nUIvmoc, null), continuation);
    }

    public static final H8UuVVi ivfTYNl(String str) {
        List<String> listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10)), 16));
        for (String str2 : listSplit$default) {
            String strSubstringBefore$default = StringsKt.substringBefore$default(str2, ':', (String) null, 2, (Object) null);
            String strSubstringAfter$default = StringsKt.substringAfter$default(str2, ':', (String) null, 2, (Object) null);
            eu.MY3jR mY3jREszJ2B0a = eu.MY3jR.Companion.eszJ2B0a(strSubstringBefore$default);
            Intrinsics.checkNotNull(mY3jREszJ2B0a);
            Pair pair = TuplesKt.to(mY3jREszJ2B0a, StringsKt.decodeToString(Base64.decode$default(Base64.INSTANCE, strSubstringAfter$default, 0, 0, 6, (Object) null)));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new H8UuVVi(linkedHashMap);
    }

    public static final LksRT6 osx7Pl0E(String str) {
        return new LksRT6(StringsKt.decodeToString(Base64.decode$default(Base64.INSTANCE, str, 0, 0, 6, (Object) null)));
    }

    public static final XR9Xco zDWsfFRp(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.decodeToString(Base64.decode$default(Base64.INSTANCE, (String) it2.next(), 0, 0, 6, (Object) null)));
        }
        return new XR9Xco(arrayList);
    }
}
