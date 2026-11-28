package com.paytmbank.ppssdk.fileDownload;

import M8.EfnyevO;
import android.content.Context;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkGzipUtils;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p021ai.protectt.app.security.attestation.RkpDetection;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0005J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0018\u0010\u0016\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u0005J \u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u001e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u000e\u0010 \u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\"\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/paytmbank/ppssdk/fileDownload/BankPPSFileDownloadUtils;", "", "<init>", "()V", "PAYMENT_SUCCESS_AUDIO_FILE_URL", "", "PAYMENT_SUCCESS_GREEN_BG_URL", "PAYMENT_SUCCESS_FULL_ANIM_URL", "PPS_DIR", RkpDetection.RKP_TAG, "saveJsonFile", "", "url", "context", "Landroid/content/Context;", "stringResponse", "fileExists", "", "getFilePath", "getFile", "Ljava/io/File;", "name", "getFileTextAsJsonString", "response", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "saveAudioFile", "copy", "", "var0", "Ljava/io/InputStream;", "var1", "Ljava/io/OutputStream;", "areAnimationAndSoundFileExist", "areAnimationSoundFileExist", "deleteFile", HawkEyeUtils.FILE_NAME, "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSFileDownloadUtils {
    public static final int $stable = 0;
    public static final BankPPSFileDownloadUtils INSTANCE = new BankPPSFileDownloadUtils();
    public static final String PAYMENT_SUCCESS_AUDIO_FILE_URL = "https://static.paytmbank.com/upi/files/payment_success.wav";
    public static final String PAYMENT_SUCCESS_FULL_ANIM_URL = "https://static.paytmbank.com/MT/animations/pps/pps_success_animation_fast.json";
    public static final String PAYMENT_SUCCESS_GREEN_BG_URL = "https://static.paytmbank.com/upi/files/payment_success_green_bg.json";
    private static final String PPS_DIR = "bankPpsMT";
    public static final String TAG = "FileDownloadWorker";

    private BankPPSFileDownloadUtils() {
    }

    private final File getFile(Context context, String name) {
        return new File(getFilePath(context, name));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveJsonFile$lambda$4$lambda$3(Context context) {
        EfnyevO.eszJ2B0a(context, "Could not convert byte data to reader");
        return Unit.INSTANCE;
    }

    public final boolean areAnimationAndSoundFileExist(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BankPPSMtPPSGTMHelper bankPPSMtPPSGTMHelper = BankPPSMtPPSGTMHelper.INSTANCE;
        return fileExists(context, bankPPSMtPPSGTMHelper.getPaymentSuccessAudioFile()) && fileExists(context, bankPPSMtPPSGTMHelper.getPaymentSuccessGreenBgUrl());
    }

    public final boolean areAnimationSoundFileExist(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return fileExists(context, BankPPSMtPPSGTMHelper.INSTANCE.getPaymentSuccessAudioFile());
    }

    public final long copy(InputStream var0, OutputStream var1) throws IOException {
        Intrinsics.checkNotNullParameter(var0, "var0");
        Intrinsics.checkNotNullParameter(var1, "var1");
        HicDZW.dUI84(var0);
        HicDZW.dUI84(var1);
        byte[] bArr = new byte[EmiUtil.EMI_PLAN_REQUEST_CODE];
        long j10 = 0;
        while (true) {
            int i10 = var0.read(bArr);
            if (i10 == -1) {
                return j10;
            }
            var1.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    public final void deleteFile(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (fileExists(context, fileName)) {
            new File(getFilePath(context, fileName)).delete();
        }
    }

    public final boolean fileExists(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        File file = new File(context.getDir(PPS_DIR, 0).getAbsolutePath());
        if (file.exists()) {
            File file2 = new File(getFilePath(context, url));
            return file2.exists() && file2.length() / ((long) RedirectTrail.MAX_SERIALIZED_LEN) > 0;
        }
        file.mkdir();
        return false;
    }

    public final String getFilePath(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        List listSplit$default = StringsKt.split$default((CharSequence) url, new String[]{"/"}, false, 0, 6, (Object) null);
        String str = (String) listSplit$default.get(listSplit$default.size() - 1);
        return context.getDir(PPS_DIR, 0).getAbsolutePath() + "/" + str;
    }

    public final String getFileTextAsJsonString(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (context == null) {
            return "";
        }
        File file = INSTANCE.getFile(context, url);
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append('\n');
            }
            bufferedReader.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void saveAudioFile(Context context, String url, PBNetworkDataModel response) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            File file = new File(getFilePath(context, url));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Map<String, String> map = response.getNetworkResponse().headers;
            if (!map.containsKey("content-encoding") || !map.containsValue("gzip")) {
                byte[] data = response.getNetworkResponse().data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                FilesKt.writeBytes(file, data);
            } else {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(response.getNetworkResponse().data);
                copy(new GZIPInputStream(byteArrayInputStream), byteArrayOutputStream);
                byteArrayInputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                FilesKt.writeBytes(file, byteArray);
            }
        } catch (Exception e10) {
            BankPpsExtensions.INSTANCE.printStackTraceIfDebug(e10);
            EfnyevO.eszJ2B0a(context, String.valueOf(e10.getMessage()));
        }
    }

    public final void saveJsonFile(String url, Context context, String stringResponse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stringResponse, "stringResponse");
        try {
            File file = new File(getFilePath(context, url));
            if (!file.exists()) {
                file.createNewFile();
            }
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.append((CharSequence) stringResponse);
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void saveJsonFile(final Context context, String url, PBNetworkDataModel response) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (response != null) {
            PBNetworkResponse networkResponse = response.getNetworkResponse();
            Reader readerConvertReader = PBNetworkGzipUtils.convertReader(networkResponse != null ? networkResponse.data : null);
            if (readerConvertReader != null) {
                String strConvertString = PBNetworkGzipUtils.convertString(readerConvertReader);
                BankPPSFileDownloadUtils bankPPSFileDownloadUtils = INSTANCE;
                Intrinsics.checkNotNull(strConvertString);
                bankPPSFileDownloadUtils.saveJsonFile(url, context, strConvertString);
                return;
            }
            new Function0() { // from class: N8.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BankPPSFileDownloadUtils.saveJsonFile$lambda$4$lambda$3(context);
                }
            };
        }
    }
}
