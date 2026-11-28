package coil3.intercept;

import aa9a0.SFMiYa;
import aa9a0.W7Cnq5;
import aa9a0.XbU7b;
import android.graphics.Bitmap;
import coil3.JQAVH;
import coil3.JmXmcSi;
import coil3.util.O5Z56VT6;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.FtzTzIH2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.eszJ2B0a(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object eszJ2B0a(coil3.intercept.MY3jR.AAnYcst aAnYcst, XbU7b xbU7b, SFMiYa sFMiYa, JQAVH jqavh, O5Z56VT6 o5z56vt6, Continuation continuation) {
        MY3jR mY3jR;
        SFMiYa sFMiYa2;
        Bitmap bitmapEszJ2B0a;
        XbU7b xbU7b2;
        JQAVH jqavh2;
        int size;
        coil3.intercept.MY3jR.AAnYcst aAnYcst2;
        List list;
        int i10;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i11 = mY3jR.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i11 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = mY3jR.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            List listOsx7Pl0E = W7Cnq5.osx7Pl0E(xbU7b);
            if (listOsx7Pl0E.isEmpty()) {
                return aAnYcst;
            }
            coil3.SFMiYa sFMiYaIvfTYNl = aAnYcst.ivfTYNl();
            if (!(sFMiYaIvfTYNl instanceof coil3.MY3jR) && !W7Cnq5.eLbhX59K(xbU7b)) {
                if (o5z56vt6 != null) {
                    O5Z56VT6.MY3jR mY3jR2 = O5Z56VT6.MY3jR.Info;
                    if (o5z56vt6.eszJ2B0a().compareTo(mY3jR2) <= 0) {
                        o5z56vt6.aXYSYCVY("EngineInterceptor", mY3jR2, "allowConversionToBitmap=false, skipping transformations for type " + Reflection.getOrCreateKotlinClass(aAnYcst.ivfTYNl().getClass()).getSimpleName() + '.', null);
                    }
                }
                return aAnYcst;
            }
            sFMiYa2 = sFMiYa;
            bitmapEszJ2B0a = RFQ3AA8.eszJ2B0a(sFMiYaIvfTYNl, sFMiYa2, listOsx7Pl0E, o5z56vt6);
            xbU7b2 = xbU7b;
            jqavh2 = jqavh;
            jqavh2.mTWLV(xbU7b2, bitmapEszJ2B0a);
            size = listOsx7Pl0E.size();
            aAnYcst2 = aAnYcst;
            list = listOsx7Pl0E;
            i10 = 0;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = mY3jR.I$1;
            int i14 = mY3jR.I$0;
            List list2 = (List) mY3jR.L$4;
            jqavh2 = (JQAVH) mY3jR.L$3;
            SFMiYa sFMiYa3 = (SFMiYa) mY3jR.L$2;
            XbU7b xbU7b3 = (XbU7b) mY3jR.L$1;
            coil3.intercept.MY3jR.AAnYcst aAnYcst3 = (coil3.intercept.MY3jR.AAnYcst) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
            bitmapEszJ2B0a = (Bitmap) obj;
            FtzTzIH2.uTIfLNK0(mY3jR.get$context());
            size = i13;
            xbU7b2 = xbU7b3;
            aAnYcst2 = aAnYcst3;
            list = list2;
            i10 = i14 + 1;
            sFMiYa2 = sFMiYa3;
        }
        if (i10 >= size) {
            jqavh2.yxejkub(xbU7b2, bitmapEszJ2B0a);
            return coil3.intercept.MY3jR.AAnYcst.aXYSYCVY(aAnYcst2, JmXmcSi.zDWsfFRp(bitmapEszJ2B0a, false, 1, null), false, null, null, 14, null);
        }
        android.support.v4.media.MY3jR.eszJ2B0a(list.get(i10));
        sFMiYa2.qLLw0g();
        mY3jR.L$0 = aAnYcst2;
        mY3jR.L$1 = xbU7b2;
        mY3jR.L$2 = sFMiYa2;
        mY3jR.L$3 = jqavh2;
        mY3jR.L$4 = list;
        mY3jR.I$0 = i10;
        mY3jR.I$1 = size;
        mY3jR.label = 1;
        throw null;
    }
}
