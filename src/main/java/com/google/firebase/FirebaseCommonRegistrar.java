package com.google.firebase;

import N.XbU7b;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p338l0.GU39Hcg;
import p338l0.N1vNRFSd;
import p338l0.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static /* synthetic */ String aXYSYCVY(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    public static /* synthetic */ String eLbhX59K(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    public static /* synthetic */ String eszJ2B0a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? ivfTYNl(installerPackageName) : "";
    }

    public static String ivfTYNl(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    public static /* synthetic */ String zDWsfFRp(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        return (i10 < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(RFQ3AA8.aXYSYCVY());
        arrayList.add(XbU7b.dUI84());
        arrayList.add(GU39Hcg.aXYSYCVY("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(GU39Hcg.aXYSYCVY("fire-core", "21.0.0"));
        arrayList.add(GU39Hcg.aXYSYCVY("device-name", ivfTYNl(Build.PRODUCT)));
        arrayList.add(GU39Hcg.aXYSYCVY("device-model", ivfTYNl(Build.DEVICE)));
        arrayList.add(GU39Hcg.aXYSYCVY("device-brand", ivfTYNl(Build.BRAND)));
        arrayList.add(GU39Hcg.eLbhX59K("android-target-sdk", new GU39Hcg.MY3jR() { // from class: g.HicDZW
            @Override // l0.GU39Hcg.MY3jR
            public final String eszJ2B0a(Object obj) {
                return FirebaseCommonRegistrar.eLbhX59K((Context) obj);
            }
        }));
        arrayList.add(GU39Hcg.eLbhX59K("android-min-sdk", new GU39Hcg.MY3jR() { // from class: g.JQAVH
            @Override // l0.GU39Hcg.MY3jR
            public final String eszJ2B0a(Object obj) {
                return FirebaseCommonRegistrar.aXYSYCVY((Context) obj);
            }
        }));
        arrayList.add(GU39Hcg.eLbhX59K("android-platform", new GU39Hcg.MY3jR() { // from class: g.Lx1jI
            @Override // l0.GU39Hcg.MY3jR
            public final String eszJ2B0a(Object obj) {
                return FirebaseCommonRegistrar.zDWsfFRp((Context) obj);
            }
        }));
        arrayList.add(GU39Hcg.eLbhX59K("android-installer", new GU39Hcg.MY3jR() { // from class: g.Bv3FS
            @Override // l0.GU39Hcg.MY3jR
            public final String eszJ2B0a(Object obj) {
                return FirebaseCommonRegistrar.eszJ2B0a((Context) obj);
            }
        }));
        String strEszJ2B0a = N1vNRFSd.eszJ2B0a();
        if (strEszJ2B0a != null) {
            arrayList.add(GU39Hcg.aXYSYCVY("kotlin", strEszJ2B0a));
        }
        return arrayList;
    }
}
