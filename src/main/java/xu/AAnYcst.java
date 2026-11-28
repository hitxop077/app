package xu;

import Z9.Ncz6mJ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ListOfUnsecuredApps;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ String jy5Wq;
    public final /* synthetic */ Jg4Z0Io9 xqdx76rP;
    public final /* synthetic */ N1vNRFSd yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(N1vNRFSd n1vNRFSd, String str, Jg4Z0Io9 jg4Z0Io9, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = n1vNRFSd;
        this.jy5Wq = str;
        this.xqdx76rP = jg4Z0Io9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AAnYcst aAnYcst = new AAnYcst(this.yDLVZ, this.jy5Wq, this.xqdx76rP, continuation);
        aAnYcst.zhrt = obj;
        return aAnYcst;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AAnYcst) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer vulnerabilityCode;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.zhrt;
                N1vNRFSd n1vNRFSd = this.yDLVZ;
                MY3jR mY3jR = n1vNRFSd.gmzPK;
                String str = this.jy5Wq;
                Response response = n1vNRFSd.vo5p9AUA;
                XbU7b xbU7b = new XbU7b(n1vNRFSd, null);
                this.zhrt = qLaNltKD;
                this.ihueSqAL = 1;
                mY3jR.getClass();
                obj = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(mY3jR, str, xbU7b, response, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ListOfUnsecuredApps listOfUnsecuredApps = (ListOfUnsecuredApps) obj;
            if (listOfUnsecuredApps != null) {
                if (this.xqdx76rP.getBindingAdapterPosition() != -1) {
                    N1vNRFSd.zPJpxWz(this.yDLVZ, this.xqdx76rP, listOfUnsecuredApps);
                }
                return Unit.INSTANCE;
            }
            N1vNRFSd n1vNRFSd2 = this.yDLVZ;
            int iIndexOf = n1vNRFSd2.fdmP9GD.indexOf(this.jy5Wq);
            if (iIndexOf != -1 && (vulnerabilityCode = n1vNRFSd2.vo5p9AUA.getVulnerabilityCode()) != null && vulnerabilityCode.intValue() != 215) {
                n1vNRFSd2.fdmP9GD.remove(iIndexOf);
                n1vNRFSd2.notifyItemRemoved(iIndexOf);
            }
            if (n1vNRFSd2.fdmP9GD.size() == 0) {
                LogUtil logUtil = LogUtil.INSTANCE;
                n1vNRFSd2.fdmP9GD.size();
                logUtil.getClass();
                Integer vulnerabilityCode2 = n1vNRFSd2.vo5p9AUA.getVulnerabilityCode();
                if (vulnerabilityCode2 != null) {
                    Ncz6mJ.oyaOvpOs(vulnerabilityCode2.intValue(), null);
                }
            }
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error(this.yDLVZ.njNibPNp, e10.toString(), e10);
        }
    }
}
