package com.paytm.network.download.writer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006J\b\u0010\u0014\u001a\u00020\nH&J\r\u0010\u0015\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0016R/\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/paytm/network/download/writer/IBaseFileStreamWriter;", "T1", "T2", "", "progressUpdate", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "analytics", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getProgressUpdate", "()Lkotlin/jvm/functions/Function1;", SFMiYa.WRITE, "t", "(Ljava/lang/Object;)V", "startWrite", "byteLen", "tearDown", "returnResult", "()Ljava/lang/Object;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class IBaseFileStreamWriter<T1, T2> {
    private final Function1<Integer, Unit> progressUpdate;

    /* JADX WARN: Multi-variable type inference failed */
    public IBaseFileStreamWriter(Function1<? super Integer, Unit> progressUpdate) {
        Intrinsics.checkNotNullParameter(progressUpdate, "progressUpdate");
        this.progressUpdate = progressUpdate;
    }

    public Function1<Integer, Unit> getProgressUpdate() {
        return this.progressUpdate;
    }

    public abstract T2 returnResult();

    public final void startWrite(int byteLen) {
        getProgressUpdate().invoke(Integer.valueOf(byteLen));
    }

    public abstract void tearDown();

    public abstract void write(T1 t10);
}
