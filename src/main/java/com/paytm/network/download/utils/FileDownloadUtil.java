package com.paytm.network.download.utils;

import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/paytm/network/download/utils/FileDownloadUtil;", "", "<init>", "()V", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, String> mimeToExtensionMap = MapsKt.mapOf(TuplesKt.to("image/jpeg", "jpg"), TuplesKt.to("image/png", "png"), TuplesKt.to("image/gif", "gif"), TuplesKt.to("image/bmp", "bmp"), TuplesKt.to("application/pdf", SFMiYa.ATTACHMENT_TYPE_PDF), TuplesKt.to("text/plain", "txt"), TuplesKt.to(SFConstants.MIME_TYPE_HTML, "html"), TuplesKt.to("text/css", "css"), TuplesKt.to("application/zip", "zip"), TuplesKt.to("application/x-gzip", "gz"), TuplesKt.to("audio/mpeg", "mp3"), TuplesKt.to("audio/wav", "wav"), TuplesKt.to("video/mp4", "mp4"), TuplesKt.to("video/x-flv", "flv"), TuplesKt.to("video/webm", "webm"));

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/paytm/network/download/utils/FileDownloadUtil$Companion;", "", "<init>", "()V", "mimeToExtensionMap", "", "", "createNewFile", "Ljava/io/File;", "privateDir", HawkEyeUtils.FILE_NAME, "getFileExtension", "url", SFMiYa.KEY_CONTACT_MIMETYPE, "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final File createNewFile(String privateDir, String fileName) throws Exception {
            Intrinsics.checkNotNullParameter(privateDir, "privateDir");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                File file = new File(privateDir);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, fileName);
                file2.createNewFile();
                return file2;
            } catch (IOException unused) {
                throw new IOException("Error creating file: " + privateDir + "/" + fileName);
            } catch (NullPointerException unused2) {
                throw new NullPointerException("Error creating file: " + privateDir + "; filename is null");
            } catch (SecurityException unused3) {
                throw new SecurityException("Error creating file: " + privateDir + "/" + fileName + ", permission denied");
            } catch (Exception unused4) {
                throw new IOException("Error creating file: " + privateDir + "/" + fileName);
            }
        }

        public final String getFileExtension(String url, String mimeType) {
            Intrinsics.checkNotNullParameter(url, "url");
            String str = (String) FileDownloadUtil.mimeToExtensionMap.get(mimeType);
            if (str != null) {
                return str;
            }
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(url, ".", (String) null, 2, (Object) null);
            return !Intrinsics.areEqual(strSubstringAfterLast$default, url) ? strSubstringAfterLast$default : "tmp";
        }

        private Companion() {
        }
    }
}
