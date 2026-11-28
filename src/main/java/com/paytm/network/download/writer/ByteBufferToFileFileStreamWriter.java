package com.paytm.network.download.writer;

import com.paytm.network.download.utils.FileDownloadUtil;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.File;
import java.io.FileOutputStream;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B:\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016R/\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/paytm/network/download/writer/ByteBufferToFileFileStreamWriter;", "Lcom/paytm/network/download/writer/IBaseFileStreamWriter;", "Ljava/nio/ByteBuffer;", "", "filePath", HawkEyeUtils.FILE_NAME, "progressUpdate", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "analytics", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getProgressUpdate", "()Lkotlin/jvm/functions/Function1;", "file", "Ljava/io/File;", "receiverChannel", "Ljava/nio/channels/WritableByteChannel;", "kotlin.jvm.PlatformType", "Ljava/nio/channels/WritableByteChannel;", SFMiYa.WRITE, "byteBuffer", "tearDown", "returnResult", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ByteBufferToFileFileStreamWriter extends IBaseFileStreamWriter<ByteBuffer, String> {
    private final File file;
    private final Function1<Integer, Unit> progressUpdate;
    private final WritableByteChannel receiverChannel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBufferToFileFileStreamWriter(String filePath, String fileName, Function1<? super Integer, Unit> progressUpdate) throws Exception {
        super(progressUpdate);
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(progressUpdate, "progressUpdate");
        this.progressUpdate = progressUpdate;
        File fileCreateNewFile = FileDownloadUtil.INSTANCE.createNewFile(filePath, fileName);
        this.file = fileCreateNewFile;
        this.receiverChannel = Channels.newChannel(new FileOutputStream(fileCreateNewFile));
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
    public String returnResult() throws IOException {
        String absolutePath = this.file.getAbsolutePath();
        tearDown();
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }

    @Override // com.paytm.network.download.writer.IBaseFileStreamWriter
    public void write(ByteBuffer byteBuffer) throws IOException {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        startWrite(byteBuffer.limit());
        this.receiverChannel.write(byteBuffer);
    }
}
