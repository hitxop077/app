package net.one97.paytm.appManager.utility;

import java.lang.reflect.InvocationTargetException;
import net.one97.paytm.appManager.AppManagerProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AppManagerHelper {
    private static final String TAG = "AppManagerHelper";
    private static volatile AppManagerHelper mInstance;
    private AppManagerListener iAppManagerListener;

    private AppManagerHelper() {
    }

    public static AppManagerListener getImplListener() {
        return getInstance().iAppManagerListener;
    }

    public static AppManagerHelper getInstance() {
        if (mInstance == null) {
            synchronized (AppManagerHelper.class) {
                try {
                    if (mInstance == null) {
                        initInstance();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (mInstance == null) {
                throw new RuntimeException("getInstance() called before AppMangerHelper's init()");
            }
        }
        return mInstance;
    }

    public static void init(AppManagerListener appManagerListener) {
        if (mInstance == null) {
            mInstance = new AppManagerHelper();
            mInstance.iAppManagerListener = appManagerListener;
        }
    }

    private static void initInstance() {
        try {
            try {
                int i10 = AppManagerProvider.eszJ2B0a;
                AppManagerProvider.class.getDeclaredMethod("init", null).invoke(null, null);
            } catch (IllegalAccessException e10) {
                e = e10;
                e.getMessage();
            } catch (NoSuchMethodException e11) {
                e = e11;
                e.getMessage();
            } catch (InvocationTargetException e12) {
                e = e12;
                e.getMessage();
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e13) {
            e = e13;
            e.getMessage();
        }
    }
}
