package com.paytm.network.download.writer;

import com.paytm.network.download.BaseResponse;
import com.paytm.network.download.FileDownloadManager;
import com.paytm.network.download.FileDownloadRequest;
import com.paytm.network.download.PostDownloadAction;
import com.paytm.network.download.utils.FileDownloadUtil;
import com.paytm.network.download.writer.FileStoreManager;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/paytm/network/download/writer/FileStoreManager;", "", "networkDownloadRequest", "Lcom/paytm/network/download/FileDownloadRequest;", "networkDownloadResponse", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "progressUpdate", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;Lkotlin/jvm/functions/Function1;)V", "readerWriter", "Lcom/paytm/network/download/writer/IBaseFileStreamWriter;", "createWriter", "", "writeNext", "byteBuffer", "Ljava/nio/ByteBuffer;", "setResultAndClose", DirectFormItemType.CANCEL, "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileStoreManager {
    private final FileDownloadRequest networkDownloadRequest;
    private final BaseResponse.FileDownloadResponse networkDownloadResponse;
    private final Function1<Integer, Unit> progressUpdate;
    private IBaseFileStreamWriter<?, ?> readerWriter;

    /* JADX WARN: Multi-variable type inference failed */
    public FileStoreManager(FileDownloadRequest networkDownloadRequest, BaseResponse.FileDownloadResponse networkDownloadResponse, Function1<? super Integer, Unit> progressUpdate) {
        Intrinsics.checkNotNullParameter(networkDownloadRequest, "networkDownloadRequest");
        Intrinsics.checkNotNullParameter(networkDownloadResponse, "networkDownloadResponse");
        Intrinsics.checkNotNullParameter(progressUpdate, "progressUpdate");
        this.networkDownloadRequest = networkDownloadRequest;
        this.networkDownloadResponse = networkDownloadResponse;
        this.progressUpdate = progressUpdate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createWriter$lambda$0(FileStoreManager fileStoreManager, int i10) {
        fileStoreManager.progressUpdate.invoke(Integer.valueOf(i10));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createWriter$lambda$1(FileStoreManager fileStoreManager, int i10) {
        fileStoreManager.progressUpdate.invoke(Integer.valueOf(i10));
        return Unit.INSTANCE;
    }

    public final void cancel() {
        IBaseFileStreamWriter<?, ?> iBaseFileStreamWriter = this.readerWriter;
        if (iBaseFileStreamWriter != null) {
            iBaseFileStreamWriter.tearDown();
        }
    }

    public final boolean createWriter() {
        PostDownloadAction postDownloadAction = this.networkDownloadRequest.getPostDownloadAction();
        if (!(postDownloadAction instanceof PostDownloadAction.SaveToPath)) {
            if (!(postDownloadAction instanceof PostDownloadAction.ReturnByteArray)) {
                throw new NoWhenBranchMatchedException();
            }
            this.readerWriter = new ByteBufferToByteArrayFileStreamWriter(new Function1() { // from class: V5.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FileStoreManager.createWriter$lambda$1(this.njNibPNp, ((Integer) obj).intValue());
                }
            });
            return true;
        }
        FileDownloadUtil.Companion companion = FileDownloadUtil.INSTANCE;
        String strSubstringBefore$default = StringsKt.substringBefore$default(this.networkDownloadRequest.getFinalUrl(), "?", (String) null, 2, (Object) null);
        List<String> list = this.networkDownloadResponse.getHeaders().get("Content-Type");
        String fileExtension = companion.getFileExtension(strSubstringBefore$default, list != null ? list.get(0) : null);
        this.readerWriter = new ByteBufferToFileFileStreamWriter(FileDownloadManager.INSTANCE.getFileDownloadPath$networkmodule_release(), System.currentTimeMillis() + "." + fileExtension, new Function1() { // from class: V5.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileStoreManager.createWriter$lambda$0(this.njNibPNp, ((Integer) obj).intValue());
            }
        });
        return true;
    }

    public final void setResultAndClose(BaseResponse.FileDownloadResponse networkDownloadResponse) {
        Intrinsics.checkNotNullParameter(networkDownloadResponse, "networkDownloadResponse");
        IBaseFileStreamWriter<?, ?> iBaseFileStreamWriter = this.readerWriter;
        if (iBaseFileStreamWriter instanceof ByteBufferToFileFileStreamWriter) {
            Intrinsics.checkNotNull(iBaseFileStreamWriter, "null cannot be cast to non-null type com.paytm.network.download.writer.ByteBufferToFileFileStreamWriter");
            networkDownloadResponse.setResponseDestinationPath$networkmodule_release(((ByteBufferToFileFileStreamWriter) iBaseFileStreamWriter).returnResult());
        } else if (iBaseFileStreamWriter instanceof ByteBufferToByteArrayFileStreamWriter) {
            Intrinsics.checkNotNull(iBaseFileStreamWriter, "null cannot be cast to non-null type com.paytm.network.download.writer.ByteBufferToByteArrayFileStreamWriter");
            networkDownloadResponse.setResponseByteArray$networkmodule_release(((ByteBufferToByteArrayFileStreamWriter) iBaseFileStreamWriter).returnResult());
        }
        IBaseFileStreamWriter<?, ?> iBaseFileStreamWriter2 = this.readerWriter;
        if (iBaseFileStreamWriter2 != null) {
            iBaseFileStreamWriter2.tearDown();
        }
    }

    public final void writeNext(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        IBaseFileStreamWriter<?, ?> iBaseFileStreamWriter = this.readerWriter;
        if (iBaseFileStreamWriter instanceof ByteBufferToFileFileStreamWriter) {
            Intrinsics.checkNotNull(iBaseFileStreamWriter, "null cannot be cast to non-null type com.paytm.network.download.writer.ByteBufferToFileFileStreamWriter");
            ((ByteBufferToFileFileStreamWriter) iBaseFileStreamWriter).write(byteBuffer);
        } else if (iBaseFileStreamWriter instanceof ByteBufferToByteArrayFileStreamWriter) {
            Intrinsics.checkNotNull(iBaseFileStreamWriter, "null cannot be cast to non-null type com.paytm.network.download.writer.ByteBufferToByteArrayFileStreamWriter");
            ((ByteBufferToByteArrayFileStreamWriter) iBaseFileStreamWriter).write(byteBuffer);
        }
    }
}
