package com.paytmbank.walletnew.passbook;

import com.paytmbank.walletnew.Wgo6ZTRg;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p549s.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PassbookHelper {
    private static volatile PassbookHelper mInstance;
    private IPassbookListener iPassbookListener;

    private PassbookHelper() {
    }

    public static IPassbookListener getImplListener() {
        return getInstance().iPassbookListener;
    }

    public static PassbookHelper getInstance() {
        if (mInstance == null) {
            synchronized (PassbookHelper.class) {
                try {
                    if (mInstance == null) {
                        initInstance();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (mInstance != null) {
            return mInstance;
        }
        throw new RuntimeException("getInstance() called before WalletPassbookImplProvider's init()");
    }

    public static void init(IPassbookListener iPassbookListener) {
        if (mInstance != null) {
            if (mInstance.iPassbookListener != null || iPassbookListener == null) {
                return;
            }
            mInstance.iPassbookListener = iPassbookListener;
            return;
        }
        synchronized (PassbookHelper.class) {
            try {
                if (mInstance == null) {
                    mInstance = new PassbookHelper();
                    mInstance.iPassbookListener = iPassbookListener;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void initInstance() {
        try {
            Method method = Class.forName(Wgo6ZTRg.eszJ2B0a.rjljd6i()).getMethod("init", null);
            method.getName();
            method.invoke(null, null);
        } catch (ClassNotFoundException e10) {
            e10.getLocalizedMessage();
            GU39Hcg.aXYSYCVY().ivfTYNl(e10);
        } catch (IllegalAccessException e11) {
            e11.getLocalizedMessage();
            GU39Hcg.aXYSYCVY().ivfTYNl(e11);
        } catch (NoSuchMethodException e12) {
            e12.getLocalizedMessage();
            GU39Hcg.aXYSYCVY().ivfTYNl(e12);
        } catch (InvocationTargetException e13) {
            e13.getLocalizedMessage();
            GU39Hcg.aXYSYCVY().ivfTYNl(e13);
        }
    }

    public static boolean isNullInstance() {
        if (mInstance == null) {
            initInstance();
        }
        return mInstance == null;
    }
}
