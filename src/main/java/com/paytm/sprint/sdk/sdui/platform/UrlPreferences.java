package com.paytm.sprint.sdk.sdui.platform;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0015\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/platform/UrlPreferences;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_LAYOUT_URL", "KEY_DATA_URL", "DEFAULT_LAYOUT_URL", "DEFAULT_DATA_URL", "prefs", "Landroid/content/SharedPreferences;", "initialize", "", "context", "Landroid/content/Context;", "getLayoutUrl", "setLayoutUrl", "url", "getDataUrl", "setDataUrl", "clearUrls", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrlPreferences {
    private static final String DEFAULT_DATA_URL = "json/data.json";
    private static final String DEFAULT_LAYOUT_URL = "json/layout.json";
    private static final String KEY_DATA_URL = "data_url";
    private static final String KEY_LAYOUT_URL = "layout_url";
    private static final String PREFS_NAME = "sprint_sdui_prefs";
    private static SharedPreferences prefs;
    public static final UrlPreferences INSTANCE = new UrlPreferences();
    public static final int $stable = 8;

    private UrlPreferences() {
    }

    public final void clearUrls() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorClear = editorEdit.clear()) == null) {
            return;
        }
        editorClear.apply();
    }

    public final String getDataUrl() {
        String string;
        SharedPreferences sharedPreferences = prefs;
        return (sharedPreferences == null || (string = sharedPreferences.getString("data_url", DEFAULT_DATA_URL)) == null) ? DEFAULT_DATA_URL : string;
    }

    public final String getLayoutUrl() {
        String string;
        SharedPreferences sharedPreferences = prefs;
        return (sharedPreferences == null || (string = sharedPreferences.getString("layout_url", DEFAULT_LAYOUT_URL)) == null) ? DEFAULT_LAYOUT_URL : string;
    }

    public final void initialize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    public final void setDataUrl(String url) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(url, "url");
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString("data_url", url)) == null) {
            return;
        }
        editorPutString.apply();
    }

    public final void setLayoutUrl(String url) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(url, "url");
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString("layout_url", url)) == null) {
            return;
        }
        editorPutString.apply();
    }
}
