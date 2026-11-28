package com.paytm.paymentsettings.common.data;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/paytm/paymentsettings/common/data/PaymentSettingsHelper;", "", "()V", "paymentSettingCallback", "Lcom/paytm/paymentsettings/common/data/PaymentSettingsCallBacks;", "Companion", "paymentsettings_debug"}, k = 1, mv = {1, 1, 16})
public final class PaymentSettingsHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static PaymentSettingsHelper mInstance;
    private PaymentSettingsCallBacks paymentSettingCallback;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/paymentsettings/common/data/PaymentSettingsHelper$Companion;", "", "<init>", "()V", "Lcom/paytm/paymentsettings/common/data/PaymentSettingsCallBacks;", "listener", "", "init", "(Lcom/paytm/paymentsettings/common/data/PaymentSettingsCallBacks;)V", "Lcom/paytm/paymentsettings/common/data/PaymentSettingsHelper;", "eszJ2B0a", "()Lcom/paytm/paymentsettings/common/data/PaymentSettingsHelper;", "aXYSYCVY", "()Lcom/paytm/paymentsettings/common/data/PaymentSettingsCallBacks;", "mInstance", "Lcom/paytm/paymentsettings/common/data/PaymentSettingsHelper;", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        public Companion() {
        }

        public final PaymentSettingsCallBacks aXYSYCVY() {
            PaymentSettingsHelper paymentSettingsHelperEszJ2B0a = eszJ2B0a();
            if (paymentSettingsHelperEszJ2B0a != null) {
                return paymentSettingsHelperEszJ2B0a.paymentSettingCallback;
            }
            return null;
        }

        public final PaymentSettingsHelper eszJ2B0a() {
            return PaymentSettingsHelper.mInstance;
        }

        public final void init(PaymentSettingsCallBacks listener) {
            if (PaymentSettingsHelper.mInstance != null) {
                return;
            }
            PaymentSettingsHelper.mInstance = new PaymentSettingsHelper();
            PaymentSettingsHelper paymentSettingsHelper = PaymentSettingsHelper.mInstance;
            if (paymentSettingsHelper != null) {
                paymentSettingsHelper.paymentSettingCallback = listener;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmStatic
    public static final PaymentSettingsHelper getInstance() {
        return INSTANCE.eszJ2B0a();
    }

    @JvmStatic
    public static final PaymentSettingsCallBacks getPaytmSettingsListener() {
        return INSTANCE.aXYSYCVY();
    }
}
