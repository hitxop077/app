package com.paytm.android.chat.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import java.io.File;
import java.text.DecimalFormat;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class XR9Xco {
    public static final String[][] eszJ2B0a = {new String[]{".3gp", "video/3gpp"}, new String[]{".apk", "application/vnd.android.package-archive"}, new String[]{".asf", "video/x-ms-asf"}, new String[]{".avi", "video/x-msvideo"}, new String[]{".bin", "application/octet-stream"}, new String[]{".bmp", "image/bmp"}, new String[]{".c", "text/plain"}, new String[]{".class", "application/octet-stream"}, new String[]{".conf", "text/plain"}, new String[]{".cpp", "text/plain"}, new String[]{".doc", "application/msword"}, new String[]{".docx", "application/msword"}, new String[]{".exe", "application/octet-stream"}, new String[]{".gif", "image/gif"}, new String[]{".gtar", "application/x-gtar"}, new String[]{".gz", "application/x-gzip"}, new String[]{".h", "text/plain"}, new String[]{".htm", SFConstants.MIME_TYPE_HTML}, new String[]{".html", SFConstants.MIME_TYPE_HTML}, new String[]{".jar", "application/java-archive"}, new String[]{".java", "text/plain"}, new String[]{".jpeg", "image/jpeg"}, new String[]{".JPEG", "image/jpeg"}, new String[]{".jpg", "image/jpeg"}, new String[]{".js", "application/x-javascript"}, new String[]{".log", "text/plain"}, new String[]{".m3u", "audio/x-mpegurl"}, new String[]{".m4a", "audio/mp4a-latm"}, new String[]{".m4b", "audio/mp4a-latm"}, new String[]{".m4p", "audio/mp4a-latm"}, new String[]{".m4u", "video/vnd.mpegurl"}, new String[]{".m4v", "video/x-m4v"}, new String[]{".mov", "video/quicktime"}, new String[]{".mp2", "audio/x-mpeg"}, new String[]{".mp3", "audio/x-mpeg"}, new String[]{".mp4", "video/mp4"}, new String[]{".mpc", "application/vnd.mpohun.certificate"}, new String[]{".mpe", "video/mpeg"}, new String[]{".mpeg", "video/mpeg"}, new String[]{".mpg", "video/mpeg"}, new String[]{".mpg4", "video/mp4"}, new String[]{".mpga", "audio/mpeg"}, new String[]{".msg", "application/vnd.ms-outlook"}, new String[]{".ogg", "audio/ogg"}, new String[]{".pdf", "application/pdf"}, new String[]{".png", "image/png"}, new String[]{".pps", "application/vnd.ms-powerpoint"}, new String[]{".ppt", "application/vnd.ms-powerpoint"}, new String[]{".pptx", "application/vnd.ms-powerpoint"}, new String[]{".prop", "text/plain"}, new String[]{".rar", "application/x-rar-compressed"}, new String[]{".rc", "text/plain"}, new String[]{".rmvb", "audio/x-pn-realaudio"}, new String[]{".rtf", "application/rtf"}, new String[]{".sh", "text/plain"}, new String[]{".tar", "application/x-tar"}, new String[]{".tgz", "application/x-compressed"}, new String[]{".txt", "text/plain"}, new String[]{".wav", "audio/x-wav"}, new String[]{".wma", "audio/x-ms-wma"}, new String[]{".wmv", "audio/x-ms-wmv"}, new String[]{".wps", "application/vnd.ms-works"}, new String[]{".xml", "text/plain"}, new String[]{".z", "application/x-compress"}, new String[]{".zip", "application/zip"}, new String[]{"", p497q7.SFMiYa.ACCEPT_VALUE}};

    public static String aXYSYCVY(Context context, Uri uri) {
        String strELbhX59K;
        try {
            if (uri.getScheme().equals("content")) {
                MimeTypeMap.getSingleton();
                strELbhX59K = context.getContentResolver().getType(uri);
            } else {
                strELbhX59K = eLbhX59K(new File(uri.getPath()));
            }
        } catch (Exception unused) {
            strELbhX59K = null;
        }
        return TextUtils.isEmpty(strELbhX59K) ? p497q7.SFMiYa.ACCEPT_VALUE : strELbhX59K;
    }

    public static String eLbhX59K(File file) {
        String lowerCase;
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        String str = p497q7.SFMiYa.ACCEPT_VALUE;
        if (iLastIndexOf >= 0 && (lowerCase = name.substring(iLastIndexOf).toLowerCase()) != null && !"".equals(lowerCase)) {
            int i10 = 0;
            while (true) {
                String[][] strArr = eszJ2B0a;
                if (i10 >= strArr.length) {
                    break;
                }
                if (lowerCase.equals(strArr[i10][0])) {
                    str = strArr[i10][1];
                }
                i10++;
            }
        }
        return str;
    }

    public static String eszJ2B0a(String str) {
        String[] strArrSplit = str.trim().split("\\.");
        return strArrSplit.length >= 2 ? strArrSplit[strArrSplit.length - 1] : "";
    }

    public static String ivfTYNl(long j10) {
        if (j10 <= 0) {
            return "0KB";
        }
        double d10 = j10;
        int iLog10 = (int) (Math.log10(d10) / Math.log10(1024.0d));
        return new DecimalFormat("#,##0.#").format(d10 / Math.pow(1024.0d, iLog10)) + " " + new String[]{"B", "KB", "MB", "GB", "TB"}[iLog10];
    }

    public static Uri zDWsfFRp(Context context, File file) {
        return FileProvider.oZ7qYn(context, context.getPackageName() + ".provider", file);
    }
}
