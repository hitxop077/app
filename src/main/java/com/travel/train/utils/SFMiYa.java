package com.travel.train.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.one97.paytm.travel.TrainDependencyProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class SFMiYa {
    public static volatile L9.LNd998w eszJ2B0a;

    public static List aXYSYCVY() {
        try {
            String appManagerStringValue = eszJ2B0a().getAppManagerStringValue("whiteListedWebViewDomain", "");
            return TextUtils.isEmpty(appManagerStringValue) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(appManagerStringValue, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public static void eLbhX59K(Context context) {
        ssvz6b3.MY3jR.eszJ2B0a(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
    }

    public static L9.LNd998w eszJ2B0a() {
        if (eszJ2B0a != null) {
            return eszJ2B0a;
        }
        eszJ2B0a = zDWsfFRp();
        return eszJ2B0a;
    }

    public static L9.LNd998w zDWsfFRp() {
        Object objInvoke;
        try {
            int i10 = TrainDependencyProvider.eszJ2B0a;
            for (Method method : TrainDependencyProvider.class.getDeclaredMethods()) {
                if (method.getName().equalsIgnoreCase("getInstance") && (objInvoke = method.invoke(null, null)) != null) {
                    if (objInvoke instanceof L9.LNd998w) {
                        return (L9.LNd998w) objInvoke;
                    }
                    for (Class<?> cls : objInvoke.getClass().getInterfaces()) {
                        if (L9.LNd998w.class.getName().equals(cls.getName())) {
                            return (L9.LNd998w) objInvoke;
                        }
                    }
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return null;
    }
}
