package Z9;

import android.content.Context;
import android.database.Cursor;
import android.provider.Settings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class I8loLBkM extends SuspendLambda implements Function2 {
    public /* synthetic */ Object ihueSqAL;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I8loLBkM(Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        I8loLBkM i8loLBkM = new I8loLBkM(this.zhrt, continuation);
        i8loLBkM.ihueSqAL = obj;
        return i8loLBkM;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        I8loLBkM i8loLBkM = new I8loLBkM(this.zhrt, (Continuation) obj2);
        i8loLBkM.ihueSqAL = (kotlinx.coroutines.QLaNltKD) obj;
        return i8loLBkM.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM429constructorimpl;
        String string;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Context context = this.zhrt;
        try {
            Result.Companion companion = Result.INSTANCE;
            Cursor cursorQuery = context.getContentResolver().query(Settings.Secure.CONTENT_URI, new String[]{"name", "value"}, "name=?", new String[]{"android_id"}, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("value");
                    if (!cursorQuery.moveToFirst() || columnIndex < 0 || (string = cursorQuery.getString(columnIndex)) == null) {
                        string = null;
                    } else {
                        Intrinsics.checkNotNull(string);
                        if (StringsKt.isBlank(string)) {
                            string = null;
                        }
                    }
                    CloseableKt.closeFinally(cursorQuery, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(cursorQuery, th2);
                        throw th3;
                    }
                }
            } else {
                string = null;
            }
            objM429constructorimpl = Result.m429constructorimpl(string);
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            return null;
        }
        return objM429constructorimpl;
    }
}
