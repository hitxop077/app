package U4;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends SuspendLambda implements Function2 {
    public final /* synthetic */ SFMiYa zzzipaaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(SFMiYa sFMiYa, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = sFMiYa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new W7Cnq5(this.zzzipaaa, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new W7Cnq5(this.zzzipaaa, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String next;
        String str = "";
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String[] strArr = SFMiYa.osx7Pl0E;
        SFMiYa sFMiYa = this.zzzipaaa;
        for (String str2 : strArr) {
            if (SFMiYa.eLbhX59K(str2)) {
                SFMiYa.aXYSYCVY(sFMiYa, "KernelSuLkm", "KernelSU LKM sysfs entry present", str2);
                return Boxing.boxBoolean(true);
            }
        }
        Intrinsics.checkNotNullParameter("/proc/modules", "path");
        Intrinsics.checkNotNullParameter("kernelsu", "token");
        try {
            File file = new File("/proc/modules");
            if (file.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                try {
                    Iterator<String> it2 = TextStreamsKt.lineSequence(bufferedReader).iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!StringsKt.contains((CharSequence) next, (CharSequence) "kernelsu", true));
                    String str3 = next;
                    if (str3 == null) {
                        str3 = "";
                    }
                    CloseableKt.closeFinally(bufferedReader, null);
                    str = str3;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (str.length() <= 0) {
            return Boxing.boxBoolean(false);
        }
        SFMiYa.aXYSYCVY(this.zzzipaaa, "KernelSuLkm", "KernelSU LKM loaded", str);
        return Boxing.boxBoolean(true);
    }
}
