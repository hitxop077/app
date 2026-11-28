package androidx.camera.core.impl;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class QuirkSettingsLoader implements cep38wc.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MetadataHolderService extends Service {
        private MetadataHolderService() {
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    public static Xad7syi aXYSYCVY(Context context, Bundle bundle) {
        boolean z10 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrELbhX59K = eLbhX59K(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrELbhX59K2 = eLbhX59K(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        nuw20tz.BcXKTU.eszJ2B0a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        nuw20tz.BcXKTU.eszJ2B0a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z10);
        nuw20tz.BcXKTU.eszJ2B0a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrELbhX59K));
        nuw20tz.BcXKTU.eszJ2B0a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrELbhX59K2));
        return new Xad7syi.AAnYcst().zDWsfFRp(z10).eLbhX59K(ivfTYNl(strArrELbhX59K)).aXYSYCVY(ivfTYNl(strArrELbhX59K2)).eszJ2B0a();
    }

    public static String[] eLbhX59K(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i10 = bundle.getInt(str, -1);
        if (i10 == -1) {
            nuw20tz.BcXKTU.q1ORKN("QuirkSettingsLoader", "Resource ID not found for key: " + str);
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i10);
        } catch (Resources.NotFoundException e10) {
            nuw20tz.BcXKTU.uTIfLNK0("QuirkSettingsLoader", "Quirk class names resource not found: " + i10, e10);
            return new String[0];
        }
    }

    public static Set ivfTYNl(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            Class clsZDWsfFRp = zDWsfFRp(str);
            if (clsZDWsfFRp != null) {
                hashSet.add(clsZDWsfFRp);
            }
        }
        return hashSet;
    }

    public static Class zDWsfFRp(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (S104V.class.isAssignableFrom(cls)) {
                return cls;
            }
            nuw20tz.BcXKTU.q1ORKN("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
            return null;
        } catch (ClassNotFoundException e10) {
            nuw20tz.BcXKTU.uTIfLNK0("QuirkSettingsLoader", "Class not found: " + str, e10);
            return null;
        }
    }

    @Override // cep38wc.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Xad7syi apply(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) MetadataHolderService.class), 640).metaData;
            if (bundle != null) {
                return aXYSYCVY(context, bundle);
            }
            nuw20tz.BcXKTU.q1ORKN("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            nuw20tz.BcXKTU.eszJ2B0a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            return null;
        }
    }
}
