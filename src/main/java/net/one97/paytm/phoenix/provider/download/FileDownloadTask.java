package net.one97.paytm.phoenix.provider.download;

import android.os.AsyncTask;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001#B)\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0016\u001a\u00020\u00032\u0016\u0010\u0017\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u0018\"\u0004\u0018\u00010\u0002H\u0015¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0014\u0010\u001e\u001a\u00020\u001b2\n\u0010\u001f\u001a\u00060 j\u0002`!H\u0002J\b\u0010\"\u001a\u00020\u001bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000e8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lnet/one97/paytm/phoenix/provider/download/FileDownloadTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "", "urlString", "", "outputFilePath", "timeout", "", "resultHandler", "Lnet/one97/paytm/phoenix/provider/download/FileDownloadTask$OnFileDownloadResultHandler;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILnet/one97/paytm/phoenix/provider/download/FileDownloadTask$OnFileDownloadResultHandler;)V", "outputStreamProvider", "Lkotlin/Function1;", "Ljava/io/OutputStream;", "getOutputStreamProvider$phoenix_release$annotations", "()V", "getOutputStreamProvider$phoenix_release", "()Lkotlin/jvm/functions/Function1;", "setOutputStreamProvider$phoenix_release", "(Lkotlin/jvm/functions/Function1;)V", "doInBackground", "params", "", "([Ljava/lang/Void;)Ljava/lang/Boolean;", "createDownloadResultForNonOKHTTPResponseCode", "Lnet/one97/paytm/phoenix/provider/download/FileDownloadResult;", "connection", "Ljava/net/HttpURLConnection;", "createDownloadResultForException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "createFileDownloadResultForCancellation", "OnFileDownloadResultHandler", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadTask extends AsyncTask<Void, Void, Boolean> {
    public static final int $stable = 8;
    private final String outputFilePath;
    private Function1<? super String, ? extends OutputStream> outputStreamProvider;
    private final OnFileDownloadResultHandler resultHandler;
    private final int timeout;
    private final String urlString;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/phoenix/provider/download/FileDownloadTask$OnFileDownloadResultHandler;", "", "onDownloadResult", "", "result", "Lnet/one97/paytm/phoenix/provider/download/FileDownloadResult;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnFileDownloadResultHandler {
        void onDownloadResult(FileDownloadResult result);
    }

    public FileDownloadTask(String str, String outputFilePath, int i10, OnFileDownloadResultHandler resultHandler) {
        Intrinsics.checkNotNullParameter(outputFilePath, "outputFilePath");
        Intrinsics.checkNotNullParameter(resultHandler, "resultHandler");
        this.urlString = str;
        this.outputFilePath = outputFilePath;
        this.timeout = i10;
        this.resultHandler = resultHandler;
        this.outputStreamProvider = new Function1() { // from class: net.one97.paytm.phoenix.provider.download.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileDownloadTask.outputStreamProvider$lambda$0((String) obj);
            }
        };
    }

    private final FileDownloadResult createDownloadResultForException(Exception e10) {
        int i10;
        String string = e10.toString();
        if (e10 instanceof UnknownHostException) {
            i10 = 8;
        } else {
            i10 = e10 instanceof SocketTimeoutException ? 9 : 2;
        }
        return new FileDownloadResult(false, new FileDownloadError(i10, string));
    }

    private final FileDownloadResult createDownloadResultForNonOKHTTPResponseCode(HttpURLConnection connection) throws IOException {
        return new FileDownloadResult(false, new FileDownloadError(1, FileDownloadErrorCodesKt.NOT_OK_HTTP_STATUS_ERR_MSG_PREFIX + connection.getResponseCode()));
    }

    private final FileDownloadResult createFileDownloadResultForCancellation() {
        return new FileDownloadResult(false, new FileDownloadError(3, FileDownloadErrorCodesKt.CANCELLATION_ERR_MSG));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileOutputStream outputStreamProvider$lambda$0(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return new FileOutputStream(it2);
    }

    public final Function1<String, OutputStream> getOutputStreamProvider$phoenix_release() {
        return this.outputStreamProvider;
    }

    public final void setOutputStreamProvider$phoenix_release(Function1<? super String, ? extends OutputStream> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.outputStreamProvider = function1;
    }

    /* JADX WARN: Code duplicated, block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5 A[Catch: IOException -> 0x00b1, TRY_LEAVE, TryCatch #6 {IOException -> 0x00b1, blocks: (B:42:0x00ad, B:46:0x00b5), top: B:90:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00be A[PHI: r2 r3
  0x00be: PHI (r2v7 boolean) = (r2v5 boolean), (r2v17 boolean), (r2v17 boolean), (r2v17 boolean) binds: [B:67:0x00ea, B:48:0x00b9, B:45:0x00b3, B:46:0x00b5] A[DONT_GENERATE, DONT_INLINE]
  0x00be: PHI (r3v5 java.net.HttpURLConnection) = 
  (r3v4 java.net.HttpURLConnection)
  (r3v10 java.net.HttpURLConnection)
  (r3v10 java.net.HttpURLConnection)
  (r3v10 java.net.HttpURLConnection)
 binds: [B:67:0x00ea, B:48:0x00b9, B:45:0x00b3, B:46:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e1 A[Catch: IOException -> 0x00dd, TRY_LEAVE, TryCatch #8 {IOException -> 0x00dd, blocks: (B:60:0x00d9, B:64:0x00e1), top: B:92:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00fc A[Catch: IOException -> 0x00f8, TRY_LEAVE, TryCatch #1 {IOException -> 0x00f8, blocks: (B:72:0x00f4, B:76:0x00fc), top: B:85:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.AsyncTask
    public Boolean doInBackground(Void... params) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Exception e10;
        boolean z10;
        Intrinsics.checkNotNullParameter(params, "params");
        OutputStream outputStream = null;
        boolean z11 = false;
        try {
            try {
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.urlString).openConnection());
                Intrinsics.checkNotNull(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnection;
                try {
                    httpURLConnection.setConnectTimeout(this.timeout);
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() != 200) {
                        this.resultHandler.onDownloadResult(createDownloadResultForNonOKHTTPResponseCode(httpURLConnection));
                        inputStream = null;
                    } else {
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            OutputStream outputStreamInvoke = this.outputStreamProvider.invoke(this.outputFilePath);
                            try {
                                try {
                                    byte[] bArr = new byte[8192];
                                    while (true) {
                                        if (!isCancelled()) {
                                            Intrinsics.checkNotNull(inputStream);
                                            int i10 = inputStream.read(bArr);
                                            if (i10 == -1) {
                                                z10 = false;
                                                break;
                                            }
                                            outputStreamInvoke.write(bArr, 0, i10);
                                        } else {
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            try {
                                                this.resultHandler.onDownloadResult(createFileDownloadResultForCancellation());
                                                inputStream = null;
                                                z10 = true;
                                                break;
                                            } catch (Exception e11) {
                                                inputStream = null;
                                                outputStream = outputStreamInvoke;
                                                e10 = e11;
                                                this.resultHandler.onDownloadResult(createDownloadResultForException(e10));
                                                if (outputStream != null) {
                                                    try {
                                                        outputStream.close();
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } catch (IOException e12) {
                                                        YcaGN.eszJ2B0a.oZ7qYn("FileDownloadTask", "close streams failed", e12);
                                                        if (httpURLConnection != null) {
                                                            httpURLConnection.disconnect();
                                                        }
                                                        return Boolean.valueOf(z11);
                                                    }
                                                } else if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (httpURLConnection != null) {
                                                    httpURLConnection.disconnect();
                                                }
                                                return Boolean.valueOf(z11);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream = null;
                                                outputStream = outputStreamInvoke;
                                                if (outputStream != null) {
                                                    try {
                                                        outputStream.close();
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                    } catch (IOException e13) {
                                                        YcaGN.eszJ2B0a.oZ7qYn("FileDownloadTask", "close streams failed", e13);
                                                        if (httpURLConnection != null) {
                                                            throw th;
                                                        }
                                                        httpURLConnection.disconnect();
                                                        throw th;
                                                    }
                                                } else if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (httpURLConnection != null) {
                                                    throw th;
                                                }
                                                httpURLConnection.disconnect();
                                                throw th;
                                            }
                                        }
                                    }
                                    if (z10) {
                                        outputStream = outputStreamInvoke;
                                    } else {
                                        try {
                                            this.resultHandler.onDownloadResult(new FileDownloadResult(true, null));
                                            outputStream = outputStreamInvoke;
                                            z11 = true;
                                        } catch (Exception e14) {
                                            e10 = e14;
                                            outputStream = outputStreamInvoke;
                                            z11 = true;
                                            this.resultHandler.onDownloadResult(createDownloadResultForException(e10));
                                            if (outputStream != null) {
                                                outputStream.close();
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                            } else if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (httpURLConnection != null) {
                                            }
                                            return Boolean.valueOf(z11);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Exception e15) {
                                e10 = e15;
                                outputStream = outputStreamInvoke;
                            }
                        } catch (Exception e16) {
                            e10 = e16;
                        }
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException e17) {
                            YcaGN.eszJ2B0a.oZ7qYn("FileDownloadTask", "close streams failed", e17);
                        }
                    } else if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Exception e18) {
                    e10 = e18;
                    inputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                }
            } catch (Exception e19) {
                httpURLConnection = null;
                e10 = e19;
                inputStream = null;
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = null;
                inputStream = null;
            }
            httpURLConnection.disconnect();
            return Boolean.valueOf(z11);
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public static /* synthetic */ void getOutputStreamProvider$phoenix_release$annotations() {
    }
}
