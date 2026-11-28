package net.one97.paytm.phoenix.util;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ECK8f {
    public static final ECK8f eszJ2B0a = new ECK8f();

    public final String aXYSYCVY(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                    CloseableKt.closeFinally(cursorQuery, null);
                    return string;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorQuery, th2);
                    throw th3;
                }
            }
        }
        return null;
    }

    public final boolean dUI84(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("com.google.android.apps.photos.content", uri.getAuthority());
    }

    public final String eLbhX59K(Context context, Uri fileUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        return zDWsfFRp(context, fileUri);
    }

    public final String eszJ2B0a(Context context, Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] strArr2 = {"_data"};
        if (uri != null) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, strArr2, str, strArr, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            CloseableKt.closeFinally(cursorQuery, null);
                            return string;
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursorQuery, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(cursorQuery, th2);
                            throw th3;
                        }
                    }
                }
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY("PhoenixRealPathUtility", String.valueOf(e10.getMessage()));
            }
        }
        return null;
    }

    public final boolean ivfTYNl(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("com.android.providers.downloads.documents", uri.getAuthority());
    }

    public final boolean oZ7qYn(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("com.android.providers.media.documents", uri.getAuthority());
    }

    public final boolean osx7Pl0E(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual("com.android.externalstorage.documents", uri.getAuthority());
    }

    public final String zDWsfFRp(Context context, Uri uri) {
        List listEmptyList;
        Uri uri2;
        List listEmptyList2;
        try {
            if (W7Cnq5.eszJ2B0a.aXYSYCVY() && DocumentsContract.isDocumentUri(context, uri)) {
                if (osx7Pl0E(uri)) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    Intrinsics.checkNotNull(documentId);
                    List<String> listSplit = new Regex(p497q7.SFMiYa.COLON).split(documentId, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList2 = CollectionsKt.emptyList();
                        break;
                    }
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listEmptyList2 = CollectionsKt.emptyList();
                            break;
                        }
                        if (listIterator.previous().length() != 0) {
                            listEmptyList2 = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    String[] strArr = (String[]) listEmptyList2.toArray(new String[0]);
                    if (StringsKt.equals("primary", strArr[0], true)) {
                        return Environment.getExternalStorageDirectory() + "/" + strArr[1];
                    }
                } else {
                    if (ivfTYNl(uri)) {
                        String strAXYSYCVY = aXYSYCVY(context, uri);
                        if (strAXYSYCVY != null) {
                            String str = Environment.getExternalStorageDirectory() + "/Download/" + strAXYSYCVY;
                            if (new File(str).exists()) {
                                return str;
                            }
                        }
                        String documentId2 = DocumentsContract.getDocumentId(uri);
                        Intrinsics.checkNotNull(documentId2);
                        if (StringsKt.startsWith$default(documentId2, "raw:", false, 2, (Object) null)) {
                            return StringsKt.replaceFirst$default(documentId2, "raw:", "", false, 4, (Object) null);
                        }
                        String[] strArr2 = {"content://downloads/public_downloads", "content://downloads/my_downloads", "content://downloads/all_downloads"};
                        for (int i10 = 0; i10 < 3; i10++) {
                            Uri uri3 = Uri.parse(strArr2[i10]);
                            Long lValueOf = Long.valueOf(documentId2);
                            Intrinsics.checkNotNullExpressionValue(lValueOf, "valueOf(...)");
                            String strEszJ2B0a = eszJ2B0a(context, ContentUris.withAppendedId(uri3, lValueOf.longValue()), null, null);
                            if (strEszJ2B0a != null) {
                                return strEszJ2B0a;
                            }
                        }
                        return null;
                    }
                    if (oZ7qYn(uri)) {
                        String documentId3 = DocumentsContract.getDocumentId(uri);
                        Intrinsics.checkNotNull(documentId3);
                        List<String> listSplit2 = new Regex(p497q7.SFMiYa.COLON).split(documentId3, 0);
                        if (listSplit2.isEmpty()) {
                            listEmptyList = CollectionsKt.emptyList();
                            break;
                        }
                        ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                        while (true) {
                            if (!listIterator2.hasPrevious()) {
                                listEmptyList = CollectionsKt.emptyList();
                                break;
                            }
                            if (listIterator2.previous().length() != 0) {
                                listEmptyList = CollectionsKt.take(listSplit2, listIterator2.nextIndex() + 1);
                                break;
                            }
                        }
                        String[] strArr3 = (String[]) listEmptyList.toArray(new String[0]);
                        String str2 = strArr3[0];
                        int iHashCode = str2.hashCode();
                        if (iHashCode != 93166550) {
                            if (iHashCode != 100313435) {
                                uri2 = (iHashCode == 112202875 && str2.equals("video")) ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : null;
                            } else if (str2.equals("image")) {
                                uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                            }
                        } else if (str2.equals("audio")) {
                            uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        }
                        return eszJ2B0a(context, uri2, "_id=?", new String[]{strArr3[1]});
                    }
                }
            } else {
                if (StringsKt.equals("content", uri.getScheme(), true)) {
                    return dUI84(uri) ? uri.getLastPathSegment() : eszJ2B0a(context, uri, null, null);
                }
                if (StringsKt.equals("file", uri.getScheme(), true)) {
                    return uri.getPath();
                }
            }
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixRealPathUtility", String.valueOf(e10.getMessage()));
        }
        return null;
    }
}
