package coil.util;

import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements Callback, Function1 {
    public final Call njNibPNp;
    public final kotlinx.coroutines.SFMiYa vo5p9AUA;

    public Bv3FS(Call call, kotlinx.coroutines.SFMiYa sFMiYa) {
        this.njNibPNp = call;
        this.vo5p9AUA = sFMiYa;
    }

    public void eszJ2B0a(Throwable th2) {
        try {
            this.njNibPNp.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        eszJ2B0a((Throwable) obj);
        return Unit.INSTANCE;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        if (call.isCanceled()) {
            return;
        }
        kotlinx.coroutines.SFMiYa sFMiYa = this.vo5p9AUA;
        Result.Companion companion = Result.INSTANCE;
        sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(iOException)));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        this.vo5p9AUA.resumeWith(Result.m429constructorimpl(response));
    }
}
