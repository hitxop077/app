package com.paytm.network.download.writer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R/\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/paytm/network/download/writer/ByteBufferToByteArrayFileStreamWriter;", "Lcom/paytm/network/download/writer/IBaseFileStreamWriter;", "Ljava/nio/ByteBuffer;", "", "progressUpdate", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "analytics", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getProgressUpdate", "()Lkotlin/jvm/functions/Function1;", "outputStream", "Ljava/io/ByteArrayOutputStream;", "receiverChannel", "Ljava/nio/channels/WritableByteChannel;", "kotlin.jvm.PlatformType", "Ljava/nio/channels/WritableByteChannel;", SFMiYa.WRITE, "byteBuffer", "tearDown", "returnResult", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ByteBufferToByteArrayFileStreamWriter extends IBaseFileStreamWriter<ByteBuffer, byte[]> {
    private final ByteArrayOutputStream outputStream;
    private final Function1<Integer, Unit> progressUpdate;
    private final WritableByteChannel receiverChannel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBufferToByteArrayFileStreamWriter(Function1<? super Integer, Unit> progressUpdate) {
        super(progressUpdate);
        Intrinsics.checkNotNullParameter(progressUpdate, "progressUpdate");
        this.progressUpdate = progressUpdate;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.outputStream = byteArrayOutputStream;
        this.receiverChannel = Channels.newChannel(byteArrayOutputStream);
    }

    @Override // com.paytm.network.download.writer.IBaseFileStreamWriter
    public Function1<Integer, Unit> getProgressUpdate() {
        return this.progressUpdate;
    }

    @Override // com.paytm.network.download.writer.IBaseFileStreamWriter
    public void tearDown() throws IOException {
        this.receiverChannel.close();
    }

    @Override // com.paytm.network.download.writer.IBaseFileStreamWriter
    public byte[] returnResult() throws IOException {
        byte[] byteArray = this.outputStream.toByteArray();
        tearDown();
        Intrinsics.checkNotNull(byteArray);
        return byteArray;
    }

    @Override // com.paytm.network.download.writer.IBaseFileStreamWriter
    public void write(ByteBuffer byteBuffer) throws IOException {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        startWrite(byteBuffer.limit());
        this.receiverChannel.write(byteBuffer);
    }
}
