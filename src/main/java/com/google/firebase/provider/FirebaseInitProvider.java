package com.google.firebase.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import f5zilcb.VVpVRy;
import java.util.concurrent.atomic.AtomicBoolean;
import p183g.Gyx10a;
import p183g.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInitProvider extends ContentProvider {
    public static Gyx10a njNibPNp = Gyx10a.ivfTYNl();
    public static AtomicBoolean vo5p9AUA = new AtomicBoolean(false);

    public static Gyx10a aXYSYCVY() {
        return njNibPNp;
    }

    public static boolean eLbhX59K() {
        return vo5p9AUA.get();
    }

    public static void eszJ2B0a(ProviderInfo providerInfo) {
        VVpVRy.uYRSwDm(providerInfo, "FirebaseInitProvider ProviderInfo cannot be null.");
        if ("com.google.firebase.firebaseinitprovider".equals(providerInfo.authority)) {
            throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        eszJ2B0a(providerInfo);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            vo5p9AUA.set(true);
            W7Cnq5.oyaOvpOs(getContext());
            return false;
        } finally {
            vo5p9AUA.set(false);
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
