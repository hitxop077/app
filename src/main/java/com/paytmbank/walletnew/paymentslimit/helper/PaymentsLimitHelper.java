package com.paytmbank.walletnew.paymentslimit.helper;

import com.paytmbank.walletnew.Wgo6ZTRg;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p549s.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PaymentsLimitHelper {
    private static volatile PaymentsLimitHelper mInstance;
    private volatile IPaymentsLimit iProvider;

    private PaymentsLimitHelper() {
    }

    public static PaymentsLimitHelper getInstance() {
        if (mInstance == null) {
            synchronized (PaymentsLimitHelper.class) {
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
        throw new RuntimeException("getInstance() called before PaymentsLimitImpl's init()");
    }

    public static IPaymentsLimit getProvider() {
        return getInstance().iProvider;
    }

    public static void init(IPaymentsLimit iPaymentsLimit) {
        if (mInstance != null) {
            if (mInstance.iProvider != null || iPaymentsLimit == null) {
                return;
            }
            mInstance.iProvider = iPaymentsLimit;
            return;
        }
        synchronized (PaymentsLimitHelper.class) {
            try {
                if (mInstance == null) {
                    mInstance = new PaymentsLimitHelper();
                    mInstance.iProvider = iPaymentsLimit;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void initInstance() {
        try {
            Method method = Class.forName(Wgo6ZTRg.eszJ2B0a.q1ORKN()).getMethod("init", null);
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
}
