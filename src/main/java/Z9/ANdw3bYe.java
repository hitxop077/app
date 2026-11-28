package Z9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ANdw3bYe extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Context jy5Wq;
    public final /* synthetic */ Rule yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ANdw3bYe(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = rule;
        this.jy5Wq = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ANdw3bYe(this.yDLVZ, this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ANdw3bYe(this.yDLVZ, this.jy5Wq, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i10;
        int[] intArray;
        String[] strArrZDWsfFRp;
        String str = "1";
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.zhrt;
        try {
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    OTtpwH oTtpwH = OTtpwH.eszJ2B0a;
                    int iEszJ2B0a = OTtpwH.eszJ2B0a(this.yDLVZ);
                    LogUtil logUtil = LogUtil.INSTANCE;
                    Integer.toHexString(iEszJ2B0a);
                    logUtil.getClass();
                    if (iEszJ2B0a == 0) {
                        Unit unit = Unit.INSTANCE;
                        OTtpwH.ivfTYNl.set(false);
                        return unit;
                    }
                    Context context = this.jy5Wq;
                    this.ihueSqAL = iEszJ2B0a;
                    this.zhrt = 1;
                    obj = oTtpwH.aXYSYCVY(context, iEszJ2B0a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i10 = iEszJ2B0a;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.ihueSqAL;
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                Context context2 = this.jy5Wq;
                if (list == null) {
                    intArray = null;
                } else {
                    List list2 = (i10 & 258) != 0 ? list : null;
                    if (list2 != null) {
                        OTtpwH oTtpwH2 = OTtpwH.eszJ2B0a;
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ApplicationInfo applicationInfo = ((PackageInfo) it2.next()).applicationInfo;
                            Integer numValueOf = applicationInfo != null ? Integer.valueOf(applicationInfo.uid) : null;
                            if (numValueOf != null) {
                                arrayList.add(numValueOf);
                            }
                        }
                        intArray = CollectionsKt.toIntArray(CollectionsKt.distinct(arrayList));
                        if (intArray.length == 0) {
                            intArray = null;
                        }
                    } else {
                        intArray = null;
                    }
                }
                if (list == null) {
                    strArrZDWsfFRp = null;
                } else {
                    if ((1 & i10) == 0) {
                        list = null;
                    }
                    if (list != null) {
                        strArrZDWsfFRp = OTtpwH.zDWsfFRp(list);
                    } else {
                        strArrZDWsfFRp = null;
                    }
                }
                String hq7vzx = nativeInteractor.getHq7vzx(context2, i10, intArray, strArrZDWsfFRp);
                LogUtil.INSTANCE.getClass();
                if (StringsKt.isBlank(hq7vzx)) {
                    Unit unit2 = Unit.INSTANCE;
                    OTtpwH.ivfTYNl.set(false);
                    return unit2;
                }
                String str2 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(hq7vzx));
                String string = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
                if (string == null) {
                    string = "";
                }
                if (!Intrinsics.areEqual(string, "1")) {
                    Unit unit3 = Unit.INSTANCE;
                    OTtpwH.ivfTYNl.set(false);
                    return unit3;
                }
                String strTake = StringsKt.take(StringsKt.trim((CharSequence) StringsKt.substringAfter(hq7vzx, '\n', "")).toString(), 2000);
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Rule rule = this.yDLVZ;
                if (strTake.length() != 0) {
                    str = strTake;
                }
                Ncz6mJ.xAepMXB(rule, str);
                return Unit.INSTANCE;
            } catch (Throwable unused) {
                LogUtil.INSTANCE.getClass();
            }
        } finally {
            OTtpwH.ivfTYNl.set(false);
        }
    }
}
