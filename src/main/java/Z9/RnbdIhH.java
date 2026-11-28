package Z9;

import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RnbdIhH extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RnbdIhH(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RnbdIhH(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new RnbdIhH(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ND6vh nD6vh;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (Build.VERSION.SDK_INT < 31) {
                return Unit.INSTANCE;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<Params> addparmsList = this.ihueSqAL.getAddparmsList();
            if (addparmsList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = addparmsList.iterator();
                while (it2.hasNext()) {
                    String addpar1 = ((Params) it2.next()).getAddpar1();
                    if (addpar1 != null) {
                        arrayList.add(addpar1);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    String str = (String) obj2;
                    if (!StringsKt.isBlank(str) && !Intrinsics.areEqual(str, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                        arrayList2.add(obj2);
                    }
                }
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj3 = arrayList2.get(i11);
                    i11++;
                    List listSplit$default = StringsKt.split$default((CharSequence) obj3, new String[]{"+=+"}, false, 2, 2, (Object) null);
                    if (listSplit$default.size() == 2) {
                        String string = StringsKt.trim((CharSequence) listSplit$default.get(0)).toString();
                        List listSplit$default2 = StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{","}, false, 0, 6, (Object) null);
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
                        Iterator it3 = listSplit$default2.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(StringsKt.trim((CharSequence) it3.next()).toString());
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int size3 = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            Object obj4 = arrayList3.get(i12);
                            i12++;
                            if (!StringsKt.isBlank((String) obj4)) {
                                arrayList4.add(obj4);
                            }
                        }
                        if (!StringsKt.isBlank(string) && !arrayList4.isEmpty()) {
                            linkedHashMap.put(string, arrayList4);
                        }
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList(linkedHashMap.size() * 2);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                List list = (List) entry.getValue();
                arrayList5.add(str2);
                arrayList5.add(CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null));
            }
            kotlinx.coroutines.QLaNltKD qLaNltKD = HicDZW.eszJ2B0a;
            try {
                nD6vh = HicDZW.eszJ2B0a(NativeInteractor.INSTANCE.getRv4p((String[]) arrayList5.toArray(new String[0])));
            } catch (Throwable unused) {
                nD6vh = new ND6vh(0, "", "", "", false);
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(nD6vh);
            logUtil.getClass();
            linkedHashMap.toString();
            if (nD6vh.eszJ2B0a) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.ihueSqAL, "Paths: " + nD6vh.zDWsfFRp + " || Signature: " + nD6vh.eLbhX59K + "  || version: " + nD6vh.ivfTYNl);
            }
        } catch (Throwable unused2) {
            LogUtil.INSTANCE.getClass();
        }
        return Unit.INSTANCE;
    }
}
