package p103da;

import Z9.Ncz6mJ;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new N1vNRFSd(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new N1vNRFSd(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Sequence sequenceAsSequence;
        Sequence map;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (MY3jR.ivfTYNl(this.ihueSqAL)) {
                return Unit.INSTANCE;
            }
            List<Params> addparmsList = this.ihueSqAL.getAddparmsList();
            Pair pair = null;
            Object obj2 = null;
            pair = null;
            pair = null;
            if (addparmsList != null && (sequenceAsSequence = CollectionsKt.asSequence(addparmsList)) != null && (map = SequencesKt.map(sequenceAsSequence, AAnYcst.ihueSqAL)) != null) {
                for (Object obj3 : map) {
                    if (((Lx1jI) ((Pair) obj3).component2()).eszJ2B0a) {
                        obj2 = obj3;
                        break;
                    }
                }
                pair = (Pair) obj2;
            }
            if (pair == null) {
                XbU7b xbU7bEszJ2B0a = HicDZW.eszJ2B0a();
                if (xbU7bEszJ2B0a == null || !xbU7bEszJ2B0a.eszJ2B0a) {
                    LogUtil.INSTANCE.getClass();
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                    return Unit.INSTANCE;
                }
                String str = "signal-handler integrity: " + xbU7bEszJ2B0a.aXYSYCVY;
                LogUtil.INSTANCE.getClass();
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.ihueSqAL, str);
                return Unit.INSTANCE;
            }
            Params params = (Params) pair.component1();
            Lx1jI lx1jI = (Lx1jI) pair.component2();
            String str2 = params.getAddpar1() + "#" + params.getAddpar2() + " suspicious=" + lx1jI.eszJ2B0a + " zone=" + lx1jI.eLbhX59K + " jniZone=" + lx1jI.zDWsfFRp + " jniProlog=" + lx1jI.ivfTYNl + " :: " + lx1jI.aXYSYCVY;
            LogUtil.INSTANCE.getClass();
            Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.xAepMXB(this.ihueSqAL, str2);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.toString();
            logUtil.getClass();
        }
    }
}
