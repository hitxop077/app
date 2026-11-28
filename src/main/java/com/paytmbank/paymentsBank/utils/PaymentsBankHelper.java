package com.paytmbank.paymentsBank.utils;

import G8.ItX6BnZf;
import com.paytmbank.paymentsBank.listeners.IPaymentsBankListener;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PaymentsBankHelper {
    private static final String TAG = "PaymentsBankHelper";
    private static PaymentsBankHelper mInstance;
    private IPaymentsBankListener iPaymentsBankListener;

    private PaymentsBankHelper() {
    }

    public static IPaymentsBankListener getImplListener() {
        return getInstance().iPaymentsBankListener;
    }

    public static PaymentsBankHelper getInstance() {
        if (mInstance == null) {
            synchronized (PaymentsBankHelper.class) {
                initInstance();
            }
        }
        PaymentsBankHelper paymentsBankHelper = mInstance;
        if (paymentsBankHelper != null) {
            return paymentsBankHelper;
        }
        throw new RuntimeException("getInstance() called before PaymentsBankImplProvider's init()");
    }

    public static void init(IPaymentsBankListener iPaymentsBankListener) {
        if (mInstance == null) {
            PaymentsBankHelper paymentsBankHelper = new PaymentsBankHelper();
            mInstance = paymentsBankHelper;
            paymentsBankHelper.iPaymentsBankListener = iPaymentsBankListener;
        }
    }

    private static void initInstance() {
        try {
            Class.forName(ItX6BnZf.eszJ2B0a.dUI84()).getMethod("init", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static boolean isNullInstance() {
        return mInstance == null;
    }
}
