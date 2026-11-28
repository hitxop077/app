package com.paytm.network.utils;

import com.paytm.network.model.DecompressionData;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/paytm/network/utils/ResponseDecodingUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "decodeResponse", "Lcom/paytm/network/model/DecompressionData;", "bodyBytes", "", "encoding", "isEncoded", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponseDecodingUtils {
    public static final ResponseDecodingUtils INSTANCE = new ResponseDecodingUtils();
    private static final String TAG = "ResponseDecodingUtils";

    private ResponseDecodingUtils() {
    }

    public final DecompressionData decodeResponse(byte[] bodyBytes, String encoding, boolean isEncoded) throws Exception {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        Intrinsics.checkNotNullParameter(bodyBytes, "bodyBytes");
        Charset charset = Charsets.UTF_8;
        String str = new String(bodyBytes, charset);
        long j10 = -1;
        if (!isEncoded || encoding == null) {
            str = new String(bodyBytes, charset);
        } else {
            try {
                if (StringsKt.isBlank(encoding)) {
                    str = new String(bodyBytes, charset);
                } else {
                    if (Intrinsics.areEqual(encoding, "gzip")) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        Reader readerConvertReader = GzipUtils.convertReader(bodyBytes);
                        if (readerConvertReader != null) {
                            str = GzipUtils.convertString(readerConvertReader);
                        }
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                    } else if (Intrinsics.areEqual(encoding, "br")) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        Reader readerConvertReader2 = BrotliUtils.convertReader(bodyBytes);
                        if (readerConvertReader2 != null) {
                            str = BrotliUtils.convertString(readerConvertReader2);
                        }
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                    } else {
                        str = new String(bodyBytes, charset);
                    }
                    j10 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                }
            } catch (Exception e10) {
                e10.getMessage();
                throw e10;
            }
        }
        return new DecompressionData(str, Long.valueOf(j10), Long.valueOf(str.length()));
    }
}
