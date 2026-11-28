package Z9;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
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
public final class JyjRhy extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JyjRhy(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JyjRhy(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JyjRhy(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0089  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (StringsKt.contains$default((CharSequence) nativeInteractor.getKeVersion(), (CharSequence) StringsKt.reversed((CharSequence) "USK").toString(), false, 2, (Object) null) || StringsKt.contains$default((CharSequence) nativeInteractor.getKeVersion(), (CharSequence) StringsKt.reversed((CharSequence) "USlenreK").toString(), false, 2, (Object) null) || StringsKt.contains$default((CharSequence) nativeInteractor.getKeVersion(), (CharSequence) StringsKt.reversed((CharSequence) "SFSUS").toString(), false, 2, (Object) null) || StringsKt.contains$default((CharSequence) nativeInteractor.getKeVersion(), (CharSequence) StringsKt.reversed((CharSequence) "txen").toString(), false, 2, (Object) null)) {
                LogUtil logUtil = LogUtil.INSTANCE;
                nativeInteractor.getKeVersion();
                logUtil.getClass();
                if (StringsKt.contains$default((CharSequence) nativeInteractor.getKeVersion(), (CharSequence) StringsKt.reversed((CharSequence) "USK").toString(), false, 2, (Object) null) && ANa7XE.nyeBEo.containsMatchIn(nativeInteractor.getKeVersion())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            List<Params> addparmsList = this.ihueSqAL.getAddparmsList();
            String lowerCase = StringsKt.trim((CharSequence) nativeInteractor.getKeVersion()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (addparmsList == null || addparmsList.isEmpty()) {
                LogUtil.INSTANCE.getClass();
            } else {
                Iterator<Params> it2 = addparmsList.iterator();
                while (it2.hasNext()) {
                    String addpar1 = it2.next().getAddpar1();
                    Intrinsics.checkNotNull(addpar1);
                    String lowerCase2 = StringsKt.trim((CharSequence) addpar1).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2.length() > 0 && StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                        LogUtil.INSTANCE.getClass();
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.ihueSqAL, NativeInteractor.INSTANCE.getKeVersion() + "|" + Ncz6mJ.wZvYQ());
            } else {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                LogUtil logUtil2 = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                logUtil2.getClass();
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            e10.toString();
            logUtil3.getClass();
        }
        return Unit.INSTANCE;
    }
}
