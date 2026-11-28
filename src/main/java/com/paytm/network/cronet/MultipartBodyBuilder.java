package com.paytm.network.cronet;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\u0006\u001a\u00020\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tJ,\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0002J:\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/paytm/network/cronet/MultipartBodyBuilder;", "", "boundary", "", "<init>", "(Ljava/lang/String;)V", "createMultipartBody", "", "formData", "", "fileData", "Ljava/io/File;", "addFormDataPart", "", "outputStream", "Ljava/io/ByteArrayOutputStream;", "name", "value", "addFilePart", "fieldName", HawkEyeUtils.FILE_NAME, "fileMimeType", "fileContent", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultipartBodyBuilder {
    private static final String TAG = "MultipartBodyBuilder";
    private final String boundary;

    public MultipartBodyBuilder() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void addFilePart(ByteArrayOutputStream outputStream, String boundary, String fieldName, String fileName, String fileMimeType, File fileContent) throws IOException {
        try {
            Charset charset = Charsets.UTF_8;
            byte[] bytes = ("--" + boundary + "\r\n").getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            outputStream.write(bytes);
            byte[] bytes2 = ("Content-Disposition: form-data; name=\"" + fieldName + "\"; filename=\"" + fileName + "\"\r\n").getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            outputStream.write(bytes2);
            byte[] bytes3 = ("Content-Type: " + fileMimeType + "\r\n\r\n").getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            outputStream.write(bytes3);
            if (fileContent != null) {
                FileInputStream fileInputStream = new FileInputStream(fileContent);
                byte[] bArr = new byte[4096];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        outputStream.write(bArr, 0, i10);
                    }
                }
                outputStream.flush();
                fileInputStream.close();
            }
            byte[] bytes4 = "\r\n".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            outputStream.write(bytes4);
        } catch (IOException e10) {
            e10.getMessage();
            throw e10;
        }
    }

    private final void addFormDataPart(ByteArrayOutputStream outputStream, String boundary, String name, String value) throws IOException {
        try {
            Charset charset = Charsets.UTF_8;
            byte[] bytes = ("--" + boundary + "\r\n").getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            outputStream.write(bytes);
            byte[] bytes2 = ("Content-Disposition: form-data; name=\"" + name + "\"\r\n\r\n").getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            outputStream.write(bytes2);
            byte[] bytes3 = (value + "\r\n").getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            outputStream.write(bytes3);
        } catch (IOException e10) {
            e10.getMessage();
            throw e10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ byte[] createMultipartBody$default(MultipartBodyBuilder multipartBodyBuilder, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = null;
        }
        if ((i10 & 2) != 0) {
            map2 = null;
        }
        return multipartBodyBuilder.createMultipartBody(map, map2);
    }

    public MultipartBodyBuilder(String boundary) {
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        this.boundary = boundary;
    }

    public final byte[] createMultipartBody(Map<String, String> formData, Map<String, ? extends File> fileData) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (formData != null) {
            for (Map.Entry<String, String> entry : formData.entrySet()) {
                addFormDataPart(byteArrayOutputStream, this.boundary, entry.getKey(), entry.getValue());
            }
        }
        if (fileData != null) {
            for (Map.Entry<String, ? extends File> entry2 : fileData.entrySet()) {
                String str = this.boundary;
                String key = entry2.getKey();
                String name = entry2.getValue().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(entry2.getValue().getName());
                Intrinsics.checkNotNullExpressionValue(strGuessContentTypeFromName, "guessContentTypeFromName(...)");
                addFilePart(byteArrayOutputStream, str, key, name, strGuessContentTypeFromName, entry2.getValue());
            }
        }
        byte[] bytes = ("--" + this.boundary + tqdchUKWAvwgVj.uSG).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byteArrayOutputStream.write(bytes);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public /* synthetic */ MultipartBodyBuilder(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "WebKitFormBoundarynrHfHHBqL64QHPve" : str);
    }
}
