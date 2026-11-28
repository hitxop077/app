package Gq;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanEvent;
import tf9n8a5.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR {
    public static MY3jR ivfTYNl;
    public static String osx7Pl0E;
    public static final JQAVH zDWsfFRp = new JQAVH();
    public String aXYSYCVY;
    public DisplayManager eLbhX59K;
    public Display eszJ2B0a;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(Context context, ContinuationImpl continuationImpl) {
        AAnYcst aAnYcst;
        if (continuationImpl instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuationImpl;
            int i10 = aAnYcst.yDLVZ;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.yDLVZ = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(this, continuationImpl);
            }
        } else {
            aAnYcst = new AAnYcst(this, continuationImpl);
        }
        Object objDUI84 = aAnYcst.ihueSqAL;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.yDLVZ;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            aAnYcst.yDLVZ = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(this, context, null), aAnYcst);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return Boxing.boxBoolean(objDUI84 == ScanEvent.UNSAFE);
    }

    public final Object eszJ2B0a(Context context, Rule rule, ROakya rOakya) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new W7Cnq5(this, context, rule, null), rOakya);
    }
}
